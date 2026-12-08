package ua.university;

import java.util.Arrays;

/**
 * BasicOperators class contains a set of static methods
 * for practicing Java operators, loops, arrays, and branching.
 */
public class BasicOperators {

    /**
     * Returns the sum and average of three integers.
     *
     * @param a first integer
     * @param b second integer
     * @param c third integer
     * @return double array where [0] is the sum and [1] is the average
     */
    public static double[] sumAndAverage(int a, int b, int c) {
        double sum = (double) a + b + c; // приводимо до double, щоб мати точне ділення й уникнути переповнення int
        return new double[]{sum, sum / 3.0};
    }

    /**
     * Returns the maximum of three integers.
     *
     * @param a first integer
     * @param b second integer
     * @param c third integer
     * @return the largest of the three values
     */
    public static int maxOfThree(int a, int b, int c) {
        return Math.max(a, Math.max(b, c)); // порівнюємо a з більшим із пари (b, c)
    }

    /**
     * Returns the corresponding grade letter for a given numeric score.
     * <p>
     * The grading scale is as follows:
     * <ul>
     *     <li>90-100: 'A'</li>
     *     <li>80-89:  'B'</li>
     *     <li>70-79:  'C'</li>
     *     <li>60-69:  'D'</li>
     *     <li>50-59:  'E'</li>
     *     <li>0-49:   'F'</li>
     * </ul>
     *
     * @param score the numeric score, expected to be between 0 and 100 inclusive
     * @return the grade letter corresponding to the given score
     * @throws IllegalArgumentException if {@code score} is less than 0 or greater than 100
     */
    public static char gradeFromScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }
        // перевіряємо межі оцінок від найвищої до найнижчої
        if (score >= 90) return 'A';
        if (score >= 80) return 'B';
        if (score >= 70) return 'C';
        if (score >= 60) return 'D';
        if (score >= 50) return 'E';
        return 'F';
    }

    /**
     * Returns the English name of the day of the week for a number 1-7,
     * where 1 is Monday and 7 is Sunday.
     * <p>
     * Returned values are exactly:
     * {@code "Monday"}, {@code "Tuesday"}, {@code "Wednesday"},
     * {@code "Thursday"}, {@code "Friday"}, {@code "Saturday"}, {@code "Sunday"}.
     *
     * @param day the day number, from 1 (Monday) to 7 (Sunday)
     * @return the English name of the day
     * @throws IllegalArgumentException if {@code day} is less than 1 or greater than 7
     */
    public static String dayOfWeek(int day) {
        if (day < 1 || day > 7) {
            throw new IllegalArgumentException("Day must be between 1 and 7");
        }
        // зберігаємо назви днів у масиві та беремо потрібний за індексом day - 1
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        return days[day - 1];
    }

    /**
     * Returns an array counting down from n to 1.
     *
     * @param n the starting value
     * @return an array holding n, n-1, ..., 1; an empty array if {@code n} is 0
     * @throws IllegalArgumentException if {@code n} is negative
     */
    public static int[] countdown(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        int[] result = new int[n]; // n == 0 створиться порожній масив
        for (int i = 0; i < n; i++) {
            result[i] = n - i; // заповнюємо числами від n до 1
        }
        return result;
    }

    /**
     * Returns the factorial of n.
     *
     * @param n the number whose factorial is calculated
     * @return the factorial of {@code n}; 1 when {@code n} is 0
     * @throws IllegalArgumentException if {@code n} is negative
     */
    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        long result = 1; // для 0 та 1 одразу повернеться 1
        for (int i = 2; i <= n; i++) {
            result *= i; // послідовно перемножуємо числа від 2 до n
        }
        return result;
    }

    /**
     * Returns a reversed copy of the array.
     *
     * @param arr the array to reverse; must not be null
     * @return a new array holding the elements in reverse order;
     *         the argument is left unchanged
     * @throws IllegalArgumentException if {@code arr} is null
     */
    public static int[] reverseArray(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("Array must not be null");
        int[] reversed = new int[arr.length]; // створюємо новий масив, не змінюючи початковий
        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i]; // копіюємо елементи з кінця на початок
        }
        return reversed;
    }

    /**
     * Returns the sum of all elements in a 2D array (matrix).
     *
     * @param matrix the matrix to sum; must not be null
     * @return the sum of every element; 0 for a matrix with no elements
     * @throws IllegalArgumentException if {@code matrix} is null
     */
    public static int sumMatrix(int[][] matrix) {
        if (matrix == null) throw new IllegalArgumentException("Matrix must not be null");
        int sum = 0;
        for (int[] row : matrix) { // перебираємо рядки матриці
            if (row == null) throw new IllegalArgumentException("Matrix row must not be null");
            for (int val : row) {  // додаємо кожен елемент рядка до загальної суми
                sum += val;
            }
        }
        return sum;
    }

    /**
     * Checks if a string is a palindrome.
     * <p>
     * Comparison is case-sensitive and takes every character into account,
     * including spaces and punctuation.
     *
     * @param s the string to check; must not be null
     * @return {@code true} if {@code s} reads the same forwards and backwards
     * @throws IllegalArgumentException if {@code s} is null
     */
    public static boolean isPalindrome(String s) {
        if (s == null) throw new IllegalArgumentException("String must not be null");
        int n = s.length();
        for (int i = 0; i < n / 2; i++) {
            // порівнюємо симетричні символи з початку та з кінця рядка
            if (s.charAt(i) != s.charAt(n - 1 - i)) return false;
        }
        return true;
    }

    /**
     * Returns the minimum and maximum of an array.
     *
     * @param arr the array to scan; must not be null or empty
     * @return double-element array where [0] is the minimum and [1] is the maximum
     * @throws IllegalArgumentException if {@code arr} is null or empty
     */
    public static int[] findMinMax(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        int min = arr[0], max = arr[0]; // беремо перший елемент за початкові мінімум і максимум
        for (int val : arr) {
            if (val < min) min = val;
            if (val > max) max = val;
        }
        return new int[]{min, max};
    }

    /**
     * Returns an n x n multiplication table.
     * <p>
     * The element at row i and column j holds the product (i + 1) * (j + 1).
     *
     * @param n the size of the table
     * @return a matrix of n rows by n columns
     * @throws IllegalArgumentException if {@code n} is less than 1
     */
    public static int[][] multiplicationTable(int n) {
        if (n < 1) throw new IllegalArgumentException("Size must be at least 1");
        int[][] table = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                table[i][j] = (i + 1) * (j + 1); // індекси йдуть з 0, тому додаємо 1
            }
        }
        return table;
    }

    /**
     * Returns all even numbers from 2 up to and including n.
     *
     * @param n the upper bound, inclusive
     * @return an array of even numbers in ascending order;
     *         an empty array if {@code n} is less than 2
     */
    public static int[] evenNumbersUpToN(int n) {
        if (n < 2) return new int[0]; // якщо n < 2, парних чисел від 2 немає
        int[] evens = new int[n / 2]; // кількість парних чисел від 2 до n рівна n / 2
        for (int i = 0; i < evens.length; i++) {
            evens[i] = (i + 1) * 2;   // 2, 4, 6, ...
        }
        return evens;
    }

    /**
     * Checks if a number is prime.
     *
     * @param n the number to check
     * @return {@code true} if {@code n} is prime;
     *         {@code false} for any {@code n} less than 2
     */
    public static boolean isPrime(int n) {
        if (n < 2) return false; // числа менші за 2 не є простими
        // щукаємо дільники лише до квадратного кореня з n
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    /**
     * Counts vowels in a string.
     * <p>
     * Only the Latin vowels a, e, i, o, u are counted, in both lower
     * and upper case. The letter y is not counted.
     *
     * @param s the string to scan; must not be null
     * @return the number of vowels found
     * @throws IllegalArgumentException if {@code s} is null
     */
    public static int countVowels(String s) {
        if (s == null) throw new IllegalArgumentException("String must not be null");
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            // кщо символ знайдено серед латинських голосних (indexOf >= 0) збільшуємо лічильник
            if ("aeiouAEIOU".indexOf(s.charAt(i)) >= 0) count++;
        }
        return count;
    }

    /**
     * Returns the first n Fibonacci numbers, starting with 0 and 1.
     *
     * @param n how many numbers to return
     * @return an array holding 0, 1, 1, 2, 3, ... of length {@code n};
     *         an empty array if {@code n} is 0
     * @throws IllegalArgumentException if {@code n} is negative
     */
    public static int[] fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        int[] fib = new int[n];
        if (n > 0) fib[0] = 0; // перше число Фібоначчі
        if (n > 1) fib[1] = 1; // друге число Фібоначчі
        for (int i = 2; i < n; i++) {
            fib[i] = fib[i - 1] + fib[i - 2]; // кожне наступне рівне сумі двох попередніх
        }
        return fib;
    }

    /**
     * Returns the transpose of a 2D array (matrix).
     *
     * @param matrix a rectangular matrix; must not be null
     * @return a new matrix where rows and columns are swapped;
     *         the argument is left unchanged
     * @throws IllegalArgumentException if {@code matrix} is null
     */
    public static int[][] transpose(int[][] matrix) {
        if (matrix == null) throw new IllegalArgumentException("Matrix must not be null");
        if (matrix.length == 0) return new int[0][0]; // порожня матриця залишається порожньою
        if (matrix[0] == null) throw new IllegalArgumentException("Matrix row must not be null");
        int rows = matrix.length, cols = matrix[0].length;
        int[][] result = new int[cols][rows]; // міняємо розмірності рядків і стовпців місцями
        for (int i = 0; i < rows; i++) {
            if (matrix[i] == null || matrix[i].length != cols) {
                throw new IllegalArgumentException("Matrix must be rectangular and contain no null rows");
            }
            for (int j = 0; j < cols; j++) {
                result[j][i] = matrix[i][j]; // переставляємо елемент з [i][j] у [j][i]
            }
        }
        return result;
    }

    /**
     * Returns a sorted copy of the array in ascending order.
     *
     * @param arr the array to sort; must not be null
     * @return a new array holding the elements in ascending order;
     *         the argument is left unchanged
     * @throws IllegalArgumentException if {@code arr} is null
     */
    public static int[] sortArray(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("Array must not be null");
        int[] copy = Arrays.copyOf(arr, arr.length); // копіюємо масив, щоб не змінювати оригінал
        Arrays.sort(copy);                           // сортуємо копію за зростанням
        return copy;
    }
}
