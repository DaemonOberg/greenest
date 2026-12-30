package io.github.daemonoberg.greenest;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Greenest!");

        // Polymorphism allows different plant types to share a common reference type,
        // while Java selects the correct method implementation based on the actual object type.
        Plant laura = new Palm("Laura", 5.0);
        Plant olof = new Palm("Olof", 1.0);
        Plant igge = new Cactus("Igge", 0.2);
        Plant meatloaf = new CarnivorousPlant("Meatloaf", 0.7);

        DatabaseConnection dbc = new DatabaseConnection();
        try (Connection conn = dbc.getConnection()) {
            boolean isConnected = conn.isValid(2);
            if (isConnected) {
                System.out.println("Connected to Greenest!");
            } else  {
                System.err.println("Database connection is invalid!");
            }
        } catch (SQLException e) {
            System.err.println("A database connection error occurred!");
        }

        System.out.println(laura.getName() + " " + laura.calculateDailyRequirement() + " " + "L/day" + " " + "-" + " " + laura.getLiquidType());
        System.out.println(olof.getName() + " " + olof.calculateDailyRequirement() + " " + "L/day" + " " + "-" + " " + olof.getLiquidType());
        System.out.println(igge.getName() + " " + igge.calculateDailyRequirement() + " " + "L/day" + " " + "-" + " " + igge.getLiquidType());
        System.out.println(meatloaf.getName() + " " + meatloaf.calculateDailyRequirement() + " " + "L/day" + " " + "-" + " " +  meatloaf.getLiquidType());
    }
}
