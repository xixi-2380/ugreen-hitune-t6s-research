package org.apache.commons.codec.net;

import org.apache.commons.codec.DecoderException;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class Utils {
    private static final int RADIX = 16;

    public static int digit16(byte b10) throws DecoderException {
        int iDigit = Character.digit((char) b10, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new DecoderException(B.b(b10, "Invalid URL encoding: not a valid digit (radix 16): "));
    }

    public static char hexDigit(int i3) {
        return Character.toUpperCase(Character.forDigit(i3 & 15, 16));
    }
}
