package Sc;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends n {
    public final /* synthetic */ int c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4766d;

    /* JADX WARN: Illegal instructions before constructor call */
    public x(int i3) {
        StringBuilder sbP = D0.c.p(i3, "must have at least ", " value parameter");
        sbP.append(i3 > 1 ? "s" : "");
        super(sbP.toString(), 1);
        this.f4766d = i3;
    }

    @Override // Sc.e
    public final boolean a(kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar) {
        switch (this.c) {
            case 0:
                return eVar.N().size() >= this.f4766d;
            default:
                return eVar.N().size() == this.f4766d;
        }
    }

    public x() {
        super("must have exactly 2 value parameters", 1);
        this.f4766d = 2;
    }
}
