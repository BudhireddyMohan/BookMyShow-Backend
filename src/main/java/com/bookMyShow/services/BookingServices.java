package com.bookMyShow.services;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.bookMyShow.DTOs.RequestDtos.Bookingreq;
import com.bookMyShow.DTOs.RequirededDTOs.BookingSeatsDetailsDto;
import com.bookMyShow.DTOs.RequirededDTOs.PriceCalDto;
import com.bookMyShow.DTOs.ResponseDtos.ActuallBookingResponse;
import com.bookMyShow.DTOs.ResponseDtos.BookingResponse;
import com.bookMyShow.DTOs.ResponseDtos.SucessResponse;
import com.bookMyShow.Repository.BookingRepository;
import com.bookMyShow.Repository.BookingSeatsRepository;
import com.bookMyShow.Repository.ShowRepository;
import com.bookMyShow.Repository.ShowSeatsRepository;
import com.bookMyShow.Repository.UserRepository;
import com.bookMyShow.entites.Booking_Seats;
import com.bookMyShow.entites.Bookings;
import com.bookMyShow.entites.Show_Seats;
import com.bookMyShow.entites.Shows;
import com.bookMyShow.entites.Users;

import jakarta.transaction.Transactional;

@Service
public class BookingServices {

	
	final private BookingRepository bookingrepo;
	final private UserRepository userrepo;
	final private ShowRepository showrepo;
	final private ShowSeatsRepository shoseatrepo;
	final private BookingSeatsRepository bookingseatsrepo;

	
	
	public   BookingServices(BookingRepository bookingrepo,UserRepository userrepo,ShowRepository showrepo,ShowSeatsRepository shoseatrepo,BookingSeatsRepository bookingseatsrepo) {
		this.bookingrepo=bookingrepo;
		this.userrepo=userrepo;
		this.showrepo=showrepo;
		this.shoseatrepo=shoseatrepo;
		this.bookingseatsrepo=bookingseatsrepo;
	
	}
	
	
	@Transactional
	public ResponseEntity<ActuallBookingResponse> booktickets(Bookingreq bookingreq,Long userid){
		
		System.out.println(bookingreq.toString());
		
		
		for(int i=0;i<bookingreq.getShowSeatIds().size();i++) {
			int hold=bookingrepo.setLock(bookingreq.getShowSeatIds().get(i),userid);	
			if(hold==0) {
				throw new RuntimeException("Some one is already locked");
			}
		}
		
		
		
		List<PriceCalDto> all=new ArrayList<>();
		for(int i=0;i<bookingreq.getShowSeatIds().size();i++) {
			PriceCalDto cal=	bookingrepo.pricecal(bookingreq.getShowSeatIds().get(i));
			all.add(cal);
		}
		
		int totalamount=0;
		for(int i=0;i<all.size();i++) {
			switch(all.get(i).getSeattype()) {
			    case NORMAL :{
			    	totalamount+=all.get(i).getPrice()+50;
			    	break;
			    }
			    case PREMIUM:{
			    	totalamount+=all.get(i).getPrice()+100;
			    	break;
			    }
			    default :{
			    	System.out.println("wrong");
			    }
			}	
		}
		
		
		
		
		
		//   After Payment conform payment code 
		for(int i=0;i<bookingreq.getShowSeatIds().size();i++) {

		    int confirm = bookingrepo.ReleaseLock(
		        bookingreq.getShowSeatIds().get(i),
		        userid
		    );

		    if(confirm == 0) {
		        throw new RuntimeException("Seat confirmation failed");
		    }
		}
		Bookings booked=new Bookings();
		
		Users user=userrepo.findById(userid).get();
		booked.setUser(user);
		
		Long showid=bookingreq.getShowId();
		
		Shows show=showrepo.getReferenceById(showid);
		booked.setShows(show);
		
		booked.setTotalamount(totalamount);
		
		Bookings bookedres=bookingrepo.save(booked);
		
		
		
		List<Booking_Seats> bookingseats=new ArrayList<>();
		for(int i=0;i<bookingreq.getShowSeatIds().size();i++) {
			Booking_Seats bookseat=new Booking_Seats();
			bookseat.setBooking(bookedres);
			Show_Seats ss=shoseatrepo.findById(bookingreq.getShowSeatIds().get(i)).get();
			bookseat.setShow_Seat(ss);
			bookingseats.add(bookseat);
		}
		
		bookingseatsrepo.saveAll(bookingseats);
		
		List<BookingResponse> bookingdetails=bookingseatsrepo.getBookingDetails(bookedres.getBooking_id());
	//	List<BookingResponse> bookingdetails=bookingseatsrepo.getBookingDetails(1l);
			

		
		List<BookingSeatsDetailsDto> bookedseats=new ArrayList<>();
		for(int i=0;i<bookingdetails.size();i++) {
			BookingSeatsDetailsDto b=new BookingSeatsDetailsDto(bookingdetails.get(i).rowAlphabit(), bookingdetails.get(i).seatNumber(),bookingdetails.get(i).category());
			bookedseats.add(b);
		}
		
		
		ActuallBookingResponse actuallres=new ActuallBookingResponse(new SucessResponse("true","Booked sucessfully"), bookingdetails.get(0).totalAmount(), bookingdetails.get(0).status(),bookingdetails.get(0).theaterName(),bookingdetails.get(0).location(),bookingdetails.get(0).screenId(),bookingdetails.get(0).screenName(),bookingdetails.get(0).moviename(),bookingdetails.get(0).url() ,  bookedseats);
		
		
		return ResponseEntity.status(201).body(actuallres);
		
	}
	
	
	
	@Transactional
	public ResponseEntity<List<ActuallBookingResponse>> bookingHistory(Long userid){
		
		Optional<List<Long>> bookingids=bookingseatsrepo.getBookingIds(userid); 
		
		List<ActuallBookingResponse> res=new ArrayList<>();
		
		if(bookingids.isPresent()) {
			for(int k=0;k<bookingids.get().size();k++) {
				
				List<BookingResponse> bookingdetails=bookingseatsrepo.getBookingDetails(bookingids.get().get(k));
				
				
				List<BookingSeatsDetailsDto> bookedseats=new ArrayList<>();
				for(int i=0;i<bookingdetails.size();i++) {
					BookingSeatsDetailsDto b=new BookingSeatsDetailsDto(bookingdetails.get(i).rowAlphabit(), bookingdetails.get(i).seatNumber(),bookingdetails.get(i).category());
					bookedseats.add(b);
				}
				ActuallBookingResponse actuallres=new ActuallBookingResponse(new SucessResponse("true","Booked sucessfully"), bookingdetails.get(0).totalAmount(), bookingdetails.get(0).status(),bookingdetails.get(0).theaterName(),bookingdetails.get(0).location(),bookingdetails.get(0).screenId(),bookingdetails.get(0).screenName(),bookingdetails.get(0).moviename(),bookingdetails.get(0).url() ,  bookedseats);
				res.add(actuallres);
				
			}
			
		}
	
		
		
		
		
		return ResponseEntity.status(200).body(res);
	}
	
	
}
