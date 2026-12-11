package io.mimi.proto.v1;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lio/mimi/proto/v1/OwnVoiceActivityDetectorKt;", "", "()V", "Dsl", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OwnVoiceActivityDetectorKt {
    public static final OwnVoiceActivityDetectorKt INSTANCE = new OwnVoiceActivityDetectorKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R$\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00178G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lio/mimi/proto/v1/OwnVoiceActivityDetectorKt$Dsl;", "", "Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector$Builder;", "_builder", "<init>", "(Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector$Builder;)V", "Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;", "_build", "()Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector;", "Lkotlin/m;", "clearIsEnabled", "()V", "", "hasIsEnabled", "()Z", "clearAttenuation", "hasAttenuation", "Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector$Builder;", TmpConstant.PROPERTY_VALUE, "getIsEnabled", "setIsEnabled", "(Z)V", "isEnabled", "", "getAttenuation", "()I", "setAttenuation", "(I)V", "attenuation", "Companion", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MimiProto.OwnVoiceActivityDetector.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lio/mimi/proto/v1/OwnVoiceActivityDetectorKt$Dsl$Companion;", "", "()V", "_create", "Lio/mimi/proto/v1/OwnVoiceActivityDetectorKt$Dsl;", "builder", "Lio/mimi/proto/v1/MimiProto$OwnVoiceActivityDetector$Builder;", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(MimiProto.OwnVoiceActivityDetector.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MimiProto.OwnVoiceActivityDetector.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ MimiProto.OwnVoiceActivityDetector _build() {
            MimiProto.OwnVoiceActivityDetector ownVoiceActivityDetectorBuild = this._builder.build();
            h.f(ownVoiceActivityDetectorBuild, "_builder.build()");
            return ownVoiceActivityDetectorBuild;
        }

        public final void clearAttenuation() {
            this._builder.clearAttenuation();
        }

        public final void clearIsEnabled() {
            this._builder.clearIsEnabled();
        }

        public final int getAttenuation() {
            return this._builder.getAttenuation();
        }

        public final boolean getIsEnabled() {
            return this._builder.getIsEnabled();
        }

        public final boolean hasAttenuation() {
            return this._builder.hasAttenuation();
        }

        public final boolean hasIsEnabled() {
            return this._builder.hasIsEnabled();
        }

        public final void setAttenuation(int i3) {
            this._builder.setAttenuation(i3);
        }

        public final void setIsEnabled(boolean z10) {
            this._builder.setIsEnabled(z10);
        }

        private Dsl(MimiProto.OwnVoiceActivityDetector.Builder builder) {
            this._builder = builder;
        }
    }

    private OwnVoiceActivityDetectorKt() {
    }
}
