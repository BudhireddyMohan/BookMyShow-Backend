package com.bookMyShow.security;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.bookMyShow.entites.Users;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtSecurity {




	String seceratekey="mohanmohanmohanmohan123456789012";
	SecretKey key=Keys.hmacShaKeyFor(seceratekey.getBytes());

	public String generateJwt(Users user) {


		String jwttoken=Jwts.builder()
				  .subject(String.valueOf(user.getUser_id()))
		            .claim("email", user.getEmail())
				.claim("role", user.getRole().name()).
				signWith(key).compact();

		return jwttoken;
	}



	public Claims validatetoken(String token) {

		return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();


	}

}
