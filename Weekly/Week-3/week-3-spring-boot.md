## 1. Spring Boot Nedir?

Spring Boot, Java ekosisteminde kurumsal arka plan (backend) uygulamaları geliştirmeyi son derece hızlı ve pratik hale getiren açık kaynaklı bir uygulama çatısıdır (framework). Geleneksel Spring'deki karmaşık XML konfigürasyonlarını ortadan kaldırarak oto-yapılandırma (Auto-Configuration) ve gömülü sunucu (Embedded Tomcat) desteği sağlar.

## 2. Backend Nedir?

Backend (Arka Plan), bir yazılım uygulamasının kullanıcı tarafından görünmeyen; veritabanı işlemleri, güvenlik, yetkilendirme, iş mantığı (business logic) ve sunucu tarafı hesaplamalarının yürütüldüğü mutfak kısmıdır.

## 3. REST API Nedir?

REST (Representational State Transfer) mimarisine uygun olarak tasarlanan API'lerdir. İstemci (Frontend) ile Sunucu (Backend) arasında HTTP protokolü üzerinden JSON veya XML formatında veri alışverişi yapılmasını sağlar. Stateless (durumsuz) yapısı sayesinde her istek bağımsızdır.

## 4. Spring Boot Katmanları

- **Controller (Arayüz / Sunum Katmanı):** Dış dünyadan (Frontend) gelen HTTP isteklerini karşılar, parametreleri alır ve ilgili Service katmanına yönlendirir.
    
- **Service (İş Mantığı Katmanı):** Uygulamanın tüm iş kurallarının (şifre doğrulama, mükerrer kayıt kontrolü, hesaplamalar vb.) çalıştırıldığı ana katmandır.
    
- **Repository (Veri Erişme Katmanı):** Veritabanı ile doğrudan iletişim kuran katmandır. Spring Data JPA kullanarak CRUD (Create, Read, Update, Delete) işlemlerini yürütür.
    
- **Entity (Veritabanı Nesnesi):** Veritabanındaki tablolara birebir karşılık gelen Java sınıflarıdır (ORM mapping).
    
- **DTO (Data Transfer Object):** Katmanlar arasında veya Frontend-Backend arasında taşınan verileri sınırlamak ve güvenliği sağlamak için kullanılan veri transfer nesneleridir.
    
- **JPA (Java Persistence API):** Java'da nesne yönelimli kodlar ile ilişkisel veritabanları arasındaki eşlemeyi (ORM) standartlaştıran bir spesifikasyondur.
    
- **Hibernate:** JPA spesifikasyonunu somut olarak uygulayan en popüler ORM kütüphanesidir. Java nesnelerini otomatik olarak SQL sorgularına dönüştürür.
    
- **Maven:** Java projelerinde bağımlılık (dependency) yönetimini, projenin derlenmesini (build) ve paketlenmesini otomatize eden build aracıdır.
    
- **`pom.xml`:** Maven projesinin kalbidir. Projede kullanılan dış kütüphanelerin (Spring Web, JPA, Driver vb.) sürümlerini ve proje ayarlarını tutar.
    
- **`application.properties` / `application.yml`:** Spring Boot uygulamasının port numarası, veritabanı bağlantı adresleri, kullanıcı adı/şifresi ve loglama gibi ortam ayarlarının yapılandırıldığı konfigürasyon dosyalarıdır.
    

## 5. HTTP Metotları

- **GET:** Sunucudan veri okumak/listelemek için kullanılır (Idempotent).
    
- **POST:** Sunucuda yeni bir kaynak/veri oluşturmak için kullanılır.
    
- **PUT:** Sunucudaki var olan bir veriyi tamamen güncellemek için kullanılır.
    
- **DELETE:** Sunucudaki bir veriyi silmek için kullanılır.
    

## 6. HTTP Status Kodları

Status kodları, sunucunun gelen isteğe verdiği yanıtın durumunu gösterir:

- **200 OK:** İstek başarılı oldu ve yanıt döndü.
    
- **201 Created:** İstek başarılı oldu ve sunucuda yeni bir kaynak oluşturuldu (Kullanıcı kayıt oldu vb.).
    
- **400 Bad Request:** İstemci tarafında geçersiz istek (Eksik veya hatalı form verisi).
    
- **401 Unauthorized:** Kimlik doğrulama başarısız veya oturum açılmamış.
    
- **403 Forbidden:** Kimlik doğrulanmış ancak istenen kaynağa erişim yetkisi yok.
    
- **404 Not Found:** İstenen kaynak/endpoint sunucuda bulunamadı.
    
- **500 Internal Server Error:** Sunucu tarafında beklenmeyen bir kod/sistem hatası oluştu.
    

### Backend Hata Mesajı ve Stack Trace Yorumlama

Backend'de bir hata oluştuğunda konsola **Stack Trace** basılır. Stack trace:

1. En üst satırda hatanın türünü (örn: `NullPointerException`, `DataIntegrityViolationException`) ve hata açıklamasını gösterir.
    
2. Alt satırlarda hatanın hangi pakette, hangi sınıfta ve kaçıncı satırda patladığını (`at org.csystem.app.Service.register(Service.java:42)`) adım adım izlemeyi sağlar. Geliştirici kendi yazdığı sınıf satırını bularak sorunu teşhis eder.
    

## 7. Kullanıcı Kayıt Akışı (React $\rightarrow$ Spring Boot $\rightarrow$ DB $\rightarrow$ Frontend)

### Adım Adım Akış:

1. **Kullanıcı Girdisi:** Kullanıcı form ekranında _Ad, Soyad, Email, Şifre_ bilgilerini girer.
    
2. **React Form:** React, form elemanlarını `useState` kancası (hook) ile anlık takip eder. Form gönderildiğinde (submit) bu verileri tek bir JavaScript objesinde toplar.
    
3. **JSON Veri:** React, `fetch` veya `axios` kütüphanesini kullanarak JS objesini `JSON.stringify()` ile JSON formatına çevirir ve `POST /api/v1/auth/register` adresine gövdede (Body) gönderir.
    
4. **Spring Boot Controller:** Request'i `@PostMapping` ve `@RequestBody` annotasyonları ile karşılar. Gelen JSON verisini otomatik olarak `UserRegisterDTO` sınıfına dönüştürür.
    
5. **Service Katmanı:** `UserService`, DTO'yu alır. Şifrenin güçlü olup olmadığını kontrol eder, şifreyi BCrypt ile hash'ler ve veritabanında bu Email ile daha önce kayıt olunup olunmadığını doğrular.
    
6. **Repository Katmanı:** İş kurallarını geçen kullanıcı DTO'su bir `User` Entity nesnesine dönüştürülür ve `UserRepository.save(userEntity)` çağrılır.
    
7. **Database:** Spring Data JPA / Hibernate arkada `INSERT INTO users (...) VALUES (...)` SQL sorgusunu çalıştırır ve veritabanına kayıt yazılır.
    
8. **Response:** Controller, istemciye HTTP `201 Created` status kodu ile birlikte bir başarı yanıtı (`User successfully registered`) döndürür.
    
9. **Frontend Yanıtı:**
    
    - **Başarılı Durum:** React `201` kodunu gördüğünde kullanıcıya _"Kayıt başarılı! Giriş yapabilirsiniz."_ şeklinde yeşil bir bildirim (Toast/Alert) gösterir ve kullanıcıyı login sayfasına yönlendirir.
        
    - **Hatalı Durum (Örn: Email önceden alınmışsa - 400 Bad Request):** React hatayı yakalar (catch) ve kullanıcıya _"Bu e-posta adresi zaten kullanımda."_ şeklinde kırmızı bir hata mesajı basar.

### 1. JPA (Java Persistence API)

#### Nedir?

JPA, Java nesnelerini (POJO/Entity sınıflarını) ilişkisel veritabanı tablolarına eşlemek (mapping) için tanımlanmış bir **spesifikasyondur (standarttır)**. Yani JPA'nın kendisi bir kütüphane/framework değildir — sadece "bu işi şöyle yapmalısınız" diyen bir kurallar bütünüdür (arayüzler, anotasyonlar).

Bunu şuna benzetebilirsiniz: JDBC nasıl "veritabanına nasıl bağlanılır" konusunda bir standartsa, JPA da "nesneler veritabanına nasıl eşlenir (ORM)" konusunda bir standarttır.

#### ORM (Object-Relational Mapping) Nedir?

Veritabanında satır-sütunlardan oluşan tablolar var, Java'da ise nesneler (object) var. Bu ikisi arasında doğal bir uyumsuzluk vardır — buna **"impedance mismatch"** denir. ORM, bu iki dünya arasında köprü kurar:

java

```java
@Entity
@Table(name = "kullanici")
public class Kullanici {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "ad", nullable = false)
    private String ad;
    
    @Column(name = "email", unique = true)
    private String email;
    
    @OneToMany(mappedBy = "kullanici", cascade = CascadeType.ALL)
    private List<Siparis> siparisler;
    
    // getter/setter
}
```

Burada:

- `@Entity` → bu sınıfın bir veritabanı tablosuna karşılık geldiğini söyler
- `@Id` → primary key alanı belirtir
- `@Column` → alan-sütun eşlemesini özelleştirir
- `@OneToMany` → ilişkiyi tanımlar (bir kullanıcının birden çok siparişi olabilir)

#### JPA'nın Temel Bileşenleri

|Kavram|Açıklama|
|---|---|
|**Entity**|Veritabanı tablosuna eşlenen sınıf|
|**EntityManager**|Entity'ler üzerinde CRUD işlemleri yapan ana arayüz|
|**Persistence Context**|EntityManager'ın yönettiği, o an "canlı" olan entity'lerin bulunduğu alan (1. seviye cache gibi düşünülebilir)|
|**JPQL**|SQL'e benzer ama tablo yerine Entity/alan isimleriyle çalışan sorgu dili|
|**EntityManagerFactory**|EntityManager üretir, genelde uygulama başına bir tane olur|

java

```java
// JPQL örneği - SQL değil, Entity isimleriyle çalışır
String jpql = "SELECT k FROM Kullanici k WHERE k.email = :email";
Kullanici kullanici = entityManager.createQuery(jpql, Kullanici.class)
        .setParameter("email", "ornek@mail.com")
        .getSingleResult();
```

#### Önemli: JPA sadece bir arayüzdür, çalışan bir motor değildir

JPA'yı gerçekten çalıştıracak bir **implementasyona (uygulamaya)** ihtiyacınız var. İşte burada Hibernate devreye giriyor.

---

### 2. Hibernate

#### Nedir?

Hibernate, **JPA spesifikasyonunun en yaygın kullanılan implementasyonudur** (uygulamasıdır). Yani siz `@Entity`, `@Id` gibi JPA anotasyonlarını yazarsınız, arka planda gerçek SQL'i üretip veritabanına gönderen ve sonuçları tekrar Java nesnesine çeviren motor Hibernate'dir.

```
   [Sizin Kodunuz]
         |
    JPA (standart/arayüz)
         |
    Hibernate (implementasyon)
         |
    JDBC (düşük seviye veritabanı erişimi)
         |
    Veritabanı (PostgreSQL, MySQL, vb.)
```

Önemli nokta: Hibernate, JPA'dan **daha eski**dir. Aslında JPA standardı oluşturulurken Hibernate'in başarılı özelliklerinden büyük ölçüde ilham alınmıştır. Bu yüzden Hibernate, JPA'nın tüm özelliklerini karşılamanın ötesinde, kendine özgü ekstra özellikler de sunar (JPA'da olmayan `@NaturalId`, `@Formula`, `@Where` gibi anotasyonlar).

#### Hibernate'in Öne Çıkan Özellikleri

**a) Otomatik SQL Üretimi**

java

```java
Kullanici k = new Kullanici();
k.setAd("Ahmet");
entityManager.persist(k);
// Hibernate arka planda şunu üretir:
// INSERT INTO kullanici (ad, email) VALUES (?, ?)
```

**b) Lazy / Eager Loading**

java

```java
@OneToMany(fetch = FetchType.LAZY)  // ilişkili veri, ihtiyaç duyulunca çekilir
private List<Siparis> siparisler;

@ManyToOne(fetch = FetchType.EAGER) // ilişkili veri, hemen çekilir
private Departman departman;
```

Bu, performans açısından kritik bir konudur — gereksiz yere tüm ilişkili tabloları çekmemek için Lazy loading tercih edilir, ama dikkatli kullanılmazsa ünlü **`LazyInitializationException`** hatasına yol açabilir.

**c) Caching (Önbellekleme)**

- **1. seviye cache**: Persistence Context içinde otomatik, kapatılamaz
- **2. seviye cache**: Ehcache/Redis gibi harici sistemlerle entegre edilebilir, opsiyonel

**d) Dirty Checking (Kirli Kontrol)**

java

```java
Kullanici k = entityManager.find(Kullanici.class, 1L);
k.setAd("Yeni İsim");  // sadece nesne üzerinde değişiklik yapıldı
// entityManager.persist() çağırmaya bile gerek yok!
// Transaction commit edildiğinde Hibernate farkı algılar ve UPDATE atar
```

#### JPA vs Hibernate — Kısa Özet

||JPA|Hibernate|
|---|---|---|
|Ne olduğu|Standart/Spesifikasyon|Implementasyon|
|Kod yazarken|Arayüz ve anotasyonlar kullanılır|Arka planda çalışan motor|
|Değiştirilebilirlik|Farklı implementasyonlarla kullanılabilir (EclipseLink, OpenJPA)|Sadece Hibernate'e özel|
|Ekstra özellik|Yok, sadece standart|Var (JPA'nın sunmadığı ekstralar)|

Pratikte Spring Boot projelerinde `spring-boot-starter-data-jpa` bağımlılığını eklediğinizde, arka planda otomatik olarak Hibernate gelir — yani ikisini genelde birlikte, iç içe kullanırsınız.

---

### 3. DTO (Data Transfer Object)

#### Nedir ve Neden Kullanılır?

DTO, katmanlar arasında (özellikle **API/Controller katmanı ile istemci arasında**) veri taşımak için kullanılan, **sadece veri içeren, davranışı olmayan basit bir sınıftır**.

**Temel soru: Neden Entity'yi doğrudan API'de kullanmıyoruz?**

java

```java
// KÖTÜ PRATİK: Entity'yi direkt dışarı vermek
@GetMapping("/kullanici/{id}")
public Kullanici getKullanici(@PathVariable Long id) {
    return kullaniciRepository.findById(id).orElseThrow();
}
```

Bunun sorunları:

1. **Güvenlik açığı**: Entity'de şifre hash'i, dahili sistem alanları gibi hassas veriler olabilir; bunları istemeden dışarı sızdırabilirsiniz.
2. **Lazy Loading hatası**: Entity, JSON'a çevrilirken Hibernate proxy nesneleriyle uğraşır, `LazyInitializationException` riski oluşur.
3. **Sıkı bağlılık (tight coupling)**: Veritabanı yapınızı değiştirdiğinizde API sözleşmeniz de kırılır — halbuki bunlar birbirinden bağımsız olmalı.
4. **Gereksiz veri**: İstemcinin ihtiyacı olmayan alanları da göndermiş olursunuz (performans kaybı).
5. **Circular reference (döngüsel referans)**: `@OneToMany`/`@ManyToOne` ilişkileri JSON serileştirmede sonsuz döngüye girebilir.

#### DTO ile Çözüm

java

```java
// Entity - veritabanı katmanı
@Entity
public class Kullanici {
    @Id private Long id;
    private String ad;
    private String email;
    private String sifreHash;      // dışarı asla çıkmamalı!
    private LocalDateTime kayitTarihi;
    @OneToMany private List<Siparis> siparisler;
}

// DTO - dış dünyaya açılan katman
public class KullaniciDTO {
    private Long id;
    private String ad;
    private String email;
    // sifreHash burada YOK - bilinçli olarak dışarıda bırakıldı
    
    // Constructor, getter/setter
}
```

Controller'da dönüşüm (mapping):

java

```java
@GetMapping("/kullanici/{id}")
public KullaniciDTO getKullanici(@PathVariable Long id) {
    Kullanici entity = kullaniciRepository.findById(id).orElseThrow();
    
    KullaniciDTO dto = new KullaniciDTO();
    dto.setId(entity.getId());
    dto.setAd(entity.getAd());
    dto.setEmail(entity.getEmail());
    
    return dto;  // sadece güvenli/gerekli alanlar dışarı çıkıyor
}
```

Gerçek projelerde bu dönüşümü elle yazmak yerine genelde **MapStruct** veya **ModelMapper** gibi kütüphaneler kullanılır:

java

```java
@Mapper
public interface KullaniciMapper {
    KullaniciDTO toDTO(Kullanici entity);
    Kullanici toEntity(KullaniciDTO dto);
}
```

#### DTO Çeşitleri (Yaygın İsimlendirme Pratiği)

|DTO Tipi|Kullanım Amacı|
|---|---|
|`KullaniciRequestDTO`|İstemciden gelen veri (örn. kayıt formu)|
|`KullaniciResponseDTO`|İstemciye dönen veri|
|`KullaniciSummaryDTO`|Liste görünümünde, az alanlı özet veri|
|`KullaniciDetailDTO`|Detay sayfasında, tüm ilişkili verilerle birlikte|

Bu ayrım, aynı Entity'nin farklı bağlamlarda farklı "şekillerde" gösterilmesine izin verir — Entity sabit kalırken DTO'lar ihtiyaca göre çeşitlenir.

---

### Üçünün Birlikte Çalışması — Tipik Bir Spring Boot Akışı

```
[İstemci/Frontend]
       ↕ (JSON - DTO formatında)
[Controller Katmanı]  → KullaniciDTO alır/döner
       ↕
[Service Katmanı]     → Entity ↔ DTO dönüşümü burada yapılır
       ↕
[Repository Katmanı]  → JPA arayüzünü kullanır (örn. JpaRepository)
       ↕
[Hibernate]            → JPA'yı gerçekleştirir, SQL üretir
       ↕
[Veritabanı]
```

java

```java
@Service
public class KullaniciService {
    
    @Autowired
    private KullaniciRepository repository; // JPA'nın sunduğu arayüz
    
    public KullaniciDTO kullaniciGetir(Long id) {
        Kullanici entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bulunamadı"));
        return mapToDTO(entity);  // Entity -> DTO dönüşümü, dış dünyaya bu gider
    }
    
    private KullaniciDTO mapToDTO(Kullanici entity) {
        return new KullaniciDTO(entity.getId(), entity.getAd(), entity.getEmail());
    }
}
```

### Özet

|Kavram|Katman|Görevi|
|---|---|---|
|**JPA**|Standart/Arayüz|"Nesneler veritabanına nasıl eşlenir" kuralını tanımlar|
|**Hibernate**|Implementasyon|JPA'yı gerçekten çalıştırır, SQL üretir, cache/lazy loading yönetir|
|**DTO**|Veri taşıma nesnesi|Entity'yi dış dünyadan izole eder, güvenlik ve esneklik sağlar|

Bu üçü birlikte, **katmanlı mimari (layered architecture)** prensibinin somut bir örneğidir: veritabanı detayları (JPA/Hibernate) ile dış dünyaya sunulan veri şekli (DTO) birbirinden ayrıştırılır, böylece biri değiştiğinde diğeri kırılmaz.