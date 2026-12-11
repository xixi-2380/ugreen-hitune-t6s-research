package io.mimi.sdk.profile.cards;

import android.content.DialogInterface;
import com.ugreen.iot.R;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2074e;
import p107i.C1751d;
import p107i.C1754g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.cards.LogoutCardFragment$logOut$1", f = "LogoutCardFragment.kt", l = {69}, m = "invokeSuspend")
final class LogoutCardFragment$logOut$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ LogoutCardFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogoutCardFragment$logOut$1(LogoutCardFragment logoutCardFragment, Continuation<? super LogoutCardFragment$logOut$1> continuation) {
        super(2, continuation);
        this.this$0 = logoutCardFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1$lambda$0(LogoutCardFragment logoutCardFragment, DialogInterface dialogInterface, int i3) {
        Na.a aVar = ((io.mimi.sdk.profile.onboarding.h) logoutCardFragment.c.getValue()).f31812b;
        aVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) aVar.f3822a).a(new p176nb.m(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
        ((io.mimi.sdk.profile.personalized.g) logoutCardFragment.f31714b.getValue()).k();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LogoutCardFragment$logOut$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            C2074e c2074e = ((io.mimi.sdk.profile.personalized.g) this.this$0.f31714b.getValue()).f31865l;
            this.label = 1;
            obj = AbstractC2086k.m(c2074e, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        MimiUser mimiUser = (MimiUser) ((Oa.a) obj).f3916a;
        C1754g c1754g = new C1754g(this.this$0.requireContext(), R.style.Dialog_Mimi_Destructive);
        final LogoutCardFragment logoutCardFragment = this.this$0;
        if (mimiUser == null || !io.mimi.sdk.profile.o.c(mimiUser)) {
            c1754g.b(R.string.mimi_action_reset_anon_confirmation_title);
            c1754g.a(R.string.mimi_action_reset_anon_confirmation_message);
        } else {
            c1754g.b(R.string.mimi_action_reset_user_confirmation_title);
        }
        CharSequence text = ((p186ob.h) logoutCardFragment.f31715d.k(logoutCardFragment, LogoutCardFragment.f31713e[0])).f36339b.getText();
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: io.mimi.sdk.profile.cards.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                LogoutCardFragment$logOut$1.invokeSuspend$lambda$1$lambda$0(logoutCardFragment, dialogInterface, i10);
            }
        };
        C1751d c1751d = c1754g.f30957a;
        c1751d.f30916g = text;
        c1751d.f30917h = onClickListener;
        c1754g.setNegativeButton(R.string.mimi_generic_action_cancel, null);
        c1754g.c();
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((LogoutCardFragment$logOut$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
