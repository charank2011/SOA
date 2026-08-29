package com.example.klu;
import java.security.Key;
import java.util.Date;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JWTUtility {
	 private static final String SECRET="myKey4891ufsfbjvbjhjb88888888888888888888";
       private static final Key KEY=Keys.hmacShaKeyFor(SECRET.getBytes());
       public static String generateToken(String username) {
                    return Jwts.builder()
                           .subject(username)
                           .issuedAt(new Date())
                           .expiration(
                            new Date(System.currentTimeMillis()
                            +1000*60*30))
                            .signWith(KEY)
                            .compact();
}
       public static boolean validateToken(String token) {
    	   try {
    		   Jwts.parser()
    		   .verifyWith((javax.crypto.SecretKey)KEY)
    		   .build()
    		   .parseSignedClaims(token);
    		   return true;
    		   	   
    	   }catch(Exception e) {
    		   return false;
    		   
    	   }
    	   
       }
}