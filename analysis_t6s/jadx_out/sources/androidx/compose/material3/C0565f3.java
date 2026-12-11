package androidx.compose.material3;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.material3.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0565f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T.b f10225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0601n f10226b;

    public C0565f3(SwipeToDismissBoxValue swipeToDismissBoxValue, T.b bVar, Function1 function1, Function1 function2) {
        this.f10225a = bVar;
        androidx.compose.animation.core.O o3 = AbstractC0571h.f10250a;
        this.f10226b = new C0601n(swipeToDismissBoxValue, function2, new p051dc.a() { // from class: androidx.compose.material3.SwipeToDismissBoxState$anchoredDraggableState$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final Float invoke() {
                return Float.valueOf(this.this$0.f10225a.k0(AbstractC0560e3.f10152a));
            }
        }, AbstractC0571h.f10250a, function1);
    }
}
