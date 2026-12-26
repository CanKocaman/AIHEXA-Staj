# AIHEXA Kurs Modülü

Java 21 ve Spring Boot 4.0.10 REST API. PostgreSQL, Spring Data JPA, Flyway, Bean Validation,
SLF4J/Logback; testlerde JUnit 5, Mockito ve AssertJ kullanılır.

## Çalıştırma (PowerShell)

JDK 21 veya üzeri, Maven 3.6.3+ ve PostgreSQL gerekir. `mvn -version` çıktısındaki Java sürümünü kontrol edin.
Maven Java 8 kullanıyorsa `$env:JAVA_HOME` değerini kurulu JDK 21+ klasörüne ayarlayın.

Bu klasörde:
```powershell
$env:DB_PASSWORD = 'yerel-veritabani-parolaniz'
docker compose up -d
mvn test
mvn spring-boot:run
```

Docker isteğe bağlıdır. Mevcut PostgreSQL için `aihexa` veritabanını ve kullanıcısını oluşturun;
`DB_URL`, `DB_USERNAME`, `DB_PASSWORD` ortam değişkenlerini ayarlayın.
Varsayılan URL: `jdbc:postgresql://localhost:5432/aihexa`, kullanıcı: `aihexa`.
Flyway başlangıçta şemayı kurar, Hibernate şemayı doğrular. Unit testler veritabanı gerektirmez.

## Web arayüzü

Uygulama çalışırken http://localhost:8080 adresini açın. Arayüz Spring Boot tarafından
sunulur; ayrıca Node.js kurulumu veya frontend derlemesi gerekmez.

- Üst sekmelerden güncel, gelecek, tamamlanan kurslara ve kurs isteklerine geçilir.
- Yeni kurs oluşturulabilir, kartlardan mevcut kurslar düzenlenebilir.
- Kurs istekleri oluşturulabilir, durumlarına göre filtrelenebilir, onaylanabilir veya reddedilebilir.
- Listelerde sayfalama, boş liste, yüklenme ve bağlantı hatası görünümleri vardır.
- Sekmeler sağ/sol ok ve Home/End tuşlarıyla kullanılabilir; arayüz mobil ekranlara uyumludur.

Kaynaklar: [HTML](src/main/resources/static/index.html),
[CSS](src/main/resources/static/styles.css), [JavaScript](src/main/resources/static/app.js).
Arayüz gerçek API verisini kullanır; PostgreSQL ve uygulama çalışıyor olmalıdır.

## API

| Metot | Yol | İşlem |
|---|---|---|
| GET | /api/courses?period=CURRENT | Güncel kurslar |
| GET | /api/courses?period=UPCOMING | Gelecek kurslar |
| GET | /api/courses?period=COMPLETED | Tamamlanan kurslar |
| GET | /api/courses | Tüm kurslar |
| GET | /api/courses/{id} | Kurs detayı |
| POST | /api/courses | Kurs oluştur |
| PUT | /api/courses/{id} | Kursu güncelle |
| GET | /api/course-requests?status=PENDING | İstekleri filtrele |
| GET | /api/course-requests/{id} | İstek detayı |
| POST | /api/course-requests | İstek oluştur |
| PATCH | /api/course-requests/{id}/status | Onayla veya reddet |

Liste uçları `page=0&size=20` kabul eder (size: 1–100), id azalan sırada döner.
İsteklerde status filtresi verilmezse tüm durumlar listelenir.

Kurs oluşturma/güncelleme JSON:
```json
{
  "title": "Java ve Spring Boot",
  "description": "REST API ve PostgreSQL eğitimi",
  "startDate": "2027-01-10",
  "endDate": "2027-02-10"
}
```

İstek oluşturma JSON:
```json
{"title": "Docker eğitimi", "description": "Konteyner ve Compose öğrenmek istiyorum"}
```

Karar JSON: `{"status":"APPROVED"}` veya `{"status":"REJECTED"}`.

Örnek:
```powershell
$body = @{ title = 'Java'; description = 'Spring Boot'; startDate = '2027-01-10'; endDate = '2027-02-10' } | ConvertTo-Json
Invoke-RestMethod http://localhost:8080/api/courses -Method Post -ContentType 'application/json' -Body $body
Invoke-RestMethod 'http://localhost:8080/api/courses?period=UPCOMING'
```

## İş kuralları ve tasarım

- Europe/Istanbul tarihine göre başlangıç ve bitiş günleri dahil kurs CURRENT olur.
  Başlamayan kurs UPCOMING, bitmiş kurs COMPLETED olur; durum zamanla otomatik hesaplanır.
- Bitiş başlangıçtan önce olamaz. Aynı gün başlayan/biten kurs geçerlidir.
- İstek PENDING başlar; bir kez APPROVED veya REJECTED yapılabilir. Onay otomatik kurs oluşturmaz;
  tarihleri belirlenen kurs ayrıca oluşturulur.
- Entity → Repository → Service → Controller katmanları; API DTO'ları entity'lerden ayrıdır.
- [Course](src/main/java/com/aihexa/course/Course.java) içindeki elle yazılmış Builder,
  [CourseService](src/main/java/com/aihexa/course/CourseService.java) içinde zincirleme kullanılır:
  `Course.builder().title(...).description(...).startDate(...).endDate(...).build()`.
- Güncellemeler transaction içinde JPA dirty checking ile kaydedilir. @Version eşzamanlı değişiklikleri
  denetler; çakışma HTTP 409 döner.
- Doğrulama hatası 400, bulunamayan kayıt 404, tekrar karar 409 döner. Hatalar ProblemDetail biçimindedir.
- SLF4J parametreli logları konsola ve logs/aihexa-course.log dosyasına yazar.
  Dosyalar 10 MB sınırında döner, 14 günlük geçmiş saklanır. Başlık/açıklama/parola loglanmaz.
- Kimlik doğrulama bu modülde yoktur; arayüz ve uçlar yerel geliştirme için açıktır.

## Testler

`mvn test`: Builder, tarih sınırları ve İstanbul saat dilimi, oluşturma/güncelleme,
filtreleme, bulunamayan kayıt, istek durum geçişleri, DTO doğrulaması ve sayfalama.
Bunlar unit testlerdir; gerçek PostgreSQL bağlantısı ve Flyway migration için çalışan
PostgreSQL üzerinde ayrıca uygulama başlangıcı doğrulanmalıdır.
