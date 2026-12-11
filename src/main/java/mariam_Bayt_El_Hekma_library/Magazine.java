package mariam_Bayt_El_Hekma_library;

public class Magazine extends LibraryItem {

	private int issueNumber;

	public Magazine(int catalogueId, String title, int issueNumber) {

		super(catalogueId, title);

		this.issueNumber = issueNumber;
	}

	public void setIssueNumber(int issueNumber) {
		this.issueNumber = issueNumber;
	}

	public int getIssueNumber() {
		return issueNumber;
	}

	@Override
	public String getItemType() {
		return "Magazine";
	}

	@Override
	public double getDailyLateFee() {
		return 0.25;
	}

	@Override
	public String getExtraDetail() {
		return "Issue Number: " + issueNumber;
	}

}
