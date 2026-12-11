package io.mimi.proto.v1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/proto/v1/StateKt$Dsl;", "Lkotlin/m;", "block", "Lio/mimi/proto/v1/MimiProto$State;", "-initializestate", "(Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$State;", "state", "copy", "(Lio/mimi/proto/v1/MimiProto$State;Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$State;", "Lio/mimi/proto/v1/MimiProto$StateOrBuilder;", "Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeature;", "getSoundPersonalizationOrNull", "(Lio/mimi/proto/v1/MimiProto$StateOrBuilder;)Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeature;", "soundPersonalizationOrNull", "Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;", "getVoiceClarityOrNull", "(Lio/mimi/proto/v1/MimiProto$StateOrBuilder;)Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;", "voiceClarityOrNull", "libprocessingschema_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StateKtKt {
    /* JADX INFO: renamed from: -initializestate, reason: not valid java name */
    public static final MimiProto.State m535initializestate(Function1 block) {
        h.g(block, "block");
        StateKt.Dsl.Companion companion = StateKt.Dsl.INSTANCE;
        MimiProto.State.Builder builderNewBuilder = MimiProto.State.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        StateKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MimiProto.State copy(MimiProto.State state, Function1 block) {
        h.g(state, "<this>");
        h.g(block, "block");
        StateKt.Dsl.Companion companion = StateKt.Dsl.INSTANCE;
        MimiProto.State.Builder builder = state.toBuilder();
        h.f(builder, "this.toBuilder()");
        StateKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MimiProto.SoundPersonalizationFeature getSoundPersonalizationOrNull(MimiProto.StateOrBuilder stateOrBuilder) {
        h.g(stateOrBuilder, "<this>");
        if (stateOrBuilder.hasSoundPersonalization()) {
            return stateOrBuilder.getSoundPersonalization();
        }
        return null;
    }

    public static final MimiProto.VoiceClarityFeature getVoiceClarityOrNull(MimiProto.StateOrBuilder stateOrBuilder) {
        h.g(stateOrBuilder, "<this>");
        if (stateOrBuilder.hasVoiceClarity()) {
            return stateOrBuilder.getVoiceClarity();
        }
        return null;
    }
}
