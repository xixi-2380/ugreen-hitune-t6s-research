package io.mimi.proto.v1;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lio/mimi/proto/v1/StateKt;", "", "()V", "Dsl", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StateKt {
    public static final StateKt INSTANCE = new StateKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u0012*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u001c8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010$\u001a\u0004\u0018\u00010\u001c*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lio/mimi/proto/v1/StateKt$Dsl;", "", "Lio/mimi/proto/v1/MimiProto$State$Builder;", "_builder", "<init>", "(Lio/mimi/proto/v1/MimiProto$State$Builder;)V", "Lio/mimi/proto/v1/MimiProto$State;", "_build", "()Lio/mimi/proto/v1/MimiProto$State;", "Lkotlin/m;", "clearSoundPersonalization", "()V", "", "hasSoundPersonalization", "()Z", "clearVoiceClarity", "hasVoiceClarity", "Lio/mimi/proto/v1/MimiProto$State$Builder;", "Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeature;", TmpConstant.PROPERTY_VALUE, "getSoundPersonalization", "()Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeature;", "setSoundPersonalization", "(Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeature;)V", "soundPersonalization", "getSoundPersonalizationOrNull", "(Lio/mimi/proto/v1/StateKt$Dsl;)Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeature;", "soundPersonalizationOrNull", "Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;", "getVoiceClarity", "()Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;", "setVoiceClarity", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;)V", "voiceClarity", "getVoiceClarityOrNull", "(Lio/mimi/proto/v1/StateKt$Dsl;)Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;", "voiceClarityOrNull", "Companion", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MimiProto.State.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lio/mimi/proto/v1/StateKt$Dsl$Companion;", "", "()V", "_create", "Lio/mimi/proto/v1/StateKt$Dsl;", "builder", "Lio/mimi/proto/v1/MimiProto$State$Builder;", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(MimiProto.State.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MimiProto.State.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ MimiProto.State _build() {
            MimiProto.State stateBuild = this._builder.build();
            h.f(stateBuild, "_builder.build()");
            return stateBuild;
        }

        public final void clearSoundPersonalization() {
            this._builder.clearSoundPersonalization();
        }

        public final void clearVoiceClarity() {
            this._builder.clearVoiceClarity();
        }

        public final MimiProto.SoundPersonalizationFeature getSoundPersonalization() {
            MimiProto.SoundPersonalizationFeature soundPersonalization = this._builder.getSoundPersonalization();
            h.f(soundPersonalization, "_builder.getSoundPersonalization()");
            return soundPersonalization;
        }

        public final MimiProto.SoundPersonalizationFeature getSoundPersonalizationOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return StateKtKt.getSoundPersonalizationOrNull(dsl._builder);
        }

        public final MimiProto.VoiceClarityFeature getVoiceClarity() {
            MimiProto.VoiceClarityFeature voiceClarity = this._builder.getVoiceClarity();
            h.f(voiceClarity, "_builder.getVoiceClarity()");
            return voiceClarity;
        }

        public final MimiProto.VoiceClarityFeature getVoiceClarityOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return StateKtKt.getVoiceClarityOrNull(dsl._builder);
        }

        public final boolean hasSoundPersonalization() {
            return this._builder.hasSoundPersonalization();
        }

        public final boolean hasVoiceClarity() {
            return this._builder.hasVoiceClarity();
        }

        public final void setSoundPersonalization(MimiProto.SoundPersonalizationFeature value) {
            h.g(value, "value");
            this._builder.setSoundPersonalization(value);
        }

        public final void setVoiceClarity(MimiProto.VoiceClarityFeature value) {
            h.g(value, "value");
            this._builder.setVoiceClarity(value);
        }

        private Dsl(MimiProto.State.Builder builder) {
            this._builder = builder;
        }
    }

    private StateKt() {
    }
}
