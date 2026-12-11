package io.mimi.sdk.profile.cards;

import Db.h0;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.H;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/cards/CreateHearingIdCardFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CreateHearingIdCardFragment extends H {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f31700e = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(CreateHearingIdCardFragment.class, "binding", "getBinding()Lio/mimi/sdk/profile/databinding/MimiFragmentCreateHearingIdCardBinding;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f31701b;
    public final I2.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I2.b f31702d;

    public CreateHearingIdCardFragment() {
        super(R.layout.mimi_fragment_create_hearing_id_card);
        this.f31701b = com.facebook.imagepipeline.nativecode.b.o0(this, CreateHearingIdCardFragment$binding$2.INSTANCE);
        final p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.profile.cards.CreateHearingIdCardFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.CreateHearingIdCardFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar.invoke();
            }
        });
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar2 = null;
        this.c = new I2.b(lVar.b(io.mimi.sdk.profile.onboarding.b.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.CreateHearingIdCardFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                kotlin.jvm.internal.h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.CreateHearingIdCardFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                k0 defaultViewModelProviderFactory;
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                if (interfaceC0956n == null || (defaultViewModelProviderFactory = interfaceC0956n.getDefaultViewModelProviderFactory()) == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                kotlin.jvm.internal.h.f(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.CreateHearingIdCardFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                if (aVar3 != null && (cVar = (C0.c) aVar3.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                C0.c defaultViewModelCreationExtras = interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? C0.a.f521b : defaultViewModelCreationExtras;
            }
        });
        p051dc.a aVar3 = new p051dc.a() { // from class: io.mimi.sdk.profile.cards.CreateHearingIdCardFragment$mimiSharedProfileViewModel$2
            @Override // p051dc.a
            public final k0 invoke() {
                return io.mimi.sdk.profile.k.f31783g;
            }
        };
        this.f31702d = new I2.b(lVar.b(io.mimi.sdk.profile.k.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.CreateHearingIdCardFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, aVar3 == null ? new p051dc.a() { // from class: io.mimi.sdk.profile.cards.CreateHearingIdCardFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        } : aVar3, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.CreateHearingIdCardFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar4 = aVar2;
                return (aVar4 == null || (cVar = (C0.c) aVar4.invoke()) == null) ? AbstractC1141j.c(this, "requireActivity().defaultViewModelCreationExtras") : cVar;
            }
        });
    }

    public static final void i(CreateHearingIdCardFragment createHearingIdCardFragment, boolean z10) {
        J j = createHearingIdCardFragment.f31701b;
        y[] yVarArr = f31700e;
        Button button = ((p186ob.b) j.k(createHearingIdCardFragment, yVarArr[0])).f36319l;
        LottieAnimationView lottieAnimationView = ((p186ob.b) createHearingIdCardFragment.f31701b.k(createHearingIdCardFragment, yVarArr[0])).j;
        button.setVisibility(z10 ? 4 : 0);
        lottieAnimationView.setVisibility(z10 ? 0 : 8);
        if (z10) {
            new io.mimi.sdk.ux.util.d(lottieAnimationView, 14).b(ActivityIndicator$State.RUNNING, false);
        } else {
            lottieAnimationView.setImageDrawable(null);
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        p186ob.b bVar = (p186ob.b) this.f31701b.k(this, f31700e[0]);
        bVar.k.setText(R.string.mimi_profile_state_onboarding_card_create_message);
        bVar.f36320m.setText(R.string.mimi_profile_state_onboarding_card_create_step_enjoy);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.b(bVar.f36319l, io.mimi.sdk.profile.l.f31788a, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.CreateHearingIdCardFragment$setContent$1$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final Object invoke() {
                io.mimi.sdk.profile.onboarding.b bVar2 = (io.mimi.sdk.profile.onboarding.b) this.this$0.c.getValue();
                h0 h0Var = bVar2.f31800b;
                h0Var.getClass();
                ((io.mimi.sdk.core.internal.analytics.d) h0Var.f1012a).a(new p200pb.c(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
                bVar2.c.c("CreateHearingIdCardFragment");
                return ((io.mimi.sdk.profile.k) this.this$0.f31702d.getValue()).i();
            }
        });
        io.mimi.sdk.profile.o.d(this, Lifecycle$State.STARTED, new CreateHearingIdCardFragment$observeTestFlowLaunchState$1(this, null));
    }
}
