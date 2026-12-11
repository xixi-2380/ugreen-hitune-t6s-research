package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.C0378f;
import androidx.compose.animation.core.C0380h;
import androidx.compose.animation.core.InterfaceC0379g;
import androidx.compose.runtime.C0674e0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "androidx.compose.material3.AppBarKt", f = "AppBar.kt", l = {2241, 2257}, m = "settleAppBar")
final class AppBarKt$settleAppBar$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public AppBarKt$settleAppBar$1(Continuation<? super AppBarKt$settleAppBar$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppBarKt$settleAppBar$1 appBarKt$settleAppBar$1;
        Ref$FloatRef ref$FloatRef;
        Ref$FloatRef ref$FloatRef2;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        float f10 = AbstractC0625s.f10476a;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            appBarKt$settleAppBar$1 = this;
        } else {
            appBarKt$settleAppBar$1 = new AppBarKt$settleAppBar$1(this);
        }
        Object obj2 = appBarKt$settleAppBar$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = appBarKt$settleAppBar$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            throw null;
        }
        if (i10 == 1) {
            ref$FloatRef = (Ref$FloatRef) appBarKt$settleAppBar$1.L$2;
            InterfaceC0379g interfaceC0379g = (InterfaceC0379g) appBarKt$settleAppBar$1.L$1;
            final L3 l3 = (L3) appBarKt$settleAppBar$1.L$0;
            kotlin.f.b(obj2);
            if (interfaceC0379g != null) {
                C0674e0 c0674e0 = l3.c;
                C0674e0 c0674e1 = l3.f9934a;
                if (c0674e0.k() < CropImageView.DEFAULT_ASPECT_RATIO && c0674e0.k() > c0674e1.k()) {
                    C0380h c0380hB = AbstractC0374b.b(30, c0674e0.k(), CropImageView.DEFAULT_ASPECT_RATIO);
                    C0674e0 c0674e2 = l3.f9934a;
                    Float f11 = new Float(((c0674e2.k() > CropImageView.DEFAULT_ASPECT_RATIO ? 1 : (c0674e2.k() == CropImageView.DEFAULT_ASPECT_RATIO ? 0 : -1)) == 0 ? 0.0f : l3.c.k() / c0674e2.k()) < 0.5f ? 0.0f : c0674e1.k());
                    Function1 function1 = new Function1() { // from class: androidx.compose.material3.AppBarKt$settleAppBar$3
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                            invoke((C0378f) obj3);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(C0378f c0378f) {
                            L3 l10 = l3;
                            l10.c.l(p000a.a.o(((Number) c0378f.f8236e.getValue()).floatValue(), l10.f9934a.k(), CropImageView.DEFAULT_ASPECT_RATIO));
                        }
                    };
                    appBarKt$settleAppBar$1.L$0 = ref$FloatRef;
                    appBarKt$settleAppBar$1.L$1 = null;
                    appBarKt$settleAppBar$1.L$2 = null;
                    appBarKt$settleAppBar$1.label = 2;
                    if (AbstractC0374b.j(c0380hB, f11, interfaceC0379g, false, function1, appBarKt$settleAppBar$1, 4) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$FloatRef2 = ref$FloatRef;
                }
            }
            return new T.o(J.c.a(CropImageView.DEFAULT_ASPECT_RATIO, ref$FloatRef.element));
        }
        if (i10 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ref$FloatRef2 = (Ref$FloatRef) appBarKt$settleAppBar$1.L$0;
        kotlin.f.b(obj2);
        ref$FloatRef = ref$FloatRef2;
        return new T.o(J.c.a(CropImageView.DEFAULT_ASPECT_RATIO, ref$FloatRef.element));
    }
}
