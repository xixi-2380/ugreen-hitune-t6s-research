package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f8707a = new f0();

    @Override // androidx.compose.foundation.layout.e0
    public final androidx.compose.ui.p a(androidx.compose.ui.p pVar, float f10) {
        if (f10 > 0.0d) {
            if (f10 > Float.MAX_VALUE) {
                f10 = Float.MAX_VALUE;
            }
            return pVar.f0(new LayoutWeightElement(f10, true));
        }
        throw new IllegalArgumentException(("invalid weight " + f10 + "; must be greater than zero").toString());
    }
}
