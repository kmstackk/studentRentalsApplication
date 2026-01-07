import java.util.ArrayList;
import java.time.LocalDate;

public class Homeowner extends User {
	private ArrayList<Property> properties;

	public Homeowner(String name, String email, String password) {
		super(name, email, password);
		this.properties = new ArrayList<>();
	}

	public ArrayList<Property> getProperties() {
		return properties;
	}

	// creats a property object and returns it
	// also stores that propery in a homeowner properties list to tie back what homeowner owns what properties
	public Property listProperty(String address, String description) {
		Property property = new Property(address, description);
		properties.add(property);
		return property;
	}

	public Room listRoom(String roomType, double monthlyRent, LocalDate availabilityStartDate, LocalDate availabilityEndDate, Property property) {
		Room room = new Room(roomType, monthlyRent, availabilityStartDate, availabilityEndDate, property);
		return room;
	}

	// takes all bookings that have a pending bookingStatus and adds it to pendingBookings list and returns that
	public ArrayList<Booking> pendingBookings() {
		ArrayList<Booking> pendingBookings = new ArrayList<>();

		for (Property property : properties) {
			for (Room room : property.getRooms()) {
				for (Booking booking : room.getBookings()) {
					if (booking.getBookingStatus().equals("pending")) {
						pendingBookings.add(booking);
					}
				}
			}
		}
		return pendingBookings;
	}

	// sets a bookings status to accepted and checks if any other pending bookings overlap with this accepted booking and rejects them
	public void acceptBooking(Booking booking) {
		booking.setBookingStatus("accepted");
		LocalDate acceptedStartDate = booking.getBookingStartDate();
		LocalDate acceptedEndDate =  booking.getBookingEndDate();
		Room room = booking.getRoom();

		for (Booking tempBooking : room.getBookings()) {
			if (tempBooking.getBookingStatus().equals("pending")) {
				if (!(room.isRoomAvailable(acceptedStartDate, acceptedEndDate))) {
					tempBooking.setBookingStatus("rejected");
				}
			}
		}
	}

	// changes a booking status to rejected
	public void rejectBooking(Booking booking) {
		booking.setBookingStatus("rejected");
	}
}