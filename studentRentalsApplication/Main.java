import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;

public class Main {

	private static ArrayList<Property> allProperties = new ArrayList<>();
	private static ArrayList<User> allUsers = new ArrayList<>();

	public static void main(String[] args) {
		// testData method used for testing and demonstration purposes
		testData();
		Scanner userInput = new Scanner(System.in);

		// choose what user you register as or exit
		// a set of actions will be displayed depending on what you registered as
		System.out.println("Welcome to the student rental management platform, type 1 to register for an account or 0 to exit");
		int registerExit = userInput.nextInt();
		if (registerExit == 1) {
			System.out.println("Would you like to register as: ");
			System.out.println("1. Student");
			System.out.println("2. Homeowner");
			System.out.println("3. Admin");

			User user = registerAccount(userInput);	

			if (user instanceof Student) {

				studentActions(userInput, (Student) user);

			} else if (user instanceof Homeowner) {

				homeownerActions(userInput, (Homeowner) user);

			} else if (user instanceof Admin) {

				adminActions(userInput, (Admin) user);

			}

		} else if (registerExit == 0) {
			System.exit(0);
		} else {
			System.out.println("Invalid number");
		}
	}

	// takes inputs and creates new user objects with them
	// if student, then have to also input uni name and student id
	public static User registerAccount(Scanner userInput) {
		int typeOfUser = userInput.nextInt();
		userInput.nextLine();

		System.out.println("Name: ");
		String name = userInput.nextLine();
		if (emptyInput(name)) {
			return null;
		}

		System.out.println("Email: ");
		String email = userInput.nextLine();
		if (email.isEmpty() || !email.contains("@")) {
			System.out.println("Invalid input");
			return null;
		}

		System.out.println("Password: ");
		String password = userInput.nextLine();
		if (emptyInput(password)) {
			return null;
		}

		String hashedPassword = hashPassword(password);

		if (typeOfUser == 1) {
			System.out.println("University Name: ");
			String universityName = userInput.nextLine();
			if (emptyInput(universityName)) {
				return null;
			}

			System.out.println("Student ID: ");
			String studentID = userInput.nextLine();
			if (emptyInput(studentID)) {
				return null;
			}


			Student student = new Student(name, email, hashedPassword, universityName, studentID);
			allUsers.add(student);
			return student;

		} else if (typeOfUser == 2) {
			Homeowner homeowner = new Homeowner(name, email, hashedPassword);
			allUsers.add(homeowner);
			return homeowner;

		} else if (typeOfUser == 3) {
			Admin admin = new Admin(name, email, hashedPassword);
			return admin;

		} else {
			System.out.println("Invalid user");
			return null;
		}
	}

	// simple switch case menu where you can complete an action and come back
	// 0 to log out of account
	public static void homeownerActions(Scanner userInput, Homeowner homeowner) {
		boolean menu = true;

		while (menu) {
			System.out.println("Homeowner Actions: ");
			System.out.println("1. List a property and rooms");
			System.out.println("2. View and interact with bookings");
			System.out.println("0. Log out");

			int homeownerUserInput = userInput.nextInt();
			userInput.nextLine();

			switch (homeownerUserInput) {
				case 1:
					homeownerActionsProperty(userInput, homeowner);
					break;

				case 2:
					homeownerActionsBooking(userInput, homeowner);
					break;

				case 0:
					menu = false;
					break;

				default:
					System.out.println("Invalid input");
					break;
			}
		}
	}

	// creates a new property object, adds it to homeowner list of properties and allproperties list
	// for loop for creating multiple room/s and then adds them to that property object
	public static void homeownerActionsProperty(Scanner userInput, Homeowner homeowner) {
		System.out.println("Property address: ");
		String address = userInput.nextLine();
		if (emptyInput(address)) {
			return;
		}

		System.out.println("Property description: ");
		String description = userInput.nextLine();
		if (emptyInput(description)) {
			return;
		}

		Property property = homeowner.listProperty(address, description);
		allProperties.add(property);

		System.out.println("Property successfully listed!");
		System.out.println("How many rooms does the property have?");

		int noRooms = userInput.nextInt();
		userInput.nextLine();

		for (int i = 0; i < noRooms; i++) {
			System.out.println("Room " + (i+1) + " type: ");
			String roomType = userInput.nextLine();
			if (emptyInput(roomType)) {
				return;
			}

			System.out.println("Monthly rent for room " + (i+1) + " (0.0): ");
			double monthlyRent = userInput.nextDouble();
			userInput.nextLine();

			System.out.println("Availability start date for room " + (i+1) + " (YYYY-MM-DD): ");
			LocalDate availabilityStartDate = LocalDate.parse(userInput.nextLine());

			System.out.println("Availability end date for room " + (i+1) + " (YYYY-MM-DD): ");
			LocalDate availabilityEndDate = LocalDate.parse(userInput.nextLine());

			Room room = homeowner.listRoom(roomType, monthlyRent, availabilityStartDate, availabilityEndDate, property);

			System.out.println("How many amenities does the room have?");
			int amenityCount = userInput.nextInt();
			userInput.nextLine();

			for (int j = 0; j < amenityCount; j++) {
				System.out.println("Amenity " + (j+1) + ": ");
				String amenity = userInput.nextLine();
				if (emptyInput(amenity)) {
					return;
				}
				room.addAmenities(amenity);
			}
			property.addRoom(room);
		}
		System.out.println("All rooms sucessfully added to the property");
		return;
	}

	// takes all pending bookings for that homeowners properties
	// can then select a booking and accept or reject it changing its status from its initial status pending
	// as there is no login system, unable to maintain session data so a newly registered homeowner will have no pending bookings as they don't have any prexisting properties
	// however, the method still fully functions as intended for future expandability when a login system is created
	public static void homeownerActionsBooking (Scanner userInput, Homeowner homeowner) {
		ArrayList<Booking> pendingBookings = homeowner.pendingBookings();
		System.out.println("List of pending bookings for your properties");

		if (pendingBookings.isEmpty()) {
			System.out.println("No pending booking requests for rooms");
			return;
		}

		for (int i = 0; i < pendingBookings.size(); i++) {
			Booking booking = pendingBookings.get(i);

			System.out.println((i+1) + ". " + "Booking for " 
				+ booking.getStudent() + " for " 
				+ booking.getRoom().getRoomType() + " room type on property address: " 
				+ booking.getRoom().getProperty().getAddress());
		}

		System.out.println("Choose booking number that you want to interact with");
		int bookingNumber = userInput.nextInt();
		userInput.nextLine();

		Booking selectedBooking = pendingBookings.get(bookingNumber-1);

		System.out.println("Would you like to 1. Accept this booking or 2. Reject this booking or 0. to go back");
		int bookingChoice = userInput.nextInt();
		userInput.nextLine();

		if (bookingChoice == 1) {
			homeowner.acceptBooking(selectedBooking);
			System.out.println("Booking accepted");
		} else if (bookingChoice == 2) {
			homeowner.rejectBooking(selectedBooking);
			System.out.println("Rejected booking");
		}
		return;
	}

	// simple switch case menu where you can complete an action and come back
	// 0 to log out of account
	public static void studentActions(Scanner userInput, Student student) {
		boolean menu = true;

		while (menu) {
			System.out.println("Student Actions: ");
			System.out.println("1. Search for available rooms");
			System.out.println("2. Request a booking");
			System.out.println("3. Leave a review for a booking");
			System.out.println("0. Log out");

			int studentUserInput = userInput.nextInt();
			userInput.nextLine();

			switch (studentUserInput) {
				case 1:
					studentActionsAvailableRooms(userInput, student);
					break;

				case 2:
					studentActionsRequestBooking(userInput, student);
					break;

				case 3:
					leaveReview(userInput, student);
					break;

				case 0:
					menu = false;
					break;

				default:
					System.out.println("Invalid input");
					break;
			}
		}
	}

	// simple helper method that takes date inputs and returns all available rooms for those dates
	public static ArrayList<Room> datesAvailableRooms(Scanner userInput, Student student) {
		System.out.println("Please write a start date to search for rooms (YYYY-MM-DD): ");
		LocalDate searchStartDate = LocalDate.parse(userInput.nextLine());

		System.out.println("Please write a end date to search for rooms (YYYY-MM-DD): ");
		LocalDate searchEndDate = LocalDate.parse(userInput.nextLine());

		return student.availableRooms(allProperties, searchStartDate, searchEndDate);
	}

	// a list of all available rooms for the dates are printed 
	// can be selected to then show information about a room
	public static void studentActionsAvailableRooms(Scanner userInput, Student student) {
		ArrayList<Room> availableRooms = datesAvailableRooms(userInput, student);

		if (availableRooms.isEmpty()) {
			System.out.println("No available rooms between these dates");
			return;
		} else {
			for (int i = 0; i < availableRooms.size(); i++) {
				Room room = availableRooms.get(i);
				System.out.println((i+1)+ ". Room type " + room.getRoomType() + " with a monthly rent of " + room.getMonthlyRent());
			}
		}

		System.out.println("Choose the room number you would like to view information about or 0. to go back");
		int roomNumber = userInput.nextInt();
		userInput.nextLine();

		if (roomNumber == 0) {
			return;
		}
		if (roomNumber >= 1 && roomNumber <= availableRooms.size()) {
			Room selectedRoom = availableRooms.get(roomNumber-1);
			System.out.println("Room type: " + selectedRoom.getRoomType());
			System.out.println("Monthly rent: " + selectedRoom.getMonthlyRent());
			System.out.println("Availability start and end dates : " + selectedRoom.getAvailabilityStartDate() + (" to ") + selectedRoom.getAvailabilityEndDate());
			System.out.println("Amenities: " + selectedRoom.getAmenities());
			System.out.println("Reviews: " + selectedRoom.getReviews());
			System.out.println("Property address: " + selectedRoom.getProperty().getAddress());
			System.out.println("Property description: " + selectedRoom.getProperty().getDescription());
		} else {
			System.out.println("Invalid room number");
		}
	}
	
	// a list of all avaiable rooms are printed with simple detail
	// a room can then be selected from the list to request a booking for it
	public static void studentActionsRequestBooking(Scanner userInput, Student student) {
		ArrayList<Room> availableRooms = datesAvailableRooms(userInput, student);

		if (availableRooms.isEmpty()) {
			System.out.println("No available rooms between these dates");
			return;
		} else {
			for (int i = 0; i < availableRooms.size(); i++) {
				Room room = availableRooms.get(i);
				System.out.println((i+1)+ ". Room type " + room.getRoomType() + " with a monthly rent of " + room.getMonthlyRent());
			}
		}

		System.out.println("Choose the room number you would like to request a booking for or 0. to go back");
		int roomNumber = userInput.nextInt();
		userInput.nextLine();

		if (roomNumber == 0) {
			return;
		}

		if (roomNumber >= 1 && roomNumber <= availableRooms.size()) {
			Room selectedRoom = availableRooms.get(roomNumber-1);

			System.out.println("Please confirm the exact start date for this booking request (YYYY-MM-DD): ");
			LocalDate confirmStartDate = LocalDate.parse(userInput.nextLine());

			System.out.println("Please confirm the exact end date for this booking request (YYYY-MM-DD): ");
			LocalDate confirmEndDate = LocalDate.parse(userInput.nextLine());

			student.requestBooking(selectedRoom, confirmStartDate, confirmEndDate);
			System.out.println("Booking successfully requested");
		}
	}

	// looks at all bookings that belong to that student and if its an accepted and completed booking
	// adds those rooms to a list canReview
	// prints rooms you can leave a review for as a student
	// takes inputs and creates a review which is then stored in the room
	// as there is no login system implemented, unable to maintain session data
	// therefore, a newly registered student will not have a completed accepted booking which they can leave a review for
	// however, the method still works as intended and allows for a student to leave a review if requirements are met
	public static void leaveReview(Scanner userInput, Student student) {
		ArrayList<Room> canReview = new ArrayList<>();

		for (Property property : allProperties) {
			for (Room room : property.getRooms ()) {
				for (Booking booking : room.getBookings()) {
					if (booking.getStudent().equals(student)) {
						if (booking.getBookingStatus().equals("accepted") && booking.getBookingEndDate().isBefore(LocalDate.now())) {
							if (!canReview.contains(room)) {
							canReview.add(room);
						}
					}
				}
			}
		}

		if (canReview.isEmpty()) {
			System.out.println("No completed booking period to be able to leave a review");
			return;
		}
		System.out.println("You can leave a review for room: ");
		for (int i = 0; i < canReview.size(); i++) {
			System.out.println((i+1) +". " + canReview.get(i)); 
		} 

		System.out.println("Type the number of the room you would like to review or 0 to go back");
		int reviewInput = userInput.nextInt();
		userInput.nextLine();

		if (reviewInput == 0) {
			return;
		} 


		if (reviewInput >= 1 && reviewInput <= canReview.size()) {
			Room selectedRoom = canReview.get(reviewInput-1);

			System.out.println("What star rating would you give this room (1-5): ");
			int starRating = userInput.nextInt();
			userInput.nextLine();
			if (starRating < 1 || starRating > 5) {
				System.out.println("Invalid star rating");
				return;
			}

			System.out.println("Leave a comment for the room: ");
			String comment = userInput.nextLine();

			student.leaveReview(selectedRoom, starRating, comment);
			}
		}
	}
	

	// simple switch case menu where you can complete an action and come back
	// 0 to log out of account
	public static void adminActions(Scanner userInput, Admin admin) {
		boolean menu = true;

		while (menu) {
			System.out.println("Admin Actions: ");
			System.out.println("1. View all users");
			System.out.println("2. View all properties");
			System.out.println("0. Log out");

			int adminUserInput = userInput.nextInt();
			userInput.nextLine();

			switch (adminUserInput) {
				case 1:
					viewAllUsers();
					break;

				case 2:
					viewAllProperties();
					break;

				case 0:
					menu = false;
					break;

				default:
					System.out.println("Invalid input");
					break;
			}
		}
	}

	// takes the allUsers list and prints out information about all users
	// if user is a student also prints out uni name and student id
	public static void viewAllUsers() {
		for (int i = 0; i < allUsers.size(); i++) {
			User user = allUsers.get(i);
			System.out.println((i+1) + ". " + user.getName() + " " + user.getEmail());
			if (user instanceof Student student) {
				System.out.println("University: " + student.getUniversityName() + " Student ID:" + student.getStudentID());
			}
		}
	}

	// takes allProperties list and prints out information about every property
	public static void viewAllProperties() {
		for (int i = 0; i < allProperties.size(); i++) {
			Property property = allProperties.get(i);
			System.out.println((i+1) + ". Address: " + property.getAddress());
			System.out.println("Description: " + property.getDescription());
		}
	}
	
	// simple hash password method
	public static String hashPassword(String password) {
		return Integer.toString(password.hashCode());
	}

	public static boolean emptyInput(String input) {
		if (input.isEmpty()) {
			System.out.println("Invalid input");
			return true;
		}
		return false;
	}

	// test data made to check if things work and for demonstration for video
	public static void testData() {
		Student s1 = new Student("Keyan", "keyan@testemail.com", (hashPassword("password123")), "Cardiff University", "12345678");
		allUsers.add(s1);

		Homeowner h1 = new Homeowner("John", "john@testemail.com", (hashPassword("password123")));
		allUsers.add(h1);

		Property p1 = new Property("123 Street", "Comfortable property, lovely jubbly");
		allProperties.add(p1);

		Room r1 = new Room("Ensuite", 700.23, LocalDate.parse("2025-12-25"), LocalDate.parse("2026-12-25"), p1);
		r1.addAmenities("WiFi");
		r1.addAmenities("Private bathroom");
		r1.addAmenities("Shared outdoor area");

		p1.addRoom(r1);

		Room r2 = new Room("Double", 625.91, LocalDate.parse("2026-01-20"), LocalDate.parse("2026-11-29"), p1);
		r2.addAmenities("WiFi");
		r2.addAmenities("Private bathroom");

		p1.addRoom(r2);

		Booking b1 = new Booking(s1, r1, LocalDate.parse("2026-01-01"), LocalDate.parse("2026-12-01"));
		r1.addBooking(b1);
		b1.setBookingStatus("accepted");

		Review re1 = new Review(s1, r1, 4, "Close to city centre and helpful landlord");
		r1.addReview(re1);

	}

}
