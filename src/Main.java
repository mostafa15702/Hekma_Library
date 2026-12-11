import HekmaLaibrary.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library l = new Library();
        System.out.println("please enter your choice");
        Scanner scan = new Scanner(System.in);
        int choice;
        do {
            System.out.println("Bayt Elhekma");
            System.out.println("1 : Add Item");
            System.out.println("2 : Register Member");
            System.out.println("3 : Display Item");
            System.out.println("4 : Display Member");
            System.out.println("5 : Borrow Item");
            System.out.println("6 : Return Item");
            System.out.println("0 : Exit");
            System.out.println("Please Enter Your Choice");
            choice = scan.nextInt();
            switch (choice) {
                case 1: {
                    System.out.println("1 : Book");
                    System.out.println("2 : Magazine");
                    System.out.println("3 : DVD");
                    int itemType = scan.nextInt();
                    switch (itemType) {
                        case 1: {
                            System.out.println("Please Enter Catalogue ID and Title and Author");
                            int catalogueId = scan.nextInt();
                            scan.nextLine();
                            String title = scan.nextLine();
                            String author = scan.nextLine();
                            Book b = new Book(catalogueId, title, author);
                            if (l.addItem(b)) {
                                System.out.println("Book Added");
                            } else {
                                System.out.println("Failed Added");
                            }
                            break;
                        }
                        case 2: {
                            System.out.println("Please Enter Catalogue ID and Title and issue Number");
                            int catalogueId = scan.nextInt();
                            scan.nextLine();
                            String title = scan.nextLine();
                            int issueNumber = scan.nextInt();
                            Magazine m = new Magazine(catalogueId, title, issueNumber);
                            if (l.addItem(m)) {
                                System.out.println("Magazine Added");
                            } else {
                                System.out.println("Failed Added");
                            }
                            break;
                        }
                        case 3: {
                            System.out.println("Please Enter Catalogue ID and Title and duration");
                            int catalogueId = scan.nextInt();
                            scan.nextLine();
                            String title = scan.nextLine();
                            int duration = scan.nextInt();
                            DVD d = new DVD(catalogueId, title, duration);
                            if (l.addItem(d)) {
                                System.out.println("DVD Added");
                            } else {
                                System.out.println("Failed Added");
                            }
                            break;
                        }
                        default: {
                            System.out.println("invalid num");
                            break;
                        }
                    }
                }
                break;
                case 2: {
                    System.out.println("1 : student");
                    System.out.println("2 : teacher");
                    int memberType = scan.nextInt();
                    switch (memberType) {
                        case 1: {
                            System.out.println("Please Enter membership ID and name and grade");
                            int membershipID = scan.nextInt();
                            scan.nextLine();
                            String name = scan.nextLine();
                            int grade = scan.nextInt();
                            Student s = new Student(membershipID, name, grade);
                            if (l.registerMember(s)) {
                                System.out.println("Student Added");
                            } else {
                                System.out.println("Failed Added");
                            }
                            break;
                        }
                        case 2: {
                            System.out.println("Please Enter membership ID and name and department");
                            int membershipId = scan.nextInt();
                            scan.nextLine();
                            String name = scan.nextLine();
                            String department = scan.nextLine();
                            Teacher t = new Teacher(membershipId, name, department);
                            if (l.registerMember(t)) {
                                System.out.println("Teacher registered");
                            } else {
                                System.out.println("Failed registered");
                            }
                            break;
                        }
                        default: {
                            System.out.println("invalid num");
                            break;
                        }
                    }
                    break;
                }
                case 3: {
                    l.displayItems();
                    break;
                }
                case 4: {
                    l.displayMembers();
                    break;
                }
                case 5: {
                    System.out.println("Please Enter catalogue ID and membership ID ");
                    int catalogueId = scan.nextInt();
                    int membershipId = scan.nextInt();
                    if (l.borrowItem(catalogueId, membershipId)) {
                        System.out.println("item borrowed");
                    } else {
                        System.out.println("Failed borrowed");
                    }
                    break;
                }
                case 6: {
                    System.out.println("Please Enter catalogue ID and membership ID ");
                    int catalogueId = scan.nextInt();
                    int membershipId = scan.nextInt();
                    if (l.returnItem(catalogueId, membershipId)) {
                        System.out.println("item returned");
                    } else {
                        System.out.println("Failed returned");
                    }
                    break;
                }
                case 0: {
                    System.out.println("Exit");
                    break;
                }
                default: {
                    System.out.println("Invalid choice");
                    break;
                }

            }
        }while (choice != 0) ;

    }
}



