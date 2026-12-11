package Kd;

import Dd.k;
import java.util.Hashtable;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f3138a;

    static {
        Hashtable hashtable = new Hashtable();
        f3138a = hashtable;
        hashtable.put(MessageDigestAlgorithms.SHA_1, 128);
        hashtable.put(MessageDigestAlgorithms.SHA_224, 192);
        hashtable.put(MessageDigestAlgorithms.SHA_256, 256);
        hashtable.put(MessageDigestAlgorithms.SHA_384, 256);
        hashtable.put(MessageDigestAlgorithms.SHA_512, 256);
        hashtable.put("SHA-512/224", 192);
        hashtable.put("SHA-512/256", 256);
    }

    public static byte[] a(k kVar, byte[] bArr, int i3) {
        int i10 = (i3 + 7) / 8;
        byte[] bArr2 = new byte[i10];
        kVar.getClass();
        int i11 = i10 / 64;
        byte[] bArr3 = new byte[64];
        int i12 = 1;
        int i13 = 0;
        for (int i14 = 0; i14 <= i11; i14++) {
            kVar.a((byte) i12);
            kVar.a((byte) (i3 >> 24));
            kVar.a((byte) (i3 >> 16));
            kVar.a((byte) (i3 >> 8));
            kVar.a((byte) i3);
            kVar.update(bArr, 0, bArr.length);
            kVar.d(0, bArr3);
            int i15 = i14 * 64;
            int i16 = i10 - i15;
            if (i16 > 64) {
                i16 = 64;
            }
            System.arraycopy(bArr3, 0, bArr2, i15, i16);
            i12++;
        }
        int i17 = i3 % 8;
        if (i17 != 0) {
            int i18 = 8 - i17;
            int i19 = 0;
            while (i13 != i10) {
                int i20 = bArr2[i13] & 255;
                bArr2[i13] = (byte) ((i19 << (8 - i18)) | (i20 >>> i18));
                i13++;
                i19 = i20;
            }
        }
        return bArr2;
    }
}
