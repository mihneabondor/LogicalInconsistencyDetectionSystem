# Date de test — MongoDB (9 colecții)

Fiecare fișier `.json` corespunde unei colecții MongoDB și poate fi importat direct:

```bash
mongoimport --db=universitate --collection=studenti --file=studenti.json --jsonArray
mongoimport --db=universitate --collection=studenti_audit --file=studenti_audit.json --jsonArray
mongoimport --db=universitate --collection=conturi_biblioteca --file=conturi_biblioteca.json --jsonArray
mongoimport --db=universitate --collection=imprumuturi_biblioteca --file=imprumuturi_biblioteca.json --jsonArray
mongoimport --db=universitate --collection=camere --file=camere.json --jsonArray
mongoimport --db=universitate --collection=cazari --file=cazari.json --jsonArray
mongoimport --db=universitate --collection=cereri_cazare --file=cereri_cazare.json --jsonArray
mongoimport --db=universitate --collection=taxe_camin --file=taxe_camin.json --jsonArray
mongoimport --db=universitate --collection=burse --file=burse.json --jsonArray
```

Câmpurile `_comentariu` sunt doar documentație pentru tine — șterge-le înainte de a popula ontologia OWL din Java, ca să nu ajungă ca literal necunoscut în individul OWL (sau pur și simplu ignoră-le în mapper).

## Mapare caz → student → date relevante

| # | Anomalie | Student cheie | Unde e "dovada" |
|---|---|---|---|
| 1 | Exmatriculat + împrumut nereturnat | `id_student=3` (Radu Andrei) | `studenti.status_academic="Exmatriculat"` + `imprumuturi_biblioteca` (id_imprumut=3) cu `data_retur=null` |
| 2 | Absolvent + restanță cămin | `id_student=4` (Dumitrescu Elena) | `studenti.status_academic="Absolvent"` + `taxe_camin` (id_taxa=2) `suma_restanta=450` |
| 3 | Cazat fără cerere aprobată | `id_student=5` (Constantin Mihai) | `cazari` (id_cazare=2) există, dar niciun document în `cereri_cazare` cu `id_student=5` |
| 4 | Cont bibliotecă activ + retras | `id_student=6` (Iliescu Bogdan) | `studenti.status_academic="Retras"` + `conturi_biblioteca.status_cont="Activ"` |
| 5 | Cameră supraocupată | `id_student=7,8,9` | toți trei au `id_camera=3` în `cazari`, dar `camere` (id_camera=3) are `capacitate=2` → 3 ocupanți > 2 |
| 6 | An 2 fără istoric an 1 | `id_student=10` (Marin Cristian) | `studenti.an_studiu=2`, dar niciun document în `studenti_audit` cu `id_student=10, an_studiu=1` |
| 7 | Returnare fără împrumut sursă | `id_student=13` (Vasilescu Ioana) | `imprumuturi_biblioteca` (id_imprumut=4): `data_retur` completată, dar `data_imprumut=null` |
| 8 | Bursă socială fără reducere cămin | `id_student=11` (Barbu Alexandra) | `burse` (id_bursa=1) `tip_bursa="Sociala"` + `cazari` (id_cazare=6) `discount=0` |
| 9 | Împrumut de la non-student | `id_student=999` | `imprumuturi_biblioteca` (id_imprumut=5) are `id_student=999`, care nu există în `studenti` |
| 10 | Bursă performanță + medie < 7 | `id_student=12` (Toma Paul) | `burse` (id_bursa=2) `tip_bursa="Performanta"` + `studenti.medie=6.50` |

## Studenți de control (fără anomalii, pentru teste negative)

- `id_student=1` (Popescu Ion) — istoric complet, împrumut returnat la timp, cazare cu cerere aprobată
- `id_student=2` (Ionescu Maria) — istoric complet cu an 1, bursă de performanță cu medie peste prag (9.10)

Testează întotdeauna reasoner-ul și pe acești doi, ca să confirmi că sistemul **nu** raportează fals-pozitive.

## Notă despre schema flexibilă (MongoDB)

Spre deosebire de SQL, MongoDB nu impune FK, deci Cazul 9 (împrumut de la un `id_student` inexistent) funcționează "din oficiu" — nu trebuie dezactivată nicio constrângere, cum ar fi fost necesar în SQL. Verificarea rămâne strict în sarcina reasoner-ului/aplicației, exact cum ai discutat.

## Pasul următor

Fiecare rând din tabelul de mai sus se traduce direct într-o clasă definită OWL (`AnomalieX ≡ ...`), populată din acești indivizi Mongo prin adaptorul Java. Dacă vrei, putem scrie împreună axiomele Manchester Syntax pentru fiecare din cele 10 cazuri, pornind exact de la aceste date.
