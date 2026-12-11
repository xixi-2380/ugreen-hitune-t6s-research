package androidx.compose.foundation.text;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.Q0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.H0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2", f = "CoreTextField.kt", l = {348}, m = "invokeSuspend")
final class CoreTextFieldKt$CoreTextField$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ androidx.compose.ui.text.input.l $imeOptions;
    final /* synthetic */ androidx.compose.foundation.text.selection.N $manager;
    final /* synthetic */ I $state;
    final /* synthetic */ androidx.compose.ui.text.input.x $textInputService;
    final /* synthetic */ Q0 $writeable$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$2(I i3, Q0 q3, androidx.compose.ui.text.input.x xVar, androidx.compose.foundation.text.selection.N n6, androidx.compose.ui.text.input.l lVar, Continuation<? super CoreTextFieldKt$CoreTextField$2> continuation) {
        super(2, continuation);
        this.$state = i3;
        this.$writeable$delegate = q3;
        this.$textInputService = xVar;
        this.$manager = n6;
        this.$imeOptions = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new CoreTextFieldKt$CoreTextField$2(this.$state, this.$writeable$delegate, this.$textInputService, this.$manager, this.$imeOptions, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                final Q0 q3 = this.$writeable$delegate;
                H0 h0S = C0663c.S(new p051dc.a() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2.1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Boolean invoke() {
                        Boolean bool = (Boolean) q3.getValue();
                        bool.getClass();
                        return bool;
                    }
                });
                C0501h c0501h = new C0501h(this.$state, this.$textInputService, this.$manager, this.$imeOptions);
                this.label = 1;
                if (h0S.c(c0501h, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            AbstractC0498e.j(this.$state);
            return kotlin.m.f33901a;
        } catch (Throwable th) {
            AbstractC0498e.j(this.$state);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((CoreTextFieldKt$CoreTextField$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
