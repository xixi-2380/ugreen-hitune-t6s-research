package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends Ac.c implements androidx.compose.ui.n {
    public final Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11481d;

    public Q(Function1 function1, Function1 function2) {
        super(function2, 6);
        this.c = function1;
        this.f11481d = F0.a.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // Ac.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        return kotlin.jvm.internal.h.b(this.c, ((Q) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }
}
