package io.mimi.proto.v1;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lio/mimi/proto/v1/PersonalizationMetadataKt;", "", "()V", "Dsl", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersonalizationMetadataKt {
    public static final PersonalizationMetadataKt INSTANCE = new PersonalizationMetadataKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00158G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lio/mimi/proto/v1/PersonalizationMetadataKt$Dsl;", "", "Lio/mimi/proto/v1/MimiProto$PersonalizationMetadata$Builder;", "_builder", "<init>", "(Lio/mimi/proto/v1/MimiProto$PersonalizationMetadata$Builder;)V", "Lio/mimi/proto/v1/MimiProto$PersonalizationMetadata;", "_build", "()Lio/mimi/proto/v1/MimiProto$PersonalizationMetadata;", "Lkotlin/m;", "clearPurpose", "()V", "clearTechLevel", "Lio/mimi/proto/v1/MimiProto$PersonalizationMetadata$Builder;", "", TmpConstant.PROPERTY_VALUE, "getPurpose", "()Ljava/lang/String;", "setPurpose", "(Ljava/lang/String;)V", "purpose", "", "getTechLevel", "()I", "setTechLevel", "(I)V", "techLevel", "Companion", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MimiProto.PersonalizationMetadata.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lio/mimi/proto/v1/PersonalizationMetadataKt$Dsl$Companion;", "", "()V", "_create", "Lio/mimi/proto/v1/PersonalizationMetadataKt$Dsl;", "builder", "Lio/mimi/proto/v1/MimiProto$PersonalizationMetadata$Builder;", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(MimiProto.PersonalizationMetadata.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MimiProto.PersonalizationMetadata.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ MimiProto.PersonalizationMetadata _build() {
            MimiProto.PersonalizationMetadata personalizationMetadataBuild = this._builder.build();
            h.f(personalizationMetadataBuild, "_builder.build()");
            return personalizationMetadataBuild;
        }

        public final void clearPurpose() {
            this._builder.clearPurpose();
        }

        public final void clearTechLevel() {
            this._builder.clearTechLevel();
        }

        public final String getPurpose() {
            String purpose = this._builder.getPurpose();
            h.f(purpose, "_builder.getPurpose()");
            return purpose;
        }

        public final int getTechLevel() {
            return this._builder.getTechLevel();
        }

        public final void setPurpose(String value) {
            h.g(value, "value");
            this._builder.setPurpose(value);
        }

        public final void setTechLevel(int i3) {
            this._builder.setTechLevel(i3);
        }

        private Dsl(MimiProto.PersonalizationMetadata.Builder builder) {
            this._builder = builder;
        }
    }

    private PersonalizationMetadataKt() {
    }
}
