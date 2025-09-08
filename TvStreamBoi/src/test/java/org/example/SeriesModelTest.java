package org.example;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

public class SeriesModelTest {

    public static void main(String[] args) {
        testCaptureSeries();
        testSearchSeries();
        testUpdateSeries();
        testDeleteSeries();
        testPrintReport();
        System.out.println("All tests completed!");
    }

    // Test 1: Capture a new series
    public static void testCaptureSeries() {
        System.out.println("=== Test 1: Capture Series ===");

        // Prepare test input
        String input = "123\nTest Series\n12\n24\n";
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        Scanner testScanner = new Scanner(inputStream);

        // Create SeriesModel instance
        SeriesModel model = new SeriesModel();

        // Use reflection to access private scanner field for testing
        try {
            java.lang.reflect.Field scannerField = SeriesModel.class.getDeclaredField("scanner");
            scannerField.setAccessible(true);
            scannerField.set(model, testScanner);
        } catch (Exception e) {
            System.out.println("Error setting up test: " + e.getMessage());
            return;
        }

        // Call the method to test
        model.captureSeries();

        // Verify the series was added
        try {
            java.lang.reflect.Field countField = SeriesModel.class.getDeclaredField("count");
            countField.setAccessible(true);
            int count = (int) countField.get(model);

            if (count == 1) {
                System.out.println("✓ Capture series test PASSED");
            } else {
                System.out.println("✗ Capture series test FAILED - Expected count: 1, Actual: " + count);
            }
        } catch (Exception e) {
            System.out.println("Error verifying test: " + e.getMessage());
        }
    }

    // Test 2: Search for a series
    public static void testSearchSeries() {
        System.out.println("\n=== Test 2: Search Series ===");

        // Prepare test input
        String input = "123\n";
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        Scanner testScanner = new Scanner(inputStream);

        // Create SeriesModel instance and add test data
        SeriesModel model = new SeriesModel();

        // Use reflection to add test data and set scanner
        try {
            java.lang.reflect.Field seriesListField = SeriesModel.class.getDeclaredField("seriesList");
            seriesListField.setAccessible(true);
            String[][] seriesList = (String[][]) seriesListField.get(model);

            // Add test data
            seriesList[0][0] = "123";
            seriesList[0][1] = "Test Series";
            seriesList[0][2] = "12";
            seriesList[0][3] = "24";

            java.lang.reflect.Field countField = SeriesModel.class.getDeclaredField("count");
            countField.setAccessible(true);
            countField.set(model, 1);

            java.lang.reflect.Field scannerField = SeriesModel.class.getDeclaredField("scanner");
            scannerField.setAccessible(true);
            scannerField.set(model, testScanner);
        } catch (Exception e) {
            System.out.println("Error setting up test: " + e.getMessage());
            return;
        }

        // Redirect System.out to capture output
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        // Call the method to test
        model.searchSeries();

        // Restore System.out
        System.setOut(originalOut);

        // Check if output contains expected text
        String output = outputStream.toString();
        if (output.contains("Test Series") && output.contains("123")) {
            System.out.println("✓ Search series test PASSED");
        } else {
            System.out.println("✗ Search series test FAILED");
            System.out.println("Output was: " + output);
        }
    }

    // Test 3: Update series age restriction
    public static void testUpdateSeries() {
        System.out.println("\n=== Test 3: Update Series ===");

        // Prepare test input (first enters ID, then valid age)
        String input = "123\n15\n";
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        Scanner testScanner = new Scanner(inputStream);

        // Create SeriesModel instance and add test data
        SeriesModel model = new SeriesModel();

        // Use reflection to add test data and set scanner
        try {
            java.lang.reflect.Field seriesListField = SeriesModel.class.getDeclaredField("seriesList");
            seriesListField.setAccessible(true);
            String[][] seriesList = (String[][]) seriesListField.get(model);

            // Add test data
            seriesList[0][0] = "123";
            seriesList[0][1] = "Test Series";
            seriesList[0][2] = "12"; // Original age
            seriesList[0][3] = "24";

            java.lang.reflect.Field countField = SeriesModel.class.getDeclaredField("count");
            countField.setAccessible(true);
            countField.set(model, 1);

            java.lang.reflect.Field scannerField = SeriesModel.class.getDeclaredField("scanner");
            scannerField.setAccessible(true);
            scannerField.set(model, testScanner);
        } catch (Exception e) {
            System.out.println("Error setting up test: " + e.getMessage());
            return;
        }

        // Call the method to test
        model.updateSeries();

        // Verify the age was updated
        try {
            java.lang.reflect.Field seriesListField = SeriesModel.class.getDeclaredField("seriesList");
            seriesListField.setAccessible(true);
            String[][] seriesList = (String[][]) seriesListField.get(model);

            if ("15".equals(seriesList[0][2])) {
                System.out.println("✓ Update series test PASSED");
            } else {
                System.out.println("✗ Update series test FAILED - Expected age: 15, Actual: " + seriesList[0][2]);
            }
        } catch (Exception e) {
            System.out.println("Error verifying test: " + e.getMessage());
        }
    }

    // Test 4: Delete a series
    public static void testDeleteSeries() {
        System.out.println("\n=== Test 4: Delete Series ===");

        // Prepare test input
        String input = "123\n";
        InputStream inputStream = new ByteArrayInputStream(input.getBytes());
        Scanner testScanner = new Scanner(inputStream);

        // Create SeriesModel instance and add test data
        SeriesModel model = new SeriesModel();

        // Use reflection to add test data and set scanner
        try {
            java.lang.reflect.Field seriesListField = SeriesModel.class.getDeclaredField("seriesList");
            seriesListField.setAccessible(true);
            String[][] seriesList = (String[][]) seriesListField.get(model);

            // Add test data
            seriesList[0][0] = "123";
            seriesList[0][1] = "Test Series";
            seriesList[0][2] = "12";
            seriesList[0][3] = "24";

            java.lang.reflect.Field countField = SeriesModel.class.getDeclaredField("count");
            countField.setAccessible(true);
            countField.set(model, 1);

            java.lang.reflect.Field scannerField = SeriesModel.class.getDeclaredField("scanner");
            scannerField.setAccessible(true);
            scannerField.set(model, testScanner);
        } catch (Exception e) {
            System.out.println("Error setting up test: " + e.getMessage());
            return;
        }

        // Call the method to test
        model.deleteSeries();

        // Verify the series was deleted
        try {
            java.lang.reflect.Field countField = SeriesModel.class.getDeclaredField("count");
            countField.setAccessible(true);
            int count = (int) countField.get(model);

            if (count == 0) {
                System.out.println("✓ Delete series test PASSED");
            } else {
                System.out.println("✗ Delete series test FAILED - Expected count: 0, Actual: " + count);
            }
        } catch (Exception e) {
            System.out.println("Error verifying test: " + e.getMessage());
        }
    }

    // Test 5: Print report
    public static void testPrintReport() {
        System.out.println("\n=== Test 5: Print Report ===");

        // Create SeriesModel instance and add test data
        SeriesModel model = new SeriesModel();

        // Use reflection to add test data
        try {
            java.lang.reflect.Field seriesListField = SeriesModel.class.getDeclaredField("seriesList");
            seriesListField.setAccessible(true);
            String[][] seriesList = (String[][]) seriesListField.get(model);

            // Add test data
            seriesList[0][0] = "123";
            seriesList[0][1] = "Test Series";
            seriesList[0][2] = "12";
            seriesList[0][3] = "24";

            java.lang.reflect.Field countField = SeriesModel.class.getDeclaredField("count");
            countField.setAccessible(true);
            countField.set(model, 1);
        } catch (Exception e) {
            System.out.println("Error setting up test: " + e.getMessage());
            return;
        }

        // Redirect System.out to capture output
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        // Call the method to test
        model.printReport();

        // Restore System.out
        System.setOut(originalOut);

        // Check if output contains expected text
        String output = outputStream.toString();
        if (output.contains("Test Series") && output.contains("123") &&
                output.contains("12") && output.contains("24")) {
            System.out.println("✓ Print report test PASSED");
        } else {
            System.out.println("✗ Print report test FAILED");
            System.out.println("Output was: " + output);
        }
    }
}