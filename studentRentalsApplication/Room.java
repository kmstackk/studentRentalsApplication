import java.util.ArrayList;
import java.time.LocalDate;

public class Room {
	private String roomType;
	private double monthlyRent;
	private LocalDate availabilityStartDate;
	private LocalDate availabilityEndDate;
	private ArrayList<String> amenities;
	private ArrayList<Booking> bookings;
	private ArrayList<Review> reviews;
	private Property property;

	public Room(String roomType, double monthlyRent, LocalDate availabilityStartDate, LocalDate availabilityEndDate, Property property) {
		this.roomType = roomType;
		this.monthlyRent = monthlyRent;
		this.availabilityStartDate = availabilityStartDate;
		this.availabilityEndDate = availabilityEndDate;
		this.amenities = new ArrayList<>();
		this.bookings = new ArrayList<>();
		this.reviews = new ArrayList<>();
		this.property = property;
	}

	public String getRoomType() {
		return roomType;
	}

	public double getMonthlyRent() {
		return monthlyRent;
	}

	public LocalDate getAvailabilityStartDate() {
		return availabilityStartDate;
	}

	public LocalDate getAvailabilityEndDate() {
		return availabilityEndDate;
	}	

	public Property getProperty() {
		return property;
	}

	public ArrayList<String> getAmenities() {
		return amenities;
	}

	public ArrayList<Review> getReviews() {
		return reviews;
	}

	public ArrayList<Booking> getBookings() {
		return bookings;
	}

	public void setMonthlyRent(double monthlyRent) {
		if (monthlyRent > 0) {
			this.monthlyRent = monthlyRent;
		}
	}
	public void setAvailabilityDates(LocalDate startDate, LocalDate endDate) {
		if ((startDate != null && endDate != null) && startDate.isBefore(endDate)) {
			this.availabilityStartDate = startDate;
			this.availabilityEndDate = endDate;
		}
	}

	public void addAmenities(String amenity) {
		if (amenity != null && !amenity.isEmpty()) {
			amenities.add(amenity);
		}
	}


	public void addBooking(Booking booking) {
		if (booking != null) {
			bookings.add(booking);
		}
	}

	public void addReview(Review review) {
		if (review != null) {
			reviews.add(review);
			property.calcAverageRating();
		}
	}

	// checks if a room is available when given a start and end date by comparing dates and checking booking status
	public boolean isRoomAvailable(LocalDate startDate, LocalDate endDate) {
		if (startDate.isBefore(availabilityStartDate) || endDate.isAfter(availabilityEndDate)) {
			return false;
		}

		if (endDate.isBefore(startDate)) {
			return false;
		}
	
		for (Booking booking : bookings) {
			LocalDate bookingStartDate = booking.getBookingStartDate();
			LocalDate bookingEndDate = booking.getBookingEndDate();
			if (booking.getBookingStatus().equals("accepted") && (startDate.isBefore(bookingEndDate) && endDate.isAfter(bookingStartDate))) {
				return false;
			}
		}
		return true;
	}
}



