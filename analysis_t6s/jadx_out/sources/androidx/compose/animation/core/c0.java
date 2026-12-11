package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface c0 {
    boolean a();

    long b(AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3);

    default AbstractC0385m m(AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return r(b(abstractC0385m, abstractC0385m2, abstractC0385m3), abstractC0385m, abstractC0385m2, abstractC0385m3);
    }

    AbstractC0385m r(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3);

    AbstractC0385m w(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3);
}
