**React** Meta (Facebook) tarafından geliştirilen, kullanıcı arayüzü (UI) oluşturmaya yarayan açık kaynaklı bir JavaScript kütüphanesidir. Tek Sayfa Uygulamaları (_Single Page Applications - SPA_) geliştirmek için sıkça kullanılır.

**Frontend** Bir web sitesi veya uygulamanın kullanıcı tarafından doğrudan görülen ve etkileşime girilen kısmıdır (_istemci tarafı_). HTML, CSS ve JavaScript teknolojileriyle inşa edilir.

**Component (Bileşen)** Arayüzü bağımsız, yeniden kullanılabilir parçalara bölen yapı taşıdır. Örneğin bir web sitesindeki "Header", "Sidebar" veya "Buton" birer bileşendir.

**JSX (JavaScript XML)** JavaScript içinde HTML benzeri sözdizimi yazmamızı sağlayan bir eklemedir. React bileşenlerinin nasıl görüneceğini tanımlamak için kullanılır.

**Props (Properties)** Bileşenler arasında üst bileşenden (_parent_) alt bileşene (_child_) veri aktarmak için kullanılan salt okunur (_read-only_) parametrelerdir.

**State (Durum)** Bir bileşenin kendi içinde tuttuğu, zamanla değişebilen dinamik verisidir. State değiştiğinde React bileşeni otomatik olarak yeniden işler (_re-render_).

**useState** React Fonksiyonel Bileşenleri içinde `State` tanımlamamızı ve bu durumu güncellememizi sağlayan temel bir Hook'tur.

**useEffect** Bileşenin yaşam döngüsündeki yan etkileri (_side-effects_) yönetmeye yarayan Hook'tur. API'den veri çekme, abonelik başlatma veya DOM müdahaleleri gibi durumlarda kullanılır.

**React Router** React uygulamalarında farklı sayfalar/rotalar (_URL'ler_) arası geçişi sayfa yenilenmeden sağlayan yönlendirme kütüphanesidir.

**Form Yönetimi** Kullanıcıdan alınan form girdilerini (_input, select, checkbox_) React `State`'leri üzerinden kontrol etmek, doğrulamak (_validation_) ve sunucuya göndermektir.

**API’den Veri Çekme** Arka plandaki bir sunucudan (_Backend/REST API_) `fetch` veya `axios` gibi araçlar kullanarak veri talep etme ve dönen veriyi React arayüzünde görüntüleme işlemidir.

**localStorage** Web tarayıcısında verileri key-value (_anahtar-değer_) çiftleri halinde kalıcı olarak saklamaya yarayan bir web depolama mekanizmasıdır. Sayfa yenilense de veriler silinmez.

**Kullanıcıya Hata Mesajı Gösterme** İşlem sırasında bir sorun oluştuğunda (_ör. API çökmesi, hatalı şifre_) bu durumu yakalayıp (_try-catch_) bir state içinde tutarak arayüzde uyarı kutusu veya toast bildirimi şeklinde kullanıcıya bildirmektir.

**Loading Durumu** Veri çekme veya bir işlem devam ederken kullanıcının beklemesi gerektiğini gösteren geçici durumdur. Genellikle bir `loading` state'i (`true/false`) ile yönetilir ve ekranda yüklenme ikonu gösterilir.

**Responsive Tasarım (Duyarlı Tasarım)** Web sitesinin masaüstü, tablet ve mobil gibi farklı ekran boyutlarına ve cihazlara otomatik olarak uyum sağlamasıdır. CSS Media Queries veya Tailwind/Bootstrap gibi kütüphanelerle yapılır.

**Frontend Klasör Yapısı** Genellikle modülerliği ve düzeni sağlamak için belirli standartlara göre organize edilir:

- **`src/`**: Uygulamanın ana kodlarının yer aldığı klasör.
    
    - **`components/`**: Yeniden kullanılabilir küçük bileşenler (_Button, Navbar, Modal_).
        
    - **`pages/`** veya **`views/`**: Yönlendirme (Router) ile erişilen ana sayfalar (_Home, About, Profile_).
        
    - **`assets/`**: Resimler, fontlar ve global stiller.
        
    - **`services/`** veya **`api/`**: API isteklerinin ve dış servislerin yönetildiği dosyalar.
        
    - **`hooks/`**: Özel yazılmış React Hook'ları (_Custom Hooks_).
        
    - **`context/`** veya **`store/`**: Global durum yönetimi dosyaları (_Redux, Context API_).
        
    - **`App.js` / `main.jsx`**: Uygulamanın kök bileşeni ve giriş noktası.