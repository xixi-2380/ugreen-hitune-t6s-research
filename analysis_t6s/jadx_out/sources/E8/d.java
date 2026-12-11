package E8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Ob.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p149l8.a f1328b;

    public /* synthetic */ d(p149l8.a aVar, int i3) {
        this.f1327a = i3;
        this.f1328b = aVar;
    }

    @Override // Ob.i
    public final boolean test(Object obj) {
        switch (this.f1327a) {
            case 0:
                p149l8.a it = (p149l8.a) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return it.a(this.f1328b);
            default:
                p149l8.a it2 = (p149l8.a) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                return it2.a(this.f1328b);
        }
    }
}
