package io.mimi.sdk.profile.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/j;", "", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.repository.ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$3", f = "ProfilePreferenceRepository.kt", l = {35}, m = "invokeSuspend")
final class ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$3 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$3(b bVar, Continuation<? super ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$3> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$3 profilePreferenceRepositoryImpl$isMimiUserOnboarded$3 = new ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$3(this.this$0, continuation);
        profilePreferenceRepositoryImpl$isMimiUserOnboarded$3.L$0 = obj;
        return profilePreferenceRepositoryImpl$isMimiUserOnboarded$3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            InterfaceC2084j interfaceC2084j = (InterfaceC2084j) this.L$0;
            Boolean boolIsMimiUserOnboarded = this.this$0.f31934a.isMimiUserOnboarded();
            Boolean boolValueOf = Boolean.valueOf(boolIsMimiUserOnboarded != null ? boolIsMimiUserOnboarded.booleanValue() : false);
            this.label = 1;
            if (interfaceC2084j.emit(boolValueOf, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC2084j interfaceC2084j, Continuation<? super m> continuation) {
        return ((ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$3) create(interfaceC2084j, continuation)).invokeSuspend(m.f33901a);
    }
}
