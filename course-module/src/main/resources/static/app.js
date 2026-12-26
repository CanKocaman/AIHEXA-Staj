'use strict';
const $ = (id) => document.getElementById(id);
const labels = { CURRENT: 'Devam ediyor', UPCOMING: 'Yakında', COMPLETED: 'Tamamlandı', PENDING: 'Bekliyor', APPROVED: 'Onaylandı', REJECTED: 'Reddedildi' };
const headings = {
 CURRENT: ['Öğrenmeye devam et', 'Şu anda devam eden eğitimleri burada takip et.', 'Henüz güncel bir kurs yok', 'Yeni bir kurs ekleyebilir veya gelecek eğitimlere göz atabilirsin.'],
 UPCOMING: ['Sıradaki öğrenme fırsatların', 'Yaklaşan eğitimleri keşfet, bir sonraki adımını planla.', 'Yeni eğitimler için yer hazır', 'Başlangıç tarihi gelecekte olan kurslar burada görünecek.'],
 COMPLETED: ['Öğrendiklerine bir göz at', 'Tamamlanan eğitimleri bu alanda bulabilirsin.', 'Henüz tamamlanan kurs yok', 'Bitiş tarihi geçen kurslar otomatik olarak burada görünecek.'],
 REQUESTS: ['Birlikte yeni konular keşfedelim', 'Eğitim isteklerini takip et ve değerlendir.', 'Bu görünümde kurs isteği yok', 'Öğrenmek istediğin bir konuyu paylaşarak ilk adımı at.']
};
let tab = 'CURRENT', page = 0, pages = 0, generation = 0, controller, editorMode, editingId, saving = false;
const isRequests = () => tab === 'REQUESTS';
function element(tag, className, text) {
 const node = document.createElement(tag);
 if (className) node.className = className;
 if (text !== undefined) node.textContent = text;
 return node;
}
function formatDate(value, instant = false) {
 return new Intl.DateTimeFormat('tr-TR', {day:'numeric',month:'short',year:'numeric',timeZone:'Europe/Istanbul'})
  .format(new Date(instant ? value : value + 'T12:00:00+03:00'));
}
async function api(url, options = {}) {
 const response = await fetch(url, { ...options, headers: { 'Content-Type':'application/json', ...options.headers } });
 if (!response.ok) {
  let problem;
  try { problem = await response.json(); } catch {}
  throw new Error(problem?.detail || 'İşlem tamamlanamadı (' + response.status + '). Lütfen tekrar dene.');
 }
 return response.json();
}
function message(text = '', error = false) {
 $('notice').textContent = text;
 $('notice').className = error ? 'error' : '';
}
function card(item, requests) {
 const node = element('article', 'card');
 const top = element('div', 'card-top');
 top.append(element('span','course-icon',requests ? '✦' : '</>'),element('span','badge ' + (item.status || item.period),labels[item.status || item.period]));
 const body = element('div', 'card-body');
 body.append(element('h3','',item.title),element('p','description',item.description),
  element('div','date',requests ? 'İstek tarihi · ' + formatDate(item.createdAt,true) : formatDate(item.startDate) + ' — ' + formatDate(item.endDate)));
 const actions = element('div','card-actions');
 if (!requests) {
  const edit = element('button','secondary','Kursu düzenle ↗');
  edit.addEventListener('click', () => openEditor('course',item));
  actions.append(edit);
 } else if (item.status === 'PENDING') {
  for (const [status,label] of [['APPROVED','Onayla'],['REJECTED','Reddet']]) {
   const button = element('button',status === 'APPROVED' ? 'primary' : 'secondary',label);
   button.addEventListener('click', async () => {
    actions.querySelectorAll('button').forEach(b => b.disabled = true);
    const origin = generation;
    try {
     await api('/api/course-requests/' + item.id + '/status',{method:'PATCH',body:JSON.stringify({status})});
     if (origin === generation) await load();
    } catch (error) {
     if (origin === generation) message(error.message,true);
     actions.querySelectorAll('button').forEach(b => b.disabled = false);
    }
   });
   actions.append(button);
  }
 }
 body.append(actions);node.append(top,body);return node;
}
async function load() {
 const current = ++generation;
 controller?.abort();controller = new AbortController();
 const requests = isRequests();
 $('panel').setAttribute('aria-busy','true');
 $('cards').replaceChildren();$('empty').hidden = true;
 $('previous').disabled = true;$('next').disabled = true;
 $('count').textContent = '';$('page-number').textContent = '';
 message('Kayıtlar yükleniyor…');
 const params = new URLSearchParams({page:String(page),size:'9'});
 if (requests) { if ($('status-filter').value) params.set('status',$('status-filter').value); }
 else params.set('period',tab);
 try {
  const data = await api((requests ? '/api/course-requests' : '/api/courses') + '?' + params,{signal:controller.signal});
  if (current !== generation) return;
  if (!Array.isArray(data.content)) throw new Error('Sunucudan beklenen liste alınamadı.');
  pages = data.totalPages;
  if (page > 0 && page >= pages) { page = Math.max(0,pages-1);return load(); }
  $('cards').replaceChildren(...data.content.map(item => card(item,requests)));
  $('empty').hidden = data.content.length !== 0;
  $('count').textContent = data.totalElements + (requests ? ' kurs isteği' : ' kurs');
  $('page-number').textContent = pages ? (page+1) + ' / ' + pages : '';
  $('previous').disabled = page === 0;$('next').disabled = page+1 >= pages;
  message();
 } catch (error) {
  if (current !== generation || error.name === 'AbortError') return;
  message(error instanceof TypeError ? 'Sunucuya ulaşılamadı. Bağlantıyı kontrol edip Yenile düğmesine bas.' : error.message,true);
 } finally { if (current === generation) $('panel').setAttribute('aria-busy','false'); }
}
function selectTab(value) {
 tab = value;page = 0;
 document.querySelectorAll('[role=tab]').forEach(button => {
  const selected = button.dataset.tab === tab;
  button.setAttribute('aria-selected',String(selected));button.tabIndex = selected ? 0 : -1;
 });
 $('panel').setAttribute('aria-labelledby','tab-' + tab);
 const [title,subtitle,emptyTitle,emptyText] = headings[tab];
 $('section-title').textContent = title;$('subtitle').textContent = subtitle;
 $('empty-title').textContent = emptyTitle;$('empty-text').textContent = emptyText;
 $('filter-label').hidden = !isRequests();$('create').textContent = isRequests() ? '+ Yeni kurs isteği' : '+ Yeni kurs';
 load();
}
const tabs = [...document.querySelectorAll('[role=tab]')];
tabs.forEach((button,index) => {
 button.addEventListener('click',() => selectTab(button.dataset.tab));
 button.addEventListener('keydown',event => {
  let next;
  if (event.key === 'ArrowRight') next = (index+1)%tabs.length;
  if (event.key === 'ArrowLeft') next = (index+tabs.length-1)%tabs.length;
  if (event.key === 'Home') next = 0;
  if (event.key === 'End') next = tabs.length-1;
  if (next !== undefined) { event.preventDefault();tabs[next].focus();selectTab(tabs[next].dataset.tab); }
 });
});
function openEditor(mode,item) {
 editorMode = mode;editingId = item?.id;
 const form = $('editor-form');form.reset();$('form-error').textContent = '';
 $('dialog-title').textContent = mode === 'request' ? 'Yeni kurs isteği' : item ? 'Kursu düzenle' : 'Yeni kurs';
 $('dates').hidden = mode === 'request';
 for (const name of ['startDate','endDate']) {
  form.elements[name].required = mode === 'course';
  form.elements[name].disabled = mode === 'request';
 }
 form.elements.endDate.min = '';
 if (item) for (const name of ['title','description','startDate','endDate']) form.elements[name].value = item[name];
 $('editor').showModal();form.elements.title.focus();
}
function closeEditor() { if (!saving) $('editor').close(); }
$('close').addEventListener('click',closeEditor);$('cancel').addEventListener('click',closeEditor);
$('editor').addEventListener('cancel',event => { if (saving) event.preventDefault(); });
$('create').addEventListener('click',() => openEditor(isRequests() ? 'request' : 'course'));
$('suggest').addEventListener('click',() => openEditor('request'));
$('refresh').addEventListener('click',load);
$('status-filter').addEventListener('change',() => { page=0;load(); });
$('previous').addEventListener('click',() => { if (page>0) { page--;load(); } });
$('next').addEventListener('click',() => { if (page+1<pages) { page++;load(); } });
$('editor-form').elements.startDate.addEventListener('change',event => { $('editor-form').elements.endDate.min = event.target.value; });
$('editor-form').addEventListener('submit',async event => {
 event.preventDefault();if (saving) return;
 const fields = event.currentTarget.elements;
 const body = {title:fields.title.value.trim(),description:fields.description.value.trim()};
 if (!body.title || !body.description) { $('form-error').textContent = 'Başlık ve açıklama boş olamaz.';return; }
 if (editorMode === 'course') {
  body.startDate = fields.startDate.value;body.endDate = fields.endDate.value;
  if (body.endDate < body.startDate) { $('form-error').textContent = 'Bitiş tarihi başlangıç tarihinden önce olamaz.';return; }
 }
 saving = true;$('save').disabled = true;$('close').disabled = true;$('cancel').disabled = true;
 $('save').textContent = 'Kaydediliyor…';$('form-error').textContent = '';
 try {
  const request = editorMode === 'request';
  const result = await api(request ? '/api/course-requests' : '/api/courses' + (editingId ? '/' + editingId : ''),
   {method:editingId ? 'PUT' : 'POST',body:JSON.stringify(body)});
  $('editor').close();
  if (request) $('status-filter').value = '';
  selectTab(request ? 'REQUESTS' : result.period);
 } catch (error) { $('form-error').textContent = error instanceof TypeError ? 'Sunucuya ulaşılamadı. Lütfen tekrar dene.' : error.message; }
 finally { saving=false;$('save').disabled=false;$('close').disabled=false;$('cancel').disabled=false;$('save').textContent='Kaydet'; }
});
selectTab('CURRENT');
