package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p208q5.b f22229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f22230b;
    public e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22231d;

    public a(p208q5.b bVar) throws FormatException {
        int i3 = bVar.f37402b;
        if (i3 < 21 || (i3 & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.f22229a = bVar;
    }

    public final int a(int i3, int i10, int i11) {
        boolean z10 = this.f22231d;
        p208q5.b bVar = this.f22229a;
        return z10 ? bVar.c(i10, i3) : bVar.c(i3, i10) ? (i11 << 1) | 1 : i11 << 1;
    }

    public final e b() throws FormatException {
        e eVar = this.c;
        if (eVar != null) {
            return eVar;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            iA2 = a(i3, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i10 = 5; i10 >= 0; i10--) {
            iA3 = a(8, i10, iA3);
        }
        int i11 = this.f22229a.f37402b;
        int i12 = i11 - 7;
        for (int i13 = i11 - 1; i13 >= i12; i13--) {
            iA = a(8, i13, iA);
        }
        for (int i14 = i11 - 8; i14 < i11; i14++) {
            iA = a(i14, 8, iA);
        }
        e eVarA = e.a(iA3, iA);
        if (eVarA == null) {
            eVarA = e.a(iA3 ^ 21522, iA ^ 21522);
        }
        this.c = eVarA;
        if (eVarA != null) {
            return eVarA;
        }
        throw FormatException.getFormatInstance();
    }

    public final g c() throws FormatException {
        g gVar = this.f22230b;
        if (gVar != null) {
            return gVar;
        }
        int i3 = this.f22229a.f37402b;
        int i10 = (i3 - 17) / 4;
        if (i10 <= 6) {
            return g.c(i10);
        }
        int i11 = i3 - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i12 = 5; i12 >= 0; i12--) {
            for (int i13 = i3 - 9; i13 >= i11; i13--) {
                iA2 = a(i13, i12, iA2);
            }
        }
        g gVarB = g.b(iA2);
        if (gVarB != null && (gVarB.f22239a * 4) + 17 == i3) {
            this.f22230b = gVarB;
            return gVarB;
        }
        for (int i14 = 5; i14 >= 0; i14--) {
            for (int i15 = i3 - 9; i15 >= i11; i15--) {
                iA = a(i14, i15, iA);
            }
        }
        g gVarB2 = g.b(iA);
        if (gVarB2 == null || (gVarB2.f22239a * 4) + 17 != i3) {
            throw FormatException.getFormatInstance();
        }
        this.f22230b = gVarB2;
        return gVarB2;
    }

    public final void d() {
        if (this.c == null) {
            return;
        }
        DataMask dataMask = DataMask.values()[this.c.f22236b];
        p208q5.b bVar = this.f22229a;
        dataMask.unmaskBitMatrix(bVar, bVar.f37402b);
    }
}
