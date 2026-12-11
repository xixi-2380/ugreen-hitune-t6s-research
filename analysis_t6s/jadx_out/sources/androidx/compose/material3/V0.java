package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0601n f10039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f10040b = C0663c.J(null, androidx.compose.runtime.T.f10671f);

    public V0(DrawerValue drawerValue, Function1 function1) {
        this.f10039a = new C0601n(drawerValue, new Function1() { // from class: androidx.compose.material3.DrawerState$anchoredDraggableState$1
            public final Float invoke(float f10) {
                float f11 = AbstractC0559e2.f10150a;
                return Float.valueOf(f10 * 0.5f);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).floatValue());
            }
        }, new p051dc.a() { // from class: androidx.compose.material3.DrawerState$anchoredDraggableState$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Float invoke() {
                V0 v1 = this.this$0;
                T.b bVar = (T.b) v1.f10040b.getValue();
                if (bVar != null) {
                    return Float.valueOf(bVar.k0(AbstractC0559e2.f10150a));
                }
                throw new IllegalArgumentException(("The density on BottomDrawerState (" + v1 + ") was not set. Did you use BottomDrawer with the BottomDrawer composable?").toString());
            }
        }, AbstractC0559e2.c, function1);
    }

    public final Object a(SuspendLambda suspendLambda) {
        DrawerValue drawerValue = DrawerValue.Closed;
        androidx.compose.animation.core.Y y6 = AbstractC0559e2.c;
        C0601n c0601n = this.f10039a;
        Object objB = c0601n.b(drawerValue, MutatePriority.Default, new DrawerState$animateTo$3(this, c0601n.k.k(), y6, null), suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.m mVar = kotlin.m.f33901a;
        if (objB != coroutineSingletons) {
            objB = mVar;
        }
        return objB == coroutineSingletons ? objB : mVar;
    }
}
