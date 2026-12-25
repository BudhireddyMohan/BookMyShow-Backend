
package com.bookMyShow.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bookMyShow.DTOs.RequirededDTOs.PriceCalDto;
import com.bookMyShow.entites.Bookings;

public interface BookingRepository extends JpaRepository<Bookings, Long> {

   
    @Modifying
    @Query(value = """
        UPDATE show_seats
        SET status = 'HELD',
            locked_by = :userId,
            lock_expires_at = DATE_ADD(CURRENT_TIMESTAMP, INTERVAL 5 MINUTE)
        WHERE show_seat_id = :showSeatId
        AND (
            status = 'AVAILABLE'
            OR (status = 'HELD' AND lock_expires_at < CURRENT_TIMESTAMP)
        )
        """, nativeQuery = true)
    int setLock(
        @Param("showSeatId") Long showSeatId,
        @Param("userId") Long userId
    );


    
    @Query("""
    	    SELECT new com.bookMyShow.DTOs.RequirededDTOs.PriceCalDto(
    	        ss.show_seat_id,
    	        sh.price,
    	        se.category
    	    )
    	    FROM Show_Seats ss
    	    JOIN ss.show_id sh
    	    JOIN ss.seat_id se
    	    WHERE ss.show_seat_id = :showSeatId
    	    """)
    	PriceCalDto pricecal(@Param("showSeatId") Long showSeatId);

   
    @Modifying
    @Query(value = """
        UPDATE show_seats
        SET status = 'BOOKED',
            locked_by = NULL,
            lock_expires_at = NULL
        WHERE show_seat_id = :showSeatId
        AND status = 'HELD'
        AND locked_by = :userId
        AND lock_expires_at > CURRENT_TIMESTAMP
        """, nativeQuery = true)
    int ReleaseLock(
        @Param("showSeatId") Long showSeatId,
        @Param("userId") Long userId
    );

}
