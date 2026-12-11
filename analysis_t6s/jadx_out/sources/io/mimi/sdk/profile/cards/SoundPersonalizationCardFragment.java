package io.mimi.sdk.profile.cards;

import Db.i0;
import Db.j0;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.H;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.processing.PresetType;
import io.mimi.sdk.profile.processing.u;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/cards/SoundPersonalizationCardFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SoundPersonalizationCardFragment extends H {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f31729e = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(SoundPersonalizationCardFragment.class, "binding", "getBinding()Lio/mimi/sdk/profile/databinding/MimiFragmentSoundPersonalizationCardBinding;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I2.b f31730b;
    public final I2.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f31731d;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$onResume$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$onResume$1", f = "SoundPersonalizationCardFragment.kt", l = {124}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return SoundPersonalizationCardFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                SoundPersonalizationCardFragment soundPersonalizationCardFragment = SoundPersonalizationCardFragment.this;
                y[] yVarArr = SoundPersonalizationCardFragment.f31729e;
                io.mimi.sdk.profile.personalized.g gVarK = soundPersonalizationCardFragment.k();
                this.label = 1;
                if (gVarK.j(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$onViewCreated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$onViewCreated$1", f = "SoundPersonalizationCardFragment.kt", l = {}, m = "invokeSuspend")
    final class C18531 extends SuspendLambda implements Function1 {
        final /* synthetic */ p060e5.h $errorSnack;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18531(p060e5.h hVar, Continuation<? super C18531> continuation) {
            super(1, continuation);
            this.$errorSnack = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Continuation<?> continuation) {
            return SoundPersonalizationCardFragment.this.new C18531(this.$errorSnack, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            SoundPersonalizationCardFragment soundPersonalizationCardFragment = SoundPersonalizationCardFragment.this;
            y[] yVarArr = SoundPersonalizationCardFragment.f31729e;
            p186ob.o oVarI = soundPersonalizationCardFragment.i();
            SoundPersonalizationCardFragment soundPersonalizationCardFragment2 = SoundPersonalizationCardFragment.this;
            io.mimi.sdk.profile.personalized.j.b(soundPersonalizationCardFragment2, (u) soundPersonalizationCardFragment2.c.getValue(), oVarI.f36362h, oVarI.f36360f, this.$errorSnack, new SoundPersonalizationCardFragment$onViewCreated$1$1$1(soundPersonalizationCardFragment2), new SoundPersonalizationCardFragment$onViewCreated$1$1$2(soundPersonalizationCardFragment2));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super kotlin.m> continuation) {
            return ((C18531) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public SoundPersonalizationCardFragment() {
        super(R.layout.mimi_fragment_sound_personalization_card);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f31730b = new I2.b(lVar.b(io.mimi.sdk.profile.personalized.g.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$special$$inlined$activityViewModels$default$2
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
        final p051dc.a aVar2 = new p051dc.a() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar2.invoke();
            }
        });
        this.c = new I2.b(lVar.b(u.class), new p051dc.a() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                kotlin.jvm.internal.h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$special$$inlined$viewModels$default$5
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
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$special$$inlined$viewModels$default$4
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
        this.f31731d = com.facebook.imagepipeline.nativecode.b.o0(this, SoundPersonalizationCardFragment$binding$2.INSTANCE);
    }

    public final p186ob.o i() {
        return (p186ob.o) this.f31731d.k(this, f31729e[0]);
    }

    public final io.mimi.sdk.profile.personalized.g k() {
        return (io.mimi.sdk.profile.personalized.g) this.f31730b.getValue();
    }

    @Override // androidx.fragment.app.H
    public final void onAttach(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        super.onAttach(context);
        ((u) this.c.getValue()).i();
    }

    @Override // androidx.fragment.app.H
    public final void onPause() {
        super.onPause();
        j0 j0Var = k().j;
        j0Var.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) j0Var.f1018a).a(new p176nb.b(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
        i().f36361g.c();
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        i0 i0Var = k().f31864i;
        i0Var.getClass();
        p176nb.a aVar = new p176nb.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J()));
        io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) i0Var.f1015a;
        dVar.getClass();
        dVar.a(aVar, aVar.c);
        D.A(A.h(this), L.f35055b, null, new AnonymousClass1(null), 2);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        CardView cardView = i().k;
        kotlin.jvm.internal.h.f(cardView, "binding.rootLayout");
        io.mimi.sdk.profile.o.d(this, Lifecycle$State.STARTED, new C18531(io.mimi.sdk.profile.o.e(cardView), null));
        ((io.mimi.sdk.core.c) k().k.f26121b).f31336b.getClass();
        i().f36361g.setOnPlaySelected(new Function1() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$setupMediaPlayer$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(boolean z10) {
                SoundPersonalizationCardFragment soundPersonalizationCardFragment = this.this$0;
                y[] yVarArr = SoundPersonalizationCardFragment.f31729e;
                soundPersonalizationCardFragment.k().f31863h.b(z10);
            }
        });
        p186ob.o oVarI = i();
        final u uVar = (u) this.c.getValue();
        ImageButton imageButton = oVarI.f36358d;
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.a(imageButton, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$handlePresetButtons$1$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m586invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m586invoke() {
                SoundPersonalizationCardFragment soundPersonalizationCardFragment = this.this$0;
                y[] yVarArr = SoundPersonalizationCardFragment.f31729e;
                p186ob.o oVarI2 = soundPersonalizationCardFragment.i();
                oVarI2.f36358d.setSelected(true);
                oVarI2.f36357b.setSelected(false);
                oVarI2.c.setSelected(false);
                uVar.j(PresetType.SOFTER);
            }
        });
        io.mimi.sdk.ux.util.e.a(oVarI.f36357b, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$handlePresetButtons$1$1$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m587invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m587invoke() {
                SoundPersonalizationCardFragment soundPersonalizationCardFragment = this.this$0;
                y[] yVarArr = SoundPersonalizationCardFragment.f31729e;
                p186ob.o oVarI2 = soundPersonalizationCardFragment.i();
                oVarI2.f36358d.setSelected(false);
                oVarI2.f36357b.setSelected(true);
                oVarI2.c.setSelected(false);
                uVar.j(PresetType.RECOMMENDED);
            }
        });
        io.mimi.sdk.ux.util.e.a(oVarI.c, new p051dc.a() { // from class: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$handlePresetButtons$1$1$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m588invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m588invoke() {
                SoundPersonalizationCardFragment soundPersonalizationCardFragment = this.this$0;
                y[] yVarArr = SoundPersonalizationCardFragment.f31729e;
                p186ob.o oVarI2 = soundPersonalizationCardFragment.i();
                oVarI2.f36358d.setSelected(false);
                oVarI2.f36357b.setSelected(false);
                oVarI2.c.setSelected(true);
                uVar.j(PresetType.RICHER);
            }
        });
        io.mimi.sdk.profile.o.d(this, Lifecycle$State.CREATED, new SoundPersonalizationCardFragment$observeUiEvents$1(this, null));
    }
}
