package androidx.compose.ui.platform;

import android.view.inputmethod.InputConnection;
import com.alibaba.fastjson.asm.Opcodes;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/m0;", "methodSession", "", "<anonymous>", "(Landroidx/compose/ui/platform/m0;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3", f = "AndroidPlatformTextInputSession.android.kt", l = {Opcodes.IFLE}, m = "invokeSuspend")
final class AndroidPlatformTextInputSession$startInputMethod$3 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ O this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidPlatformTextInputSession$startInputMethod$3(O o3, Continuation<? super AndroidPlatformTextInputSession$startInputMethod$3> continuation) {
        super(2, continuation);
        this.this$0 = o3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        AndroidPlatformTextInputSession$startInputMethod$3 androidPlatformTextInputSession$startInputMethod$3 = new AndroidPlatformTextInputSession$startInputMethod$3(this.this$0, continuation);
        androidPlatformTextInputSession$startInputMethod$3.L$0 = obj;
        return androidPlatformTextInputSession$startInputMethod$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0819m0 c0819m0, Continuation<?> continuation) {
        return ((AndroidPlatformTextInputSession$startInputMethod$3) create(c0819m0, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            final C0819m0 c0819m0 = (C0819m0) this.L$0;
            final O o3 = this.this$0;
            this.L$0 = c0819m0;
            this.L$1 = o3;
            this.label = 1;
            C2122k c2122k = new C2122k(1, J.c.J(this));
            c2122k.r();
            o3.f11858b.d();
            c2122k.t(new Function1() { // from class: androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Throwable) obj2);
                    return kotlin.m.f33901a;
                }

                public final void invoke(Throwable th) {
                    InputConnection inputConnection;
                    C0819m0 c0819m1 = c0819m0;
                    synchronized (c0819m1.c) {
                        c0819m1.f11976e = true;
                        androidx.compose.ui.text.input.n nVar = c0819m1.f11975d;
                        if (nVar != null && (inputConnection = nVar.f12328b) != null) {
                            nVar.a(inputConnection);
                            nVar.f12328b = null;
                        }
                        c0819m1.f11975d = null;
                    }
                    ((androidx.compose.ui.text.input.A) o3.f11858b.f12346a).b();
                }
            });
            if (c2122k.q() == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }
}
