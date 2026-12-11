package androidx.compose.foundation.text;

import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1", f = "CoreTextField.kt", l = {330}, m = "invokeSuspend")
public final class CoreTextFieldKt$CoreTextField$focusModifier$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ androidx.compose.foundation.relocation.d $bringIntoViewRequester;
    final /* synthetic */ J $layoutResult;
    final /* synthetic */ androidx.compose.ui.text.input.q $offsetMapping;
    final /* synthetic */ I $state;
    final /* synthetic */ androidx.compose.ui.text.input.w $value;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$focusModifier$1$1$1(androidx.compose.foundation.relocation.d dVar, androidx.compose.ui.text.input.w wVar, I i3, J j, androidx.compose.ui.text.input.q qVar, Continuation<? super CoreTextFieldKt$CoreTextField$focusModifier$1$1$1> continuation) {
        super(2, continuation);
        this.$bringIntoViewRequester = dVar;
        this.$value = wVar;
        this.$state = i3;
        this.$layoutResult = j;
        this.$offsetMapping = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1(this.$bringIntoViewRequester, this.$value, this.$state, this.$layoutResult, this.$offsetMapping, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        F.d dVarB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return mVar;
        }
        kotlin.f.b(obj);
        androidx.compose.foundation.relocation.d dVar = this.$bringIntoViewRequester;
        androidx.compose.ui.text.input.w wVar = this.$value;
        y yVar = this.$state.f9198a;
        androidx.compose.ui.text.z zVar = this.$layoutResult.f9217a;
        androidx.compose.ui.text.input.q qVar = this.$offsetMapping;
        this.label = 1;
        int iG = qVar.g(androidx.compose.ui.text.A.e(wVar.f12345b));
        if (iG < zVar.f12468a.f12460a.f12237a.length()) {
            dVarB = zVar.b(iG);
        } else {
            dVarB = iG != 0 ? zVar.b(iG - 1) : new F.d(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, (int) (B.a(yVar.f9525b, yVar.f9529g, yVar.f9530h, B.f9174a, 1) & 4294967295L));
        }
        Object objA = ((androidx.compose.foundation.relocation.e) dVar).a(dVarB, this);
        if (objA != coroutineSingletons) {
            objA = mVar;
        }
        return objA == coroutineSingletons ? coroutineSingletons : mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((CoreTextFieldKt$CoreTextField$focusModifier$1$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
