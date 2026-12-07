package se.iths.sebastian.lab3;


// + importera DatabaseManager från database-connection-biblioteket

import se.iths.sebastian.intro.databaser.DatabaseManager;
import se.iths.sebastian.lab3.model.Person;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main() {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = IO.readln().trim();

            switch (choice) {
                case "1" -> createPersonFromInput();
                case "2" -> showAllPersons();
                case "3" -> {
                    IO.println("Closing the program.");
                    running = false;
                }
                default -> IO.println("Unvalid choice, please try again.");
            }
        }
    }

    private static void printMenu() {
        IO.println("=== Menu ===");
        IO.println("1. Create a new person");
        IO.println("2. Show all persons");
        IO.println("3. Close");
        IO.print("Choice: ");
    }

    private static void createPersonFromInput() {
        try {
            IO.println("First name: ");
            String firstName = IO.readln();

            IO.println("Last name: ");
            String lastName = IO.readln();

            IO.println("Date of birth (ÅÅÅÅ-MM-DD): ");
            LocalDate dob = LocalDate.parse(IO.readln());

            IO.println("Income: ");
            Double income = Double.parseDouble(IO.readln());
            
            if (savePerson(firstName, lastName, income, dob)) {
                IO.println("Person successfully saved.");
            }
        } catch (DateTimeParseException | NumberFormatException e) {
            IO.println("ERROR!\n Incorrect formatting, person was not saved.");
        }
    }

    private static void showAllPersons() {
        List<Person> persons = getAllPersons();

        if (persons.isEmpty()) {
            IO.println("No people in the database.");
            return;
        }

        for (Person person : persons) {
            IO.println(person);
        }
    }

    private static List<Person> getAllPersons() {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT id, fornamn, efternamn, fodelsedatum, inkomst FROM person";

        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Person person = new Person(
                        resultSet.getInt("id"),
                        resultSet.getString("fornamn"),
                        resultSet.getString("efternamn"),
                        resultSet.getDate("fodelsedatum").toLocalDate(),
                        resultSet.getDouble("inkomst")
                );
                persons.add(person);
            }
        } catch (SQLException e) {
            IO.println("Could not show the desired data: " + e.getMessage());
        }

        return persons;
    }

    private static boolean savePerson(String firstName, String lastName, Double income, LocalDate dob) {
        String sql = "INSERT INTO person (fornamn, efternamn, fodelsedatum, inkomst) VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, firstName);
            statement.setString(2, lastName);
            statement.setDate(3, Date.valueOf(dob));
            statement.setDouble(4, income);
            statement.executeUpdate();

            return true;

        } catch (SQLException e) {
            IO.println("Could not save person: " + e.getMessage());
            return false;
        }
    }
}