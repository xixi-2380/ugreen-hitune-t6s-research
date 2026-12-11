package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.InterfaceC0379g;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/material3/g;", "Landroidx/compose/material3/S0;", "Landroidx/compose/material3/DrawerValue;", "anchors", "latestTarget", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/material3/g;Landroidx/compose/material3/S0;Landroidx/compose/material3/DrawerValue;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.material3.DrawerState$animateTo$3", f = "NavigationDrawer.kt", l = {246}, m = "invokeSuspend")
final class DrawerState$animateTo$3 extends SuspendLambda implements p051dc.p {
    final /* synthetic */ InterfaceC0379g $animationSpec;
    final /* synthetic */ float $velocity;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ V0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerState$animateTo$3(V0 v1, float f10, InterfaceC0379g interfaceC0379g, Continuation<? super DrawerState$animateTo$3> continuation) {
        super(4, continuation);
        this.this$0 = v1;
        this.$velocity = f10;
        this.$animationSpec = interfaceC0379g;
    }

    @Override // p051dc.p
    public final Object invoke(InterfaceC0566g interfaceC0566g, S0 s10, DrawerValue drawerValue, Continuation<? super kotlin.m> continuation) {
        DrawerState$animateTo$3 drawerState$animateTo$3 = new DrawerState$animateTo$3(this.this$0, this.$velocity, this.$animationSpec, continuation);
        drawerState$animateTo$3.L$0 = interfaceC0566g;
        drawerState$animateTo$3.L$1 = s10;
        drawerState$animateTo$3.L$2 = drawerValue;
        return drawerState$animateTo$3.invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            final InterfaceC0566g interfaceC0566g = (InterfaceC0566g) this.L$0;
            float fC = ((D1) ((S0) this.L$1)).c((DrawerValue) this.L$2);
            if (!Float.isNaN(fC)) {
                final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                float fK = Float.isNaN(this.this$0.f10039a.j.k()) ? CropImageView.DEFAULT_ASPECT_RATIO : this.this$0.f10039a.j.k();
                ref$FloatRef.element = fK;
                float f10 = this.$velocity;
                InterfaceC0379g interfaceC0379g = this.$animationSpec;
                Function2 function2 = new Function2() { // from class: androidx.compose.material3.DrawerState$animateTo$3.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(float f11, float f12) {
                        C0601n c0601n = ((C0586k) interfaceC0566g).f10308a;
                        c0601n.j.l(f11);
                        c0601n.k.l(f12);
                        ref$FloatRef.element = f11;
                    }
                };
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (AbstractC0374b.c(fK, fC, f10, interfaceC0379g, function2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }
}
