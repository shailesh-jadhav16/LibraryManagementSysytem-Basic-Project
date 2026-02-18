package main;

import java.util.Scanner;
import Model.Book;
import Model.User;
import dao.UserDAo;
import dao.BookDAO;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		UserDAo ud=new UserDAo();
		
        BookDAO bookDAO = new BookDAO();
        
		System.out.println("enter username");
		String username=sc.next();
		
		System.out.println("Enter password");
		String password=sc.next();
		
		User user=ud.login(username,password);
		if(user==null)
		{
			System.out.println("Invalid login");
			return ;
		}
		
		
		
		while (true) {
            if (user.getRole().equals("ADMIN")) {
                System.out.println("\n1.Add Book\n2.View Books\n3.Logout");
                int ch = sc.nextInt();

                if (ch == 1) {
                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Book Name: ");
                    String name = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    bookDAO.addBook(new Book(id, name, author, true));
                } else if (ch == 2) {
                    bookDAO.viewBooks();
                } else break;

            } else {
                System.out.println("\n1.View Books\n2.Issue Book\n3.Return Book\n4.Logout");
                int ch = sc.nextInt();

                if (ch == 1) bookDAO.viewBooks();
                else if (ch == 2) {
                    System.out.print("Book ID: ");
                    bookDAO.issueBook(sc.nextInt(), user.getUserId());
                } else if (ch == 3) {
                    System.out.print("Book ID: ");
                    bookDAO.returnBook(sc.nextInt());
                } else break;
            }
        }
    }
}

