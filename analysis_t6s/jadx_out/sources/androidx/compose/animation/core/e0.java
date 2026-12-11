package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface e0 extends f0 {
    @Override // androidx.compose.animation.core.c0
    default long b(AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return ((long) (n() + i())) * 1000000;
    }

    int i();

    int n();
}
