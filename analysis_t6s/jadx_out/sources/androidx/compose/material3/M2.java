package androidx.compose.material3;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class M2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9941b;
    public final C0601n c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T.b f9942d;

    public M2(boolean z10, SheetValue sheetValue, Function1 function1, boolean z11) {
        this.f9940a = z10;
        this.f9941b = z11;
        if (z10 && sheetValue == SheetValue.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        if (z11 && sheetValue == SheetValue.Hidden) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.");
        }
        androidx.compose.animation.core.O o3 = AbstractC0571h.f10250a;
        this.c = new C0601n(sheetValue, new Function1() { // from class: androidx.compose.material3.SheetState$anchoredDraggableState$1
            {
                super(1);
            }

            public final Float invoke(float f10) {
                T.b bVar = this.this$0.f9942d;
                if (bVar != null) {
                    return Float.valueOf(bVar.k0(56));
                }
                throw new IllegalArgumentException("SheetState did not have a density attached. Are you using SheetState with BottomSheetScaffold or ModalBottomSheet component?");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).floatValue());
            }
        }, new p051dc.a() { // from class: androidx.compose.material3.SheetState$anchoredDraggableState$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Float invoke() {
                T.b bVar = this.this$0.f9942d;
                if (bVar != null) {
                    return Float.valueOf(bVar.k0(125));
                }
                throw new IllegalArgumentException("SheetState did not have a density attached. Are you using SheetState with BottomSheetScaffold or ModalBottomSheet component?");
            }
        }, AbstractC0571h.f10250a, function1);
    }

    public static Object a(M2 m2, SheetValue sheetValue, SuspendLambda suspendLambda) {
        Object objY = AbstractC0581j.y(m2.c, sheetValue, m2.c.k.k(), suspendLambda);
        return objY == CoroutineSingletons.COROUTINE_SUSPENDED ? objY : kotlin.m.f33901a;
    }

    public final SheetValue b() {
        return (SheetValue) this.c.f10357g.getValue();
    }

    public final Object c(SuspendLambda suspendLambda) {
        if (this.f9941b) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        }
        Object objA = a(this, SheetValue.Hidden, suspendLambda);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : kotlin.m.f33901a;
    }

    public final boolean d() {
        return this.c.f10357g.getValue() != SheetValue.Hidden;
    }

    public final Object e(SuspendLambda suspendLambda) {
        if (this.f9940a) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        Object objA = a(this, SheetValue.PartiallyExpanded, suspendLambda);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : kotlin.m.f33901a;
    }

    public M2(boolean z10, T.b bVar, SheetValue sheetValue, Function1 function1, boolean z11) {
        this(z10, sheetValue, function1, z11);
        this.f9942d = bVar;
    }
}
