package com.bookMyShow.config;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.bookMyShow.Repository.UserRepository;
import com.bookMyShow.entites.Users;



@Component
public class CustomUserDetailsServices implements UserDetailsService{


	 private final UserRepository userrepo;

	    public CustomUserDetailsServices(UserRepository userrepo) {
	        this.userrepo = userrepo;
	    }


	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {


		Users user= userrepo.findByEmail(email).orElseThrow(()->
		new UsernameNotFoundException("usernot founded")
				);

		return org.springframework.security.core.userdetails.User
				.withUsername(String.valueOf(user.getUser_id()))

				.password(user.getPassword())
				.roles(user.getRole().name())
				.build();


	}

}
