## 1. Error (Hata) Nedir?

**Error**, programın normal çalışma akışını bozan, kilitlenmesine, çökmesine veya beklenmeyen sonuçlar üretmesine neden olan **kritik durumlardır**.

Yazılımda hatalar genellikle 3 ana kategoriye ayrılır:

- **Sözdizimi Hataları (Syntax Errors):** Kodlama dilinin gramer kurallarına uymadığınızda gerçekleşir. Örneğin bir parantezi veya noktalı virgülü unuttuğunuzda derleyici (compiler) kodunuzu çalıştırmayı reddeder.
    
- **Çalışma Zamanı Hataları (Runtime Errors):** Kod yazım olarak doğrudur ama çalıştırıldığı sırada patlar. Klasik bir örnek: `10 / 0` (sıfıra bölme hatası) veya var olmayan bir dosyayı okumaya çalışmak (`FileNotFoundException`).
    
- **Mantıksal Hatalar (Logic Errors):** Program çökmez, tıkır tıkır çalışır ama sonuç yanlıştır. Örneğin `fiyat + kdv` yazmak yerine yanlışlıkla `fiyat * kdv` yazarsanız, kod hata vermez ama yanlış hesaplar.

## 2. Warning (Uyarı) Nedir?

**Warning**, programın çalışmasını **durdurmayan**, ancak gelecekte bir probleme yol açabileceğini veya kodun ideal yazılmadığını bildiren **ikaz mesajlarıdır**.

Derleyici veya çalışma ortamı size özetle şunu söyler: _"Bu koda engel olmuyorum, çalıştırmaya devam edeceğim ama burada göze hoş gelmeyen veya potansiyel tehlike oluşturan bir durum var, göz atsan iyi olur."_

**Sık karşılaşılan uyarı nedenleri:**

-  **Kullanılmayan Değişkenler (Unused Variables):** Bir değişken tanımlamışsınızdır ama kodun hiçbir yerinde çağırmamışsınızdır.
    
- **Eski Fonksiyonlar (Deprecated Code):** Kullanılan bir metodun/kütüphanenin artık eskidiğini ve gelecekte kaldırılacağını bildirir.
    
- **Tip Uyumsuzlukları (Implicit Conversions):** Küçük veri kayıplarına yol açabilecek otomatik tip dönüşümleri.
## 3. Stack Trace (Yığın İzleme) Nedir?

**Stack Trace**, bir hata (Error) veya istisna (Exception) meydana geldiğinde, uygulamanın **o an hangi fonksiyonların içinden geçerek oraya ulaştığını gösteren kronolojik haritadır**.

Programlama dillerinde fonksiyonlar çağrıldıkça **Call Stack (Çağrı Yığını)** adı verilen bir hafıza yapısına üst üste eklenir (LIFO - Last In, First Out). Hata anında bu yığının dökümü alınır.

### Bir Stack Trace Neleri Gösterir?

1. Fırlatılan hatanın türü ve mesajı (ör. `NullPointerException: Object reference not set...`)
    
2. Hatanın gerçekleştiği dosyanın adı ve **satır numarası**
    
3. Hataya yol açan fonksiyon çağrı zinciri (A fonksiyonu B'yi çağırdı, B ise C'yi çağırdı ve C patladı).
## Console Log (Konsol Günlüğü) Nedir?

**Console Log**, geliştiricilerin kodun gidişatını izlemek, değişkenlerin değerlerini anlık olarak görmek veya adım adım ne yapıldığını anlamak için konsol ekranına yazdırdığı **bilgilendirme mesajlarıdır**.

Farklı dillerde farklı şekillerde yazılır:

- JavaScript: `console.log("Kullanıcı giriş yaptı");`
    
- C#: `Console.WriteLine("Sayi: " + sayi);`
    
- Java: `System.out.println("Veritabanı bağlantısı başarılı");`
    
- Python: `print("İşlem tamamlandı")`
    

**Neden Kullanılır?**

- **Hata Ayıklama (Debugging):** Kodun o satıra ulaşıp ulaşmadığını test etmek için (`"Buraya geldi"` mesajları).
    
- **Veri Kontrolü:** API'den dönen cevabın veya bir döngü içindeki değişkenin o anki değerini basmak için.
    
- **Sistem Takibi:** Uygulamanın arka planında olan biteni geliştiriciye canlı izletmek için.

## Browser Console Ne İşe Yarar?

1. **Hataları ve Uyarıları Görmek:** Bir web sayfasındaki JavaScript hatalarını (Error), yüklenemeyen görselleri/dosyaları (404 hataları) veya performans uyarılarını (Warning) anlık olarak listeler.
    
2. **Kod Test Etmek:** Konsola doğrudan JavaScript kodları yazıp `Enter` tuşuna basarak anında çalıştırabilirsiniz.
    
3. **Logları İzlemek:** Web sitesini yazan geliştiricilerin `console.log()` ile bastığı bilgilendirme mesajlarını veya API'den gelen verileri görmenizi sağlar.
    
4. **Hata Ayıklama (Debugging):** Sayfadaki bir buton çalışmadığında veya form gönderilmediğinde hatanın hangi JavaScript dosyasından ve satırından kaynaklandığını (**Stack Trace**) inceleyebilirsiniz.


**Network Tab (Ağ Sekmesi)**, tarayıcı geliştirici araçları (DevTools) içinde yer alan ve bir web sayfasının sunucuyla (backend/API) yaptığı tüm veri alışverişini canlı olarak izlemenizi sağlayan panellerden biridir.

## Network Tab Ne İşe Yarar?

1. **API ve Veri Akışını İzlemek:** Ön yüzün (Frontend) arka yüze (Backend/API) gönderdiği istekleri ve sunucudan dönen yanıtları (`Response`) ham haliyle incelemek.
    
2. **Performans Analizi Yapmak:** Sayfanın neden yavaş yüklendiğini, hangi büyük dosyanın (ör. boyutu yüksek bir görsel) yüklemeyi geciktirdiğini görmek.
    
3. **Hataları Tespit Etmek:** Yüklenemeyen veya sunucudan hata dönen istekleri (ör. `404 Not Found`, `500 Internal Server Error`, `401 Unauthorized`) anında yakalamak.
    
4. **Bağlantı Detaylarını Görmek:** İsteğin başlıklarını (`Headers`), gönderilen parametreleri (`Payload`), çerezleri (`Cookies`) ve yanıt sürelerini ölçmek.

## 1. Backend Hata Mesajı Okuma

Backend (arka yüz) çöktüğünde veya istemciye (frontend/mobil) hatalı bir yanıt döndüğünde, bu durumu anlatan bir mesaj veya döküm fırlatır. Bir backend hata mesajını okurken bakmanız gereken **4 temel alan** vardır:

### A. HTTP Status Code (Durum Kodu)

İsteğin sonucunu belirten 3 haneli standart koddur:

- **4xx (İstemci Hataları):** Gönderilen istekte bir sorun vardır.
    
    - `400 Bad Request`: Eksik veya yanlış formatta veri gönderildi.
        
    - `401 Unauthorized` / `403 Forbidden`: Oturum açık değil veya yetkiniz yok.
        
    - `404 Not Found`: İstenen endpoint/kaynak bulunamadı.
        
- **5xx (Sunucu Hataları):** Sorun doğrudan backend kodundadır.
    
    - `500 Internal Server Error`: Backend kodunda beklenmeyen bir çökme yaşandı.
        
    - `502 Bad Gateway` / `504 Gateway Timeout`: Sunucular arası iletişim koptu veya yanıt zaman aşımına uğradı.

### B. Hata Türü ve Mesajı (Exception Type & Message)

Stack trace veya API yanıtının en başında hatanın teknik adı yazar:

- `NullPointerException` / `NullReferenceException`: Boş (null) olan bir nesnenin alanına erişilmeye çalışıldı.
    
- `SqlException` / `DbUpdateException`: Veritabanı sorgusunda sorun var (ör. benzersiz kısıtlama ihlali, tablo bulunamadı).
    
- `IndexOutOfRangeException`: Dizi boyutunun dışında bir elemana ulaşılmaya çalışıldı.

### C. Hatanın Gerçekleştiği Satır ve Dosya

Stack trace dökümünde kendi projenize ait dosya isimlerini aramalısınız.

## Hata Raporu (Bug Report) Yazma

Yazılımcıya gönderilen bir hata raporu şüpheye yer bırakmamalıdır. Jira, GitHub Issues, Trello gibi platformlarda veya e-posta ile hata raporlarken şu standart şablon kullanılır:

### Standart Hata Raporu Şablonu

> **Başlık (Summary):** [Modül Adı] - Kısa ve net hata özeti
> 
> _Örnek:_ `[Kullanıcı Profil] - Profil fotoğrafı güncellenirken 500 hatası alınıyor`
> 
> **Açıklama (Description):** Hatanın nerede ve ne zaman gerçekleştiğinin kısa özeti.
> 
> **Hata Derecesi (Severity / Priority):** `Blocker` / `Critical` / `Major` / `Minor`
> 
> **Yeniden Oluşturma Adımları (Steps to Reproduce):**
> 
> 1. `[https://example.com/profile](https://example.com/profile)` adresine git.
>     
> 2. "Profili Düzenle" butonuna tıkla.
>     
> 3. JPG formatında 5MB'lık bir görsel seç.
>     
> 4. "Kaydet" butonına bas.


## Hata Ekran Görüntüsü (Screenshot) Alma

Bir hatanın ekran görüntüsünü alırken sadece hatanın yazısını değil, **hatayı oluşturan bağlamı da** görsele dahil etmek gerekir.

### Neler Ekran Görüntüsünde Yer Almalı?

1. **Ekranın Tamamı veya İlgili Bölüm:** Sayfanın hangi URL'de olduğu görünmelidir.
    
2. **Açık Konsol / Network Tab:** Mümkünse `F12` ile geliştirici araçları açılmalı; hatanın tarayıcı konsolundaki (`Console`) ve ağ sekmesindeki (`Network > Response`) karşılığı yan yana gösterilmelidir.
    
3. **Görsel İşaretleme:** Hata mesajı veya ilgili buton/veri bir dikdörtgen veya ok işareti ile vurgulanmalıdır.