package WorkingWithFiles;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String inputFile = "input.txt";
        String outputFile = "output.txt";
        try{
            File file = new File(inputFile);
            Scanner scanner = new Scanner(file);
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            scanner.close();
            int sum = a+b;
            FileWriter fileWriter = new FileWriter(outputFile); //
            PrintWriter printWriter = new PrintWriter(fileWriter);
            printWriter.println(sum);
            System.out.println(sum);
            printWriter.close();

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден !");
        } catch (IOException e) {
            System.out.println("Файл не записан !");;
        }


    }
}







