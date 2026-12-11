package androidx.compose.ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f11450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f11451b;

    public j(p pVar, p pVar2) {
        this.f11450a = pVar;
        this.f11451b = pVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.h.b(this.f11450a, jVar.f11450a) && kotlin.jvm.internal.h.b(this.f11451b, jVar.f11451b);
    }

    public final int hashCode() {
        return (this.f11451b.hashCode() * 31) + this.f11450a.hashCode();
    }

    @Override // androidx.compose.ui.p
    public final Object j(Object obj, Function2 function2) {
        return this.f11451b.j(this.f11450a.j(obj, function2), function2);
    }

    @Override // androidx.compose.ui.p
    public final boolean m(Function1 function1) {
        return this.f11450a.m(function1) && this.f11451b.m(function1);
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.t(new StringBuilder("["), (String) j("", new Function2() { // from class: androidx.compose.ui.CombinedModifier$toString$1
            @Override // kotlin.jvm.functions.Function2
            public final String invoke(String str, n nVar) {
                if (str.length() == 0) {
                    return nVar.toString();
                }
                return str + ", " + nVar;
            }
        }), ']');
    }
}
