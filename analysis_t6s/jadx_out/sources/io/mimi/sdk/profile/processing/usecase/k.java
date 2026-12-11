package io.mimi.sdk.profile.processing.usecase;

import Db.i0;
import io.mimi.sdk.profile.processing.PresetType;
import io.mimi.sdk.profile.processing.o;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f31921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f31922b;

    public k(o oVar, i0 i0Var) {
        this.f31921a = oVar;
        this.f31922b = i0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(PresetType presetType, ContinuationImpl continuationImpl) {
        SelectPresetTypeUseCaseImpl$invoke$1 selectPresetTypeUseCaseImpl$invoke$1;
        k kVar;
        if (continuationImpl instanceof SelectPresetTypeUseCaseImpl$invoke$1) {
            selectPresetTypeUseCaseImpl$invoke$1 = (SelectPresetTypeUseCaseImpl$invoke$1) continuationImpl;
            int i3 = selectPresetTypeUseCaseImpl$invoke$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                selectPresetTypeUseCaseImpl$invoke$1.label = i3 - Integer.MIN_VALUE;
            } else {
                selectPresetTypeUseCaseImpl$invoke$1 = new SelectPresetTypeUseCaseImpl$invoke$1(this, continuationImpl);
            }
        } else {
            selectPresetTypeUseCaseImpl$invoke$1 = new SelectPresetTypeUseCaseImpl$invoke$1(this, continuationImpl);
        }
        Object obj = selectPresetTypeUseCaseImpl$invoke$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = selectPresetTypeUseCaseImpl$invoke$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            selectPresetTypeUseCaseImpl$invoke$1.L$0 = this;
            selectPresetTypeUseCaseImpl$invoke$1.L$1 = presetType;
            selectPresetTypeUseCaseImpl$invoke$1.label = 1;
            if (this.f31921a.g(presetType, selectPresetTypeUseCaseImpl$invoke$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            kVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            presetType = (PresetType) selectPresetTypeUseCaseImpl$invoke$1.L$1;
            kVar = (k) selectPresetTypeUseCaseImpl$invoke$1.L$0;
            kotlin.f.b(obj);
        }
        i0 i0Var = kVar.f31922b;
        kotlin.jvm.internal.h.g(presetType, "presetType");
        ((io.mimi.sdk.core.internal.analytics.d) i0Var.f1015a).a(new p247tb.d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.profile", E.N(new Pair("preset_type", p095h3.d.l(presetType))))), null);
        return kotlin.m.f33901a;
    }
}
