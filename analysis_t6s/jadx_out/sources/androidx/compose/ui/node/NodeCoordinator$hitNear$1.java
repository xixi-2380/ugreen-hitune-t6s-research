package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NodeCoordinator$hitNear$1 extends Lambda implements p051dc.a {
    final /* synthetic */ float $distanceFromEdge;
    final /* synthetic */ C0784p $hitTestResult;
    final /* synthetic */ X $hitTestSource;
    final /* synthetic */ boolean $isInLayer;
    final /* synthetic */ boolean $isTouchEvent;
    final /* synthetic */ long $pointerPosition;
    final /* synthetic */ androidx.compose.ui.o $this_hitNear;
    final /* synthetic */ Y this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodeCoordinator$hitNear$1(Y y6, androidx.compose.ui.o oVar, X x, long j, C0784p c0784p, boolean z10, boolean z11, float f10) {
        super(0);
        this.this$0 = y6;
        this.$this_hitNear = oVar;
        this.$hitTestSource = x;
        this.$pointerPosition = j;
        this.$hitTestResult = c0784p;
        this.$isTouchEvent = z10;
        this.$isInLayer = z11;
        this.$distanceFromEdge = f10;
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m323invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m323invoke() {
        Y y6 = this.this$0;
        androidx.compose.ui.o oVarD = E.d(this.$this_hitNear, this.$hitTestSource.b());
        X x = this.$hitTestSource;
        long j = this.$pointerPosition;
        C0784p c0784p = this.$hitTestResult;
        boolean z10 = this.$isTouchEvent;
        boolean z11 = this.$isInLayer;
        float f10 = this.$distanceFromEdge;
        Function1 function1 = Y.f11674B;
        if (oVarD == null) {
            y6.S0(x, j, c0784p, z10, z11);
        } else {
            y6.getClass();
            c0784p.b(oVarD, f10, z11, new NodeCoordinator$hitNear$1(y6, oVarD, x, j, c0784p, z10, z11, f10));
        }
    }
}
