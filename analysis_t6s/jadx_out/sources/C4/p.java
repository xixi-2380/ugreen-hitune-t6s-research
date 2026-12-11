package C4;

import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f619b;
    public int c;

    public void a(int i3) {
        int i10;
        int i11 = this.c;
        if (i11 < i3 || (i10 = this.f619b) <= 0) {
            p252u2.a.x("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i3), Integer.valueOf(this.c), Integer.valueOf(this.f619b));
        } else {
            this.f619b = i10 - 1;
            this.c = i11 - i3;
        }
    }

    public com.google.zxing.g b() {
        return new com.google.zxing.g(this.f619b, this.c);
    }

    public String toString() {
        switch (this.f618a) {
            case 1:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(String.format("SetDfuReceiveFwImageCmd (0x%02X) {", (byte) 2));
                Locale locale = Locale.US;
                Integer numValueOf = Integer.valueOf(this.f619b);
                int i3 = this.c;
                return AbstractC1141j.r(locale, "\n\timageId=0x%04X, offset=0x%08X(%d)", new Object[]{numValueOf, Integer.valueOf(i3), Integer.valueOf(i3)}, sb2, "\n}");
            case 4:
                StringBuilder sb3 = new StringBuilder("GridSize{rows=");
                sb3.append(this.f619b);
                sb3.append(", cols=");
                return D0.c.m(sb3, this.c, '}');
            case 5:
                StringBuilder sb4 = new StringBuilder("Holder{row=");
                sb4.append(this.f619b);
                sb4.append(", col=");
                return D0.c.m(sb4, this.c, '}');
            case 8:
                StringBuilder sb5 = new StringBuilder("<");
                sb5.append(this.f619b);
                sb5.append(' ');
                return D0.c.m(sb5, this.c, '>');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ p(int i3, int i10, int i11) {
        this.f618a = i11;
        this.f619b = i3;
        this.c = i10;
    }
}
