package io.mimi.proto.v1;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lio/mimi/proto/v1/PersonalizationKt;", "", "()V", "Dsl", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersonalizationKt {
    public static final PersonalizationKt INSTANCE = new PersonalizationKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R$\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00198G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010$\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u001f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010'\u001a\u0004\u0018\u00010\u001f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lio/mimi/proto/v1/PersonalizationKt$Dsl;", "", "Lio/mimi/proto/v1/MimiProto$Personalization$Builder;", "_builder", "<init>", "(Lio/mimi/proto/v1/MimiProto$Personalization$Builder;)V", "Lio/mimi/proto/v1/MimiProto$Personalization;", "_build", "()Lio/mimi/proto/v1/MimiProto$Personalization;", "Lkotlin/m;", "clearIsEnabled", "()V", "", "hasIsEnabled", "()Z", "clearIntensity", "hasIntensity", "clearPreset", "hasPreset", "Lio/mimi/proto/v1/MimiProto$Personalization$Builder;", TmpConstant.PROPERTY_VALUE, "getIsEnabled", "setIsEnabled", "(Z)V", "isEnabled", "", "getIntensity", "()D", "setIntensity", "(D)V", "intensity", "Lio/mimi/proto/v1/MimiProto$Preset;", "getPreset", "()Lio/mimi/proto/v1/MimiProto$Preset;", "setPreset", "(Lio/mimi/proto/v1/MimiProto$Preset;)V", "preset", "getPresetOrNull", "(Lio/mimi/proto/v1/PersonalizationKt$Dsl;)Lio/mimi/proto/v1/MimiProto$Preset;", "presetOrNull", "Companion", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MimiProto.Personalization.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lio/mimi/proto/v1/PersonalizationKt$Dsl$Companion;", "", "()V", "_create", "Lio/mimi/proto/v1/PersonalizationKt$Dsl;", "builder", "Lio/mimi/proto/v1/MimiProto$Personalization$Builder;", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(MimiProto.Personalization.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MimiProto.Personalization.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ MimiProto.Personalization _build() {
            MimiProto.Personalization personalizationBuild = this._builder.build();
            h.f(personalizationBuild, "_builder.build()");
            return personalizationBuild;
        }

        public final void clearIntensity() {
            this._builder.clearIntensity();
        }

        public final void clearIsEnabled() {
            this._builder.clearIsEnabled();
        }

        public final void clearPreset() {
            this._builder.clearPreset();
        }

        public final double getIntensity() {
            return this._builder.getIntensity();
        }

        public final boolean getIsEnabled() {
            return this._builder.getIsEnabled();
        }

        public final MimiProto.Preset getPreset() {
            MimiProto.Preset preset = this._builder.getPreset();
            h.f(preset, "_builder.getPreset()");
            return preset;
        }

        public final MimiProto.Preset getPresetOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return PersonalizationKtKt.getPresetOrNull(dsl._builder);
        }

        public final boolean hasIntensity() {
            return this._builder.hasIntensity();
        }

        public final boolean hasIsEnabled() {
            return this._builder.hasIsEnabled();
        }

        public final boolean hasPreset() {
            return this._builder.hasPreset();
        }

        public final void setIntensity(double d10) {
            this._builder.setIntensity(d10);
        }

        public final void setIsEnabled(boolean z10) {
            this._builder.setIsEnabled(z10);
        }

        public final void setPreset(MimiProto.Preset value) {
            h.g(value, "value");
            this._builder.setPreset(value);
        }

        private Dsl(MimiProto.Personalization.Builder builder) {
            this._builder = builder;
        }
    }

    private PersonalizationKt() {
    }
}
