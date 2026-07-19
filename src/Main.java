

import java.util.*;
import java.io.*;


public class Main {
    //    static void Palindrome(){
//        Scanner sc = new Scanner(System.in);
//long num=sc.nextLong();
//long numCopy=num;
//long reverce= 0;
//while(num>0){
//    reverce=reverce*10+num%10;
//    num/=10;
//}
//if(reverce==numCopy){
//    System.out.println("YES");
//}
//else
//    System.out.println("NO");
//    }
//    static void Primes(int num){
//        for(int x=2;x<=num;x++){
//            boolean isPrime=true;
//            for(int i=2;i<=Math.sqrt(x);++i){
//              if(x%i==0){
//                  isPrime=false;
//                  break;
//              }
//            }
//            if (isPrime)
//                System.out.print(x+" ");
//        }
//    }
//    static void Algorithm(String str,byte n) {
//        Scanner sc = new Scanner(System.in);
//        char[] ch = str.toCharArray();
//        for (int x = 0; x < n; ++x) {
//
//            if ( Character.isLowerCase(ch[x])) {
//               ch[x]=Character.toUpperCase(ch[x]);
//            }
//            else  {
//                ch[x]=Character.toLowerCase(ch[x]);
//            }
//            System.out.print(ch[x]);
//        }
//
//    }
//static void beautifulYear(byte n, byte m){
//
//    for(byte x=1;x<=n;x++){
//
//        if (x%2!=0 ||(((x/2)%2==0)))
//            System.out.print("#");
//for(byte y=1;y<m;++y){
//    if(x%2!=0){
//        System.out.print("#");
//    }
//    else{
//        System.out.print(".");
//    }
//
//}
//if (((x/2)%2!=0 && x%2==0)){
//    System.out.print("#");
//}
//        System.out.println();
//}
//    }


//
//    static void Diamond(byte n){
//for(int x=0;x<=n/2;++x){
//    for(int i=0;i<((n-x*2)/2);++i){
//        System.out.print("*");
//    }
//    for(int i=x*2+1;i>0;--i){
//        System.out.print("D");
//    }
//    for(int i=0;i<((n-x*2)/2);++i){
//        System.out.print("*");
//    }
//    System.out.println();
//}
//        for(int x=n/2+1;x<n;++x){
//for(int i=x;i>n/2;--i){
//    System.out.print("*");
//}
//            for(int i=n*2-(x*2+1);i>0;--i){
//                System.out.print("D");
//            }
//            for(int i=x;i>n/2;--i){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }
//    static void Patters(byte n){
//        for(byte x=1;x<=n;++x){
//            for(byte i=1;i<=x;i++){
//                System.out.print(x);
//            }
//            System.out.println();
//        }
//    }
//    static void oddDivisor(short n,short m){
//        int oddDiv=0;
//for(int x=n;x<=m;x++){
//    int count=0;
//    for (int i=1;i<=x;i++){
//if(x%i==0){
//    count++;
//}
//    }
//    if(count%2!=0){
//        oddDiv++;
//    }
//}
//        System.out.println(oddDiv);
//    }

/*                                        Assignment2 studentGradeManagementSystem without methods

    static void studentGradeManagementSystem() {
        Scanner sc = new Scanner(System.in);
        String[] studentsName = new String[5];
        float[][] studentsGrade = new float[5][3];
        boolean flag=true;

        for (byte i = 0; i < 5; ++i) {
            System.out.println("Please enter student " + (i + 1) + " name: ");
            studentsName[i] = sc.next();
        }
        for (byte i = 0; i < 5; ++i) {
            float sum = 0;
            System.out.println("Please enter student " + (studentsName[i]) + " grades: ");
            for (byte x = 0; x < 3; x++) {
                do {
                    studentsGrade[i][x] = sc.nextFloat();
                    if (studentsGrade[i][x] >= 0 && studentsGrade[i][x] <= 100) {
                        sum += studentsGrade[i][x];
                        break;
                    } else {
                        System.out.print("Invalid grade. enter again: ");
                    }
                } while (true);
            }
            studentsGrade[i][3] = sum;
        }
        do {
            System.out.println("Display the below menu:\n" +
                    "1. Show All Students names.\n" +
                    "2. Show all Students grades in each subject.\n" +
                    "3. Search Student by name.\n" +
                    "4. Count Passed Students\n" +
                    "5. Show Subject Averages\n" +
                    "6. Show Highest Grade in Each Subject\n" +
                    "7.  Show Letter Grades\n" +
                    "0. Exit");
            byte operationNum = sc.nextByte();
            if(operationNum>=0&&operationNum<=7){
            switch (operationNum) {
                case 0:
                flag=false;
                break;
                case 1:
                    for (String names : studentsName) {
                        System.out.println(names);
                    }
                    break;
                case 2:
                    for (byte i = 0; i < 5; i++) {
                        System.out.println("Student " + studentsName[i] + " grades: ");
                        for (byte x = 0; x < 3; ++x) {
                            System.out.print(studentsGrade[i][x] + " ");
                        }
                        System.out.println();
                    }
                    break;
                case 3:
                    System.out.println("Enter student name to search: ");
                    String name = sc.next();
                    boolean founded = false;
                    for (byte i=0;i<5;++i ) {
                        if (name.equals(studentsName[i])) {
                            founded = true;
                            System.out.print("Student found and his/her grades is: ");
                            System.out.println("subject 1 :"+studentsGrade[i][0]);
                            System.out.println("subject 2 :"+studentsGrade[i][1]);
                            System.out.println("subject 3 :"+studentsGrade[i][2]);

                                System.out.println();
                            }
                        }
                    if (!founded) {
                        System.out.println("not found");
                    }
                    break;

                case 4:
                    byte countPassed = 0;
                    for (byte i = 0; i < 5; ++i) {
                        if ((studentsGrade[i][3] / 3.0) >= 50) {
                            countPassed++;
                        }
                    }
                    System.out.println("Student passed is: " + countPassed);
                    break;
                case 5:
                    for (byte x=0;x<3;x++){
                        float sumSubject=0;

                        for(byte i=0;i<5;i++){
                            sumSubject+=studentsGrade[i][x];
                        }
                        System.out.println("Average of subject "+(x+1)+" is = "+sumSubject/5);
                    }
                    break;
                case 6:
                    for (byte x=0;x<3;x++){
                        float highestGrade=0;
                        for(byte i=0;i<5;i++){
                            if(studentsGrade[i][x]>=highestGrade){
                                highestGrade=studentsGrade[i][x];
                            }
                        }
                        System.out.println("The highest grade in sub "+(x+1)+" is = "+highestGrade);
                    }
                    break;
                case 7:
                    for (byte i = 0; i < 5; i++) {
                        System.out.println("Student " + studentsName[i]);
                        for (byte x = 0; x < 3; ++x) {
                            System.out.print("Subject "+ (x+1)+" : " + studentsGrade[i][x] + " -> ");
                            if(studentsGrade[i][x]>=85){
                                System.out.println("A");
                            }
                           else if(studentsGrade[i][x]>=75){
                                System.out.println("B");
                            }
                           else if(studentsGrade[i][x]>=65){
                                System.out.println("C");
                            }
                           else if(studentsGrade[i][x]>=50){
                                System.out.println("D");
                            }
                           else{
                                System.out.println("F");
                            }
                        }
                        System.out.println();
                    }
                    break;
            }
            }
            else{
                System.out.println("Invalid choice.");
            }
        } while (flag);
    }
*/
static void inputStudentNames(Scanner sc, String[] studentsName) {
    for (byte i = 0; i < 5; ++i) {
        System.out.println("Please enter student " + (i + 1) + " name: ");
        studentsName[i] = sc.next();
    }
}
    static void inputStudentGrades(Scanner sc, String[] studentsName, float[][] studentsGrade) {
        for (byte i = 0; i < 5; ++i) {
            float sum = 0;
            System.out.println("Please enter student " + (studentsName[i]) + " grades: ");
            for (byte x = 0; x < 3; x++) {
                do {
                    studentsGrade[i][x] = sc.nextFloat();
                    if (studentsGrade[i][x] >= 0 && studentsGrade[i][x] <= 100) {
                        sum += studentsGrade[i][x];
                        break;
                    } else {
                        System.out.print("Invalid grade. enter again: ");
                    }
                } while (true);
            }
            studentsGrade[i][3] = sum;
        }
    }
    static void showStudentNames(String[] studentsName) {
        for (String names : studentsName) {
            System.out.println(names);
        }
    }
    static void showStudentGrades(String[] studentsName, float[][] studentsGrade) {
        for (byte i = 0; i < 5; i++) {
            System.out.println("Student " + studentsName[i] + " grades: ");
            for (byte x = 0; x < 3; ++x) {
                System.out.print(studentsGrade[i][x] + " ");
            }
            System.out.println();
        }
    }
    static void searchStudent(Scanner sc, String[] studentsName, float[][] studentsGrade) {
        System.out.println("Enter student name to search: ");
        String name = sc.next();
        boolean founded = false;

        for (byte i = 0; i < 5; ++i) {
            if (name.equals(studentsName[i])) {
                founded = true;
                System.out.print("Student found and his/her grades is: ");
                System.out.println("subject 1 :" + studentsGrade[i][0]);
                System.out.println("subject 2 :" + studentsGrade[i][1]);
                System.out.println("subject 3 :" + studentsGrade[i][2]);
                System.out.println();
                break;
            }
        }

        if (!founded) {
            System.out.println("not found");
        }
    }
    static void countPassedStudents(float[][] studentsGrade) {
        byte countPassed = 0;

        for (byte i = 0; i < 5; ++i) {
            if ((studentsGrade[i][3] / 3.0) >= 50) {
                countPassed++;
            }
        }

        System.out.println("Student passed is: " + countPassed);
    }
    static void showSubjectAverage(float[][] studentsGrade) {
        for (byte x = 0; x < 3; x++) {
            float sumSubject = 0;

            for (byte i = 0; i < 5; i++) {
                sumSubject += studentsGrade[i][x];
            }

            System.out.println("Average of subject " + (x + 1) + " is = " + sumSubject / 5);
        }
    }
    static void showHighestGrade(float[][] studentsGrade) {
        for (byte x = 0; x < 3; x++) {
            float highestGrade = 0;

            for (byte i = 0; i < 5; i++) {
                if (studentsGrade[i][x] >= highestGrade) {
                    highestGrade = studentsGrade[i][x];
                }
            }

            System.out.println("The highest grade in sub " + (x + 1) + " is = " + highestGrade);
        }
    }
    static void showLetterGrades(String[] studentsName, float[][] studentsGrade) {
        for (byte i = 0; i < 5; i++) {
            System.out.println("Student " + studentsName[i]);

            for (byte x = 0; x < 3; ++x) {
                System.out.print("Subject " + (x + 1) + " : " + studentsGrade[i][x] + " -> ");

                if (studentsGrade[i][x] >= 85) {
                    System.out.println("A");
                } else if (studentsGrade[i][x] >= 75) {
                    System.out.println("B");
                } else if (studentsGrade[i][x] >= 65) {
                    System.out.println("C");
                } else if (studentsGrade[i][x] >= 50) {
                    System.out.println("D");
                } else {
                    System.out.println("F");
                }
            }

            System.out.println();
        }
    }
    static void showMenu() {
        System.out.println("Display the below menu:\n" +
                "1. Show All Students names.\n" +
                "2. Show all Students grades in each subject.\n" +
                "3. Search Student by name.\n" +
                "4. Count Passed Students\n" +
                "5. Show Subject Averages\n" +
                "6. Show Highest Grade in Each Subject\n" +
                "7. Show Letter Grades\n" +
                "0. Exit");
    }
    static boolean performOperation(byte operationNum,
                                    Scanner sc,
                                    String[] studentsName,
                                    float[][] studentsGrade) {

        switch (operationNum) {

            case 0:
                return false;

            case 1:
                showStudentNames(studentsName);
                break;

            case 2:
                showStudentGrades(studentsName, studentsGrade);
                break;

            case 3:
                searchStudent(sc, studentsName, studentsGrade);
                break;

            case 4:
                countPassedStudents(studentsGrade);
                break;

            case 5:
                showSubjectAverage(studentsGrade);
                break;

            case 6:
                showHighestGrade(studentsGrade);
                break;

            case 7:
                showLetterGrades(studentsName, studentsGrade);
                break;
        }

        return true;
    }
    static void studentGradeManagementSystem() {

        Scanner sc = new Scanner(System.in);

        String[] studentsName = new String[5];
        float[][] studentsGrade = new float[5][4];

        boolean flag = true;

        inputStudentNames(sc, studentsName);

        inputStudentGrades(sc, studentsName, studentsGrade);

        do {

            showMenu();

            byte operationNum = sc.nextByte();

            if (operationNum >= 0 && operationNum <= 7) {

                flag = performOperation(
                        operationNum,
                        sc,
                        studentsName,
                        studentsGrade
                );

            } else {
                System.out.println("Invalid choice.");
            }

        } while (flag);

        sc.close();
    }

    public static void main(String[] args) {
        studentGradeManagementSystem();
    }

}

