import java.sql.*;
import java.util.Scanner;

public class UserPurchaseBooksHandling {
    public static void userPurchaseBook(String name, String gender, int age, int TotalCopiesSold, double RatingOnBook, int choice, int TotalBoughtBooks, Connection conn)
    {
        Scanner sc = new Scanner(System.in);
        try {
            switch (choice)
            {
                case 1:
                {
                    System.out.println("Your Preferred Genre :- Comics");
                    System.out.println("\nChoose the books from below belonging to Comics Genre 👇👇👇");
                    System.out.println("========================================================\n");

                    String sql = "SELECT BookName, BookCategory, BookPublisher, BookCost, BookAuthor, TotalCopiesSold, RatingOnBook FROM books WHERE BookCategory = 'Comics'";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    int counter = 1;
                    boolean foundBooks = false;

                    while (rs.next()) {
                        foundBooks = true;
                        String bookName = rs.getString("BookName");
                        String category = rs.getString("BookCategory");
                        String publisher = rs.getString("BookPublisher");
                        String price = rs.getString("BookCost");
                        String author = rs.getString("BookAuthor");
                        int copiesSold = rs.getInt("TotalCopiesSold");
                        double rating = rs.getDouble("RatingOnBook");

                        // Print each book in the format you requested
                        System.out.println(counter + ". BookName -> " + bookName);
                        System.out.println("   Genre -> " + category);
                        System.out.println("   Publisher -> " + publisher);
                        System.out.println("   Price -> " + price);
                        System.out.println("   Author -> " + author);
                        System.out.println("   TotalCopiesSold -> " + copiesSold);
                        System.out.println("   RatingOnBook -> " + rating + "/5");
                        System.out.println();  // Empty line between books

                        counter++;
                    }

                    System.out.println("========================================================");

                    if (!foundBooks) {
                        System.out.println("No books found in Comics genre");
                    } else {
//                        System.out.println("Enter the number of the book you want to select (1-" + (counter-1) + "):");
                        System.out.println("Choose Which book you want to buy from the options mentioned below 👇👇👇 ");
                        System.out.println("\nClick 1 --> for the book --> Watchmen");
                        System.out.println("Click 2 --> for the book --> Batman: The Killing Joke");
                        System.out.println("Click 3 --> for the book --> Spider-Man: Blue");
                        System.out.println("Click 4 --> for the book --> Chacha Chaudhary");
                        System.out.println("Click 5 --> for the book --> Mahabharata");

                        System.out.println("\nEnter your choice :- ");
                        int choice1 = sc.nextInt();

                        switch(choice1)
                        {
                            case 1:
                            {
                                System.out.println("You're preferred choice of book :- Watchmen");
                                System.out.println("Price :- ₹3150");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 3150)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Comic Book named As -> Watchmen Book");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 3150)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Comic Book named As -> Watchmen");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Watchmen");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 2:
                            {
                                System.out.println("You're preferred choice of book :- Batman: The Killing Joke");
                                System.out.println("Price :- ₹2250");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 2250)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Comic Book named As -> Batman: The Killing Joke");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 2250)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Comic Book named As -> Batman: The Killing Joke");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Batman: The Killing Joke");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 3:
                            {
                                System.out.println("You're preferred choice of book :- Spider-Man: Blue");
                                System.out.println("Price :- ₹2700");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 2700)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Comic Book named As -> Spider-Man: Blue ");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 2700)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Comic Book named As -> Spider-Man: Blue");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Spider-Man: Blue");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 4:
                            {
                                System.out.println("You're preferred choice of book :- Chacha Chaudhary");
                                System.out.println("Price :- ₹300");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 300)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Comic Book named As -> Chacha Chaudhary");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 300)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Comic Book named As -> Chacha Chaudhary");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Chacha Chaudhary");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 5:
                            {
                                System.out.println("You're preferred choice of book :- Mahabharata");
                                System.out.println("Price :- ₹1200");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 1200)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Comic Book named As -> Mahabharata");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 1200)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Comic Book named As -> Mahabharata");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Mahabharata");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            default:
                            {
                                System.err.println("Invalid Option Entered");
                                System.exit(0);
                            }

                        }

//                        System.out.println("Your choosed book : "+choice1);
                    }
                }


//                ---------------------------------------------------------------------------------------------------------------------------

                break;

                case 2:
                {
                    System.out.println("Your Preferred Genre :- Astronomy");
                    System.out.println("\nChoose the books from below belonging to Astronomy Genre 👇👇👇");
                    System.out.println("========================================================\n");

                    String sql = "SELECT BookName, BookCategory, BookPublisher, BookCost, BookAuthor, TotalCopiesSold, RatingOnBook FROM books WHERE BookCategory = 'Astronomy'";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    int counter = 1;
                    boolean foundBooks = false;

                    while (rs.next()) {
                        foundBooks = true;
                        String bookName = rs.getString("BookName");
                        String category = rs.getString("BookCategory");
                        String publisher = rs.getString("BookPublisher");
                        String price = rs.getString("BookCost");
                        String author = rs.getString("BookAuthor");
                        int copiesSold = rs.getInt("TotalCopiesSold");
                        double rating = rs.getDouble("RatingOnBook");

                        // Print each book in the format you requested
                        System.out.println(counter + ". BookName -> " + bookName);
                        System.out.println("   Genre -> " + category);
                        System.out.println("   Publisher -> " + publisher);
                        System.out.println("   Price -> " + price);
                        System.out.println("   Author -> " + author);
                        System.out.println("   TotalCopiesSold -> " + copiesSold);
                        System.out.println("   RatingOnBook -> " + rating + "/5");
                        System.out.println();  // Empty line between books

                        counter++;
                    }

                    System.out.println("========================================================");

                    if (!foundBooks) {
                        System.out.println("No books found in Astronomy genre");
                    } else {
//                        System.out.println("Enter the number of the book you want to select (1-" + (counter-1) + "):");
                        System.out.println("Choose Which book you want to buy from the options mentioned below 👇👇👇 ");
                        System.out.println("\nClick 1 --> for the book --> Welcome to the Universe: An Astrophysical Tour");
                        System.out.println("Click 2 --> for the book --> Astrophysics for People in a Hurry");
                        System.out.println("Click 3 --> for the book --> Cosmos");
                        System.out.println("Click 4 --> for the book --> Indian Astronomers");
                        System.out.println("Click 5 --> for the book --> Astronomy in India: A Historical Perspective");

                        System.out.println("\nEnter your choice :- ");
                        int choice1 = sc.nextInt();

                        switch(choice1)
                        {
                            case 1:
                            {
                                System.out.println("You're preferred choice of book :- Welcome to the Universe: An Astrophysical Tour");
                                System.out.println("Price :- ₹4500");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 4500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Astronomy Book named As -> Welcome to the Universe: An Astrophysical Tour");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 4500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Astronomy Book named As -> Welcome to the Universe: An Astrophysical Tour");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Welcome to the Universe: An Astrophysical Tour");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 2:
                            {
                                System.out.println("You're preferred choice of book :- Astrophysics for People in a Hurry");
                                System.out.println("Price :- ₹1800");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 1800)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Astronomy Book named As -> Astrophysics for People in a Hurry");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 1800)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Astronomy Book named As -> Astrophysics for People in a Hurry");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Astrophysics for People in a Hurry");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 3:
                            {
                                System.out.println("You're preferred choice of book :- Cosmos");
                                System.out.println("Price :- ₹1800");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 1800)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Astronomy Book named As -> Cosmos ");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 1800)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Astronomy Book named As -> Cosmos");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Cosmos");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 4:
                            {
                                System.out.println("You're preferred choice of book :- Indian Astronomers");
                                System.out.println("Price :- ₹180");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 180)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Astronomy Book named As -> Indian Astronomers");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 180)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Astronomy Book named As -> Indian Astronomers");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Indian Astronomers");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 5:
                            {
                                System.out.println("You're preferred choice of book :- Astronomy in India: A Historical Perspective");
                                System.out.println("Price :- ₹10000");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 10000)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Astronomy Book named As -> Astronomy in India: A Historical Perspective");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 10000)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Astronomy Book named As -> Astronomy in India: A Historical Perspective");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Astronomy in India: A Historical Perspective");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            default:
                            {
                                System.err.println("Invalid Option Entered");
                                System.exit(0);
                            }

                        }

//                        System.out.println("Your choosed book : "+choice1);
                    }
                }

                break;

//                -------------------------------------------------------------------------------------------------------------------------

                case 3:
                {
                    System.out.println("Your Preferred Genre :- System Design");
                    System.out.println("\nChoose the books from below belonging to System Design Genre 👇👇👇");
                    System.out.println("========================================================\n");

                    String sql = "SELECT BookName, BookCategory, BookPublisher, BookCost, BookAuthor, TotalCopiesSold, RatingOnBook FROM books WHERE BookCategory = 'System Design'";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    int counter = 1;
                    boolean foundBooks = false;

                    while (rs.next()) {
                        foundBooks = true;
                        String bookName = rs.getString("BookName");
                        String category = rs.getString("BookCategory");
                        String publisher = rs.getString("BookPublisher");
                        String price = rs.getString("BookCost");
                        String author = rs.getString("BookAuthor");
                        int copiesSold = rs.getInt("TotalCopiesSold");
                        double rating = rs.getDouble("RatingOnBook");

                        // Print each book in the format you requested
                        System.out.println(counter + ". BookName -> " + bookName);
                        System.out.println("   Genre -> " + category);
                        System.out.println("   Publisher -> " + publisher);
                        System.out.println("   Price -> " + price);
                        System.out.println("   Author -> " + author);
                        System.out.println("   TotalCopiesSold -> " + copiesSold);
                        System.out.println("   RatingOnBook -> " + rating + "/5");
                        System.out.println();  // Empty line between books

                        counter++;
                    }

                    System.out.println("========================================================");

                    if (!foundBooks) {
                        System.out.println("No books found in System Design genre");
                    } else {
//                        System.out.println("Enter the number of the book you want to select (1-" + (counter-1) + "):");
                        System.out.println("Choose Which book you want to buy from the options mentioned below 👇👇👇 ");
                        System.out.println("\nClick 1 --> for the book --> Designing Data-Intensive Applications: The Big Ideas Behind Reliable, Scalable, and Maintainable Systems");
                        System.out.println("Click 2 --> for the book --> The System Design Interview, 2nd Edition");
                        System.out.println("Click 3 --> for the book --> System Design Guide for Software Professionals: Build Scalable Solutions");
                        System.out.println("Click 4 --> for the book --> Head First Design Patterns");
                        System.out.println("Click 5 --> for the book --> Clean Architecture: A Craftsman Guide to Software Structure and Design");

                        System.out.println("\nEnter your choice :- ");
                        int choice1 = sc.nextInt();

                        switch(choice1)
                        {
                            case 1:
                            {
                                System.out.println("You're preferred choice of book :- Designing Data-Intensive Applications: The Big Ideas Behind Reliable, Scalable, and Maintainable Systems");
                                System.out.println("Price :- ₹5400");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 5400)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the System Design Book named As -> Designing Data-Intensive Applications: The Big Ideas Behind Reliable, Scalable, and Maintainable Systems");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 5400)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the System Design Book named As -> Designing Data-Intensive Applications: The Big Ideas Behind Reliable, Scalable, and Maintainable Systems");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Designing Data-Intensive Applications: The Big Ideas Behind Reliable, Scalable, and Maintainable Systems");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 2:
                            {
                                System.out.println("You're preferred choice of book :- The System Design Interview, 2nd Edition");
                                System.out.println("Price :- ₹1000");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 1000)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the System Design Book named As -> The System Design Interview, 2nd Edition");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 1000)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the System Design Book named As -> The System Design Interview, 2nd Edition");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "The System Design Interview, 2nd Edition");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 3:
                            {
                                System.out.println("You're preferred choice of book :- System Design Guide for Software Professionals: Build Scalable Solutions");
                                System.out.println("Price :- ₹4500");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 4500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the System Design Book named As -> System Design Guide for Software Professionals: Build Scalable Solutions ");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 4500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the System Design Book named As -> System Design Guide for Software Professionals: Build Scalable Solutions");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "System Design Guide for Software Professionals: Build Scalable Solutions");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 4:
                            {
                                System.out.println("You're preferred choice of book :- Head First Design Patterns");
                                System.out.println("Price :- ₹4050");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 4050)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the System Design Book named As -> Head First Design Patterns");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 4050)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the System Design Book named As -> Head First Design Patterns");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Head First Design Patterns");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 5:
                            {
                                System.out.println("You're preferred choice of book :- Clean Architecture: A Craftsman Guide to Software Structure and Design");
                                System.out.println("Price :- ₹4500");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 4500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the System Design Book named As -> Clean Architecture: A Craftsman Guide to Software Structure and Design");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 4500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the System Design Book named As -> Clean Architecture: A Craftsman Guide to Software Structure and Design");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Clean Architecture: A Craftsman Guide to Software Structure and Design");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            default:
                            {
                                System.err.println("Invalid Option Entered");
                                System.exit(0);
                            }

                        }

//                        System.out.println("Your choosed book : "+choice1);
                    }
                }

                break;

//                -------------------------------------------------------------------------------------------------------------------------


                case 4:
                {
                    System.out.println("Your Preferred Genre :- Coding/Technology");
                    System.out.println("\nChoose the books from below belonging to Coding/Technology Genre 👇👇👇");
                    System.out.println("========================================================\n");

                    String sql = "SELECT BookName, BookCategory, BookPublisher, BookCost, BookAuthor, TotalCopiesSold, RatingOnBook FROM books WHERE BookCategory = 'Coding/Technology'";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    int counter = 1;
                    boolean foundBooks = false;

                    while (rs.next()) {
                        foundBooks = true;
                        String bookName = rs.getString("BookName");
                        String category = rs.getString("BookCategory");
                        String publisher = rs.getString("BookPublisher");
                        String price = rs.getString("BookCost");
                        String author = rs.getString("BookAuthor");
                        int copiesSold = rs.getInt("TotalCopiesSold");
                        double rating = rs.getDouble("RatingOnBook");

                        // Print each book in the format you requested
                        System.out.println(counter + ". BookName -> " + bookName);
                        System.out.println("   Genre -> " + category);
                        System.out.println("   Publisher -> " + publisher);
                        System.out.println("   Price -> " + price);
                        System.out.println("   Author -> " + author);
                        System.out.println("   TotalCopiesSold -> " + copiesSold);
                        System.out.println("   RatingOnBook -> " + rating + "/5");
                        System.out.println();  // Empty line between books

                        counter++;
                    }

                    System.out.println("========================================================");

                    if (!foundBooks) {
                        System.out.println("No books found in Coding/Technology genre");
                    } else {
//                        System.out.println("Enter the number of the book you want to select (1-" + (counter-1) + "):");
                        System.out.println("Choose Which book you want to buy from the options mentioned below 👇👇👇 ");
                        System.out.println("\nClick 1 --> for the book --> Clean Code: A Handbook of Agile Software Craftsmanship");
                        System.out.println("Click 2 --> for the book --> Introduction to Algorithms");
                        System.out.println("Click 3 --> for the book --> Code: The Hidden Language of Computer Hardware and Software");
                        System.out.println("Click 4 --> for the book --> The Pragmatic Programmer: Your Journey to Mastery");
                        System.out.println("Click 5 --> for the book --> The Practice Of Programming");

                        System.out.println("\nEnter your choice :- ");
                        int choice1 = sc.nextInt();

                        switch(choice1)
                        {
                            case 1:
                            {
                                System.out.println("You're preferred choice of book :- Clean Code: A Handbook of Agile Software Craftsmanship");
                                System.out.println("Price :- ₹4500");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 4500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Coding/Technology Book named As -> Clean Code: A Handbook of Agile Software Craftsmanship");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 4500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Coding/Technology Book named As -> Clean Code: A Handbook of Agile Software Craftsmanship");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Clean Code: A Handbook of Agile Software Craftsmanship");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 2:
                            {
                                System.out.println("You're preferred choice of book :- Introduction to Algorithms");
                                System.out.println("Price :- ₹9000");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 9000)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Coding/Technology Book named As -> Introduction to Algorithms");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 9000)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Coding/Technology Book named As -> Introduction to Algorithms");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Introduction to Algorithms");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 3:
                            {
                                System.out.println("You're preferred choice of book :- Code: The Hidden Language of Computer Hardware and Software");
                                System.out.println("Price :- ₹3600");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 3600)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Coding/Technology Book named As -> Code: The Hidden Language of Computer Hardware and Software ");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 3600)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Coding/Technology Book named As -> Code: The Hidden Language of Computer Hardware and Software");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Code: The Hidden Language of Computer Hardware and Software");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 4:
                            {
                                System.out.println("You're preferred choice of book :- The Pragmatic Programmer: Your Journey to Mastery");
                                System.out.println("Price :- ₹4950");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 4950)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Coding/Technology Book named As -> The Pragmatic Programmer: Your Journey to Mastery");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 4950)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Coding/Technology Book named As -> The Pragmatic Programmer: Your Journey to Mastery");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "The Pragmatic Programmer: Your Journey to Mastery");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 5:
                            {
                                System.out.println("You're preferred choice of book :- The Practice Of Programming");
                                System.out.println("Price :- ₹4050");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 4050)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Coding/Technology Book named As -> The Practice Of Programming");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 4050)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Coding/Technology Book named As -> The Practice Of Programming");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "The Practice Of Programming");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            default:
                            {
                                System.err.println("Invalid Option Entered");
                                System.exit(0);
                            }

                        }

//                        System.out.println("Your choosed book : "+choice1);
                    }
                }

                break;

//                -------------------------------------------------------------------------------------------------------------------------

                case 5:
                {
                    System.out.println("Your Preferred Genre :- Psychology");
                    System.out.println("\nChoose the books from below belonging to Psychology Genre 👇👇👇");
                    System.out.println("========================================================\n");

                    String sql = "SELECT BookName, BookCategory, BookPublisher, BookCost, BookAuthor, TotalCopiesSold, RatingOnBook FROM books WHERE BookCategory = 'Psychology'";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    int counter = 1;
                    boolean foundBooks = false;

                    while (rs.next()) {
                        foundBooks = true;
                        String bookName = rs.getString("BookName");
                        String category = rs.getString("BookCategory");
                        String publisher = rs.getString("BookPublisher");
                        String price = rs.getString("BookCost");
                        String author = rs.getString("BookAuthor");
                        int copiesSold = rs.getInt("TotalCopiesSold");
                        double rating = rs.getDouble("RatingOnBook");

                        // Print each book in the format you requested
                        System.out.println(counter + ". BookName -> " + bookName);
                        System.out.println("   Genre -> " + category);
                        System.out.println("   Publisher -> " + publisher);
                        System.out.println("   Price -> " + price);
                        System.out.println("   Author -> " + author);
                        System.out.println("   TotalCopiesSold -> " + copiesSold);
                        System.out.println("   RatingOnBook -> " + rating + "/5");
                        System.out.println();  // Empty line between books

                        counter++;
                    }

                    System.out.println("========================================================");

                    if (!foundBooks) {
                        System.out.println("No books found in Psychology genre");
                    } else {
//                        System.out.println("Enter the number of the book you want to select (1-" + (counter-1) + "):");
                        System.out.println("Choose Which book you want to buy from the options mentioned below 👇👇👇 ");
                        System.out.println("\nClick 1 --> for the book --> Thinking, Fast and Slow");
                        System.out.println("Click 2 --> for the book --> The Happiness Hypothesis");
                        System.out.println("Click 3 --> for the book --> The Organized Mind: Thinking Straight in the Age of Information Overload");
                        System.out.println("Click 4 --> for the book --> The Interpretation of Dreams");
                        System.out.println("Click 5 --> for the book --> This Is Your Brain on Music: The Science of a Human Obsession");

                        System.out.println("\nEnter your choice :- ");
                        int choice1 = sc.nextInt();

                        switch(choice1)
                        {
                            case 1:
                            {
                                System.out.println("You're preferred choice of book :- Thinking, Fast and Slow");
                                System.out.println("Price :- ₹899");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 899)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Psychology Book named As -> Thinking, Fast and Slow");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 899)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Psychology Book named As -> Thinking, Fast and Slow");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Thinking, Fast and Slow");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 2:
                            {
                                System.out.println("You're preferred choice of book :- The Happiness Hypothesis");
                                System.out.println("Price :- ₹900");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 900)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Psychology Book named As -> The Happiness Hypothesis");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 900)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Psychology Book named As -> The Happiness Hypothesis");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "The Happiness Hypothesis");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 3:
                            {
                                System.out.println("You're preferred choice of book :- The Organized Mind: Thinking Straight in the Age of Information Overload");
                                System.out.println("Price :- ₹1000");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 1000)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Psychology Book named As -> The Organized Mind: Thinking Straight in the Age of Information Overload ");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 1000)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Psychology Book named As -> The Organized Mind: Thinking Straight in the Age of Information Overload");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "The Organized Mind: Thinking Straight in the Age of Information Overload");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 4:
                            {
                                System.out.println("You're preferred choice of book :- The Interpretation of Dreams");
                                System.out.println("Price :- ₹401");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 401)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Psychology Book named As -> The Interpretation of Dreams");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 401)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Psychology Book named As -> The Interpretation of Dreams");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "The Interpretation of Dreams");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 5:
                            {
                                System.out.println("You're preferred choice of book :- This Is Your Brain on Music: The Science of a Human Obsession");
                                System.out.println("Price :- ₹1000");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 1000)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Psychology Book named As -> This Is Your Brain on Music: The Science of a Human Obsession");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 1000)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Psychology Book named As -> This Is Your Brain on Music: The Science of a Human Obsession");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "This Is Your Brain on Music: The Science of a Human Obsession");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            default:
                            {
                                System.err.println("Invalid Option Entered");
                                System.exit(0);
                            }

                        }

//                        System.out.println("Your choosed book : "+choice1);
                    }
                }

                break;

//                -------------------------------------------------------------------------------------------------------------------------


                case 6:
                {
                    System.out.println("Your Preferred Genre :- AI/ML");
                    System.out.println("\nChoose the books from below belonging to AI/ML Genre 👇👇👇");
                    System.out.println("========================================================\n");

                    String sql = "SELECT BookName, BookCategory, BookPublisher, BookCost, BookAuthor, TotalCopiesSold, RatingOnBook FROM books WHERE BookCategory = 'AI/ML'";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    int counter = 1;
                    boolean foundBooks = false;

                    while (rs.next()) {
                        foundBooks = true;
                        String bookName = rs.getString("BookName");
                        String category = rs.getString("BookCategory");
                        String publisher = rs.getString("BookPublisher");
                        String price = rs.getString("BookCost");
                        String author = rs.getString("BookAuthor");
                        int copiesSold = rs.getInt("TotalCopiesSold");
                        double rating = rs.getDouble("RatingOnBook");

                        // Print each book in the format you requested
                        System.out.println(counter + ". BookName -> " + bookName);
                        System.out.println("   Genre -> " + category);
                        System.out.println("   Publisher -> " + publisher);
                        System.out.println("   Price -> " + price);
                        System.out.println("   Author -> " + author);
                        System.out.println("   TotalCopiesSold -> " + copiesSold);
                        System.out.println("   RatingOnBook -> " + rating + "/5");
                        System.out.println();  // Empty line between books

                        counter++;
                    }

                    System.out.println("========================================================");

                    if (!foundBooks) {
                        System.out.println("No books found in AI/ML genre");
                    } else {
//                        System.out.println("Enter the number of the book you want to select (1-" + (counter-1) + "):");
                        System.out.println("Choose Which book you want to buy from the options mentioned below 👇👇👇 ");
                        System.out.println("\nClick 1 --> for the book --> Artificial Intelligence: A Modern Approach");
                        System.out.println("Click 2 --> for the book --> Life 3.0: Being Human in the Age of Artificial Intelligence");
                        System.out.println("Click 3 --> for the book --> You Look Like a Thing and I Love You");
                        System.out.println("Click 4 --> for the book --> AI and Machine Learning for Coders: A Programmers Guide to Artificial Intelligence");
                        System.out.println("Click 5 --> for the book --> Fundamentals Of Artificial Intelligence & Machine Learning");

                        System.out.println("\nEnter your choice :- ");
                        int choice1 = sc.nextInt();

                        switch(choice1)
                        {
                            case 1:
                            {
                                System.out.println("You're preferred choice of book :- Artificial Intelligence: A Modern Approach");
                                System.out.println("Price :- ₹2500");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 2500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the AI/ML Book named As -> Artificial Intelligence: A Modern Approach");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 2500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the AI/ML Book named As -> Artificial Intelligence: A Modern Approach");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Artificial Intelligence: A Modern Approach");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 2:
                            {
                                System.out.println("You're preferred choice of book :- Life 3.0: Being Human in the Age of Artificial Intelligence");
                                System.out.println("Price :- ₹1800");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 1800)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the AI/ML Book named As -> Life 3.0: Being Human in the Age of Artificial Intelligence");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 1800)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the AI/ML Book named As -> Life 3.0: Being Human in the Age of Artificial Intelligence");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Life 3.0: Being Human in the Age of Artificial Intelligence");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 3:
                            {
                                System.out.println("You're preferred choice of book :- You Look Like a Thing and I Love You");
                                System.out.println("Price :- ₹1200");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 1200)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the AI/ML Book named As -> You Look Like a Thing and I Love You ");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 1200)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the AI/ML Book named As -> You Look Like a Thing and I Love You");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "You Look Like a Thing and I Love You");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 4:
                            {
                                System.out.println("You're preferred choice of book :- AI and Machine Learning for Coders: A Programmers Guide to Artificial Intelligence");
                                System.out.println("Price :- ₹1650");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 1650)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the AI/ML Book named As -> AI and Machine Learning for Coders: A Programmers Guide to Artificial Intelligence");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 1650)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the AI/ML Book named As -> AI and Machine Learning for Coders: A Programmers Guide to Artificial Intelligence");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "AI and Machine Learning for Coders: A Programmers Guide to Artificial Intelligence");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 5:
                            {
                                System.out.println("You're preferred choice of book :- Fundamentals Of Artificial Intelligence & Machine Learning");
                                System.out.println("Price :- ₹655");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 655)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the AI/ML Book named As -> Fundamentals Of Artificial Intelligence & Machine Learning");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 655)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the AI/ML Book named As -> Fundamentals Of Artificial Intelligence & Machine Learning");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Fundamentals Of Artificial Intelligence & Machine Learning");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            default:
                            {
                                System.err.println("Invalid Option Entered");
                                System.exit(0);
                            }

                        }

//                        System.out.println("Your choosed book : "+choice1);
                    }
                }

                break;

//                -------------------------------------------------------------------------------------------------------------------------



                case 7:
                {
                    System.out.println("Your Preferred Genre :- Law");
                    System.out.println("\nChoose the books from below belonging to Law Genre 👇👇👇");
                    System.out.println("========================================================\n");

                    String sql = "SELECT BookName, BookCategory, BookPublisher, BookCost, BookAuthor, TotalCopiesSold, RatingOnBook FROM books WHERE BookCategory = 'Law'";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    int counter = 1;
                    boolean foundBooks = false;

                    while (rs.next()) {
                        foundBooks = true;
                        String bookName = rs.getString("BookName");
                        String category = rs.getString("BookCategory");
                        String publisher = rs.getString("BookPublisher");
                        String price = rs.getString("BookCost");
                        String author = rs.getString("BookAuthor");
                        int copiesSold = rs.getInt("TotalCopiesSold");
                        double rating = rs.getDouble("RatingOnBook");

                        // Print each book in the format you requested
                        System.out.println(counter + ". BookName -> " + bookName);
                        System.out.println("   Genre -> " + category);
                        System.out.println("   Publisher -> " + publisher);
                        System.out.println("   Price -> " + price);
                        System.out.println("   Author -> " + author);
                        System.out.println("   TotalCopiesSold -> " + copiesSold);
                        System.out.println("   RatingOnBook -> " + rating + "/5");
                        System.out.println();  // Empty line between books

                        counter++;
                    }

                    System.out.println("========================================================");

                    if (!foundBooks) {
                        System.out.println("No books found in Law genre");
                    } else {
//                        System.out.println("Enter the number of the book you want to select (1-" + (counter-1) + "):");
                        System.out.println("Choose Which book you want to buy from the options mentioned below 👇👇👇 ");
                        System.out.println("\nClick 1 --> for the book --> The Concept of Law");
                        System.out.println("Click 2 --> for the book --> Card, Cross and Jones: Criminal Law");
                        System.out.println("Click 3 --> for the book --> Blackstones Criminal Practice");
                        System.out.println("Click 4 --> for the book --> The Secret Barrister: Stories of the Law and How Its Broken");
                        System.out.println("Click 5 --> for the book --> The Court And The Constitution Of India");

                        System.out.println("\nEnter your choice :- ");
                        int choice1 = sc.nextInt();

                        switch(choice1)
                        {
                            case 1:
                            {
                                System.out.println("You're preferred choice of book :- The Concept of Law");
                                System.out.println("Price :- ₹1800");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 1800)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Law Book named As -> The Concept of Law");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 1800)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Law Book named As -> The Concept of Law");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }

//                                String updateSql = "UPDATE books SET TotalCopiesSold = ?, RatingOnBook = ? WHERE BookName = ?";
//                                PreparedStatement ps2 = conn.prepareStatement(updateSql);

//                                ps2.setInt(1, TotalCopiesSold);
//                                ps2.setDouble(2, RatingOnBook);
//                                ps2.setString(3, "The Concept of Law");  // Specify which book to update
//                                int rowsUpdated = ps2.executeUpdate();
//                                System.out.println(rowsUpdated + " book(s) updated.");
//                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);

                                // Change this:
//                                String updateSql = "UPDATE books SET TotalCopiesSold = ?, RatingOnBook = ? WHERE BookName = ?";

// To this (Option 1 - Direct increment):
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "The Concept of Law");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");

                            }

                            break;

                            case 2:
                            {
                                System.out.println("You're preferred choice of book :- Card, Cross and Jones: Criminal Law");
                                System.out.println("Price :- ₹2200");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 2200)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Law Book named As -> Card, Cross and Jones: Criminal Law");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 2200)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Law Book named As -> Card, Cross and Jones: Criminal Law");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Card, Cross and Jones: Criminal Law");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 3:
                            {
                                System.out.println("You're preferred choice of book :- Blackstones Criminal Practice");
                                System.out.println("Price :- ₹3500");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 3500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Law Book named As -> Blackstones Criminal Practice ");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 3500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Law Book named As -> Blackstones Criminal Practice");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "Blackstones Criminal Practice");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 4:
                            {
                                System.out.println("You're preferred choice of book :- The Secret Barrister: Stories of the Law and How Its Broken");
                                System.out.println("Price :- ₹1500");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 1500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Law Book named As -> The Secret Barrister: Stories of the Law and How Its Broken");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 1500)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Law Book named As -> The Secret Barrister: Stories of the Law and How Its Broken");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "The Secret Barrister: Stories of the Law and How Its Broken");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            case 5:
                            {
                                System.out.println("You're preferred choice of book :- The Court And The Constitution Of India");
                                System.out.println("Price :- ₹452");
                                System.out.println("Select one out of the 3 Payment Method Mentioned Below 👇👇👇");
                                System.out.println("click 1 - Cash");
                                System.out.println("click 2 - PhonePay/Gpay");

                                System.out.println("Enter your preferred mode of Payment :- ");
                                int pay = sc.nextInt();
                                if(pay == 1)
                                {
                                    System.out.println("Your preferred payment mode :- Cash");
                                    System.out.println("Enter the amount :- ");
                                    int amt = sc.nextInt();
                                    if(amt == 452)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Law Book named As -> The Court And The Constitution Of India");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                else if(pay == 2)
                                {
                                    System.out.println("Your preferred payment mode :- Online Payment(PhonePay or Gpay)");
                                    System.out.println("Enter the amount :- ");
                                    int amt2 = sc.nextInt();
                                    if(amt2 == 452)
                                    {
                                        System.out.println("Payment Received Successfully ✅✅");
                                        TotalBoughtBooks++;
                                        System.out.println("What rating you'd like to give out of 5 :- ");
                                        double rating = sc.nextDouble();
                                        RatingOnBook += rating;
                                        TotalCopiesSold++;

                                        System.out.println("\nCongratulation 🎉🎉🎉🎉👏👏");
                                        System.out.println("You've successfully purchase the Law Book named As -> The Court And The Constitution Of India");
                                        System.out.println("It was a pleasure serving you! ✨✨✨✨❤️❤️ We hope to welcome you back soon 💫💫💫⭐⭐⭐❤️❤️");
                                    }
                                    else
                                    {
                                        System.err.println("Amount should must be equal to actual Price of the book , Not less Not More");
                                        System.exit(0);
                                    }
                                }
                                ProcessingUserDetails.processUserCredetianls(name, gender, age, TotalBoughtBooks, conn);
                                String updateSql = "UPDATE books SET TotalCopiesSold = TotalCopiesSold + 1, RatingOnBook = RatingOnBook + ? WHERE BookName = ?";
                                PreparedStatement ps2 = conn.prepareStatement(updateSql);
                                ps2.setDouble(1, RatingOnBook);
                                ps2.setString(2, "The Court And The Constitution Of India");
                                int rowsUpdated = ps2.executeUpdate();
                                System.out.println(rowsUpdated + " book(s) updated.");
                            }

                            break;

                            default:
                            {
                                System.err.println("Invalid Option Entered");
                                System.exit(0);
                            }

                        }

//                        System.out.println("Your choosed book : "+choice1);
                    }
                }

                break;

//                -------------------------------------------------------------------------------------------------------------------------

            }
        }
        catch (SQLException e)
        {
            System.out.println("Error Books :- "+e);
            e.printStackTrace();
        }
    }
}
