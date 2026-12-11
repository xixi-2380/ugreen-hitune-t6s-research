package Q2;

import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f4159b = {-1, -40, -1};
    public static final int c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f4160d = {Mmi.AU_MMI_AUDIO_DUAL_EFFECT_SWITCH, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 78, 71, 13, 10, BinaryMemcacheOpcodes.PREPENDQ, 10};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f4161e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f4162f = p078fc.b.o("GIF87a");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f4163g = p078fc.b.o("GIF89a");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f4164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f4165i;
    public static final byte[] j;
    public static final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte[] f4166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final byte[][] f4167m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final byte[] f4168n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f4169o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f4170p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final byte[] f4171q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f4172r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f4173s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4174a;

    static {
        byte[] bArrO = p078fc.b.o("BM");
        f4164h = bArrO;
        f4165i = bArrO.length;
        j = new byte[]{0, 0, 1, 0};
        k = 4;
        f4166l = p078fc.b.o("ftyp");
        f4167m = new byte[][]{p078fc.b.o("heic"), p078fc.b.o("heix"), p078fc.b.o("hevc"), p078fc.b.o("hevx"), p078fc.b.o("mif1"), p078fc.b.o("msf1")};
        f4168n = new byte[]{73, 73, 42, 0};
        f4169o = new byte[]{77, 77, 0, 42};
        f4170p = 4;
        f4171q = new byte[]{3, 0, 8, 0};
        f4172r = p078fc.b.o("ftyp");
        f4173s = p078fc.b.o("avif");
    }

    public a() {
        Integer num;
        Integer[] numArr = {21, 20, Integer.valueOf(c), Integer.valueOf(f4161e), 6, Integer.valueOf(f4165i), Integer.valueOf(k), 12, 4, 12};
        if (numArr.length == 0) {
            num = null;
        } else {
            Integer num2 = numArr[0];
            int i3 = 1;
            int length = numArr.length - 1;
            if (1 <= length) {
                while (true) {
                    Integer num3 = numArr[i3];
                    num2 = num2.compareTo(num3) < 0 ? num3 : num2;
                    if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            num = num2;
        }
        if (num == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f4174a = num.intValue();
    }
}
