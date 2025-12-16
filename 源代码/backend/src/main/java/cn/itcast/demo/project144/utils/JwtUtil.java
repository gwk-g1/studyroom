package cn.itcast.demo.project144.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

public class JwtUtil {
    //生成令牌
    public static String createToken(String username){
        String token = Jwts.builder().signWith(SignatureAlgorithm.HS256, "kunpeng")
                .claim("username", username).compact();
        return token;
    }
    //校验令牌
    public static String verifyToken(String token){
        try{
            Jws<Claims> claimsJws = Jwts.parser().setSigningKey("kunpeng").parseClaimsJws(token);
            Claims claims=claimsJws.getBody();
            Object username = claims.get("username");
            return username.toString();
        }catch (Exception e){
            return null;
        }
    }

//    public static void main(String[] args) {
////        String token = createToken("admin");
//        //eyJhbGciOiJIUzI1NiJ9.eyJ1c2VybmFtZSI6ImFkbWluIn0.-kCLX9q8a8W-9Zu95pwJOp2efkZxZMsdaZwwbvUd9yI
//        String s = verifyToken("eyJhbGciOiJIUzI1NiJ9.eyJ1c2VybmFtZSI6ImFkbWluIn0.-kCLX9q8a8W-9Zu95pwJOp2efkZxZMsdaZwwbvUd9yI");
//        System.out.println(s);
////        System.out.println(token);
//    }

}

