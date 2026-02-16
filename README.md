# Automatsko testiranje REST API-ja – JSONPlaceholder

## Opis projekta

Ovaj projekt predstavlja jednostavan okvir (framework) za automatsko testiranje REST API-ja koristeći Java programski jezik i REST Assured biblioteku.

Za testiranje je korišten javno dostupan REST API:
https://jsonplaceholder.typicode.com

Projekt je izrađen kao dio laboratorijske vježbe iz kolegija Automatsko testiranje programske podrške.

---

## Korištene tehnologije i alati

- Java 11
- Maven
- TestNG
- REST Assured
- IntelliJ IDEA
- Git / GitHub

---


### BaseTest
Postavlja osnovni URL (baseURI) za sve testove.

### PostTests
Sadrži testne slučajeve za:
- Dohvaćanje svih postova
- Dohvaćanje jednog posta
- Kreiranje novog posta
- Ažuriranje posta
- Brisanje posta
- Parametrizirane testove (DataProvider)

---

## Implementirani testni slučajevi

1. GET /posts – provjera status koda i sadržaja
2. GET /posts/{id} – provjera pojedinačnog zapisa
3. POST /posts – kreiranje novog zapisa
4. PUT /posts/{id} – ažuriranje zapisa
5. DELETE /posts/{id} – brisanje zapisa
6. DataProvider test – dohvat više postova

Ukupno: 8 testova

---

## Kako pokrenuti testove

### Opcija 1 – putem IntelliJ IDEA
Desni klik na projekt → Maven → Lifecycle → test

### Opcija 2 – putem komandne linije

Unutar projektne mape pokrenuti:

mvn clean test


Nakon izvršavanja testova generira se izvješće na lokaciji:

target/surefire-reports/index.html


---

## Izvješća

Projekt koristi Maven Surefire plugin za generiranje izvješća o izvršenim testovima.

Nakon pokretanja testova generira se HTML izvješće koje prikazuje:
- Broj izvršenih testova
- Broj uspješnih testova
- Eventualne greške

