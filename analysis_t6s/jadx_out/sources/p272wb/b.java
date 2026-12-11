package p272wb;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f38242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f38243b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f38245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f38246f;

    public b(float f10, float f11, boolean z10, float f12, float f13, boolean z11) {
        this.f38242a = z10;
        this.f38243b = f12;
        this.c = f13;
        this.f38244d = z11;
        this.f38245e = b(f10);
        this.f38246f = (f13 - f12) / (b(f11) - b(f10));
    }

    public final float a(Number number) {
        float fB = (b(number.floatValue()) - this.f38245e) * this.f38246f;
        return this.f38244d ^ this.f38242a ? this.c - fB : this.f38243b + fB;
    }

    public float b(float f10) {
        return f10;
    }
}
