package io.mimi.proto.v1;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lio/mimi/proto/v1/ResponseDataKt;", "", "()V", "Dsl", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ResponseDataKt {
    public static final ResponseDataKt INSTANCE = new ResponseDataKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00198G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lio/mimi/proto/v1/ResponseDataKt$Dsl;", "", "Lio/mimi/proto/v1/MimiProto$ResponseData$Builder;", "_builder", "<init>", "(Lio/mimi/proto/v1/MimiProto$ResponseData$Builder;)V", "Lio/mimi/proto/v1/MimiProto$ResponseData;", "_build", "()Lio/mimi/proto/v1/MimiProto$ResponseData;", "Lkotlin/m;", "clearState", "()V", "", "hasState", "()Z", "clearMetadata", "hasMetadata", "Lio/mimi/proto/v1/MimiProto$ResponseData$Builder;", "Lio/mimi/proto/v1/MimiProto$State;", TmpConstant.PROPERTY_VALUE, "getState", "()Lio/mimi/proto/v1/MimiProto$State;", "setState", "(Lio/mimi/proto/v1/MimiProto$State;)V", "state", "Lio/mimi/proto/v1/MimiProto$Metadata;", "getMetadata", "()Lio/mimi/proto/v1/MimiProto$Metadata;", "setMetadata", "(Lio/mimi/proto/v1/MimiProto$Metadata;)V", "metadata", "Companion", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MimiProto.ResponseData.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lio/mimi/proto/v1/ResponseDataKt$Dsl$Companion;", "", "()V", "_create", "Lio/mimi/proto/v1/ResponseDataKt$Dsl;", "builder", "Lio/mimi/proto/v1/MimiProto$ResponseData$Builder;", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(MimiProto.ResponseData.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MimiProto.ResponseData.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ MimiProto.ResponseData _build() {
            MimiProto.ResponseData responseDataBuild = this._builder.build();
            h.f(responseDataBuild, "_builder.build()");
            return responseDataBuild;
        }

        public final void clearMetadata() {
            this._builder.clearMetadata();
        }

        public final void clearState() {
            this._builder.clearState();
        }

        public final MimiProto.Metadata getMetadata() {
            MimiProto.Metadata metadata = this._builder.getMetadata();
            h.f(metadata, "_builder.getMetadata()");
            return metadata;
        }

        public final MimiProto.State getState() {
            MimiProto.State state = this._builder.getState();
            h.f(state, "_builder.getState()");
            return state;
        }

        public final boolean hasMetadata() {
            return this._builder.hasMetadata();
        }

        public final boolean hasState() {
            return this._builder.hasState();
        }

        public final void setMetadata(MimiProto.Metadata value) {
            h.g(value, "value");
            this._builder.setMetadata(value);
        }

        public final void setState(MimiProto.State value) {
            h.g(value, "value");
            this._builder.setState(value);
        }

        private Dsl(MimiProto.ResponseData.Builder builder) {
            this._builder = builder;
        }
    }

    private ResponseDataKt() {
    }
}
