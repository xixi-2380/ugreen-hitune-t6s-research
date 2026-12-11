package io.mimi.sdk.profile.personalized;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import androidx.compose.ui.platform.Z0;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import com.facebook.react.devsupport.t;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.R;
import io.mimi.sdk.profile.o;
import io.mimi.sdk.profile.testflow.VisualizationResultViewModel;
import io.mimi.sdk.ux.flow.NavigationEvent;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.C2114y0;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/profile/personalized/PersonalizedProfileFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersonalizedProfileFragment extends H {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y[] f31845g = {k.f33897a.h(new PropertyReference1Impl(PersonalizedProfileFragment.class, "binding", "getBinding()Lio/mimi/sdk/profile/databinding/MimiFragmentProfilePersonalizedBinding;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f31846b;
    public final I2.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I2.b f31847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I2.b f31848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final I2.b f31849f;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$onViewCreated$2", f = "PersonalizedProfileFragment.kt", l = {56}, m = "invokeSuspend")
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Continuation<?> continuation) {
            return PersonalizedProfileFragment.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                C2114y0 c2114y0 = ((VisualizationResultViewModel) PersonalizedProfileFragment.this.c.getValue()).c;
                Z0 z10 = new Z0(PersonalizedProfileFragment.this, 12);
                this.label = 1;
                if (c2114y0.c(z10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super m> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(m.f33901a);
        }
    }

    public PersonalizedProfileFragment() {
        super(R.layout.mimi_fragment_profile_personalized);
        this.f31846b = com.facebook.imagepipeline.nativecode.b.o0(this, PersonalizedProfileFragment$binding$2.INSTANCE);
        l lVar = k.f33897a;
        final p051dc.a aVar = null;
        this.c = new I2.b(lVar.b(VisualizationResultViewModel.class), new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$2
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
        this.f31847d = new I2.b(lVar.b(g.class), new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$5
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
        this.f31848e = new I2.b(lVar.b(io.mimi.sdk.ux.flow.l.class), new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$7
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$9
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$8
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
        p051dc.a aVar2 = new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$mimiSharedProfileViewModel$2
            @Override // p051dc.a
            public final k0 invoke() {
                return io.mimi.sdk.profile.k.f31783g;
            }
        };
        this.f31849f = new I2.b(lVar.b(io.mimi.sdk.profile.k.class), new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$10
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return AbstractC1141j.g(this, "requireActivity().viewModelStore");
            }
        }, aVar2 == null ? new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$12
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return AbstractC1141j.f(this, "requireActivity().defaultViewModelProviderFactory");
            }
        } : aVar2, new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$special$$inlined$activityViewModels$default$11
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? AbstractC1141j.c(this, "requireActivity().defaultViewModelCreationExtras") : cVar;
            }
        });
    }

    public final void i() {
        H hE = getChildFragmentManager().E("io.mimi.sdk.profile.personalized.TEST_ISSUES_DIALOG");
        M4.j jVar = hE instanceof M4.j ? (M4.j) hE : null;
        if (jVar != null) {
            jVar.dismiss();
        }
        H hE2 = getChildFragmentManager().E("io.mimi.sdk.profile.personalized.RESULTS_DIALOG");
        M4.j jVar2 = hE2 instanceof M4.j ? (M4.j) hE2 : null;
        if (jVar2 != null) {
            jVar2.dismiss();
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        y[] yVarArr = f31845g;
        y yVar = yVarArr[0];
        J j = this.f31846b;
        ScrollView scrollView = ((p186ob.j) j.k(this, yVar)).f36342a;
        t tVar = new t(3);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(scrollView, tVar);
        super.onViewCreated(view, bundle);
        io.mimi.sdk.ux.flow.l lVar = (io.mimi.sdk.ux.flow.l) this.f31848e.getValue();
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.h.f(viewLifecycleOwner, "viewLifecycleOwner");
        Function1 function1 = new Function1() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment.onViewCreated.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((NavigationEvent) obj);
                return m.f33901a;
            }

            public final void invoke(NavigationEvent it) {
                kotlin.jvm.internal.h.g(it, "it");
                PersonalizedProfileFragment personalizedProfileFragment = PersonalizedProfileFragment.this;
                y[] yVarArr2 = PersonalizedProfileFragment.f31845g;
                personalizedProfileFragment.getClass();
                int i3 = a.f31850a[it.ordinal()];
                if (i3 == 1) {
                    M mRequireActivity = personalizedProfileFragment.requireActivity();
                    kotlin.jvm.internal.h.f(mRequireActivity, "requireActivity()");
                    Ia.a.a(mRequireActivity);
                } else if (i3 == 2) {
                    M mRequireActivity2 = personalizedProfileFragment.requireActivity();
                    kotlin.jvm.internal.h.f(mRequireActivity2, "requireActivity()");
                    new io.mimi.sdk.authflow.fragment.d().show(mRequireActivity2.getSupportFragmentManager(), "auth_flow_register");
                } else if (i3 == 3) {
                    ((io.mimi.sdk.profile.k) personalizedProfileFragment.f31849f.getValue()).i();
                } else {
                    if (i3 != 4) {
                        return;
                    }
                    M mRequireActivity3 = personalizedProfileFragment.requireActivity();
                    kotlin.jvm.internal.h.f(mRequireActivity3, "requireActivity()");
                    new io.mimi.sdk.authflow.fragment.a().show(mRequireActivity3.getSupportFragmentManager(), "auth_flow_connectdevice");
                }
            }
        };
        p082g1.a aVar = lVar.f32580b;
        kotlin.jvm.internal.h.g(aVar, "<this>");
        io.mimi.sdk.ux.flow.c cVar = new io.mimi.sdk.ux.flow.c(function1, 0);
        if (viewLifecycleOwner.getLifecycle().b() != Lifecycle$State.DESTROYED) {
            io.mimi.sdk.ux.flow.b bVar = new io.mimi.sdk.ux.flow.b(aVar, viewLifecycleOwner, cVar);
            io.mimi.sdk.ux.flow.b bVar2 = (io.mimi.sdk.ux.flow.b) ((p189p.f) aVar.f30455b).b(cVar, bVar);
            if (bVar2 != null && bVar2.f32564a != viewLifecycleOwner) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            }
            if (bVar2 == null) {
                viewLifecycleOwner.getLifecycle().a(bVar);
            }
        }
        o.d(this, Lifecycle$State.STARTED, new AnonymousClass2(null));
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.c(((p186ob.j) j.k(this, yVarArr[0])).f36343b.c, new p051dc.a() { // from class: io.mimi.sdk.profile.personalized.PersonalizedProfileFragment$setupDisclaimer$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m598invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m598invoke() {
                String string = this.this$0.getResources().getString(R.string.mimi_disclaimer_title);
                kotlin.jvm.internal.h.f(string, "resources.getString(R.st…ng.mimi_disclaimer_title)");
                String string2 = this.this$0.getResources().getString(R.string.mimi_disclaimer_body);
                kotlin.jvm.internal.h.f(string2, "resources.getString(R.string.mimi_disclaimer_body)");
                PersonalizedProfileFragment personalizedProfileFragment = this.this$0;
                kotlin.jvm.internal.h.g(personalizedProfileFragment, "<this>");
                Context contextRequireContext = personalizedProfileFragment.requireContext();
                kotlin.jvm.internal.h.f(contextRequireContext, "this");
                new io.mimi.sdk.profile.results.shared.a(contextRequireContext).a(string, string2);
                Db.k0 k0Var = ((g) this.this$0.f31847d.getValue()).f31862g;
                k0Var.getClass();
                ((io.mimi.sdk.core.internal.analytics.d) k0Var.f1021a).a(new p213qb.a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
            }
        });
    }
}
