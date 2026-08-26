package de.objektkultur;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Calculator {

    public static int addFromFile() {
        try {
            InputStream is = Calculator.class.getResourceAsStream("/a.txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));

            int a = Integer.parseInt(reader.readLine().trim());
            int b = Integer.parseInt(reader.readLine().trim());

            return a + b;
        } catch (Exception e) {}

        return 0;
    }

}
