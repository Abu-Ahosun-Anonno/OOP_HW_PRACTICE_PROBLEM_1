import java.util.Date;

class Books {
    public int BookId;
    public String BookName;
    public String BookAuthor;
    public String YearofPub;
    public float Price;
    public String Status;

    public Books(int bookId, String bookName, String bookAuthor, String yearofPub, float price, String status) {
        this.BookId = bookId;
        this.BookName = bookName;
        this.BookAuthor = bookAuthor;
        this.YearofPub = yearofPub;
        this.Price = price;
        this.Status = status;
    }

    public void AddNewBooks() {
        System.out.println("Book added: " + BookName);
    }

    public void DeleteBooks() {
        System.out.println("Book deleted: " + BookName);
    }

    public void DisplayBookDetails() {
        System.out.println("ID: " + BookId + " | Name: " + BookName + " | Author: " + BookAuthor +
                " | Year: " + YearofPub + " | Price: $" + Price + " | Status: " + Status);
    }

    public void InquiryBook() {
        System.out.println("Status of '" + BookName + "': " + Status);
    }
}

class Librarian {
    public int Id;
    public String Name;

    public Librarian(int id, String name) {
        this.Id = id;
        this.Name = name;
    }

    public void SearchBook(String name) {
        System.out.println("Librarian " + Name + " is searching for: " + name);
    }

    public boolean VerifyMember(int id) {
        System.out.println("Verifying member ID: " + id);
        return id > 0;
    }

    public void OrderBooks() {
        System.out.println("Librarian " + Name + " ordered new books from publisher.");
    }

    public void SellBooks() {
        System.out.println("Librarian " + Name + " sold a book.");
    }
}

class Publisher {
    public int Id;
    public String Name;
    public String Adress;
    public int PhoneNo;

    public Publisher(int id, String name, String adress, int phoneNo) {
        this.Id = id;
        this.Name = name;
        this.Adress = adress;
        this.PhoneNo = phoneNo;
    }

    public void AddPub() {
        System.out.println("Publisher added: " + Name);
    }

    public void ModifyPub() {
        System.out.println("Publisher modified: " + Name);
    }

    public void DeletePub() {
        System.out.println("Publisher deleted: " + Name);
    }

    public void OrderStatus() {
        System.out.println("Order status from " + Name + ": Dispatched.");
    }
}

class User {
    public int UserID;
    public String UserName;
    public String UserAddress;
    public int PhoneNo;

    public User(int userID, String userName, String userAddress, int phoneNo) {
        this.UserID = userID;
        this.UserName = userName;
        this.UserAddress = userAddress;
        this.PhoneNo = phoneNo;
    }

    public void ReturnBooks() {
        System.out.println(UserName + " returned a book.");
    }

    public int PayFine(Date Dt) {
        System.out.println(UserName + " paid fine on " + Dt);
        return 50;
    }

    public void AddNewUser() {
        System.out.println("New user registered: " + UserName);
    }

    public void DeleteUser() {
        System.out.println("User removed: " + UserName);
    }

    public void UpdateDetails() {
        System.out.println("Updated details for user: " + UserName);
    }

    public void BookPurchase() {
        System.out.println(UserName + " purchased a book.");
    }
}

public class Library {
    public static void main(String[] args) {
        Books b1 = new Books(101, "Java OOP", "Herbert Schildt", "2022", 45.5f, "Available");
        Librarian lib = new Librarian(1, "Sarah");
        Publisher pub = new Publisher(501, "McGraw Hill", "New York", 123456789);
        User u1 = new User(201, "Alex", "Sylhet", 987654321);

        b1.AddNewBooks();
        b1.DisplayBookDetails();

        lib.SearchBook("Java OOP");
        System.out.println("Member valid: " + lib.VerifyMember(u1.UserID));
        lib.OrderBooks();

        pub.OrderStatus();

        u1.BookPurchase();
        u1.ReturnBooks();
        u1.PayFine(new Date());
    }
}