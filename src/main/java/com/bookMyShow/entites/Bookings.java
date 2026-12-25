package com.bookMyShow.entites;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;




@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bookings {



	@Id
	@GeneratedValue(strategy=  GenerationType.IDENTITY )
	private Long booking_id;

	@ManyToOne
	@JoinColumn(name="user_id")
	private Users user;

	 @ManyToOne
	    @JoinColumn(name="show_id")
	    private Shows shows;

	 private Integer totalamount;


}
