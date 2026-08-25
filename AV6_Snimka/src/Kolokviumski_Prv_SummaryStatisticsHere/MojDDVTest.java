package Kolokviumski_Prv_SummaryStatisticsHere;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class MojDDVTest {

    static class AmountNotAllowedException extends Exception {
        public AmountNotAllowedException(double amount) {
            super(String.format("Receipt with amount %.2f is not allowed to be scanned", amount));
        }
    }

    enum TaxType {A, B, V}

    static class Item {
        private final int price;
        private TaxType taxType;

        public Item(int price) {
            this.price = price;
        }

        public void setTaxType(TaxType taxType) {
            this.taxType = taxType;
        }

        public double taxAmount() {
            if (taxType == TaxType.A) {
                return 0.18 * price;
            } else if (taxType == TaxType.B) {
                return 0.05 * price;
            } else {
                return 0;
            }
        }
    }

    static class Receipt {
        private final int id;
        private final List<Item> items;

        public Receipt(int id, List<Item> items) {
            this.id = id;
            this.items = items;
        }

        public double taxReturn() {
            return items.stream().mapToDouble(Item::taxAmount).sum();
        }

        public double totalAmount() {
            double sum = 0;
            for (Item item : items) {
                sum += item.price;
            }
            return sum;
        }

        @Override
        public String toString() {
            return this.id + " " + totalAmount() + " " + taxReturn() + "\n";
        }

        public static Receipt createReceipt(String line) throws AmountNotAllowedException {
            String[] parts = line.split("\\s+");
            int receiptId = Integer.parseInt(parts[0]);
            List<Item> receiptItems = new ArrayList<>();
            for (int i = 1; i < parts.length; i++) {
                if (Character.isDigit(parts[i].charAt(0))) {
                    Item newItem = new Item(Integer.parseInt(parts[i]));
                    receiptItems.add(newItem);
                } else {
                    receiptItems.getLast().setTaxType(TaxType.valueOf(parts[i]));
                }
            }

            Receipt receipt = new Receipt(receiptId, receiptItems);
            if (receipt.totalAmount() > 30000) {
                throw new AmountNotAllowedException(receipt.totalAmount());
            }
            return receipt;
        }
    }

    static class MojDDV {
        private List<Receipt> receipts;

        public MojDDV() {
        }

        public void readRecords(InputStream inputStream) throws AmountNotAllowedException {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

            this.receipts = bufferedReader.lines()
                    .map(line -> {
                        try {
                            return Receipt.createReceipt(line);
                        } catch (AmountNotAllowedException e) {
                            System.out.println(e.getMessage());
                            return null;
                        }
                    })
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
        }

        public void printSorted(OutputStream outputStream) {
            PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(outputStream));
            this.receipts
                    .stream()
                    .sorted(Comparator.comparing(Receipt::taxReturn)
                            .thenComparing(Receipt::totalAmount))
                    .forEach(printWriter::print);
            printWriter.close();
        }

        public void printStatistics(OutputStream outputStream) {
            PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(outputStream));
            DoubleSummaryStatistics stats = receipts.stream().mapToDouble(Receipt::taxReturn).summaryStatistics();
            printWriter.printf("min: %.2f max: %.2f sum: %.2f count: %d average: %.2f", stats.getMin(), stats.getMax(), stats.getSum(), stats.getCount(), stats.getAverage());
            printWriter.close();
        }
    }

    public static void main(String[] args) {
        MojDDV mojDDV = new MojDDV();
        System.out.println("===READING RECORDS FROM INPUT STREAM===");
        try {
            mojDDV.readRecords(System.in);
        } catch (AmountNotAllowedException e) {
            System.out.println(e.getMessage());
        }


        System.out.println("===PRINTING SORTED RECORDS BY TAX RETURNS TO OUTPUT STREAM===");
        mojDDV.printSorted(System.out);

        System.out.println("===PRINTING SUMMARY STATISTICS FOR TAX RETURNS TO OUTPUT STREAM===");
        mojDDV.printStatistics(System.out);

    }
}
