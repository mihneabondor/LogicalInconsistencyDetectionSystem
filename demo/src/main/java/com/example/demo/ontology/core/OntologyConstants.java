package com.example.demo.ontology.core;

import org.semanticweb.owlapi.model.IRI;

public final class OntologyConstants {

    private OntologyConstants() {}

    public static final String BASE_IRI = "http://example.com/university#";
    public static final IRI ONTOLOGY_IRI = IRI.create(BASE_IRI.substring(0, BASE_IRI.length() - 1));

    public static final IRI CLASS_STUDENT = IRI.create(BASE_IRI + "Student");
    public static final IRI CLASS_IMPRUMUT = IRI.create(BASE_IRI + "Imprumut");
    public static final IRI CLASS_CONT_BIBLIOTECA = IRI.create(BASE_IRI + "ContBiblioteca");
    public static final IRI CLASS_CAMERA = IRI.create(BASE_IRI + "Camera");
    public static final IRI CLASS_CAZARE = IRI.create(BASE_IRI + "Cazare");
    public static final IRI CLASS_CERERE_CAZARE = IRI.create(BASE_IRI + "CerereCazare");
    public static final IRI CLASS_TAXA_CAMIN = IRI.create(BASE_IRI + "TaxaCamin");
    public static final IRI CLASS_BURSA = IRI.create(BASE_IRI + "Bursa");
    public static final IRI CLASS_STUDENT_AUDIT = IRI.create(BASE_IRI + "StudentAudit");

    public static final IRI CLASS_STUDENT_ACTIV = IRI.create(BASE_IRI + "StudentActiv");
    public static final IRI CLASS_STUDENT_EXMATRICULAT = IRI.create(BASE_IRI + "StudentExmatriculat");
    public static final IRI CLASS_STUDENT_ABSOLVENT = IRI.create(BASE_IRI + "StudentAbsolvent");
    public static final IRI CLASS_STUDENT_RETRAS = IRI.create(BASE_IRI + "StudentRetras");
    public static final IRI CLASS_STUDENT_SUSPENDAT = IRI.create(BASE_IRI + "StudentSuspendat");

    public static final IRI CLASS_CONT_ACTIV = IRI.create(BASE_IRI + "ContActiv");
    public static final IRI CLASS_CONT_INACTIV = IRI.create(BASE_IRI + "ContInactiv");
    public static final IRI CLASS_CONT_SUSPENDAT = IRI.create(BASE_IRI + "ContSuspendat");

    public static final IRI CLASS_BURSA_SOCIALA = IRI.create(BASE_IRI + "BursaSociala");
    public static final IRI CLASS_BURSA_PERFORMANTA = IRI.create(BASE_IRI + "BursaPerformanta");
    public static final IRI CLASS_BURSA_MERIT = IRI.create(BASE_IRI + "BursaMerit");

    public static final IRI CLASS_CERERE_APROBATA = IRI.create(BASE_IRI + "CerereAprobata");
    public static final IRI CLASS_CERERE_RESPINSA = IRI.create(BASE_IRI + "CerereRespinsa");
    public static final IRI CLASS_CERERE_IN_ASTEPTARE = IRI.create(BASE_IRI + "CerereInAsteptare");

    public static final IRI CLASS_INCONSISTENTA_EXMATRICULAT_CU_IMPRUMUT =
            IRI.create(BASE_IRI + "InconsistentaExmatriculatCuImprumut");
    public static final IRI CLASS_INCONSISTENTA_ABSOLVENT_CU_RESTANTA =
            IRI.create(BASE_IRI + "InconsistentaAbsolventCuRestanta");
    public static final IRI CLASS_INCONSISTENTA_CAZAT_FARA_CERERE =
            IRI.create(BASE_IRI + "InconsistentaCazatFaraCerere");
    public static final IRI CLASS_INCONSISTENTA_CONT_ACTIV_STUDENT_RETRAS =
            IRI.create(BASE_IRI + "InconsistentaContActivStudentRetras");
    public static final IRI CLASS_INCONSISTENTA_CAMERA_SUPRAOCUPATA =
            IRI.create(BASE_IRI + "InconsistentaCameraSupraocupata");
    public static final IRI CLASS_INCONSISTENTA_AN2_FARA_ISTORIC_AN1 =
            IRI.create(BASE_IRI + "InconsistentaAn2FaraIstoricAn1");
    public static final IRI CLASS_INCONSISTENTA_RETURNARE_FARA_IMPRUMUT =
            IRI.create(BASE_IRI + "InconsistentaReturnarefaraImprumut");
    public static final IRI CLASS_INCONSISTENTA_BURSA_SOCIALA_FARA_DISCOUNT =
            IRI.create(BASE_IRI + "InconsistentaBursaSocialaFaraDiscount");
    public static final IRI CLASS_INCONSISTENTA_IMPRUMUT_NON_STUDENT =
            IRI.create(BASE_IRI + "InconsistentaImprumutNonStudent");
    public static final IRI CLASS_INCONSISTENTA_BURSA_PERFORMANTA_MEDIE_MICA =
            IRI.create(BASE_IRI + "InconsistentaBursaPerformantaMedieMica");

    public static final IRI PROP_ARE_IMPRUMUT = IRI.create(BASE_IRI + "areImprumut");
    public static final IRI PROP_ARE_CONT_BIBLIOTECA = IRI.create(BASE_IRI + "areContBiblioteca");
    public static final IRI PROP_ARE_CAZARE = IRI.create(BASE_IRI + "areCazare");
    public static final IRI PROP_ARE_CERERE_CAZARE = IRI.create(BASE_IRI + "areCerereCazare");
    public static final IRI PROP_ARE_TAXA_CAMIN = IRI.create(BASE_IRI + "areTaxaCamin");
    public static final IRI PROP_ARE_BURSA = IRI.create(BASE_IRI + "areBursa");
    public static final IRI PROP_ARE_ISTORIC_ACADEMIC = IRI.create(BASE_IRI + "areIstoricAcademic");

    public static final IRI PROP_IN_CAMERA = IRI.create(BASE_IRI + "inCamera");
    public static final IRI PROP_APARTINE_STUDENTULUI = IRI.create(BASE_IRI + "apartineStudentului");

    public static final IRI PROP_IMPRUMUT_DE_LA = IRI.create(BASE_IRI + "imprumutDeLa");
    public static final IRI PROP_CONT_AL = IRI.create(BASE_IRI + "contAl");
    public static final IRI PROP_CAZARE_A = IRI.create(BASE_IRI + "cazareA");
    public static final IRI PROP_CERERE_DE_LA = IRI.create(BASE_IRI + "cerereDeLa");

    public static final IRI DATA_ID_STUDENT = IRI.create(BASE_IRI + "idStudent");
    public static final IRI DATA_NUME = IRI.create(BASE_IRI + "nume");
    public static final IRI DATA_AN_STUDIU = IRI.create(BASE_IRI + "anStudiu");
    public static final IRI DATA_STATUS_ACADEMIC = IRI.create(BASE_IRI + "statusAcademic");
    public static final IRI DATA_MEDIE = IRI.create(BASE_IRI + "medie");

    public static final IRI DATA_ID_IMPRUMUT = IRI.create(BASE_IRI + "idImprumut");
    public static final IRI DATA_TITLU_CARTE = IRI.create(BASE_IRI + "titluCarte");
    public static final IRI DATA_DATA_IMPRUMUT = IRI.create(BASE_IRI + "dataImprumut");
    public static final IRI DATA_DATA_RETUR = IRI.create(BASE_IRI + "dataRetur");
    public static final IRI DATA_ARE_DATA_IMPRUMUT = IRI.create(BASE_IRI + "areDataImprumut");
    public static final IRI DATA_ARE_DATA_RETUR = IRI.create(BASE_IRI + "areDataRetur");

    public static final IRI DATA_ID_CONT = IRI.create(BASE_IRI + "idCont");
    public static final IRI DATA_STATUS_CONT = IRI.create(BASE_IRI + "statusCont");

    public static final IRI DATA_ID_CAMERA = IRI.create(BASE_IRI + "idCamera");
    public static final IRI DATA_CLADIRE = IRI.create(BASE_IRI + "cladire");
    public static final IRI DATA_ETAJ = IRI.create(BASE_IRI + "etaj");
    public static final IRI DATA_NUMAR_CAMERA = IRI.create(BASE_IRI + "numarCamera");
    public static final IRI DATA_CAPACITATE = IRI.create(BASE_IRI + "capacitate");
    public static final IRI DATA_OCUPANTI_ACTUALI = IRI.create(BASE_IRI + "ocupantiActuali");
    public static final IRI DATA_ESTE_SUPRAOCUPATA = IRI.create(BASE_IRI + "esteSupraocupata");

    public static final IRI DATA_ID_CAZARE = IRI.create(BASE_IRI + "idCazare");
    public static final IRI DATA_DATA_INCEPUT = IRI.create(BASE_IRI + "dataInceput");
    public static final IRI DATA_DATA_SFARSIT = IRI.create(BASE_IRI + "dataSfarsit");
    public static final IRI DATA_DISCOUNT = IRI.create(BASE_IRI + "discount");

    public static final IRI DATA_ID_CERERE = IRI.create(BASE_IRI + "idCerere");
    public static final IRI DATA_STATUS_CERERE = IRI.create(BASE_IRI + "statusCerere");
    public static final IRI DATA_DATA_CERERE = IRI.create(BASE_IRI + "dataCerere");

    public static final IRI DATA_ID_TAXA = IRI.create(BASE_IRI + "idTaxa");
    public static final IRI DATA_SUMA_TOTALA = IRI.create(BASE_IRI + "sumaTotala");
    public static final IRI DATA_SUMA_PLATITA = IRI.create(BASE_IRI + "sumaPlatita");
    public static final IRI DATA_SUMA_RESTANTA = IRI.create(BASE_IRI + "sumaRestanta");
    public static final IRI DATA_ARE_RESTANTA = IRI.create(BASE_IRI + "areRestanta");

    public static final IRI DATA_ID_BURSA = IRI.create(BASE_IRI + "idBursa");
    public static final IRI DATA_TIP_BURSA = IRI.create(BASE_IRI + "tipBursa");
    public static final IRI DATA_SUMA_BURSA = IRI.create(BASE_IRI + "sumaBursa");

    public static final IRI DATA_ARE_CERERE_APROBATA = IRI.create(BASE_IRI + "areCerereAprobata");
    public static final IRI DATA_ARE_MEDIE_SUB7 = IRI.create(BASE_IRI + "areMedieSub7");

    public static final IRI DATA_ID_AUDIT = IRI.create(BASE_IRI + "idAudit");
    public static final IRI DATA_AN_ACADEMIC = IRI.create(BASE_IRI + "anAcademic");

    public static IRI createIndividualIRI(String type, Object id) {
        return IRI.create(BASE_IRI + type + "_" + id);
    }
}
