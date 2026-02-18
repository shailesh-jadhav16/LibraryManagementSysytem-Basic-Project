package Model;

public class Book {
	
	private int bookId;
	private String bookName;
	private String author;
	private boolean available;
	public Book(int bookId, String bookName, String author, boolean available) {
		super();
		this.bookId = bookId;
		this.bookName = bookName;
		this.author = author;
		this.available = available;
	}
	public int getBookId() {
		return bookId;
	}
	
	public String getBookName() {
		return bookName;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public boolean isAvailable() {
		return available;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}
	
}
