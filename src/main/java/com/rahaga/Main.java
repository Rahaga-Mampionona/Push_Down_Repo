package com.rahaga;

public class Main {

    public static void main(String[] args) throws Exception {

        DataRetriever dr = new DataRetriever();

        System.out.println("=== Q1 ===");
        dr.findInvoiceTotals().forEach(System.out::println);

        System.out.println("\n=== Q3 ===");
        System.out.println(dr.computeStatusTotals());

        System.out.println("\n=== Q4 ===");
        System.out.println(dr.computeWeightedTurnover());
    }
}
