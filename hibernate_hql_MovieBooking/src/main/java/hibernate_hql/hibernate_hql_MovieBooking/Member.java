package hibernate_hql.hibernate_hql_MovieBooking;

import jakarta.persistence.*;

@Entity
@Table(name="member_hql")
public class Member {

    @Id
    private int memberId;
    private String memberName;
    private int movieId;
    private int tickets;
    
	public Member(int memberId, String memberName, int movieId, int tickets) {
		super();
		this.memberId = memberId;
		this.memberName = memberName;
		this.movieId = movieId;
		this.tickets = tickets;
	}

	public Member() {
		super();
	}

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}

	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public int getTickets() {
		return tickets;
	}

	public void setTickets(int tickets) {
		this.tickets = tickets;
	}

	@Override
	public String toString() {
		return "Member [memberId=" + memberId + ", memberName=" + memberName + ", movieId=" + movieId + ", tickets="
				+ tickets + "]";
	}
	
	
    
    
    
} 