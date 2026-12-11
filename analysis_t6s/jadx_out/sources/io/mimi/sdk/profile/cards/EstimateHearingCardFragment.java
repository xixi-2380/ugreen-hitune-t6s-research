package io.mimi.sdk.profile.cards;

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
import com.ugreen.iot.R;
import io.mimi.sdk.profile.onboarding.r;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import io.mimi.sdk.ux.widget.StyledNumberPicker;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/cards/EstimateHearingCardFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EstimateHearingCardFragment extends H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f31703d = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(EstimateHearingCardFragment.class, "binding", "getBinding()Lio/mimi/sdk/profile/databinding/MimiFragmentEstimateHearingCardBinding;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f31704b;
    public final I2.b c;

    public EstimateHearingCardFragment() {
        super(R.layout.mimi_fragment_estimate_hearing_card);
        this.f31704b = com.facebook.imagepipeline.nativecode.b.o0(this, EstimateHearingCardFragment$binding$2.INSTANCE);
        final p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.profile.cards.EstimateHearingCardFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.EstimateHearingCardFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar.invoke();
            }
        });
        final p051dc.a aVar2 = null;
        this.c = new I2.b(kotlin.jvm.internal.k.f33897a.b(io.mimi.sdk.profile.onboarding.c.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.EstimateHearingCardFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                kotlin.jvm.internal.h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.EstimateHearingCardFragment$special$$inlined$viewModels$default$5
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
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.EstimateHearingCardFragment$special$$inlined$viewModels$default$4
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
    }

    public static final void i(EstimateHearingCardFragment estimateHearingCardFragment, boolean z10) {
        Button button = estimateHearingCardFragment.k().f36327f;
        LottieAnimationView lottieAnimationView = estimateHearingCardFragment.k().f36325d;
        button.setVisibility(z10 ? 4 : 0);
        lottieAnimationView.setVisibility(z10 ? 0 : 8);
        if (z10) {
            new io.mimi.sdk.ux.util.d(lottieAnimationView, 14).b(ActivityIndicator$State.RUNNING, false);
        } else {
            lottieAnimationView.setImageDrawable(null);
        }
    }

    public final p186ob.d k() {
        return (p186ob.d) this.f31704b.k(this, f31703d[0]);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        p186ob.d dVarK = k();
        StyledNumberPicker styledNumberPicker = dVarK.f36326e;
        r rVar = ((io.mimi.sdk.profile.onboarding.c) this.c.getValue()).f31804f;
        styledNumberPicker.setMinValue(rVar.f31830a);
        styledNumberPicker.setMaxValue(rVar.c);
        styledNumberPicker.setValue(rVar.f31831b);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.b(dVarK.f36327f, io.mimi.sdk.profile.l.f31788a, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.EstimateHearingCardFragment$setContent$1$2
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m576invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m576invoke() {
                EstimateHearingCardFragment estimateHearingCardFragment = this.this$0;
                y[] yVarArr = EstimateHearingCardFragment.f31703d;
                ((io.mimi.sdk.profile.onboarding.c) estimateHearingCardFragment.c.getValue()).i(this.this$0.k().f36326e.getValue());
            }
        });
        io.mimi.sdk.profile.o.d(this, Lifecycle$State.STARTED, new EstimateHearingCardFragment$observeSubmitState$1(this, null));
    }
}
