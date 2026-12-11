package io.mimi.proto.v1;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lio/mimi/proto/v1/RequestKt;", "", "()V", "Dsl", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RequestKt {
    public static final RequestKt INSTANCE = new RequestKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010#\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u001e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lio/mimi/proto/v1/RequestKt$Dsl;", "", "Lio/mimi/proto/v1/MimiProto$Request$Builder;", "_builder", "<init>", "(Lio/mimi/proto/v1/MimiProto$Request$Builder;)V", "Lio/mimi/proto/v1/MimiProto$Request;", "_build", "()Lio/mimi/proto/v1/MimiProto$Request;", "Lkotlin/m;", "clearType", "()V", "clearData", "", "hasData", "()Z", "Lio/mimi/proto/v1/MimiProto$Request$Builder;", "Lio/mimi/proto/v1/MimiProto$RequestType;", TmpConstant.PROPERTY_VALUE, "getType", "()Lio/mimi/proto/v1/MimiProto$RequestType;", "setType", "(Lio/mimi/proto/v1/MimiProto$RequestType;)V", "type", "", "getTypeValue", "()I", "setTypeValue", "(I)V", "typeValue", "Lio/mimi/proto/v1/MimiProto$RequestData;", "getData", "()Lio/mimi/proto/v1/MimiProto$RequestData;", "setData", "(Lio/mimi/proto/v1/MimiProto$RequestData;)V", "data", "Companion", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MimiProto.Request.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lio/mimi/proto/v1/RequestKt$Dsl$Companion;", "", "()V", "_create", "Lio/mimi/proto/v1/RequestKt$Dsl;", "builder", "Lio/mimi/proto/v1/MimiProto$Request$Builder;", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(MimiProto.Request.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MimiProto.Request.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ MimiProto.Request _build() {
            MimiProto.Request requestBuild = this._builder.build();
            h.f(requestBuild, "_builder.build()");
            return requestBuild;
        }

        public final void clearData() {
            this._builder.clearData();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        public final MimiProto.RequestData getData() {
            MimiProto.RequestData data = this._builder.getData();
            h.f(data, "_builder.getData()");
            return data;
        }

        public final MimiProto.RequestType getType() {
            MimiProto.RequestType type = this._builder.getType();
            h.f(type, "_builder.getType()");
            return type;
        }

        public final int getTypeValue() {
            return this._builder.getTypeValue();
        }

        public final boolean hasData() {
            return this._builder.hasData();
        }

        public final void setData(MimiProto.RequestData value) {
            h.g(value, "value");
            this._builder.setData(value);
        }

        public final void setType(MimiProto.RequestType value) {
            h.g(value, "value");
            this._builder.setType(value);
        }

        public final void setTypeValue(int i3) {
            this._builder.setTypeValue(i3);
        }

        private Dsl(MimiProto.Request.Builder builder) {
            this._builder = builder;
        }
    }

    private RequestKt() {
    }
}
