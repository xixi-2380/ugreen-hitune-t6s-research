package androidx.compose.foundation;

import androidx.appcompat.widget.d1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/MagnifierElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/T;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MagnifierElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lambda f8363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lambda f8364b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f0 f8365d;

    /* JADX WARN: Multi-variable type inference failed */
    public MagnifierElement(Function1 function1, Function1 function2, long j, f0 f0Var) {
        this.f8363a = (Lambda) function1;
        this.f8364b = (Lambda) function2;
        this.c = j;
        this.f8365d = f0Var;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new T(this.f8363a, this.f8364b, this.c, this.f8365d);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        T t3 = (T) oVar;
        float f10 = t3.f8375p;
        long j = t3.f8377r;
        float f11 = t3.f8378s;
        float f12 = t3.f8379t;
        boolean z10 = t3.f8380u;
        f0 f0Var = t3.f8381v;
        t3.f8373n = this.f8363a;
        t3.f8375p = Float.NaN;
        t3.f8376q = true;
        long j2 = this.c;
        t3.f8377r = j2;
        t3.f8378s = Float.NaN;
        t3.f8379t = Float.NaN;
        t3.f8380u = true;
        t3.f8374o = this.f8364b;
        f0 f0Var2 = this.f8365d;
        t3.f8381v = f0Var2;
        if (t3.f8382y == null || !(Float.NaN == f10 || f0Var2.b())) {
            t3.M0();
        } else {
            int i3 = T.g.f4788d;
            if (j2 != j || !T.e.a(Float.NaN, f11) || !T.e.a(Float.NaN, f12) || true != z10 || !f0Var2.equals(f0Var)) {
                t3.M0();
            }
        }
        t3.O0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        this.f8363a.equals(((MagnifierElement) obj).f8363a);
        return false;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iE = d1.e(d1.b(this.f8363a.hashCode() * 961, Float.NaN, 31), 31, true);
        int i3 = T.g.f4788d;
        return this.f8365d.hashCode() + ((this.f8364b.hashCode() + d1.e(d1.b(d1.b(d1.d(iE, 31, this.c), Float.NaN, 31), Float.NaN, 31), 31, true)) * 31);
    }
}
