package io.mimi.proto.v1;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lio/mimi/proto/v1/MetadataKt;", "", "()V", "Dsl", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MetadataKt {
    public static final MetadataKt INSTANCE = new MetadataKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R$\u0010#\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u001e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0017\u0010&\u001a\u0004\u0018\u00010\u001e*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b$\u0010%R$\u0010,\u001a\u00020'2\u0006\u0010\u0015\u001a\u00020'8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u0010/\u001a\u0004\u0018\u00010'*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lio/mimi/proto/v1/MetadataKt$Dsl;", "", "Lio/mimi/proto/v1/MimiProto$Metadata$Builder;", "_builder", "<init>", "(Lio/mimi/proto/v1/MimiProto$Metadata$Builder;)V", "Lio/mimi/proto/v1/MimiProto$Metadata;", "_build", "()Lio/mimi/proto/v1/MimiProto$Metadata;", "Lkotlin/m;", "clearFirmwareVersion", "()V", "clearHeadphoneIdentifier", "clearSoundPersonalization", "", "hasSoundPersonalization", "()Z", "clearVoiceClarity", "hasVoiceClarity", "Lio/mimi/proto/v1/MimiProto$Metadata$Builder;", "", TmpConstant.PROPERTY_VALUE, "getFirmwareVersion", "()Ljava/lang/String;", "setFirmwareVersion", "(Ljava/lang/String;)V", "firmwareVersion", "getHeadphoneIdentifier", "setHeadphoneIdentifier", "headphoneIdentifier", "Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeatureMetadata;", "getSoundPersonalization", "()Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeatureMetadata;", "setSoundPersonalization", "(Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeatureMetadata;)V", "soundPersonalization", "getSoundPersonalizationOrNull", "(Lio/mimi/proto/v1/MetadataKt$Dsl;)Lio/mimi/proto/v1/MimiProto$SoundPersonalizationFeatureMetadata;", "soundPersonalizationOrNull", "Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureMetadata;", "getVoiceClarity", "()Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureMetadata;", "setVoiceClarity", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureMetadata;)V", "voiceClarity", "getVoiceClarityOrNull", "(Lio/mimi/proto/v1/MetadataKt$Dsl;)Lio/mimi/proto/v1/MimiProto$VoiceClarityFeatureMetadata;", "voiceClarityOrNull", "Companion", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MimiProto.Metadata.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lio/mimi/proto/v1/MetadataKt$Dsl$Companion;", "", "()V", "_create", "Lio/mimi/proto/v1/MetadataKt$Dsl;", "builder", "Lio/mimi/proto/v1/MimiProto$Metadata$Builder;", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(MimiProto.Metadata.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MimiProto.Metadata.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ MimiProto.Metadata _build() {
            MimiProto.Metadata metadataBuild = this._builder.build();
            h.f(metadataBuild, "_builder.build()");
            return metadataBuild;
        }

        public final void clearFirmwareVersion() {
            this._builder.clearFirmwareVersion();
        }

        public final void clearHeadphoneIdentifier() {
            this._builder.clearHeadphoneIdentifier();
        }

        public final void clearSoundPersonalization() {
            this._builder.clearSoundPersonalization();
        }

        public final void clearVoiceClarity() {
            this._builder.clearVoiceClarity();
        }

        public final String getFirmwareVersion() {
            String firmwareVersion = this._builder.getFirmwareVersion();
            h.f(firmwareVersion, "_builder.getFirmwareVersion()");
            return firmwareVersion;
        }

        public final String getHeadphoneIdentifier() {
            String headphoneIdentifier = this._builder.getHeadphoneIdentifier();
            h.f(headphoneIdentifier, "_builder.getHeadphoneIdentifier()");
            return headphoneIdentifier;
        }

        public final MimiProto.SoundPersonalizationFeatureMetadata getSoundPersonalization() {
            MimiProto.SoundPersonalizationFeatureMetadata soundPersonalization = this._builder.getSoundPersonalization();
            h.f(soundPersonalization, "_builder.getSoundPersonalization()");
            return soundPersonalization;
        }

        public final MimiProto.SoundPersonalizationFeatureMetadata getSoundPersonalizationOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return MetadataKtKt.getSoundPersonalizationOrNull(dsl._builder);
        }

        public final MimiProto.VoiceClarityFeatureMetadata getVoiceClarity() {
            MimiProto.VoiceClarityFeatureMetadata voiceClarity = this._builder.getVoiceClarity();
            h.f(voiceClarity, "_builder.getVoiceClarity()");
            return voiceClarity;
        }

        public final MimiProto.VoiceClarityFeatureMetadata getVoiceClarityOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return MetadataKtKt.getVoiceClarityOrNull(dsl._builder);
        }

        public final boolean hasSoundPersonalization() {
            return this._builder.hasSoundPersonalization();
        }

        public final boolean hasVoiceClarity() {
            return this._builder.hasVoiceClarity();
        }

        public final void setFirmwareVersion(String value) {
            h.g(value, "value");
            this._builder.setFirmwareVersion(value);
        }

        public final void setHeadphoneIdentifier(String value) {
            h.g(value, "value");
            this._builder.setHeadphoneIdentifier(value);
        }

        public final void setSoundPersonalization(MimiProto.SoundPersonalizationFeatureMetadata value) {
            h.g(value, "value");
            this._builder.setSoundPersonalization(value);
        }

        public final void setVoiceClarity(MimiProto.VoiceClarityFeatureMetadata value) {
            h.g(value, "value");
            this._builder.setVoiceClarity(value);
        }

        private Dsl(MimiProto.Metadata.Builder builder) {
            this._builder = builder;
        }
    }

    private MetadataKt() {
    }
}
