import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

/*
"In computing, End Of File (commonly abbreviated EOF) is a condition in a computer operating system where no more data can be read from a data source." — (Wikipedia: End-of-file)

The challenge here is to read n lines of input until you reach EOF, then number and print all n lines of content.

Hint: Java's Scanner.hasNext() method is helpful for this problem.

Input Format

Read some unknown n lines of input from stdin(System.in) until you reach EOF; each line of input contains a non-empty String.

Output Format

For each line, print the line number, followed by a single space, and then the line content received as input.

Sample Input

Hello world
I am a file
Read me until end-of-file.
Sample Output

1 Hello world
2 I am a file
3 Read me until end-of-file.
 */
public class EndOfFile {

    public static void main(String[] args) {

//        first approach Time: O(n), Space: O(1)
        Scanner sc = new Scanner(System.in);

        int lineNumber = 1;

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            System.out.println(lineNumber + " " + line);
            lineNumber++;
        }

        sc.close();

//        second approach
//        Scanner sc = new Scanner(System.in);
//
//        int count = 1;
//
//        while (sc.hasNext()) {
//            String line = sc.nextLine();
//            System.out.println(count + " " + line);
//            count++;
//        }

//        third approach
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//        String line;
//        int count = 1;
//
//        while ((line = br.readLine()) != null) {
//            System.out.println(count + " " + line);
//            count++;
//        }

//        fourth approach
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//        for (int i = 1;; i++) {
//
//            String line = br.readLine();
//
//            if (line == null)
//                break;
//
//            System.out.println(i + " " + line);
//        }

//        fifth approach
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//        final int[] count = {1};
//
//        br.lines().forEach(line -> {
//            System.out.println(count[0] + " " + line);
//            count[0]++;
//        });

//        sixth approach
//        Scanner sc = new Scanner(System.in);
//
//        for (int i = 1; sc.hasNextLine(); i++) {
//            System.out.println(i + " " + sc.nextLine());
//        }

    }
}
