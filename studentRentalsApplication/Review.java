public class Review {
	private Student student;
	private Room room;
	private int starRating;
	private String comment;

	public Review(Student student, Room room, int starRating, String comment) {
		this.student = student;
		this.room = room;
		this.starRating = starRating;
		this.comment = comment;
	}

	public Student getStudent() {
		return student;
	}

	public Room getRoom() {
		return room;
	}

	public String getComment() {
		return comment;
	}

	public int getRating() {
		return starRating;
	}

}