import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//        Task1 Verilmis array-i artan ve azalan qaydada sirala

        int[] arr = new int[]{10, 3, 66, 2, 44, 77, 23, 43, 97, 54, 5};
        int eded = 0;

        System.out.println("Arrayin default veziyyeti - " + Arrays.toString(arr));

        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    eded = arr[j];
                    arr[j] = arr[i];
                    arr[i] = eded;
                }
            }
        }
        System.out.println("Arrayde artan sira ile duzulmesi - " + Arrays.toString(arr));

        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length ; j++) {
                if (arr[i] < arr[j]) {
                    eded = arr[j];
                    arr[j] = arr[i];
                    arr[i] = eded;
                }
            }
        }
        System.out.println("Arreyin azalan sira ile duzulmesi - " + Arrays.toString(arr) + "\n");

        Task2 Iki indeksdeki elementlerin yerini deyisdirilmesi

        Scanner scanner = new Scanner(System.in);

        int index_1 = 0;
        int index_2 = 0;

        System.out.println("Arrayin evvelki sirasi - " + Arrays.toString(arr));

        System.out.print("Daxil edin index_1 (0-10 intervalinda):");

        index_1 = scanner.nextInt();
        System.out.print("Daxil edin index_2 (0-10 intervalinda):");
        index_2 = scanner.nextInt();

        eded = arr[index_1];
        arr[index_1] = arr[index_2];
        arr[index_2] = eded;

        System.out.println("Arrayin deyisiklikden sonra sirasi - " + Arrays.toString(arr) + "\n");

        //Task3 Arrayde yalniz cut ededler saxla,tek ededleri sil

        int count = 0;
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0 && arr[i] != 0) {
                count++;
            }
        }
        int[] newArr = new int[count];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0 && arr[i] != 0) {
                newArr[j] = arr[i];
                j++;
            }
        }
        System.out.println("Hal hazirda olan arreyin veziyeti - " + Arrays.toString(arr));
        System.out.println("Arrayde olan cut edeler - " + Arrays.toString(newArr));

        int a = 5;
        int b = 3;

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("a - "+a+" b - "+b);

    }
}