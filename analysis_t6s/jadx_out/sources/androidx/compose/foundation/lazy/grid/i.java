package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends androidx.compose.foundation.lazy.layout.t implements t {
    public static final Function2 c = new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$Companion$DefaultSpan$1
        @Override // kotlin.jvm.functions.Function2
        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            return new C0477c(m105invoke_orMbw((n) obj, ((Number) obj2).intValue()));
        }

        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m105invoke_orMbw(n nVar, int i3) {
            return 1;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f8831a = new z(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B5.b f8832b = new B5.b(6);

    public i(Function1 function1) {
        function1.invoke(this);
    }

    @Override // androidx.compose.foundation.lazy.layout.t
    public final B5.b m() {
        return this.f8832b;
    }
}
