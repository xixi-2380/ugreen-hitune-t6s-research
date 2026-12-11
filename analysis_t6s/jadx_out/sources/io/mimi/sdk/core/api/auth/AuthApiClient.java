package io.mimi.sdk.core.api.auth;

import Qa.b;
import Wb.c;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.lib.gif.GifError;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.api.ClientCredentials;
import io.mimi.sdk.core.api.HelperKt;
import io.mimi.sdk.core.model.auth.AuthGrantType;
import io.mimi.sdk.core.model.auth.AuthScope;
import io.mimi.sdk.core.model.auth.AuthToken;
import io.mimi.sdk.core.model.auth.DeviceAuthorizationRequest;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.y;
import p031c5.e;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u001f\u0010 *\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lio/mimi/sdk/core/api/auth/AuthApiClient;", "", "Lio/mimi/sdk/core/api/auth/AuthApi;", "authApi", "Lio/mimi/sdk/core/api/ClientCredentials;", "credentials", "<init>", "(Lio/mimi/sdk/core/api/auth/AuthApi;Lio/mimi/sdk/core/api/ClientCredentials;)V", "", "username", "password", "Lio/mimi/sdk/core/model/auth/AuthToken;", "authenticate", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/model/auth/DeviceAuthorizationRequest;", "deviceAuthorizationRequest", "", "intervalSeconds", "limit", "(Lio/mimi/sdk/core/model/auth/DeviceAuthorizationRequest;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceAuthorization", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userCode", "Lkotlin/m;", "deviceApproval", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "email", "resetPassword", "Lio/mimi/sdk/core/api/auth/AuthApi;", "Lio/mimi/sdk/core/api/ClientCredentials;", "LQa/b;", "getLog", "()LQa/b;", "getLog$delegate", "(Lio/mimi/sdk/core/api/auth/AuthApiClient;)Ljava/lang/Object;", "log", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AuthApiClient {
    static final /* synthetic */ y[] $$delegatedProperties = {k.f33897a.h(new PropertyReference1Impl(AuthApiClient.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};
    private final AuthApi authApi;
    private final ClientCredentials credentials;

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.auth.AuthApiClient$authenticate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.auth.AuthApiClient", f = "AuthApiClient.kt", l = {43}, m = "authenticate")
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthApiClient.this.authenticate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.auth.AuthApiClient$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.auth.AuthApiClient", f = "AuthApiClient.kt", l = {73, 77}, m = "authenticate")
    public static final class AnonymousClass3 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthApiClient.this.authenticate(null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.auth.AuthApiClient$deviceApproval$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.auth.AuthApiClient", f = "AuthApiClient.kt", l = {GifError.ERR_D_NO_COLOR_MAP}, m = "deviceApproval")
    public static final class C18081 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18081(Continuation<? super C18081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthApiClient.this.deviceApproval(null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.auth.AuthApiClient$deviceAuthorization$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.auth.AuthApiClient", f = "AuthApiClient.kt", l = {97}, m = "deviceAuthorization")
    public static final class C18091 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18091(Continuation<? super C18091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthApiClient.this.deviceAuthorization(this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.auth.AuthApiClient$resetPassword$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.auth.AuthApiClient", f = "AuthApiClient.kt", l = {115}, m = "resetPassword")
    public static final class C18101 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18101(Continuation<? super C18101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthApiClient.this.resetPassword(null, this);
        }
    }

    public AuthApiClient(AuthApi authApi, ClientCredentials credentials) {
        h.g(authApi, "authApi");
        h.g(credentials, "credentials");
        this.authApi = authApi;
        this.credentials = credentials;
        e eVar = b.f4319b;
    }

    public static /* synthetic */ Object authenticate$default(AuthApiClient authApiClient, DeviceAuthorizationRequest deviceAuthorizationRequest, int i3, int i10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i3 = 5;
        }
        if ((i11 & 4) != 0) {
            i10 = 100;
        }
        return authApiClient.authenticate(deviceAuthorizationRequest, i3, i10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:28:0x00bd, B:30:0x00c5, B:33:0x00cc, B:34:0x00d4, B:35:0x00d5, B:36:0x00d9, B:17:0x005c), top: B:70:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:28:0x00bd, B:30:0x00c5, B:33:0x00cc, B:34:0x00d4, B:35:0x00d5, B:36:0x00d9, B:17:0x005c), top: B:70:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:28:0x00bd, B:30:0x00c5, B:33:0x00cc, B:34:0x00d4, B:35:0x00d5, B:36:0x00d9, B:17:0x005c), top: B:70:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e7 A[Catch: OAuth2Response -> 0x0108, TryCatch #2 {OAuth2Response -> 0x0108, blocks: (B:39:0x00e2, B:43:0x0107, B:42:0x00e7), top: B:73:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0139, code lost:
    
        if (kotlinx.coroutines.D.m(r10 * 1000, r1) == r3) goto L55;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00e7, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0139 -> B:13:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object authenticate(io.mimi.sdk.core.model.auth.DeviceAuthorizationRequest r18, int r19, int r20, kotlin.coroutines.Continuation<? super io.mimi.sdk.core.model.auth.AuthToken> r21) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.core.api.auth.AuthApiClient.authenticate(io.mimi.sdk.core.model.auth.DeviceAuthorizationRequest, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object deviceApproval(String str, Continuation<? super m> continuation) {
        C18081 c18081;
        if (continuation instanceof C18081) {
            c18081 = (C18081) continuation;
            int i3 = c18081.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18081.label = i3 - Integer.MIN_VALUE;
            } else {
                c18081 = new C18081(continuation);
            }
        } else {
            c18081 = new C18081(continuation);
        }
        Object objDeviceApproval = c18081.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18081.label;
        try {
            if (i10 == 0) {
                f.b(objDeviceApproval);
                Map<String, String> mapN = E.N(new Pair("user_code", str));
                AuthApi authApi = this.authApi;
                c18081.label = 1;
                objDeviceApproval = authApi.deviceApproval(mapN, c18081);
                if (objDeviceApproval == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objDeviceApproval);
            }
            Response response = (Response) objDeviceApproval;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            response.body();
            return m.f33901a;
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object deviceAuthorization(Continuation<? super DeviceAuthorizationRequest> continuation) throws Exception {
        C18091 c18091;
        if (continuation instanceof C18091) {
            c18091 = (C18091) continuation;
            int i3 = c18091.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18091.label = i3 - Integer.MIN_VALUE;
            } else {
                c18091 = new C18091(continuation);
            }
        } else {
            c18091 = new C18091(continuation);
        }
        Object objDeviceAuthorization = c18091.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18091.label;
        try {
            if (i10 == 0) {
                f.b(objDeviceAuthorization);
                Map<String, String> mapO = E.O(new Pair("client_id", this.credentials.getId()), new Pair("scope", AuthScope.EMAIL.getScope()));
                AuthApi authApi = this.authApi;
                c18091.label = 1;
                objDeviceAuthorization = authApi.deviceAuthorization(mapO, c18091);
                if (objDeviceAuthorization == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objDeviceAuthorization);
            }
            Response response = (Response) objDeviceAuthorization;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, 0 == true ? 1 : 0);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    public final b getLog() {
        e eVar = b.f4319b;
        return e.y(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resetPassword(String str, Continuation<? super m> continuation) throws Exception {
        C18101 c18101;
        if (continuation instanceof C18101) {
            c18101 = (C18101) continuation;
            int i3 = c18101.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18101.label = i3 - Integer.MIN_VALUE;
            } else {
                c18101 = new C18101(continuation);
            }
        } else {
            c18101 = new C18101(continuation);
        }
        Object objResetPassword = c18101.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18101.label;
        try {
            if (i10 == 0) {
                f.b(objResetPassword);
                Map<String, String> mapN = E.N(new Pair("email", str));
                AuthApi authApi = this.authApi;
                c18101.label = 1;
                objResetPassword = authApi.resetPassword(mapN, c18101);
                if (objResetPassword == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objResetPassword);
            }
            Response response = (Response) objResetPassword;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            response.body();
            return m.f33901a;
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object authenticate(String str, String str2, Continuation<? super AuthToken> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        try {
            if (i10 == 0) {
                f.b(obj);
                Map<String, String> mapO = E.O(new Pair("username", str), new Pair("password", str2), new Pair("client_id", this.credentials.getId()), new Pair("client_secret", this.credentials.getSecret()), new Pair("grant_type", AuthGrantType.PASSWORD.getType()), new Pair("scope", AuthScope.EMAIL.getScope()));
                AuthApi authApi = this.authApi;
                anonymousClass1.label = 1;
                obj = authApi.token(mapO, anonymousClass1);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(obj);
            }
            Response response = (Response) obj;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, 0 == true ? 1 : 0);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }
}
