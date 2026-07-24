## Git ve GitHub Nedir?

### Git (Versiyon Kontrol Sistemi)

Git, bilgisayarınızda (yerelde) çalışan bir **Versiyon Kontrol Sistemi'dir (VCS)**. Projenizdeki dosyaların zaman içindeki değişimlerini adım adım kaydeder.

- **Neden kullanılır?** Projenizde bir hata yaptığınızda kodun 3 gün önceki çalışan haline tek komutla dönebilirsiniz. Yeni bir özellik denerken ana kodunuzu bozmadan ayrı bir kulvarda (**branch**) çalışabilirsiniz.
### GitHub (Bulut Depolama ve İş Birliği Platformu)

GitHub, Git kullanarak kaydettiğiniz projeleri internet üzerinde saklamanızı, yönetmenizi ve diğer yazılımcılarla paylaşmanızı sağlayan **web tabanlı bir bulut servisidir**.

- **Neden kullanılır?** Kodlarınızın yedeği bulutta durur, farklı bilgisayarlardan erişebilirsiniz ve dünyanın herhangi bir yerindeki ekip arkadaşınızla aynı proje üzerinde çakışmadan çalışabilirsiniz.
    

> ☁️ **Benzetme:** Git projeleriniz için tasarlanmış gelişmiş bir **Google Drive** veya **Dropbox** gibidir.

```Bash
# Projedeki anlık durumu gösteri (Hangi dosyalar değişti, hangileri takibe alındı?) 
  git status 
# Belirtilen dosyayı hazırlık alanına (Staging Area) ekler 
  git add dosya_adi.txt 
# Tüm değişen/yeni dosyaları hazırlık alanına ekler 
  git add . 
# Hazırlık alanındaki dosyaları anlamlı bir mesajla kalıcı olarak kaydeder (Save Noktası) 
  git commit -m "Kullanıcı giriş ekranı arayüzü tamamlandı"
```

```Bash
# Yerel projenizi bir GitHub deposuna (repository) bağlar
git remote add origin https://github.com/kullanici-adi/proje-adi.git

# Yereldeki commit'lerinizi GitHub'daki main (veya master) dalına yükler
git push -u origin main

# GitHub'daki en güncel kodları bilgisayarınıza indirir ve birleştirir
git pull

# GitHub'daki değişiklikleri kontrol eder ama henüz yerel kodlarınızla birleştirmez
git fetch
```

**Yeni Branch'i GitHub'a Pushlayın:**-u (upstream) parametresi.

Bu branch **GitHub'da henüz var olmadığı için**, Git'e bu dalı uzak sunucuda (origin) oluşturmasını ve yerel dalınızla ilişkilendirmesini söylemeniz gerekir:



```
git push -u origin feature/kullanici-profil
```



```bash
git diff
```

Dosyalarda tam olarak neyin değiştiğini satır satır gösterir.

## Postman ile API Test

Postman, API'lere (uygulama programlama arayüzü) istek göndermenizi, yanıtları incelemenizi ve testleri otomatikleştirmenizi sağlayan bir araçtır.

### Temel Kavramlar

**API nedir?** İki yazılımın birbiriyle konuşma şeklidir. Örneğin bir mobil uygulama, sunucudan veri çekmek için bir API'ye istek gönderir.

**HTTP Metodları:**

- `GET` – Veri okuma/getirme (örn. kullanıcı listesini getir)
- `POST` – Yeni veri oluşturma (örn. yeni kullanıcı ekle)
- `PUT` / `PATCH` – Mevcut veriyi güncelleme
- `DELETE` – Veri silme

### Postman'de İstek Oluşturma

1. **Yeni istek (Request) oluşturun**
    - Metodu seçin (GET, POST, vb.)
    - URL'yi girin: `https://api.ornek.com/users`
2. **Headers (Başlıklar) ekleme**

```
Content-Type: application/json
Authorization: Bearer <token>
```

Bu, sunucuya isteğin formatını ve kimlik bilgilerini bildirir.

3. **Body (Gövde) ekleme** — POST/PUT isteklerinde veri göndermek için:

json

```json
{
  "ad": "Ahmet",
  "email": "ahmet@ornek.com"
}
```

4. **Parametreler**
    - **Query Params:** URL'ye eklenir → `?sayfa=2&limit=10`
    - **Path Params:** URL içinde değişken → `/users/:id` → `/users/5`

### Yanıtları İnceleme

İstek gönderdikten sonra Postman şunları gösterir:

- **Status Code:** `200 OK`, `201 Created`, `400 Bad Request`, `401 Unauthorized`, `404 Not Found`, `500 Internal Server Error`
- **Response Body:** Genellikle JSON formatında dönen veri
- **Response Time:** İsteğin ne kadar sürdüğü
- **Headers:** Sunucudan dönen ek bilgiler

