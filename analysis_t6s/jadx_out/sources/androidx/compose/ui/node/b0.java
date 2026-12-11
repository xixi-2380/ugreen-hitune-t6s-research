package androidx.compose.ui.node;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Function1 f11706b = new Function1() { // from class: androidx.compose.ui.node.ObserverNodeOwnerScope$Companion$OnObserveReadsChanged$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((b0) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(b0 b0Var) {
            if (b0Var.R()) {
                b0Var.f11707a.J();
            }
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f11707a;

    public b0(a0 a0Var) {
        this.f11707a = a0Var;
    }

    @Override // androidx.compose.ui.node.g0
    public final boolean R() {
        return ((androidx.compose.ui.o) this.f11707a).f11757a.f11766m;
    }
}
