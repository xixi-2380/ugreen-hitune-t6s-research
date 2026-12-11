package io.mimi.sdk.profile.repository;

import io.mimi.sdk.profile.usecase.n;
import io.mimi.sdk.profile.usecase.o;
import io.mimi.sdk.profile.usecase.p;
import io.mimi.sdk.profile.usecase.q;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.f;
import kotlin.m;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f31933b;

    public a(InterfaceC2084j interfaceC2084j, b bVar) {
        this.f31932a = interfaceC2084j;
        this.f31933b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        ProfilePreferenceRepositoryImpl$special$$inlined$map$1$2$1 profilePreferenceRepositoryImpl$special$$inlined$map$1$2$1;
        boolean zBooleanValue;
        if (continuation instanceof ProfilePreferenceRepositoryImpl$special$$inlined$map$1$2$1) {
            profilePreferenceRepositoryImpl$special$$inlined$map$1$2$1 = (ProfilePreferenceRepositoryImpl$special$$inlined$map$1$2$1) continuation;
            int i3 = profilePreferenceRepositoryImpl$special$$inlined$map$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                profilePreferenceRepositoryImpl$special$$inlined$map$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                profilePreferenceRepositoryImpl$special$$inlined$map$1$2$1 = new ProfilePreferenceRepositoryImpl$special$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            profilePreferenceRepositoryImpl$special$$inlined$map$1$2$1 = new ProfilePreferenceRepositoryImpl$special$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = profilePreferenceRepositoryImpl$special$$inlined$map$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = profilePreferenceRepositoryImpl$special$$inlined$map$1$2$1.label;
        if (i10 == 0) {
            f.b(obj2);
            q qVar = (q) obj;
            if (qVar instanceof o) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
                if (!(qVar instanceof n)) {
                    if (!(qVar instanceof p)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Boolean boolIsMimiUserOnboarded = this.f31933b.f31934a.isMimiUserOnboarded();
                    if (boolIsMimiUserOnboarded != null) {
                        zBooleanValue = boolIsMimiUserOnboarded.booleanValue();
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            profilePreferenceRepositoryImpl$special$$inlined$map$1$2$1.label = 1;
            if (this.f31932a.emit(boolValueOf, profilePreferenceRepositoryImpl$special$$inlined$map$1$2$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj2);
        }
        return m.f33901a;
    }
}
