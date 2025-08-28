package io.github.anhoang1005;

import io.github.anhoang1005.interfaces.DataConverter;
import io.github.anhoang1005.interfaces.DataDetector;
import io.github.anhoang1005.interfaces.DataNormalizer;
import io.github.anhoang1005.interfaces.impl.IDataConverter;
import io.github.anhoang1005.interfaces.impl.IDataDetector;
import io.github.anhoang1005.interfaces.impl.IDataNormalizer;
import io.github.anhoang1005.model.DataDetail;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String input = scanner.nextLine();
            DataDetector dataDetector = new IDataDetector();
            System.out.println(dataDetector.parseDateTimeToTimestamp(input));
        }
    }
}