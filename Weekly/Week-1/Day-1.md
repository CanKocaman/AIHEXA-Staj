# JSON Nedir?

**JSON (JavaScript Object Notation)**

Türkçesi:

> **JavaScript Nesne Gösterimi**

İsminde JavaScript geçmesine rağmen **sadece JavaScript'e ait değildir.**

Bugün;

- C
- C++
- C#
- Java
- Python
- Go
- Rust
- PHP
- Kotlin
- Swift

gibi hemen hemen bütün programlama dilleri JSON okuyabilir ve oluşturabilir.

JSON'un amacı

> Bilgisayarların birbirleriyle kolayca veri alışverişi yapmasını sağlamaktır.

---

# JSON neden ortaya çıktı?

Eskiden sistemler veri gönderirken XML kullanıyordu.

Örneğin:

```
<Person>
    <Name>Ahmet</Name>
    <Age>22</Age>
</Person>
```

JSON ise aynı bilgiyi daha kısa yazar.

```
{
    "name": "Ahmet",
    "age": 22
}
```

Görüldüğü gibi

- okunması daha kolay
- daha küçük
- daha hızlı işleniyor

Bu yüzden günümüzde XML yerine çoğunlukla JSON kullanılıyor.

---

# JSON aslında nedir?

JSON

> **Anahtar (key) - Değer (value)** mantığıyla çalışan metinsel (text) bir veri formatıdır.

Örneğin

```
{
    "isim": "Mehmet"
}
```

Burada

```
isim  ---> key
Mehmet ---> value
```

---

# JSON dosyası

JSON dosyalarının uzantısı

```
.json
```

Örneğin

```
student.json
```

İçeriği

```
{
    "name": "Ali",
    "age": 20,
    "city": "Elazığ"
}
```

---

# JSON'un temel kuralları

## 1) Süslü parantez

Bir JSON nesnesi

```
{
}
```

ile başlar.

Örneğin

```
{
    "name": "Ali"
}
```

---

## 2) Her bilgi key-value şeklindedir

```
key : value
```

Örneğin

```
{
    "name": "Ali",
    "age": 20
}
```

---

## 3) Key her zaman çift tırnak içinde olur

Doğru

```
{
    "name": "Ali"
}
```

Yanlış

```
{
    name: "Ali"
}
```

Çünkü JSON standardında key mutlaka

```
" "
```

içinde yazılır.

---

## 4) String değerler çift tırnak içinde olur

Doğru

```
{
    "city": "Ankara"
}
```

Yanlış

```
{
    "city": Ankara
}
```

---

## 5) Sayılar tırnak içine alınmaz

Doğru

```
{
    "age": 22
}
```

Yanlış

```
{
    "age": "22"
}
```

İkisi de geçerli JSON olabilir, ancak ilkinde değer **sayı**, ikincisinde **metin (string)** olur.

---

## 6) Virgül

Her eleman arasında virgül olur.

```
{
    "name": "Ali",
    "age": 22,
    "city": "Ankara"
}
```

Son elemandan sonra virgül olmaz.

Yanlış

```
{
    "name": "Ali",
}
```

---

# JSON veri tipleri

JSON'da toplam **6 temel veri tipi** bulunur.

---

## 1) String

```
{
    "name": "Ali"
}
```

---

## 2) Number

```
{
    "age": 25
}
```

Ondalıklı olabilir.

```
{
    "salary": 24500.75
}
```

---

## 3) Boolean

```
{
    "student": true
}
```

veya

```
{
    "student": false
}
```

---

## 4) Null

```
{
    "phone": null
}
```

Yani

Telefon bilgisi yok.

---

## 5) Object

Object, JSON içinde başka bir JSON nesnesidir.

```
{
    "person": {
        "name": "Ali",
        "age": 22
    }
}
```

Burada

```
person
```

bir object'tir.

---

## 6) Array

Liste anlamına gelir.

```
{
    "numbers": [10,20,30,40]
}
```

---

# JSON Array

Diziler

```
[
]
```

ile gösterilir.

Örneğin

```
{
    "colors": [
        "red",
        "green",
        "blue"
    ]
}
```

---

# Array içinde Object olabilir

```
{
    "students": [
        {
            "name": "Ali"
        },
        {
            "name": "Ayşe"
        }
    ]
}
```

Burada

```
students
```

bir listedir.

Listenin her elemanı bir object'tir.

---

# İç içe JSON

JSON'un en güçlü özelliklerinden biri budur.

```
{
    "name": "Ali",
    "address": {
        "city": "Ankara",
        "district": "Çankaya",
        "street": {
            "name": "Atatürk",
            "number": 25
        }
    }
}
```

İç içe object oluşturulabilir.

---

# Daha gerçekçi örnek

Bir öğrenci

```
{
    "id": 100,
    "name": "Ahmet",
    "age": 22,
    "department": "Computer Engineering",
    "graduated": false,
    "courses": [
        "Math",
        "Physics",
        "Programming"
    ],
    "address": {
        "city": "Elazığ",
        "country": "Turkey"
    }
}
```

Burada

```
id
name
age
department
graduated
courses
address
```

hepsi birer key'dir.

---

# JSON nerelerde kullanılır?

## 1) Web API

En yaygın kullanım.

İstemci

```
GET /users/15
```

gönderir.

Sunucu cevap verir.

```
{
    "id":15,
    "name":"Ali",
    "age":22
}
```

---

## 2) Mobil uygulamalar

Android

iOS

Sunucudan JSON alırlar.

---

## 3) Oyunlar

Karakter bilgileri

```
{
    "hp":100,
    "mana":50,
    "level":8
}
```

---

## 4) Yapay zekâ

OpenAI API gibi birçok yapay zekâ servisi istek ve cevaplarını JSON ile iletir.

Örneğin:

```
{
    "model": "gpt-5.5",
    "input": "Merhaba"
}
```

---

## 5) Konfigürasyon dosyaları

Örneğin

```
{
    "port":8080,
    "debug":true
}
```

---

# JSON ile XML farkı

|JSON|XML|
|---|---|
|Daha kısa yazılır|Daha uzundur|
|Daha okunabilir|Daha karmaşıktır|
|Daha hızlı işlenir|Nispeten daha yavaştır|
|Web API'lerde çok yaygındır|Eski sistemlerde hâlâ kullanılır|
|Daha az veri taşır|Daha fazla veri taşır|

---

# JSON ile Programlama Dilleri Arasındaki İlişki

JSON bir programlama dili değildir. O sadece veriyi temsil etmenin standart bir yoludur. Programlama dilleri bu veriyi kendi veri yapılarına dönüştürür (parse eder) veya kendi veri yapılarını JSON'a çevirir (serialize eder).

Örneğin Java'da:

```
class Student {
    String name;
    int age;
}
```

Bu nesne JSON'a dönüştürüldüğünde:

```
{
    "name": "Ali",
    "age": 22
}
```

Benzer şekilde C#, Python veya C++ gibi dillerde de nesneler JSON biçimine dönüştürülebilir.

---

# Serialize ve Deserialize

JSON ile çalışırken sıkça duyacağın iki kavram vardır:

- **Serialize (Serileştirme):** Bir nesneyi JSON formatına dönüştürme işlemidir.
- **Deserialize (Seri çözme):** JSON verisini tekrar programlama dilindeki bir nesneye dönüştürme işlemidir.

Örneğin Java'da:

```
Student student = new Student("Ali", 22);
```

Serialize edildiğinde:

```
{
    "name": "Ali",
    "age": 22
}
```

Daha sonra bu JSON tekrar `Student` nesnesine dönüştürülebilir; bu işlem deserialize olarak adlandırılır.

---

# Geçerli ve Geçersiz JSON Örnekleri

✅ Geçerli JSON:

```
{
    "name": "Ali",
    "age": 22,
    "active": true,
    "skills": ["Java", "C++", "Python"]
}
```

❌ Geçersiz JSON (anahtar tırnak içinde değil):

```
{
    name: "Ali"
}
```

❌ Geçersiz JSON (son elemandan sonra virgül var):

```
{
    "name": "Ali",
}
```

❌ Geçersiz JSON (tek tırnak kullanılmış):

```
{
    'name': 'Ali'
}
```

JSON standardında hem anahtarlar hem de metin değerleri **çift tırnak (`"`)** ile yazılmalıdır.

---

# Özet

JSON'u şu şekilde düşünebilirsin:

- **Bir veri saklama ve taşıma formatıdır.**
- **Programlama dili değildir.**
- **İnsan tarafından okunabilir ve yazılabilir.**
- **Makine tarafından kolayca işlenebilir.**
- **Anahtar–değer (key–value) yapısını kullanır.**
- **Nesneleri (`{}`), dizileri (`[]`) ve temel veri tiplerini destekler.**
- **Web API'lerin, mobil uygulamaların, mikroservislerin, bulut servislerinin ve yapay zekâ sistemlerinin ortak veri alışveriş dilidir.**

## Markdown Nedir?

**Markdown**, düz metni basit işaretlerle biçimlendirmenin bir yoludur. HTML gibi karmaşık etiketler yazmadan; kalın yazı, başlık, liste, link gibi biçimlendirmeleri birkaç sembolle yapabilirsin. `.md` uzantılı dosyalarda kullanılır.

Amacı: hem **insan tarafından okunabilir** (düz metin haliyle bile anlaşılır) hem de bir programla **HTML'e çevrilebilir** olmasıdır.

### Neden Popüler?

- Yazması çok hızlı ve basit
- GitHub, GitLab, Notion, Slack, Discord, Reddit gibi hemen her platform destekler
- Sade metin dosyası olduğu için herhangi bir editörde açılabilir, versiyon kontrolünde (Git) kolay takip edilir
- HTML'e kıyasla çok daha az karmaşık

### Markdown Söz Dizimi (Syntax)

#### Başlıklar

markdown

```markdown
# Başlık 1
## Başlık 2
### Başlık 3
```

#### Metin Biçimlendirme

markdown

```markdown
**kalın yazı**
*italik yazı*
***hem kalın hem italik***
~~üstü çizili~~
`satır içi kod`
```

Görünümü:

- **kalın yazı**
- _italik yazı_
- ~~üstü çizili~~
- `satır içi kod`

#### Listeler

Sırasız liste:

markdown

```markdown
- Öğe 1
- Öğe 2
  - Alt öğe
- Öğe 3
```

Sıralı liste:

markdown

```markdown
1. Birinci adım
2. İkinci adım
3. Üçüncü adım
```

#### Linkler ve Görseller

markdown

```markdown
[Anthropic'e git](https://www.anthropic.com)
![Alt metin](resim-url.png)
```

#### Kod Blokları

Satır içi: `` `kod` ``

Blok halinde (dil belirtilerek renklendirme de yapılır):

markdown

````markdown
```javascript
function selamVer() {
  console.log("Merhaba dünya");
}
```
````

#### Alıntı (Blockquote)

markdown

```markdown
> Bu bir alıntıdır.
> Birden fazla satır olabilir.
```

#### Tablolar

markdown

```markdown
| Ad     | Yaş | Şehir    |
|--------|-----|----------|
| Ahmet  | 28  | Kayseri  |
| Ayşe   | 24  | İzmir    |
```

Görünümü:

|Ad|Yaş|Şehir|
|---|---|---|
|Ahmet|28|Kayseri|
|Ayşe|24|İzmir|

#### Yatay Çizgi

markdown

```markdown
---
```

#### Görev Listesi (Checklist — GitHub'da özellikle yaygın)

markdown

```markdown
- [x] Tamamlanan görev
- [ ] Bekleyen görev
```

---

## README Nedir?

**README**, bir yazılım projesinin ana klasöründe bulunan, projeyi tanıtan dosyadır. Genelde `README.md` adıyla, Markdown formatında yazılır. Adı İngilizce "read me" (beni oku) ifadesinden gelir — yani projeye bakan ilk kişinin okuması gereken dosyadır.

GitHub, GitLab gibi platformlarda bir depoyu (repository) açtığında otomatik olarak README dosyasının içeriği ana sayfada gösterilir.

### Neden Yazılır?

- **Tanıtım:** Proje ne işe yarıyor, ne yapıyor?
- **Kurulum talimatı:** Başka biri projeyi nasıl çalıştırabilir?
- **Kullanım örnekleri:** Proje nasıl kullanılır?
- **Katkı sağlama rehberi:** Başkaları projeye nasıl katkıda bulunabilir?
- **Profesyonellik:** İyi yazılmış bir README, projenin ciddiye alındığını gösterir (iş başvurularında GitHub profiline bakan işverenler için de önemlidir)

### Tipik Bir README Yapısı

markdown

````markdown
# Proje Adı

Projenin kısa bir açıklaması — ne işe yarar?

## Özellikler

- Özellik 1
- Özellik 2
- Özellik 3

## Kurulum

```bash
git clone https://github.com/kullanici/proje.git
cd proje
npm install
```

## Kullanım

```bash
npm start
```

## Teknolojiler

- Node.js
- React
- PostgreSQL

## Katkıda Bulunma

Pull request'ler memnuniyetle karşılanır. Büyük değişiklikler için önce bir issue açın.

## Lisans

MIT
````

### İyi Bir README'de Olması Gerekenler

1. **Net bir başlık ve açıklama** — proje bir bakışta anlaşılmalı
2. **Kurulum adımları** — kopyala-yapıştır ile çalışacak komutlar
3. **Kullanım örneği** — gerçek bir kod parçası veya ekran görüntüsü
4. **Bağımlılıklar** — hangi teknolojilere/versiyonlara ihtiyaç var
5. **Lisans bilgisi** — projeyi başkaları nasıl kullanabilir

---

### Özetle

| Kavram        | Ne İşe Yarar                                                |
| ------------- | ----------------------------------------------------------- |
| Markdown      | Düz metni basit sembollerle biçimlendirme dili              |
| `.md` dosyası | Markdown formatında yazılmış dosya                          |
| README        | Projeyi tanıtan, genelde `.md` formatında yazılan ana dosya |


## HTTP Nedir?

**HTTP (HyperText Transfer Protocol)**, istemci (client — genelde tarayıcı veya bir uygulama) ile sunucu (server) arasında veri alışverişi yapmak için kullanılan bir iletişim protokolüdür. Web'in temel taşıdır — bir web sayfasını açtığında, bir API'ye istek gönderdiğinde, hep HTTP kullanılır.

**Nasıl çalışır (temel mantık):**

1. İstemci bir **istek (request)** gönderir
2. Sunucu isteği işler
3. Sunucu bir **yanıt (response)** döndürür

Bu döngüye "request-response cycle" denir.

### HTTP İsteğinin Yapısı

Bir HTTP isteği şu parçalardan oluşur:

```
GET /urunler/5 HTTP/1.1
Host: api.siteadi.com
Authorization: Bearer eyJhbGc...
Content-Type: application/json

{ "opsiyonel": "gövde verisi" }
```

- **Metod:** `GET` — ne yapılmak isteniyor
- **Yol (path):** `/urunler/5` — hangi kaynağa erişilmek isteniyor
- **Header'lar:** ek bilgiler (kimlik doğrulama, veri formatı vb.)
- **Body (gövde):** gönderilen veri (genelde POST/PUT isteklerinde olur)

### HTTP Metodları (Yöntemler)

Her metod, kaynağa yapılmak istenen işlemi belirtir. CRUD (Create, Read, Update, Delete) işlemleriyle doğrudan eşleşir:

|Metod|Ne Yapar|CRUD Karşılığı|Örnek|
|---|---|---|---|
|`GET`|Veri okur/getirir|Read|`GET /urunler` — tüm ürünleri getir|
|`POST`|Yeni veri oluşturur|Create|`POST /urunler` — yeni ürün ekle|
|`PUT`|Veriyi tamamen günceller|Update|`PUT /urunler/5` — 5 nolu ürünü değiştir|
|`PATCH`|Veriyi kısmen günceller|Update|`PATCH /urunler/5` — sadece fiyatı değiştir|
|`DELETE`|Veriyi siler|Delete|`DELETE /urunler/5` — 5 nolu ürünü sil|

**PUT ile PATCH farkı:** `PUT` kaynağın tamamını yeni veriyle değiştirir (eksik alan varsa silinir); `PATCH` sadece belirtilen alanları günceller, geri kalanı olduğu gibi kalır.