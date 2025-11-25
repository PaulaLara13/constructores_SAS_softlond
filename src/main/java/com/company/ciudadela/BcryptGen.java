package com.company.ciudadela;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BcryptGen {
  public static void main(String[] args) {
    var enc = new BCryptPasswordEncoder(10);
    System.out.println("admin    -> " + enc.encode("admin"));
    System.out.println("employer -> " + enc.encode("employer"));
    System.out.println("client   -> " + enc.encode("client"));
  }
}
