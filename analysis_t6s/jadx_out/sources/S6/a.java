package S6;

import R6.d;
import R6.e;
import R6.f;
import R6.g;
import R6.j;
import android.content.Context;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4666b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4672i;
    public int j;
    public byte[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4673l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4674m;

    public final P6.a a(Context context, int i3, int i10) {
        try {
            P6.a aVarH = X6.a.h(context, i3, this.f4666b, this.f4669f, this.f4671h, i10, this.f4674m);
            if (aVarH == null) {
                return aVarH;
            }
            aVarH.f4099u = this.k;
            aVarH.f4078H = this.f4673l;
            aVarH.f4071A = this.c;
            return aVarH;
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            return null;
        }
    }

    public final R6.a b() {
        int iF = f();
        int i3 = this.f4665a;
        if (i3 <= 3) {
            return R6.a.b(i3, iF);
        }
        int i10 = this.f4672i;
        return i10 != -1 ? R6.a.a(i3, i10, iF) : R6.a.e(i3, this.j);
    }

    public final P6.a c(int i3, int i10) {
        try {
            String str = this.f4666b;
            long j = this.f4669f;
            long j2 = this.f4671h;
            boolean z10 = this.f4674m;
            boolean z11 = X6.a.f5743a;
            P6.a aVarD = X6.a.d(i3, new FileInputStream(str), j, j2, i10, z10);
            if (aVarD == null) {
                return aVarD;
            }
            aVarD.f4099u = this.k;
            aVarD.f4078H = this.f4673l;
            aVarD.f4071A = this.c;
            return aVarD;
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            return null;
        }
    }

    public final P6.a d(d dVar) {
        boolean z10 = this.f4674m;
        int i3 = this.f4665a;
        int i10 = dVar.f4533g;
        int i11 = dVar.f4546v;
        int i12 = dVar.x;
        if (i10 != 1) {
            if (z10) {
                i11 = i12;
            }
            return c(i3, d.a(i3, i11));
        }
        Context context = dVar.f4528a;
        if (z10) {
            i11 = i12;
        }
        return a(context, i3, d.a(i3, i11));
    }

    public final boolean e(d dVar) {
        int i3 = this.f4667d;
        int i10 = this.f4665a;
        if (i10 == 11) {
            ArrayList arrayList = e.f4549s;
            if (i3 == 24 || i3 == 25 || i3 == 26 || i3 == 27 || i3 == 28 || i3 == 29 || i3 == 30 || i3 == 31 || i3 == 32) {
                return true;
            }
        } else if (i10 == 10) {
            int i11 = g.f4551s;
            if (i3 == 24 || i3 == 25 || i3 == 26 || i3 == 27 || i3 == 28 || i3 == 29 || i3 == 30 || i3 == 31 || i3 == 32) {
                return true;
            }
        } else {
            if (i10 != 15) {
                if (i10 == 5 || i10 == 9 || i10 == 12) {
                    return i3 == 14 || i3 == 15;
                }
                if (i10 != 17) {
                    if (i10 != 19) {
                        return false;
                    }
                    int i12 = dVar != null ? dVar.c : 0;
                    return (i12 == 20 || i12 == 22) && i3 != 14;
                }
                ArrayList arrayList2 = f.f4550s;
                if (i3 == 24 || i3 == 25 || i3 == 26 || i3 == 27 || i3 == 28 || i3 == 29 || i3 == 30 || i3 == 31 || i3 == 32) {
                    return true;
                }
                int i13 = dVar != null ? dVar.c : 0;
                return (i13 == 20 || i13 == 22) && i3 != 14;
            }
            ArrayList arrayList3 = j.c;
            if (i3 == 127 || i3 == 126 || i3 == 125 || i3 == 124 || i3 == 123 || i3 == 122 || i3 == 121 || i3 == 120) {
                return true;
            }
        }
        return false;
    }

    public final int f() {
        int i3 = this.f4667d;
        int i10 = this.f4668e;
        return i10 == 0 ? i3 : i3 % i10;
    }

    public final String toString() {
        Locale locale = Locale.US;
        Integer numValueOf = Integer.valueOf(this.f4665a);
        int i3 = this.f4667d;
        Integer numValueOf2 = Integer.valueOf(i3);
        int i10 = this.f4668e;
        Integer numValueOf3 = Integer.valueOf(i10);
        Integer numValueOf4 = Integer.valueOf(i3 / i10);
        Integer numValueOf5 = Integer.valueOf(this.c);
        Integer numValueOf6 = Integer.valueOf(this.f4672i);
        Integer numValueOf7 = Integer.valueOf(this.j);
        Long lValueOf = Long.valueOf(this.f4669f);
        long j = this.f4670g;
        Long lValueOf2 = Long.valueOf(j);
        Long lValueOf3 = Long.valueOf(j);
        long j2 = this.f4671h;
        return String.format(locale, "SubFileInfo: icType=0x%02X, bitNumber=%d/%d, bank=%d, sort=%d, binId=0x%04X, imageId=0x%04X, startAddr=%d, downloadAddr=(0x%016X)%d, size=(0x%016X)%d, compressed=%b", numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, lValueOf, lValueOf2, lValueOf3, Long.valueOf(j2), Long.valueOf(j2), Boolean.valueOf(this.f4674m));
    }
}
