package io.mimi.sdk.core;

import com.squareup.moshi.k;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0007\b\t\n\u000b\f\r\u000eB\u001f\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007\u0082\u0001\u0005\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lio/mimi/sdk/core/MimiCoreException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "ForciblyLoggedOut", "Generic", "MimiErrorResponse", "MimiSDKExpiredException", "OAuth2Response", "ServerResponse", "Timeout", "Lio/mimi/sdk/core/MimiCoreException$ForciblyLoggedOut;", "Lio/mimi/sdk/core/MimiCoreException$Generic;", "Lio/mimi/sdk/core/MimiCoreException$MimiSDKExpiredException;", "Lio/mimi/sdk/core/MimiCoreException$ServerResponse;", "Lio/mimi/sdk/core/MimiCoreException$Timeout;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MimiCoreException extends Exception {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/mimi/sdk/core/MimiCoreException$ForciblyLoggedOut;", "Lio/mimi/sdk/core/MimiCoreException;", "anonymous", "", "message", "", "cause", "", "(ZLjava/lang/String;Ljava/lang/Throwable;)V", "getAnonymous", "()Z", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ForciblyLoggedOut extends MimiCoreException {
        private final boolean anonymous;

        public /* synthetic */ ForciblyLoggedOut(boolean z10, String str, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(z10, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : th);
        }

        public final boolean getAnonymous() {
            return this.anonymous;
        }

        public ForciblyLoggedOut(boolean z10, String str, Throwable th) {
            super(str, th, null);
            this.anonymous = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/mimi/sdk/core/MimiCoreException$Generic;", "Lio/mimi/sdk/core/MimiCoreException;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Generic extends MimiCoreException {
        /* JADX WARN: Multi-variable type inference failed */
        public Generic() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ Generic(String str, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : th);
        }

        public Generic(String str, Throwable th) {
            super(str, th, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lio/mimi/sdk/core/MimiCoreException$MimiErrorResponse;", "Lio/mimi/sdk/core/MimiCoreException$ServerResponse;", "response", "Lretrofit2/Response;", "(Lretrofit2/Response;)V", "errorDetails", "Lio/mimi/sdk/core/ServerError;", "getErrorDetails", "()Lio/mimi/sdk/core/ServerError;", "errorDetails$delegate", "Lkotlin/Lazy;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class MimiErrorResponse extends ServerResponse {

        /* JADX INFO: renamed from: errorDetails$delegate, reason: from kotlin metadata */
        private final Lazy errorDetails;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MimiErrorResponse(Response<?> response) {
            super(response);
            kotlin.jvm.internal.h.g(response, "response");
            this.errorDetails = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.MimiCoreException$MimiErrorResponse$errorDetails$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public final ServerError invoke() {
                    final String message = this.this$0.getMessage();
                    Object objInvoke = null;
                    if (message == null) {
                        return null;
                    }
                    Lazy lazy = e.f31339a;
                    try {
                        objInvoke = new p051dc.a() { // from class: io.mimi.sdk.core.MimiCoreExceptionKt$toServerError$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final ServerError invoke() {
                                return (ServerError) ((k) e.f31339a.getValue()).b(message);
                            }
                        }.invoke();
                    } catch (IOException unused) {
                    }
                    ServerError serverError = (ServerError) objInvoke;
                    return serverError == null ? new ServerError(-1, message, "") : serverError;
                }
            });
        }

        public final ServerError getErrorDetails() {
            return (ServerError) this.errorDetails.getValue();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/mimi/sdk/core/MimiCoreException$MimiSDKExpiredException;", "Lio/mimi/sdk/core/MimiCoreException;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class MimiSDKExpiredException extends MimiCoreException {
        /* JADX WARN: Multi-variable type inference failed */
        public MimiSDKExpiredException() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ MimiSDKExpiredException(String str, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : th);
        }

        public MimiSDKExpiredException(String str, Throwable th) {
            super(str, th, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lio/mimi/sdk/core/MimiCoreException$OAuth2Response;", "Lio/mimi/sdk/core/MimiCoreException$ServerResponse;", "response", "Lretrofit2/Response;", "(Lretrofit2/Response;)V", "errorDetails", "Lio/mimi/sdk/core/OAuth2Error;", "getErrorDetails", "()Lio/mimi/sdk/core/OAuth2Error;", "errorDetails$delegate", "Lkotlin/Lazy;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class OAuth2Response extends ServerResponse {

        /* JADX INFO: renamed from: errorDetails$delegate, reason: from kotlin metadata */
        private final Lazy errorDetails;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OAuth2Response(Response<?> response) {
            super(response);
            kotlin.jvm.internal.h.g(response, "response");
            this.errorDetails = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.MimiCoreException$OAuth2Response$errorDetails$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public final OAuth2Error invoke() {
                    final String message = this.this$0.getMessage();
                    Object objInvoke = null;
                    if (message == null) {
                        return null;
                    }
                    Lazy lazy = e.f31339a;
                    try {
                        objInvoke = new p051dc.a() { // from class: io.mimi.sdk.core.MimiCoreExceptionKt$toOAuth2Error$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final OAuth2Error invoke() {
                                return (OAuth2Error) ((k) e.f31340b.getValue()).b(message);
                            }
                        }.invoke();
                    } catch (IOException unused) {
                    }
                    OAuth2Error oAuth2Error = (OAuth2Error) objInvoke;
                    return oAuth2Error == null ? new OAuth2Error(message, "") : oAuth2Error;
                }
            });
        }

        public final OAuth2Error getErrorDetails() {
            return (OAuth2Error) this.errorDetails.getValue();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u0004\u0018\u00010\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lio/mimi/sdk/core/MimiCoreException$ServerResponse;", "Lio/mimi/sdk/core/MimiCoreException;", "response", "Lretrofit2/Response;", "(Lretrofit2/Response;)V", "status", "", "getStatus", "()I", "type", "Lio/mimi/sdk/core/MimiCoreException$ServerResponse$Type;", "getType", "()Lio/mimi/sdk/core/MimiCoreException$ServerResponse$Type;", "type$delegate", "Lkotlin/Lazy;", "Type", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class ServerResponse extends MimiCoreException {
        private final int status;

        /* JADX INFO: renamed from: type$delegate, reason: from kotlin metadata */
        private final Lazy type;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/core/MimiCoreException$ServerResponse$Type;", "", "(Ljava/lang/String;I)V", "SERVER", "CLIENT", "EXPIRED_SDK", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum Type {
            SERVER,
            CLIENT,
            EXPIRED_SDK
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Multi-variable type inference failed */
        public ServerResponse(Response<?> response) {
            kotlin.jvm.internal.h.g(response, "response");
            ResponseBody responseBodyErrorBody = response.errorBody();
            super(responseBodyErrorBody != null ? responseBodyErrorBody.string() : null, null, 0 == true ? 1 : 0);
            this.status = response.code();
            this.type = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.core.MimiCoreException$ServerResponse$type$2
                {
                    super(0);
                }

                @Override // p051dc.a
                public final MimiCoreException.ServerResponse.Type invoke() {
                    int status = this.this$0.getStatus();
                    if (status == 410) {
                        return MimiCoreException.ServerResponse.Type.EXPIRED_SDK;
                    }
                    if (400 <= status && status < 500) {
                        return MimiCoreException.ServerResponse.Type.CLIENT;
                    }
                    if (500 > status || status >= 600) {
                        return null;
                    }
                    return MimiCoreException.ServerResponse.Type.SERVER;
                }
            });
        }

        public final int getStatus() {
            return this.status;
        }

        public final Type getType() {
            return (Type) this.type.getValue();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/mimi/sdk/core/MimiCoreException$Timeout;", "Lio/mimi/sdk/core/MimiCoreException;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Timeout extends MimiCoreException {
        /* JADX WARN: Multi-variable type inference failed */
        public Timeout() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ Timeout(String str, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : th);
        }

        public Timeout(String str, Throwable th) {
            super(str, th, null);
        }
    }

    public /* synthetic */ MimiCoreException(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    public /* synthetic */ MimiCoreException(String str, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : th, null);
    }

    private MimiCoreException(String str, Throwable th) {
        super(str, th);
    }
}
