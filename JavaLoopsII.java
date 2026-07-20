import java.util.Scanner;

/*

We use the integers a, b, and ʼn to create the following series:
(a + 2^o · b), (a + 2^o ⋅ b + 2^1 · b), . . ., (a + 2^o ⋅ b + 2^1 · b + . . . + 2^n−1 . b)

You are given q queries in the form of a, b, and n. For each query, print the series corresponding to the given a, b, and n values as a single line of n space-separated integers.

Input Format
The first line contains an integer, q, denoting the number of queries.

Each line i of the q subsequent lines contains three space-separated integers describing the respective a¡, b¡, and n¡ values for that query.
Constraints
• 0 ≤ q≤ 500
• 0≤ a, b ≤ 50
• 1 ≤ n ≤ 15

Output Format
For each query, print the corresponding series on a new line. Each series must be printed in order as a single line of n space-separated integers.

Sample Input
2
0 2 10
535

Sample Output
2 6 14 30 62 126 254 510 1022 2046
8 14 26 50 98

Explanation
We have two queries:
1. We use a = 0, b = 2, and n = 10 to produce some series S0, S1,..., Sn-1:
° s0 = 0+1.2 = 2
о s1 = 0+1.2+2·2 = 6
° s2 = 0 +1. 2 + 2 · 2 + 4 · 2 = 14
... and so on.
. Once we hit n = 10, we print the first ten terms as a single line of space-separated integers.

2. We use a = 5, b = 3, and n = 5 to produce some series S0, S1, ..., Sn-1:
• s0 = 5+1.3=8
• s1 = 5+1 · 3 + 2 ⋅ 3 = 14
• s2 = 5 +1. 3 + 2 · 3 + 4 · 3 = 26
• s3 = 5+1 · 3 + 2 · 3 + 4 · 3+8.3 = 50
. s4 = 5 + 1 · 3 + 2 · 3 + 4 · 3 + 8 · 3 + 16.3 = 98
. We then print each element of our series as a single line of space-separated values.

 */
public class JavaLoopsII {
    public static void main(String[] argh) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        // first approach Time: O(n) Space: O(1)
        while (t-- > 0) {

            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();

            int sum = a;

            for (int i = 0; i < n; i++) {
                sum += (1 << i) * b;   // 2^i * b
                System.out.print(sum + " ");
            }

            System.out.println();
        }

//        second approach Time: O(n) (but Math.pow() is slower), Space: O(1)
//        while (t-- > 0) {
//
//            int a = in.nextInt();
//            int b = in.nextInt();
//            int n = in.nextInt();
//
//            int sum = a;
//
//            for (int i = 0; i < n; i++) {
//                sum += (int) Math.pow(2, i) * b;
//                System.out.print(sum + " ");
//            }
//
//            System.out.println();
//        }

//        third approach Time: O(n²), Space: O(1)
//        while (t-- > 0) {
//
//            int a = in.nextInt();
//            int b = in.nextInt();
//            int n = in.nextInt();
//
//            for (int i = 0; i < n; i++) {
//
//                int sum = a;
//
//                for (int j = 0; j <= i; j++) {
//                    sum += (1 << j) * b;
//                }
//
//                System.out.print(sum + " ");
//            }
//
//            System.out.println();
//        }

//        fourth approach Time: O(n), Space: O(1)
//        while (t-- > 0) {
//
//            int a = in.nextInt();
//            int b = in.nextInt();
//            int n = in.nextInt();
//
//            int sum = a;
//            int power = 1;
//
//            for (int i = 0; i < n; i++) {
//                sum += power * b;
//                System.out.print(sum + " ");
//                power *= 2;
//            }
//
//            System.out.println();
//        }

//        fifth approach Time: O(n), Space: O(1)
//        while (t-- > 0) {
//
//            int a = in.nextInt();
//            int b = in.nextInt();
//            int n = in.nextInt();
//
//            for (int i = 0; i < n; i++) {
//                int sum = a + ((1 << (i + 1)) - 1) * b;
//                System.out.print(sum + " ");
//            }
//
//            System.out.println();
//        }

        in.close();
    }
}
