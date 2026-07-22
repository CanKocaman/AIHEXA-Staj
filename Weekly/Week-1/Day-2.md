### HTTP Durum Kodları (Status Codes)

Sunucu, yanıt olarak bir durum kodu döner — isteğin sonucunu 3 haneli bir sayıyla özetler:

|Aralık|Anlamı|Örnekler|
|---|---|---|
|**1xx**|Bilgilendirme|100 Continue|
|**2xx**|Başarılı|200 OK, 201 Created, 204 No Content|
|**3xx**|Yönlendirme|301 Moved Permanently, 304 Not Modified|
|**4xx**|İstemci hatası|400 Bad Request, 401 Unauthorized, 404 Not Found|
|**5xx**|Sunucu hatası|500 Internal Server Error, 503 Service Unavailable|

**En sık karşılaşılanlar:**

- `200 OK` — istek başarılı
- `201 Created` — yeni kaynak başarıyla oluşturuldu (POST sonrası)
- `204 No Content` — başarılı ama dönecek veri yok (DELETE sonrası)
- `400 Bad Request` — istek hatalı/eksik gönderilmiş
- `401 Unauthorized` — kimlik doğrulama gerekiyor
- `403 Forbidden` — kimlik doğrulandı ama yetki yok
- `404 Not Found` — kaynak bulunamadı
- `500 Internal Server Error` — sunucu tarafında beklenmeyen hata

### Önemli HTTP Header'ları

```
Content-Type: application/json      → gönderilen verinin formatı
Authorization: Bearer <token>       → kimlik doğrulama bilgisi
Accept: application/json            → istemcinin hangi formatta yanıt istediği
Cache-Control: no-cache             → önbellekleme davranışı
```

---

## REST API Nedir?

**REST (Representational State Transfer)**, HTTP üzerinden çalışan API'lerin nasıl tasarlanması gerektiğini tanımlayan bir mimari stildir (kesin bir protokol değil, bir dizi kural/prensiptir). Bir API "RESTful" ise bu prensiplere uyuyor demektir.

### REST'in Temel Prensipleri

**1. Kaynak Tabanlı (Resource-Based)**  
Her şey bir "kaynak" (resource) olarak düşünülür ve URL ile temsil edilir:

```
/urunler          → ürünler kaynağı
/urunler/5        → 5 numaralı belirli ürün
/kullanicilar/3/siparisler  → 3 numaralı kullanıcının siparişleri
```

**2. Stateless (Durumsuz)**  
Her istek kendi başına yeterli bilgiye sahip olmalı — sunucu, önceki istekleri hatırlamaz. Örneğin her istekte kimlik doğrulama bilgisi (token) tekrar gönderilir.

**3. Standart HTTP Metodları Kullanılır**  
Yukarıda anlatılan GET/POST/PUT/PATCH/DELETE ile işlem türü belirtilir — URL'de "getir", "sil" gibi fiiller olmaz.

```
❌ Kötü:  GET /urunSil?id=5
✅ İyi:   DELETE /urunler/5
```

**4. JSON (genelde) ile Veri Alışverişi**  
Modern REST API'ler neredeyse her zaman JSON formatında veri gönderir/alır (daha önce konuştuğumuz JSON tam burada devreye giriyor).

**5. İç İçe Kaynaklar Mantıklı Yapılandırılır**

```
GET /kullanicilar/3/siparisler       → 3 numaralı kullanıcının siparişleri
GET /kullanicilar/3/siparisler/12    → o kullanıcının 12 numaralı siparişi
```

### Gerçek Bir REST API Örneği — Ürün Yönetimi

| İşlem                 | Metod + URL         | Ne Yapar                              |
| --------------------- | ------------------- | ------------------------------------- |
| Tüm ürünleri listele  | `GET /urunler`      | Ürün listesini döner                  |
| Tek ürün getir        | `GET /urunler/5`    | 5 numaralı ürünü döner                |
| Yeni ürün ekle        | `POST /urunler`     | Body'deki veriyle yeni ürün oluşturur |
| Ürünü güncelle        | `PUT /urunler/5`    | 5 numaralı ürünü tamamen değiştirir   |
| Ürünü kısmen güncelle | `PATCH /urunler/5`  | Sadece belirtilen alanları değiştirir |
| Ürünü sil             | `DELETE /urunler/5` | 5 numaralı ürünü siler                |
- **Git:** Bilgisayarındaki dosyaların, kodların **geçmişini ve versiyonlarını takip eden yerel bir yazılımdır (Versiyon Kontrol Sistemi)**. İnternete ihtiyaç duymadan kendi bilgisayarında çalışır.
    
- **GitHub:** Git projelerini internet üzerinde saklamanı, başkalarıyla paylaşmanı ve ekipçe aynı kod üzerinde çalışmanı sağlayan **web tabanlı bir bulut platformudur**.
    

> **Benzetme:** Git bilgisayarındaki bir düzenleme/fotoğraf programı ise, GitHub bu fotoğrafları yüklediğin cloud (Instagram/Google Drive) deposudur.

## En Çok Kullanılan Temel Git & GitHub Komutları

Yazılım geliştirirken ve projeleri yönetirken gün içinde en çok ihtiyaç duyacağın komutlar şunlardır:

### 1. Kurulum ve Başlangıç Komutları

Bir projeyi sıfırdan Git takibine almak veya var olan bir depoyu bilgisayara indirmek için:

- **`git init`**
    
    - Bulunduğun klasörü bir Git deposu (repository) haline getirir.
        
- **`git clone <repository-url>`**
    
    - GitHub'da var olan bir projeyi bilgisayarına kopyalar/indirir.
        

### 2. Değişiklikleri Kaydetme (Günlük İş Akışı)

Kod yazarken değişiklikleri aşama aşama kaydetmek için **3 adım (Add -> Commit -> Push)** izlenir:

- **`git status`**
    
    - Hangi dosyaların değiştiğini, hangilerinin takibe alındığını gösterir (Durum kontrolü).
        
- **`git add .`**
    
    - Değiştirilen tüm dosyaları "hazırlık alanına" (Staging Area) ekler. _(Belli bir dosyayı eklemek için `git add dosya_adi.txt` yapılır)_.
        
- **`git commit -m "Mesajınız"`**
    
    - Eklenen değişikliklere bir paket adı/not vererek yerel hafızaya kaydeder.
        
- **`git push origin <dal-adı>`**
    
    - Bilgisayarındaki commit'leri GitHub'daki depoya (örneğin `main` dalına) gönderir.
        

### 3. Değişiklikleri Çekme ve Güncelleme

GitHub'daki en güncel kodları kendi bilgisayarına almak için:

- **`git pull`**
    
    - GitHub'daki en son değişiklikleri bilgisayarına indirir ve kendi kodlarınla otomatik birleştirir.
        

### 4. Dallanma (Branch) ve İnceleme

Projenin çalışan ana kodunu bozmadan yeni bir özellik geliştirmek veya geçmişe bakmak için:

- **`git branch`**
    
    - Mevcut dalları (branch) listeler.
        
- **`git checkout -b <yeni-dal-adi>`**
    
    - Yeni bir çalışma dalı oluşturur ve doğrudan o dala geçer.
        
- **`git log`**
    
    - Projede yapılmış geçmiş commit'lerin (kayıtların) listesini gösterir.
        

## Örnek Proje Akışı (Senaryo)

Sıfırdan bir projeyi GitHub'a yüklemek istediğinde sırasıyla şu adımları uygularsın:

**1.Depoyu Başlat:**Yerel Klasörde.

`git init` komutu ile projenin bulunduğu klasörde Git'i aktifleştir.

**2.Dosyaları Hazırla:**Staging Area.

`git add .` yaparak projedeki tüm dosyaları takibe al.

**3.Kaydet (Commit):**Geçmişe Not Düş.

`git commit -m "İlk commit - proje başlangıcı"` komutu ile bilgisayarına kaydet.

**4.GitHub Deposu Bağla:**Uzak Depo (Remote).

`git remote add origin [https://github.com/kullaniciadi/proje-adi.git](https://github.com/kullaniciadi/proje-adi.git)` ile GitHub bağını kur.

**5.Kodu GitHub'a Gönder:**Push.

`git push -u origin main` komutu ile kodlarını GitHub sunucularına aktar.