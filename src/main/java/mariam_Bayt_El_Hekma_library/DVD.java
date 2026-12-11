package mariam_Bayt_El_Hekma_library;

public class DVD extends LibraryItem {
	private int durationMinutes;

	public DVD(int catalogueId, String title, int durationMinutes) {

		super(catalogueId, title);

		this.durationMinutes = durationMinutes;
	}

	public int getDurationMinutes() {
		return durationMinutes;
	}

	public void setDurationMinutes(int durationMinutes) {
		this.durationMinutes = durationMinutes;
	}

	@Override
	public String getItemType() {
		return "DVD";
	}


	@Override
	public double getDailyLateFee() {
		return 1.00;
	}


	@Override
	public String getExtraDetail() {
		return "Duration: " + durationMinutes + " minutes";
	}

}
