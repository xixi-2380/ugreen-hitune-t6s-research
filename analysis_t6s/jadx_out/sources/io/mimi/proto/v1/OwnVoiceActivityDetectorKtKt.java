package io.mimi.proto.v1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"Lkotlin/Function1;", "Lio/mimi/proto/v1/OwnVoiceActivityDetectorKt$Dsl;", "Lkotlin/m;", "block", "Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;", "-initializeownVoiceActivityDetector", "(Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;", "ownVoiceActivityDetector", "copy", "(Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;", "libprocessingschema_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OwnVoiceActivityDetectorKtKt {
    /* JADX INFO: renamed from: -initializeownVoiceActivityDetector, reason: not valid java name */
    public static final MimiProto.OwnVoiceActivityDetector m522initializeownVoiceActivityDetector(Function1 block) {
        h.g(block, "block");
        OwnVoiceActivityDetectorKt.Dsl.Companion companion = OwnVoiceActivityDetectorKt.Dsl.INSTANCE;
        MimiProto.OwnVoiceActivityDetector.Builder builderNewBuilder = MimiProto.OwnVoiceActivityDetector.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        OwnVoiceActivityDetectorKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MimiProto.OwnVoiceActivityDetector copy(MimiProto.OwnVoiceActivityDetector ownVoiceActivityDetector, Function1 block) {
        h.g(ownVoiceActivityDetector, "<this>");
        h.g(block, "block");
        OwnVoiceActivityDetectorKt.Dsl.Companion companion = OwnVoiceActivityDetectorKt.Dsl.INSTANCE;
        MimiProto.OwnVoiceActivityDetector.Builder builder = ownVoiceActivityDetector.toBuilder();
        h.f(builder, "this.toBuilder()");
        OwnVoiceActivityDetectorKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
