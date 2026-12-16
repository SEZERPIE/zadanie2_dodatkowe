# Języki obiektowe 2 (Java) – Zadanie 2 (dodatkowe)

Rozbudowa aplikacji z zajęć o zarządzanie encją aktorów (operacje CRUD) w architekturze MVC
ze Spring Boot, Spring Data JPA, Flyway i Thymeleaf. Aktor opisany jest imieniem i nazwiskiem.

## Dodane elementy

| Element | Plik |
|---|---|
| Encja `Actor` | `introduction-app/src/main/java/pl/merito/course/introduction/app/model/Actor.java` |
| Migracja tworząca tabelę `actor` | `introduction-app/src/main/resources/db/migration/V2__Create_actor_table.sql` |
| Repozytorium `ActorRepository` (`CrudRepository`) | `introduction-app/src/main/java/pl/merito/course/introduction/app/repository/ActorRepository.java` |
| Serwis `ActorService`: lista, zapis, wyszukanie po id, usunięcie | `introduction-app/src/main/java/pl/merito/course/introduction/app/service/ActorService.java` |
| Kontroler `ActorController`: lista, dodawanie, edycja, usuwanie | `introduction-app/src/main/java/pl/merito/course/introduction/app/controller/ActorController.java` |
| Widoki: lista, formularz nowego aktora, formularz edycji | `introduction-app/src/main/resources/templates/actor/` |

## Uruchomienie

Wymagania: Java 25, MySQL na `localhost:3306` (użytkownik `root` bez hasła – można zmienić w `application.properties`).

Uruchom klasę `IntroductionAppApplication` w IDE albo z folderu `introduction-app`:

```
./mvnw spring-boot:run
```

Lista aktorów: <http://localhost:8080/actor/>

---

*Poniżej oryginalny opis repozytorium z zajęć, z którego pochodzi kod bazowy.*

# Języki obiektowe 2 (Java)

## Uniwersytet WSB Merito w Poznaniu - Studia II stopnia - Kierunek Informatyka

### Informacje wstępne

Kod znajdujący się w repozytorium został przygotowany jako wsparcie dla zajęć realizowanych na Uniwersytecie WSB Merito w Poznaniu, w ramach Studiów II stopnia na Kierunku Informatyka.

Materiał powinien być wykorzystywany w połączeniu z dodatkowymi wyjaśnieniami, na przykład ze strony Prowadzącego zajęcia.

Kod zawarty w repozytorium służy tylko i wyłącznie do celom edukacyjnych. W szczególności nie powinien być wykorzystywany produkcyjnie z uwagi na zawarte w nim uproszczenia.


### Źródła

Szczegółowe odwołania do źródeł, na bazie których powstawały załączone przykłady, znaleźć można na platformie Moodle oraz w materiałach prezentowanych w trakcie zajęć.

Poniżej wybrane źródła:
* https://spring.io/guides/gs/spring-boot/, VMware, Inc. or its affiliates.
* https://spring.io/guides/gs/serving-web-content/, VMware, Inc. or its affiliates.
* https://spring.io/guides/gs/accessing-data-mysql/, VMware, Inc. or its affiliates.
* https://spring.io/guides/gs/rest-service/, VMware, Inc. or its affiliates.
* https://spring.io/guides/tutorials/rest/, VMware, Inc. or its affiliates.