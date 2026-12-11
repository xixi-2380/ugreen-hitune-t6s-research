package com.aliyun.alink.linksdk.alcs.lpbs.utils;

import java.security.SecureRandom;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class RandomUtils {
    private static final String RANDOM_BYTE = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    protected static SecureRandom sRandom = new SecureRandom();

    public static int getNextInt() {
        return sRandom.nextInt();
    }

    public static String getRandomString(int i3) {
        StringBuilder sb2 = new StringBuilder(i3);
        for (int i10 = 0; i10 < i3; i10++) {
            sb2.append(RANDOM_BYTE.charAt(sRandom.nextInt(62)));
        }
        return sb2.toString();
    }
}
