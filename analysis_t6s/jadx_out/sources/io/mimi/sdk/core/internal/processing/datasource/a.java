package io.mimi.sdk.core.internal.processing.datasource;

import Qa.b;
import io.mimi.sdk.common.observable.c;
import io.mimi.sdk.core.internal.usecase.K;
import io.mimi.sdk.core.model.personalization.updown.Default;
import io.mimi.sdk.core.model.personalization.updown.Down;
import io.mimi.sdk.core.model.personalization.updown.Presets;
import io.mimi.sdk.core.model.personalization.updown.Up;
import io.mimi.sdk.core.model.personalization.updown.UpDownPreset;
import io.mimi.sdk.processing.d;
import io.mimi.sdk.processing.model.Personalization;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.f;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f31454d = {k.f33897a.h(new PropertyReference1Impl(a.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p151lb.a f31455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f31456b;
    public final c c;

    public a(p151lb.a aVar, K k, p082g1.a aVar2) {
        this.f31455a = aVar;
        this.f31456b = k;
        e eVar = b.f4319b;
        this.c = (c) ((io.mimi.sdk.core.internal.personalization.updownpreset.a) aVar2.f30455b).f31438b.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Personalization.PersonalizationPreset personalizationPreset, Continuation continuation) {
        MimiUpDownPresetParameterDataSource$load$1 mimiUpDownPresetParameterDataSource$load$1;
        Personalization.PersonalizationPreset personalizationPreset2;
        a aVar;
        if (continuation instanceof MimiUpDownPresetParameterDataSource$load$1) {
            mimiUpDownPresetParameterDataSource$load$1 = (MimiUpDownPresetParameterDataSource$load$1) continuation;
            int i3 = mimiUpDownPresetParameterDataSource$load$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiUpDownPresetParameterDataSource$load$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiUpDownPresetParameterDataSource$load$1 = new MimiUpDownPresetParameterDataSource$load$1(this, continuation);
            }
        } else {
            mimiUpDownPresetParameterDataSource$load$1 = new MimiUpDownPresetParameterDataSource$load$1(this, continuation);
        }
        Object objA = mimiUpDownPresetParameterDataSource$load$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiUpDownPresetParameterDataSource$load$1.label;
        if (i10 == 0) {
            f.b(objA);
            mimiUpDownPresetParameterDataSource$load$1.L$0 = personalizationPreset;
            mimiUpDownPresetParameterDataSource$load$1.L$1 = this;
            mimiUpDownPresetParameterDataSource$load$1.label = 1;
            objA = this.f31456b.a(this.f31455a, mimiUpDownPresetParameterDataSource$load$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            personalizationPreset2 = personalizationPreset;
            aVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) mimiUpDownPresetParameterDataSource$load$1.L$1;
            personalizationPreset2 = (Personalization.PersonalizationPreset) mimiUpDownPresetParameterDataSource$load$1.L$0;
            f.b(objA);
        }
        UpDownPreset upDownPreset = (UpDownPreset) objA;
        aVar.getClass();
        e eVar = b.f4319b;
        y[] yVarArr = f31454d;
        e.t(e.y(aVar, yVarArr[0]).f4320a, 3, "Fetched Bundle: " + upDownPreset + ", current: " + personalizationPreset2, null);
        Default r3 = upDownPreset.getPresets().getDefault();
        if ((r3 != null ? r3.getPayload() : null) == null) {
            e.t(e.y(aVar, yVarArr[0]).f4320a, 5, "Unexpected missing default updown preset payload: using current preset", null);
            return personalizationPreset2;
        }
        if (personalizationPreset2 == null) {
            String payload = upDownPreset.getPresets().getDefault().getPayload();
            h.g(payload, "<this>");
            return new Personalization.PersonalizationPreset(payload);
        }
        Presets presets = upDownPreset.getPresets();
        Down down = presets.getDown();
        if (!h.b(down != null ? down.getPayload() : null, personalizationPreset2.getPayload())) {
            Default r5 = presets.getDefault();
            if (!h.b(r5 != null ? r5.getPayload() : null, personalizationPreset2.getPayload())) {
                Up up = presets.getUp();
                if (!h.b(up != null ? up.getPayload() : null, personalizationPreset2.getPayload())) {
                    String payload2 = upDownPreset.getPresets().getDefault().getPayload();
                    h.g(payload2, "<this>");
                    return new Personalization.PersonalizationPreset(payload2);
                }
            }
        }
        return personalizationPreset2;
    }
}
