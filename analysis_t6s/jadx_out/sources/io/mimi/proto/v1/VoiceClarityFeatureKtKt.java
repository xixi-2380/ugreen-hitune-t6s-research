package io.mimi.proto.v1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u0017*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u001b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0017\u0010\"\u001a\u0004\u0018\u00010\u001f*\u00020\n8F¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0017\u0010&\u001a\u0004\u0018\u00010#*\u00020\n8F¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0017\u0010*\u001a\u0004\u0018\u00010'*\u00020\n8F¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u0017\u0010.\u001a\u0004\u0018\u00010+*\u00020\n8F¢\u0006\u0006\u001a\u0004\b,\u0010-\"\u0017\u00102\u001a\u0004\u0018\u00010/*\u00020\n8F¢\u0006\u0006\u001a\u0004\b0\u00101\"\u0017\u00106\u001a\u0004\u0018\u000103*\u00020\n8F¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0017\u0010:\u001a\u0004\u0018\u000107*\u00020\n8F¢\u0006\u0006\u001a\u0004\b8\u00109\"\u0017\u0010>\u001a\u0004\u0018\u00010;*\u00020\n8F¢\u0006\u0006\u001a\u0004\b<\u0010=\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006?"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;", "Lkotlin/m;", "block", "Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;", "-initializevoiceClarityFeature", "(Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;", "voiceClarityFeature", "copy", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;", "Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;", "Lio/mimi/proto/v1/MimiProto$Personalization;", "getAmbientOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$Personalization;", "ambientOrNull", "Lio/mimi/proto/v1/MimiProto$Denoiser;", "getDenoiserOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$Denoiser;", "denoiserOrNull", "Lio/mimi/proto/v1/MimiProto$Beamformer;", "getBeamformerOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$Beamformer;", "beamformerOrNull", "Lio/mimi/proto/v1/MimiProto$Equalizer;", "getEqualizerOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$Equalizer;", "equalizerOrNull", "Lio/mimi/proto/v1/MimiProto$TransparencyEqualizer;", "getTransparencyEqualizerOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$TransparencyEqualizer;", "transparencyEqualizerOrNull", "Lio/mimi/proto/v1/MimiProto$OutputGain;", "getOutputGainOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$OutputGain;", "outputGainOrNull", "Lio/mimi/proto/v1/MimiProto$PreGain;", "getPreGainOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$PreGain;", "preGainOrNull", "Lio/mimi/proto/v1/MimiProto$AFC;", "getAfcOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$AFC;", "afcOrNull", "Lio/mimi/proto/v1/MimiProto$HowlingDetector;", "getHowlingDetectorOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$HowlingDetector;", "howlingDetectorOrNull", "Lio/mimi/proto/v1/MimiProto$ImpulseAGC;", "getImpulseAgcOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$ImpulseAGC;", "impulseAgcOrNull", "Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;", "getOvadOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;", "ovadOrNull", "Lio/mimi/proto/v1/MimiProto$FBC;", "getFbcOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$FBC;", "fbcOrNull", "Lio/mimi/proto/v1/MimiProto$DRC;", "getDrcOrNull", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureOrBuilder;)Lio/mimi/proto/v1/MimiProto$DRC;", "drcOrNull", "libprocessingschema_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VoiceClarityFeatureKtKt {
    /* JADX INFO: renamed from: -initializevoiceClarityFeature, reason: not valid java name */
    public static final MimiProto.VoiceClarityFeature m537initializevoiceClarityFeature(Function1 block) {
        h.g(block, "block");
        VoiceClarityFeatureKt.Dsl.Companion companion = VoiceClarityFeatureKt.Dsl.INSTANCE;
        MimiProto.VoiceClarityFeature.Builder builderNewBuilder = MimiProto.VoiceClarityFeature.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        VoiceClarityFeatureKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MimiProto.VoiceClarityFeature copy(MimiProto.VoiceClarityFeature voiceClarityFeature, Function1 block) {
        h.g(voiceClarityFeature, "<this>");
        h.g(block, "block");
        VoiceClarityFeatureKt.Dsl.Companion companion = VoiceClarityFeatureKt.Dsl.INSTANCE;
        MimiProto.VoiceClarityFeature.Builder builder = voiceClarityFeature.toBuilder();
        h.f(builder, "this.toBuilder()");
        VoiceClarityFeatureKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MimiProto.AFC getAfcOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasAfc()) {
            return voiceClarityFeatureOrBuilder.getAfc();
        }
        return null;
    }

    public static final MimiProto.Personalization getAmbientOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasAmbient()) {
            return voiceClarityFeatureOrBuilder.getAmbient();
        }
        return null;
    }

    public static final MimiProto.Beamformer getBeamformerOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasBeamformer()) {
            return voiceClarityFeatureOrBuilder.getBeamformer();
        }
        return null;
    }

    public static final MimiProto.Denoiser getDenoiserOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasDenoiser()) {
            return voiceClarityFeatureOrBuilder.getDenoiser();
        }
        return null;
    }

    public static final MimiProto.DRC getDrcOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasDrc()) {
            return voiceClarityFeatureOrBuilder.getDrc();
        }
        return null;
    }

    public static final MimiProto.Equalizer getEqualizerOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasEqualizer()) {
            return voiceClarityFeatureOrBuilder.getEqualizer();
        }
        return null;
    }

    public static final MimiProto.FBC getFbcOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasFbc()) {
            return voiceClarityFeatureOrBuilder.getFbc();
        }
        return null;
    }

    public static final MimiProto.HowlingDetector getHowlingDetectorOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasHowlingDetector()) {
            return voiceClarityFeatureOrBuilder.getHowlingDetector();
        }
        return null;
    }

    public static final MimiProto.ImpulseAGC getImpulseAgcOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasImpulseAgc()) {
            return voiceClarityFeatureOrBuilder.getImpulseAgc();
        }
        return null;
    }

    public static final MimiProto.OutputGain getOutputGainOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasOutputGain()) {
            return voiceClarityFeatureOrBuilder.getOutputGain();
        }
        return null;
    }

    public static final MimiProto.OwnVoiceActivityDetector getOvadOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasOvad()) {
            return voiceClarityFeatureOrBuilder.getOvad();
        }
        return null;
    }

    public static final MimiProto.PreGain getPreGainOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasPreGain()) {
            return voiceClarityFeatureOrBuilder.getPreGain();
        }
        return null;
    }

    public static final MimiProto.TransparencyEqualizer getTransparencyEqualizerOrNull(MimiProto.VoiceClarityFeatureOrBuilder voiceClarityFeatureOrBuilder) {
        h.g(voiceClarityFeatureOrBuilder, "<this>");
        if (voiceClarityFeatureOrBuilder.hasTransparencyEqualizer()) {
            return voiceClarityFeatureOrBuilder.getTransparencyEqualizer();
        }
        return null;
    }
}
