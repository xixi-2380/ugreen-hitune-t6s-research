package androidx.compose.ui.node;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V f11673a;

    static {
        V v3 = new V();
        v3.f11759d = -1;
        f11673a = v3;
    }

    public static final int a(androidx.compose.ui.n nVar, androidx.compose.ui.n nVar2) {
        if (kotlin.jvm.internal.h.b(nVar, nVar2)) {
            return 2;
        }
        if (androidx.compose.ui.a.a(nVar, nVar2)) {
            return 1;
        }
        return ((nVar instanceof ForceUpdateElement) && androidx.compose.ui.a.a(((ForceUpdateElement) nVar).f11583a, nVar2)) ? 1 : 0;
    }
}
