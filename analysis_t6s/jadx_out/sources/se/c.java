package se;

import com.jieli.lib.gif.GifError;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final short[] f37709a = new short[128];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f37710b;

    static {
        byte[] bArr = new byte[112];
        f37710b = bArr;
        byte[] bArr2 = new byte[128];
        a(0, (byte) 1, bArr2, 15);
        a(16, (byte) 2, bArr2, 31);
        a(32, (byte) 3, bArr2, 63);
        a(64, (byte) 0, bArr2, 65);
        a(66, (byte) 4, bArr2, 95);
        a(96, (byte) 5, bArr2, 96);
        a(97, (byte) 6, bArr2, GifError.ERR_D_DATA_TOO_BIG);
        a(GifError.ERR_D_NOT_ENOUGH_MEM, (byte) 7, bArr2, GifError.ERR_D_NOT_ENOUGH_MEM);
        a(110, (byte) 6, bArr2, 111);
        a(112, (byte) 8, bArr2, 112);
        a(113, (byte) 9, bArr2, 115);
        a(116, (byte) 10, bArr2, 116);
        a(117, (byte) 0, bArr2, 127);
        a(0, (byte) -2, bArr, bArr.length - 1);
        a(8, (byte) -1, bArr, 11);
        a(24, (byte) 0, bArr, 27);
        a(40, (byte) 16, bArr, 43);
        a(58, (byte) 0, bArr, 59);
        a(72, (byte) 0, bArr, 73);
        a(89, (byte) 16, bArr, 91);
        a(104, (byte) 16, bArr, 104);
        byte[] bArr3 = {0, 0, 0, 0, 31, 15, 15, 15, 7, 7, 7};
        byte[] bArr4 = {-2, -2, -2, -2, 0, 48, 16, 64, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 32, Mmi.AU_MMI_AUDIO_EQ_NEXT};
        for (int i3 = 0; i3 < 128; i3++) {
            byte b10 = bArr2[i3];
            f37709a[i3] = (short) (bArr4[b10] | ((bArr3[b10] & i3) << 8));
        }
    }

    public static void a(int i3, byte b10, byte[] bArr, int i10) {
        while (i3 <= i10) {
            bArr[i3] = b10;
            i3++;
        }
    }
}
