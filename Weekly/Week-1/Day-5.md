
## Postman ile API Test

**Amaç:** Backend'i (sunucu tarafı kod) frontend beklemeden, doğrudan API isteği göndererek test etmek.

**Temel akış:**

1. Metod seçilir: `GET`, `POST`, `PUT`, `PATCH`, `DELETE`
2. URL girilir: `https://api.ornek.com/users`
3. Gerekirse **Headers** eklenir (`Authorization: Bearer <token>`, `Content-Type: application/json`)
4. `POST`/`PUT` isteklerinde **Body** kısmına JSON veri yazılır:

json

```json
{ "ad": "Ahmet", "email": "ahmet@ornek.com" }
```

5. İstek gönderilir, dönen **status code** (`200`, `404`, `500` vb.) ve **response body** incelenir.

**Verimli çalışmak için:**

- **Environment (ortam) değişkenleri** kullanılır → `{{base_url}}/users` gibi, test/canlı ortam arasında geçiş kolaylaşır.
- **Collections** ile ilgili istekler gruplanır, takımla paylaşılır.
- **Tests sekmesinde** basit JavaScript ile otomatik doğrulama yazılır:

javascript

```javascript
pm.test("Status 200 olmalı", () => pm.response.to.have.status(200));
```

- **Newman** ile bu koleksiyonlar komut satırından / CI pipeline'ında otomatik çalıştırılabilir.

**Özetle:** Postman, "bu API doğru çalışıyor mu, doğru veri mi dönüyor, hata durumunda doğru kod mu veriyor?" sorularını hızlıca test etmenin en pratik yolu.

## Database / SQL Temelleri

**Amaç:** Veriyi kalıcı, düzenli ve sorgulanabilir şekilde saklamak.

**Yapı taşları:**

- **Tablo** → satır (kayıt) ve sütunlardan (alan) oluşur
- **Primary Key** → her satırı benzersiz tanımlar (`id`)
- **Foreign Key** → başka bir tabloya referans verir, ilişkiyi kurar

**En sık kullanılan komutlar:**

sql

```sql
SELECT * FROM users WHERE yas > 18 ORDER BY ad ASC LIMIT 10;

INSERT INTO users (ad, email) VALUES ('Ahmet', 'ahmet@ornek.com');

UPDATE users SET yas = 26 WHERE id = 1;

DELETE FROM users WHERE id = 1;
```

⚠️ `UPDATE`/`DELETE`'te `WHERE` unutulursa tüm tablo etkilenir.

**Tablo oluşturma:**

sql

```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    ad VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE
);
```

**Tablolar arası ilişki (JOIN):**

sql

```sql
SELECT users.ad, orders.urun
FROM users
JOIN orders ON users.id = orders.user_id;
```

**Gruplama/toplama:**

sql

```sql
SELECT yas, COUNT(*) FROM users GROUP BY yas HAVING COUNT(*) > 5;
SELECT AVG(yas), MAX(yas) FROM users;
```

**Önemli kavram — Transaction:** Birden fazla işlemi ya hep birlikte başarılı ya da hiç uygulanmamış hale getirir (örn. para transferi).

## Clean Code (Temiz Kod) Başlangıcı

Clean Code, kodun sadece çalışması değil, **başkası (ya da 6 ay sonraki siz) tarafından kolayca okunup anlaşılabilmesi** için yazılan pratiklerdir. Robert C. Martin'in aynı adlı kitabı bu alanın temel referansıdır.

### Neden Önemli?

Kod bir kere yazılır ama defalarca okunur. Kötü yazılmış kod hızlı ilerlemenizi sağlıyor gibi görünse de, zamanla anlaşılması ve değiştirilmesi zorlaşır, hata riski artar.

### Temel İlkeler

#### 1. Anlamlı İsimlendirme

Kötü:

javascript

```javascript
let d; // gün sayısı
function f(x) { return x * 1.18; }
```

İyi:

javascript

```javascript
let gunSayisi;
function kdvEkle(fiyat) { return fiyat * 1.18; }
```

İsimler, ne yaptığını açıklamalı — yorum satırına ihtiyaç bırakmamalı.

#### 2. Fonksiyonlar Tek Bir İş Yapmalı (Single Responsibility)

Kötü:

javascript

```javascript
function kullaniciKaydet(kullanici) {
    // doğrulama yap
    // veritabanına kaydet
    // email gönder
    // log yaz
}
```

İyi:

javascript

```javascript
function kullaniciDogrula(kullanici) { ... }
function kullaniciKaydet(kullanici) { ... }
function hosgeldinEmailiGonder(kullanici) { ... }
```

Her fonksiyon tek bir sorumluluğa sahip olmalı. Bu, test etmeyi ve hata bulmayı kolaylaştırır.

#### 3. Fonksiyonlar Kısa Olmalı

Bir fonksiyon ideal olarak birkaç satırdan (genelde 20 satırın altı) oluşmalı. Uzun fonksiyonlar genelde birden fazla iş yapıyordur — parçalara bölünmeli.

#### 4. Tekrar Etme (DRY – Don't Repeat Yourself)

Kötü:

javascript

```javascript
const alan1 = genislik1 * yukseklik1;
const alan2 = genislik2 * yukseklik2;
```

İyi:

javascript

```javascript
function alanHesapla(genislik, yukseklik) {
    return genislik * yukseklik;
}
```

Aynı mantık birden fazla yerde tekrar ediyorsa, bir fonksiyona/değişkene çıkarılmalı. Böylece bir değişiklik gerektiğinde tek yerden güncellenir.

#### 5. Yorumlar Yerine Açık Kod

Kötü:

javascript

```javascript
// kullanıcının yaşı 18'den büyük mü kontrol et
if (u.a > 18) { ... }
```

İyi:

javascript

```javascript
if (kullanici.yas > REŞİT_YAS) { ... }
```

İyi isimlendirilmiş kod, çoğu yorumu gereksiz kılar. Yorumlar genelde "neden böyle yaptım" gibi kodun kendisinin açıklayamadığı şeyler için kullanılmalı.

#### 6. Magic Number/String Kullanmama

Kötü:

javascript

```javascript
if (kullanici.rol === 2) { ... }
```

İyi:

javascript

```javascript
const ADMIN_ROLU = 2;
if (kullanici.rol === ADMIN_ROLU) { ... }
```

Kodun içinde anlamsız sabit sayı/metinler yerine isimlendirilmiş sabitler kullanılmalı.

#### 7. Erken Dönüş (Early Return) ile İç İçe Geçmeyi Azaltma

Kötü:

javascript

```javascript
function siparisVer(kullanici) {
    if (kullanici) {
        if (kullanici.aktif) {
            if (kullanici.bakiye > 0) {
                // sipariş işlemi
            }
        }
    }
}
```

İyi:

javascript

```javascript
function siparisVer(kullanici) {
    if (!kullanici) return;
    if (!kullanici.aktif) return;
    if (kullanici.bakiye <= 0) return;
    // sipariş işlemi
}
```

Bu, kodun okunabilirliğini ciddi şekilde artırır.

#### 8. Tutarlı Formatlama

Girinti (indentation), boşluk kullanımı, parantez yerleşimi gibi konularda proje genelinde tutarlı olunmalı. Genelde bir **linter/formatter** (ör. ESLint, Prettier) kullanılarak bu otomatikleştirilir.

#### 9. Hataları Sessizce Yutmamak

Kötü:

javascript

```javascript
try {
    islemYap();
} catch (e) {}
```

İyi:

javascript

```javascript
try {
    islemYap();
} catch (e) {
    console.error("İşlem başarısız:", e);
    throw e; // veya uygun şekilde ele al
}
```

Hataları görmezden gelmek, sorunun nerede olduğunu bulmayı imkansızlaştırır.

### Özet Prensip

Clean Code'un özeti şudur: **Kodunuzu, hiç tanımadığınız biri okuyup kolayca anlayabilecek şekilde yazın.** İsimler açıklayıcı olsun, fonksiyonlar tek iş yapsın, tekrar etmeyin, gereksiz karmaşıklıktan kaçının.

