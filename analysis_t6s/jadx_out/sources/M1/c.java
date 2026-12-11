package M1;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f3296b;
    public b c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f3295a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3297d = 0;

    public final boolean a() {
        return this.c.f3288b != 0;
    }

    public final b b() {
        byte[] bArr;
        if (this.f3296b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.c;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i3 = 0; i3 < 6; i3++) {
            sb2.append((char) c());
        }
        if (sb2.toString().startsWith("GIF")) {
            this.c.f3291f = this.f3296b.getShort();
            this.c.f3292g = this.f3296b.getShort();
            int iC = c();
            b bVar = this.c;
            bVar.f3293h = (iC & 128) != 0;
            bVar.f3294i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.c.j = c();
            b bVar2 = this.c;
            c();
            bVar2.getClass();
            if (this.c.f3293h && !a()) {
                b bVar3 = this.c;
                bVar3.f3287a = e(bVar3.f3294i);
                b bVar4 = this.c;
                bVar4.k = bVar4.f3287a[bVar4.j];
            }
        } else {
            this.c.f3288b = 1;
        }
        if (!a()) {
            boolean z10 = false;
            while (!z10 && !a() && this.c.c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 == 1) {
                        f();
                    } else if (iC3 == 249) {
                        this.c.f3289d = new a();
                        c();
                        int iC4 = c();
                        a aVar = this.c.f3289d;
                        int i10 = (iC4 & 28) >> 2;
                        aVar.f3284g = i10;
                        if (i10 == 0) {
                            aVar.f3284g = 1;
                        }
                        aVar.f3283f = (iC4 & 1) != 0;
                        short s10 = this.f3296b.getShort();
                        if (s10 < 2) {
                            s10 = 10;
                        }
                        a aVar2 = this.c.f3289d;
                        aVar2.f3286i = s10 * 10;
                        aVar2.f3285h = c();
                        c();
                    } else if (iC3 == 254) {
                        f();
                    } else if (iC3 != 255) {
                        f();
                    } else {
                        d();
                        StringBuilder sb3 = new StringBuilder();
                        int i11 = 0;
                        while (true) {
                            bArr = this.f3295a;
                            if (i11 >= 11) {
                                break;
                            }
                            sb3.append((char) bArr[i11]);
                            i11++;
                        }
                        if (sb3.toString().equals("NETSCAPE2.0")) {
                            do {
                                d();
                                if (bArr[0] == 1) {
                                    byte b10 = bArr[1];
                                    byte b11 = bArr[2];
                                    this.c.getClass();
                                }
                                if (this.f3297d <= 0) {
                                    break;
                                }
                            } while (!a());
                        } else {
                            f();
                        }
                    }
                } else if (iC2 == 44) {
                    b bVar5 = this.c;
                    if (bVar5.f3289d == null) {
                        bVar5.f3289d = new a();
                    }
                    bVar5.f3289d.f3279a = this.f3296b.getShort();
                    this.c.f3289d.f3280b = this.f3296b.getShort();
                    this.c.f3289d.c = this.f3296b.getShort();
                    this.c.f3289d.f3281d = this.f3296b.getShort();
                    int iC5 = c();
                    boolean z11 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    a aVar3 = this.c.f3289d;
                    aVar3.f3282e = (iC5 & 64) != 0;
                    if (z11) {
                        aVar3.k = e(iPow);
                    } else {
                        aVar3.k = null;
                    }
                    this.c.f3289d.j = this.f3296b.position();
                    c();
                    f();
                    if (!a()) {
                        b bVar6 = this.c;
                        bVar6.c++;
                        bVar6.f3290e.add(bVar6.f3289d);
                    }
                } else if (iC2 != 59) {
                    this.c.f3288b = 1;
                } else {
                    z10 = true;
                }
            }
            b bVar7 = this.c;
            if (bVar7.c < 0) {
                bVar7.f3288b = 1;
            }
        }
        return this.c;
    }

    public final int c() {
        try {
            return this.f3296b.get() & 255;
        } catch (Exception unused) {
            this.c.f3288b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.f3297d = iC;
        if (iC <= 0) {
            return;
        }
        int i3 = 0;
        int i10 = 0;
        while (true) {
            try {
                int i11 = this.f3297d;
                if (i3 >= i11) {
                    return;
                }
                i10 = i11 - i3;
                this.f3296b.get(this.f3295a, i3, i10);
                i3 += i10;
            } catch (Exception e10) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "Error Reading Block n: ", " count: ", " blockSize: ");
                    sbL.append(this.f3297d);
                    Log.d("GifHeaderParser", sbL.toString(), e10);
                }
                this.c.f3288b = 1;
                return;
            }
        }
    }

    public final int[] e(int i3) {
        byte[] bArr = new byte[i3 * 3];
        int[] iArr = null;
        try {
            this.f3296b.get(bArr);
            iArr = new int[256];
            int i10 = 0;
            int i11 = 0;
            while (i10 < i3) {
                int i12 = bArr[i11] & 255;
                int i13 = i11 + 2;
                int i14 = bArr[i11 + 1] & 255;
                i11 += 3;
                int i15 = i10 + 1;
                iArr[i10] = (i14 << 8) | (i12 << 16) | (-16777216) | (bArr[i13] & 255);
                i10 = i15;
            }
            return iArr;
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e10);
            }
            this.c.f3288b = 1;
            return iArr;
        }
    }

    public final void f() {
        int iC;
        do {
            iC = c();
            this.f3296b.position(Math.min(this.f3296b.position() + iC, this.f3296b.limit()));
        } while (iC > 0);
    }
}
