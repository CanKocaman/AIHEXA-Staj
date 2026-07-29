# React Nedir?

**React**, kullanıcı arayüzü (UI - User Interface) geliştirmek için kullanılan açık kaynaklı bir **JavaScript kütüphanesidir (library)**.

Facebook (Meta) tarafından geliştirilmiştir.

En büyük amacı:

> **Web sayfalarını hızlı, yönetilebilir ve tekrar kullanılabilir hale getirmektir.**

Eskiden web siteleri çoğunlukla HTML dosyaları ile hazırlanıyordu.

Örneğin:

```
<h1>Merhaba</h1>

<button>Tıkla</button>

<p>0</p>
```

Ama kullanıcı sayısı arttıkça uygulamalar karmaşıklaştı.

Örneğin:

- Instagram
- Facebook
- Gmail
- YouTube

Bu tarz sitelerde sayfanın tamamını yeniden yüklemek çok yavaştır.

İşte React burada devreye giriyor.

---

# React neden ortaya çıktı?

Eskiden JavaScript ile DOM'u doğrudan değiştiriyorduk.

Örneğin:

```
document.getElementById("title").innerHTML = "Merhaba";
```

veya

```
let p = document.createElement("p");
document.body.appendChild(p);
```

Bu yöntem küçük projelerde güzeldir.

Ama düşün:

Facebook'ta

- mesaj geliyor
- bildirim geliyor
- arkadaş çevrimiçi oluyor
- yorum ekleniyor
- beğeni geliyor

Hepsi aynı anda oluyor.

DOM'u elle yönetmek çok zorlaşır.

React bunun yerine şöyle der:

> "DOM'u ben yöneteyim."

---

# React bir Framework müdür?

Hayır.

Bu çok sorulan bir sorudur.

React bir

**Library (Kütüphane)**

dır.

Framework değildir.

---

## Library

Sen kontrol edersin.

İstediğin zaman React'i çağırırsın.

```
Program
      |
      |
React'i kullanır.
```

---

## Framework

Framework seni çağırır.

```
Framework
      |
      |
 Programını çalıştırır.
```

Örneğin

Frameworkler:

- Angular
- Django
- ASP.NET MVC
- Spring Boot

React ise

Library'dir.

---

# React'in en önemli fikri

React'in temel mantığı:

> **UI = f(state)**

Yani

Arayüz

=

Verinin fonksiyonudur.

---

Mesela

State:

```
counter = 5
```

React otomatik olarak

```
Sayaç : 5
```

yazar.

Counter

```
6
```

olursa

ekrana

```
Sayaç : 6
```

yazar.

Sen

```
document.getElementById(...)
```

yazmazsın.

React kendisi günceller.

---

# Component Nedir?

React tamamen component mantığıyla çalışır.

Component

=

küçük kullanıcı arayüzü parçasıdır.

Örneğin

YouTube'u düşün.

```
--------------------------------

Logo

Search

Profil

--------------------------------

Video

Video

Video

Video

--------------------------------
```

Aslında bunların hepsi ayrı componenttir.