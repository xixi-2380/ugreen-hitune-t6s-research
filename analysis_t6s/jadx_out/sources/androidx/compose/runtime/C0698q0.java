package androidx.compose.runtime;

/* JADX INFO: renamed from: androidx.compose.runtime.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0698q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0696p0 f10824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10825b;
    public final L0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0662b0 f10826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f10828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10829g = true;

    public C0698q0(AbstractC0696p0 abstractC0696p0, Object obj, boolean z10, L0 l3, InterfaceC0662b0 interfaceC0662b0, boolean z11) {
        this.f10824a = abstractC0696p0;
        this.f10825b = z10;
        this.c = l3;
        this.f10826d = interfaceC0662b0;
        this.f10827e = z11;
        this.f10828f = obj;
    }

    public final Object a() {
        if (this.f10825b) {
            return null;
        }
        InterfaceC0662b0 interfaceC0662b0 = this.f10826d;
        if (interfaceC0662b0 != null) {
            return interfaceC0662b0.getValue();
        }
        Object obj = this.f10828f;
        if (obj != null) {
            return obj;
        }
        C0663c.v("Unexpected form of a provided value");
        throw null;
    }
}
