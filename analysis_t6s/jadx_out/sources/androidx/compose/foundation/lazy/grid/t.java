package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface t {
    static void b(t tVar, int i3, androidx.compose.runtime.internal.a aVar) {
        ((i) tVar).f8832b.c(i3, new h(i.c, new Function1() { // from class: androidx.compose.foundation.lazy.grid.LazyGridScope$items$1
            public final Void invoke(int i10) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, aVar));
    }
}
