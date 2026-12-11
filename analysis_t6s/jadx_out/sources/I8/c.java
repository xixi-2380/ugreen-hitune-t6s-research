package I8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short f2731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short f2732b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2735f;

    public static c a(int i3, byte[] bArr) {
        c cVar = new c();
        cVar.f2731a = (short) (bArr[i3] & 255);
        cVar.f2732b = (short) (bArr[i3 + 1] & 255);
        cVar.c = b.f(i3 + 2, bArr);
        cVar.f2733d = b.f(i3 + 4, bArr);
        cVar.f2734e = b.f(i3 + 6, bArr);
        cVar.f2735f = b.f(i3 + 8, bArr);
        return cVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Module_t{enable=");
        sb2.append((int) this.f2731a);
        sb2.append(", style_number=");
        sb2.append((int) this.f2732b);
        sb2.append(", x=");
        sb2.append(this.c);
        sb2.append(", y=");
        sb2.append(this.f2733d);
        sb2.append(", width=");
        sb2.append(this.f2734e);
        sb2.append(", height=");
        return D0.c.m(sb2, this.f2735f, '}');
    }
}
