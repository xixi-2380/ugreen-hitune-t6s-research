package io.mimi.sdk.profile.processing.usecase;

import Db.j0;
import com.facebook.hermes.intl.Constants;
import io.mimi.sdk.profile.processing.o;
import io.mimi.sdk.profile.processing.r;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f31910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f31911b;

    public a(o oVar, j0 j0Var) {
        this.f31910a = oVar;
        this.f31911b = j0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        FetchUpDownPresetsUseCaseImpl$invoke$1 fetchUpDownPresetsUseCaseImpl$invoke$1;
        a aVar;
        String str;
        if (continuationImpl instanceof FetchUpDownPresetsUseCaseImpl$invoke$1) {
            fetchUpDownPresetsUseCaseImpl$invoke$1 = (FetchUpDownPresetsUseCaseImpl$invoke$1) continuationImpl;
            int i3 = fetchUpDownPresetsUseCaseImpl$invoke$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fetchUpDownPresetsUseCaseImpl$invoke$1.label = i3 - Integer.MIN_VALUE;
            } else {
                fetchUpDownPresetsUseCaseImpl$invoke$1 = new FetchUpDownPresetsUseCaseImpl$invoke$1(this, continuationImpl);
            }
        } else {
            fetchUpDownPresetsUseCaseImpl$invoke$1 = new FetchUpDownPresetsUseCaseImpl$invoke$1(this, continuationImpl);
        }
        Object objC = fetchUpDownPresetsUseCaseImpl$invoke$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = fetchUpDownPresetsUseCaseImpl$invoke$1.label;
        if (i10 == 0) {
            kotlin.f.b(objC);
            fetchUpDownPresetsUseCaseImpl$invoke$1.L$0 = this;
            fetchUpDownPresetsUseCaseImpl$invoke$1.label = 1;
            objC = this.f31910a.c(fetchUpDownPresetsUseCaseImpl$invoke$1);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) fetchUpDownPresetsUseCaseImpl$invoke$1.L$0;
            kotlin.f.b(objC);
        }
        r presetAvailability = (r) objC;
        j0 j0Var = aVar.f31911b;
        kotlin.jvm.internal.h.g(presetAvailability, "presetAvailability");
        boolean z10 = presetAvailability.f31900b;
        boolean z11 = presetAvailability.f31899a;
        boolean z12 = presetAvailability.c;
        if (z10 && z12 && z11) {
            str = "rec_rich_soft";
        } else if (z10 && z12) {
            str = "rec_rich";
        } else if (z10 && z11) {
            str = "rec_soft";
        } else {
            str = z10 ? "rec" : Constants.COLLATION_INVALID;
        }
        ((io.mimi.sdk.core.internal.analytics.d) j0Var.f1018a).a(new p247tb.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.N(new Pair("preset_batch", str)))), null);
        return kotlin.m.f33901a;
    }
}
