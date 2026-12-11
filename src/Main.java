import classes.Library;
import classes.libraryItem.Book;
import classes.libraryItem.DVD;
import classes.libraryItem.LibraryItem;
import classes.libraryItem.Magazine;
import classes.member.Member;
import classes.member.Student;
import classes.member.Teacher;

import java.util.Scanner;


public class Main {
    static Scanner sc = new Scanner(System.in);
    public static Library library = new Library();
    public static int readMenuChoice(String prompt){
        int choice;

        while (true) {
            System.out.println(prompt);
            if (sc.hasNextInt()) {
                choice = sc.nextInt();

                    return choice;

            } else {
                System.out.println("Invalid Input! Enters Numbers Only.....");
                sc.next();
            }
        }

    }

    public static int readInt(String prompt) {
        int id;

while (true) {
    System.out.println(prompt);
    if (sc.hasNextInt()) {
        id = sc.nextInt();
        if (id > 0) {
            return id;
        }
    } else {
        System.out.println("Invalid Input! Enters Numbers Only.....");
        sc.next();
    }
}

    }

    public static String readString(String prompt) {
        String input;
        boolean flag = true;
        System.out.println(prompt);
        do {
            sc.nextLine();
            input = sc.nextLine();
            if (input.isBlank()) {
                System.out.println("invalid input ,please try again");
            } else {
                flag = false;
            }
        } while (flag);
        return input;
    }

    public static int readStudentGrade(String prompt) {
        int studentGrade;

        boolean flag;
        do {
            studentGrade = readInt(prompt);
            if (studentGrade>12||studentGrade<0) {
                flag=true;
                System.out.println("Invalid grade try again");
            }else {flag=false;}

        }while (flag);
        return studentGrade;
    }

    // -------------menu-------------
    public static void printMenu() {
        System.out.println("1.Add Item");
        System.out.println("2.Register Member");
        System.out.println("3.Display Items");
        System.out.println("4.Display Member");
        System.out.println("5.Borrow Item");
        System.out.println("6.Return Item");
        System.out.println("0.Exit");
    }

    public static void main(String[] args) {


        int input;
        do {
            System.out.println("Enter Your Option");
            printMenu();
            input =readMenuChoice( "Enter Your Option");
            switch (input) {
                case 0:
                    System.out.println("Goodbye");
                    break;
                case 1:
                    addItem();
                    break;
                case 2:
                    registerMember();
                    break;
                case 3:
                    dispalyItems();
                    break;
                case 4:
                    displayMembers();
                    break;
                case 5:
                    borrowItem();
                    break;
                case 6:
                    returnItem();
                    break;
                default:
                    System.out.println("Invalid Choice ,Try Again...");
            }

        } while (input != 0);
//

    }


    private static void addItem() {

        int itemID = readInt("Enter the Item ID");
        if (library.findItemID(itemID) == null) {

            String itemTitle = readString("Enter the Item Title");


            System.out.println("1.Book\n2.Magazine\n3.DVD\n0.Back To Menu");

            LibraryItem item;
            boolean flag = true;
            do {
                int choice = readMenuChoice("Choose the Item You want to add");
                switch (choice) {
                    case 1:

                        String authorName = readString("Enter Author Name");
                        item = new Book(itemID, itemTitle, authorName);
                        library.addItem(item);
                        flag = false;
                        break;
                    case 2:

                        int issueNumber = readInt("Enter The Issue Number");
                        item = new Magazine(itemID, itemTitle, issueNumber);
                        library.addItem(item);
                        flag = false;

                        break;
                    case 3:
                        int duration = readInt("Enter The Duration");
                        item = new DVD(itemID, itemTitle, duration);
                        library.addItem(item);
                        flag = false;


                        break;
                    case 0:
                        flag = false;
                        break;
                    default:
                        System.out.println("Invalid input");


                }
            } while (flag);
        } else {
            System.out.println("sorry this id is already Exist");
        }


    }

    private static void registerMember() {

        int memberID = readInt("Enter the member ID");

        String memberName = readString("Enter the Member Name");


        System.out.println("1.Student\n2.Teacher\n0.Back To Menu");


        boolean flag = true;
        Member member;
        do {
            int choice = readMenuChoice("Choose the Member You want to add");
            switch (choice) {
                case 1:

                    int studentGrade = readStudentGrade("Enter Student Grade");
                    member = new Student(memberID, memberName, studentGrade);
                    library.registerMember(member);
                    flag = false;
                    break;
                case 2:
                    String teacherDepartment = readString("Enter The Teacher Department");
                    member = new Teacher(memberID, memberName, teacherDepartment);
                    library.registerMember(member);

                    flag = false;

                    break;

                case 0:
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid input");


            }
        } while (flag);
    }

    private static void dispalyItems() {
        library.displayItems();
    }

    private static void displayMembers() {
        library.displayMember();
    }

    private static void borrowItem() {
        int memberID = readInt("Enter The Member ID");
        int itemID = readInt("Enter The Item ID");
        library.borrowItem(memberID, itemID);
    }

    public static void returnItem() {
        int memberID = readInt("Enter The Member ID");
        int itemID = readInt("Enter The Item ID");
        int daysLate = readMenuChoice("Enter the days Late");
        library.returnItem(memberID, itemID, daysLate);
    }

}
