package Sc;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f4767d = new y("must have no value parameters", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f4768e = new y("must have a single value parameter", 1);
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(String str, int i3) {
        super(str, 1);
        this.c = i3;
    }

    @Override // Sc.e
    public final boolean a(kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar) {
        switch (this.c) {
            case 0:
                return eVar.N().isEmpty();
            default:
                return eVar.N().size() == 1;
        }
    }
}
