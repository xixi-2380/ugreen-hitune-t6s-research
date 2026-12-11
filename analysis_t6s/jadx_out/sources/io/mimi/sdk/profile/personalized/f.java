package io.mimi.sdk.profile.personalized;

import com.google.android.exoplayer2.P;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.profile.o;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f31855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f31856b;

    public f(InterfaceC2084j interfaceC2084j, g gVar) {
        this.f31855a = interfaceC2084j;
        this.f31856b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        PersonalizedProfileViewModel$special$$inlined$map$3$2$1 personalizedProfileViewModel$special$$inlined$map$3$2$1;
        MimiUser mimiUser;
        if (continuation instanceof PersonalizedProfileViewModel$special$$inlined$map$3$2$1) {
            personalizedProfileViewModel$special$$inlined$map$3$2$1 = (PersonalizedProfileViewModel$special$$inlined$map$3$2$1) continuation;
            int i3 = personalizedProfileViewModel$special$$inlined$map$3$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                personalizedProfileViewModel$special$$inlined$map$3$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                personalizedProfileViewModel$special$$inlined$map$3$2$1 = new PersonalizedProfileViewModel$special$$inlined$map$3$2$1(this, continuation);
            }
        } else {
            personalizedProfileViewModel$special$$inlined$map$3$2$1 = new PersonalizedProfileViewModel$special$$inlined$map$3$2$1(this, continuation);
        }
        Object obj2 = personalizedProfileViewModel$special$$inlined$map$3$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = personalizedProfileViewModel$special$$inlined$map$3$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            Object obj3 = ((Oa.a) obj).f3916a;
            MimiUser mimiUser2 = (MimiUser) obj3;
            boolean zHasPendingVerification = false;
            if (mimiUser2 == null || mimiUser2.hasPendingVerification()) {
                MimiUser mimiUser3 = (MimiUser) obj3;
                if (mimiUser3 != null) {
                    zHasPendingVerification = mimiUser3.hasPendingVerification();
                }
            } else {
                MimiUser mimiUser4 = (MimiUser) obj3;
                if (mimiUser4 != null) {
                    g gVar = this.f31856b;
                    P p3 = gVar.f31860e;
                    p3.getClass();
                    MimiUser mimiUser5 = (MimiUser) p3.f20693b;
                    boolean z10 = kotlin.jvm.internal.h.b(mimiUser5 != null ? mimiUser5.getId() : null, mimiUser4.getId()) && (mimiUser = (MimiUser) p3.f20693b) != null && (o.c(mimiUser) ^ true) && o.c(mimiUser4);
                    p3.f20693b = mimiUser4;
                    if (z10) {
                        Na.a aVar = gVar.f31861f;
                        aVar.getClass();
                        ((io.mimi.sdk.core.internal.analytics.d) aVar.f3822a).a(new p176nb.o(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.J())), null);
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(zHasPendingVerification);
            personalizedProfileViewModel$special$$inlined$map$3$2$1.label = 1;
            if (this.f31855a.emit(boolValueOf, personalizedProfileViewModel$special$$inlined$map$3$2$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
        }
        return m.f33901a;
    }
}
