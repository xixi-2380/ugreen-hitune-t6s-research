package com.ugreen.webview.refactor;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.Gson;
import com.ugreen.common.model.ToWebBean;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.OtaInfo;
import com.ugreen.webview.ArgBean;
import com.ugreen.webview.WebRepository;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.x;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017JI\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"J)\u0010#\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b#\u0010\u0017J-\u0010+\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00101R,\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00102R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:¨\u0006="}, d2 = {"Lcom/ugreen/webview/refactor/OtaUpdateController;", "", "Landroid/app/Activity;", "activity", "Lkotlinx/coroutines/B;", "scope", "Lcom/ugreen/webview/WebRepository;", "repository", "Lkotlin/Function1;", "", "Lkotlin/m;", "otaStateCallback", "Lcom/ugreen/webview/refactor/WebLogService;", "log", "Lkotlin/Function3;", "", "onEarphoneStart", "<init>", "(Landroid/app/Activity;Lkotlinx/coroutines/B;Lcom/ugreen/webview/WebRepository;Lkotlin/jvm/functions/Function1;Lcom/ugreen/webview/refactor/WebLogService;Ldc/o;)V", "Lcom/ugreen/webview/ArgBean;", "arg", "postToWeb", "getOtaInfo", "(Lcom/ugreen/webview/ArgBean;Lkotlin/jvm/functions/Function1;)V", "url", "Ljava/io/File;", "output", "notifyType", "onSuccess", "Lkotlin/Function0;", "onFail", "downloadEar", "(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ldc/a;)V", "startCaseDownloadAndOta", "(Ljava/lang/String;Lcom/ugreen/webview/ArgBean;)V", "dispatchEarphone", "Landroid/content/Context;", "ctx", "name", "", "versionCode", "", "fileSize", "generateOtaFile", "(Landroid/content/Context;Ljava/lang/String;IJ)Ljava/io/File;", "Landroid/app/Activity;", "Lkotlinx/coroutines/B;", "Lcom/ugreen/webview/WebRepository;", "Lkotlin/jvm/functions/Function1;", "Lcom/ugreen/webview/refactor/WebLogService;", "Ldc/o;", "Lcom/ugreen/net/f;", "downloader$delegate", "Lkotlin/Lazy;", "getDownloader", "()Lcom/ugreen/net/f;", "downloader", "otaPath", "Ljava/lang/String;", "otaMd5", "caseotaUrl", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OtaUpdateController {
    private final Activity activity;
    private String caseotaUrl;

    /* JADX INFO: renamed from: downloader$delegate, reason: from kotlin metadata */
    private final Lazy downloader;
    private final WebLogService log;
    private final p051dc.o onEarphoneStart;
    private String otaMd5;
    private String otaPath;
    private final Function1 otaStateCallback;
    private final WebRepository repository;
    private final B scope;

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.OtaUpdateController$downloadEar$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.OtaUpdateController$downloadEar$1", f = "OtaUpdateController.kt", l = {124}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $notifyType;
        final /* synthetic */ p051dc.a $onFail;
        final /* synthetic */ Function1 $onSuccess;
        final /* synthetic */ File $output;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, File file, String str2, Function1 function1, p051dc.a aVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$output = file;
            this.$notifyType = str2;
            this.$onSuccess = function1;
            this.$onFail = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m invokeSuspend$lambda$0(String str, int i3) {
            we.d.b().e(new com.ugreen.common.c("POST_INFO_TO_WEB", E.P(new Pair("json", new Gson().toJson(new ToWebBean(str, E.N(new Pair("downloadProgress", Integer.valueOf(i3))))))), 4));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return OtaUpdateController.this.new AnonymousClass1(this.$url, this.$output, this.$notifyType, this.$onSuccess, this.$onFail, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                OtaUpdateController.this.otaStateCallback.invoke(Boolean.TRUE);
                com.ugreen.net.f downloader = OtaUpdateController.this.getDownloader();
                String str = this.$url;
                File file = this.$output;
                l lVar = new l(this.$notifyType, 0);
                this.label = 1;
                objA = downloader.a(str, file, lVar, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                objA = ((Result) obj).getValue();
            }
            OtaUpdateController otaUpdateController = OtaUpdateController.this;
            Function1 function1 = this.$onSuccess;
            if (Result.m715isSuccessimpl(objA)) {
                File file2 = (File) objA;
                otaUpdateController.otaPath = file2.getAbsolutePath();
                function1.invoke(file2);
            }
            OtaUpdateController otaUpdateController2 = OtaUpdateController.this;
            String str2 = this.$notifyType;
            p051dc.a aVar = this.$onFail;
            if (Result.m711exceptionOrNullimpl(objA) != null) {
                otaUpdateController2.otaStateCallback.invoke(Boolean.FALSE);
                we.d.b().e(new com.ugreen.common.c("POST_INFO_TO_WEB", E.P(new Pair("json", new Gson().toJson(new ToWebBean(str2, E.O(new Pair("uplodaProgress", "0"), new Pair("uploadState", new Integer(0))))))), 4));
                aVar.invoke();
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.OtaUpdateController$getOtaInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.OtaUpdateController$getOtaInfo$1", f = "OtaUpdateController.kt", l = {67}, m = "invokeSuspend")
    public static final class C17431 extends SuspendLambda implements Function2 {
        final /* synthetic */ ArgBean $arg;
        final /* synthetic */ Map<String, Object> $pMap;
        final /* synthetic */ Function1 $postToWeb;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17431(Function1 function1, ArgBean argBean, Map<String, Object> map, Continuation<? super C17431> continuation) {
            super(2, continuation);
            this.$postToWeb = function1;
            this.$arg = argBean;
            this.$pMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return OtaUpdateController.this.new C17431(this.$postToWeb, this.$arg, this.$pMap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objN;
            File file;
            String changeList;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                Zc.d dVar = L.f35055b;
                OtaUpdateController$getOtaInfo$1$result$1 otaUpdateController$getOtaInfo$1$result$1 = new OtaUpdateController$getOtaInfo$1$result$1(OtaUpdateController.this, this.$pMap, null);
                this.label = 1;
                objN = D.N(dVar, otaUpdateController$getOtaInfo$1$result$1, this);
                if (objN == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                objN = obj;
            }
            HttpResult httpResult = (HttpResult) objN;
            if (httpResult instanceof HttpResult.Success) {
                OtaInfo otaInfo = (OtaInfo) ((BaseResponse) ((HttpResult.Success) httpResult).getData()).getData();
                String fileUrl = otaInfo != null ? otaInfo.getFileUrl() : null;
                if (fileUrl == null || fileUrl.length() == 0) {
                    ToWebBean toWebBean = new ToWebBean("earphone_ota", E.N(new Pair("latestVersion", Boolean.FALSE)));
                    Function1 function1 = this.$postToWeb;
                    String json = new Gson().toJson(toWebBean);
                    kotlin.jvm.internal.h.f(json, "toJson(...)");
                    function1.invoke(json);
                } else {
                    int versionCode = otaInfo != null ? otaInfo.getVersionCode() : 0;
                    long fileSize = otaInfo != null ? otaInfo.getFileSize() : 0;
                    String strI0 = (otaInfo == null || (changeList = otaInfo.getChangeList()) == null) ? null : kotlin.text.r.i0(changeList);
                    OtaUpdateController.this.otaMd5 = otaInfo != null ? otaInfo.getFileMd5() : null;
                    ToWebBean toWebBean2 = new ToWebBean("earphone_ota", E.O(new Pair("latestVersion", F0.a.A(versionCode)), new Pair(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, String.format("%.2f MB", Arrays.copyOf(new Object[]{Double.valueOf(fileSize / 1048576.0d)}, 1))), new Pair("updateContent", strI0)));
                    Function1 function2 = this.$postToWeb;
                    String json2 = new Gson().toJson(toWebBean2);
                    kotlin.jvm.internal.h.f(json2, "toJson(...)");
                    function2.invoke(json2);
                    try {
                        OtaUpdateController otaUpdateController = OtaUpdateController.this;
                        file = otaUpdateController.generateOtaFile(otaUpdateController.activity, this.$arg.getPayload().getName(), versionCode, fileSize);
                    } catch (IOException unused) {
                        File file2 = new File(OtaUpdateController.this.activity.getFilesDir(), "otaPackages");
                        file2.mkdirs();
                        file = new File(file2, this.$arg.getPayload().getName() + "-" + versionCode + "-" + fileSize);
                    }
                    OtaUpdateController.this.otaPath = file.getAbsolutePath();
                    OtaUpdateController otaUpdateController2 = OtaUpdateController.this;
                    String fileUrl2 = otaInfo != null ? otaInfo.getFileUrl() : null;
                    kotlin.jvm.internal.h.d(fileUrl2);
                    otaUpdateController2.caseotaUrl = fileUrl2;
                }
            }
            if (httpResult instanceof HttpResult.Error) {
                OtaUpdateController.this.log.d("getOtaInfo: " + ((HttpResult.Error) httpResult).getException().getMessage());
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((C17431) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public OtaUpdateController(Activity activity, B scope, WebRepository repository, Function1 otaStateCallback, WebLogService log, p051dc.o onEarphoneStart) {
        kotlin.jvm.internal.h.g(activity, "activity");
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(repository, "repository");
        kotlin.jvm.internal.h.g(otaStateCallback, "otaStateCallback");
        kotlin.jvm.internal.h.g(log, "log");
        kotlin.jvm.internal.h.g(onEarphoneStart, "onEarphoneStart");
        this.activity = activity;
        this.scope = scope;
        this.repository = repository;
        this.otaStateCallback = otaStateCallback;
        this.log = log;
        this.onEarphoneStart = onEarphoneStart;
        this.downloader = kotlin.d.b(new f(this, 1));
    }

    private final void downloadEar(String url, File output, String notifyType, Function1 onSuccess, p051dc.a onFail) {
        D.A(this.scope, null, null, new AnonymousClass1(url, output, notifyType, onSuccess, onFail, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.ugreen.net.f downloader_delegate$lambda$0(OtaUpdateController otaUpdateController) {
        return new com.ugreen.net.f(otaUpdateController.activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.ugreen.net.f getDownloader() {
        return (com.ugreen.net.f) this.downloader.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    private final void getOtaInfo(ArgBean arg, Function1 postToWeb) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("versionCode", x.s0(arg.getPayload().getVersion(), ".", ""));
        linkedHashMap.put("versionName", arg.getPayload().getName());
        Pair pair = (Pair) com.ugreen.common.a.f27542b.get(arg.getPayload().getName());
        kotlin.jvm.internal.h.d(pair);
        linkedHashMap.put("serialNo", pair.getFirst());
        D.A(this.scope, null, null, new C17431(postToWeb, arg, linkedHashMap, null), 3);
    }

    private final void startCaseDownloadAndOta(String url, ArgBean arg) {
        String str = this.otaPath;
        File file = str != null ? new File(str) : null;
        if (file != null) {
            downloadEar(url, file, "earphone_ota", new q(1, this, arg), new f(file, 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m startCaseDownloadAndOta$lambda$6(OtaUpdateController otaUpdateController, ArgBean argBean, File it) {
        kotlin.jvm.internal.h.g(it, "it");
        p051dc.o oVar = otaUpdateController.onEarphoneStart;
        String name = argBean.getPayload().getName();
        String absolutePath = it.getAbsolutePath();
        kotlin.jvm.internal.h.f(absolutePath, "getAbsolutePath(...)");
        String str = otaUpdateController.otaMd5;
        if (str == null) {
            str = "";
        }
        oVar.invoke(name, absolutePath, str);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m startCaseDownloadAndOta$lambda$7(File file) {
        file.delete();
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void dispatchEarphone(ArgBean arg, Function1 postToWeb) throws IOException {
        kotlin.jvm.internal.h.g(arg, "arg");
        kotlin.jvm.internal.h.g(postToWeb, "postToWeb");
        String type = arg.getPayload().getType();
        switch (type.hashCode()) {
            case -1999169696:
                if (!type.equals("upgradeOta")) {
                    return;
                }
                break;
            case -358724239:
                if (type.equals("deleteOta")) {
                    String str = this.otaPath;
                    File file = str != null ? new File(str) : null;
                    if (file == null || !file.exists()) {
                        return;
                    }
                    file.delete();
                    return;
                }
                return;
            case -116599372:
                if (type.equals("getOtaInfo")) {
                    getOtaInfo(arg, postToWeb);
                    return;
                }
                return;
            case 231940966:
                if (!type.equals("startFirmwareUpdate")) {
                    return;
                }
                break;
            default:
                return;
        }
        String str2 = this.otaPath;
        if (str2 == null || str2.length() == 0) {
            String json = new Gson().toJson(new ToWebBean("earphone_ota", E.O(new Pair("uplodaProgress", "0"), new Pair("uploadState", 0))));
            kotlin.jvm.internal.h.f(json, "toJson(...)");
            postToWeb.invoke(json);
        } else {
            String str3 = this.caseotaUrl;
            if (str3 == null) {
                str3 = "";
            }
            startCaseDownloadAndOta(str3, arg);
        }
    }

    public final File generateOtaFile(Context ctx, String name, int versionCode, long fileSize) throws IOException {
        kotlin.jvm.internal.h.g(ctx, "ctx");
        kotlin.jvm.internal.h.g(name, "name");
        File externalFilesDir = ctx.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir == null) {
            throw new IOException("外部存储不可用");
        }
        File file = new File(externalFilesDir, "otaPackages");
        if (!file.exists() && !file.mkdirs()) {
            throw new IOException(D0.c.k("无法创建目录 ", file.getAbsolutePath()));
        }
        File file2 = new File(file, name + "-" + versionCode + "-" + fileSize);
        File parentFile = file2.getParentFile();
        if (parentFile == null || parentFile.canWrite()) {
            return file2;
        }
        throw new IOException(androidx.compose.foundation.text.o.C("目录 ", parentFile.getAbsolutePath(), " 不可写"));
    }
}
