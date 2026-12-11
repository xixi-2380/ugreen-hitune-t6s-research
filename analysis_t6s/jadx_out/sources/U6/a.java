package U6;

import Z6.k;
import androidx.appcompat.widget.d1;
import java.util.Locale;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5215b;
    public int c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5218f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f5220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5221i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5216d = 4294967295L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5219g = 15;

    public final b a() {
        R6.a aVarE;
        k kVar = this.f5220h;
        if (kVar != null) {
            this.f5214a = kVar.f6769b;
            this.f5215b = kVar.f6777g;
            this.c = kVar.f6776f;
            this.f5219g = kVar.g();
            this.f5221i = this.f5220h.f6775e0;
        }
        int i3 = this.f5214a;
        int i10 = this.f5215b;
        int i11 = this.c;
        long j = this.f5216d;
        int i12 = this.f5217e;
        int i13 = this.f5218f;
        int i14 = this.f5219g;
        boolean z10 = this.f5221i;
        b bVar = new b();
        bVar.j = i3;
        bVar.k = i10;
        bVar.f5222a = i11;
        bVar.f5223b = j;
        bVar.f5230l = i12;
        bVar.f5231m = i13;
        bVar.f5232n = i14;
        bVar.f5233o = 0;
        bVar.f5234p = 0;
        bVar.f5229i = "";
        if (i11 == 14 || i11 == 15) {
            aVarE = R6.a.e(i11, i13);
            if (aVarE != null) {
                bVar.f5236r = aVarE.f4499f;
            }
        } else if (i3 == 20) {
            bVar.f5236r = b.g(i11, i3, i10, i13, i14 != 15);
            aVarE = R6.a.c(bVar.f5222a, i13, i12);
        } else if (i3 == 22) {
            bVar.f5236r = b.g(i11, i3, i10, i13, i14 != 15);
            aVarE = R6.a.c(bVar.f5222a, i13, i12);
        } else if (i3 == 16) {
            if (i10 >= 3) {
                bVar.f5236r = b.g(i11, i3, i10, i13, i14 != 15);
                aVarE = R6.a.c(bVar.f5222a, i13, i12);
            } else {
                bVar.f5236r = b.f(i11, i12);
                aVarE = R6.a.b(bVar.f5222a, i12);
            }
        } else if (i3 == 17) {
            if (i10 >= 6) {
                bVar.f5236r = b.g(i11, i3, i10, i13, i14 != 15);
                aVarE = R6.a.c(bVar.f5222a, i13, i12);
            } else {
                bVar.f5236r = b.f(i11, i12);
                aVarE = R6.a.b(bVar.f5222a, i12);
            }
        } else if (i3 == 18 && i11 == 16) {
            aVarE = R6.a.b(i11, i12);
            if (aVarE != null) {
                bVar.f5236r = aVarE.f4499f;
            } else {
                F6.b.k(String.format("icType=0x%02X, imageId=0x%04X not supported", Integer.valueOf(bVar.f5222a), Integer.valueOf(i13)));
            }
        } else {
            bVar.f5236r = b.f(i11, i12);
            aVarE = R6.a.b(bVar.f5222a, i12);
        }
        if (aVarE != null) {
            F6.b.i(aVarE.toString());
            bVar.f5228h = aVarE.f4496b;
        } else {
            F6.b.k(String.format("icType=0x%02X, imageId=0x%04X not supported", Integer.valueOf(bVar.f5222a), Integer.valueOf(i13)));
        }
        if (z10) {
            bVar.f5236r = 518;
        }
        long j2 = bVar.f5223b;
        if (4294967295L == j2 || -1 == j2) {
            bVar.f5232n = 0;
            bVar.c = 0;
            bVar.f5224d = 0;
            bVar.f5225e = 0;
            bVar.f5226f = 0;
            bVar.f5227g = "";
            return bVar;
        }
        if (i3 == 20 || i3 == 21 || i3 == 22) {
            int i15 = bVar.f5236r;
            if (i15 == 518) {
                int i16 = (int) ((j2 >> 56) & 255);
                bVar.c = i16;
                int i17 = (int) ((j2 >> 48) & 255);
                bVar.f5224d = i17;
                int i18 = (int) ((j2 >> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
                bVar.f5225e = i18;
                int i19 = (int) (j2 & 4294967295L);
                bVar.f5226f = i19;
                Locale locale = Locale.US;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i16);
                sb2.append(".");
                sb2.append(i17);
                sb2.append(".");
                sb2.append(i18);
                bVar.f5227g = d1.r(sb2, i19, ".");
                return bVar;
            }
            if (i15 == 1) {
                bVar.c(true);
                return bVar;
            }
            if (i15 == 2) {
                int i20 = (int) ((j2 >> 24) & 255);
                bVar.c = i20;
                int i21 = (int) ((j2 >> 16) & 255);
                bVar.f5224d = i21;
                int i22 = (int) ((j2 >> 8) & 255);
                bVar.f5225e = i22;
                int i23 = (int) (j2 & 255);
                bVar.f5226f = i23;
                Locale locale2 = Locale.US;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(i20);
                sb3.append(".");
                sb3.append(i21);
                sb3.append(".");
                sb3.append(i22);
                bVar.f5227g = d1.r(sb3, i23, ".");
                return bVar;
            }
            if (i15 == 3) {
                bVar.b(true);
                return bVar;
            }
            if (i15 == 5) {
                int i24 = (int) (j2 & 15);
                bVar.c = i24;
                int i25 = (int) ((j2 >> 4) & 255);
                bVar.f5224d = i25;
                int i26 = (int) ((j2 >> 12) & 511);
                bVar.f5225e = i26;
                int i27 = (int) ((j2 >> 21) & 2047);
                bVar.f5226f = i27;
                Locale locale3 = Locale.US;
                StringBuilder sb4 = new StringBuilder();
                sb4.append(i24);
                sb4.append(".");
                sb4.append(i25);
                sb4.append(".");
                sb4.append(i26);
                bVar.f5227g = d1.r(sb4, i27, ".");
                return bVar;
            }
            if (i15 == 515) {
                int i28 = (int) ((j2 >> 24) & 255);
                bVar.c = i28;
                int i29 = (int) ((j2 >> 16) & 255);
                bVar.f5224d = i29;
                int i30 = (int) ((j2 >> 8) & 255);
                bVar.f5225e = i30;
                int i31 = (int) (j2 & 255);
                bVar.f5226f = i31;
                Locale locale4 = Locale.US;
                StringBuilder sb5 = new StringBuilder();
                sb5.append(i28);
                sb5.append(".");
                sb5.append(i29);
                sb5.append(".");
                sb5.append(i30);
                bVar.f5227g = d1.r(sb5, i31, ".");
                return bVar;
            }
            if (i15 == 4) {
                bVar.c = (int) j2;
                bVar.f5224d = 0;
                bVar.f5225e = 0;
                bVar.f5226f = 0;
                bVar.f5227g = String.valueOf(j2);
                return bVar;
            }
            if (i15 == 7) {
                bVar.c = (int) j2;
                bVar.f5224d = 0;
                bVar.f5225e = 0;
                bVar.f5226f = 0;
                bVar.f5227g = String.valueOf(j2);
                return bVar;
            }
            if (i15 == 514) {
                int i32 = (int) ((j2 >> 8) & 255);
                bVar.c = i32;
                int i33 = (int) (j2 & 255);
                bVar.f5224d = i33;
                int i34 = (int) ((j2 >> 24) & 255);
                bVar.f5225e = i34;
                int i35 = (int) ((j2 >> 16) & 255);
                bVar.f5226f = i35;
                Locale locale5 = Locale.US;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i32);
                sb6.append(".");
                sb6.append(i33);
                sb6.append(".");
                sb6.append(i34);
                bVar.f5227g = d1.r(sb6, i35, ".");
                return bVar;
            }
            if (i15 != 516) {
                bVar.a(i15);
                return bVar;
            }
            int i36 = (int) ((j2 >> 24) & 255);
            bVar.c = i36;
            int i37 = (int) ((j2 >> 16) & 255);
            bVar.f5224d = i37;
            int i38 = (int) ((j2 >> 8) & 255);
            bVar.f5225e = i38;
            int i39 = (int) (j2 & 255);
            bVar.f5226f = i39;
            Locale locale6 = Locale.US;
            StringBuilder sb7 = new StringBuilder();
            sb7.append(i36);
            sb7.append(".");
            sb7.append(i37);
            sb7.append(".");
            sb7.append(i38);
            bVar.f5227g = d1.r(sb7, i39, ".");
            return bVar;
        }
        boolean z11 = i10 > 0;
        int i40 = bVar.f5236r;
        if (i40 == 1) {
            bVar.c(z11);
            return bVar;
        }
        if (i40 == 2) {
            if (i10 <= 0) {
                bVar.c = (int) j2;
                bVar.f5224d = 0;
                bVar.f5225e = 0;
                bVar.f5226f = 0;
                bVar.f5227g = String.valueOf(j2);
                return bVar;
            }
            int i41 = (int) ((j2 >> 24) & 255);
            bVar.c = i41;
            int i42 = (int) ((j2 >> 16) & 255);
            bVar.f5224d = i42;
            int i43 = (int) ((j2 >> 8) & 255);
            bVar.f5225e = i43;
            int i44 = (int) (j2 & 255);
            bVar.f5226f = i44;
            Locale locale7 = Locale.US;
            StringBuilder sb8 = new StringBuilder();
            sb8.append(i41);
            sb8.append(".");
            sb8.append(i42);
            sb8.append(".");
            sb8.append(i43);
            bVar.f5227g = d1.r(sb8, i44, ".");
            return bVar;
        }
        if (i40 == 3) {
            bVar.b(z11);
            return bVar;
        }
        if (i40 == 5) {
            if (i10 <= 0) {
                bVar.c = (int) j2;
                bVar.f5224d = 0;
                bVar.f5225e = 0;
                bVar.f5226f = 0;
                bVar.f5227g = String.valueOf(j2);
                return bVar;
            }
            int i45 = (int) (j2 & 15);
            bVar.c = i45;
            int i46 = (int) ((j2 >> 4) & 255);
            bVar.f5224d = i46;
            int i47 = (int) ((j2 >> 12) & 511);
            bVar.f5225e = i47;
            int i48 = (int) ((j2 >> 21) & 2047);
            bVar.f5226f = i48;
            Locale locale8 = Locale.US;
            StringBuilder sb9 = new StringBuilder();
            sb9.append(i45);
            sb9.append(".");
            sb9.append(i46);
            sb9.append(".");
            sb9.append(i47);
            bVar.f5227g = d1.r(sb9, i48, ".");
            return bVar;
        }
        if (i40 == 515) {
            if (i10 <= 0) {
                bVar.c = (int) j2;
                bVar.f5224d = 0;
                bVar.f5225e = 0;
                bVar.f5226f = 0;
                bVar.f5227g = String.valueOf(j2);
                return bVar;
            }
            int i49 = (int) ((j2 >> 24) & 255);
            bVar.c = i49;
            int i50 = (int) ((j2 >> 16) & 255);
            bVar.f5224d = i50;
            int i51 = (int) ((j2 >> 8) & 255);
            bVar.f5225e = i51;
            int i52 = (int) (j2 & 255);
            bVar.f5226f = i52;
            Locale locale9 = Locale.US;
            StringBuilder sb10 = new StringBuilder();
            sb10.append(i49);
            sb10.append(".");
            sb10.append(i50);
            sb10.append(".");
            sb10.append(i51);
            bVar.f5227g = d1.r(sb10, i52, ".");
            return bVar;
        }
        if (i40 == 4) {
            bVar.c = (int) j2;
            bVar.f5224d = 0;
            bVar.f5225e = 0;
            bVar.f5226f = 0;
            bVar.f5227g = String.valueOf(j2);
            return bVar;
        }
        if (i40 == 7) {
            bVar.c = (int) j2;
            bVar.f5224d = 0;
            bVar.f5225e = 0;
            bVar.f5226f = 0;
            bVar.f5227g = String.valueOf(j2);
            return bVar;
        }
        if (i40 != 514) {
            if (i40 != 516) {
                bVar.a(i40);
                return bVar;
            }
            int i53 = (int) ((j2 >> 24) & 255);
            bVar.c = i53;
            int i54 = (int) ((j2 >> 16) & 255);
            bVar.f5224d = i54;
            int i55 = (int) ((j2 >> 8) & 255);
            bVar.f5225e = i55;
            int i56 = (int) (j2 & 255);
            bVar.f5226f = i56;
            Locale locale10 = Locale.US;
            StringBuilder sb11 = new StringBuilder();
            sb11.append(i53);
            sb11.append(".");
            sb11.append(i54);
            sb11.append(".");
            sb11.append(i55);
            bVar.f5227g = d1.r(sb11, i56, ".");
            return bVar;
        }
        if (i10 <= 0) {
            bVar.c = (int) j2;
            bVar.f5224d = 0;
            bVar.f5225e = 0;
            bVar.f5226f = 0;
            bVar.f5227g = String.valueOf(j2);
            return bVar;
        }
        int i57 = (int) ((j2 >> 8) & 255);
        bVar.c = i57;
        int i58 = (int) (j2 & 255);
        bVar.f5224d = i58;
        int i59 = (int) ((j2 >> 24) & 255);
        bVar.f5225e = i59;
        int i60 = (int) ((j2 >> 16) & 255);
        bVar.f5226f = i60;
        Locale locale11 = Locale.US;
        StringBuilder sb12 = new StringBuilder();
        sb12.append(i57);
        sb12.append(".");
        sb12.append(i58);
        sb12.append(".");
        sb12.append(i59);
        bVar.f5227g = d1.r(sb12, i60, ".");
        return bVar;
    }
}
