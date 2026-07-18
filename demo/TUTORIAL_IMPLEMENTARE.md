# Tutorial: Implementarea Detectării Inconsistențelor cu OWL API

Acest tutorial explică pas cu pas cum să implementezi detectarea inconsistențelor logice folosind OWL API și HermiT reasoner.

## Cuprins
1. [Arhitectura Sistemului](#arhitectura-sistemului)
2. [Cazuri Deja Implementate](#cazuri-deja-implementate)
3. [Cum să Implementezi un Caz Nou](#cum-să-implementezi-un-caz-nou)
4. [Implementare CAZ 1: Exmatriculat cu Împrumut](#implementare-caz-1)
5. [Implementare CAZ 2: Absolvent cu Restanță](#implementare-caz-2)
6. [Implementare CAZ 3: Cazat fără Cerere](#implementare-caz-3)
7. [Implementare CAZ 4: Cont Activ Student Retras](#implementare-caz-4)
8. [Implementare CAZ 6: An 2 fără Istoric An 1](#implementare-caz-6)
9. [Implementare CAZ 8: Bursă Socială fără Discount](#implementare-caz-8)
10. [Implementare CAZ 10: Bursă Performanță Medie Mică](#implementare-caz-10)
11. [Testarea Implementării](#testarea-implementării)

---

## Arhitectura Sistemului

```
┌─────────────────────────────────────────────────────────────────┐
│                         MongoDB                                 │
│  (studenti, imprumuturi, camere, cazari, burse, taxe, etc.)     │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                       MAPPERE                                   │
│  StudentMapper, ImprumutMapper, CameraMapper, etc.              │
│  - Transformă entități MongoDB → Indivizi OWL                   │
│  - Detectează inconsistențe simple (CAZ 5, 7, 9)                │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                      ONTOLOGIE OWL                              │
│  - Clase: Student, Imprumut, Camera, etc.                       │
│  - Subclase: StudentActiv, StudentExmatriculat, etc.            │
│  - Proprietăți: areImprumut, areCazare, medie, etc.             │
│  - Axiome de inconsistență (CAZ 1, 2, 3, 4, 10)                 │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                    HermiT REASONER                              │
│  - Inferă clase pentru indivizi                                 │
│  - Detectează inconsistențele bazate pe axiome OWL              │
└─────────────────────────────────────────────────────────────────┘
```

### Două Tipuri de Detectare

1. **Detectare prin Axiome OWL (Reasoner)** - pentru cazuri care pot fi exprimate în logică OWL:
   - CAZ 1, 2, 3, 4, 10
   - Definești o clasă de echivalență în `InconsistencyClassDefinitions.java`
   - Reasoner-ul găsește automat indivizii care aparțin clasei

2. **Detectare prin Mapper (Cod Java)** - pentru cazuri care necesită calcule/agregări:
   - CAZ 5, 6, 7, 8, 9
   - Verifici condiția direct în mapper când mapezi entitatea
   - Adaugi mesajul în lista de inconsistențe

---

## Cazuri Deja Implementate

| Caz | Tip | Fișier Principal | Status |
|-----|-----|------------------|--------|
| 5 | Mapper | `CameraMapper.java` | ✅ Complet |
| 7 | Mapper | `ImprumutMapper.java` | ✅ Complet |
| 9 | Mapper | `ImprumutMapper.java` | ✅ Complet |

---

## Cum să Implementezi un Caz Nou

### Pasul 1: Decide Tipul de Detectare

**Folosește Axiome OWL când:**
- Condiția implică relații între entități (ex: "student care ARE împrumut")
- Condiția implică apartenența la o clasă (ex: "student EXMATRICULAT")
- Nu necesită calcule numerice complexe

**Folosește Mapper când:**
- Necesită agregare (ex: numără ocupanții unei camere)
- Necesită verificarea existenței (ex: student inexistent)
- Necesită comparații cu date externe (ex: verifică dacă există istoric)

### Pasul 2: Creează Mapper-ul (dacă nu există)

```java
// Structura de bază a unui mapper
@Slf4j
@Component
@RequiredArgsConstructor
public class NumeMapper implements OWLIndividualMapper<Entitate> {

    private final OWLDataFactory dataFactory;
    private final List<String> detectedInconsistencies = new ArrayList<>();

    @Override
    public OWLNamedIndividual mapToIndividual(Entitate entity,
            OWLOntology ontology, OWLOntologyManager manager) {

        // 1. Creează individul OWL
        IRI individualIRI = createIndividualIRI("Entitate", entity.getId());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        // 2. Declară individul
        manager.addAxiom(ontology, dataFactory.getOWLDeclarationAxiom(individual));

        // 3. Asignează la clasă
        OWLClass clasa = dataFactory.getOWLClass(CLASS_ENTITATE);
        manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(clasa, individual));

        // 4. Adaugă proprietăți de date
        addDataProperties(entity, individual, ontology, manager);

        // 5. Detectează inconsistențe (pentru cazuri de tip Mapper)
        detectInconsistencies(entity);

        return individual;
    }

    private void detectInconsistencies(Entitate entity) {
        // Verifică condiția de inconsistență
        if (conditieInconsistenta) {
            detectedInconsistencies.add("CAZ X - Descriere: " + detalii);
            log.warn("CAZ X detectat: {}", detalii);
        }
    }

    @Override
    public List<String> detectMapperLevelInconsistencies() {
        return new ArrayList<>(detectedInconsistencies);
    }
}
```

### Pasul 3: Adaugă Axioma OWL (pentru cazuri de tip Reasoner)

În `InconsistencyClassDefinitions.java`:

```java
/**
 * CAZ X: Descriere
 * Formula OWL: ClasaA ∩ ∃proprietate.ClasaB
 */
private void addCazXDefinition(OWLOntology ontology, OWLOntologyManager manager) {
    OWLClass inconsistencyClass = dataFactory.getOWLClass(CLASS_INCONSISTENTA_X);

    // Construiește definiția
    OWLClass clasaA = dataFactory.getOWLClass(CLASS_A);
    OWLObjectProperty proprietate = dataFactory.getOWLObjectProperty(PROP_X);
    OWLClass clasaB = dataFactory.getOWLClass(CLASS_B);

    // ∃proprietate.ClasaB
    OWLObjectSomeValuesFrom hasB = dataFactory.getOWLObjectSomeValuesFrom(proprietate, clasaB);

    // ClasaA ∩ ∃proprietate.ClasaB
    OWLObjectIntersectionOf definition = dataFactory.getOWLObjectIntersectionOf(clasaA, hasB);

    // Echivalență
    OWLEquivalentClassesAxiom axiom = dataFactory.getOWLEquivalentClassesAxiom(
        inconsistencyClass, definition);
    manager.addAxiom(ontology, axiom);
}
```

### Pasul 4: Adaugă Testul în InconsistencyTestService

```java
private Map<String, Object> testCazX(OWLOntology ontology) {
    Map<String, Object> result = new LinkedHashMap<>();
    result.put("description", "Descrierea cazului X");

    // Logica de testare
    List<Map<String, Object>> inconsistencies = new ArrayList<>();

    // ... verificare ...

    result.put("detected", !inconsistencies.isEmpty());
    result.put("count", inconsistencies.size());
    result.put("details", inconsistencies);

    return result;
}
```

---

## Implementare CAZ 1

### Exmatriculat cu Împrumut Nereturnat

**Condiție:** Student cu `status_academic="Exmatriculat"` care are un împrumut cu `data_retur=null`

**Date test:** `id_student=3` (Radu Andrei) + `id_imprumut=3`

**Tip:** Axiomă OWL (deja definită în `InconsistencyClassDefinitions.java`)

### Pas 1: Axioma există deja

```java
// În InconsistencyClassDefinitions.java - addExmatriculatCuImprumutDefinition()
// StudentExmatriculat ∩ ∃areImprumut.(Imprumut ∩ areDataRetur=false)
```

### Pas 2: Creează TaxaCaminMapper și BursaMapper

Nu sunt necesare pentru CAZ 1, dar ai nevoie de relația `areImprumut` între Student și Imprumut.

### Pas 3: Actualizează InconsistencyTestService

Adaugă în `runAllTests()`:
```java
results.put("CAZ_1", testCaz1ExmatriculatCuImprumut(ontology));
```

Adaugă metoda:
```java
private Map<String, Object> testCaz1ExmatriculatCuImprumut(OWLOntology ontology) {
    Map<String, Object> result = new LinkedHashMap<>();
    result.put("description", "Exmatriculat cu imprumut nereturnat");

    List<Map<String, Object>> inconsistencies = new ArrayList<>();

    // Găsește studenții exmatriculați
    List<Student> exmatriculati = studentService.findByStatusAcademic("Exmatriculat");

    for (Student student : exmatriculati) {
        // Verifică dacă are împrumuturi nereturnate
        List<ImprumutBiblioteca> imprumuturiActive =
            imprumutService.findActiveLoansByIdStudent(student.getIdStudent());

        if (!imprumuturiActive.isEmpty()) {
            Map<String, Object> inconsistency = new LinkedHashMap<>();
            inconsistency.put("id_student", student.getIdStudent());
            inconsistency.put("nume", student.getNume());
            inconsistency.put("status", student.getStatusAcademic());
            inconsistency.put("imprumuturi_nereturnate", imprumuturiActive.stream()
                .map(i -> Map.of(
                    "id_imprumut", i.getIdImprumut(),
                    "carte", i.getTitluCarte()
                ))
                .toList());
            inconsistencies.add(inconsistency);
        }
    }

    result.put("detected", !inconsistencies.isEmpty());
    result.put("count", inconsistencies.size());
    result.put("details", inconsistencies);

    return result;
}
```

---

## Implementare CAZ 2

### Absolvent cu Restanță Cămin

**Condiție:** Student cu `status_academic="Absolvent"` care are o taxă cu `suma_restanta > 0`

**Date test:** `id_student=4` (Dumitrescu Elena) + `id_taxa=2` cu `suma_restanta=450`

**Tip:** Axiomă OWL (deja definită)

### Pas 1: Creează TaxaCaminMapper

Creează fișierul `ontology/mapper/TaxaCaminMapper.java`:

```java
package com.example.demo.ontology.mapper;

import com.example.demo.model.TaxaCamin;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class TaxaCaminMapper implements OWLIndividualMapper<TaxaCamin> {

    private final OWLDataFactory dataFactory;
    private final StudentMapper studentMapper;

    @Override
    public OWLNamedIndividual mapToIndividual(TaxaCamin taxa,
            OWLOntology ontology, OWLOntologyManager manager) {

        if (taxa == null || taxa.getIdTaxa() == null) return null;

        // Creează individul
        IRI individualIRI = createIndividualIRI("TaxaCamin", taxa.getIdTaxa());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        // Declarație și clasă
        manager.addAxiom(ontology, dataFactory.getOWLDeclarationAxiom(individual));
        OWLClass taxaClass = dataFactory.getOWLClass(CLASS_TAXA_CAMIN);
        manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(taxaClass, individual));

        // Proprietăți
        addDataProperty(manager, ontology, individual, DATA_ID_TAXA, taxa.getIdTaxa());
        addDataProperty(manager, ontology, individual, DATA_SUMA_TOTALA, taxa.getSumaTotala());
        addDataProperty(manager, ontology, individual, DATA_SUMA_PLATITA, taxa.getSumaPlatita());
        addDataProperty(manager, ontology, individual, DATA_SUMA_RESTANTA, taxa.getSumaRestanta());

        // areRestanta = true dacă suma_restanta > 0
        boolean areRestanta = taxa.getSumaRestanta() != null && taxa.getSumaRestanta() > 0;
        OWLDataProperty propRestanta = dataFactory.getOWLDataProperty(DATA_ARE_RESTANTA);
        manager.addAxiom(ontology, dataFactory.getOWLDataPropertyAssertionAxiom(
            propRestanta, individual, dataFactory.getOWLLiteral(areRestanta)));

        // Relația cu studentul
        if (taxa.getIdStudent() != null) {
            OWLNamedIndividual studentInd = studentMapper.getStudentIndividual(taxa.getIdStudent());
            if (studentInd != null) {
                OWLObjectProperty areTaxa = dataFactory.getOWLObjectProperty(PROP_ARE_TAXA_CAMIN);
                manager.addAxiom(ontology, dataFactory.getOWLObjectPropertyAssertionAxiom(
                    areTaxa, studentInd, individual));
            }
        }

        return individual;
    }

    private void addDataProperty(OWLOntologyManager manager, OWLOntology ontology,
            OWLNamedIndividual individual, IRI propertyIRI, Object value) {
        if (value == null) return;
        OWLDataProperty property = dataFactory.getOWLDataProperty(propertyIRI);
        OWLLiteral literal;
        if (value instanceof Integer i) literal = dataFactory.getOWLLiteral(i);
        else if (value instanceof Double d) literal = dataFactory.getOWLLiteral(d);
        else literal = dataFactory.getOWLLiteral(value.toString());
        manager.addAxiom(ontology, dataFactory.getOWLDataPropertyAssertionAxiom(
            property, individual, literal));
    }
}
```

### Pas 2: Adaugă testul

```java
private Map<String, Object> testCaz2AbsolventCuRestanta(OWLOntology ontology) {
    Map<String, Object> result = new LinkedHashMap<>();
    result.put("description", "Absolvent cu restanta camin");

    List<Map<String, Object>> inconsistencies = new ArrayList<>();
    List<Student> absolventi = studentService.findByStatusAcademic("Absolvent");

    for (Student student : absolventi) {
        List<TaxaCamin> taxe = taxaCaminService.findByIdStudent(student.getIdStudent());
        for (TaxaCamin taxa : taxe) {
            if (taxa.getSumaRestanta() != null && taxa.getSumaRestanta() > 0) {
                Map<String, Object> inc = new LinkedHashMap<>();
                inc.put("id_student", student.getIdStudent());
                inc.put("nume", student.getNume());
                inc.put("id_taxa", taxa.getIdTaxa());
                inc.put("suma_restanta", taxa.getSumaRestanta());
                inconsistencies.add(inc);
            }
        }
    }

    result.put("detected", !inconsistencies.isEmpty());
    result.put("count", inconsistencies.size());
    result.put("details", inconsistencies);
    return result;
}
```

---

## Implementare CAZ 3

### Cazat fără Cerere Aprobată

**Condiție:** Student care are o cazare dar NU are nicio cerere cu `status_cerere="Aprobata"`

**Date test:** `id_student=5` (Constantin Mihai) - are cazare dar nu are cerere

**Tip:** Axiomă OWL (deja definită) + Mapper pentru relații

### Pas 1: Creează CazareMapper

```java
package com.example.demo.ontology.mapper;

import com.example.demo.model.Cazare;
import com.example.demo.model.CerereCazare;
import com.example.demo.repository.CerereCazareRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class CazareMapper implements OWLIndividualMapper<Cazare> {

    private final OWLDataFactory dataFactory;
    private final StudentMapper studentMapper;
    private final CerereCazareRepository cerereCazareRepository;

    private final List<String> detectedInconsistencies = new ArrayList<>();

    @Override
    public OWLNamedIndividual mapToIndividual(Cazare cazare,
            OWLOntology ontology, OWLOntologyManager manager) {

        if (cazare == null || cazare.getIdCazare() == null) return null;

        IRI individualIRI = createIndividualIRI("Cazare", cazare.getIdCazare());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        manager.addAxiom(ontology, dataFactory.getOWLDeclarationAxiom(individual));
        OWLClass cazareClass = dataFactory.getOWLClass(CLASS_CAZARE);
        manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(cazareClass, individual));

        // Proprietăți
        addDataProperty(manager, ontology, individual, DATA_ID_CAZARE, cazare.getIdCazare());
        addDataProperty(manager, ontology, individual, DATA_ID_CAMERA, cazare.getIdCamera());
        addDataProperty(manager, ontology, individual, DATA_DISCOUNT, cazare.getDiscount());

        // Relația Student -> areCazare -> Cazare
        if (cazare.getIdStudent() != null) {
            OWLNamedIndividual studentInd = studentMapper.getStudentIndividual(cazare.getIdStudent());
            if (studentInd != null) {
                OWLObjectProperty areCazare = dataFactory.getOWLObjectProperty(PROP_ARE_CAZARE);
                manager.addAxiom(ontology, dataFactory.getOWLObjectPropertyAssertionAxiom(
                    areCazare, studentInd, individual));
            }

            // Detectează CAZ 3: Cazat fără cerere aprobată
            detectCaz3(cazare);
        }

        return individual;
    }

    private void detectCaz3(Cazare cazare) {
        // Verifică dacă studentul are cerere aprobată
        List<CerereCazare> cereri = cerereCazareRepository.findByIdStudent(cazare.getIdStudent());
        boolean areCerereAprobata = cereri.stream()
            .anyMatch(c -> "Aprobata".equalsIgnoreCase(c.getStatusCerere()));

        if (!areCerereAprobata) {
            String msg = String.format(
                "CAZ 3 - Cazat fără cerere aprobată: id_student=%d, id_cazare=%d",
                cazare.getIdStudent(), cazare.getIdCazare());
            detectedInconsistencies.add(msg);
            log.warn(msg);
        }
    }

    @Override
    public List<String> detectMapperLevelInconsistencies() {
        return new ArrayList<>(detectedInconsistencies);
    }

    // ... addDataProperty helper ...
}
```

---

## Implementare CAZ 4

### Cont Bibliotecă Activ pentru Student Retras

**Condiție:** Student cu `status_academic="Retras"` care are cont cu `status_cont="Activ"`

**Date test:** `id_student=6` (Iliescu Bogdan)

**Tip:** Axiomă OWL (deja definită)

### Pas 1: Creează ContBibliotecaMapper

```java
package com.example.demo.ontology.mapper;

import com.example.demo.model.ContBiblioteca;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class ContBibliotecaMapper implements OWLIndividualMapper<ContBiblioteca> {

    private final OWLDataFactory dataFactory;
    private final StudentMapper studentMapper;

    @Override
    public OWLNamedIndividual mapToIndividual(ContBiblioteca cont,
            OWLOntology ontology, OWLOntologyManager manager) {

        if (cont == null || cont.getIdCont() == null) return null;

        IRI individualIRI = createIndividualIRI("ContBiblioteca", cont.getIdCont());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        manager.addAxiom(ontology, dataFactory.getOWLDeclarationAxiom(individual));

        // Asignează la clasa ContBiblioteca
        OWLClass contClass = dataFactory.getOWLClass(CLASS_CONT_BIBLIOTECA);
        manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(contClass, individual));

        // Asignează la subclasa de status (ContActiv, ContInactiv, etc.)
        assignStatusSubclass(cont, individual, ontology, manager);

        // Proprietăți
        addDataProperty(manager, ontology, individual, DATA_ID_CONT, cont.getIdCont());
        addDataProperty(manager, ontology, individual, DATA_STATUS_CONT, cont.getStatusCont());

        // Relația Student -> areContBiblioteca -> Cont
        if (cont.getIdStudent() != null) {
            OWLNamedIndividual studentInd = studentMapper.getStudentIndividual(cont.getIdStudent());
            if (studentInd != null) {
                OWLObjectProperty areCont = dataFactory.getOWLObjectProperty(PROP_ARE_CONT_BIBLIOTECA);
                manager.addAxiom(ontology, dataFactory.getOWLObjectPropertyAssertionAxiom(
                    areCont, studentInd, individual));
            }
        }

        return individual;
    }

    private void assignStatusSubclass(ContBiblioteca cont, OWLNamedIndividual individual,
            OWLOntology ontology, OWLOntologyManager manager) {

        String status = cont.getStatusCont();
        if (status == null) return;

        IRI statusClassIRI = switch (status.toLowerCase()) {
            case "activ" -> CLASS_CONT_ACTIV;
            case "inactiv" -> CLASS_CONT_INACTIV;
            case "suspendat" -> CLASS_CONT_SUSPENDAT;
            default -> null;
        };

        if (statusClassIRI != null) {
            OWLClass statusClass = dataFactory.getOWLClass(statusClassIRI);
            manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(statusClass, individual));
        }
    }

    // ... addDataProperty helper ...
}
```

---

## Implementare CAZ 6

### An 2 fără Istoric An 1

**Condiție:** Student cu `an_studiu=2` care NU are niciun record în `studenti_audit` cu `an_studiu=1`

**Date test:** `id_student=10` (Marin Cristian)

**Tip:** Mapper (verificare existență)

### Pas 1: Creează StudentAuditMapper

```java
package com.example.demo.ontology.mapper;

import com.example.demo.model.Student;
import com.example.demo.model.StudentAudit;
import com.example.demo.repository.StudentAuditRepository;
import com.example.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class StudentAuditMapper implements OWLIndividualMapper<StudentAudit> {

    private final OWLDataFactory dataFactory;
    private final StudentMapper studentMapper;
    private final StudentAuditRepository auditRepository;
    private final StudentService studentService;

    private final List<String> detectedInconsistencies = new ArrayList<>();

    @Override
    public OWLNamedIndividual mapToIndividual(StudentAudit audit,
            OWLOntology ontology, OWLOntologyManager manager) {
        // Mapare standard...
        return null; // Implementare simplificată
    }

    /**
     * Detectează CAZ 6: Studenți în anul 2+ fără istoric pentru anii anteriori
     */
    public void detectCaz6(OWLOntology ontology, OWLOntologyManager manager) {
        List<Student> students = studentService.findAll();

        for (Student student : students) {
            if (student.getAnStudiu() != null && student.getAnStudiu() >= 2) {
                // Verifică dacă are istoric pentru anul 1
                List<StudentAudit> istoric = auditRepository.findByIdStudent(student.getIdStudent());
                boolean areAn1 = istoric.stream()
                    .anyMatch(a -> a.getAnStudiu() != null && a.getAnStudiu() == 1);

                if (!areAn1) {
                    String msg = String.format(
                        "CAZ 6 - An %d fără istoric an 1: id_student=%d, nume=%s",
                        student.getAnStudiu(), student.getIdStudent(), student.getNume());
                    detectedInconsistencies.add(msg);
                    log.warn(msg);
                }
            }
        }
    }

    @Override
    public List<String> detectMapperLevelInconsistencies() {
        return new ArrayList<>(detectedInconsistencies);
    }
}
```

---

## Implementare CAZ 8

### Bursă Socială fără Discount Cămin

**Condiție:** Student cu `tip_bursa="Sociala"` care are cazare cu `discount=0`

**Date test:** `id_student=11` (Barbu Alexandra)

**Tip:** Mapper (cross-entity query)

### Pas 1: Creează BursaMapper

```java
package com.example.demo.ontology.mapper;

import com.example.demo.model.Bursa;
import com.example.demo.model.Cazare;
import com.example.demo.repository.CazareRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.semanticweb.owlapi.model.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static com.example.demo.ontology.core.OntologyConstants.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class BursaMapper implements OWLIndividualMapper<Bursa> {

    private final OWLDataFactory dataFactory;
    private final StudentMapper studentMapper;
    private final CazareRepository cazareRepository;

    private final List<String> detectedInconsistencies = new ArrayList<>();

    @Override
    public OWLNamedIndividual mapToIndividual(Bursa bursa,
            OWLOntology ontology, OWLOntologyManager manager) {

        if (bursa == null || bursa.getIdBursa() == null) return null;

        IRI individualIRI = createIndividualIRI("Bursa", bursa.getIdBursa());
        OWLNamedIndividual individual = dataFactory.getOWLNamedIndividual(individualIRI);

        manager.addAxiom(ontology, dataFactory.getOWLDeclarationAxiom(individual));

        // Clasă și subclasă
        OWLClass bursaClass = dataFactory.getOWLClass(CLASS_BURSA);
        manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(bursaClass, individual));
        assignBursaTypeSubclass(bursa, individual, ontology, manager);

        // Proprietăți
        addDataProperty(manager, ontology, individual, DATA_ID_BURSA, bursa.getIdBursa());
        addDataProperty(manager, ontology, individual, DATA_TIP_BURSA, bursa.getTipBursa());
        addDataProperty(manager, ontology, individual, DATA_SUMA_BURSA, bursa.getSuma());

        // Relația cu studentul
        if (bursa.getIdStudent() != null) {
            OWLNamedIndividual studentInd = studentMapper.getStudentIndividual(bursa.getIdStudent());
            if (studentInd != null) {
                OWLObjectProperty areBursa = dataFactory.getOWLObjectProperty(PROP_ARE_BURSA);
                manager.addAxiom(ontology, dataFactory.getOWLObjectPropertyAssertionAxiom(
                    areBursa, studentInd, individual));
            }

            // Detectează CAZ 8
            detectCaz8(bursa);
        }

        return individual;
    }

    private void assignBursaTypeSubclass(Bursa bursa, OWLNamedIndividual individual,
            OWLOntology ontology, OWLOntologyManager manager) {

        String tip = bursa.getTipBursa();
        if (tip == null) return;

        IRI tipClassIRI = switch (tip.toLowerCase()) {
            case "sociala" -> CLASS_BURSA_SOCIALA;
            case "performanta" -> CLASS_BURSA_PERFORMANTA;
            case "merit" -> CLASS_BURSA_MERIT;
            default -> null;
        };

        if (tipClassIRI != null) {
            OWLClass tipClass = dataFactory.getOWLClass(tipClassIRI);
            manager.addAxiom(ontology, dataFactory.getOWLClassAssertionAxiom(tipClass, individual));
        }
    }

    private void detectCaz8(Bursa bursa) {
        // CAZ 8: Bursă socială fără discount cămin
        if ("Sociala".equalsIgnoreCase(bursa.getTipBursa())) {
            List<Cazare> cazari = cazareRepository.findByIdStudent(bursa.getIdStudent());

            for (Cazare cazare : cazari) {
                if (cazare.getDiscount() == null || cazare.getDiscount() == 0) {
                    String msg = String.format(
                        "CAZ 8 - Bursă socială fără discount: id_student=%d, id_bursa=%d, " +
                        "id_cazare=%d, discount=%.2f",
                        bursa.getIdStudent(), bursa.getIdBursa(),
                        cazare.getIdCazare(), cazare.getDiscount() != null ? cazare.getDiscount() : 0.0);
                    detectedInconsistencies.add(msg);
                    log.warn(msg);
                }
            }
        }
    }

    @Override
    public List<String> detectMapperLevelInconsistencies() {
        return new ArrayList<>(detectedInconsistencies);
    }

    // ... helpers ...
}
```

---

## Implementare CAZ 10

### Bursă Performanță cu Medie < 7

**Condiție:** Student cu `tip_bursa="Performanta"` și `medie < 7`

**Date test:** `id_student=12` (Toma Paul) - medie=6.5

**Tip:** Axiomă OWL (deja definită) + flag `areMedieSub7` în StudentMapper

### Verificare

Axioma este deja definită în `InconsistencyClassDefinitions.java`.
StudentMapper setează deja flag-ul `areMedieSub7` pentru studenți cu medie < 7.

Trebuie doar să:
1. Creezi BursaMapper (vezi CAZ 8)
2. Asiguri că relația `areBursa` este creată
3. Adaugi testul în service

---

## Testarea Implementării

### Structura Completă a InconsistencyTestService

```java
public Map<String, Object> runAllTests() {
    Map<String, Object> results = new LinkedHashMap<>();

    // ... setup ontologie ...

    // Mapează în ordinea corectă (studenții PRIMUL)
    mapStudents(ontology);
    mapImprumuturi(ontology);
    mapConturiBlioteca(ontology);
    mapCamere(ontology);
    mapCazari(ontology);
    mapCereriCazare(ontology);
    mapTaxeCamin(ontology);
    mapBurse(ontology);
    mapStudentiAudit(ontology);

    // Testează fiecare caz
    results.put("CAZ_1", testCaz1(ontology));
    results.put("CAZ_2", testCaz2(ontology));
    results.put("CAZ_3", testCaz3(ontology));
    results.put("CAZ_4", testCaz4(ontology));
    results.put("CAZ_5", testCaz5(ontology));
    results.put("CAZ_6", testCaz6(ontology));
    results.put("CAZ_7", testCaz7(ontology));
    results.put("CAZ_8", testCaz8(ontology));
    results.put("CAZ_9", testCaz9(ontology));
    results.put("CAZ_10", testCaz10(ontology));

    return results;
}
```

### Verificare Finală

```bash
# Pornește aplicația
./gradlew bootRun

# Testează toate cazurile
curl http://localhost:8080/api/inconsistencies/test | python3 -m json.tool
```

### Output Așteptat

```json
{
    "timestamp": "...",
    "ontology_created": true,
    "CAZ_1": { "detected": true, "count": 1, "details": [...] },
    "CAZ_2": { "detected": true, "count": 1, "details": [...] },
    "CAZ_3": { "detected": true, "count": 1, "details": [...] },
    "CAZ_4": { "detected": true, "count": 1, "details": [...] },
    "CAZ_5": { "detected": true, "count": 1, "details": [...] },
    "CAZ_6": { "detected": true, "count": 1, "details": [...] },
    "CAZ_7": { "detected": true, "count": 1, "details": [...] },
    "CAZ_8": { "detected": true, "count": 1, "details": [...] },
    "CAZ_9": { "detected": true, "count": 1, "details": [...] },
    "CAZ_10": { "detected": true, "count": 1, "details": [...] }
}
```

---

## Sumar Fișiere de Creat/Modificat

| Fișier | Acțiune | Cazuri Afectate |
|--------|---------|-----------------|
| `TaxaCaminMapper.java` | Creare | CAZ 2 |
| `ContBibliotecaMapper.java` | Creare | CAZ 4 |
| `CazareMapper.java` | Creare | CAZ 3, 8 |
| `CerereCazareMapper.java` | Creare | CAZ 3 |
| `BursaMapper.java` | Creare | CAZ 8, 10 |
| `StudentAuditMapper.java` | Creare | CAZ 6 |
| `InconsistencyTestService.java` | Modificare | Toate |

---

## Checklist Final

- [ ] TaxaCaminMapper creat și funcțional
- [ ] ContBibliotecaMapper creat și funcțional
- [ ] CazareMapper creat și funcțional
- [ ] CerereCazareMapper creat și funcțional
- [ ] BursaMapper creat și funcțional
- [ ] StudentAuditMapper creat și funcțional
- [ ] InconsistencyTestService actualizat cu toate testele
- [ ] Toate cele 10 cazuri returnează `detected: true`
- [ ] Nu există fals-pozitive pentru studenții 1 și 2 (control)
