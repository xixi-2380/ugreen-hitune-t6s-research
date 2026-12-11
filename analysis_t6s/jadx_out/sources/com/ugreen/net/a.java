package com.ugreen.net;

import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import okhttp3.Cache;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f29378a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f29379b = null;
    public static String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile ConcurrentHashMap f29380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static com.ugreen.manager.a f29381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static com.ugreen.manager.a f29382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static OkHttpClient f29383g;

    public static void a(OkHttpClient okHttpClient) throws IOException {
        Cache cache;
        ConnectionPool connectionPool;
        if (okHttpClient != null && (connectionPool = okHttpClient.connectionPool()) != null) {
            connectionPool.evictAll();
        }
        if (okHttpClient != null && (cache = okHttpClient.cache()) != null) {
            cache.close();
        }
        if (okHttpClient == f29383g) {
            f29383g = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(Function1 function1, ContinuationImpl continuationImpl) {
        ApiClient$runSafeApi$1 apiClient$runSafeApi$1;
        if (continuationImpl instanceof ApiClient$runSafeApi$1) {
            apiClient$runSafeApi$1 = (ApiClient$runSafeApi$1) continuationImpl;
            int i3 = apiClient$runSafeApi$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiClient$runSafeApi$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiClient$runSafeApi$1 = new ApiClient$runSafeApi$1(this, continuationImpl);
            }
        } else {
            apiClient$runSafeApi$1 = new ApiClient$runSafeApi$1(this, continuationImpl);
        }
        Object objInvoke = apiClient$runSafeApi$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiClient$runSafeApi$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objInvoke);
                apiClient$runSafeApi$1.label = 1;
                objInvoke = function1.invoke(apiClient$runSafeApi$1);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objInvoke);
            }
            Response response = (Response) objInvoke;
            if (response.isSuccessful()) {
                if (response.body() == null) {
                    return Result.m708constructorimpl(kotlin.f.a(new Exception("Response body is null")));
                }
                Object objBody = response.body();
                h.d(objBody);
                return ((BaseResponse) objBody).m487toResultd1pmJ48();
            }
            return Result.m708constructorimpl(kotlin.f.a(new Exception("HTTP " + response.code() + ": " + response.message())));
        } catch (Exception e10) {
            e10.printStackTrace();
            return Result.m708constructorimpl(kotlin.f.a(e10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Function1 function1, Continuation continuation) {
        ApiClient$safeApiCall$1 apiClient$safeApiCall$1;
        if (continuation instanceof ApiClient$safeApiCall$1) {
            apiClient$safeApiCall$1 = (ApiClient$safeApiCall$1) continuation;
            int i3 = apiClient$safeApiCall$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                apiClient$safeApiCall$1.label = i3 - Integer.MIN_VALUE;
            } else {
                apiClient$safeApiCall$1 = new ApiClient$safeApiCall$1(this, continuation);
            }
        } else {
            apiClient$safeApiCall$1 = new ApiClient$safeApiCall$1(this, continuation);
        }
        Object objInvoke = apiClient$safeApiCall$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiClient$safeApiCall$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objInvoke);
                apiClient$safeApiCall$1.label = 1;
                objInvoke = function1.invoke(apiClient$safeApiCall$1);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objInvoke);
            }
            Response response = (Response) objInvoke;
            if (!response.isSuccessful()) {
                return new HttpResult.Error(new Exception(String.valueOf(response.code())));
            }
            Object objBody = response.body();
            h.d(objBody);
            return new HttpResult.Success(objBody);
        } catch (Exception e10) {
            e10.printStackTrace();
            return new HttpResult.Error(e10);
        }
    }
}
