package io.mimi.sdk.profile;

import androidx.compose.ui.platform.Z0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.C2104t0;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1", f = "MimiProfileRootNavigationViewModel.kt", l = {70}, m = "invokeSuspend")
final class MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ j this$0;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/mimi/sdk/profile/g;", "it", "Lkotlin/m;", "<anonymous>", "(Lio/mimi/sdk/profile/g;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1$2", f = "MimiProfileRootNavigationViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ j this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(j jVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(g gVar, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(gVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            g gVar = (g) this.L$0;
            j jVar = this.this$0;
            p192p2.c cVar = j.f31777f;
            jVar.getClass();
            p031c5.e eVar = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(jVar, j.f31778g[0]).f4320a, 3, "profileRootScreenFlow : " + gVar, null);
            return kotlin.m.f33901a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1(j jVar, Continuation<? super MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1(this.this$0, continuation);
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
        j jVar = this.this$0;
        InterfaceC2082i interfaceC2082iJ = AbstractC2086k.j(new i(jVar.f31780b.f31935b, jVar));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
        Z0 z10 = new Z0(this.this$0, 11);
        this.label = 1;
        Object objC = interfaceC2082iJ.c(new C2104t0(z10, anonymousClass2), this);
        if (objC != coroutineSingletons) {
            objC = mVar;
        }
        return objC == coroutineSingletons ? coroutineSingletons : mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((MimiProfileRootNavigationViewModel$launchCollectRootScreenFlow$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
