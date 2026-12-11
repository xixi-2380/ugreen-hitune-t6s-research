package com.startburst.sdk.common.okhttp;

import com.startburst.sdk.common.okhttp.builder.GetBuilder;
import com.startburst.sdk.common.okhttp.builder.HeadBuilder;
import com.startburst.sdk.common.okhttp.builder.OtherRequestBuilder;
import com.startburst.sdk.common.okhttp.builder.PostFileBuilder;
import com.startburst.sdk.common.okhttp.builder.PostFormBuilder;
import com.startburst.sdk.common.okhttp.builder.PostStringBuilder;
import com.startburst.sdk.common.okhttp.callback.Callback;
import com.startburst.sdk.common.okhttp.request.RequestCall;
import com.startburst.sdk.common.okhttp.utils.Platform;
import java.io.IOException;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class OkHttpUtils {
    public static final long DEFAULT_MILLISECONDS = 10000;
    private static volatile OkHttpUtils mInstance;
    private OkHttpClient mOkHttpClient;
    private Platform mPlatform;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class METHOD {
        public static final String DELETE = "DELETE";
        public static final String HEAD = "HEAD";
        public static final String PATCH = "PATCH";
        public static final String PUT = "PUT";
    }

    public OkHttpUtils(OkHttpClient okHttpClient) {
        this.mOkHttpClient = okHttpClient == null ? new OkHttpClient() : okHttpClient;
        this.mPlatform = Platform.get();
    }

    public static OtherRequestBuilder delete() {
        return new OtherRequestBuilder(METHOD.DELETE);
    }

    public static GetBuilder get() {
        return new GetBuilder();
    }

    public static OkHttpUtils getInstance() {
        return initClient(null);
    }

    public static HeadBuilder head() {
        return new HeadBuilder();
    }

    public static OkHttpUtils initClient(OkHttpClient okHttpClient) {
        if (mInstance == null) {
            synchronized (OkHttpUtils.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new OkHttpUtils(okHttpClient);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    public static OtherRequestBuilder patch() {
        return new OtherRequestBuilder(METHOD.PATCH);
    }

    public static PostFormBuilder post() {
        return new PostFormBuilder();
    }

    public static PostFileBuilder postFile() {
        return new PostFileBuilder();
    }

    public static PostStringBuilder postString() {
        return new PostStringBuilder();
    }

    public static OtherRequestBuilder put() {
        return new OtherRequestBuilder(METHOD.PUT);
    }

    public void cancelTag(Object obj) {
        for (Call call : this.mOkHttpClient.dispatcher().queuedCalls()) {
            if (obj.equals(call.request().tag())) {
                call.cancel();
            }
        }
        for (Call call2 : this.mOkHttpClient.dispatcher().runningCalls()) {
            if (obj.equals(call2.request().tag())) {
                call2.cancel();
            }
        }
    }

    public void execute(RequestCall requestCall, final Callback callback) {
        if (callback == null) {
            callback = Callback.CALLBACK_DEFAULT;
        }
        final int id2 = requestCall.getOkHttpRequest().getId();
        requestCall.getCall().enqueue(new okhttp3.Callback() { // from class: com.startburst.sdk.common.okhttp.OkHttpUtils.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                OkHttpUtils.this.sendFailResultCallback(call, iOException, callback, id2);
            }

            /* JADX WARN: Code duplicated, block: B:27:0x0080  */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
            
                if (r5 != 0) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:7:0x001c, code lost:
            
                if (r5 != 0) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
            
                r6.body().close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
            
                return;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [com.startburst.sdk.common.okhttp.OkHttpUtils] */
            /* JADX WARN: Type inference failed for: r5v0, types: [okhttp3.Call] */
            /* JADX WARN: Type inference failed for: r5v1, types: [okhttp3.Call] */
            /* JADX WARN: Type inference failed for: r5v10, types: [okhttp3.ResponseBody] */
            /* JADX WARN: Type inference failed for: r5v2, types: [okhttp3.ResponseBody] */
            /* JADX WARN: Type inference failed for: r5v3, types: [okhttp3.ResponseBody] */
            /* JADX WARN: Type inference failed for: r5v5 */
            /* JADX WARN: Type inference failed for: r5v7, types: [okhttp3.ResponseBody] */
            /* JADX WARN: Type inference failed for: r5v8, types: [okhttp3.ResponseBody] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x007e -> B:33:0x0087). Please report as a decompilation issue!!! */
            @Override // okhttp3.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResponse(okhttp3.Call r5, okhttp3.Response r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "request failed , reponse's code is : "
                    boolean r1 = r5.getCanceled()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    if (r1 == 0) goto L2a
                    com.startburst.sdk.common.okhttp.OkHttpUtils r0 = com.startburst.sdk.common.okhttp.OkHttpUtils.this     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    java.lang.String r2 = "Canceled!"
                    r1.<init>(r2)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    com.startburst.sdk.common.okhttp.callback.Callback r2 = r2     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    int r3 = r3     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    r0.sendFailResultCallback(r5, r1, r2, r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    okhttp3.ResponseBody r5 = r6.body()
                    if (r5 == 0) goto L87
                L1e:
                    okhttp3.ResponseBody r5 = r6.body()
                    r5.close()
                    return
                L26:
                    r5 = move-exception
                    goto L88
                L28:
                    r0 = move-exception
                    goto L71
                L2a:
                    com.startburst.sdk.common.okhttp.callback.Callback r1 = r2     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    int r2 = r3     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    boolean r1 = r1.validateReponse(r6, r2)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    if (r1 != 0) goto L59
                    com.startburst.sdk.common.okhttp.OkHttpUtils r1 = com.startburst.sdk.common.okhttp.OkHttpUtils.this     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    r3.<init>(r0)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    int r0 = r6.code()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    r3.append(r0)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    r2.<init>(r0)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    com.startburst.sdk.common.okhttp.callback.Callback r0 = r2     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    int r3 = r3     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    r1.sendFailResultCallback(r5, r2, r0, r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    okhttp3.ResponseBody r5 = r6.body()
                    if (r5 == 0) goto L87
                    goto L1e
                L59:
                    com.startburst.sdk.common.okhttp.callback.Callback r0 = r2     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    int r1 = r3     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    java.lang.Object r0 = r0.parseNetworkResponse(r6, r1)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    com.startburst.sdk.common.okhttp.OkHttpUtils r1 = com.startburst.sdk.common.okhttp.OkHttpUtils.this     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    com.startburst.sdk.common.okhttp.callback.Callback r2 = r2     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    int r3 = r3     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    r1.sendSuccessResultCallback(r0, r2, r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    okhttp3.ResponseBody r5 = r6.body()
                    if (r5 == 0) goto L87
                    goto L80
                L71:
                    com.startburst.sdk.common.okhttp.OkHttpUtils r1 = com.startburst.sdk.common.okhttp.OkHttpUtils.this     // Catch: java.lang.Throwable -> L26
                    com.startburst.sdk.common.okhttp.callback.Callback r2 = r2     // Catch: java.lang.Throwable -> L26
                    int r3 = r3     // Catch: java.lang.Throwable -> L26
                    r1.sendFailResultCallback(r5, r0, r2, r3)     // Catch: java.lang.Throwable -> L26
                    okhttp3.ResponseBody r5 = r6.body()
                    if (r5 == 0) goto L87
                L80:
                    okhttp3.ResponseBody r5 = r6.body()
                    r5.close()
                L87:
                    return
                L88:
                    okhttp3.ResponseBody r0 = r6.body()
                    if (r0 == 0) goto L95
                    okhttp3.ResponseBody r6 = r6.body()
                    r6.close()
                L95:
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.startburst.sdk.common.okhttp.OkHttpUtils.AnonymousClass1.onResponse(okhttp3.Call, okhttp3.Response):void");
            }
        });
    }

    public Executor getDelivery() {
        return this.mPlatform.defaultCallbackExecutor();
    }

    public OkHttpClient getOkHttpClient() {
        return this.mOkHttpClient;
    }

    public void sendFailResultCallback(final Call call, final Exception exc, final Callback callback, final int i3) {
        if (callback == null) {
            return;
        }
        this.mPlatform.execute(new Runnable() { // from class: com.startburst.sdk.common.okhttp.OkHttpUtils.2
            @Override // java.lang.Runnable
            public void run() {
                callback.onError(call, exc, i3);
                callback.onAfter(i3);
            }
        });
    }

    public void sendSuccessResultCallback(final Object obj, final Callback callback, final int i3) {
        if (callback == null) {
            return;
        }
        this.mPlatform.execute(new Runnable() { // from class: com.startburst.sdk.common.okhttp.OkHttpUtils.3
            @Override // java.lang.Runnable
            public void run() {
                callback.onResponse(obj, i3);
                callback.onAfter(i3);
            }
        });
    }
}
