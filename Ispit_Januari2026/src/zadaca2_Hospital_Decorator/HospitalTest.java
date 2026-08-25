package zadaca2_Hospital_Decorator;

import java.util.*;

class OperationNotSupportedException extends Exception {
    public OperationNotSupportedException(String message) {
        super(message);
    }
}


interface Visit {
    double cost();

    String getDescription();
}

abstract class VisitDecorator implements Visit {
    Visit wrappedVisit;

    public VisitDecorator(Visit wrappedVisit) {
        this.wrappedVisit = wrappedVisit;
    }
}

class BloodTestDecorator extends VisitDecorator {
    public BloodTestDecorator(Visit wrappedVisit) {
        super(wrappedVisit);
    }

    @Override
    public double cost() {
        return wrappedVisit.cost() + 800;
    }

    @Override
    public String getDescription() {
        return wrappedVisit.getDescription() + " + blood test";
    }
}

class UrineTestDecorator extends VisitDecorator {
    public UrineTestDecorator(Visit wrappedVisit) {
        super(wrappedVisit);
    }

    @Override
    public double cost() {
        return wrappedVisit.cost() + 500;
    }

    @Override
    public String getDescription() {
        return wrappedVisit.getDescription() + " + urine test";
    }
}

class UltrasoundDecorator extends VisitDecorator {
    public UltrasoundDecorator(Visit wrappedVisit) {
        super(wrappedVisit);
    }

    @Override
    public double cost() {
        return wrappedVisit.cost() + 1300;
    }

    @Override
    public String getDescription() {
        return wrappedVisit.getDescription() + " + ultrasound";
    }
}

class XRayDecorator extends VisitDecorator {
    public XRayDecorator(Visit wrappedVisit) {
        super(wrappedVisit);
    }

    @Override
    public double cost() {
        return wrappedVisit.cost() + 1500;
    }

    @Override
    public String getDescription() {
        return wrappedVisit.getDescription() + " + X-ray";
    }
}

class GeneralPractitioner implements Visit {
    @Override
    public double cost() {
        return 1200;
    }

    @Override
    public String getDescription() {
        return "General medical checkup";
    }
}

class SpecialistDoctor implements Visit {

    @Override
    public double cost() {
        return 2000;
    }

    @Override
    public String getDescription() {
        return "Specialist medical examination";
    }
}

class Hospital {
    Map<String, Map<String, Visit>> patientVisits;

    public Hospital() {
        patientVisits = new HashMap<>();
    }

    public void generalCheckup(String patientId, String visitId) {
        GeneralPractitioner generalPractitioner = new GeneralPractitioner();
        patientVisits.putIfAbsent(patientId, new HashMap<>());
        patientVisits.get(patientId).put(visitId, generalPractitioner);
    }

    public void specialist(String patientId, String visitId) {
        SpecialistDoctor specialistDoctor = new SpecialistDoctor();
        patientVisits.putIfAbsent(patientId, new HashMap<>());
        patientVisits.get(patientId).put(visitId, specialistDoctor);
    }

    public void addBloodTest(String visitId) {
        patientVisits.values().stream()
                .filter(visits -> visits.containsKey(visitId))
                .forEach(v -> {
                    Visit oldVisit = v.get(visitId);
                    v.put(visitId, new BloodTestDecorator(oldVisit));
                });
    }

    public void addUrineTest(String visitId) {
        patientVisits.values().stream()
                .filter(visits -> visits.containsKey(visitId))
                .forEach(v -> {
                    Visit oldVisit = v.get(visitId);
                    v.put(visitId, new UrineTestDecorator(oldVisit));
                });
    }

    public void addUltrasound(String visitId) {
        patientVisits.values().stream()
                .filter(visits -> visits.containsKey(visitId))
                .forEach(v -> {
                    Visit oldVisit = v.get(visitId);
                    v.put(visitId, new UltrasoundDecorator(oldVisit));
                });
    }

    public void addXRay(String visitId) throws OperationNotSupportedException {
        Map<String, Visit> mapToChange = patientVisits.values().stream()
                .filter(v -> v.containsKey(visitId))
                .findFirst()
                .orElse(null);

        Visit oldVisit = mapToChange.get(visitId);
        Visit originalVisit = oldVisit;

        while (originalVisit instanceof VisitDecorator) {
            originalVisit = ((VisitDecorator) originalVisit).wrappedVisit;
        }

        if (originalVisit instanceof SpecialistDoctor) {
            mapToChange.put(visitId, new XRayDecorator(oldVisit));
        } else {
            throw new OperationNotSupportedException(
                    "X-ray allowed only after specialist examination"
            );
        }
    }

    public double totalCostForPatient(String patientId) {
        return patientVisits.get(patientId).values().stream().mapToDouble(Visit::cost).sum();
    }

    public int numberOfVisitsForPatient(String patientId) {
        return patientVisits.get(patientId).size();
    }

    public double averageVisitCost() {
        return patientVisits.values().stream()
                .flatMap(v -> v.values().stream())
                .mapToDouble(Visit::cost)
                .average()
                .orElse(0.0);
    }

    public void printVisits(String patientId) {
        patientVisits.get(patientId).entrySet().stream()
                .sorted(Comparator.comparing((Map.Entry<String,Visit> e) -> e.getValue().cost()).reversed())
                .forEach(s -> System.out.printf("%s | %s | %.0f%n", s.getKey(), s.getValue().getDescription(), s.getValue().cost()));
    }
}


public class HospitalTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hospital hospital = new Hospital();

        while (sc.hasNext()) {
            String command = sc.next();

            try {
                switch (command) {

                    case "generalCheckup":
                        hospital.generalCheckup(sc.next(), sc.next());
                        break;

                    case "specialist":
                        hospital.specialist(sc.next(), sc.next());
                        break;

                    case "addBloodTest":
                        hospital.addBloodTest(sc.next());
                        break;

                    case "addUrineTest":
                        hospital.addUrineTest(sc.next());
                        break;

                    case "addUltrasound":
                        hospital.addUltrasound(sc.next());
                        break;

                    case "addXRay":
                        hospital.addXRay(sc.next());
                        break;

                    case "totalCostForPatient":
                        System.out.println(
                                hospital.totalCostForPatient(sc.next())
                        );
                        break;

                    case "numberOfVisitsForPatient":
                        System.out.println(
                                hospital.numberOfVisitsForPatient(sc.next())
                        );
                        break;

                    case "averageVisitCost":
                        System.out.println(
                                hospital.averageVisitCost()
                        );
                        break;

                    case "printVisits":
                        hospital.printVisits(sc.next());
                        break;

                    case "END":
                        return;
                }
            } catch (OperationNotSupportedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
