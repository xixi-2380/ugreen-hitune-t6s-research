package com.realsil.sdk.bbpro.utils;

import F6.b;
import com.th3rdwave.safeareacontext.g;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class NativeUtils {
    public static int generateRandomNumber(int i3) {
        Random random = new Random();
        if (i3 <= 0) {
            i3 = 256;
        }
        return random.nextInt(i3);
    }

    public static void logDump(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        Locale locale = Locale.US;
        b.i("<< >> (" + bArr.length + ") " + g.d(bArr));
    }
}
