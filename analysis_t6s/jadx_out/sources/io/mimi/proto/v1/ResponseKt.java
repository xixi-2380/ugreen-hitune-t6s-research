package io.mimi.proto.v1;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.kotlin.ProtoDslMarker;
import com.quick.qt.analytics.pro.j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lio/mimi/proto/v1/ResponseKt;", "", "()V", "Dsl", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ResponseKt {
    public static final ResponseKt INSTANCE = new ResponseKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u001a8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010#\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lio/mimi/proto/v1/ResponseKt$Dsl;", "", "Lio/mimi/proto/v1/MimiProto$Response$Builder;", "_builder", "<init>", "(Lio/mimi/proto/v1/MimiProto$Response$Builder;)V", "Lio/mimi/proto/v1/MimiProto$Response;", "_build", "()Lio/mimi/proto/v1/MimiProto$Response;", "Lkotlin/m;", "clearData", "()V", "", "hasData", "()Z", "clearError", "hasError", "clearResult", "Lio/mimi/proto/v1/MimiProto$Response$Builder;", "Lio/mimi/proto/v1/MimiProto$ResponseData;", TmpConstant.PROPERTY_VALUE, "getData", "()Lio/mimi/proto/v1/MimiProto$ResponseData;", "setData", "(Lio/mimi/proto/v1/MimiProto$ResponseData;)V", "data", "Lio/mimi/proto/v1/MimiProto$ResponseError;", "getError", "()Lio/mimi/proto/v1/MimiProto$ResponseError;", "setError", "(Lio/mimi/proto/v1/MimiProto$ResponseError;)V", j.ai, "Lio/mimi/proto/v1/MimiProto$Response$ResultCase;", "getResultCase", "()Lio/mimi/proto/v1/MimiProto$Response$ResultCase;", "resultCase", "Companion", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MimiProto.Response.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lio/mimi/proto/v1/ResponseKt$Dsl$Companion;", "", "()V", "_create", "Lio/mimi/proto/v1/ResponseKt$Dsl;", "builder", "Lio/mimi/proto/v1/MimiProto$Response$Builder;", "libprocessingschema_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(MimiProto.Response.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(MimiProto.Response.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ MimiProto.Response _build() {
            MimiProto.Response responseBuild = this._builder.build();
            h.f(responseBuild, "_builder.build()");
            return responseBuild;
        }

        public final void clearData() {
            this._builder.clearData();
        }

        public final void clearError() {
            this._builder.clearError();
        }

        public final void clearResult() {
            this._builder.clearResult();
        }

        public final MimiProto.ResponseData getData() {
            MimiProto.ResponseData data = this._builder.getData();
            h.f(data, "_builder.getData()");
            return data;
        }

        public final MimiProto.ResponseError getError() {
            MimiProto.ResponseError error = this._builder.getError();
            h.f(error, "_builder.getError()");
            return error;
        }

        public final MimiProto.Response.ResultCase getResultCase() {
            MimiProto.Response.ResultCase resultCase = this._builder.getResultCase();
            h.f(resultCase, "_builder.getResultCase()");
            return resultCase;
        }

        public final boolean hasData() {
            return this._builder.hasData();
        }

        public final boolean hasError() {
            return this._builder.hasError();
        }

        public final void setData(MimiProto.ResponseData value) {
            h.g(value, "value");
            this._builder.setData(value);
        }

        public final void setError(MimiProto.ResponseError value) {
            h.g(value, "value");
            this._builder.setError(value);
        }

        private Dsl(MimiProto.Response.Builder builder) {
            this._builder = builder;
        }
    }

    private ResponseKt() {
    }
}
