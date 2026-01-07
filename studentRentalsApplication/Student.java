import java.time.LocalDate;
import java.util.ArrayList;

public class Student extends User {
	private String universityName;
	private String studentID;

	public Student(String name, String email, String password, String universityName, String studentID) {
		super(name, email, password);
		this.universityName = universityName;
		this.studentID = studentID;
	}

	public String getUniversityName() {
		return universityName;
	}

	public String getStudentID() {
		return studentID;
	}

	// takes all rooms and then runs isRoomAvailable method and adds all available rooms to a list, then returns that list
	public ArrayList<Room> availableRooms(ArrayList<Property> allProperties, LocalDate startDate, LocalDate endDate) {
		ArrayList<Room> availableRooms = new ArrayList<>();

		for (Property property : allProperties) 
			for (Room room : property.getRooms()) {
				if (room.isRoomAvailable(startDate, endDate)) {
					availableRooms.add(room);
				}
			}
		return availableRooms;
	}

	// takes a start and end date for a room and checks if its available
	// if so creates a booking
	public void requestBooking(Room room, LocalDate startDate, LocalDate endDate) {
		if (room.isRoomAvailable(startDate, endDate)) {
			Booking booking = new Booking(this, room, startDate, endDate);
			room.addBooking(booking);
	} else {
		System.out.println("Booking exceeds the rooms availability dates");
		}
	}

	// creates a review object and adds the review to its room
	public void leaveReview(Room room, int starRating, String comment) {
		Review review = new Review(this, room, starRating, comment);
		room.addReview(review);	
	}
}