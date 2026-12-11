package androidx.compose.foundation.text.selection;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.H f9394a = new androidx.compose.runtime.H(new p051dc.a() { // from class: androidx.compose.foundation.text.selection.SelectionRegistrarKt$LocalSelectionRegistrar$1
        @Override // p051dc.a
        public final E invoke() {
            return null;
        }
    });

    public static final boolean a(E e10, long j) {
        Map mapA;
        if (e10 == null || (mapA = ((G) e10).a()) == null) {
            return false;
        }
        return mapA.containsKey(Long.valueOf(j));
    }
}
