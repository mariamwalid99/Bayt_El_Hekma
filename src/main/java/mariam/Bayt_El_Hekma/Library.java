package mariam.Bayt_El_Hekma;

import mariam.Bayt_El_Hekma.member.Member;
import mariam_Bayt_El_Hekma_library.LibraryItem;

public class Library {
	private LibraryItem[] items;
	private Member[] members;

	private int itemCount;
	private int memberCount;

	public Library() {
		items = new LibraryItem[10];
		members = new Member[10];

		itemCount = 0;
		memberCount = 0;
	}

	public boolean addItem(LibraryItem item) {

		if (item == null || itemCount >= items.length) {
			return false;
		}

		if (findItem(item.getCatalogueId()) != null) {
			return false;
		}

		items[itemCount] = item;
		itemCount++;

		return true;
	}

	public boolean registerMember(Member member) {

		if (member == null || memberCount >= members.length) {
			return false;
		}

		if (findMember(member.getMembershipId()) != null) {
			return false;
		}

		members[memberCount] = member;
		memberCount++;

		return true;
	}

	public LibraryItem findItem(int itemId) {

		for (int i = 0; i < itemCount; i++) {

			if (items[i].getCatalogueId() == itemId) {
				return items[i];
			}
		}

		return null;
	}

	public Member findMember(int memberId) {

		for (int i = 0; i < memberCount; i++) {

			if (members[i].getMembershipId() == memberId) {
				return members[i];
			}
		}

		return null;
	}

	public boolean borrowItem(int memberId, int itemId) {

		Member member = findMember(memberId);
		LibraryItem item = findItem(itemId);

		if (member == null || item == null) {
			return false;
		}

		if (!member.canBorrow() || !item.isAvailable()) {
			return false;
		}

		if (item.borrowBy(memberId)) {
			member.addBorrowed();
			return true;
		}

		return false;
	}

	public double returnItem(int memberId, int itemId, int daysLate) {

		Member member = findMember(memberId);
		LibraryItem item = findItem(itemId);

		if (member == null || item == null || daysLate < 0) {
			return -1;
		}

		if (item.getBorrowerId() != memberId) {
			return -1;
		}

		double lateFee = item.calculateLateFee(daysLate);

		if (item.returnBy(memberId)) {
			member.removeBorrowed();
			return lateFee;
		}

		return -1;
	}

	public void displayItems() {

		if (itemCount == 0) {
			System.out.println("No items available.");
			return;
		}

		for (int i = 0; i < itemCount; i++) {
			System.out.println(items[i].getSummary());
		}
	}

	public void displayMembers() {

		if (memberCount == 0) {
			System.out.println("No members registered.");
			return;
		}

		for (int i = 0; i < memberCount; i++) {
			System.out.println(members[i].getSummary());
		}
	}
}
