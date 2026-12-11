package com.ugreen.rnmodule.communication;

import android.util.Log;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.x;
import kotlinx.coroutines.D;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpStatusCodesKt;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u0010\u0010\u000fJ.\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u0011\u0010\u000fJ.\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\bR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/ugreen/rnmodule/communication/UGRNHttpBridge;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lkotlin/m;", "initializeAutomatically", "()V", "", "url", "Lcom/facebook/react/bridge/ReadableMap;", "params", "headers", "makeGetRequestWithApiClient", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makePostRequestWithApiClient", "makePutRequestWithApiClient", "makeDeleteRequestWithApiClient", "getName", "()Ljava/lang/String;", "method", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "httpRequest", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "onModuleCleanup", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "baseUrl", "Ljava/lang/String;", "Companion", "com/ugreen/rnmodule/communication/d", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNHttpBridge extends BaseRNBridge {
    public static final d Companion = new d();
    public static final String MODULE_NAME = "UGRNHttpBridge";
    private static final String TAG = "UGRNHttpBridge";
    private String baseUrl;
    private final AtomicBoolean isInitialized;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.communication.UGRNHttpBridge$makeDeleteRequestWithApiClient$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.rnmodule.communication.UGRNHttpBridge", f = "UGRNHttpBridge.kt", l = {232}, m = "makeDeleteRequestWithApiClient")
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
            return UGRNHttpBridge.this.makeDeleteRequestWithApiClient(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.communication.UGRNHttpBridge$makeGetRequestWithApiClient$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.rnmodule.communication.UGRNHttpBridge", f = "UGRNHttpBridge.kt", l = {143}, m = "makeGetRequestWithApiClient")
    public static final class C16421 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C16421(Continuation<? super C16421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UGRNHttpBridge.this.makeGetRequestWithApiClient(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.communication.UGRNHttpBridge$makePostRequestWithApiClient$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.rnmodule.communication.UGRNHttpBridge", f = "UGRNHttpBridge.kt", l = {173}, m = "makePostRequestWithApiClient")
    public static final class C16431 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C16431(Continuation<? super C16431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UGRNHttpBridge.this.makePostRequestWithApiClient(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.communication.UGRNHttpBridge$makePutRequestWithApiClient$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.rnmodule.communication.UGRNHttpBridge", f = "UGRNHttpBridge.kt", l = {HttpStatusCodesKt.HTTP_NOT_AUTHORITATIVE}, m = "makePutRequestWithApiClient")
    public static final class C16441 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C16441(Continuation<? super C16441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UGRNHttpBridge.this.makePutRequestWithApiClient(null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNHttpBridge(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        this.isInitialized = new AtomicBoolean(false);
        this.baseUrl = "https://api.ugreen.com";
        initializeAutomatically();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void httpRequest$lambda$1(String str, ReadableMap readableMap, ReadableMap readableMap2, String str2, Promise promise, UGRNHttpBridge uGRNHttpBridge) throws Throwable {
        try {
            try {
                if (!x.v0(str, "http://", false) && !x.v0(str, "https://", false)) {
                    D.F(EmptyCoroutineContext.INSTANCE, new UGRNHttpBridge$httpRequest$1$2(str2, uGRNHttpBridge, str, readableMap, readableMap2, promise, null));
                    return;
                }
                LinkedHashMap linkedHashMapY = com.th3rdwave.safeareacontext.g.Y(readableMap);
                Map mapZ = com.th3rdwave.safeareacontext.g.Z(readableMap2);
                if (mapZ == null) {
                    mapZ = E.J();
                }
                com.ugreen.net.g.c(str, str2, linkedHashMapY, mapZ, new G1.b(promise, 28));
                return;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        Exception exc = e;
        Log.e("UGRNHttpBridge", "HTTP request error: " + exc.getMessage());
        String message = exc.getMessage();
        if (message == null) {
            message = "HTTP request failed";
        }
        promise.reject(com.quick.qt.analytics.pro.j.ai, message);
    }

    private final void initializeAutomatically() {
        try {
            String str = com.ugreen.net.a.c;
            if (str.length() == 0) {
                str = "https://api.ugreen.com";
            }
            this.baseUrl = str;
        } catch (Exception unused) {
            this.baseUrl = "https://api.ugreen.com";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object makeDeleteRequestWithApiClient(String str, ReadableMap readableMap, ReadableMap readableMap2, Continuation<? super String> continuation) {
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
        Object objB = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objB);
                Map<String, String> mapZ = com.th3rdwave.safeareacontext.g.Z(readableMap);
                if (mapZ == null) {
                    mapZ = E.J();
                }
                Map<String, String> mapZ2 = com.th3rdwave.safeareacontext.g.Z(readableMap2);
                if (mapZ2 == null) {
                    mapZ2 = E.J();
                }
                com.ugreen.net.c cVar = com.ugreen.net.a.f29379b;
                if (cVar == null) {
                    kotlin.jvm.internal.h.n("apiService");
                    throw null;
                }
                anonymousClass1.label = 1;
                objB = cVar.b(str, mapZ, mapZ2, anonymousClass1);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objB);
            }
            Response response = (Response) objB;
            if (response.isSuccessful()) {
                ResponseBody responseBody = (ResponseBody) response.body();
                if (responseBody != null) {
                    return responseBody.string();
                }
            } else {
                ResponseBody responseBodyErrorBody = response.errorBody();
                if (responseBodyErrorBody != null) {
                    return responseBodyErrorBody.string();
                }
            }
            return null;
        } catch (Exception e10) {
            Log.e("UGRNHttpBridge", "DELETE request error: " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object makeGetRequestWithApiClient(String str, ReadableMap readableMap, ReadableMap readableMap2, Continuation<? super String> continuation) {
        C16421 c16421;
        if (continuation instanceof C16421) {
            c16421 = (C16421) continuation;
            int i3 = c16421.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c16421.label = i3 - Integer.MIN_VALUE;
            } else {
                c16421 = new C16421(continuation);
            }
        } else {
            c16421 = new C16421(continuation);
        }
        Object objL = c16421.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c16421.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objL);
                Map<String, String> mapZ = com.th3rdwave.safeareacontext.g.Z(readableMap);
                if (mapZ == null) {
                    mapZ = E.J();
                }
                Map<String, String> mapZ2 = com.th3rdwave.safeareacontext.g.Z(readableMap2);
                if (mapZ2 == null) {
                    mapZ2 = E.J();
                }
                com.ugreen.net.c cVar = com.ugreen.net.a.f29379b;
                if (cVar == null) {
                    kotlin.jvm.internal.h.n("apiService");
                    throw null;
                }
                c16421.label = 1;
                objL = cVar.L(str, mapZ, mapZ2, c16421);
                if (objL == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objL);
            }
            Response response = (Response) objL;
            if (response.isSuccessful()) {
                ResponseBody responseBody = (ResponseBody) response.body();
                if (responseBody != null) {
                    return responseBody.string();
                }
            } else {
                ResponseBody responseBodyErrorBody = response.errorBody();
                if (responseBodyErrorBody != null) {
                    return responseBodyErrorBody.string();
                }
            }
            return null;
        } catch (Exception e10) {
            Log.e("UGRNHttpBridge", "GET request error: " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object makePostRequestWithApiClient(String str, ReadableMap readableMap, ReadableMap readableMap2, Continuation<? super String> continuation) {
        C16431 c16431;
        if (continuation instanceof C16431) {
            c16431 = (C16431) continuation;
            int i3 = c16431.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c16431.label = i3 - Integer.MIN_VALUE;
            } else {
                c16431 = new C16431(continuation);
            }
        } else {
            c16431 = new C16431(continuation);
        }
        Object objC0 = c16431.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c16431.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objC0);
                String string = com.th3rdwave.safeareacontext.g.W(readableMap).toString();
                kotlin.jvm.internal.h.f(string, "toString(...)");
                RequestBody requestBodyCreate = RequestBody.INSTANCE.create(string, MediaType.INSTANCE.get("application/json; charset=utf-8"));
                Map<String, String> mapZ = com.th3rdwave.safeareacontext.g.Z(readableMap2);
                if (mapZ == null) {
                    mapZ = E.J();
                }
                com.ugreen.net.c cVar = com.ugreen.net.a.f29379b;
                if (cVar == null) {
                    kotlin.jvm.internal.h.n("apiService");
                    throw null;
                }
                c16431.label = 1;
                objC0 = cVar.c0(str, requestBodyCreate, mapZ, c16431);
                if (objC0 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objC0);
            }
            Response response = (Response) objC0;
            if (response.isSuccessful()) {
                ResponseBody responseBody = (ResponseBody) response.body();
                if (responseBody != null) {
                    return responseBody.string();
                }
            } else {
                ResponseBody responseBodyErrorBody = response.errorBody();
                if (responseBodyErrorBody != null) {
                    return responseBodyErrorBody.string();
                }
            }
            return null;
        } catch (Exception e10) {
            Log.e("UGRNHttpBridge", "POST request error: " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object makePutRequestWithApiClient(String str, ReadableMap readableMap, ReadableMap readableMap2, Continuation<? super String> continuation) {
        C16441 c16441;
        if (continuation instanceof C16441) {
            c16441 = (C16441) continuation;
            int i3 = c16441.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c16441.label = i3 - Integer.MIN_VALUE;
            } else {
                c16441 = new C16441(continuation);
            }
        } else {
            c16441 = new C16441(continuation);
        }
        Object objJ = c16441.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c16441.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objJ);
                String string = com.th3rdwave.safeareacontext.g.W(readableMap).toString();
                kotlin.jvm.internal.h.f(string, "toString(...)");
                RequestBody requestBodyCreate = RequestBody.INSTANCE.create(string, MediaType.INSTANCE.get("application/json; charset=utf-8"));
                Map<String, String> mapZ = com.th3rdwave.safeareacontext.g.Z(readableMap2);
                if (mapZ == null) {
                    mapZ = E.J();
                }
                com.ugreen.net.c cVar = com.ugreen.net.a.f29379b;
                if (cVar == null) {
                    kotlin.jvm.internal.h.n("apiService");
                    throw null;
                }
                c16441.label = 1;
                objJ = cVar.J(str, requestBodyCreate, mapZ, c16441);
                if (objJ == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objJ);
            }
            Response response = (Response) objJ;
            if (response.isSuccessful()) {
                ResponseBody responseBody = (ResponseBody) response.body();
                if (responseBody != null) {
                    return responseBody.string();
                }
            } else {
                ResponseBody responseBodyErrorBody = response.errorBody();
                if (responseBodyErrorBody != null) {
                    return responseBodyErrorBody.string();
                }
            }
            return null;
        } catch (Exception e10) {
            Log.e("UGRNHttpBridge", "PUT request error: " + e10.getMessage());
            return null;
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNHttpBridge";
    }

    @ReactMethod
    public final void httpRequest(final String url, final String method, final ReadableMap params, final ReadableMap headers, final Promise promise) {
        kotlin.jvm.internal.h.g(url, "url");
        kotlin.jvm.internal.h.g(method, "method");
        kotlin.jvm.internal.h.g(promise, "promise");
        getExecutor().execute(new Runnable() { // from class: com.ugreen.rnmodule.communication.c
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                UGRNHttpBridge.httpRequest$lambda$1(url, params, headers, method, promise, this);
            }
        });
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
        this.isInitialized.set(false);
        Log.d("UGRNHttpBridge", "UGRNHttpBridge specific resources cleaned up");
    }
}
