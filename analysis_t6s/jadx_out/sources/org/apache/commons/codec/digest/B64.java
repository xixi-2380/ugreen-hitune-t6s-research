package org.apache.commons.codec.digest;

import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class B64 {
    static final String B64T = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    public static void b64from24bit(byte b10, byte b11, byte b12, int i3, StringBuilder sb2) {
        int i10 = ((b10 << 16) & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND) | ((b11 << 8) & 65535) | (b12 & 255);
        while (true) {
            int i11 = i3 - 1;
            if (i3 <= 0) {
                return;
            }
            sb2.append(B64T.charAt(i10 & 63));
            i10 >>= 6;
            i3 = i11;
        }
    }

    public static String getRandomSalt(int i3) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 1; i10 <= i3; i10++) {
            sb2.append(B64T.charAt(new Random().nextInt(64)));
        }
        return sb2.toString();
    }
}
