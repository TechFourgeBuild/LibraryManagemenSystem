import java.sql.*;
import java.util.Scanner;

public class MainLms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         try {
             Connection conn = DriverManager.getConnection(DBConfigForLms.url, DBConfigForLms.username, DBConfigForLms.password);

             for(int i=0; i<150; i++){
                 System.out.print("=");
             }
             System.out.println("\n    📚📚📚📚📚📚📚 ------ Welcome To BooksoPedia - A Library Management " +
                     "System For the People of Every Age Group " +
                     "-------- 📘📘📘📘📘📘📘📘");
             for(int i=0; i<150; i++){
                 System.out.print("=");
             }
             System.out.println();
             System.out.println("\nKindly Enter your Credentials 🪪🪪🪪🪪 ");

             while(true) {

                 System.out.println("\n \uD83D\uDDE3\uD83D\uDCE2 \uD83D\uDDE3\uD83D\uDCE2 Important Instruction For Name: Your Name should " +
                         "first name only like -> Rohan , Sohan , Mohan ");
                 System.out.println("Enter your Name :- ");
                 String name = sc.next();
                 System.out.println();

                 System.out.println("\uD83D\uDDE3\uD83D\uDCE2 \uD83D\uDDE3\uD83D\uDCE2 Important Instruction For Gender: Your Gender " +
                         "can be anything -> Male , Female , Custom ");
                 System.out.println("Enter your gender :- ");
                 String tempGender = sc.next();
                 String gender = tempGender.toLowerCase();
                 System.out.println();

                 System.out.println("\uD83D\uDDE3\uD83D\uDCE2 \uD83D\uDDE3\uD83D\uDCE2 Important Instruction For Age: Your Age can be " +
                         "anything -> 0 < age < 120 years");
                 System.out.println("Enter your Age :- ");
                 int age = sc.nextInt();
                 if (age < 1 || age > 120) {
                     System.err.println("Invalid Age Entered");
                     System.exit(0);
                 }
                 System.out.println();

                 int TotalBoughtBooks = 0;

//                 System.out.println("Name : "+name);
//                 System.out.println("Gender : "+gender);
//                 System.out.println("Age : "+age);

//                 System.out.println(" data from PUD 👇👇");
//                 ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);

                 System.out.println("\n🔖📔📔📔 --------------- What Genre of Books You Are Looking For ---------------- 🔖📔📔📔");
                 System.out.println("Choose the Book's Genre From Below that you Loved the most 👇👇👇 \n");

                 System.out.println("Click 1 ---> for Books from Comics Genre  ---->  \uD83E\uDDB8\u200D♂\uFE0F 💥💥");
                 System.out.println("Click 2 ---> for Books from Astronomy Genre ---> \uD83D\uDD2D \uD83C\uDF14 \uD83E\uDE90");
                 System.out.println("Click 3 ---> for Books from System Design Genre ---> \uD83D\uDEE0\uFE0F \uD83D\uDCBB \uD83D\uDEE0\uFE0F");
                 System.out.println("Click 4 ---> for Books from Coding/Technology Genre ---> \uD83C\uDF10 < / > \uD83D\uDCDF");
                 System.out.println("Click 5 ---> for Books from Psychology Genre ---> \uD83E\uDDE0 \uD83C\uDF93 \uD83C\uDFAD");
                 System.out.println("Click 6 ---> for Books from AI/ML Genre ---> \uD83E\uDD16 ֎\uD83C\uDDE6\uD83C\uDDEE");
                 System.out.println("Click 7 ---> for Books from Law Genre ---> ⚖\uFE0F \uD83C\uDF93 ✍\n");

                 System.out.println("Choose your desired Genre of Books from above :- ");
                 int choice = sc.nextInt();
                 System.out.println("Your Choice :- " + choice);

                 int TotalCopiesSold = 0;
                 double RatingOnBook = 0.0;

                 UserPurchaseBooksHandling.userPurchaseBook(name, gender, age, TotalCopiesSold, RatingOnBook, choice, TotalBoughtBooks, conn);
             }

         }
         catch(SQLException e) {
             System.out.println("Error : "+e.getMessage());
         }
    }
}
