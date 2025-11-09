import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача №1");
        int[] inputArray1 = {15, 25, 10, 44, 50};
        int sum = 0;
        int max = inputArray1[0];
        int min = inputArray1[0];
        {
            int i = 0;
            while (i < inputArray1.length) {
                i++;
            }
        }
        System.out.println(Arrays.toString(inputArray1));
        for (int i : inputArray1) {
            sum += i;
        }
        for (int i : inputArray1) {
            if (i > max) {
                max = i;
            }
        }
        for (int i : inputArray1) {
            if (i < min)
            {
                min = i;
            }
        }
        float middle =(float) sum / inputArray1.length;
        float[] outputArray1 = {sum, max, min, middle};
        System.out.println(Arrays.toString(outputArray1));
        System.out.println("Задача №2");
        int [] inputArray2 = {150, 211, 436, 59, 1258};
        float [] outputArray2 = new float[5];
        for (int i = 0; i < inputArray2.length; i++) {
            float tax = (float) (inputArray2[i] * 0.13);
            outputArray2[i] = tax;
        }
        System.out.println(Arrays.toString(inputArray2));
        System.out.println(Arrays.toString(outputArray2));
        System.out.println("Задача №3");
        int [] inputArray3 = {12000, 3000, 5500, 4000, 10};
        boolean [] outputArray3 = new boolean[5];
        for (int i = 0; i < inputArray3.length; i++) {
            if (inputArray3 [i] > 5000) {
                outputArray3 [i] = true;
            } else {
                outputArray3 [i] = false;
            }
        }
        System.out.println(Arrays.toString(outputArray3));
        System.out.println(Arrays.toString(inputArray3));
        System.out.println("Задача №4");
        int[] inputArray4 = {15000, 25000, 10000, -44000, 50000};
        boolean outPutArray4 = true;
        for (int balance : inputArray4) {
            if (balance < 0) {
                outPutArray4 = false;
                break;
            }
        }
        System.out.println(Arrays.toString(inputArray4));
        System.out.println(outPutArray4);
        System.out.println("задача №5");
        int[] inputArray5 = {150, 250, 10, -440, 50};
        int outPutArray5 = 0;
        for (int balance : inputArray4) {
            if (balance > 0) outPutArray5++;}
        System.out.println(Arrays.toString(inputArray5));
        System.out.println(outPutArray5);
    }
}