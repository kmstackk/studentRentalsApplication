import java.util.ArrayList;

public class Property {
	private String address;
	private String description;
	private ArrayList<Room> rooms;
	private double averageRating;

	public Property(String address, String description) {
		this.address = address;
		this.description = description;
		this.rooms = new ArrayList<>();
		this.averageRating = 0;
	}

	public String getAddress() {
		return address;
	}

	public String getDescription() {
		return description;
	}

	public ArrayList<Room> getRooms() {
		return rooms;
	}

	public double getAverageRating() {
		return averageRating;
	}

	public void addRoom(Room room) {
		if (room != null) {
			rooms.add(room);
		}
	}

	// gets total rating of review and counts how many
	// rating / reviewcount to calculate the average rating of a property
	public double calcAverageRating() {
		int totalRating = 0;
		int reviewCount = 0;

		for (Room room : rooms) {
			for (Review review : room.getReviews()) {
				totalRating += review.getRating();
				reviewCount++;
			}
		}
		if (reviewCount == 0) {
			averageRating = 0;
		} else {
			averageRating = totalRating / reviewCount;
		}
		return averageRating;
	}
}