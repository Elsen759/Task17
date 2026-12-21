import java.awt.*;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Task1 Arrayi siralamadan ikinci en boyuk ededi tap

//        int[] arr = new int[]{44, 75, 32, 90, 87, 99, 65, 49, 23, 53, 39, 34};
//
//        int maxNumber = 0;
//        int secondMaxNumber = 0;
//
//        for (int i = 0; i < arr.length - 1; i++) {
//
//            if (maxNumber < arr[i]) {
//                secondMaxNumber = maxNumber;
//                maxNumber = arr[i];
//            } else {
//                if (arr[i] > secondMaxNumber) {
//                    secondMaxNumber = arr[i];
//                }
//            }
//        }
//        System.out.println("Movcud array - "+Arrays.toString(arr));
//        System.out.println("En boyuk eded -"+maxNumber+"\nEn boyuk ikinci eded -"+secondMaxNumber);
//
//        //Task2 Siralanmis arrayden tekrarlanan elementleri silin ve yalniz unikal elementler qalsin
//
//        if (arr.length != 0) {
//            for (int i = 0; i < arr.length; i++) {
//                for (int j = i + 1; j < arr.length; j++) {
//                    if (arr[i] > arr[j]) {
//                        int eded = arr[i];
//                        arr[i] = arr[j];
//                        arr[j] = eded;
//                    }
//                }
//            }
//
//            int diferentCount = 1;
//            for (int i = 0; i < arr.length - 1; i++) {
//                if (arr[i] != arr[i + 1]) {
//                    diferentCount++;
//                }
//            }
//
//            int[] newArr = new int[diferentCount];
//            int number = 0;
//            for (int i = 0; i < arr.length; i++) {
//                if (i == 0) {
//                    newArr[number] = arr[i];
//                } else {
//                    if (arr[i - 1] != arr[i]) {
//                        newArr[++number] = arr[i];
//                    }
//                }
//            }
//            System.out.print("Arrayde olan ededler - " + Arrays.toString(newArr));
//
//        } else {
//            System.out.println("Arrayde element yoxdur!!!");
//        }

        //Task3 Iki eded qebul edib onlari toplayan method

//        System.out.println("Iki ededdin cemi - " + addNumbers(6, 6));
//        System.out.println("Methoda verilen eded cutdur? - " + isEven(4));
//        System.out.println("Daxil etyiniz ededin factoriali - "+factorial(5));
//        System.out.println("En boyuk eded - "+bigNumber(5, 33, 2));

        //Task4 Boyuk herfliye cevirmek

//        Scanner scanner = new Scanner(System.in);

//        System.out.print("Soz daxil boyuk herfli edek - ");
//        String word = scanner.next();
//        System.out.print(word.toUpperCase(Locale.ROOT));

        //Task5 Daxil edilmis herfin nece defe sozde tekrarlandigini goster

        System.out.print("Herf daxil edin,hemin sozde nece defe tekrarlandigini deyek - ");
        String letter = new Scanner(System.in).next();
        char nowLetter = letter.charAt(0);
        String word = "Azerbaycan";
        int count = 0;

        for (int i = 0; i < word.length(); i++) {
            if ( word.toLowerCase().charAt(i) == nowLetter ){
                count++;
            }
        }
        System.out.println(letter+" herfi "+count+" defe istifade olunub");
    }

    static int addNumbers(int x1, int x2) {
        return x1 + x2;
    }

    static boolean isEven(int x) {
        return x % 2 == 0 && x != 0;
    }

    static int bigNumber(int x1, int x2, int x3) {
        if (x1 > x2 && x1 > x2) {
            return x1;
        } else if (x2 > x1 && x2 > x3) {
            return x2;
        } else {
            return x3;
        }
    }

    static int factorial(int x) {
        if (x <= 1) {
            return 1;
        }
        return x * factorial(x - 1);
    }

}