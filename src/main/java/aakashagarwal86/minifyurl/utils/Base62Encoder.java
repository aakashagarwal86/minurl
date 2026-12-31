package aakashagarwal86.minifyurl.utils;

import org.springframework.stereotype.Component;

@Component
public class Base62Encoder {
    private static final String CHARS =
            "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    public String toBase62(int num) {
        if (num <= 0) return "0";
        StringBuilder out = new StringBuilder();
        while (num > 0) {
            out.append(CHARS.charAt(num % 62));
            num /= 62;
        }
        return out.reverse().toString();
    }

    public long fromBase62(String code) {
        long val = 0;
        for (char ch : code.toCharArray()) {
            int idx = CHARS.indexOf(ch);
            if (idx < 0) throw new IllegalArgumentException("Bad char: " + ch);
            val = Math.addExact(Math.multiplyExact(val, 62), idx);
        }
        return val;
    }
}
