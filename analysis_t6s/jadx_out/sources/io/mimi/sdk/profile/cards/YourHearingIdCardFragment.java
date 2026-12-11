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
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.onboarding.x;
import io.mimi.sdk.ux.flow.NavigationEvent;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import p107i.J;
import p186ob.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/cards/YourHearingIdCardFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class YourHearingIdCardFragment extends H {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f31737g = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(YourHearingIdCardFragment.class, "binding", "getBinding()Lio/mimi/sdk/profile/databinding/MimiFragmentYourHearingIdCardBinding;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I2.b f31738b;
    public final I2.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I2.b f31739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SimpleDateFormat f31740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J f31741f;

    public YourHearingIdCardFragment() {
        super(R.layout.mimi_fragment_your_hearing_id_card);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f31738b = new I2.b(lVar.b(io.mimi.sdk.ux.flow.l.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$special$$inlined$activityViewModels$default$2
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
        this.c = new I2.b(lVar.b(io.mimi.sdk.profile.personalized.g.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$special$$inlined$activityViewModels$default$5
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
        final p051dc.a aVar2 = new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar2.invoke();
            }
        });
        this.f31739d = new I2.b(lVar.b(x.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                kotlin.jvm.internal.h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$special$$inlined$viewModels$default$5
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
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar;
                if (aVar3 != null && (cVar = (C0.c) aVar3.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                C0.c defaultViewModelCreationExtras = interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? C0.a.f521b : defaultViewModelCreationExtras;
            }
        });
        this.f31740e = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
        this.f31741f = com.facebook.imagepipeline.nativecode.b.o0(this, YourHearingIdCardFragment$binding$2.INSTANCE);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        q qVar = (q) this.f31741f.k(this, f31737g[0]);
        Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
        io.mimi.sdk.profile.o.d(this, lifecycle$State, new YourHearingIdCardFragment$onViewCreated$1$1(this, qVar, null));
        io.mimi.sdk.profile.o.d(this, lifecycle$State, new YourHearingIdCardFragment$onViewCreated$1$2(this, qVar, null));
        Button button = qVar.f36375e;
        io.mimi.sdk.core.d.f31337b.b().getClass();
        button.setVisibility(8);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.b(button, io.mimi.sdk.profile.l.f31788a, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.YourHearingIdCardFragment$onViewCreated$1$3$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m592invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m592invoke() {
                ((x) this.this$0.f31739d.getValue()).e();
                ((io.mimi.sdk.ux.flow.l) this.this$0.f31738b.getValue()).i(NavigationEvent.CONNECT_DEVICE_FLOW);
            }
        });
    }
}
