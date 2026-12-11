package io.mimi.proto.v1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/proto/v1/SoundPersonalizationFeatureKt$Dsl;", "Lkotlin/m;", "block", "Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeature;", "-initializesoundPersonalizationFeature", "(Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeature;", "soundPersonalizationFeature", "copy", "(Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeature;Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeature;", "Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeatureOrBuilder;", "Lio/mimi/proto/v1/MimiProto$Personalization;", "getMediaOrNull", "(Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$Personalization;", "mediaOrNull", "getVoiceCallOrNull", "voiceCallOrNull", "libprocessingschema_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SoundPersonalizationFeatureKtKt {
    /* JADX INFO: renamed from: -initializesoundPersonalizationFeature, reason: not valid java name */
    public static final MimiProto.SoundPersonalizationFeature m533initializesoundPersonalizationFeature(Function1 block) {
        h.g(block, "block");
        SoundPersonalizationFeatureKt.Dsl.Companion companion = SoundPersonalizationFeatureKt.Dsl.INSTANCE;
        MimiProto.SoundPersonalizationFeature.Builder builderNewBuilder = MimiProto.SoundPersonalizationFeature.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        SoundPersonalizationFeatureKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MimiProto.SoundPersonalizationFeature copy(MimiProto.SoundPersonalizationFeature soundPersonalizationFeature, Function1 block) {
        h.g(soundPersonalizationFeature, "<this>");
        h.g(block, "block");
        SoundPersonalizationFeatureKt.Dsl.Companion companion = SoundPersonalizationFeatureKt.Dsl.INSTANCE;
        MimiProto.SoundPersonalizationFeature.Builder builder = soundPersonalizationFeature.toBuilder();
        h.f(builder, "this.toBuilder()");
        SoundPersonalizationFeatureKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MimiProto.Personalization getMediaOrNull(MimiProto.SoundPersonalizationFeatureOrBuilder soundPersonalizationFeatureOrBuilder) {
        h.g(soundPersonalizationFeatureOrBuilder, "<this>");
        if (soundPersonalizationFeatureOrBuilder.hasMedia()) {
            return soundPersonalizationFeatureOrBuilder.getMedia();
        }
        return null;
    }

    public static final MimiProto.Personalization getVoiceCallOrNull(MimiProto.SoundPersonalizationFeatureOrBuilder soundPersonalizationFeatureOrBuilder) {
        h.g(soundPersonalizationFeatureOrBuilder, "<this>");
        if (soundPersonalizationFeatureOrBuilder.hasVoiceCall()) {
            return soundPersonalizationFeatureOrBuilder.getVoiceCall();
        }
        return null;
    }
}
