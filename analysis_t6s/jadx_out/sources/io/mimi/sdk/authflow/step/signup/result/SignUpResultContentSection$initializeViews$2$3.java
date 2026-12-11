package io.mimi.sdk.authflow.step.signup.result;

import Wb.c;
import Zc.e;
import android.content.Context;
import io.mimi.sdk.ux.util.f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.Z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SignUpResultContentSection$initializeViews$2$3 extends FunctionReferenceImpl implements p051dc.a {
    public SignUpResultContentSection$initializeViews$2$3(Object obj) {
        super(0, obj, SignUpResultContentSection.class, "openEmailBtnPressed", "openEmailBtnPressed()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m553invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m553invoke() {
        final SignUpResultContentSection signUpResultContentSection = (SignUpResultContentSection) this.receiver;
        Context context = signUpResultContentSection.f32602a.getContext();
        h.f(context, "view.context");
        f.c(context, new p051dc.a() { // from class: io.mimi.sdk.authflow.step.signup.result.SignUpResultContentSection$openEmailBtnPressed$1

            /* JADX INFO: renamed from: io.mimi.sdk.authflow.step.signup.result.SignUpResultContentSection$openEmailBtnPressed$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
            @c(c = "io.mimi.sdk.authflow.step.signup.result.SignUpResultContentSection$openEmailBtnPressed$1$1", f = "SignUpResultContentSection.kt", l = {64}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ SignUpResultContentSection this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(SignUpResultContentSection signUpResultContentSection, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = signUpResultContentSection;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<m> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i3 = this.label;
                    if (i3 == 0) {
                        kotlin.f.b(obj);
                        this.label = 1;
                        if (D.m(1000L, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.f.b(obj);
                    }
                    Function1 function1 = this.this$0.f31286d;
                    if (function1 != null) {
                        function1.invoke(null);
                        return m.f33901a;
                    }
                    h.n("close");
                    throw null;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(B b10, Continuation<? super m> continuation) {
                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
                }
            }

            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m554invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m554invoke() {
                e eVar = L.f35054a;
                D.A(Z.f35069a, kotlinx.coroutines.internal.m.f35302a, null, new AnonymousClass1(signUpResultContentSection, null), 2);
            }
        });
    }
}
