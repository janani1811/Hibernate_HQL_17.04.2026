package hibernate_hql.hibernate_hql_MovieBooking;

import jakarta.persistence.*;

@Entity
public class Movie {

    @Id
    private int movieId;
    private String movieName;
    private double price;
    private int seats;
    
	public Movie(int movieId, String movieName, double price, int seats) {
		super();
		this.movieId = movieId;
		this.movieName = movieName;
		this.price = price;
		this.seats = seats;
	}

	public Movie() {
		super();
	}

	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getSeats() {
		return seats;
	}

	public void setSeats(int seats) {
		this.seats = seats;
	}

	@Override
	public String toString() {
		return "Movie [movieId=" + movieId + ", movieName=" + movieName + ", price=" + price + ", seats=" + seats + "]";
	}
	
    
}
