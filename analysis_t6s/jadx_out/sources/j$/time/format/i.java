package j$.time.format;

import com.startburst.sdk.common.okhttp.OkHttpUtils;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: loaded from: classes2.dex */
public class i implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long[] f33288f = {0, 10, 100, 1000, OkHttpUtils.DEFAULT_MILLISECONDS, 100000, 1000000, 10000000, 100000000, 1000000000, RealConnection.IDLE_CONNECTION_HEALTHY_NS};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.q f33289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33290b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f33291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33292e;

    public long a(w wVar, long j) {
        return j;
    }

    public i(j$.time.temporal.q qVar, int i3, int i10, C c) {
        this.f33289a = qVar;
        this.f33290b = i3;
        this.c = i10;
        this.f33291d = c;
        this.f33292e = 0;
    }

    public i(j$.time.temporal.q qVar, int i3, int i10, C c, int i11) {
        this.f33289a = qVar;
        this.f33290b = i3;
        this.c = i10;
        this.f33291d = c;
        this.f33292e = i11;
    }

    public i d() {
        if (this.f33292e == -1) {
            return this;
        }
        return new i(this.f33289a, this.f33290b, this.c, this.f33291d, -1);
    }

    public i e(int i3) {
        return new i(this.f33289a, this.f33290b, this.c, this.f33291d, this.f33292e + i3);
    }

    @Override // j$.time.format.e
    public boolean r(w wVar, StringBuilder sb2) {
        j$.time.temporal.q qVar = this.f33289a;
        Long lA = wVar.a(qVar);
        if (lA == null) {
            return false;
        }
        long jA = a(wVar, lA.longValue());
        DecimalStyle decimalStyle = wVar.f33332b.c;
        String string = jA == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jA));
        int length = string.length();
        int i3 = this.c;
        if (length > i3) {
            throw new j$.time.c("Field " + qVar + " cannot be printed as the value " + jA + " exceeds the maximum print width of " + i3);
        }
        String strA = decimalStyle.a(string);
        int i10 = this.f33290b;
        C c = this.f33291d;
        if (jA >= 0) {
            int i11 = AbstractC1901b.f33281a[c.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    sb2.append('+');
                }
            } else if (i10 < 19 && jA >= f33288f[i10]) {
                sb2.append('+');
            }
        } else {
            int i12 = AbstractC1901b.f33281a[c.ordinal()];
            if (i12 == 1 || i12 == 2 || i12 == 3) {
                sb2.append(decimalStyle.f33276b);
            } else if (i12 == 4) {
                throw new j$.time.c("Field " + qVar + " cannot be printed as the value " + jA + " cannot be negative according to the SignStyle");
            }
        }
        for (int i13 = 0; i13 < i10 - strA.length(); i13++) {
            sb2.append(decimalStyle.f33275a);
        }
        sb2.append(strA);
        return true;
    }

    public boolean b(u uVar) {
        int i3 = this.f33292e;
        if (i3 != -1) {
            return i3 > 0 && this.f33290b == this.c && this.f33291d == C.NOT_NEGATIVE;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0172  */
    /* JADX WARN: Code duplicated, block: B:121:0x017a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0192  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0169, code lost:
    
        if (r7 <= r11) goto L98;
     */
    @Override // j$.time.format.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int z(j$.time.format.u r29, java.lang.CharSequence r30, int r31) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.i.z(j$.time.format.u, java.lang.CharSequence, int):int");
    }

    public int c(u uVar, long j, int i3, int i10) {
        return uVar.f(this.f33289a, j, i3, i10);
    }

    public String toString() {
        int i3 = this.c;
        j$.time.temporal.q qVar = this.f33289a;
        C c = this.f33291d;
        int i10 = this.f33290b;
        if (i10 == 1 && i3 == 19 && c == C.NORMAL) {
            return "Value(" + qVar + ")";
        }
        if (i10 == i3 && c == C.NOT_NEGATIVE) {
            return "Value(" + qVar + "," + i10 + ")";
        }
        return "Value(" + qVar + "," + i10 + "," + i3 + "," + c + ")";
    }
}
