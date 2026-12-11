package mariam.Bayt_El_Hekma.member;

public class Student extends Member {

	private int grade;

	public Student(int membershipId, String name, int grade) {

		super(membershipId, name);

		if (grade < 1 || grade > 12) {
			throw new IllegalArgumentException("Grade must be between 1 and 12.");
		}

		this.grade = grade;
	}

	public int getGrade() {
		return grade;
	}

	@Override
	public String getMemberType() {
		return "Student";
	}

	@Override
	public int getBorrowingLimit() {
		return 3;
	}

	@Override
	public String getExtraDetail() {
		return "Grade: " + grade;
	}

}
