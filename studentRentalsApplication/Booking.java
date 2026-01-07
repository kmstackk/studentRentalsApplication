import java.time.LocalDate;

public class Booking {
	private Student student;
	private Room room;
	private LocalDate bookingStartDate;
	private LocalDate bookingEndDate;
	private String bookingStatus;

	public Booking(Student student, Room room, LocalDate bookingStartDate, LocalDate bookingEndDate) {
		this.student = student;
		this.room = room;
		this.bookingStartDate = bookingStartDate;
		this.bookingEndDate = bookingEndDate;
		this.bookingStatus = "pending";
	}

	public Student getStudent() {
		return student;
	}

	public Room getRoom() {
		return room;
	}

	public LocalDate getBookingStartDate() {
		return bookingStartDate;
	}

	public LocalDate getBookingEndDate() {
		return bookingEndDate;
	}

	public String getBookingStatus() {
		return bookingStatus;
	}

	// changes a booking object status to pending, accepted or rejected
	// initial object status is pending
	public void setBookingStatus(String status) {
		if (status.equals("pending") || status.equals("accepted") || status.equals("rejected")) {
			this.bookingStatus = status;
		}
	}

}