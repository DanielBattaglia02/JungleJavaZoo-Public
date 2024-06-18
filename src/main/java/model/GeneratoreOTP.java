package model;

import java.security.SecureRandom;

public class GeneratoreOTP
{
    private static final String cifre = "0123456789";
    private static final int lunghezza = 6;

    public static String generaOTP()
    {
        SecureRandom random = new SecureRandom();
        StringBuilder otp = new StringBuilder();

        for (int i = 0; i < lunghezza; i++)
        {
            int index = random.nextInt(cifre.length());
            otp.append(cifre.charAt(index));
        }

        return otp.toString();
    }
}