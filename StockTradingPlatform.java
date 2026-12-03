package codealpha_StockTradingPlatform;

import java.util.*;

class Stock {
    String symbol;
    String name;
    double price;

    Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }
}

class Holding {
    int quantity;
    double averagePrice;

    Holding(int quantity, double averagePrice) {
        this.quantity = quantity;
        this.averagePrice = averagePrice;
    }
}

class Portfolio {
    double cash = 100000;
    HashMap<String, Holding> holdings = new HashMap<>();

    void buy(Stock stock, int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        double cost = stock.price * quantity;

        if (cost > cash) {
            System.out.println("Insufficient balance!");
            return;
        }

        Holding h = holdings.get(stock.symbol);

        if (h == null) {
            holdings.put(stock.symbol,
                new Holding(quantity, stock.price));
        } else {
            double totalCost =
                h.averagePrice * h.quantity + cost;

            h.quantity += quantity;
            h.averagePrice = totalCost / h.quantity;
        }

        cash -= cost;
        System.out.println("Stock purchased successfully!");
    }

    void sell(Stock stock, int quantity) {
        Holding h = holdings.get(stock.symbol);

        if (quantity <= 0 || h == null ||
            quantity > h.quantity) {
            System.out.println("Invalid quantity!");
            return;
        }

        cash += stock.price * quantity;
        h.quantity -= quantity;

        if (h.quantity == 0) {
            holdings.remove(stock.symbol);
        }

        System.out.println("Stock sold successfully!");
    }

    void showPortfolio(HashMap<String, Stock> market) {
        double invested = 0;
        double currentValue = 0;

        System.out.println("\n----- MY PORTFOLIO -----");

        for (String symbol : holdings.keySet()) {
            Holding h = holdings.get(symbol);
            Stock s = market.get(symbol);

            double investment = h.averagePrice * h.quantity;
            double value = s.price * h.quantity;

            invested += investment;
            currentValue += value;

            System.out.println(symbol +
                " | Quantity: " + h.quantity +
                " | Average Price: " + h.averagePrice +
                " | Current Price: " + s.price +
                " | Value: " + value);
        }

        System.out.println("Available Cash: " + cash);
        System.out.println("Total Invested: " + invested);
        System.out.println("Current Stock Value: " + currentValue);
        System.out.println("Profit/Loss: " +
            (currentValue - invested));
        System.out.println("Total Portfolio Value: " +
            (cash + currentValue));
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Stock> market = new HashMap<>();

        market.put("TCS",
            new Stock("TCS", "Tata Consultancy", 3500));

        market.put("INFY",
            new Stock("INFY", "Infosys", 1800));

        market.put("RELIANCE",
            new Stock("RELIANCE", "Reliance", 2500));

        market.put("HDFC",
            new Stock("HDFC", "HDFC Bank", 1600));

        Portfolio portfolio = new Portfolio();

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. Update Stock Prices");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    for (Stock s : market.values()) {
                        System.out.println(
                            s.symbol + " - " +
                            s.name + " - Rs." + s.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter stock symbol: ");
                    String buySymbol = sc.next().toUpperCase();

                    Stock buyStock = market.get(buySymbol);

                    if (buyStock == null) {
                        System.out.println("Stock not found!");
                        break;
                    }

                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    portfolio.buy(buyStock, buyQty);
                    break;

                case 3:
                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = sc.next().toUpperCase();

                    Stock sellStock = market.get(sellSymbol);

                    if (sellStock == null) {
                        System.out.println("Stock not found!");
                        break;
                    }

                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    portfolio.sell(sellStock, sellQty);
                    break;

                case 4:
                    portfolio.showPortfolio(market);
                    break;

                case 5:
                    Random random = new Random();

                    for (Stock s : market.values()) {
                        double change =
                            random.nextDouble() * 0.10 - 0.05;

                        s.price = s.price * (1 + change);
                    }

                    System.out.println("Stock prices updated!");
                    break;

                case 6:
                    System.out.println("Thank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}