import java.util.Scanner;
public class LibraryManagementSystem{

    static String[] bookNames=new String[100];
    static String[] authorNames=new String[100]; 
    static boolean[] issued=new boolean [100];
    static int count=0;

    static Scanner s= new Scanner (System.in);

    // Add Book Method
    public static void addBook(){

        System.out.print("Enter Book Name:");
        String book=s.nextLine();

        System.out.print("Enter Author Name:");
        String author=s.nextLine();

        bookNames[count]=book;
        authorNames[count]=author;
        issued[count]=false;

        count++;

        System.out.println("Book Added Successfully!");
    }
    // display books
    public static void displayBooks(){

        if(count==0){
            System.out.println("No Books Available!");
            return;
        }

        System.out.println("\n====Book List====");
        for(int i=0; i<count; i++){
            System.out.println("Book ID:"+(i+1));
            System.out.println("Book Name:"+bookNames[i]);
            System.out.println("Author Name:"+authorNames[i]);

            if(issued[i]){
                System.out.println("Status:Issued");
            }
            else{
                System.out.println("Status:Available");
            }
            System.out.println("---------------------");
        }
    }
    //search book
    public static void searchBook(){

        System.out.print("Enter Book Name To Search:");
        String search=s.nextLine();

        boolean found=false;

        for(int i=0;i<count; i++){
            if(bookNames[i].equalsIgnoreCase(search)){
                System.out.println("\nBook Found!");
                System.out.println("Book ID:"+(i+1));
                System.out.println("Book Name:"+bookNames[i]);
                System.out.println("Author Name:"+authorNames[i]);

                if(issued[i]){
                    System.out.println("Satus:Issues");

                }else{
                    System.out.println("Status:Available");

                }
                found=true;
                break;
            }

        }
        if(!found){
            System.out.println("Book Not Found!");
        }

    }
    //issue book
    public static void issueBook(){

        System.out.print("Enter Book ID to Issue:");
        int id=s.nextInt();

        s.nextLine();

        if(id<=count && id>0){
            if(!issued[id-1]){
                issued[id-1]=true;
                System.out.println("Book Issued Successfully!");
            }
            else{
                System.out.println("Book Already Issued!");
            }
        }
        else{
            System.out.println("Invalid Book!");
        }

    }
    // return book
    public static void returnBook(){

        System.out.print("Enter Book Id to return:");
        int id=s.nextInt();

        s.nextLine();

        if(id<=count && id>0 ){
            if(!issued[id-1]){
                issued[id-1]=false;
                System.out.println("Book Return Successfully!");
            }
            else{
                System.out.println("Book is Already Available!");
            }
        }
        else{
            System.out.println("Invalid Book ID!");
        }

    }

    public static void  main(String[] args){
        int choice;
        do{
            System.out.println("\n====Library Management====");
            System.out.println("1.Add Book");
            System.out.println("2.View Books");
            System.out.println("3.Search Book");
            System.out.println("4.Issue Book");
            System.out.println("5.Return Book");
            System.out.println("6.Exit");

            System.out.print("Enter Your Choice:");
            choice=s.nextInt();

            s.nextLine();

            switch(choice){
                case 1:
                    addBook();
                    break;
                case 2:
                    displayBooks();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    issueBook();
                    break;
                case 5:
                    returnBook();
                    break;
                case 6:
                    System.out.println("Thank You For Using Library Managent System!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invali Choice Please Try Again!");
            }
        }
        while(choice != 0);
    }
}