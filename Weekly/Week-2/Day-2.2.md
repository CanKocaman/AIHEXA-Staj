## 1. Spring’in Temel Felsefesi ve Çekirdek Özellikleri

Spring'in bu kadar yaygın kullanılmasının ana sebebi, geliştiricilerin altyapı işleriyle (boilerplate kodlar) vakit kaybetmeyip doğrudan **iş mantığına (business logic)** odaklanmasını sağlamaktır.

### A. Dependency Injection (DI) ve Inversion of Control (IoC)

Spring'in kalbinde **IoC (Kontrolün Tersine Çevrilmesi)** prensibi yatar. Normalde bir sınıf başka bir sınıfa ihtiyaç duyduğunda onu kendisi oluşturur (`new` anahtar kelimesiyle). Spring'de ise nesnelerin yaşam döngüsünü ve bağımlılıklarını Spring'in **IoC Container**'ı yönetir.

- **Bağımlılık Enjeksiyonu (DI):** Bir sınıfın ihtiyaç duyduğu diğer nesneler, Spring tarafından o sınıfa dışarıdan verilir (enjekte edilir). Bu sayede kodlar daha modüler, esnek ve test edilebilir hale gelir.
    

### B. Aspect-Oriented Programming (AOP)

Uygulamanın birçok yerinde ortak olarak kullanılan işlevleri (loglama, güvenlik, işlem yönetimi/transaction management vb.) ana iş mantığından ayırmayı sağlar. Böylece kod tekrarı önlenir.

## 2. Spring Ekosisteminin Önemli Modülleri

Spring, ihtiyacınıza göre projenize ekleyebileceğiniz modüllerden oluşur:

- **Spring MVC:** Web uygulamaları ve RESTful API'ler geliştirmek için kullanılan Model-View-Controller mimarisindeki modüldür.
    
- **Spring Data (JPA/Hibernate):** Veritabanı işlemlerini son derece basitleştirir. SQL yazmadan, hazır metodlar veya method isimleri üzerinden veritabanı sorguları çalıştırmanızı sağlar.
    
- **Spring Security:** Uygulamanızın kimlik doğrulama (authentication) ve yetkilendirme (authorization) süreçlerini (OAuth2, JWT, Session vb.) yöneten gelişmiş güvenlik modülüdür.
    
- **Spring Cloud:** Mikroservis mimarisiyle çalışan sistemlerde; servis keşfi (Service Discovery), yük dengeleme (Load Balancing) ve yapılandırma yönetimi (Config Server) gibi ihtiyaçları karşılar.
    

## 3. Spring Boot Nedir? (Neden Bu Kadar Popüler?)

Geleneksel Spring kullandığınızda, karmaşık XML yapılandırmaları ve sunucu (Tomcat gibi) ayarlarıyla uğraşmanız gerekirdi. **Spring Boot**, bu zorluğu ortadan kaldırmak için çıkarılmıştır.

- **Oto-Yapılandırma (Auto-Configuration):** Projenizdeki bağımlılıklara bakarak mantıklı varsayılan ayarları otomatik yapar.
    
- **Gömülü Sunucu (Embedded Server):** İçi kurulu bir Tomcat veya Jetty sunucusuyla gelir. Uygulamayı harici bir sunucuya kurmaya gerek kalmadan doğrudan `.jar` dosyası olarak çalıştırabilirsiniz.
    
- **Starter Bağımlılıkları:** İhtiyacınız olan kütüphaneleri (örneğin web geliştirme için `spring-boot-starter-web`) tek bir paket halinde projenize eklemenizi sağlar.
    

## 4. Örnek Bir REST Controller (Spring Boot)

Spring Boot ile basit bir API uç noktası (endpoint) oluşturmak şu kadar kolaydır:

Java

```
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Spring Boot dünyasına hoş geldiniz!";
    }
}
```

## Avantajları Özetle

- **Ölçeklenebilirlik:** Küçük bir tekil (monolitik) uygulamadan binlerce mikroservise kadar her ölçekte çalışır.
    
- **Geniş Topluluk:** Karşılaşabileceğiniz neredeyse tüm sorunların çözümü internette mevcuttur.
    
- **Kolay Test Edilebilirlik:** IoC yapısı sayesinde birim (unit) ve entegrasyon testleri yazmak çok pratiktir.