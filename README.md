🎓 Student Enrollment & Exam Management System

Bu backend layihəsi, tələbələrin imtahan mərhələlərini rəqəmsal şəkildə idarə etmək üçün hazırlanıb. Əsas məqsəd, birinci imtahandan uğurla keçən tələbələrin ikinci mərhələyə keçidini avtomatlaşdırmaq və giriş üçün unikal QR kod təmin etməkdir.

🛠 Texniki Stek

Sistemin stabil və sürətli işləməsi üçün aşağıdakı texnologiyalardan istifadə olunub:

Core: Java 17 & Spring Boot 3.x

Data: Spring Data JPA & Aiven Cloud PostgreSQL

Security: Spring Security (BCrypt hashing)

Mapper & Tooling: MapStruct, Lombok, Jakarta Validation

Communication: Spring Mail (SMTP integration)





⚙️ Biznes Məntiqi və İş Prosesi (Workflow)
Sistem üç əsas sütun (Student, FirstExam, SecondExam) üzərində qurulub və proses aşağıdakı ardıcıllıqla işləyir:

Təhlükəsiz Qeydiyyat: Tələbə qeydiyyatdan keçərkən şifrələr bazada açıq şəkildə yox, BCrypt alqoritmi ilə hash-lənərək saxlanılır.

Mərhələli Keçid: Birinci imtahan nəticəsi (FirstExam) bazaya daxil edildikdə, sistem balı avtomatik yoxlayır (min. 50 bal) və tələbənin statusunu pass = true olaraq yeniləyir.

Ağıllı Qeydiyyat Sistemi: İkinci imtahana müraciət zamanı sistem bir neçə qoruyucu yoxlanış (check-guards) həyata keçirir:

Auth Check: Email və şifrə düzgündürmü? (401)

Eligibility Check: I imtahandan keçibmi? (403)

Conflict Check: Artıq QR kodu varmı? (409)

QR & Email: Bütün şərtlər ödənildikdə, tələbəyə unikal QR kod linki yaradılır və dərhal email ünvanına göndərilir.


-------------------

----------------



📡 API İstifadəsı (Endpoints)

Layihədəki bütün prosesləri aşağıdakı endpoint-lər vasitəsilə idarə edə bilərsiniz:

1. Yeni tələbə qeydiyyatı

Metod: POST

Ünvan: /api/students/register

Təsvir: Sistemə yeni tələbə əlavə edir. Şifrə avtomatik olaraq BCrypt ilə şifrələnir.

Statuslar: Uğurlu olduqda 201 Created, email artıq mövcud olduqda 409 Conflict.

2. Sistemə giriş (Login)

Metod: POST

Ünvan: /api/students/login

Təsvir: Email və şifrə ilə tələbənin kimliyini doğrulayır.

Statuslar: Giriş uğurlu olduqda 200 OK, məlumatlar yanlış olduqda 401 Unauthorized.

3. Birinci imtahan nəticəsinin daxil edilməsi

Metod: POST

Ünvan: /api/students/{id}/first-exam

Təsvir: Tələbənin ID-si əsasında birinci imtahan balını sistemə yazır. Bal 50-dən yuxarıdırsa, tələbə növbəti mərhələyə keçid hüququ qazanır.

Statuslar: Uğurlu əməliyyatda 200 OK, tələbə tapılmadıqda 404 Not Found.

4. İkinci imtahan üçün qeydiyyat və QR kod

Metod: POST

Ünvan: /api/students/register-second-exam

Təsvir: Tələbə login məlumatları ilə müraciət edir. Əgər birinci imtahandan keçibsə, ona unikal QR kod yaradılır və emailinə göndərilir.

Statuslar: Uğurlu qeydiyyatda 200 OK, login səhvdirsə 401, imtahandan kəsilibsə 403 Forbidden, artıq qeydiyyatı varsa 409 Conflict.

5. İkinci imtahan nəticəsinin daxil edilməsi

Metod: POST

Ünvan: /api/students/{id}/second-exam

Təsvir: Tələbənin ikinci imtahan nəticəsini sistemə daxil edir. Bu endpoint-in işləməsi üçün tələbənin əvvəlcədən ikinci imtahan üçün qeydiyyatı (QR kod tədarükü) olmalıdır.

Statuslar: Uğurlu olduqda 200 OK, tələbə tapılmadıqda 404 Not Found, qeydiyyat yoxdursa 400 Bad Request.


6. Akademik nəticələrin izlənilməsi

Metod: GET

Ünvan: /api/students/{id}/results

Təsvir: Tələbənin adını, soyadını, hər iki imtahan balını və ümumi keçid statusunu bir paketdə qaytarır.

Statuslar: Məlumat tapıldıqda 200 OK, ID yanlış olduqda 404 Not Found.




⚠️ Mərkəzləşdirilmiş Xəta İdarəetməsi

Sistemdə baş verə biləcək bütün texniki və biznes xətaları vahid bir mərkəzdən idarə olunur. Bu, həm təhlükəsizliyi təmin edir, həm də istifadəçiyə (və ya frontend tərəfinə) standart formatda cavab qaytarır:

Custom Exceptions: ResourceNotFoundException, InvalidCredentialsException, EmailAlreadyExistsException kimi özəl xəta tipləri vasitəsilə hər xətaya uyğun düzgün HTTP status kodu (401, 404, 409 və s.) təyin edilir.

Structured Response: Xəta baş verdikdə sistem daxili Java detallarını gizlədir və yalnız xətanın baş vermə vaxtını, status kodunu, mesajı və müraciət olunan yolu (path) JSON formatında təqdim edir.