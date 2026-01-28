# Aplikacja Fullstack Angular i SpringBoot - Projekt Zaliczeniowy AWRSP

## :fire: Projekt zaliczeniowy w Java i TypeScript, imitujący serwis kurierski / z paczkomatami :fire:
Głównym zadaniem aplikacji jest danie użytkownikowi możliwości nadania, 
odbierania i monitorowania stanu przesyłek wysłanych do paczkomatów.
Obie części aplikacji zostały podzielone technicznie, backend ze
względu na warstwy, frontend zaś ze względu na to czym są poszczególne 
komponenty. Aplikację można uruchomić za pomocą Dockera :whale:.

## :hammer_and_wrench: Stos technologiczny :hammer_and_wrench:
* Backend: Java :coffee: i SpringBoot :leaves:
* Frontend: TypeScript / Angular :a:
* Baza danych: PostgreSQL :elephant:
* Konteneryzacja: Docker :whale:

## :desktop_computer: Jak uruchomić aplikację na swojej maszynie? :desktop_computer:
1. Sklonuj repozytorium: 
   * ``git clone https://github.com/kr5ture-edu/lab-prog-awrsp-winter-2025-2026-assessment-project-gr-8.git``
2. Zbuduj backend z uzyciem Maven:
   * ``cd backend``
   * ``./mvnw clean package -DskipTests``
   * ``cd ..``
3. Uruchom całą aplikację przez docker-compose:
   * ``docker-compose up -d --build ``
4. Wpisz adres aplikacji webowej w przeglądarkę:
   * ``localhost:4200``

## :rocket: Użycie :rocket:
Aplikacja zawiera kilka funkcjonalności:

* Nadanie przesyłki o wybranych parametrach do wybranego, z listy dostępnych, paczkomatu
* Odebranie przesyłki
* Sprawdzenie aktualnego stanu przesyłki
* Przekierowanie paczki do innego paczkomatu

#### Główna strona aplikacji
![Strona główna aplikacji](/screenshots/main-page.png)

#### Formularz nadania przesyłki
![Formularz_nadania_przesyłki](/screenshots/send-form.png)

#### Ekran informacji o przesyłce
![Ekran_informacji_o_przesyłce](/screenshots/tracker-info.png)

#### Ekran przekierowania paczki z wyborem paczkomatów
![Ekran_przekierowania](/screenshots/redirect-page.png)
![Ekran_przekierowania_wybrana_skrytka](/screenshots/redirect-page-locker-clicked.png)


## Autor :pencil:
Adam Nowak