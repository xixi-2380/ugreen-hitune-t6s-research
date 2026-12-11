package io.mimi.sdk.profile.repository;

import io.mimi.sdk.profile.usecase.n;
import io.mimi.sdk.profile.usecase.o;
import io.mimi.sdk.profile.usecase.q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/mimi/sdk/profile/usecase/q;", "it", "Lkotlin/m;", "<anonymous>", "(Lio/mimi/sdk/profile/usecase/q;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.repository.ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$1", f = "ProfilePreferenceRepository.kt", l = {}, m = "invokeSuspend")
final class ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$1(b bVar, Continuation<? super ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$1 profilePreferenceRepositoryImpl$isMimiUserOnboarded$1 = new ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$1(this.this$0, continuation);
        profilePreferenceRepositoryImpl$isMimiUserOnboarded$1.L$0 = obj;
        return profilePreferenceRepositoryImpl$isMimiUserOnboarded$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(q qVar, Continuation<? super m> continuation) {
        return ((ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$1) create(qVar, continuation)).invokeSuspend(m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        q qVar = (q) this.L$0;
        ProfilePreferencesStoreImpl profilePreferencesStoreImpl = this.this$0.f31934a;
        if (qVar instanceof o) {
            profilePreferencesStoreImpl.setMimiUserOnboarded(Boolean.TRUE);
        } else if (qVar instanceof n) {
            if (((n) qVar).f32024a) {
                profilePreferencesStoreImpl.clear();
            } else {
                profilePreferencesStoreImpl.setMimiUserOnboarded(Boolean.FALSE);
            }
        }
        return m.f33901a;
    }
}
