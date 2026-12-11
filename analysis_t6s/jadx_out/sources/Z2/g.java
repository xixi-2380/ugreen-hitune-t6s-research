package Z2;

import android.graphics.ColorSpace;
import b3.q;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p276x2.b f6487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Q2.c f6488b = Q2.c.c;
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6489d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6490e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6491f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6492g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6493h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public T2.a f6494i;
    public ColorSpace j;
    public String k;

    public g(p276x2.b bVar) {
        if (!p276x2.b.v(bVar)) {
            throw new IllegalArgumentException();
        }
        this.f6487a = bVar.clone();
    }

    public static boolean B(g gVar) {
        return gVar != null && gVar.w();
    }

    public static g a(g gVar) {
        g gVar2 = null;
        if (gVar == null) {
            return null;
        }
        p276x2.b bVarL = p276x2.b.l(gVar.f6487a);
        if (bVarL != null) {
            try {
                gVar2 = new g(bVarL);
            } catch (Throwable th) {
                bVarL.close();
                throw th;
            }
        }
        p276x2.b.m(bVarL);
        if (gVar2 != null) {
            gVar2.d(gVar);
        }
        return gVar2;
    }

    public static void c(g gVar) {
        if (gVar != null) {
            gVar.close();
        }
    }

    public static boolean v(g gVar) {
        return gVar.c >= 0 && gVar.f6490e >= 0 && gVar.f6491f >= 0;
    }

    public final void C() {
        if (this.f6490e < 0 || this.f6491f < 0) {
            r();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        p276x2.b.m(this.f6487a);
    }

    public final void d(g gVar) {
        gVar.C();
        this.f6488b = gVar.f6488b;
        gVar.C();
        this.f6490e = gVar.f6490e;
        gVar.C();
        this.f6491f = gVar.f6491f;
        gVar.C();
        this.c = gVar.c;
        gVar.C();
        this.f6489d = gVar.f6489d;
        this.f6492g = gVar.f6492g;
        this.f6493h = gVar.n();
        this.f6494i = gVar.f6494i;
        gVar.C();
        this.j = gVar.j;
    }

    public final String l() {
        p276x2.b bVarL = p276x2.b.l(this.f6487a);
        if (bVarL == null) {
            return "";
        }
        int iMin = Math.min(n(), 10);
        byte[] bArr = new byte[iMin];
        try {
            ((q) bVarL.n()).d(0, 0, iMin, bArr);
            bVarL.close();
            StringBuilder sb2 = new StringBuilder(iMin * 2);
            for (int i3 = 0; i3 < iMin; i3++) {
                sb2.append(String.format("%02X", Byte.valueOf(bArr[i3])));
            }
            return sb2.toString();
        } catch (Throwable th) {
            bVarL.close();
            throw th;
        }
    }

    public final InputStream m() {
        p276x2.b bVarL = p276x2.b.l(this.f6487a);
        if (bVarL == null) {
            return null;
        }
        try {
            return new w2.f((q) bVarL.n());
        } finally {
            bVarL.close();
        }
    }

    public final int n() {
        p276x2.b bVar = this.f6487a;
        if (bVar == null) {
            return this.f6493h;
        }
        bVar.n();
        return ((q) bVar.n()).l();
    }

    public final void r() throws Throwable {
        int i3;
        boolean z10;
        int iM;
        int i10;
        int i11;
        InputStream is = m();
        Object obj = Q2.d.f4189d;
        kotlin.jvm.internal.h.g(is, "is");
        Pair pairB = null;
        InputStream inputStreamM = null;
        pairB = null;
        pairB = null;
        pairB = null;
        pairB = null;
        pairB = null;
        pairB = null;
        pairB = null;
        try {
            Q2.c imageFormat = p058e3.a.o(is);
            this.f6488b = imageFormat;
            Q2.c cVar = Q2.b.f4175a;
            kotlin.jvm.internal.h.g(imageFormat, "imageFormat");
            int iC = 0;
            if (imageFormat == Q2.b.f4179f || imageFormat == Q2.b.f4180g || imageFormat == Q2.b.f4181h || imageFormat == Q2.b.f4182i || imageFormat == Q2.b.j) {
                InputStream inputStreamM2 = m();
                if (inputStreamM2 != null) {
                    byte[] bArr = new byte[4];
                    try {
                        try {
                            ((w2.f) inputStreamM2).read(bArr, 0, 4);
                            if (kotlin.reflect.full.a.j("RIFF", bArr)) {
                                kotlin.reflect.full.a.x(inputStreamM2);
                                ((w2.f) inputStreamM2).read(bArr, 0, 4);
                                if (kotlin.reflect.full.a.j("WEBP", bArr)) {
                                    ((w2.f) inputStreamM2).read(bArr, 0, 4);
                                    String strW = kotlin.reflect.full.a.w(bArr);
                                    int iHashCode = strW.hashCode();
                                    if (iHashCode != 2640674) {
                                        if (iHashCode != 2640718) {
                                            if (iHashCode == 2640730 && strW.equals("VP8X")) {
                                                inputStreamM2.skip(8L);
                                                Pair pair = new Pair(Integer.valueOf(((inputStreamM2.read() & 255) | ((inputStreamM2.read() & 255) << 8) | ((inputStreamM2.read() & 255) << 16)) + 1), Integer.valueOf(((inputStreamM2.read() & 255) | ((inputStreamM2.read() & 255) << 8) | ((inputStreamM2.read() & 255) << 16)) + 1));
                                                try {
                                                    inputStreamM2.close();
                                                } catch (IOException e10) {
                                                    e10.printStackTrace();
                                                }
                                                pairB = pair;
                                            }
                                        } else if (strW.equals("VP8L")) {
                                            pairB = kotlin.reflect.full.a.C(inputStreamM2);
                                        }
                                    } else if (strW.equals("VP8 ")) {
                                        pairB = kotlin.reflect.full.a.B(inputStreamM2);
                                    }
                                }
                                inputStreamM2.close();
                            } else {
                                try {
                                    inputStreamM2.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                        if (pairB != null) {
                            this.f6490e = ((Integer) pairB.component1()).intValue();
                            this.f6491f = ((Integer) pairB.component2()).intValue();
                        }
                    } catch (Throwable th) {
                        try {
                            inputStreamM2.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                        throw th;
                    }
                }
            } else {
                try {
                    inputStreamM = m();
                    p095h3.c cVarA = p095h3.b.a(inputStreamM);
                    this.j = (ColorSpace) cVarA.f30783b;
                    Pair pair2 = (Pair) cVarA.c;
                    if (pair2 != null) {
                        this.f6490e = ((Integer) pair2.component1()).intValue();
                        this.f6491f = ((Integer) pair2.component2()).intValue();
                    }
                    try {
                        inputStreamM.close();
                    } catch (IOException unused) {
                    }
                    pairB = (Pair) cVarA.c;
                } catch (Throwable th2) {
                    if (inputStreamM != null) {
                        try {
                            inputStreamM.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th2;
                }
            }
            if (imageFormat != Q2.b.f4175a || this.c != -1) {
                if (imageFormat != Q2.b.k || this.c != -1) {
                    if (this.c == -1) {
                        this.c = 0;
                        return;
                    }
                    return;
                }
                InputStream inputStreamM3 = m();
                if (inputStreamM3 == null) {
                    p252u2.a.a("HeifExifUtil", "Trying to read Heif Exif from null inputStream -> ignoring");
                } else {
                    try {
                        iC = new p286y0.h(inputStreamM3).c();
                    } catch (IOException e14) {
                        if (p252u2.a.f37781a.a(3)) {
                            p252u2.b.c(3, "HeifExifUtil", "Failed reading Heif Exif orientation -> ignoring", e14);
                        }
                    }
                }
                this.f6489d = iC;
                this.c = p078fc.b.w(iC);
                return;
            }
            if (pairB != null) {
                InputStream inputStream = m();
                kotlin.jvm.internal.h.g(inputStream, "inputStream");
                while (true) {
                    try {
                        if (p095h3.d.M(inputStream, 1, false) == 255) {
                            int iM2 = 255;
                            while (iM2 == 255) {
                                iM2 = p095h3.d.M(inputStream, 1, false);
                            }
                            if (iM2 == 225) {
                                int iM3 = p095h3.d.M(inputStream, 2, false);
                                if (iM3 - 2 > 6) {
                                    int iM4 = p095h3.d.M(inputStream, 4, false);
                                    int iM5 = p095h3.d.M(inputStream, 2, false);
                                    i3 = iM3 - 8;
                                    if (iM4 != 1165519206 || iM5 != 0) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                            } else if (iM2 != 1 && iM2 != 216) {
                                if (iM2 != 217 && iM2 != 218) {
                                    inputStream.skip(p095h3.d.M(inputStream, 2, false) - 2);
                                }
                            }
                        }
                        i3 = 0;
                        break;
                    } catch (IOException unused3) {
                    }
                }
                if (i3 != 0) {
                    if (i3 > 8) {
                        int iM6 = p095h3.d.M(inputStream, 4, false);
                        if (iM6 == 1229531648 || iM6 == 1296891946) {
                            z10 = iM6 == 1229531648;
                            iM = p095h3.d.M(inputStream, 4, z10);
                            i10 = i3 - 8;
                            if (iM < 8 || iM - 8 > i10) {
                                p252u2.a.e(p095h3.d.class, "Invalid offset");
                                i10 = 0;
                            }
                        } else {
                            p252u2.a.e(p095h3.d.class, "Invalid TIFF header");
                            i10 = 0;
                            z10 = false;
                            iM = 0;
                        }
                    } else {
                        i10 = 0;
                        z10 = false;
                        iM = 0;
                    }
                    int i12 = iM - 8;
                    if (i10 != 0 && i12 <= i10) {
                        inputStream.skip(i12);
                        int i13 = i10 - i12;
                        if (i13 < 14) {
                            i11 = 0;
                            break;
                        }
                        int iM7 = p095h3.d.M(inputStream, 2, z10);
                        int i14 = i13 - 2;
                        while (true) {
                            int i15 = iM7 - 1;
                            if (iM7 <= 0 || i14 < 12) {
                                i11 = 0;
                                break;
                            }
                            i11 = i14 - 2;
                            if (p095h3.d.M(inputStream, 2, z10) == 274) {
                                break;
                            }
                            inputStream.skip(10L);
                            i14 -= 12;
                            iM7 = i15;
                        }
                        if (i11 >= 10 && p095h3.d.M(inputStream, 2, z10) == 3 && p095h3.d.M(inputStream, 4, z10) == 1) {
                            iC = p095h3.d.M(inputStream, 2, z10);
                        }
                    }
                }
                this.f6489d = iC;
                this.c = p078fc.b.w(iC);
            }
        } catch (IOException e15) {
            p242t2.g.h(e15);
            throw null;
        }
    }

    public final synchronized boolean w() {
        return p276x2.b.v(this.f6487a);
    }
}
