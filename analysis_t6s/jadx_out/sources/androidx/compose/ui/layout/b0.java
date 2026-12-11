package androidx.compose.ui.layout;

import androidx.compose.runtime.AbstractC0695p;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f11495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C f11496b;
    public final Function2 c = new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.ui.node.B) obj, (b0) obj2);
            return kotlin.m.f33901a;
        }

        public final void invoke(androidx.compose.ui.node.B b10, b0 b0Var) {
            b0 b0Var2 = this.this$0;
            C c = b10.f11549B;
            if (c == null) {
                c = new C(b10, b0Var2.f11495a);
                b10.f11549B = c;
            }
            b0Var2.f11496b = c;
            this.this$0.a().d();
            C cA = this.this$0.a();
            e0 e0Var = this.this$0.f11495a;
            if (cA.c != e0Var) {
                cA.c = e0Var;
                cA.e(false);
                androidx.compose.ui.node.B.O(cA.f11455a, false, 3);
            }
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f11497d = new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setCompositionContext$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.ui.node.B) obj, (AbstractC0695p) obj2);
            return kotlin.m.f33901a;
        }

        public final void invoke(androidx.compose.ui.node.B b10, AbstractC0695p abstractC0695p) {
            this.this$0.a().f11456b = abstractC0695p;
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function2 f11498e = new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setMeasurePolicy$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.ui.node.B) obj, (Function2) obj2);
            return kotlin.m.f33901a;
        }

        public final void invoke(androidx.compose.ui.node.B b10, Function2 function2) {
            C cA = this.this$0.a();
            b10.W(new C0768z(cA, function2, cA.f11467p));
        }
    };

    public b0(e0 e0Var) {
        this.f11495a = e0Var;
    }

    public final C a() {
        C c = this.f11496b;
        if (c != null) {
            return c;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }
}
