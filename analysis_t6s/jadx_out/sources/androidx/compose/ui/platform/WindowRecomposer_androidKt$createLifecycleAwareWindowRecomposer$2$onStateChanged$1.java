package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.C0701s0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.InterfaceC2117g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", f = "WindowRecomposer.android.kt", l = {394}, m = "invokeSuspend")
final class WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ C0701s0 $recomposer;
    final /* synthetic */ e1 $self;
    final /* synthetic */ androidx.p011lifecycle.C $source;
    final /* synthetic */ Ref$ObjectRef<C0830s0> $systemDurationScaleSettingConsumer;
    final /* synthetic */ View $this_createLifecycleAwareWindowRecomposer;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(Ref$ObjectRef<C0830s0> ref$ObjectRef, C0701s0 c0701s0, androidx.p011lifecycle.C c, e1 e1Var, View view, Continuation<? super WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1> continuation) {
        super(2, continuation);
        this.$systemDurationScaleSettingConsumer = ref$ObjectRef;
        this.$recomposer = c0701s0;
        this.$source = c;
        this.$self = e1Var;
        this.$this_createLifecycleAwareWindowRecomposer = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 = new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.$systemDurationScaleSettingConsumer, this.$recomposer, this.$source, this.$self, this.$this_createLifecycleAwareWindowRecomposer, continuation);
        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1.L$0 = obj;
        return windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC2117g0 interfaceC2117g0;
        kotlinx.coroutines.x0 x0VarA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC2117g0 = (InterfaceC2117g0) this.L$0;
            try {
                kotlin.f.b(obj);
                if (interfaceC2117g0 != null) {
                    interfaceC2117g0.a(null);
                }
                this.$source.getLifecycle().c(this.$self);
                return kotlin.m.f33901a;
            } catch (Throwable th) {
                th = th;
                if (interfaceC2117g0 != null) {
                    interfaceC2117g0.a(null);
                }
                this.$source.getLifecycle().c(this.$self);
                throw th;
            }
        }
        kotlin.f.b(obj);
        kotlinx.coroutines.B b10 = (kotlinx.coroutines.B) this.L$0;
        try {
            C0830s0 c0830s0 = this.$systemDurationScaleSettingConsumer.element;
            if (c0830s0 != null) {
                kotlinx.coroutines.flow.T0 t0A = g1.a(this.$this_createLifecycleAwareWindowRecomposer.getContext().getApplicationContext());
                c0830s0.f12058a.l(((Number) t0A.getValue()).floatValue());
                x0VarA = kotlinx.coroutines.D.A(b10, null, null, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1(t0A, c0830s0, null), 3);
            } else {
                x0VarA = null;
            }
            try {
                C0701s0 c0701s0 = this.$recomposer;
                this.L$0 = x0VarA;
                this.label = 1;
                if (c0701s0.G(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                interfaceC2117g0 = x0VarA;
                if (interfaceC2117g0 != null) {
                    interfaceC2117g0.a(null);
                }
                this.$source.getLifecycle().c(this.$self);
                return kotlin.m.f33901a;
            } catch (Throwable th2) {
                interfaceC2117g0 = x0VarA;
                th = th2;
                if (interfaceC2117g0 != null) {
                    interfaceC2117g0.a(null);
                }
                this.$source.getLifecycle().c(this.$self);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            interfaceC2117g0 = null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
