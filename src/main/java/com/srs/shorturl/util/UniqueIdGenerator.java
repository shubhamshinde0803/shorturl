package com.srs.shorturl.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class UniqueIdGenerator {

    public static long generateNumericId(String url){
        try{
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(url.getBytes(StandardCharsets.UTF_8));

            long numericId = 0;
            for(int i=0; i<8;i++){
                numericId = (numericId << 8) | (hashBytes[i] & 0xFF);
            }
            return Math.abs(numericId);
        }catch (NoSuchAlgorithmException e){
            throw new RuntimeException("SHA-256 algorithm not found", e);
        }
    }
}
