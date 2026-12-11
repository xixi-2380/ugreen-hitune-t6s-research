package com.startburst.sdk.core.feed.aigc;

import J.c;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback;
import com.google.gson.Gson;
import com.startburst.sdk.StartBurstSdk;
import com.startburst.sdk.api.ITextToImageCallback;
import com.startburst.sdk.api.ITextToImageManager;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.startburst.sdk.common.okhttp.callback.Callback;
import com.startburst.sdk.common.okhttp.request.RequestCall;
import com.startburst.sdk.core.feed.model.AigcCreateResponse;
import com.startburst.sdk.core.feed.model.AigcQueryResponse;
import com.startburst.sdk.core.network.NetworkConstants;
import com.startburst.sdk.resp.AuthInfoRes;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.Response;
import org.json.JSONObject;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class TextToImageManager implements ITextToImageManager {
    public static final int AIGC_ERROR_CANCELED = 9004;
    public static final int AIGC_ERROR_INVALID_PARAM = 9001;
    public static final int AIGC_ERROR_INVALID_TEXT = -1;
    public static final int AIGC_ERROR_QUERY_FAILED = 9002;
    public static final int AIGC_ERROR_QUERY_TIMEOUT = 9003;
    public static final int AIGC_ERROR_QUOTA_EXCEEDED = 4001;
    public static final int AIGC_ERROR_UNAUTHORIZED = 401;
    public static final int AIGC_ERROR_UNKNOWN = 9000;
    private static final int AIGC_MAX_POLLING_RETRY = 120;
    private static final long AIGC_POLLING_INTERVAL = 1000;
    private static TextToImageManager instance;
    private final Context mContext;
    private final String TAG = "TextToImageManager";
    private final Gson mGson = new Gson();
    private final ThreadPoolExecutor mExecutor = new ThreadPoolExecutor(2, 4, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    private final ConcurrentHashMap<String, RequestCall> mTaskCallMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Runnable> mPollingTaskMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, ITextToImageCallback> mTaskCallbackMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Integer> mPollCountMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Boolean> mIsCanceledMap = new ConcurrentHashMap<>();

    private TextToImageManager(Context context) {
        this.mContext = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTaskResource(String str) {
        this.mTaskCallMap.remove(str);
        this.mPollingTaskMap.remove(str);
        this.mTaskCallbackMap.remove(str);
        this.mPollCountMap.remove(str);
        this.mIsCanceledMap.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createAigcTask, reason: merged with bridge method [inline-methods] */
    public void lambda$startTextToImage$0(final String str, final int i3, final int i10, final int i11, final ITextToImageCallback iTextToImageCallback) {
        if (iTextToImageCallback == null) {
            p169n2.a.b("TextToImageManager", "createAigcTask: 回调为空");
        } else {
            c.c(this.mContext, new IAuthInfoGetCallback() { // from class: com.startburst.sdk.core.feed.aigc.TextToImageManager.1
                @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
                public void onAuthInfoLoad(final AuthInfoRes authInfoRes) {
                    if (authInfoRes == null) {
                        p169n2.a.b("TextToImageManager", "createAigcTask: 鉴权信息为空");
                        ITextToImageCallback iTextToImageCallback2 = iTextToImageCallback;
                        if (iTextToImageCallback2 != null) {
                            iTextToImageCallback2.onError("", 401, "鉴权失败：未获取到有效鉴权信息");
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("scene", "voice_to_picture");
                        jSONObject.put("prompt", str);
                        jSONObject.put("count", i3);
                        jSONObject.put("userId", "myUserId");
                        jSONObject.put("width", i10);
                        jSONObject.put("height", i11);
                        RequestCall requestCallBuild = OkHttpUtils.postString().url(NetworkConstants.FEED_AIGC_GEN_ASYNC_URL).addCommonHeaders(authInfoRes).addPpeHeadersIfNeeded().mediaType(MediaType.parse("application/json; charset=utf-8")).content(jSONObject.toString()).build();
                        final String str2 = "TEMP_" + System.currentTimeMillis();
                        TextToImageManager.this.mTaskCallMap.put(str2, requestCallBuild);
                        TextToImageManager.this.mTaskCallbackMap.put(str2, iTextToImageCallback);
                        requestCallBuild.execute(new Callback() { // from class: com.startburst.sdk.core.feed.aigc.TextToImageManager.1.1
                            @Override // com.startburst.sdk.common.okhttp.callback.Callback
                            public void onError(Call call, Exception exc, int i12) {
                                TextToImageManager.this.mTaskCallMap.remove(str2);
                                TextToImageManager.this.mTaskCallbackMap.remove(str2);
                                p169n2.a.b("TextToImageManager", "createAigcTask: 网络异常");
                                ITextToImageCallback iTextToImageCallback3 = iTextToImageCallback;
                                if (iTextToImageCallback3 != null) {
                                    iTextToImageCallback3.onError("", TextToImageManager.AIGC_ERROR_UNKNOWN, "网络异常：" + exc.getMessage());
                                }
                            }

                            @Override // com.startburst.sdk.common.okhttp.callback.Callback
                            public Object parseNetworkResponse(Response response, int i12) throws IOException {
                                TextToImageManager.this.mTaskCallMap.remove(str2);
                                TextToImageManager.this.mTaskCallbackMap.remove(str2);
                                if (!response.getIsSuccessful() || response.body() == null) {
                                    int iCode = response.code();
                                    String str3 = "HTTP失败，状态码：" + iCode;
                                    com.ugreen.unisdk.h6magic.custom.ota.a.c("createAigcTask: ", str3, "TextToImageManager");
                                    ITextToImageCallback iTextToImageCallback3 = iTextToImageCallback;
                                    if (iTextToImageCallback3 != null) {
                                        iTextToImageCallback3.onError("", iCode, str3);
                                    }
                                    if (iCode == 401) {
                                        Context unused = TextToImageManager.this.mContext;
                                        c.d(authInfoRes);
                                    }
                                } else {
                                    AigcCreateResponse aigcCreateResponse = (AigcCreateResponse) TextToImageManager.this.mGson.fromJson(response.body().string(), AigcCreateResponse.class);
                                    if (aigcCreateResponse == null) {
                                        p169n2.a.b("TextToImageManager", "createAigcTask: 解析响应为空");
                                        ITextToImageCallback iTextToImageCallback4 = iTextToImageCallback;
                                        if (iTextToImageCallback4 != null) {
                                            iTextToImageCallback4.onError("", TextToImageManager.AIGC_ERROR_QUERY_FAILED, "响应解析失败");
                                        }
                                        return null;
                                    }
                                    String taskId = aigcCreateResponse.getTaskId();
                                    if (!aigcCreateResponse.isSuccess() || TextUtils.isEmpty(taskId)) {
                                        p169n2.a.b("TextToImageManager", "createAigcTask: 任务创建失败");
                                        ITextToImageCallback iTextToImageCallback5 = iTextToImageCallback;
                                        if (iTextToImageCallback5 != null) {
                                            iTextToImageCallback5.onError(taskId, TextToImageManager.AIGC_ERROR_QUERY_FAILED, "任务创建失败：" + aigcCreateResponse.getMsg());
                                        }
                                    } else {
                                        com.ugreen.unisdk.h6magic.custom.ota.a.c("createAigcTask: 任务创建成功，taskId=", taskId, "TextToImageManager");
                                        TextToImageManager.this.mTaskCallbackMap.put(taskId, iTextToImageCallback);
                                        ITextToImageCallback iTextToImageCallback6 = iTextToImageCallback;
                                        if (iTextToImageCallback6 != null) {
                                            iTextToImageCallback6.onCreated(taskId);
                                        }
                                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                        TextToImageManager.this.startPolling(taskId, iTextToImageCallback);
                                    }
                                }
                                return null;
                            }

                            @Override // com.startburst.sdk.common.okhttp.callback.Callback
                            public void onResponse(Object obj, int i12) {
                            }
                        });
                    } catch (Exception e10) {
                        p169n2.a.b("TextToImageManager", "createAigcTask: 构建请求体失败");
                        ITextToImageCallback iTextToImageCallback3 = iTextToImageCallback;
                        if (iTextToImageCallback3 != null) {
                            iTextToImageCallback3.onError("", 9001, "请求体构建失败：" + e10.getMessage());
                        }
                    }
                }

                @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
                public void onLoadFailed() {
                    p169n2.a.b("TextToImageManager", "createAigcTask: 拉取鉴权失败");
                    ITextToImageCallback iTextToImageCallback2 = iTextToImageCallback;
                    if (iTextToImageCallback2 != null) {
                        iTextToImageCallback2.onError("", 401, "鉴权失败：无法拉取鉴权信息");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doPolling, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$startPolling$2(final String str, final ITextToImageCallback iTextToImageCallback) {
        p169n2.a.b("TextToImageManager", "doPolling: 轮询开始，taskId=" + str);
        p169n2.a.b("TextToImageManager", "doPolling: 轮询开始，mIsCanceledMap=" + this.mIsCanceledMap);
        if (this.mIsCanceledMap.getOrDefault(str, Boolean.FALSE).booleanValue()) {
            com.ugreen.unisdk.h6magic.custom.ota.a.c("doPolling: 任务已取消，终止轮询，taskId=", str, "TextToImageManager");
            if (iTextToImageCallback != null) {
                iTextToImageCallback.onError(str, AIGC_ERROR_CANCELED, "任务已取消");
            }
            clearTaskResource(str);
            return;
        }
        int iIntValue = this.mPollCountMap.getOrDefault(str, 0).intValue();
        if (iIntValue >= 120) {
            com.ugreen.unisdk.h6magic.custom.ota.a.c("doPolling: 轮询超时，taskId=", str, "TextToImageManager");
            if (iTextToImageCallback != null) {
                iTextToImageCallback.onError(str, AIGC_ERROR_QUERY_TIMEOUT, "轮询超时（120秒）");
            }
            clearTaskResource(str);
            return;
        }
        int i3 = iIntValue + 1;
        this.mPollCountMap.put(str, Integer.valueOf(i3));
        if (iTextToImageCallback != null) {
            iTextToImageCallback.onProcessing(str, i3);
        }
        c.c(this.mContext, new IAuthInfoGetCallback() { // from class: com.startburst.sdk.core.feed.aigc.TextToImageManager.3
            @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
            public void onAuthInfoLoad(final AuthInfoRes authInfoRes) {
                if (authInfoRes == null) {
                    p169n2.a.b("TextToImageManager", "doPolling: 鉴权信息为空");
                    TextToImageManager.this.scheduleNextPolling(str, iTextToImageCallback);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("taskId", str);
                    jSONObject.put("userId", "myUserId");
                    RequestCall requestCallBuild = OkHttpUtils.postString().url(NetworkConstants.FEED_AIGC_GEN_ASYNC_QUERY_URL).addCommonHeaders(authInfoRes).addPpeHeadersIfNeeded().mediaType(MediaType.parse("application/json; charset=utf-8")).content(jSONObject.toString()).build();
                    TextToImageManager.this.mTaskCallMap.put(str, requestCallBuild);
                    requestCallBuild.execute(new Callback() { // from class: com.startburst.sdk.core.feed.aigc.TextToImageManager.3.1
                        @Override // com.startburst.sdk.common.okhttp.callback.Callback
                        public void onError(Call call, Exception exc, int i10) {
                            TextToImageManager.this.mTaskCallMap.remove(str);
                            p169n2.a.b("TextToImageManager", "doPolling: 网络异常");
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            TextToImageManager.this.scheduleNextPolling(str, iTextToImageCallback);
                        }

                        @Override // com.startburst.sdk.common.okhttp.callback.Callback
                        public Object parseNetworkResponse(Response response, int i10) throws IOException {
                            TextToImageManager.this.mTaskCallMap.remove(str);
                            if (!response.getIsSuccessful() || response.body() == null) {
                                p169n2.a.b("TextToImageManager", "doPolling: HTTP失败，状态码=" + response.code());
                                if (response.code() == 401) {
                                    Context unused = TextToImageManager.this.mContext;
                                    c.d(authInfoRes);
                                }
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                TextToImageManager.this.scheduleNextPolling(str, iTextToImageCallback);
                            } else {
                                AigcQueryResponse aigcQueryResponse = (AigcQueryResponse) TextToImageManager.this.mGson.fromJson(response.body().string(), AigcQueryResponse.class);
                                if (aigcQueryResponse == null) {
                                    p169n2.a.b("TextToImageManager", "doPolling: 解析响应为空");
                                    AnonymousClass3 anonymousClass4 = AnonymousClass3.this;
                                    TextToImageManager.this.scheduleNextPolling(str, iTextToImageCallback);
                                    return null;
                                }
                                if (((Boolean) TextToImageManager.this.mIsCanceledMap.getOrDefault(str, Boolean.FALSE)).booleanValue()) {
                                    AnonymousClass3 anonymousClass5 = AnonymousClass3.this;
                                    ITextToImageCallback iTextToImageCallback2 = iTextToImageCallback;
                                    if (iTextToImageCallback2 != null) {
                                        iTextToImageCallback2.onError(str, TextToImageManager.AIGC_ERROR_CANCELED, "任务已取消");
                                    }
                                    AnonymousClass3 anonymousClass6 = AnonymousClass3.this;
                                    TextToImageManager.this.clearTaskResource(str);
                                    return null;
                                }
                                if (aigcQueryResponse.isSuccess() && aigcQueryResponse.getImageList() != null && !aigcQueryResponse.getImageList().isEmpty()) {
                                    p078fc.b.g(str, "TextToImageManager", new StringBuilder("doPolling: 生图成功，taskId="));
                                    AnonymousClass3 anonymousClass7 = AnonymousClass3.this;
                                    ITextToImageCallback iTextToImageCallback3 = iTextToImageCallback;
                                    if (iTextToImageCallback3 != null) {
                                        iTextToImageCallback3.onSuccess(str, aigcQueryResponse.getImageList());
                                    }
                                } else if (aigcQueryResponse.isProcessing()) {
                                    p078fc.b.g(str, "TextToImageManager", new StringBuilder("doPolling: 任务处理中，taskId="));
                                    AnonymousClass3 anonymousClass8 = AnonymousClass3.this;
                                    TextToImageManager.this.scheduleNextPolling(str, iTextToImageCallback);
                                } else {
                                    p078fc.b.g(str, "TextToImageManager", new StringBuilder("doPolling: 生图失败，taskId="));
                                    AnonymousClass3 anonymousClass9 = AnonymousClass3.this;
                                    ITextToImageCallback iTextToImageCallback4 = iTextToImageCallback;
                                    if (iTextToImageCallback4 != null) {
                                        iTextToImageCallback4.onError(str, TextToImageManager.AIGC_ERROR_QUERY_FAILED, "生图失败：" + aigcQueryResponse.getStatusDesc());
                                    }
                                }
                                AnonymousClass3 anonymousClass10 = AnonymousClass3.this;
                                TextToImageManager.this.clearTaskResource(str);
                            }
                            return null;
                        }

                        @Override // com.startburst.sdk.common.okhttp.callback.Callback
                        public void onResponse(Object obj, int i10) {
                        }
                    });
                } catch (Exception unused) {
                    p169n2.a.b("TextToImageManager", "doPolling: 构建请求体失败");
                    TextToImageManager.this.scheduleNextPolling(str, iTextToImageCallback);
                }
            }

            @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
            public void onLoadFailed() {
                p169n2.a.b("TextToImageManager", "doPolling: 拉取鉴权失败");
                TextToImageManager.this.scheduleNextPolling(str, iTextToImageCallback);
            }
        });
    }

    public static TextToImageManager getInstance() {
        if (instance == null) {
            instance = new TextToImageManager(StartBurstSdk.getInstance().getContext());
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleNextPolling$4(String str, ITextToImageCallback iTextToImageCallback) {
        if (this.mIsCanceledMap.getOrDefault(str, Boolean.FALSE).booleanValue()) {
            return;
        }
        a aVar = new a(this, str, iTextToImageCallback, 3);
        this.mPollingTaskMap.put(str, aVar);
        this.mExecutor.execute(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: queryAigcTask, reason: merged with bridge method [inline-methods] */
    public void lambda$queryByTaskId$1(final String str, final ITextToImageCallback iTextToImageCallback) {
        if (TextUtils.isEmpty(str)) {
            p169n2.a.b("TextToImageManager", "queryAigcTask: 任务ID为空");
            if (iTextToImageCallback != null) {
                iTextToImageCallback.onError(str, 9001, "任务ID不能为空");
                return;
            }
            return;
        }
        if (iTextToImageCallback == null) {
            p169n2.a.b("TextToImageManager", "queryAigcTask: 回调为空");
        } else {
            c.c(this.mContext, new IAuthInfoGetCallback() { // from class: com.startburst.sdk.core.feed.aigc.TextToImageManager.2
                @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
                public void onAuthInfoLoad(final AuthInfoRes authInfoRes) {
                    if (authInfoRes == null) {
                        p078fc.b.g(str, "TextToImageManager", new StringBuilder("queryAigcTask: 鉴权信息为空，taskId="));
                        ITextToImageCallback iTextToImageCallback2 = iTextToImageCallback;
                        if (iTextToImageCallback2 != null) {
                            iTextToImageCallback2.onError(str, 401, "鉴权失败：未获取到有效鉴权信息");
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("taskId", str);
                        jSONObject.put("userId", "myUserId");
                        OkHttpUtils.postString().url(NetworkConstants.FEED_AIGC_GEN_ASYNC_QUERY_URL).addCommonHeaders(authInfoRes).addPpeHeadersIfNeeded().mediaType(MediaType.parse("application/json; charset=utf-8")).content(jSONObject.toString()).build().execute(new Callback() { // from class: com.startburst.sdk.core.feed.aigc.TextToImageManager.2.1
                            @Override // com.startburst.sdk.common.okhttp.callback.Callback
                            public void onError(Call call, Exception exc, int i3) {
                                String str2 = "网络异常：" + exc.getMessage();
                                p078fc.b.g(str, "TextToImageManager", D0.c.s("queryAigcTask: ", str2, ", taskId="));
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                ITextToImageCallback iTextToImageCallback3 = iTextToImageCallback;
                                if (iTextToImageCallback3 != null) {
                                    iTextToImageCallback3.onError(str, TextToImageManager.AIGC_ERROR_UNKNOWN, str2);
                                }
                            }

                            /* JADX WARN: Code duplicated, block: B:38:0x0144 A[PHI: r1 r2 r7 r8
  0x0144: PHI (r1v6 com.startburst.sdk.core.feed.aigc.TextToImageManager$2) = 
  (r1v2 com.startburst.sdk.core.feed.aigc.TextToImageManager$2)
  (r1v8 com.startburst.sdk.core.feed.aigc.TextToImageManager$2)
 binds: [B:37:0x0142, B:31:0x0112] A[DONT_GENERATE, DONT_INLINE]
  0x0144: PHI (r2v3 com.startburst.sdk.api.ITextToImageCallback) = (r2v2 com.startburst.sdk.api.ITextToImageCallback), (r2v10 com.startburst.sdk.api.ITextToImageCallback) binds: [B:37:0x0142, B:31:0x0112] A[DONT_GENERATE, DONT_INLINE]
  0x0144: PHI (r7v2 int) = (r7v1 int), (r7v7 int) binds: [B:37:0x0142, B:31:0x0112] A[DONT_GENERATE, DONT_INLINE]
  0x0144: PHI (r8v4 java.lang.String) = (r8v3 java.lang.String), (r8v16 java.lang.String) binds: [B:37:0x0142, B:31:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
                            @Override // com.startburst.sdk.common.okhttp.callback.Callback
                            public Object parseNetworkResponse(Response response, int i3) throws IOException {
                                int iCode;
                                String strB;
                                AnonymousClass2 anonymousClass2;
                                ITextToImageCallback iTextToImageCallback3;
                                if (!response.getIsSuccessful() || response.body() == null) {
                                    iCode = response.code();
                                    strB = B.b(iCode, "HTTP请求失败，状态码：");
                                    p078fc.b.g(str, "TextToImageManager", D0.c.s("queryAigcTask: ", strB, ", taskId="));
                                    if (iCode == 401) {
                                        Context unused = TextToImageManager.this.mContext;
                                        c.d(authInfoRes);
                                    }
                                    anonymousClass2 = AnonymousClass2.this;
                                    iTextToImageCallback3 = iTextToImageCallback;
                                    if (iTextToImageCallback3 != null) {
                                        iTextToImageCallback3.onError(str, iCode, strB);
                                    }
                                } else {
                                    String strString = response.body().string();
                                    p169n2.a.b("TextToImageManager", "queryAigcTask: 响应数据，taskId=" + str + ", json=" + strString);
                                    AigcQueryResponse aigcQueryResponse = (AigcQueryResponse) TextToImageManager.this.mGson.fromJson(strString, AigcQueryResponse.class);
                                    if (aigcQueryResponse == null) {
                                        p078fc.b.g(str, "TextToImageManager", new StringBuilder("queryAigcTask: 响应解析为空，taskId="));
                                        AnonymousClass2 anonymousClass3 = AnonymousClass2.this;
                                        ITextToImageCallback iTextToImageCallback4 = iTextToImageCallback;
                                        if (iTextToImageCallback4 != null) {
                                            iTextToImageCallback4.onError(str, TextToImageManager.AIGC_ERROR_QUERY_FAILED, "响应解析失败");
                                        }
                                        return null;
                                    }
                                    if (aigcQueryResponse.isProcessing()) {
                                        p169n2.a.b("TextToImageManager", "queryAigcTask: 任务处理中，taskId=" + str + ", status=" + aigcQueryResponse.getStatusDesc());
                                        AnonymousClass2 anonymousClass4 = AnonymousClass2.this;
                                        ITextToImageCallback iTextToImageCallback5 = iTextToImageCallback;
                                        if (iTextToImageCallback5 != null) {
                                            iTextToImageCallback5.onProcessing(str, 1);
                                        }
                                    } else if (!aigcQueryResponse.isSuccess() || aigcQueryResponse.getImageList() == null || aigcQueryResponse.getImageList().isEmpty()) {
                                        strB = TextUtils.isEmpty(aigcQueryResponse.getStatusDesc()) ? "任务查询失败" : aigcQueryResponse.getStatusDesc();
                                        iCode = aigcQueryResponse.getStatusCode();
                                        StringBuilder sb2 = new StringBuilder("queryAigcTask: 任务失败，taskId=");
                                        D0.c.v(iCode, str, ", code=", ", msg=", sb2);
                                        p078fc.b.g(strB, "TextToImageManager", sb2);
                                        anonymousClass2 = AnonymousClass2.this;
                                        iTextToImageCallback3 = iTextToImageCallback;
                                        if (iTextToImageCallback3 != null) {
                                            iTextToImageCallback3.onError(str, iCode, strB);
                                        }
                                    } else {
                                        p169n2.a.b("TextToImageManager", "queryAigcTask: 任务成功，taskId=" + str + ", 图片数量=" + aigcQueryResponse.getImageList().size());
                                        AnonymousClass2 anonymousClass5 = AnonymousClass2.this;
                                        ITextToImageCallback iTextToImageCallback6 = iTextToImageCallback;
                                        if (iTextToImageCallback6 != null) {
                                            iTextToImageCallback6.onSuccess(str, aigcQueryResponse.getImageList());
                                        }
                                    }
                                }
                                return null;
                            }

                            @Override // com.startburst.sdk.common.okhttp.callback.Callback
                            public void onResponse(Object obj, int i3) {
                            }
                        });
                    } catch (Exception e10) {
                        p078fc.b.g(str, "TextToImageManager", new StringBuilder("queryAigcTask: 构建请求体失败，taskId="));
                        ITextToImageCallback iTextToImageCallback3 = iTextToImageCallback;
                        if (iTextToImageCallback3 != null) {
                            iTextToImageCallback3.onError(str, 9001, "请求体构建失败：" + e10.getMessage());
                        }
                    }
                }

                @Override // com.doubaosdk.doubaoagentsdk.callback.IAuthInfoGetCallback
                public void onLoadFailed() {
                    p078fc.b.g(str, "TextToImageManager", new StringBuilder("queryAigcTask: 拉取鉴权失败，taskId="));
                    ITextToImageCallback iTextToImageCallback2 = iTextToImageCallback;
                    if (iTextToImageCallback2 != null) {
                        iTextToImageCallback2.onError(str, 401, "鉴权失败：无法拉取鉴权信息");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleNextPolling(String str, ITextToImageCallback iTextToImageCallback) {
        if (iTextToImageCallback == null) {
            p169n2.a.b("TextToImageManager", "scheduleNextPolling: 回调为空");
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new a(this, str, iTextToImageCallback, 0), 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPolling(String str, ITextToImageCallback iTextToImageCallback) {
        this.mPollCountMap.put(str, 0);
        a aVar = new a(this, str, iTextToImageCallback, 1);
        this.mPollingTaskMap.put(str, aVar);
        this.mExecutor.execute(aVar);
    }

    @Override // com.startburst.sdk.api.ITextToImageManager
    public void cancelTextToImage(String str) {
        if (TextUtils.isEmpty(str)) {
            p169n2.a.b("TextToImageManager", "cancelTextToImage: taskId为空");
            return;
        }
        this.mIsCanceledMap.put(str, Boolean.TRUE);
        p169n2.a.b("TextToImageManager", "cancelTextToImage: 取消任务，taskId=" + str);
        p169n2.a.b("TextToImageManager", "cancelTextToImage: 取消任务，mIsCanceledMap=" + this.mIsCanceledMap);
        if (this.mIsCanceledMap.getOrDefault(str, Boolean.FALSE).booleanValue()) {
            com.ugreen.unisdk.h6magic.custom.ota.a.c("cancelTextToImage: 任务已取消，taskId=", str, "TextToImageManager");
            return;
        }
        try {
            try {
                RequestCall requestCall = this.mTaskCallMap.get(str);
                if (requestCall != null && requestCall.getCall() != null && !requestCall.getCall().getCanceled()) {
                    requestCall.cancel();
                    p169n2.a.b("TextToImageManager", "cancelTextToImage: 取消HTTP请求，taskId=" + str);
                }
                Runnable runnable = this.mPollingTaskMap.get(str);
                if (runnable != null) {
                    p169n2.a.b("TextToImageManager", "cancelTextToImage: 移除轮询任务，result=" + this.mExecutor.remove(runnable) + ", taskId=" + str);
                }
                clearTaskResource(str);
                ITextToImageCallback iTextToImageCallback = this.mTaskCallbackMap.get(str);
                if (iTextToImageCallback != null) {
                    iTextToImageCallback.onCanceled(str, true);
                }
            } catch (Exception e10) {
                p169n2.a.b("TextToImageManager", "cancelTextToImage: 异常，taskId=" + str + ", e=" + e10.getMessage());
                clearTaskResource(str);
                ITextToImageCallback iTextToImageCallback2 = this.mTaskCallbackMap.get(str);
                if (iTextToImageCallback2 != null) {
                    iTextToImageCallback2.onCanceled(str, false);
                }
            }
        } catch (Throwable th) {
            clearTaskResource(str);
            ITextToImageCallback iTextToImageCallback3 = this.mTaskCallbackMap.get(str);
            if (iTextToImageCallback3 != null) {
                iTextToImageCallback3.onCanceled(str, true);
            }
            throw th;
        }
    }

    @Override // com.startburst.sdk.api.ITextToImageManager
    public void queryByTaskId(String str, ITextToImageCallback iTextToImageCallback) {
        if (!TextUtils.isEmpty(str) && iTextToImageCallback != null) {
            this.mExecutor.execute(new a(this, str, iTextToImageCallback, 2));
        } else {
            p169n2.a.b("TextToImageManager", "queryByTaskId: 入参无效");
            iTextToImageCallback.onError("", 9001, "入参无效，请检查任务ID");
        }
    }

    public void release() {
        if (this.mExecutor.isShutdown()) {
            return;
        }
        this.mExecutor.shutdown();
        p169n2.a.b("TextToImageManager", "TextToImageManager: 释放线程池");
    }

    @Override // com.startburst.sdk.api.ITextToImageManager
    public void startTextToImage(final String str, final int i3, final int i10, final int i11, final ITextToImageCallback iTextToImageCallback) {
        if (!TextUtils.isEmpty(str) && i3 > 0 && i10 > 0 && i11 > 0 && iTextToImageCallback != null) {
            this.mExecutor.execute(new Runnable() { // from class: com.startburst.sdk.core.feed.aigc.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26044a.lambda$startTextToImage$0(str, i3, i10, i11, iTextToImageCallback);
                }
            });
        } else {
            p169n2.a.b("TextToImageManager", "startTextToImage: 入参无效");
            iTextToImageCallback.onError("", 9001, "入参无效，请检查提示词、图片数量及尺寸");
        }
    }
}
