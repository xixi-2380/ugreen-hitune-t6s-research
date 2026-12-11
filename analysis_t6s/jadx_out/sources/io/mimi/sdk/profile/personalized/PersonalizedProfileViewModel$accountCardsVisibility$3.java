package io.mimi.sdk.profile.personalized;

import com.quick.qt.analytics.pro.ak;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, d2 = {"<anonymous>", "", "tests", "Lio/mimi/sdk/core/model/tests/MimiTestResults;", ak.f23986n, "Lio/mimi/sdk/core/model/MimiUser;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.profile.personalized.PersonalizedProfileViewModel$accountCardsVisibility$3", f = "PersonalizedProfileViewModel.kt", l = {}, m = "invokeSuspend")
final class PersonalizedProfileViewModel$accountCardsVisibility$3 extends SuspendLambda implements o {
    final /* synthetic */ boolean $requireTests;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalizedProfileViewModel$accountCardsVisibility$3(g gVar, boolean z10, Continuation<? super PersonalizedProfileViewModel$accountCardsVisibility$3> continuation) {
        super(3, continuation);
        this.this$0 = gVar;
        this.$requireTests = z10;
    }

    @Override // p051dc.o
    public final Object invoke(MimiTestResults mimiTestResults, MimiUser mimiUser, Continuation<? super Boolean> continuation) {
        PersonalizedProfileViewModel$accountCardsVisibility$3 personalizedProfileViewModel$accountCardsVisibility$3 = new PersonalizedProfileViewModel$accountCardsVisibility$3(this.this$0, this.$requireTests, continuation);
        personalizedProfileViewModel$accountCardsVisibility$3.L$0 = mimiTestResults;
        personalizedProfileViewModel$accountCardsVisibility$3.L$1 = mimiUser;
        return personalizedProfileViewModel$accountCardsVisibility$3.invokeSuspend(m.f33901a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        MimiTestResults mimiTestResults = (MimiTestResults) this.L$0;
        MimiUser mimiUser = (MimiUser) this.L$1;
        g gVar = this.this$0;
        boolean z11 = false;
        if (!gVar.f31858b.f31335a) {
            gVar.getClass();
            if ((mimiTestResults != null ? mimiTestResults.getMt() : null) != null) {
                z10 = true;
            } else {
                if ((mimiTestResults != null ? mimiTestResults.getPtt() : null) != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z10 == this.$requireTests) {
                this.this$0.getClass();
                if (mimiUser != null && mimiUser.getAnonymous() && mimiUser.getVerified() == null) {
                    z11 = true;
                }
            }
        }
        return Boolean.valueOf(z11);
    }
}
