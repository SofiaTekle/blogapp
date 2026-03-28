# BloggApp

En enkel bloggapplikation byggd med **Spring Boot**, **Thymeleaf**, **Bootstrap** och **PostgreSQL**.  
Applikationen låter användare skapa och läsa blogginlägg, med stöd för att söka på författare.

## Funktioner

- Skapa nya blogginlägg
- Visa och lista alla blogginlägg
- Sök blogginlägg efter författare
- Formulärvalidering med feedback vid fel
- Responsiv design med Bootstrap

## Tekniker

- **Backend:** Spring Boot, Spring Data JPA, PostgreSQL
- **Frontend:** Thymeleaf, Bootstrap
- **Byggverktyg:** Maven
- **Validering:** Jakarta Bean Validation
- **Versionshantering:** Git

## Installation och körning

Projektet kan köras utan extern databas med en inbyggd H2-databas.  
All data raderas när applikationen startas om.

H2 Console finns tillgänglig på:  
http://localhost:8080/h2-console

1. Klona repot:

```bash
   git clone https://github.com/SofiaTekle/blogapp.git
```

2. Starta applikationen:

```bash
   mvn spring-boot:run
```

3. Öppna i webbläsaren:  
   http://localhost:8080/blog