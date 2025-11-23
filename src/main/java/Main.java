import java.util.Scanner;

public class Main {
    // exp
    /*
    public static double exp(int x, int step) {
        return (step == 0) ? 1 : exp(x, step - 1) + (power(x, step) / factorial(step));
    }

    public static double power(int base, int degree) {
        return (degree == 0) ? 1 : base * power(base, degree - 1);
    }

    public static double factorial(int n) {
        return (n <= 1) ? 1 : n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int ACCURACY = 40;
        double exponent = exp(number, ACCURACY);
        System.out.println(exponent);
        scanner.close();
    }*/

    //N!!
    /*
    public static double factorial(double n) {
        return (n <= 1) ? 1 : n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double number = scanner.nextInt();

        System.out.println(factorial(factorial(number)));
        scanner.close();
    }*/

    //bubbleSort
    /**
     * Сравнивает два числа
     * @param a первое число
     * @param b второе число
     * @return -1 если a < b, 0 если a == b, 1 если a > b
     */
    public static int compare(int a, int b) {
        if (a < b) {
            return -1;
        } else if (a > b) {
            return 1;
        } else {
            return 0;
        }
    }

    /**
     * Меняет местами элементы массива с индексами i и j
     * @param arr массив
     * @param i индекс первого элемента
     * @param j индекс второго элемента
     */
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * Сортирует массив методом пузырька
     * @param arr массив для сортировки
     * @return отсортированный массив
     */
    public static int[] sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return arr;
        }

        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                // Используем метод compare для сравнения элементов
                if (compare(arr[j], arr[j + 1]) > 0) {
                    // Используем метод swap для обмена элементов
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }

            // Если на этой итерации не было обменов, массив уже отсортирован
            if (!swapped) {
                break;
            }
        }

        return arr;
    }

    // Метод для вывода массива (для тестирования)
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Тестирование
    public static void main(String[] args) {
        int[] testArray1 = {64, 34, 25, 12, 22, 11, 90};
        int[] testArray2 = {5, 1, 4, 2, 8};
        int[] testArray3 = {1};
        int[] testArray4 = {};

        System.out.println("Исходные массивы:");
        printArray(testArray1);
        printArray(testArray2);
        printArray(testArray3);
        printArray(testArray4);

        System.out.println("\nОтсортированные массивы:");
        printArray(sort(testArray1));
        printArray(sort(testArray2));
        printArray(sort(testArray3));
        printArray(sort(testArray4));

        // Тестирование метода compare
        System.out.println("\nТестирование compare:");
        System.out.println("compare(5, 10) = " + compare(5, 10));  // -1
        System.out.println("compare(10, 5) = " + compare(10, 5));  // 1
        System.out.println("compare(5, 5) = " + compare(5, 5));    // 0

        // Тестирование метода swap
        int[] swapTest = {1, 2, 3};
        System.out.println("\nТестирование swap:");
        System.out.print("До swap: ");
        printArray(swapTest);
        swap(swapTest, 0, 2);
        System.out.print("После swap(0, 2): ");
        printArray(swapTest);
    }

    //recAverage
    /*
    public static float aver(int[] arrAver) {
        int sum = reSum(arrAver, 0);
        return (float) sum / arrAver.length;
    }

    public static int reSum(int[] arrAver, int i) {
        if (i == arrAver.length) {return 0;}
        return arrAver[i] + reSum(arrAver, ++i);
    }

    public static void main(String[] args) {
        int[] arr = {10, 100, 50, 60, 35, 76, 108};
        System.out.println(aver(arr));
    }*/

    //binTree
    /*
    public static int find(int number, int nodeIndex, int[] treeF) {

        if (number == treeF[nodeIndex]) return nodeIndex;
        int r = 0;

        if (2 * nodeIndex + 1 < treeF.length) {
            r = find(number, 2 * nodeIndex + 1, treeF);
            if (r >= 0) {return r;}
        }

        if (2 * nodeIndex + 2 < treeF.length) {
            r = find(number, 2 * nodeIndex + 2, treeF);
            if (r >= 0) {return r;}
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] tree = {1, 11, 12, 111, 112, 121, 122,
                1111, 1112, 1121, 1122, 1211, 1212, 1221, 1222};
        int num1 = 1211;
        int num2 = 0;
        for (int i = 0; i < tree.length; ++i) {
            num1 = tree[i] > num1 ? tree[i] : num1;
        }
        int num3 = 0;
        for (int i = 0; i < tree.length; ++i) {
            num1 = tree[i] < num1 ? tree[i] : num1;
        }

        int index1 = find(num1, 0, tree);
        int index = find(num2, 0, tree);
        int index = find(num3, 0, tree);
        System.out.println(index1);
        System.out.println(index1);
        System.out.println(index1);

        char[] ans = new char[3];
        for (int i = 0; i < 3; ++i){
            if (index % 2 == 1) {
                ans[i] = 'l';
                index = (index - 1) / 2;
            }
            else if (index % 2 == 0) {
                ans[i] = 'r';
                index = (index - 2) / 2;
            }
        }for (int i = ans.length - 1; i > -1; --i) {
            System.out.print(ans[i]);
        }
    }*/

}
