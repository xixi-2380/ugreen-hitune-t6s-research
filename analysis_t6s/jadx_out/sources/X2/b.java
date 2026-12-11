package X2;

import b3.n;
import com.bumptech.glide.c;
import java.io.IOException;
import java.io.InputStream;
import p242t2.g;
import w2.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5636b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f5641h;

    public b(n nVar) {
        nVar.getClass();
        this.f5641h = nVar;
        this.c = 0;
        this.f5636b = 0;
        this.f5637d = 0;
        this.f5639f = 0;
        this.f5638e = 0;
        this.f5635a = 0;
    }

    public final boolean a(e eVar) throws Throwable {
        int i3;
        int i10 = this.f5638e;
        while (this.f5635a != 6 && (i3 = eVar.read()) != -1) {
            try {
                int i11 = this.c;
                this.c = i11 + 1;
                if (this.f5640g) {
                    this.f5635a = 6;
                    this.f5640g = false;
                    return false;
                }
                int i12 = this.f5635a;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            if (i12 != 3) {
                                if (i12 == 4) {
                                    this.f5635a = 5;
                                } else if (i12 != 5) {
                                    g.e(false);
                                } else {
                                    int i13 = ((this.f5636b << 8) + i3) - 2;
                                    c.T(eVar, i13);
                                    this.c += i13;
                                    this.f5635a = 2;
                                }
                            } else if (i3 == 255) {
                                this.f5635a = 3;
                            } else if (i3 == 0) {
                                this.f5635a = 2;
                            } else if (i3 == 217) {
                                this.f5640g = true;
                                int i14 = i11 - 1;
                                int i15 = this.f5637d;
                                if (i15 > 0) {
                                    this.f5639f = i14;
                                }
                                this.f5637d = i15 + 1;
                                this.f5638e = i15;
                                this.f5635a = 2;
                            } else {
                                if (i3 == 218) {
                                    int i16 = i11 - 1;
                                    int i17 = this.f5637d;
                                    if (i17 > 0) {
                                        this.f5639f = i16;
                                    }
                                    this.f5637d = i17 + 1;
                                    this.f5638e = i17;
                                }
                                if (i3 == 1 || ((i3 >= 208 && i3 <= 215) || i3 == 217 || i3 == 216)) {
                                    this.f5635a = 2;
                                } else {
                                    this.f5635a = 4;
                                }
                            }
                        } else if (i3 == 255) {
                            this.f5635a = 3;
                        }
                    } else if (i3 == 216) {
                        this.f5635a = 2;
                    } else {
                        this.f5635a = 6;
                    }
                } else if (i3 == 255) {
                    this.f5635a = 1;
                } else {
                    this.f5635a = 6;
                }
                this.f5636b = i3;
            } catch (IOException e10) {
                g.h(e10);
                throw null;
            }
        }
        return (this.f5635a == 6 || this.f5638e == i10) ? false : true;
    }

    public final boolean b(Z2.g gVar) {
        if (this.f5635a == 6 || gVar.n() <= this.c) {
            return false;
        }
        InputStream inputStreamM = gVar.m();
        inputStreamM.getClass();
        n nVar = this.f5641h;
        e eVar = new e(inputStreamM, (byte[]) nVar.mo510get(16384), nVar);
        try {
            try {
                c.T(eVar, this.c);
                boolean zA = a(eVar);
                p242t2.a.b(eVar);
                return zA;
            } catch (IOException e10) {
                g.h(e10);
                throw null;
            }
        } catch (Throwable th) {
            p242t2.a.b(eVar);
            throw th;
        }
    }
}
