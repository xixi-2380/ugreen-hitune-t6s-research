package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface T {
    Object a();

    Object b();

    default boolean c(Object obj, Object obj2) {
        return kotlin.jvm.internal.h.b(obj, b()) && kotlin.jvm.internal.h.b(obj2, a());
    }
}
