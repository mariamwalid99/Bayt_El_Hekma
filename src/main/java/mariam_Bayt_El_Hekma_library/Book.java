package mariam_Bayt_El_Hekma_library;

public class Book extends LibraryItem {
	private String author;

	public Book(int catalogueId, String title, String author) {

		super(catalogueId, title);
		this.author = author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getAuthor() {
		return author;
	}

	@Override
	public String getItemType() {
		return "Book";
	}

	@Override
	public double getDailyLateFee() {
		return 0.50;
	}

	@Override
	public String getExtraDetail() {
		return "Author: " + author;
	}

}
