package com.tpe.security;

import com.tpe.domain.User;
import io.jsonwebtoken.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtils {
    //token : header + payload(userla ilgili bilgiler)+signature
    private long expirationTime=86400000;//1000*60*60*24
    private String secretKey="techpro";
    //1-JWT token Generate : icine username koyacagız
    public String generateToken(Authentication authentication){
        UserDetailsImpl userDetails=(UserDetailsImpl) authentication.getPrincipal();

        //token olusturalım. icine login olan userin username koyalım
        return Jwts.builder().
                setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())//26.04.2025 22.56
                .setExpiration(new Date(new Date().getTime()+expirationTime))//27.04.2025 22.5
                .signWith(SignatureAlgorithm.HS512,secretKey)
                .compact();
    }
    //2-JWT token validate
    public boolean validateToken(String token){
        try{
            Jwts.parser()//ayrıştırıcı
                    .setSigningKey(secretKey)
                    .parseClaimsJws(token);//anahtar uyumlu ise ,JWT token geçerli
            return true;
        }catch (SignatureException e){
            e.printStackTrace();
        } catch (ExpiredJwtException e) {
            e.printStackTrace();
        }catch (UnsupportedJwtException e){
            e.printStackTrace();
        }catch (MalformedJwtException e){
            e.printStackTrace();
        }
        catch (IllegalArgumentException e){
            e.printStackTrace();
        }
        return false;
    }
    //3-JWT token'dan username'i alma
    public String getUsernameFromToken(String token){
        return Jwts.parser().setSigningKey(secretKey)
                .parseClaimsJwt(token)
                .getBody()
                .getSubject();//username;

    }
}
