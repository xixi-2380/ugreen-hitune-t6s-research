package io.mimi.proto.v1;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lio/mimi/proto/v1/PresetKt;", "", "<init>", "()V", "Lkotlin/Function1;", "Lio/mimi/proto/v1/PresetKt$DefaultPresetKt$Dsl;", "Lkotlin/m;", "block", "Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset;", "-initializedefaultPreset", "(Lkotlin/jvm/functions/Function1;)Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset;", "defaultPreset", "DefaultPresetKt", "Dsl", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PresetKt {
    public static final PresetKt INSTANCE = new PresetKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lio/mimi/proto/v1/PresetKt$DefaultPresetKt;", "", "()V", "Dsl", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultPresetKt {
        public static final DefaultPresetKt INSTANCE = new DefaultPresetKt();

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lio/mimi/proto/v1/PresetKt$DefaultPresetKt$Dsl;", "", "_builder", "Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset$Builder;", "(Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset$Builder;)V", "_build", "Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset;", "Companion", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @ProtoDslMarker
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final MimiProto.Preset.DefaultPreset.Builder _builder;

            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lio/mimi/proto/v1/PresetKt$DefaultPresetKt$Dsl$Companion;", "", "()V", "_create", "Lio/mimi/proto/v1/PresetKt$DefaultPresetKt$Dsl;", "builder", "Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset$Builder;", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final /* synthetic */ Dsl _create(MimiProto.Preset.DefaultPreset.Builder builder) {
                    h.g(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(MimiProto.Preset.DefaultPreset.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
                this(builder);
            }

            public final /* synthetic */ MimiProto.Preset.DefaultPreset _build() {
                MimiProto.Preset.DefaultPreset defaultPresetBuild = this._builder.build();
                h.f(defaultPresetBuild, "_builder.build()");
                return defaultPresetBuild;
            }

            private Dsl(MimiProto.Preset.DefaultPreset.Builder builder) {
                this._builder = builder;
            }
        }

        private DefaultPresetKt() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u001a8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010#\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lio/mimi/proto/v1/PresetKt$Dsl;", "", "Lio/mimi/proto/v1/MimiProto$Preset$Builder;", "_builder", "<init>", "(Lio/mimi/proto/v1/MimiProto$Preset$Builder;)V", "Lio/mimi/proto/v1/MimiProto$Preset;", "_build", "()Lio/mimi/proto/v1/MimiProto$Preset;", "Lkotlin/m;", "clearDefinedPreset", "()V", "", "hasDefinedPreset", "()Z", "clearDefaultPreset", "hasDefaultPreset", "clearPayload", "Lio/mimi/proto/v1/MimiProto$Preset$Builder;", "", TmpConstant.PROPERTY_VALUE, "getDefinedPreset", "()Ljava/lang/String;", "setDefinedPreset", "(Ljava/lang/String;)V", "definedPreset", "Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset;", "getDefaultPreset", "()Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset;", "setDefaultPreset", "(Lio/mimi/proto/v1/MimiProto$Preset$DefaultPreset;)V", "defaultPreset", "Lio/mimi/proto/v1/MimiProto$Preset$PayloadCase;", "getPayloadCase", "()Lio/mimi/proto/v1/MimiProto$Preset$PayloadCase;", "payloadCase", "Companion", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MimiProto.Preset.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lio/mimi/proto/v1/PresetKt$Dsl$Companion;", "", "()V", "_create", "Lio/mimi/proto/v1/PresetKt$Dsl;", "builder", "Lio/mimi/proto/v1/MimiProto$Preset$Builder;", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(MimiProto.Preset.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MimiProto.Preset.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ MimiProto.Preset _build() {
            MimiProto.Preset presetBuild = this._builder.build();
            h.f(presetBuild, "_builder.build()");
            return presetBuild;
        }

        public final void clearDefaultPreset() {
            this._builder.clearDefaultPreset();
        }

        public final void clearDefinedPreset() {
            this._builder.clearDefinedPreset();
        }

        public final void clearPayload() {
            this._builder.clearPayload();
        }

        public final MimiProto.Preset.DefaultPreset getDefaultPreset() {
            MimiProto.Preset.DefaultPreset defaultPreset = this._builder.getDefaultPreset();
            h.f(defaultPreset, "_builder.getDefaultPreset()");
            return defaultPreset;
        }

        public final String getDefinedPreset() {
            String definedPreset = this._builder.getDefinedPreset();
            h.f(definedPreset, "_builder.getDefinedPreset()");
            return definedPreset;
        }

        public final MimiProto.Preset.PayloadCase getPayloadCase() {
            MimiProto.Preset.PayloadCase payloadCase = this._builder.getPayloadCase();
            h.f(payloadCase, "_builder.getPayloadCase()");
            return payloadCase;
        }

        public final boolean hasDefaultPreset() {
            return this._builder.hasDefaultPreset();
        }

        public final boolean hasDefinedPreset() {
            return this._builder.hasDefinedPreset();
        }

        public final void setDefaultPreset(MimiProto.Preset.DefaultPreset value) {
            h.g(value, "value");
            this._builder.setDefaultPreset(value);
        }

        public final void setDefinedPreset(String value) {
            h.g(value, "value");
            this._builder.setDefinedPreset(value);
        }

        private Dsl(MimiProto.Preset.Builder builder) {
            this._builder = builder;
        }
    }

    private PresetKt() {
    }

    /* JADX INFO: renamed from: -initializedefaultPreset, reason: not valid java name */
    public final MimiProto.Preset.DefaultPreset m526initializedefaultPreset(Function1 block) {
        h.g(block, "block");
        DefaultPresetKt.Dsl.Companion companion = DefaultPresetKt.Dsl.INSTANCE;
        MimiProto.Preset.DefaultPreset.Builder builderNewBuilder = MimiProto.Preset.DefaultPreset.newBuilder();
        h.f(builderNewBuilder, "newBuilder()");
        DefaultPresetKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
