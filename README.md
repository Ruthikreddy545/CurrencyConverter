# Currency Converter Java Application

This is a **Java-based Currency Converter** that uses a public REST API to fetch live exchange rates and converts amounts between currencies. The program handles HTTP requests, parses JSON responses, and displays the results in a structured format.

## Features

- Fetches real-time exchange rates from a public REST API.
- Converts amounts between any two valid currencies.
- Handles invalid currency codes gracefully.
- Fully implemented in Java without external libraries.
- Compatible with Java 11+ (uses `HttpClient`).

## Example Usage

------------ Currency Converter ------------
Enter Base Currency (e.g., USD): USD
Enter Target Currency (e.g., INR): INR
Enter Amount: 10

------------ Conversion Result ------------
Base Currency : USD
Target Currency : INR
Amount Entered : 10.0
Exchange Rate : 83.45
Converted Amount: 834.5