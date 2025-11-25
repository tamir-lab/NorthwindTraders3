package com.pluralsight;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                What do you want to do?
                1) Display all products
                2) Display all customers
                0) Exit
                Select an option:""");
        boolean running = true;
        String choice;
        while (running) {
            choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    displayAllProducts(args);
                    running = false;
                }
                case "2" -> {
                    displayAllCustomers(args);
                    running = false;
                }
                case "0" -> System.exit(1);
                default -> System.out.println("Invalid input. Enter 1,2 or 0.");
            }
        }
        scanner.close();
    }

    private static void displayAllCustomers(String[] args) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            if (args.length != 2) {
                System.out.println("This application needs a Username and Password to run!");
                System.exit(1);
            }
            String username = args[0];
            String password = args[1];

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/northwind",
                    username,
                    password);
            String query = """
                    SELECT *
                    FROM customers
                    ORDER BY country;
                    """;
            preparedStatement = connection.prepareStatement(query);

            resultSet = preparedStatement.executeQuery();

            System.out.printf("%-40s %-30s %-30s %-30s %-30s%n", "Contact Name", "Company Name", "City", "Country", "Phone Number");
            System.out.print("-".repeat(150) + "\n");

            while (resultSet.next()) {
                String contactName = resultSet.getString("contactname");
                String companyName = resultSet.getString("companyname");
                String city = resultSet.getString("city");
                String country = resultSet.getString("country");
                String phone = resultSet.getString("phone");
                System.out.printf(
                        "%-40s| %-30s| %-30s| %-30s| %-30s%n",
                        contactName, companyName, city, country, phone
                );
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private static void displayAllProducts(String[] args) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            if (args.length != 2) {
                System.out.println("This application needs a Username and Password to run!");
                System.exit(1);
            }
            String username = args[0];
            String password = args[1];

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/northwind",
                    username,
                    password);
            String query = """
                    SELECT *
                    FROM products
                    ORDER BY country;
                    """;
            preparedStatement = connection.prepareStatement(query);

            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                System.out.println(resultSet.getString("ProductName"));
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
