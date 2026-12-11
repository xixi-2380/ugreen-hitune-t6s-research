package io.mimi.proto.v1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\b\u001a\u00020\n*\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\f\"\u0017\u0010\u0010\u001a\u0004\u0018\u00010\n*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/proto/v1/PresetKt$Dsl;", "Lkotlin/m;", "block", "Lio/mimi/proto/v1/MimiProto$Preset;", "-initializepreset", "(Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$Preset;", "preset", "copy", "(Lio/mimi/proto/v1/MimiProto$Preset;Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$Preset;", "Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset;", "Lio/mimi/proto/v1/PresetKt$DefaultPresetKt$Dsl;", "(Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset;Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset;", "Lio/mimi/proto/v1/MimiProto$PresetOrBuilder;", "getDefaultPresetOrNull", "(Lio/mimi/proto/v1/MimiProto$PresetOrBuilder;)Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset;", "defaultPresetOrNull", "libprocessingschema_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PresetKtKt {
    /* JADX INFO: renamed from: -initializepreset, reason: not valid java name */
    public static final MimiProto.Preset m527initializepreset(Function1 block) {
        h.g(block, "block");
        PresetKt.Dsl.Companion companion = PresetKt.Dsl.INSTANCE;
        MimiProto.Preset.Builder builderNewBuilder = MimiProto.Preset.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        PresetKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MimiProto.Preset copy(MimiProto.Preset preset, Function1 block) {
        h.g(preset, "<this>");
        h.g(block, "block");
        PresetKt.Dsl.Companion companion = PresetKt.Dsl.INSTANCE;
        MimiProto.Preset.Builder builder = preset.toBuilder();
        h.f(builder, "this.toBuilder()");
        PresetKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MimiProto.Preset.DefaultPreset getDefaultPresetOrNull(MimiProto.PresetOrBuilder presetOrBuilder) {
        h.g(presetOrBuilder, "<this>");
        if (presetOrBuilder.hasDefaultPreset()) {
            return presetOrBuilder.getDefaultPreset();
        }
        return null;
    }

    public static final MimiProto.Preset.DefaultPreset copy(MimiProto.Preset.DefaultPreset defaultPreset, Function1 block) {
        h.g(defaultPreset, "<this>");
        h.g(block, "block");
        PresetKt.DefaultPresetKt.Dsl.Companion companion = PresetKt.DefaultPresetKt.Dsl.INSTANCE;
        MimiProto.Preset.DefaultPreset.Builder builder = defaultPreset.toBuilder();
        h.f(builder, "this.toBuilder()");
        PresetKt.DefaultPresetKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
