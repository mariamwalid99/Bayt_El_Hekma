package mariam.Bayt_El_Hekma.member;

public class Member {
	private int membershipId;
	private String name;
	private int borrowedCount;

	public Member(int membershipId, String name) {
		if (membershipId <= 0) {
			throw new IllegalArgumentException("Invalid Membership ID.");
		}

		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Name cannot be empty.");
		}

		this.membershipId = membershipId;
		this.name = name;
		this.borrowedCount = 0;
	}

	public int getMembershipId() {
		return membershipId;
	}

	public void setMembershipId(int membershipId) {
		this.membershipId = membershipId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getBorrowedCount() {
		return borrowedCount;
	}

	public void setBorrowedCount(int borrowedCount) {
		this.borrowedCount = borrowedCount;
	}

	public boolean canBorrow() {
		return borrowedCount < getBorrowingLimit();
		
	}

	public int getBorrowingLimit() {
		return 0;
	}

	public void addBorrowed() {
		if (canBorrow()) {
			borrowedCount++;
		}
	}

	public void removeBorrowed() {
		if (borrowedCount > 0) {
			borrowedCount--;
		}
	}

	public String getMemberType() {
		return "Member";
	}

	public String getExtraDetail() {
		return "";
	}

	public String getSummary() {
	    return getMemberType()
	            + " | ID: " + membershipId
	            + " | Name: " + name
	            + " | " + getExtraDetail()
	            + " | Borrowed: " + borrowedCount + "/" + getBorrowingLimit();
	}}
