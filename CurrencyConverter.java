import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("------------ Currency Converter ------------");

        System.out.print("Enter Base Currency (e.g., USD): ");
        String baseCurrency = sc.nextLine().toUpperCase();

        System.out.print("Enter Target Currency (e.g., INR): ");
        String targetCurrency = sc.nextLine().toUpperCase();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        sc.close();

        String url = "https://api.exchangerate-api.com/v4/latest/" + baseCurrency;

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            String body = response.body();

            // Check if response contains "rates"
            if (!body.contains("\"rates\"")) {
                System.out.println("Invalid Base Currency or API Error!");
                return;
            }

            // Extract the target currency value using simple string parsing
            String search = "\"" + targetCurrency + "\":";
            int index = body.indexOf(search);

            if (index == -1) {
                System.out.println("Invalid Target Currency!");
                return;
            }

            int start = index + search.length();
            int end = start;

            // Read until we find a comma or closing brace
            while (end < body.length() && (Character.isDigit(body.charAt(end)) || body.charAt(end) == '.')) {
                end++;
            }

            double rate = Double.parseDouble(body.substring(start, end));
            double convertedAmount = amount * rate;

            System.out.println("\n------------ Conversion Result ------------");
            System.out.println("Base Currency   : " + baseCurrency);
            System.out.println("Target Currency : " + targetCurrency);
            System.out.println("Amount Entered  : " + amount);
            System.out.println("Exchange Rate   : " + rate);
            System.out.println("Converted Amount: " + convertedAmount);
            System.out.println("-------------------------------------------");

        } catch (Exception e) {
            System.out.println("Error fetching data from the API.");
            e.printStackTrace();
        }
    }
}
