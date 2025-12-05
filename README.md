WorkforceApp 

Salut! Ăsta e proiectul meu personal cu care am învățat să fac un API REST curat și complet în Spring Boot 3.

Ce face aplicația?
- Gestionarea angajaților (HR basic)
- Poți să adaugi, vezi, modifici și ștergi angajați
- Totul se face prin API REST (JSON), deci poate fi folosit ușor cu Postman, React, Flutter, orice.

Ce am pus în el ca să fie "ca la carte":
- Entitate Employee (id, firstName, lastName, email, department)
- DTO-uri separate pentru request și response (nu expun direct entitatea)
- MapStruct pentru mapping automat (zero cod boilerplate)
- Controller cu toate operațiile CRUD
- Validare automată (@Valid, @Email, @NotBlank etc.)
- Exception handler global ca să nu dea niciodată eroare urâtă
- Swagger/OpenAPI integrat – după ce pornești aplicația, intri pe http://localhost:8080/swagger-ui.html și testezi totul direct din browser
- Bază de date H2 in-memory (pornește singură, nu trebuie să instalezi nimic)

Cum pornești proiectul (super simplu):
1. Clonezi repo-ul
2. Deschizi în IntelliJ (sau VS Code)
3. Rulezi clasa WorkforceAppApplication.java (sau mvn spring-boot:run)
4. Gata, rulează pe http://localhost:8080

Endpoint-uri principale:
POST   /api/employees      → creezi angajat
GET    /api/employees      → vezi toți angajații
GET    /api/employees/{id} → vezi unul singur
PUT    /api/employees/{id} → actualizezi complet
DELETE /api/employees/{id} → ștergi

Proiectul e gata de dezvoltare în continuare. Vreau să adaug mai încolo:
- Spring Security + JWT
- PostgreSQL în loc de H2
- Teste mai multe
- Docker
- Frontend simplu în React

Dacă vrei să-l folosești, să-l modifici sau să înveți din el – dă-i bătaie fără probleme!

Mulțumesc că ai ajuns până aici :)
Raul
