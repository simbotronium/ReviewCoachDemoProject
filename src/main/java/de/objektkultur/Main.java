package de.objektkultur;

import java.util.ArrayList;
import java.util.List;

/**
 * for testing purposes only
 */
public class Main {
    public static void main(String[] args) {

        try {
            RefundService rs = new RefundService(OrderStore.withSampleData());
            System.out.println(rs.processRefund("O-1001", "DEFECT"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}