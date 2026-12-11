package io.mimi.sdk.core.internal.processing.automatic.bindings;

import io.mimi.proto.v1.MimiProto;
import io.mimi.proto.v1.PersonalizationKt;
import io.mimi.proto.v1.PresetKt;
import io.mimi.sdk.processing.model.Personalization;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static final MimiProto.Personalization a(double d10) {
        PersonalizationKt.Dsl.Companion companion = PersonalizationKt.Dsl.INSTANCE;
        MimiProto.Personalization.Builder builderNewBuilder = MimiProto.Personalization.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        PersonalizationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setIntensity(d10);
        return dsl_create._build();
    }

    public static final MimiProto.Personalization b(boolean z10) {
        PersonalizationKt.Dsl.Companion companion = PersonalizationKt.Dsl.INSTANCE;
        MimiProto.Personalization.Builder builderNewBuilder = MimiProto.Personalization.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        PersonalizationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setIsEnabled(z10);
        return dsl_create._build();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    public static final MimiProto.Personalization c(Personalization.PersonalizationPreset personalizationPreset) {
        MimiProto.Preset preset_build;
        PersonalizationKt.Dsl.Companion companion = PersonalizationKt.Dsl.INSTANCE;
        MimiProto.Personalization.Builder builderNewBuilder = MimiProto.Personalization.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        PersonalizationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        String payload = personalizationPreset != null ? personalizationPreset.getPayload() : null;
        if (payload != null) {
            PresetKt.Dsl.Companion companion2 = PresetKt.Dsl.INSTANCE;
            MimiProto.Preset.Builder builderNewBuilder2 = MimiProto.Preset.newBuilder();
            h.f(builderNewBuilder2, "newBuilder()");
            PresetKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
            dsl_create2.setDefinedPreset(payload);
            preset_build = dsl_create2._build();
            if (preset_build == null) {
                PresetKt.Dsl.Companion companion3 = PresetKt.Dsl.INSTANCE;
                MimiProto.Preset.Builder builderNewBuilder3 = MimiProto.Preset.newBuilder();
                h.f(builderNewBuilder3, "newBuilder()");
                PresetKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
                MimiProto.Preset.DefaultPreset defaultInstance = MimiProto.Preset.DefaultPreset.getDefaultInstance();
                h.f(defaultInstance, "getDefaultInstance()");
                dsl_create3.setDefaultPreset(defaultInstance);
                preset_build = dsl_create3._build();
            }
        } else {
            PresetKt.Dsl.Companion companion4 = PresetKt.Dsl.INSTANCE;
            MimiProto.Preset.Builder builderNewBuilder4 = MimiProto.Preset.newBuilder();
            h.f(builderNewBuilder4, "newBuilder()");
            PresetKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
            MimiProto.Preset.DefaultPreset defaultInstance2 = MimiProto.Preset.DefaultPreset.getDefaultInstance();
            h.f(defaultInstance2, "getDefaultInstance()");
            dsl_create4.setDefaultPreset(defaultInstance2);
            preset_build = dsl_create4._build();
        }
        dsl_create.setPreset(preset_build);
        return dsl_create._build();
    }
}
