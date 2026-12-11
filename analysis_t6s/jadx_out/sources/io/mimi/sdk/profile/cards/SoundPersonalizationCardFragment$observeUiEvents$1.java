package io.mimi.sdk.profile.cards;

import io.mimi.sdk.profile.processing.r;
import io.mimi.sdk.profile.processing.u;
import io.mimi.sdk.profile.processing.x;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.G0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$observeUiEvents$1", f = "SoundPersonalizationCardFragment.kt", l = {189}, m = "invokeSuspend")
final class SoundPersonalizationCardFragment$observeUiEvents$1 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ SoundPersonalizationCardFragment this$0;

    /* JADX INFO: renamed from: io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$observeUiEvents$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/mimi/sdk/profile/processing/x;", "it", "Lkotlin/m;", "<anonymous>", "(Lio/mimi/sdk/profile/processing/x;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.profile.cards.SoundPersonalizationCardFragment$observeUiEvents$1$1", f = "SoundPersonalizationCardFragment.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SoundPersonalizationCardFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SoundPersonalizationCardFragment soundPersonalizationCardFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = soundPersonalizationCardFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(x xVar, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(xVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            x xVar = (x) this.L$0;
            SoundPersonalizationCardFragment soundPersonalizationCardFragment = this.this$0;
            y[] yVarArr = SoundPersonalizationCardFragment.f31729e;
            p186ob.o oVarI = soundPersonalizationCardFragment.i();
            SoundPersonalizationCardFragment soundPersonalizationCardFragment2 = this.this$0;
            r rVar = xVar.a().f31898b;
            boolean z10 = rVar.f31900b;
            boolean z11 = rVar.c;
            boolean z12 = rVar.f31899a;
            if (z10 && (z12 || z11)) {
                oVarI.f36363i.setVisibility(0);
                oVarI.j.setVisibility(0);
                oVarI.f36358d.setVisibility(z12 ? 0 : 8);
                oVarI.f36367o.setVisibility(z12 ? 0 : 8);
                oVarI.f36357b.setVisibility(z10 ? 0 : 8);
                oVarI.f36365m.setVisibility(z10 ? 0 : 8);
                oVarI.c.setVisibility(z11 ? 0 : 8);
                oVarI.f36366n.setVisibility(z11 ? 0 : 8);
            } else {
                oVarI.f36363i.setVisibility(8);
                oVarI.j.setVisibility(8);
            }
            int i3 = k.f31758a[xVar.a().f31897a.ordinal()];
            if (i3 == 1) {
                p186ob.o oVarI2 = soundPersonalizationCardFragment2.i();
                oVarI2.f36358d.setSelected(true);
                oVarI2.f36357b.setSelected(false);
                oVarI2.c.setSelected(false);
            } else if (i3 == 2) {
                p186ob.o oVarI3 = soundPersonalizationCardFragment2.i();
                oVarI3.f36358d.setSelected(false);
                oVarI3.f36357b.setSelected(true);
                oVarI3.c.setSelected(false);
            } else if (i3 == 3) {
                p186ob.o oVarI4 = soundPersonalizationCardFragment2.i();
                oVarI4.f36358d.setSelected(false);
                oVarI4.f36357b.setSelected(false);
                oVarI4.c.setSelected(true);
            }
            return kotlin.m.f33901a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoundPersonalizationCardFragment$observeUiEvents$1(SoundPersonalizationCardFragment soundPersonalizationCardFragment, Continuation<? super SoundPersonalizationCardFragment$observeUiEvents$1> continuation) {
        super(1, continuation);
        this.this$0 = soundPersonalizationCardFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
        return new SoundPersonalizationCardFragment$observeUiEvents$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            SoundPersonalizationCardFragment soundPersonalizationCardFragment = this.this$0;
            y[] yVarArr = SoundPersonalizationCardFragment.f31729e;
            G0 g3 = ((u) soundPersonalizationCardFragment.c.getValue()).f31906f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (AbstractC2086k.h(g3, anonymousClass1, this) == coroutineSingletons) {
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

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super kotlin.m> continuation) {
        return ((SoundPersonalizationCardFragment$observeUiEvents$1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
