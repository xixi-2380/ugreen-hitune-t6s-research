package P6;

import F6.b;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.th3rdwave.safeareacontext.g;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends BufferedInputStream {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f4070L = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f4071A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f4072B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f4073C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f4074D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public byte[] f4075E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public String f4076F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f4077G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f4078H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f4079I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f4080J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final /* synthetic */ int f4081K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4083b;
    public final byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f4084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f4085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f4088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4089i;
    public byte j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f4090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4091m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4092n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4093o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4094p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f4095q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4096r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4097s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final byte[] f4098t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte[] f4099u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4100v;
    public int w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4101y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4102z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(InputStream inputStream, long j, int i3, boolean z10, int i10) throws IOException {
        super(new BufferedInputStream(inputStream));
        this.f4081K = i10;
        this.f4082a = true;
        boolean z11 = p000a.a.f6898b;
        this.f4083b = z11;
        this.f4085e = new HashMap();
        this.f4089i = 0;
        this.f4092n = 0;
        this.f4095q = "";
        this.x = 1;
        this.f4101y = 1;
        this.f4102z = 254;
        this.f4071A = 0;
        this.f4072B = 1;
        this.f4073C = 0;
        this.f4074D = 0;
        this.f4076F = "";
        this.f4077G = 0;
        this.f4082a = p000a.a.f6897a;
        this.f4100v = 20;
        byte[] bArr = new byte[512];
        this.c = bArr;
        byte[] bArr2 = new byte[12];
        this.f4088h = bArr2;
        this.f4098t = new byte[12];
        this.w = 0;
        this.f4079I = z10;
        if (markSupported()) {
            mark(0);
            read(bArr, 0, 512);
            m();
            ArrayList arrayList = this.f4084d;
            if (arrayList == null || arrayList.isEmpty()) {
                b.j("reset to begin", z11);
                reset();
            }
            int iAvailable = available();
            b.j(String.format(Locale.US, "isNeedReadDfuHeader=%b, available=%d, imageHeaderOffset=%d, icType=0x%02X", Boolean.valueOf(i3 > 0), Integer.valueOf(iAvailable), Integer.valueOf(i3), Byte.valueOf(this.j)), z11);
            if (i3 <= 0 || iAvailable < i3 + 12) {
                read(bArr2, 0, 12);
                byte[] bArr3 = new byte[r()];
                this.f4098t = bArr3;
                System.arraycopy(bArr2, 0, bArr3, 0, 12);
                n();
            } else {
                mark(0);
                try {
                    skip(i3);
                } catch (IOException unused) {
                    b.l("skip error", this.f4082a);
                }
                byte[] bArr4 = new byte[r()];
                this.f4098t = bArr4;
                read(bArr4, 0, r());
                l();
                reset();
                read(bArr2, 0, 12);
            }
        } else {
            read(bArr2, 0, 12);
            if (bArr2[0] == 1 && bArr2[1] == 0 && bArr2[2] == 2) {
                System.arraycopy(bArr2, 0, bArr, 0, 12);
                read(bArr, 12, 500);
                m();
                read(bArr2, 0, 12);
            }
            int iAvailable2 = available();
            b.j(String.format(Locale.US, "isNeedReadDfuHeader=%b, available=%d, imageHeaderOffset=%d,icType=0x%02X", Boolean.valueOf(i3 > 0), Integer.valueOf(iAvailable2), Integer.valueOf(i3), Byte.valueOf(this.j)), z11);
            if (i3 <= 0 || iAvailable2 < i3 + 12) {
                byte[] bArr5 = new byte[r()];
                this.f4098t = bArr5;
                System.arraycopy(bArr2, 0, bArr5, 0, 12);
                n();
            } else {
                byte[] bArr6 = new byte[i3];
                System.arraycopy(bArr2, 0, bArr6, 0, 12);
                read(bArr6, 12, i3 - 12);
                byte[] bArr7 = new byte[r()];
                this.f4098t = bArr7;
                read(bArr7, 0, r());
                l();
            }
        }
        if (j <= 0 || this.f4092n >= 3) {
            return;
        }
        this.f4092n = 3;
        ArrayList arrayList2 = this.f4084d;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            this.f4091m = (int) (j - 12);
        } else {
            this.f4091m = (int) (j - 524);
        }
    }

    public final void B() {
        int i3;
        int i10;
        int i11;
        boolean z10 = this.f4082a;
        try {
            if (this.f4073C == 1) {
                i3 = this.f4074D;
            } else {
                byte b10 = this.j;
                i3 = (b10 == 11 || b10 == 17 || b10 == 19) ? DfuException.ERROR_READ_PATCH_INFO_ERROR : 372;
            }
            int i12 = i3 - 12;
            int i13 = i3 + 20;
            if (this.k == 10148) {
                i10 = 1014;
                i11 = 1016;
            } else {
                i10 = 0;
                i11 = 0;
            }
            int iMax = Math.max(i13, i11);
            b.j(String.format("buf1=%d, vpIdBuf=%d, bufferSize=%d", Integer.valueOf(i13), Integer.valueOf(i11), Integer.valueOf(iMax)), z10);
            byte[] bArr = new byte[iMax];
            boolean z11 = this.f4083b;
            if (i13 <= i11) {
                int i14 = read(bArr, 0, i13);
                b.j(String.format("readOffset=%d, buffer1=%s", Integer.valueOf(i14), g.d(bArr)), z10);
                if (i14 > 0) {
                    byte[] bArr2 = new byte[32];
                    this.f4099u = bArr2;
                    System.arraycopy(bArr, i12, bArr2, 0, 32);
                    b.j("sha256=" + g.d(this.f4099u), z11);
                }
                int i15 = read(bArr, i13, iMax - i13);
                b.j(String.format("readOffset=%d, buffer1=%s", Integer.valueOf(i15), g.d(bArr)), z10);
                if (i15 > 0) {
                    byte[] bArr3 = new byte[2];
                    System.arraycopy(bArr, i10, bArr3, 0, 2);
                    short sN0 = com.facebook.imagepipeline.nativecode.b.n0(0, bArr3);
                    this.f4078H = sN0;
                    b.j(String.format("customizeId=%04X", Integer.valueOf(sN0)), z11);
                    return;
                }
                return;
            }
            if (i11 > 0) {
                int i16 = read(bArr, 0, i11);
                b.i(String.format("readOffset=%d, buffer1=%s", Integer.valueOf(i16), g.d(bArr)));
                if (i16 > 0) {
                    byte[] bArr4 = new byte[2];
                    System.arraycopy(bArr, i10, bArr4, 0, 2);
                    short sN1 = com.facebook.imagepipeline.nativecode.b.n0(0, bArr4);
                    this.f4078H = sN1;
                    b.j(String.format("customizeId=%04X", Integer.valueOf(sN1)), z11);
                }
            }
            int i17 = read(bArr, i11, iMax - i11);
            b.i(String.format("readOffset=%d, buffer1=%s", Integer.valueOf(i17), g.d(bArr)));
            if (i17 > 0) {
                byte[] bArr5 = new byte[32];
                this.f4099u = bArr5;
                System.arraycopy(bArr, i12, bArr5, 0, 32);
                b.j("sha256=" + g.d(this.f4099u), z11);
            }
        } catch (Exception e10) {
            b.k(e10.toString());
        }
    }

    public final int C(byte[] bArr, int i3) throws IOException {
        int i10 = read(bArr, 0, i3);
        if (i10 > 0) {
            this.w += i10;
        }
        return i10;
    }

    public int F() {
        int i3;
        int i10;
        switch (this.f4081K) {
            case 2:
                i3 = this.f4091m * 4;
                i10 = this.w;
                break;
            default:
                i3 = this.f4091m;
                i10 = this.w;
                break;
        }
        return i3 - i10;
    }

    public final void a(ByteBuffer byteBuffer) {
        switch (this.f4081K) {
            case 0:
                int i3 = this.f4089i;
                boolean z10 = this.f4082a;
                if (i3 != 0) {
                    if (c(256)) {
                        byteBuffer.get(2);
                    } else {
                        this.j = byteBuffer.get(2);
                    }
                    byteBuffer.get();
                    if (!c(18)) {
                        this.k = 65535 & byteBuffer.getShort(6);
                    }
                    byteBuffer.getShort();
                    byteBuffer.getShort();
                    byteBuffer.getInt();
                    if (z10) {
                        if (!c(18)) {
                            b.d(String.format(Locale.US, "binHeader: icType=0x%02X", Byte.valueOf(this.j)));
                        } else {
                            b.d(String.format(Locale.US, "binHeader: icType=0x%02XimageId=0x%04X", Byte.valueOf(this.j), Integer.valueOf(this.k)));
                        }
                    }
                } else {
                    this.j = byteBuffer.get();
                    byteBuffer.get();
                    this.k = byteBuffer.getShort() & 65535;
                    this.f4090l = byteBuffer.getShort() & 65535;
                    byteBuffer.getShort();
                    if (this.f4092n <= 0) {
                        this.f4091m = byteBuffer.getInt();
                    }
                    if (z10) {
                        b.d(String.format(Locale.US, "binHeader: icType=0x%02X, imageId=0x%04X, imageVersion=0x%08X, imageSize(exclude image header)=0x%08X(%d)", Byte.valueOf(this.j), Integer.valueOf(this.k), Long.valueOf(this.f4090l), Integer.valueOf(this.f4091m), Integer.valueOf(this.f4091m)));
                    }
                }
                break;
            case 1:
                int i10 = this.f4089i;
                boolean z11 = this.f4082a;
                if (i10 != 0) {
                    this.j = byteBuffer.get();
                    byteBuffer.get();
                    if (c(18)) {
                        byteBuffer.getShort();
                    } else {
                        this.k = byteBuffer.getShort() & 65535;
                    }
                    byteBuffer.getShort();
                    byteBuffer.getShort();
                    byteBuffer.getInt();
                    if (z11) {
                        b.d(String.format(Locale.US, "binHeader: icType=0x%02X", Byte.valueOf(this.j)));
                    }
                } else {
                    this.j = byteBuffer.get();
                    byteBuffer.get();
                    this.k = byteBuffer.getShort() & 65535;
                    this.f4090l = byteBuffer.getShort() & 65535;
                    byteBuffer.getShort();
                    if (this.f4092n <= 0) {
                        this.f4091m = byteBuffer.getInt();
                    }
                    if (z11) {
                        b.d(String.format(Locale.US, "binHeader: icType=0x%02X, imageId=0x%04X, imageVersion=0x%08X,  imageSize(exclude image header)=0x%08X(%d)", Byte.valueOf(this.j), Integer.valueOf(this.k), Long.valueOf(this.f4090l), Integer.valueOf(this.f4091m), Integer.valueOf(this.f4091m)));
                    }
                }
                break;
            case 2:
                this.j = (byte) 3;
                int i11 = this.f4089i;
                byte[] bArr = this.f4088h;
                if (i11 != 0) {
                    byteBuffer.getShort();
                    if (c(18)) {
                        byteBuffer.getShort();
                    } else {
                        this.k = byteBuffer.getShort() & 65535;
                    }
                    byteBuffer.getShort();
                    byteBuffer.getShort();
                    byteBuffer.getShort();
                    byte b10 = bArr[10];
                    byte b11 = bArr[11];
                } else {
                    this.f4096r = byteBuffer.getShort() & 65535;
                    this.k = byteBuffer.getShort() & 65535;
                    this.f4090l = byteBuffer.getShort() & 65535;
                    byteBuffer.getShort();
                    this.f4091m = byteBuffer.getShort() & 65535;
                    byte b12 = bArr[10];
                    byte b13 = bArr[11];
                    if (this.f4082a) {
                        b.i(String.format(Locale.US, "flashAddr=0x%04X, imageId=0x%04X, imageVersion=0x%08X(%d), imageSize=0x%04X(%d)", Integer.valueOf(this.f4096r), Integer.valueOf(this.k), Long.valueOf(this.f4090l), Long.valueOf(this.f4090l), Integer.valueOf(this.f4091m), Integer.valueOf(this.f4091m)));
                    }
                }
                break;
            case 3:
                this.j = byteBuffer.get();
                if (this.f4089i != 0) {
                    byteBuffer.get();
                    byteBuffer.getShort();
                    if (c(18)) {
                        byteBuffer.getShort();
                    } else {
                        this.k = byteBuffer.getShort() & 65535;
                    }
                    byteBuffer.getShort();
                    this.f4080J = byteBuffer.getInt();
                } else {
                    this.f4097s = byteBuffer.get();
                    byteBuffer.getShort();
                    this.k = byteBuffer.getShort() & 65535;
                    byteBuffer.getShort();
                    if (this.f4092n <= 0) {
                        this.f4091m = byteBuffer.getInt() + 1012;
                    }
                    b.i(String.format(Locale.US, "icType=0x%02X, secure_version=0x%02X,  imageId=0x%04X, imageVersion=0x%08X, imageSize=0x%08X(%d)", Byte.valueOf(this.j), Integer.valueOf(this.f4097s), Integer.valueOf(this.k), Long.valueOf(this.f4090l), Integer.valueOf(this.f4091m), Integer.valueOf(this.f4091m)));
                }
                break;
            case 4:
                byteBuffer.getShort();
                this.j = byteBuffer.get();
                this.f4097s = byteBuffer.get();
                byteBuffer.getShort();
                if (c(18)) {
                    byteBuffer.getShort();
                } else {
                    this.k = byteBuffer.getShort() & 65535;
                }
                this.f4080J = byteBuffer.getInt();
                b.i(String.format(Locale.US, "icType=0x%02X, secure_version=0x%02x,  imageId=0x%04x, imageVersion=0x%08X, imageSize=0x%08X(%d)", Byte.valueOf(this.j), Integer.valueOf(this.f4097s), Integer.valueOf(this.k), Long.valueOf(this.f4090l), Integer.valueOf(this.f4091m), Integer.valueOf(this.f4091m)));
                break;
            default:
                byteBuffer.getShort();
                this.j = byteBuffer.get();
                byteBuffer.get();
                byteBuffer.getShort();
                if (c(18)) {
                    byteBuffer.getShort();
                } else {
                    this.k = byteBuffer.getShort() & 65535;
                }
                int i12 = byteBuffer.getInt();
                this.f4080J = i12;
                if (i12 > 4096) {
                    this.f4079I = true;
                } else {
                    this.f4079I = false;
                }
                if (this.f4082a) {
                    b.d(String.format(Locale.US, "binHeader: icType=0x%02X, payloadLength=0x%04X,isMergeBandFile=%b", Byte.valueOf(this.j), Integer.valueOf(this.f4080J), Boolean.FALSE));
                }
                break;
        }
    }

    public final boolean c(int i3) {
        Boolean bool = (Boolean) this.f4085e.get(Integer.valueOf(i3));
        if (bool == null) {
            return false;
        }
        return Boolean.TRUE.equals(bool);
    }

    public final int d(boolean z10) {
        if (z10) {
            return (!w() || this.f4077G == 1) ? 4096 : 4121;
        }
        if (w() && this.f4077G == 1) {
            return LoadFileException.ERROR_NAND_FLASH_NOT_SUPPORTED;
        }
        return 4096;
    }

    public final void l() {
        if (this.f4083b) {
            b.i("dfuHeader=" + g.d(this.f4098t));
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f4098t, 0, 12);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        a(byteBufferWrap);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x025b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0294  */
    /* JADX WARN: Code duplicated, block: B:139:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:58:0x011a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:63:0x0147  */
    /* JADX WARN: Code duplicated, block: B:66:0x0153  */
    public final void m() {
        boolean zIsEmpty;
        boolean z10;
        Locale locale;
        byte[] bArr;
        int i3;
        int i10;
        boolean z11 = N6.a.f3752d;
        byte[] bArr2 = this.c;
        if (z11) {
            b.i(String.format("parseHeaders:(%d)%s", Integer.valueOf(bArr2.length), g.d(bArr2)));
        }
        ArrayList arrayList = new ArrayList();
        int length = bArr2.length;
        int i11 = 0;
        int i12 = 1;
        while (i11 < length) {
            short sN0 = com.facebook.imagepipeline.nativecode.b.n0(i11, bArr2);
            int i13 = i11 + 2;
            if (sN0 != 254 && sN0 != 256 && sN0 != 1 && sN0 != 2 && sN0 != 3 && sN0 != 4) {
                switch (sN0) {
                    default:
                        switch (sN0) {
                            default:
                                switch (sN0) {
                                    default:
                                        switch (sN0) {
                                            default:
                                                int i14 = length - 1;
                                                int i15 = i13;
                                                while (true) {
                                                    if (i15 <= i14) {
                                                        if ((bArr2[i15] & 255) != 0) {
                                                            int i16 = i13;
                                                            while (true) {
                                                                if (i16 <= i14) {
                                                                    if ((bArr2[i16] & 255) != -1) {
                                                                        b.j(String.format("undefined mp type: 0x%04X", Integer.valueOf(sN0)), false);
                                                                    } else {
                                                                        i16++;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            i15++;
                                                        }
                                                    }
                                                    break;
                                                }
                                            case 80:
                                            case 81:
                                            case 82:
                                                i11 += 3;
                                                i3 = bArr2[i13] & 255;
                                                if (i3 != 0) {
                                                    i10 = i11 + i3;
                                                    if (i10 > length) {
                                                        b.j(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)), false);
                                                    } else if (sN0 != 1) {
                                                        if (sN0 == 2) {
                                                            if (i3 != 4) {
                                                                b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                                                            } else {
                                                                i12 |= 2;
                                                            }
                                                            break;
                                                        } else if (sN0 == 35) {
                                                            if (i3 != 8) {
                                                                b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                                                            } else {
                                                                i12 |= 2;
                                                            }
                                                            break;
                                                        } else if (sN0 == 3) {
                                                            i12 |= 4;
                                                        } else if (sN0 == 4) {
                                                            i12 |= 8;
                                                        }
                                                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, i11, i10);
                                                        N6.a aVar = new N6.a();
                                                        aVar.f3753a = sN0;
                                                        aVar.f3754b = i3;
                                                        aVar.c = bArrCopyOfRange;
                                                        N6.a.f3752d = p000a.a.f6898b;
                                                        arrayList.add(aVar);
                                                        i11 = i10;
                                                    } else if (i3 != 2) {
                                                        b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                                                    } else {
                                                        i12 |= 1;
                                                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr2, i11, i10);
                                                        N6.a aVar2 = new N6.a();
                                                        aVar2.f3753a = sN0;
                                                        aVar2.f3754b = i3;
                                                        aVar2.c = bArrCopyOfRange2;
                                                        N6.a.f3752d = p000a.a.f6898b;
                                                        arrayList.add(aVar2);
                                                        i11 = i10;
                                                    }
                                                    break;
                                                }
                                                break;
                                        }
                                    case 32:
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                    case 38:
                                    case 39:
                                        i11 += 3;
                                        i3 = bArr2[i13] & 255;
                                        if (i3 != 0) {
                                            i10 = i11 + i3;
                                            if (i10 > length) {
                                                b.j(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)), false);
                                            } else if (sN0 != 1) {
                                                if (sN0 == 2) {
                                                    if (i3 != 4) {
                                                        b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                                                    } else {
                                                        i12 |= 2;
                                                    }
                                                    break;
                                                } else if (sN0 == 35) {
                                                    if (i3 != 8) {
                                                        b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                                                    } else {
                                                        i12 |= 2;
                                                    }
                                                    break;
                                                } else if (sN0 == 3) {
                                                    i12 |= 4;
                                                } else if (sN0 == 4) {
                                                    i12 |= 8;
                                                }
                                                byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArr2, i11, i10);
                                                N6.a aVar3 = new N6.a();
                                                aVar3.f3753a = sN0;
                                                aVar3.f3754b = i3;
                                                aVar3.c = bArrCopyOfRange3;
                                                N6.a.f3752d = p000a.a.f6898b;
                                                arrayList.add(aVar3);
                                                i11 = i10;
                                            } else if (i3 != 2) {
                                                b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                                            } else {
                                                i12 |= 1;
                                                byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArr2, i11, i10);
                                                N6.a aVar4 = new N6.a();
                                                aVar4.f3753a = sN0;
                                                aVar4.f3754b = i3;
                                                aVar4.c = bArrCopyOfRange4;
                                                N6.a.f3752d = p000a.a.f6898b;
                                                arrayList.add(aVar4);
                                                i11 = i10;
                                            }
                                            break;
                                        }
                                        break;
                                }
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                                i11 += 3;
                                i3 = bArr2[i13] & 255;
                                if (i3 != 0) {
                                    i10 = i11 + i3;
                                    if (i10 > length) {
                                        b.j(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)), false);
                                    } else if (sN0 != 1) {
                                        if (sN0 == 2) {
                                            if (i3 != 4) {
                                                b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                                            } else {
                                                i12 |= 2;
                                            }
                                            break;
                                        } else if (sN0 == 35) {
                                            if (i3 != 8) {
                                                b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                                            } else {
                                                i12 |= 2;
                                            }
                                            break;
                                        } else if (sN0 == 3) {
                                            i12 |= 4;
                                        } else if (sN0 == 4) {
                                            i12 |= 8;
                                        }
                                        byte[] bArrCopyOfRange5 = Arrays.copyOfRange(bArr2, i11, i10);
                                        N6.a aVar5 = new N6.a();
                                        aVar5.f3753a = sN0;
                                        aVar5.f3754b = i3;
                                        aVar5.c = bArrCopyOfRange5;
                                        N6.a.f3752d = p000a.a.f6898b;
                                        arrayList.add(aVar5);
                                        i11 = i10;
                                    } else if (i3 != 2) {
                                        b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                                    } else {
                                        i12 |= 1;
                                        byte[] bArrCopyOfRange6 = Arrays.copyOfRange(bArr2, i11, i10);
                                        N6.a aVar6 = new N6.a();
                                        aVar6.f3753a = sN0;
                                        aVar6.f3754b = i3;
                                        aVar6.c = bArrCopyOfRange6;
                                        N6.a.f3752d = p000a.a.f6898b;
                                        arrayList.add(aVar6);
                                        i11 = i10;
                                    }
                                    break;
                                }
                                break;
                        }
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        i11 += 3;
                        i3 = bArr2[i13] & 255;
                        if (i3 != 0) {
                            i10 = i11 + i3;
                            if (i10 > length) {
                                b.j(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)), false);
                            } else if (sN0 != 1) {
                                if (sN0 == 2) {
                                    if (i3 != 4) {
                                        b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                                    } else {
                                        i12 |= 2;
                                    }
                                    break;
                                } else if (sN0 == 35) {
                                    if (i3 != 8) {
                                        b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                                    } else {
                                        i12 |= 2;
                                    }
                                    break;
                                } else if (sN0 == 3) {
                                    i12 |= 4;
                                } else if (sN0 == 4) {
                                    i12 |= 8;
                                }
                                byte[] bArrCopyOfRange7 = Arrays.copyOfRange(bArr2, i11, i10);
                                N6.a aVar7 = new N6.a();
                                aVar7.f3753a = sN0;
                                aVar7.f3754b = i3;
                                aVar7.c = bArrCopyOfRange7;
                                N6.a.f3752d = p000a.a.f6898b;
                                arrayList.add(aVar7);
                                i11 = i10;
                            } else if (i3 != 2) {
                                b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                            } else {
                                i12 |= 1;
                                byte[] bArrCopyOfRange8 = Arrays.copyOfRange(bArr2, i11, i10);
                                N6.a aVar8 = new N6.a();
                                aVar8.f3753a = sN0;
                                aVar8.f3754b = i3;
                                aVar8.c = bArrCopyOfRange8;
                                N6.a.f3752d = p000a.a.f6898b;
                                arrayList.add(aVar8);
                                i11 = i10;
                            }
                            break;
                        }
                        break;
                }
            } else {
                i11 += 3;
                i3 = bArr2[i13] & 255;
                if (i3 != 0) {
                    i10 = i11 + i3;
                    if (i10 > length) {
                        b.j(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)), false);
                    } else if (sN0 != 1) {
                        if (sN0 == 2) {
                            if (i3 != 4) {
                                b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                            } else {
                                i12 |= 2;
                            }
                        } else if (sN0 == 35) {
                            if (i3 != 8) {
                                b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                            } else {
                                i12 |= 2;
                            }
                        } else if (sN0 == 3) {
                            i12 |= 4;
                        } else if (sN0 == 4) {
                            i12 |= 8;
                        }
                        byte[] bArrCopyOfRange9 = Arrays.copyOfRange(bArr2, i11, i10);
                        N6.a aVar9 = new N6.a();
                        aVar9.f3753a = sN0;
                        aVar9.f3754b = i3;
                        aVar9.c = bArrCopyOfRange9;
                        N6.a.f3752d = p000a.a.f6898b;
                        arrayList.add(aVar9);
                        i11 = i10;
                    } else if (i3 != 2) {
                        b.i(String.format("invalid mp header length(%d) for type=0x%04X", Integer.valueOf(i3), Integer.valueOf(sN0)));
                    } else {
                        i12 |= 1;
                        try {
                            byte[] bArrCopyOfRange10 = Arrays.copyOfRange(bArr2, i11, i10);
                            N6.a aVar10 = new N6.a();
                            aVar10.f3753a = sN0;
                            aVar10.f3754b = i3;
                            aVar10.c = bArrCopyOfRange10;
                            N6.a.f3752d = p000a.a.f6898b;
                            arrayList.add(aVar10);
                            i11 = i10;
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (i12 != 15) {
                b.k(String.format("miss required type 0x%04X", Integer.valueOf(i12)));
                arrayList = new ArrayList();
            }
            this.f4084d = arrayList;
            HashMap map = this.f4085e;
            map.clear();
            zIsEmpty = this.f4084d.isEmpty();
            z10 = this.f4082a;
            if (zIsEmpty) {
                b.e("not found mp header", z10);
                return;
            }
            for (N6.a aVar11 : this.f4084d) {
                bArr = aVar11.c;
                int i17 = aVar11.f3753a;
                if (bArr == null && bArr.length > 0) {
                    if (i17 != 27) {
                        if (i17 == 33) {
                            this.f4077G = bArr[0] & 255;
                        } else if (i17 != 36) {
                            if (i17 == 256) {
                                this.j = bArr[0];
                                map.put(Integer.valueOf(i17), Boolean.TRUE);
                            } else if (i17 == 29) {
                                this.f4075E = bArr;
                            } else if (i17 == 30) {
                                this.f4076F = N6.a.a(bArr);
                            } else if (i17 == 1) {
                                this.f4093o = com.facebook.imagepipeline.nativecode.b.n0(0, bArr) & 65535;
                            } else if (i17 == 2) {
                                this.f4094p = com.facebook.imagepipeline.nativecode.b.l0(0, 0, bArr);
                            } else if (i17 == 3) {
                                this.f4095q = N6.a.a(bArr);
                            } else if (i17 != 4) {
                                switch (i17) {
                                    case 17:
                                        this.f4089i = bArr[0] & 255;
                                        break;
                                    case 18:
                                        if (bArr.length >= 2) {
                                            this.k = com.facebook.imagepipeline.nativecode.b.n0(0, bArr) & 65535;
                                            map.put(Integer.valueOf(i17), Boolean.TRUE);
                                        }
                                        break;
                                    case 19:
                                        if (bArr.length >= 4) {
                                            this.f4096r = com.facebook.imagepipeline.nativecode.b.l0(0, 0, bArr);
                                        }
                                        break;
                                    case 20:
                                        if (bArr.length >= 4) {
                                            int iL0 = com.facebook.imagepipeline.nativecode.b.l0(0, 0, bArr);
                                            this.f4087g = iL0;
                                            if (this.f4092n < 2) {
                                                this.f4092n = 2;
                                                this.f4091m = iL0 - 12;
                                            }
                                        }
                                        break;
                                    case 21:
                                        if (bArr.length >= 2) {
                                            this.f4097s = com.facebook.imagepipeline.nativecode.b.n0(0, bArr) & 65535;
                                        }
                                        break;
                                    case 22:
                                        if (bArr.length >= 4) {
                                            this.f4090l = com.facebook.imagepipeline.nativecode.b.l0(0, 0, bArr);
                                        }
                                        break;
                                }
                            } else if (bArr.length >= 4) {
                                int iL1 = com.facebook.imagepipeline.nativecode.b.l0(0, 0, bArr);
                                this.f4086f = iL1;
                                if (this.f4092n < 1) {
                                    this.f4092n = 1;
                                    this.f4091m = iL1 - 12;
                                }
                            }
                        } else if (bArr.length >= 8) {
                            this.f4090l = com.facebook.imagepipeline.nativecode.b.m0(0, bArr);
                        }
                    } else if (bArr.length >= 4) {
                        this.f4073C = 1;
                        this.f4074D = com.facebook.imagepipeline.nativecode.b.l0(0, 0, bArr);
                    }
                }
            }
            if (z10) {
                locale = Locale.US;
                b.d(String.format(locale, "MpHeader: binId=0x%04X, binVersion=0x%04X, partNumber=%s, mpDataLength=0x%08X(%d), otaVersion=0x%02X,  mImageSizeMechanism=0x%02X", Integer.valueOf(this.f4093o), Integer.valueOf(this.f4094p), this.f4095q, Integer.valueOf(this.f4086f), Integer.valueOf(this.f4086f), Integer.valueOf(this.f4089i), Integer.valueOf(this.f4092n)));
                if (this.f4089i >= 1) {
                    b.d(String.format(locale, "imageId=0x%04x, flashAddr=0x%08X, mpImageSize=0x%08X(%d), secureVersion=0x%04X, imageVersion=0x%08X", Integer.valueOf(this.k), Integer.valueOf(this.f4096r), Integer.valueOf(this.f4087g), Integer.valueOf(this.f4087g), Integer.valueOf(this.f4097s), Long.valueOf(this.f4090l)));
                }
                b.i("isCommonImage:" + J6.a.Y(this.k));
            }
        }
        if (i12 != 15) {
            b.k(String.format("miss required type 0x%04X", Integer.valueOf(i12)));
            arrayList = new ArrayList();
        }
        this.f4084d = arrayList;
        HashMap map2 = this.f4085e;
        map2.clear();
        zIsEmpty = this.f4084d.isEmpty();
        z10 = this.f4082a;
        if (zIsEmpty) {
            b.e("not found mp header", z10);
            return;
        }
        while (r2.hasNext()) {
            bArr = aVar11.c;
            int i18 = aVar11.f3753a;
            if (bArr == null) {
            }
        }
        if (z10) {
            locale = Locale.US;
            b.d(String.format(locale, "MpHeader: binId=0x%04X, binVersion=0x%04X, partNumber=%s, mpDataLength=0x%08X(%d), otaVersion=0x%02X,  mImageSizeMechanism=0x%02X", Integer.valueOf(this.f4093o), Integer.valueOf(this.f4094p), this.f4095q, Integer.valueOf(this.f4086f), Integer.valueOf(this.f4086f), Integer.valueOf(this.f4089i), Integer.valueOf(this.f4092n)));
            if (this.f4089i >= 1) {
                b.d(String.format(locale, "imageId=0x%04x, flashAddr=0x%08X, mpImageSize=0x%08X(%d), secureVersion=0x%04X, imageVersion=0x%08X", Integer.valueOf(this.k), Integer.valueOf(this.f4096r), Integer.valueOf(this.f4087g), Integer.valueOf(this.f4087g), Integer.valueOf(this.f4097s), Long.valueOf(this.f4090l)));
            }
            b.i("isCommonImage:" + J6.a.Y(this.k));
        }
    }

    public final void n() {
        boolean z10 = this.f4083b;
        byte[] bArr = this.f4088h;
        if (z10) {
            b.i("headBuf=" + g.d(bArr));
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 12);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        a(byteBufferWrap);
    }

    public final int r() {
        return this.j == 19 ? 16 : 12;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        throw new UnsupportedOperationException("Use readPacket() method instead");
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        super.reset();
        this.w = 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Locale locale = Locale.US;
        sb2.append(String.format(locale, "BinInputStream { otaVersion=0x%02X, icType=0x%02X, imageId=0x%04X,binId=0x%04X", Integer.valueOf(this.f4089i), Byte.valueOf(this.j), Integer.valueOf(this.k), Integer.valueOf(this.f4093o)));
        sb2.append(String.format(locale, "\n\timageVersion=0x%08X, imageSize(%d)=0x%08X(%d),imageMemType=%d", Long.valueOf(this.f4090l), Integer.valueOf(this.f4092n), Integer.valueOf(this.f4091m), Integer.valueOf(this.f4091m), Integer.valueOf(this.f4077G)));
        int i3 = this.x;
        int i10 = this.f4101y;
        sb2.append(o.q(d.l(i3, i10, "\n\tactiveCompareVersionFlag=", ", inactiveVersionCompFlag=", ",upgradeOrder=("), this.f4071A, "-", this.f4072B, ")"));
        byte[] bArr = this.f4075E;
        if (bArr != null && bArr.length > 0) {
            d.A("\n\tpubKeyHash=", g.d(bArr), sb2);
        }
        sb2.append(String.format("\n\tsha256, src=%d, offset=%d, value=%s", Integer.valueOf(this.f4073C), Integer.valueOf(this.f4074D), g.d(this.f4099u)));
        if (!p078fc.b.I(this.f4076F)) {
            d.A("\n\timageFeature=", this.f4076F, sb2);
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public final int v() {
        return this.j & 255;
    }

    public final boolean w() {
        int i3 = this.f4093o;
        return (i3 == 61441 || i3 == 61442 || i3 == 61443 || i3 == 61444 || i3 == 61445 || i3 == 61446 || i3 == 61447 || i3 == 61448 || i3 == 1040 || i3 == 1280 || i3 == 1538) ? false : true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return C(bArr, bArr.length);
    }
}
