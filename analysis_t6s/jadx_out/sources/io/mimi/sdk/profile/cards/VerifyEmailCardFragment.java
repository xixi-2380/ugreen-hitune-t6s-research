package io.mimi.sdk.profile.cards;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.H;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/cards/VerifyEmailCardFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VerifyEmailCardFragment extends H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f31732d = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(VerifyEmailCardFragment.class, "binding", "getBinding()Lio/mimi/sdk/profile/databinding/MimiFragmentProfileWarnCardBinding;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I2.b f31733b;
    public final J c;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.cards.VerifyEmailCardFragment$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.cards.VerifyEmailCardFragment$onViewCreated$2", f = "VerifyEmailCardFragment.kt", l = {38}, m = "invokeSuspend")
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Continuation<?> continuation) {
            return VerifyEmailCardFragment.this.new AnonymousClass2(this.$view, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
            VerifyEmailCardFragment verifyEmailCardFragment = VerifyEmailCardFragment.this;
            View view = this.$view;
            this.label = 1;
            Object objC = ((io.mimi.sdk.profile.personalized.g) verifyEmailCardFragment.f31733b.getValue()).f31871r.c(new a(6, view), this);
            if (objC != coroutineSingletons) {
                objC = mVar;
            }
            return objC == coroutineSingletons ? coroutineSingletons : mVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public VerifyEmailCardFragment() {
        super(R.layout.mimi_fragment_profile_warn_card);
        final p051dc.a aVar = null;
        this.f31733b = new I2.b(kotlin.jvm.internal.k.f33897a.b(io.mimi.sdk.profile.personalized.g.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.VerifyEmailCardFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.VerifyEmailCardFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.VerifyEmailCardFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar2 = aVar;
                return (aVar2 == null || (cVar = (C0.c) aVar2.invoke()) == null) ? AbstractC1141j.c(this, "requireActivity().defaultViewModelCreationExtras") : cVar;
            }
        });
        this.c = com.facebook.imagepipeline.nativecode.b.o0(this, VerifyEmailCardFragment$binding$2.INSTANCE);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        view.setVisibility(8);
        p186ob.l lVar = (p186ob.l) this.c.k(this, f31732d[0]);
        lVar.c.setImageResource(R.drawable.mimi_ic_email);
        lVar.f36349d.setText(R.string.mimi_profile_state_general_authverification_prompt);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.b(view, io.mimi.sdk.profile.l.f31788a, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.VerifyEmailCardFragment$onViewCreated$1$2
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m589invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m589invoke() {
                VerifyEmailCardFragment verifyEmailCardFragment = this.this$0;
                y[] yVarArr = VerifyEmailCardFragment.f31732d;
                Context contextRequireContext = verifyEmailCardFragment.requireContext();
                kotlin.jvm.internal.h.f(contextRequireContext, "requireContext()");
                io.mimi.sdk.ux.util.f.c(contextRequireContext, null);
            }
        });
        io.mimi.sdk.profile.o.d(this, Lifecycle$State.STARTED, new AnonymousClass2(view, null));
    }
}
