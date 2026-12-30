# Portfolio backend

Spring Boot API for my portfolio: projects, skills, resume download and a contact form that saves the message and emails me.

Java 21, Spring Boot 4, Spring Data JPA, MySQL.

## Run it

Set these first. None of them belong in the code.

| Variable            | What it is                                        |
| ------------------- | ------------------------------------------------- |
| `DB_PASSWORD`       | Password of your local MySQL `root` user          |
| `MAIL_USERNAME`     | Gmail address that sends the contact emails       |
| `MAIL_APP_PASSWORD` | Gmail app password for that address               |
| `CONTACT_RECIPIENT` | Where contact emails go (optional)                |
| `FRONTEND_URL`      | Site allowed to call the API (optional)           |

Then run `./mvnw spring-boot:run` and open http://localhost:8080/api/projects.
