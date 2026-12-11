package io.mimi.proto.v1;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lio/mimi/proto/v1/VoiceClarityFeatureKt;", "", "()V", "Dsl", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VoiceClarityFeatureKt {
    public static final VoiceClarityFeatureKt INSTANCE = new VoiceClarityFeatureKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ¤\u00012\u00020\u0001:\u0002¤\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u000bJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u000bJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\t¢\u0006\u0004\b!\u0010\u000bJ\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000eJ\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u000bJ\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010\u000eJ\r\u0010%\u001a\u00020\t¢\u0006\u0004\b%\u0010\u000bJ\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010\u000eJ\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\u000bJ\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R$\u0010.\u001a\u00020\f2\u0006\u0010*\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010-R$\u00104\u001a\u00020/2\u0006\u0010*\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0017\u00107\u001a\u0004\u0018\u00010/*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b5\u00106R$\u0010=\u001a\u0002082\u0006\u0010*\u001a\u0002088G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0017\u0010@\u001a\u0004\u0018\u000108*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b>\u0010?R$\u0010F\u001a\u00020A2\u0006\u0010*\u001a\u00020A8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0017\u0010I\u001a\u0004\u0018\u00010A*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bG\u0010HR$\u0010O\u001a\u00020J2\u0006\u0010*\u001a\u00020J8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0017\u0010R\u001a\u0004\u0018\u00010J*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bP\u0010QR$\u0010X\u001a\u00020S2\u0006\u0010*\u001a\u00020S8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0017\u0010[\u001a\u0004\u0018\u00010S*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bY\u0010ZR$\u0010a\u001a\u00020\\2\u0006\u0010*\u001a\u00020\\8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u0017\u0010d\u001a\u0004\u0018\u00010\\*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bb\u0010cR$\u0010j\u001a\u00020e2\u0006\u0010*\u001a\u00020e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u0017\u0010m\u001a\u0004\u0018\u00010e*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bk\u0010lR$\u0010s\u001a\u00020n2\u0006\u0010*\u001a\u00020n8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0017\u0010v\u001a\u0004\u0018\u00010n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bt\u0010uR$\u0010|\u001a\u00020w2\u0006\u0010*\u001a\u00020w8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u0017\u0010\u007f\u001a\u0004\u0018\u00010w*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b}\u0010~R+\u0010\u0085\u0001\u001a\u00030\u0080\u00012\u0007\u0010*\u001a\u00030\u0080\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001b\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0080\u0001*\u00020\u00008F¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R+\u0010\u008e\u0001\u001a\u00030\u0089\u00012\u0007\u0010*\u001a\u00030\u0089\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001b\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0089\u0001*\u00020\u00008F¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R+\u0010\u0097\u0001\u001a\u00030\u0092\u00012\u0007\u0010*\u001a\u00030\u0092\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001b\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0092\u0001*\u00020\u00008F¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R+\u0010 \u0001\u001a\u00030\u009b\u00012\u0007\u0010*\u001a\u00030\u009b\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001b\u0010£\u0001\u001a\u0005\u0018\u00010\u009b\u0001*\u00020\u00008F¢\u0006\b\u001a\u0006\b¡\u0001\u0010¢\u0001¨\u0006¥\u0001"}, d2 = {"Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;", "", "Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature$Builder;", "_builder", "<init>", "(Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature$Builder;)V", "Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;", "_build", "()Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature;", "Lkotlin/m;", "clearIsRunning", "()V", "", "hasIsRunning", "()Z", "clearAmbient", "hasAmbient", "clearDenoiser", "hasDenoiser", "clearBeamformer", "hasBeamformer", "clearEqualizer", "hasEqualizer", "clearTransparencyEqualizer", "hasTransparencyEqualizer", "clearOutputGain", "hasOutputGain", "clearPreGain", "hasPreGain", "clearAfc", "hasAfc", "clearHowlingDetector", "hasHowlingDetector", "clearImpulseAgc", "hasImpulseAgc", "clearOvad", "hasOvad", "clearFbc", "hasFbc", "clearDrc", "hasDrc", "Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature$Builder;", TmpConstant.PROPERTY_VALUE, "getIsRunning", "setIsRunning", "(Z)V", "isRunning", "Lio/mimi/proto/v1/MimiProto$Personalization;", "getAmbient", "()Lio/mimi/proto/v1/MimiProto$Personalization;", "setAmbient", "(Lio/mimi/proto/v1/MimiProto$Personalization;)V", "ambient", "getAmbientOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$Personalization;", "ambientOrNull", "Lio/mimi/proto/v1/MimiProto$Denoiser;", "getDenoiser", "()Lio/mimi/proto/v1/MimiProto$Denoiser;", "setDenoiser", "(Lio/mimi/proto/v1/MimiProto$Denoiser;)V", "denoiser", "getDenoiserOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$Denoiser;", "denoiserOrNull", "Lio/mimi/proto/v1/MimiProto$Beamformer;", "getBeamformer", "()Lio/mimi/proto/v1/MimiProto$Beamformer;", "setBeamformer", "(Lio/mimi/proto/v1/MimiProto$Beamformer;)V", "beamformer", "getBeamformerOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$Beamformer;", "beamformerOrNull", "Lio/mimi/proto/v1/MimiProto$Equalizer;", "getEqualizer", "()Lio/mimi/proto/v1/MimiProto$Equalizer;", "setEqualizer", "(Lio/mimi/proto/v1/MimiProto$Equalizer;)V", "equalizer", "getEqualizerOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$Equalizer;", "equalizerOrNull", "Lio/mimi/proto/v1/MimiProto$TransparencyEqualizer;", "getTransparencyEqualizer", "()Lio/mimi/proto/v1/MimiProto$TransparencyEqualizer;", "setTransparencyEqualizer", "(Lio/mimi/proto/v1/MimiProto$TransparencyEqualizer;)V", "transparencyEqualizer", "getTransparencyEqualizerOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$TransparencyEqualizer;", "transparencyEqualizerOrNull", "Lio/mimi/proto/v1/MimiProto$OutputGain;", "getOutputGain", "()Lio/mimi/proto/v1/MimiProto$OutputGain;", "setOutputGain", "(Lio/mimi/proto/v1/MimiProto$OutputGain;)V", "outputGain", "getOutputGainOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$OutputGain;", "outputGainOrNull", "Lio/mimi/proto/v1/MimiProto$PreGain;", "getPreGain", "()Lio/mimi/proto/v1/MimiProto$PreGain;", "setPreGain", "(Lio/mimi/proto/v1/MimiProto$PreGain;)V", "preGain", "getPreGainOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$PreGain;", "preGainOrNull", "Lio/mimi/proto/v1/MimiProto$AFC;", "getAfc", "()Lio/mimi/proto/v1/MimiProto$AFC;", "setAfc", "(Lio/mimi/proto/v1/MimiProto$AFC;)V", "afc", "getAfcOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$AFC;", "afcOrNull", "Lio/mimi/proto/v1/MimiProto$HowlingDetector;", "getHowlingDetector", "()Lio/mimi/proto/v1/MimiProto$HowlingDetector;", "setHowlingDetector", "(Lio/mimi/proto/v1/MimiProto$HowlingDetector;)V", "howlingDetector", "getHowlingDetectorOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$HowlingDetector;", "howlingDetectorOrNull", "Lio/mimi/proto/v1/MimiProto$ImpulseAGC;", "getImpulseAgc", "()Lio/mimi/proto/v1/MimiProto$ImpulseAGC;", "setImpulseAgc", "(Lio/mimi/proto/v1/MimiProto$ImpulseAGC;)V", "impulseAgc", "getImpulseAgcOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$ImpulseAGC;", "impulseAgcOrNull", "Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;", "getOvad", "()Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;", "setOvad", "(Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;)V", "ovad", "getOvadOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;", "ovadOrNull", "Lio/mimi/proto/v1/MimiProto$FBC;", "getFbc", "()Lio/mimi/proto/v1/MimiProto$FBC;", "setFbc", "(Lio/mimi/proto/v1/MimiProto$FBC;)V", "fbc", "getFbcOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$FBC;", "fbcOrNull", "Lio/mimi/proto/v1/MimiProto$DRC;", "getDrc", "()Lio/mimi/proto/v1/MimiProto$DRC;", "setDrc", "(Lio/mimi/proto/v1/MimiProto$DRC;)V", "drc", "getDrcOrNull", "(Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;)Lio/mimi/proto/v1/MimiProto$DRC;", "drcOrNull", "Companion", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MimiProto.VoiceClarityFeature.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl$Companion;", "", "()V", "_create", "Lio/mimi/proto/v1/VoiceClarityFeatureKt$Dsl;", "builder", "Lio/mimi/proto/v1/MimiProto$VoiceClarityFeature$Builder;", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(MimiProto.VoiceClarityFeature.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MimiProto.VoiceClarityFeature.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ MimiProto.VoiceClarityFeature _build() {
            MimiProto.VoiceClarityFeature voiceClarityFeatureBuild = this._builder.build();
            h.f(voiceClarityFeatureBuild, "_builder.build()");
            return voiceClarityFeatureBuild;
        }

        public final void clearAfc() {
            this._builder.clearAfc();
        }

        public final void clearAmbient() {
            this._builder.clearAmbient();
        }

        public final void clearBeamformer() {
            this._builder.clearBeamformer();
        }

        public final void clearDenoiser() {
            this._builder.clearDenoiser();
        }

        public final void clearDrc() {
            this._builder.clearDrc();
        }

        public final void clearEqualizer() {
            this._builder.clearEqualizer();
        }

        public final void clearFbc() {
            this._builder.clearFbc();
        }

        public final void clearHowlingDetector() {
            this._builder.clearHowlingDetector();
        }

        public final void clearImpulseAgc() {
            this._builder.clearImpulseAgc();
        }

        public final void clearIsRunning() {
            this._builder.clearIsRunning();
        }

        public final void clearOutputGain() {
            this._builder.clearOutputGain();
        }

        public final void clearOvad() {
            this._builder.clearOvad();
        }

        public final void clearPreGain() {
            this._builder.clearPreGain();
        }

        public final void clearTransparencyEqualizer() {
            this._builder.clearTransparencyEqualizer();
        }

        public final MimiProto.AFC getAfc() {
            MimiProto.AFC afc = this._builder.getAfc();
            h.f(afc, "_builder.getAfc()");
            return afc;
        }

        public final MimiProto.AFC getAfcOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getAfcOrNull(dsl._builder);
        }

        public final MimiProto.Personalization getAmbient() {
            MimiProto.Personalization ambient = this._builder.getAmbient();
            h.f(ambient, "_builder.getAmbient()");
            return ambient;
        }

        public final MimiProto.Personalization getAmbientOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getAmbientOrNull(dsl._builder);
        }

        public final MimiProto.Beamformer getBeamformer() {
            MimiProto.Beamformer beamformer = this._builder.getBeamformer();
            h.f(beamformer, "_builder.getBeamformer()");
            return beamformer;
        }

        public final MimiProto.Beamformer getBeamformerOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getBeamformerOrNull(dsl._builder);
        }

        public final MimiProto.Denoiser getDenoiser() {
            MimiProto.Denoiser denoiser = this._builder.getDenoiser();
            h.f(denoiser, "_builder.getDenoiser()");
            return denoiser;
        }

        public final MimiProto.Denoiser getDenoiserOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getDenoiserOrNull(dsl._builder);
        }

        public final MimiProto.DRC getDrc() {
            MimiProto.DRC drc = this._builder.getDrc();
            h.f(drc, "_builder.getDrc()");
            return drc;
        }

        public final MimiProto.DRC getDrcOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getDrcOrNull(dsl._builder);
        }

        public final MimiProto.Equalizer getEqualizer() {
            MimiProto.Equalizer equalizer = this._builder.getEqualizer();
            h.f(equalizer, "_builder.getEqualizer()");
            return equalizer;
        }

        public final MimiProto.Equalizer getEqualizerOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getEqualizerOrNull(dsl._builder);
        }

        public final MimiProto.FBC getFbc() {
            MimiProto.FBC fbc = this._builder.getFbc();
            h.f(fbc, "_builder.getFbc()");
            return fbc;
        }

        public final MimiProto.FBC getFbcOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getFbcOrNull(dsl._builder);
        }

        public final MimiProto.HowlingDetector getHowlingDetector() {
            MimiProto.HowlingDetector howlingDetector = this._builder.getHowlingDetector();
            h.f(howlingDetector, "_builder.getHowlingDetector()");
            return howlingDetector;
        }

        public final MimiProto.HowlingDetector getHowlingDetectorOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getHowlingDetectorOrNull(dsl._builder);
        }

        public final MimiProto.ImpulseAGC getImpulseAgc() {
            MimiProto.ImpulseAGC impulseAgc = this._builder.getImpulseAgc();
            h.f(impulseAgc, "_builder.getImpulseAgc()");
            return impulseAgc;
        }

        public final MimiProto.ImpulseAGC getImpulseAgcOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getImpulseAgcOrNull(dsl._builder);
        }

        public final boolean getIsRunning() {
            return this._builder.getIsRunning();
        }

        public final MimiProto.OutputGain getOutputGain() {
            MimiProto.OutputGain outputGain = this._builder.getOutputGain();
            h.f(outputGain, "_builder.getOutputGain()");
            return outputGain;
        }

        public final MimiProto.OutputGain getOutputGainOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getOutputGainOrNull(dsl._builder);
        }

        public final MimiProto.OwnVoiceActivityDetector getOvad() {
            MimiProto.OwnVoiceActivityDetector ovad = this._builder.getOvad();
            h.f(ovad, "_builder.getOvad()");
            return ovad;
        }

        public final MimiProto.OwnVoiceActivityDetector getOvadOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getOvadOrNull(dsl._builder);
        }

        public final MimiProto.PreGain getPreGain() {
            MimiProto.PreGain preGain = this._builder.getPreGain();
            h.f(preGain, "_builder.getPreGain()");
            return preGain;
        }

        public final MimiProto.PreGain getPreGainOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getPreGainOrNull(dsl._builder);
        }

        public final MimiProto.TransparencyEqualizer getTransparencyEqualizer() {
            MimiProto.TransparencyEqualizer transparencyEqualizer = this._builder.getTransparencyEqualizer();
            h.f(transparencyEqualizer, "_builder.getTransparencyEqualizer()");
            return transparencyEqualizer;
        }

        public final MimiProto.TransparencyEqualizer getTransparencyEqualizerOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return VoiceClarityFeatureKtKt.getTransparencyEqualizerOrNull(dsl._builder);
        }

        public final boolean hasAfc() {
            return this._builder.hasAfc();
        }

        public final boolean hasAmbient() {
            return this._builder.hasAmbient();
        }

        public final boolean hasBeamformer() {
            return this._builder.hasBeamformer();
        }

        public final boolean hasDenoiser() {
            return this._builder.hasDenoiser();
        }

        public final boolean hasDrc() {
            return this._builder.hasDrc();
        }

        public final boolean hasEqualizer() {
            return this._builder.hasEqualizer();
        }

        public final boolean hasFbc() {
            return this._builder.hasFbc();
        }

        public final boolean hasHowlingDetector() {
            return this._builder.hasHowlingDetector();
        }

        public final boolean hasImpulseAgc() {
            return this._builder.hasImpulseAgc();
        }

        public final boolean hasIsRunning() {
            return this._builder.hasIsRunning();
        }

        public final boolean hasOutputGain() {
            return this._builder.hasOutputGain();
        }

        public final boolean hasOvad() {
            return this._builder.hasOvad();
        }

        public final boolean hasPreGain() {
            return this._builder.hasPreGain();
        }

        public final boolean hasTransparencyEqualizer() {
            return this._builder.hasTransparencyEqualizer();
        }

        public final void setAfc(MimiProto.AFC value) {
            h.g(value, "value");
            this._builder.setAfc(value);
        }

        public final void setAmbient(MimiProto.Personalization value) {
            h.g(value, "value");
            this._builder.setAmbient(value);
        }

        public final void setBeamformer(MimiProto.Beamformer value) {
            h.g(value, "value");
            this._builder.setBeamformer(value);
        }

        public final void setDenoiser(MimiProto.Denoiser value) {
            h.g(value, "value");
            this._builder.setDenoiser(value);
        }

        public final void setDrc(MimiProto.DRC value) {
            h.g(value, "value");
            this._builder.setDrc(value);
        }

        public final void setEqualizer(MimiProto.Equalizer value) {
            h.g(value, "value");
            this._builder.setEqualizer(value);
        }

        public final void setFbc(MimiProto.FBC value) {
            h.g(value, "value");
            this._builder.setFbc(value);
        }

        public final void setHowlingDetector(MimiProto.HowlingDetector value) {
            h.g(value, "value");
            this._builder.setHowlingDetector(value);
        }

        public final void setImpulseAgc(MimiProto.ImpulseAGC value) {
            h.g(value, "value");
            this._builder.setImpulseAgc(value);
        }

        public final void setIsRunning(boolean z10) {
            this._builder.setIsRunning(z10);
        }

        public final void setOutputGain(MimiProto.OutputGain value) {
            h.g(value, "value");
            this._builder.setOutputGain(value);
        }

        public final void setOvad(MimiProto.OwnVoiceActivityDetector value) {
            h.g(value, "value");
            this._builder.setOvad(value);
        }

        public final void setPreGain(MimiProto.PreGain value) {
            h.g(value, "value");
            this._builder.setPreGain(value);
        }

        public final void setTransparencyEqualizer(MimiProto.TransparencyEqualizer value) {
            h.g(value, "value");
            this._builder.setTransparencyEqualizer(value);
        }

        private Dsl(MimiProto.VoiceClarityFeature.Builder builder) {
            this._builder = builder;
        }
    }

    private VoiceClarityFeatureKt() {
    }
}
