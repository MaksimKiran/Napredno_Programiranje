package zadaca3_FlighRewardsEvaluator;
// package midterms.january;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

class Flight {
    String destination;
    int miles;

    public Flight(String destination, int miles) {
        this.destination = destination;
        this.miles = miles;
    }

    public String getDestination() {
        return destination;
    }

    public int getMiles() {
        return miles;
    }
}

class Passenger {
    String id;
    List<Flight> flights;

    public Passenger(String id, List<Flight> flights) {
        this.id = id;
        this.flights = flights;
    }

    public int totalMiles() {
        return flights.stream().mapToInt(Flight::getMiles).sum();
    }

    public int numDestinations() {
        return flights.size();
    }

    public static Passenger generatePassenger(String line) {
        String[] parts = line.split("\\s+");
        String id = parts[0];
        List<Flight> flights = new ArrayList<>();
        for (int i=1; i< parts.length; i++) {
            String destination;
            int miles;

            String[] flightParts = parts[i].split(":");
            destination = flightParts[0];
            miles = Integer.parseInt(flightParts[1]);

            flights.add(new Flight(destination, miles));
        }
        return new Passenger(id, flights);
    }

    @Override
    public String toString() {
        return String.format("Passenger [%s] totalMiles [%d] destinations [%d]", id, totalMiles(), numDestinations());
    }

    public String getId() {
        return id;
    }
}

public class FlightRewardsEvaluator {
    private List<Passenger> passengers;

    public FlightRewardsEvaluator() {
        passengers = new ArrayList<>();
    }

    public void loadFlights(InputStream is) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is));
        bufferedReader.lines().map(Passenger::generatePassenger).forEach(p -> passengers.add(p));
    }

    public void printPassengers(OutputStream os) {
        PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(os));
        passengers.stream()
                .sorted(Comparator.comparing(Passenger::totalMiles)
                        .reversed()
                        .thenComparing(Passenger::getId))
                .forEach(printWriter::println);
        printWriter.flush();
    }

    public Map<String, Integer> groupByDestination() {
        return passengers.stream()
                .flatMap(p -> p.flights.stream())
                .collect(Collectors.groupingBy(
                        Flight::getDestination,
                        TreeMap::new,
                        Collectors.summingInt(f -> 1)
                ));
    }

    static void wtf(Scanner sc) throws FileNotFoundException {
        PrintWriter pw = new PrintWriter(new FileOutputStream("data.txt"));
        while (sc.hasNextLine()){
            String line = sc.nextLine();
            if (line.equals("---")){
                break;
            }
            pw.println(line);
        }
        pw.flush();
    }


    public static void main(String[] args) throws Exception {
        FlightRewardsEvaluator evaluator = new FlightRewardsEvaluator();

        Scanner sc = new Scanner(System.in);
        wtf(sc);

        evaluator.loadFlights(new FileInputStream("data.txt"));

        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out, StandardCharsets.UTF_8));

        String command = sc.nextLine();
        switch (command) {
            case "PRINT":
                evaluator.printPassengers(System.out);
                break;

            case "GROUP":
                evaluator.groupByDestination().forEach((dest, cnt) ->
                        pw.printf("Destination [%s] passengers [%d]%n", dest, cnt));
                pw.flush();
                break;

            default:
                pw.println("Invalid command");
                pw.flush();
                break;
        }
    }

}
