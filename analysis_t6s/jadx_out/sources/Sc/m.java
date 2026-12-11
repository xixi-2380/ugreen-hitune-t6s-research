package Sc;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f4731d = new m("must be a member function", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f4732e = new m("must be a member or an extension function", 1);
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(String str, int i3) {
        super(str, 0);
        this.c = i3;
    }

    @Override // Sc.e
    public final boolean a(kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar) {
        switch (this.c) {
            case 0:
                return eVar.k != null;
            default:
                return (eVar.k == null && eVar.j == null) ? false : true;
        }
    }
}
