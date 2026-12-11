package se;

import java.io.ByteArrayOutputStream;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import org.bouncycastle.util.encoders.DecoderException;
import org.bouncycastle.util.encoders.EncoderException;
import org.bouncycastle.util.h;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f37708a = new z(17);

    public static byte[] a(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            f37708a.S(str, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            throw new DecoderException("exception decoding Hex string: " + e10.getMessage(), e10);
        }
    }

    public static byte[] b(int i3, String str) {
        try {
            return f37708a.T(1, i3, str);
        } catch (Exception e10) {
            throw new DecoderException("exception decoding Hex string: " + e10.getMessage(), e10);
        }
    }

    public static byte[] c(String str) {
        try {
            return f37708a.T(0, str.length(), str);
        } catch (Exception e10) {
            throw new DecoderException("exception decoding Hex string: " + e10.getMessage(), e10);
        }
    }

    public static byte[] d(byte[] bArr, int i3, int i10) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            z zVar = f37708a;
            zVar.getClass();
            if (i10 >= 0) {
                byte[] bArr2 = new byte[72];
                while (i10 > 0) {
                    int iMin = Math.min(36, i10);
                    int i11 = i3 + iMin;
                    int i12 = 0;
                    while (i3 < i11) {
                        int i13 = i3 + 1;
                        byte b10 = bArr[i3];
                        int i14 = i12 + 1;
                        byte[] bArr3 = (byte[]) zVar.f34331b;
                        bArr2[i12] = bArr3[(b10 & 255) >>> 4];
                        i12 += 2;
                        bArr2[i14] = bArr3[b10 & 15];
                        i3 = i13;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i12);
                    i10 -= iMin;
                    i3 = i11;
                }
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            throw new EncoderException("exception encoding Hex string: " + e10.getMessage(), e10);
        }
    }

    public static String e(byte[] bArr, int i3, int i10) {
        return h.a(d(bArr, i3, i10));
    }
}
