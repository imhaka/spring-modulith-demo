1. Proje Yapısını Kurma ve Gösterme (2-3 dakika)

Spring Boot projesini başlat (start.spring.io'dan veya mevcut proje).
Package-by-feature yapısını göster:textcom.example.myapp
├── Application.java          (main class)
├── order                     ← Application Module
├── inventory
├── notification
├── customer
└── shared / common
Her modülün kendi içinde domain, application, infrastructure gibi katmanları olabileceğini ama Spring Modulith'in package bazlı modül tanıdığını vurgula.
@SpringBootApplication sınıfını göster.

Dikkat: Modüller doğrudan ana package'ın altındaki paketler oluyor. Bunu canlıda oluştur.
2. Modül Tanımlama ve API'leri Açığa Çıkarma (3-4 dakika)

Bir modülde provided interface (dışarıya açılan API) oluştur:
OrderApi interface'i (root package'ında, yani order klasörünün direkt altında).
OrderService bu interface'i implement etsin.

@NamedInterface anotasyonunu göster (sadece belirli interface'leri dışarı açmak için).
Diğer modüllerin (inventory gibi) sadece bu API'yi gördüğünü, internal sınıflara (domain altındaki) erişemediğini vurgula.

Bu kısım çok kritik: "Bakın, compile-time'da bile yanlış bağımlılık engelleniyor" diyebilirsin.
3. Modül Doğrulama (Verification) — En Etkileyici Kısım! (2-3 dakika)

ApplicationModules.of(Application.class) ile modülleri yükle.
modules.verify() çağır ve kasıtlı bir bağımlılık ihlali yap (örneğin inventory'den order'ın internal sınıfına eriş).
Testin patladığını canlı göster → "Spring Modulith burada mimariyi koruyor, cycle veya unwanted dependency buluyor."
CI/CD'ye nasıl ekleneceğini kısaca söyle.

Bu kısım izleyiciyi en çok etkileyen yerlerden biri.
4. Modüller Arası İletişim (En Önemli Demo Kısmı — 5-7 dakika)
İki şekilde göster:
a. Synchronous (Direct Call)

Bir modül diğer modülün ExternalApi interface'ini inject etsin.
@NamedInterface ile sınırlandırılmış erişimi göster.

b. Asynchronous (Event-Driven) — Mutlaka göster!

ApplicationEventPublisher ile OrderCreatedEvent yayınla.
@ApplicationModuleListener anotasyonu ile dinleyici modülde (inventory veya notification) yakala.
Event'lerin transactional olduğunu ve outbox pattern'e gerek kalmadığını vurgula.
Farklı transaction'larda çalıştığını göster (bir modül başarısız olursa diğerini etkilememesi).

Bonus: spring-modulith-events ile event publication registry'yi göster (event'lerin persisted olmasını).
5. Modül Bazlı Integration Test (2 dakika)

@ApplicationModuleTest anotasyonunu göster.
Sadece bir modülü (order modülü) test et, diğer modüller mock'lanıyor.
Slice testing'in ne kadar kolaylaştığını vurgula.

6. Dokümantasyon ve Görselleştirme (1-2 dakika)

Documenter ile C4 diagram veya PlantUML üret.
new Documenter(modules).writeDocumentation();
Canlıda diagram'ın oluştuğunu göster (AsciiDoc veya PNG).
"Kod değişince dokümantasyon da otomatik güncelleniyor" diye ekle.

7. Observability / Production-Ready Özellikler (Opsiyonel, zaman kalırsa)

Actuator ile module-level metrics.
spring-modulith-observability ile module interaction'larını izleme.
Eğer zamanın varsa kısa göster.

Genel Tavsiyeler (Sunum Akışı İçin)

Önerilen Demo Uygulaması: Basit bir Order → Inventory → Notification akışı.
Sipariş oluşturuluyor → Event → Inventory azalıyor → Event → Notification gidiyor.

Karşılaştırma yap: Klasik monolith vs Modulith vs Microservices (zaman/maliyet/kompleksite).
En sık vurgulanan faydalar:
Loose coupling + strong boundaries
Domain-driven module'lar
Kolay test ve observability
Microservices'e geçişi kolaylaştırır (her modül ileride ayrı servise çıkabilir)


Ekstra İpuçları

IntelliJ Spring Modulith plugin'ini göster (modül bağımlılıklarını görselleştiriyor).
@Modulithic anotasyonunu (advanced package arrangement için) kısaca değin.
En son versiyonu kullan (şu an 2.x serisi).