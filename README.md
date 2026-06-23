# Currency Converter Mobile Application

Dinamik va real vaqt rejimidagi valyuta kurslarini kuzatish hamda konvertatsiya qilish uchun mo'ljallangan Android mobil ilovasi. Ilova zamonaviy Android dasturlash standartlari va eng so'nggi arxitekturaviy yondashuvlar asosida ishlab chiqilgan.

---

## 🛠 Texnologiyalar (Tech Stack)

Ilovani ishlab chiqishda quyidagi zamonaviy texnologiyalar va kutubxonalardan foydalanilgan:

* **Language:** Kotlin — Android uchun zamonaviy va xavfsiz dasturlash tili.
* **Architecture:** Clean Architecture & MVVM (Model-View-ViewModel) — Kodning sinovchanligi (testability) va kengayuvchanligini ta'minlash uchun.
* **Dependency Injection:** Dagger 2 / Hilt — Modullar o'rtasidagi bog'liqliklarni toza va mustaqil boshqarish uchun.
* **Asynchronous Programming:** Coroutines & Flow — Tarmoq so'rovlarini xavfsiz va samarali bajarish uchun.
* **Network:** Retrofit 2 — API bilan ishlash va JSON ma'lumotlarini yuklash uchun.
* **Jetpack Components:**
    * **Navigation Component:** Ekranlar o'rtasidagi o'tishlarni va xavfsiz argument uzatishni (Safe Args) boshqarish uchun.
    * **LiveData:** UI qatlamini ma'lumotlar o'zgarishidan xabardor qilib turuvchi hayotiy siklga ega (lifecycle-aware) komponent.
    * **ViewBinding:** XML maketlari bilan xavfsiz va tezkor ishlash uchun.
* **Image Loading:** Glide — Bayroqlar va rasmlarni asinxron yuklash hamda keshga saqlash uchun.

---

## 🏗 Arxitektura Strukturasi (Architecture Structure)

Loyiha **Clean Architecture** qonun-qoidalariga mos ravishda 3 ta asosiy qatlamga (layer) ajratilgan:

### 1. Data Layer
* **Repository Pattern:** Ma'lumotlar manbasini (Local/Remote) UI qatlamidan ajratib turadi.
* **Network/API:** Retrofit interfeyslari va tarmoq modullari joylashgan.

### 2. Domain Layer
* **Models:** Biznes mantiqiga tegishli bo'lgan toza ma'lumotlar modellari (`ValyutaData`).
* **UseCases / Repository Interfaces:** Ilovaning asosiy qoidalari va biznes mantiqini o'z ichiga oladi (Hech qanday tashqi kutubxonalarga bog'lanmagan).

### 3. Presenter (UI) Layer
* **Fragments:** Foydalanuvchi interfeysi (XML) va ekranlar ko'rinishi.
* **ViewModels:** Ekranning holatini (State) saqlaydi, biznes mantiqini chaqiradi va LiveData orqali UI qatlamiga ma'lumot uzatadi.

---

## 🚀 Ilovaning Asosiy Imkoniyatlari (Features)

* **Real-time Kurslar:** Markaziy Bank va xalqaro mantiq asosida valyuta kurslarini jonli yangilash.
* **Dinamik Konvertatsiya:** Tepadagi valyutaga qiymat kiritilishi bilan pastdagi yakuniy summaning avtomatik hisoblanishi.
* **Dinamik Popup Menu:** Valyutalarni qulay va tezkor almashtirish uchun dinamik shakllanuvchi menyu tizimi.
* **Dark/Light Mode Moslashuvchanligi:** PopupMenu va interfeys elementlarining tungi va kunduzgi rejimda chiroyli ko'rinishi.

---

## 📸 Skrinshotlar (Screenshots)

| Valyutalar Ro'yxati | Konvertatsiya Sahifasi |
| --- | --- |
| <img src="screenshots/list_screen.png" width="250"/> | <img src="screenshots/detail_screen.png" width="250"/> |

---

## ⚙️ Loyihani Ishga Tushirish (Installation)

Loyihani o'z kompyuteringizda ishga tushirish uchun quyidagi buyruqni terminalda bajaring:

```bash
git clone [https://github.com/SizningUsername/IlovaNomi.git](https://github.com/SizningUsername/IlovaNomi.git)
