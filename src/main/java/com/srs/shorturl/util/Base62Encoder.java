package com.srs.shorturl.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Base62Encoder {
    Logger logger = LoggerFactory.getLogger(Base62Encoder.class);
    private static final String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static String encode(long number) {
        StringBuilder sb = new StringBuilder();
        while (number > 0) {
            int remainder = (int) (number % 62);
            sb.append(BASE62.charAt(remainder));
            number /= 62;
        }
        return sb.reverse().toString();
    }

}
