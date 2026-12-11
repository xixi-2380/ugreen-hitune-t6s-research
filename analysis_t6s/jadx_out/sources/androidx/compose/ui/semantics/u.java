package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function2 f12166b;
    public boolean c;

    public u(String str, Function2 function2) {
        this.f12165a = str;
        this.f12166b = function2;
    }

    public final void a(v vVar, Object obj) {
        ((k) vVar).d(this, obj);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f12165a;
    }

    public /* synthetic */ u(String str) {
        this(str, new Function2() { // from class: androidx.compose.ui.semantics.SemanticsPropertyKey$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return obj == null ? obj2 : obj;
            }
        });
    }

    public u(Function2 function2, boolean z10, String str) {
        this(str, function2);
        this.c = z10;
    }
}
