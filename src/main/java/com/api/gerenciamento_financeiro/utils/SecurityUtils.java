package com.api.gerenciamento_financeiro.utils;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class SecurityUtils {
    private SecurityUtils(){
        throw new UnsupportedOperationException("A classe 'SecurityUtils' não pode ser instanciada");
    }

    public static String toSha256(String target) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest hash = MessageDigest.getInstance("SHA-256");
        byte[] digested = hash.digest(target.getBytes(StandardCharsets.UTF_8));
        return HexFormat.of().formatHex(digested);
    }
}
