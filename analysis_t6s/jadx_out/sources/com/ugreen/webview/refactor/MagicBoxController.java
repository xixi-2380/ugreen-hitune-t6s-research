package com.ugreen.webview.refactor;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.gson.Gson;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.lib.gif.GifError;
import com.quick.qt.analytics.pro.az;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.model.ToWebBean;
import com.ugreen.common.model.ToWebBeanImage;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.OtaInfo;
import com.ugreen.iot.R;
import com.ugreen.webview.ArgBean;
import com.ugreen.webview.WebRepository;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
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
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0011J\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u0011J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J%\u0010&\u001a\u00020\n2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00010$H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u0018\u00103\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00101R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/ugreen/webview/refactor/MagicBoxController;", "", "Landroid/app/Activity;", "activity", "Lkotlinx/coroutines/B;", "scope", "Lcom/ugreen/webview/WebRepository;", "repository", "Lkotlin/Function1;", "", "Lkotlin/m;", "otaStateCallback", "Lcom/ugreen/webview/refactor/WebLogService;", "log", "<init>", "(Landroid/app/Activity;Lkotlinx/coroutines/B;Lcom/ugreen/webview/WebRepository;Lkotlin/jvm/functions/Function1;Lcom/ugreen/webview/refactor/WebLogService;)V", "trySyncLastBoxAndConnect", "()V", "bool", "changeImage", "(Z)V", "", "boxMac", "connectBox", "(Ljava/lang/String;)V", "Lcom/ugreen/webview/ArgBean;", "arg", "dispatch", "(Lcom/ugreen/webview/ArgBean;)V", "getFirmwareUpdate", "downloadFirmware", "onStartMagicFirmwareUpdate", "", "raw", "postBattery", "(I)V", "", "content", "postMagic", "(Ljava/util/Map;)V", "Landroid/app/Activity;", "Lkotlinx/coroutines/B;", "Lcom/ugreen/webview/WebRepository;", "Lkotlin/jvm/functions/Function1;", "Lcom/ugreen/webview/refactor/WebLogService;", "Lcom/tencent/mmkv/MMKV;", "curInfoMkv", "Lcom/tencent/mmkv/MMKV;", "address", "Ljava/lang/String;", "type", "caseotaPath", "caseotaUrl", "isChangeImage", "Z", "Lcom/ugreen/net/f;", "downloader$delegate", "Lkotlin/Lazy;", "getDownloader", "()Lcom/ugreen/net/f;", "downloader", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MagicBoxController {
    private final Activity activity;
    private final String address;
    private String caseotaPath;
    private String caseotaUrl;
    private final MMKV curInfoMkv;

    /* JADX INFO: renamed from: downloader$delegate, reason: from kotlin metadata */
    private final Lazy downloader;
    private boolean isChangeImage;
    private final WebLogService log;
    private final Function1 otaStateCallback;
    private final WebRepository repository;
    private final B scope;
    private final String type;

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.MagicBoxController$downloadFirmware$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.MagicBoxController$downloadFirmware$1", f = "MagicBoxController.kt", l = {257}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m invokeSuspend$lambda$3$lambda$0(MagicBoxController magicBoxController, int i3) {
            magicBoxController.postMagic(E.N(new Pair("downloadProgress", Integer.valueOf(i3))));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return MagicBoxController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MagicBoxController magicBoxController;
            Object objA;
            File file;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                String str = MagicBoxController.this.caseotaUrl;
                if (str != null) {
                    magicBoxController = MagicBoxController.this;
                    magicBoxController.otaStateCallback.invoke(Boolean.TRUE);
                    String str2 = magicBoxController.caseotaPath;
                    if (str2 == null) {
                        str2 = "";
                    }
                    File file2 = new File(str2);
                    com.ugreen.net.f downloader = magicBoxController.getDownloader();
                    k kVar = new k(magicBoxController, 0);
                    this.L$0 = magicBoxController;
                    this.L$1 = file2;
                    this.label = 1;
                    objA = downloader.a(str, file2, kVar, this);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    file = file2;
                }
                return kotlin.m.f33901a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file = (File) this.L$1;
            magicBoxController = (MagicBoxController) this.L$0;
            kotlin.f.b(obj);
            objA = ((Result) obj).getValue();
            if (Result.m715isSuccessimpl(objA)) {
                magicBoxController.onStartMagicFirmwareUpdate();
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objA);
            if (thM711exceptionOrNullimpl != null) {
                magicBoxController.otaStateCallback.invoke(Boolean.FALSE);
                boolean zDelete = file.delete();
                magicBoxController.postMagic(E.O(new Pair("uplodaProgress", "0"), new Pair("uploadState", new Integer(0))));
                magicBoxController.log.d("下载失败: " + thM711exceptionOrNullimpl.getMessage() + ", 文件删除, outputFile.delete() = " + zDelete);
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.MagicBoxController$getFirmwareUpdate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.MagicBoxController$getFirmwareUpdate$1", f = "MagicBoxController.kt", l = {229}, m = "invokeSuspend")
    public static final class C17421 extends SuspendLambda implements Function2 {
        final /* synthetic */ Map<String, Object> $pMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17421(Map<String, Object> map, Continuation<? super C17421> continuation) {
            super(2, continuation);
            this.$pMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return MagicBoxController.this.new C17421(this.$pMap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objN;
            String changeList;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                Zc.d dVar = L.f35055b;
                MagicBoxController$getFirmwareUpdate$1$result$1 magicBoxController$getFirmwareUpdate$1$result$1 = new MagicBoxController$getFirmwareUpdate$1$result$1(MagicBoxController.this, this.$pMap, null);
                this.label = 1;
                objN = D.N(dVar, magicBoxController$getFirmwareUpdate$1$result$1, this);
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
                    MagicBoxController.this.postMagic(E.N(new Pair("latestVersion", Boolean.FALSE)));
                } else {
                    int versionCode = otaInfo != null ? otaInfo.getVersionCode() : 0;
                    long fileSize = otaInfo != null ? otaInfo.getFileSize() : 0;
                    MagicBoxController.this.postMagic(E.O(new Pair("latestVersion", F0.a.A(versionCode)), new Pair(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, String.format("%.2f MB", Arrays.copyOf(new Object[]{Double.valueOf(fileSize / 1048576.0d)}, 1))), new Pair("updateContent", (otaInfo == null || (changeList = otaInfo.getChangeList()) == null) ? null : kotlin.text.r.i0(changeList))));
                    File externalFilesDir = MagicBoxController.this.activity.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS + "/otaPackges");
                    String str = MagicBoxController.this.type;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append("-case-");
                    sb2.append(versionCode);
                    sb2.append("-");
                    MagicBoxController.this.caseotaPath = new File(externalFilesDir, D0.c.n(sb2, ".bin", fileSize)).getAbsolutePath();
                    MagicBoxController magicBoxController = MagicBoxController.this;
                    String fileUrl2 = otaInfo != null ? otaInfo.getFileUrl() : null;
                    kotlin.jvm.internal.h.d(fileUrl2);
                    magicBoxController.caseotaUrl = fileUrl2;
                }
            }
            if (httpResult instanceof HttpResult.Error) {
                MagicBoxController.this.log.d("getOtaInfo error message: " + ((HttpResult.Error) httpResult).getException().getMessage());
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((C17421) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public MagicBoxController(Activity activity, B scope, WebRepository repository, Function1 otaStateCallback, WebLogService log) {
        kotlin.jvm.internal.h.g(activity, "activity");
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(repository, "repository");
        kotlin.jvm.internal.h.g(otaStateCallback, "otaStateCallback");
        kotlin.jvm.internal.h.g(log, "log");
        this.activity = activity;
        this.scope = scope;
        this.repository = repository;
        this.otaStateCallback = otaStateCallback;
        this.log = log;
        this.curInfoMkv = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        String stringExtra = activity.getIntent().getStringExtra("address");
        this.address = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = activity.getIntent().getStringExtra("type");
        this.type = stringExtra2 != null ? stringExtra2 : "";
        this.downloader = kotlin.d.b(new f(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m connectBox$lambda$12(MagicBoxController magicBoxController, int i3) {
        magicBoxController.postMagic(E.N(new Pair("connected", Integer.valueOf(i3))));
        int i10 = 2;
        if (i3 == 2) {
            k kVar = new k(magicBoxController, 1);
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", "获取电量...");
            com.ugreen.unisdk.h6magic.utlis.a aVar = p212qa.b.f37472a;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(3);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            int i11 = 0;
            byte[] bArrArray = byteBufferAllocate.order(byteOrder).put((byte) 64).put((byte) 1).put((byte) 0).array();
            kotlin.jvm.internal.h.f(bArrArray, "array(...)");
            p212qa.b.a(new com.ugreen.unisdk.h6magic.utlis.f(kVar, i11), false, bArrArray);
            k kVar2 = new k(magicBoxController, i10);
            Log.e("FatFileHelper", "获取歌词颜色...");
            byte[] bArrArray2 = ByteBuffer.allocate(3).order(byteOrder).put((byte) 17).put((byte) 1).put((byte) 0).array();
            kotlin.jvm.internal.h.f(bArrArray2, "array(...)");
            p212qa.b.a(new com.ugreen.unisdk.h6magic.utlis.e(kVar2), false, bArrArray2);
            k kVar3 = new k(magicBoxController, 3);
            if (com.bumptech.glide.d.k == null) {
                com.bumptech.glide.d.k = new com.ugreen.unisdk.h6magic.custom.ota.g();
            }
            com.ugreen.unisdk.h6magic.custom.ota.g gVar = com.bumptech.glide.d.k;
            if (gVar != null) {
                p056e1.h hVar = new p056e1.h(kVar3, 26);
                byte[] bArrArray3 = ByteBuffer.allocate(3).order(byteOrder).put((byte) -86).put((byte) 1).put((byte) 0).array();
                kotlin.jvm.internal.h.f(bArrArray3, "array(...)");
                p212qa.b.a(new y(20, hVar, gVar), false, bArrArray3);
            }
            g gVar2 = new g(magicBoxController, i11);
            Log.e("FatFileHelper", "查询壁纸序号...");
            if (com.ugreen.unisdk.h6magic.utlis.a.f29934e != null) {
                com.ugreen.unisdk.h6magic.utlis.a.f29934e = null;
            }
            com.ugreen.unisdk.h6magic.utlis.a.f29934e = gVar2;
            byte[] bArrArray4 = ByteBuffer.allocate(3).order(byteOrder).put((byte) 33).put((byte) 1).put((byte) 0).array();
            kotlin.jvm.internal.h.f(bArrArray4, "array(...)");
            String log = "发送命令：" + J.c.e0(bArrArray4, true);
            kotlin.jvm.internal.h.g(log, "log");
            Log.e("FatFileHelper", log);
            p212qa.b.a(new com.ugreen.unisdk.h6magic.utlis.g(gVar2, i11), false, bArrArray4);
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m connectBox$lambda$12$lambda$10(MagicBoxController magicBoxController, String it) {
        kotlin.jvm.internal.h.g(it, "it");
        magicBoxController.postMagic(E.N(new Pair("firmwareVersion", it)));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m connectBox$lambda$12$lambda$11(MagicBoxController magicBoxController, int i3, int i10) {
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 29999) {
            if (magicBoxController.isChangeImage) {
                return mVar;
            }
            String strI = magicBoxController.curInfoMkv.i(magicBoxController.address + com.ugreen.common.g.f27632L);
            if (strI != null) {
                we.d.b().e(new com.ugreen.common.c("POST_INFO_TO_WEB", E.P(new Pair("json", new Gson().toJson(new ToWebBean("magic_info", new ToWebBeanImage(E.O(new Pair("img", strI), new Pair("wallpaperId", Integer.valueOf(i10)))))))), 4));
            }
        }
        magicBoxController.postMagic(E.N(new Pair("wallpaperID", Integer.valueOf(i10))));
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m connectBox$lambda$12$lambda$8(MagicBoxController magicBoxController, int i3) {
        magicBoxController.postBattery(i3);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m connectBox$lambda$12$lambda$9(MagicBoxController magicBoxController, String it) {
        kotlin.jvm.internal.h.g(it, "it");
        magicBoxController.postMagic(E.N(new Pair("lyricColor", it)));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m connectBox$lambda$7(MagicBoxController magicBoxController, int i3) {
        magicBoxController.postMagic(E.N(new Pair("connected", Integer.valueOf(i3))));
        if (i3 == 2) {
            if (com.ugreen.fitcloudsdk.k.c == null) {
                p034c8.f fVar = com.ugreen.fitcloudsdk.k.f28224b;
                kotlin.jvm.internal.h.d(fVar);
                com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar);
            }
            com.ugreen.fitcloudsdk.j jVar = com.ugreen.fitcloudsdk.k.c;
            kotlin.jvm.internal.h.d(jVar);
            jVar.a(new k(magicBoxController, 14));
            if (com.ugreen.fitcloudsdk.k.c == null) {
                p034c8.f fVar2 = com.ugreen.fitcloudsdk.k.f28224b;
                kotlin.jvm.internal.h.d(fVar2);
                com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar2);
            }
            com.ugreen.fitcloudsdk.j jVar2 = com.ugreen.fitcloudsdk.k.c;
            kotlin.jvm.internal.h.d(jVar2);
            jVar2.b(new k(magicBoxController, 15));
            if (com.ugreen.fitcloudsdk.k.c == null) {
                p034c8.f fVar3 = com.ugreen.fitcloudsdk.k.f28224b;
                kotlin.jvm.internal.h.d(fVar3);
                com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar3);
            }
            com.ugreen.fitcloudsdk.j jVar3 = com.ugreen.fitcloudsdk.k.c;
            kotlin.jvm.internal.h.d(jVar3);
            try {
                p292y8.a aVar = jVar3.f28218a.b().f14165h.f37667d;
                connectBox$lambda$7$lambda$3(magicBoxController, aVar.a(24, 4), aVar.a(0, 6));
                android.util.Log.d("FitCloudModule", "获取版本：getProject=".concat(aVar.a(0, 6)));
            } catch (Exception e10) {
                connectBox$lambda$7$lambda$4(e10.getMessage());
                android.util.Log.d("FitCloudModule", "获取版本错误：" + e10);
            }
            if (com.ugreen.fitcloudsdk.k.c == null) {
                p034c8.f fVar4 = com.ugreen.fitcloudsdk.k.f28224b;
                kotlin.jvm.internal.h.d(fVar4);
                com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar4);
            }
            com.ugreen.fitcloudsdk.j jVar4 = com.ugreen.fitcloudsdk.k.c;
            kotlin.jvm.internal.h.d(jVar4);
            jVar4.d(new k(magicBoxController, 16), new r(5));
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m connectBox$lambda$7$lambda$1(MagicBoxController magicBoxController, int i3) {
        magicBoxController.postBattery(i3);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m connectBox$lambda$7$lambda$2(MagicBoxController magicBoxController, String it) {
        kotlin.jvm.internal.h.g(it, "it");
        magicBoxController.postMagic(E.N(new Pair("lyricColor", it)));
        return kotlin.m.f33901a;
    }

    private static final kotlin.m connectBox$lambda$7$lambda$3(MagicBoxController magicBoxController, String app, String str) {
        kotlin.jvm.internal.h.g(app, "app");
        kotlin.jvm.internal.h.g(str, "<unused var>");
        if (Integer.parseInt(app) > 100) {
            magicBoxController.postMagic(p167n.B.f("firmwareVersion", app));
        }
        return kotlin.m.f33901a;
    }

    private static final kotlin.m connectBox$lambda$7$lambda$4(String str) {
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m connectBox$lambda$7$lambda$5(MagicBoxController magicBoxController, int i3) {
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 == 29999) {
            if (magicBoxController.isChangeImage) {
                return mVar;
            }
            String strI = magicBoxController.curInfoMkv.i(magicBoxController.address + com.ugreen.common.g.f27632L);
            if (strI != null) {
                we.d.b().e(new com.ugreen.common.c("POST_INFO_TO_WEB", E.P(new Pair("json", new Gson().toJson(new ToWebBean("magic_info", new ToWebBeanImage(E.O(new Pair("img", strI), new Pair("wallpaperId", Integer.valueOf(i3)))))))), 4));
            }
        }
        magicBoxController.postMagic(E.N(new Pair("wallpaperID", Integer.valueOf(i3))));
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m connectBox$lambda$7$lambda$6(String it) {
        kotlin.jvm.internal.h.g(it, "it");
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$15(MagicBoxController magicBoxController, int i3) {
        new Handler(Looper.getMainLooper()).post(new h(magicBoxController, 0));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatch$lambda$15$lambda$14(MagicBoxController magicBoxController) {
        Activity activity = magicBoxController.activity;
        String string = activity.getString(R.string.replacement_success);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        com.ugreen.common.utils.s.a(activity, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$17(MagicBoxController magicBoxController, String it) {
        kotlin.jvm.internal.h.g(it, "it");
        new Handler(Looper.getMainLooper()).post(new h(magicBoxController, 1));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatch$lambda$17$lambda$16(MagicBoxController magicBoxController) {
        Activity activity = magicBoxController.activity;
        String string = activity.getString(R.string.replacement_failed);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        com.ugreen.common.utils.s.a(activity, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$18(int i3) {
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$19(int i3) {
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$20(MagicBoxController magicBoxController, int i3) {
        magicBoxController.postMagic(E.N(new Pair("uplodaProgress", Integer.valueOf(i3))));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$21(MagicBoxController magicBoxController, ArgBean argBean, int i3) {
        magicBoxController.isChangeImage = false;
        magicBoxController.postMagic(E.O(new Pair("uplodaProgress", "100"), new Pair("uploadState", 1)));
        magicBoxController.curInfoMkv.m(androidx.compose.foundation.text.o.m(magicBoxController.address, com.ugreen.common.g.f27632L), argBean.getPayload().getWallpaper());
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$22(MagicBoxController magicBoxController, int i3) {
        magicBoxController.postMagic(E.N(new Pair("uplodaProgress", Integer.valueOf(i3))));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$23(MagicBoxController magicBoxController, ArgBean argBean, int i3) {
        magicBoxController.isChangeImage = false;
        magicBoxController.postMagic(E.O(new Pair("uplodaProgress", "100"), new Pair("uploadState", Integer.valueOf(i3))));
        magicBoxController.curInfoMkv.m(androidx.compose.foundation.text.o.m(magicBoxController.address, com.ugreen.common.g.f27632L), argBean.getPayload().getWallpaper());
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$24(MagicBoxController magicBoxController, int i3, int i10) {
        magicBoxController.postMagic(E.O(new Pair("remotePreset", Integer.valueOf(i3)), new Pair("remotePresetTotal", Integer.valueOf(i10))));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$25(String it) {
        kotlin.jvm.internal.h.g(it, "it");
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$26(MagicBoxController magicBoxController, int i3, int i10) {
        magicBoxController.postMagic(E.O(new Pair("remoteMode", Integer.valueOf(i3)), new Pair("remotePreset", Integer.valueOf(i10))));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$27(MagicBoxController magicBoxController, int i3) {
        magicBoxController.postMagic(E.N(new Pair("setRemotePresetSuccess", Boolean.valueOf(i3 == 1))));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$28(MagicBoxController magicBoxController, String it) {
        kotlin.jvm.internal.h.g(it, "it");
        magicBoxController.postMagic(E.N(new Pair("setRemotePresetSuccess", Boolean.FALSE)));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$29(MagicBoxController magicBoxController, int i3, int i10) {
        magicBoxController.postMagic(E.O(new Pair("remoteMode", Integer.valueOf(i3)), new Pair("remotePreset", Integer.valueOf(i10))));
        return kotlin.m.f33901a;
    }

    private final void downloadFirmware() {
        D.A(this.scope, null, null, new AnonymousClass1(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.ugreen.net.f downloader_delegate$lambda$0(MagicBoxController magicBoxController) {
        return new com.ugreen.net.f(magicBoxController.activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.ugreen.net.f getDownloader() {
        return (com.ugreen.net.f) this.downloader.getValue();
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, java.util.Map] */
    private final void getFirmwareUpdate(ArgBean arg) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("versionCode", x.s0(arg.getPayload().getVersion(), ".", ""));
        linkedHashMap.put("versionName", this.type);
        Pair pair = (Pair) com.ugreen.common.a.c.get(this.type);
        kotlin.jvm.internal.h.d(pair);
        linkedHashMap.put("serialNo", pair.getFirst());
        D.A(this.scope, null, null, new C17421(linkedHashMap, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStartMagicFirmwareUpdate() {
        String str = this.caseotaPath;
        File file = str != null ? new File(str) : null;
        if (!com.ugreen.common.a.f27544e.contains(this.type)) {
            String str2 = this.caseotaPath;
            kotlin.jvm.internal.h.d(str2);
            k kVar = new k(this, 13);
            j jVar = new j(this, file, 1);
            com.bumptech.glide.d.k = new com.ugreen.unisdk.h6magic.custom.ota.g();
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", "开始OTA...");
            BluetoothManager bluetoothManager = p199pa.d.e().f37156b;
            int bleMtu = bluetoothManager.getBleMtu(bluetoothManager.getConnectedDevice());
            String log = "MTU：" + bleMtu;
            kotlin.jvm.internal.h.g(log, "log");
            Log.e("FatFileHelper", log);
            com.ugreen.unisdk.h6magic.custom.ota.g gVar = com.bumptech.glide.d.k;
            if (gVar != null) {
                y yVar = new y(22, kVar, jVar);
                if (gVar.f29892f) {
                    yVar.y(1001, "OTA already in progress");
                    return;
                } else {
                    gVar.f29888a.execute(new com.ugreen.unisdk.h6magic.custom.ota.c(gVar, str2, yVar, bleMtu));
                    return;
                }
            }
            return;
        }
        this.log.d("onStartMagicFirmwareUpdate caseotaPath: " + this.caseotaPath);
        if (com.ugreen.fitcloudsdk.k.c == null) {
            p034c8.f fVar = com.ugreen.fitcloudsdk.k.f28224b;
            kotlin.jvm.internal.h.d(fVar);
            com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar);
        }
        com.ugreen.fitcloudsdk.j jVar2 = com.ugreen.fitcloudsdk.k.c;
        kotlin.jvm.internal.h.d(jVar2);
        jVar2.f28221e = new k(this, 7);
        if (com.ugreen.fitcloudsdk.k.c == null) {
            p034c8.f fVar2 = com.ugreen.fitcloudsdk.k.f28224b;
            kotlin.jvm.internal.h.d(fVar2);
            com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar2);
        }
        com.ugreen.fitcloudsdk.j jVar3 = com.ugreen.fitcloudsdk.k.c;
        kotlin.jvm.internal.h.d(jVar3);
        jVar3.f28222f = new j(this, file, 0);
        if (com.ugreen.fitcloudsdk.k.c == null) {
            p034c8.f fVar3 = com.ugreen.fitcloudsdk.k.f28224b;
            kotlin.jvm.internal.h.d(fVar3);
            com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar3);
        }
        com.ugreen.fitcloudsdk.j jVar4 = com.ugreen.fitcloudsdk.k.c;
        kotlin.jvm.internal.h.d(jVar4);
        String str3 = this.caseotaPath;
        kotlin.jvm.internal.h.d(str3);
        jVar4.i(str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onStartMagicFirmwareUpdate$lambda$31(MagicBoxController magicBoxController, int i3) {
        magicBoxController.postMagic(E.N(new Pair("uplodaProgress", Integer.valueOf(i3))));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onStartMagicFirmwareUpdate$lambda$32(MagicBoxController magicBoxController, File file, int i3) {
        magicBoxController.postMagic(E.N(new Pair("uploadState", Integer.valueOf(i3))));
        magicBoxController.otaStateCallback.invoke(Boolean.FALSE);
        Boolean boolValueOf = file != null ? Boolean.valueOf(file.delete()) : null;
        magicBoxController.log.d("onStartMagicFirmwareUpdate 文件删除: zhongkeDeviceList outputFile.delete() = " + boolValueOf);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onStartMagicFirmwareUpdate$lambda$33(MagicBoxController magicBoxController, int i3) {
        magicBoxController.log.d("onStartMagicFirmwareUpdate MagicUtils progress: " + i3);
        magicBoxController.postMagic(E.N(new Pair("uplodaProgress", Integer.valueOf(i3))));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onStartMagicFirmwareUpdate$lambda$34(MagicBoxController magicBoxController, File file, int i3) {
        magicBoxController.postMagic(E.O(new Pair("uplodaProgress", 100), new Pair("uploadState", Integer.valueOf(i3))));
        magicBoxController.otaStateCallback.invoke(Boolean.FALSE);
        Boolean boolValueOf = file != null ? Boolean.valueOf(file.delete()) : null;
        magicBoxController.log.d("onStartMagicFirmwareUpdate MagicUtils 文件删除: outputFile.delete() = " + boolValueOf);
        return kotlin.m.f33901a;
    }

    private final void postBattery(int raw) {
        if (raw > 100 && (raw = raw + GifError.ERR_UNKNOWN_MODE) < 0) {
            raw = 0;
        }
        postMagic(E.N(new Pair(az.f24045Z, Integer.valueOf(raw))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postMagic(Map<String, ? extends Object> content) {
        we.d.b().e(new com.ugreen.common.c("POST_INFO_TO_WEB", E.P(new Pair("json", new Gson().toJson(new ToWebBean("magic_info", content)))), 4));
    }

    public final void changeImage(boolean bool) {
        this.isChangeImage = bool;
    }

    public final void connectBox(String boxMac) {
        kotlin.jvm.internal.h.g(boxMac, "boxMac");
        boolean zContains = com.ugreen.common.a.f27544e.contains(this.type);
        this.curInfoMkv.m(this.address + "box_mac", boxMac);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mac", this.address);
        linkedHashMap.put("boxmac", boxMac);
        linkedHashMap.put("zhongke", Boolean.valueOf(zContains));
        we.d.b().e(new com.ugreen.common.c("box_mac", linkedHashMap, 4));
        if (!zContains) {
            k kVar = new k(this, 12);
            if (com.ugreen.unisdk.h6magic.utlis.a.f29933d != null) {
                com.ugreen.unisdk.h6magic.utlis.a.f29933d = null;
            }
            com.ugreen.unisdk.h6magic.utlis.a.f29933d = kVar;
            return;
        }
        if (com.ugreen.fitcloudsdk.k.c == null) {
            p034c8.f fVar = com.ugreen.fitcloudsdk.k.f28224b;
            kotlin.jvm.internal.h.d(fVar);
            com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar);
        }
        com.ugreen.fitcloudsdk.j jVar = com.ugreen.fitcloudsdk.k.c;
        kotlin.jvm.internal.h.d(jVar);
        jVar.f28220d = new k(this, 11);
    }

    public final void dispatch(ArgBean arg) {
        String lyricColor;
        String colorString;
        kotlin.jvm.internal.h.g(arg, "arg");
        String type = arg.getPayload().getType();
        int i3 = 4;
        int i10 = 6;
        int i11 = 3;
        int i12 = 2;
        int i13 = 5;
        int i14 = 1;
        int i15 = 0;
        switch (type.hashCode()) {
            case -1159466207:
                if (type.equals("getBoxRemoteControlPreset")) {
                    if (!com.ugreen.common.a.f27544e.contains(this.type)) {
                        com.ugreen.unisdk.h6magic.utlis.a.d(new g(this, i14), 1);
                        return;
                    }
                    if (com.ugreen.fitcloudsdk.k.c == null) {
                        p034c8.f fVar = com.ugreen.fitcloudsdk.k.f28224b;
                        kotlin.jvm.internal.h.d(fVar);
                        com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar);
                    }
                    com.ugreen.fitcloudsdk.j jVar = com.ugreen.fitcloudsdk.k.c;
                    kotlin.jvm.internal.h.d(jVar);
                    jVar.c(new g(this, i11), new r(i3));
                    return;
                }
                return;
            case -992182716:
                if (type.equals("lyricColor") && (lyricColor = arg.getPayload().getLyricColor()) != null) {
                    int i16 = 8;
                    if (com.ugreen.common.a.f27544e.contains(this.type)) {
                        if (com.ugreen.fitcloudsdk.k.c == null) {
                            p034c8.f fVar2 = com.ugreen.fitcloudsdk.k.f28224b;
                            kotlin.jvm.internal.h.d(fVar2);
                            com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar2);
                        }
                        com.ugreen.fitcloudsdk.j jVar2 = com.ugreen.fitcloudsdk.k.c;
                        kotlin.jvm.internal.h.d(jVar2);
                        jVar2.e(lyricColor, new k(this, i3), new k(this, i16));
                        return;
                    }
                    if (kotlin.text.q.z0(lyricColor, MqttTopic.MULTI_LEVEL_WILDCARD, false)) {
                        String strSubstring = lyricColor.substring(kotlin.text.q.P0(lyricColor, '#', 0, 6) + 1);
                        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                        colorString = "ff".concat(strSubstring);
                    } else {
                        colorString = lyricColor;
                    }
                    String log = "设置歌词颜色...colorStr: " + lyricColor + ", color: " + colorString;
                    kotlin.jvm.internal.h.g(log, "log");
                    boolean z10 = com.ugreen.common.l.f27667a;
                    Log.e("FatFileHelper", log);
                    kotlin.jvm.internal.h.g(colorString, "colorString");
                    String upperCase = x.t0(x.t0(colorString, MqttTopic.MULTI_LEVEL_WILDCARD), "0x").toUpperCase(Locale.ROOT);
                    kotlin.jvm.internal.h.f(upperCase, "toUpperCase(...)");
                    if (upperCase.length() != 8) {
                        throw new IllegalArgumentException("颜色格式必须为8位字符");
                    }
                    F0.a.l(16);
                    byte[] bArrArray = ByteBuffer.allocate(7).order(ByteOrder.BIG_ENDIAN).put((byte) 16).put((byte) 5).put((byte) 0).putInt((int) Long.parseLong(upperCase, 16)).array();
                    kotlin.jvm.internal.h.f(bArrArray, "array(...)");
                    String log2 = "发送命令：" + J.c.e0(bArrArray, true);
                    kotlin.jvm.internal.h.g(log2, "log");
                    Log.e("FatFileHelper", log2);
                    p212qa.b.a(new com.ugreen.unisdk.h6magic.utlis.a(i13), false, bArrArray);
                    return;
                }
                return;
            case -886214043:
                if (type.equals("getBoxRemoteControlMode")) {
                    com.ugreen.unisdk.h6magic.utlis.a.d(new g(this, i12), 0);
                    return;
                }
                return;
            case -579210487:
                if (type.equals("connected")) {
                    connectBox(arg.getPayload().getDeviceId());
                    return;
                }
                return;
            case -528417328:
                if (type.equals("isSupportBoxRemoteControlPreset") && com.ugreen.common.a.f27544e.contains(this.type)) {
                    if (com.ugreen.fitcloudsdk.k.c == null) {
                        p034c8.f fVar3 = com.ugreen.fitcloudsdk.k.f28224b;
                        kotlin.jvm.internal.h.d(fVar3);
                        com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar3);
                    }
                    com.ugreen.fitcloudsdk.j jVar3 = com.ugreen.fitcloudsdk.k.c;
                    kotlin.jvm.internal.h.d(jVar3);
                    postMagic(E.N(new Pair("remotePresetSupported", Boolean.valueOf(jVar3.f28218a.b().k.f37681b.f37667d.c(559)))));
                    return;
                }
                return;
            case -316174547:
                if (type.equals("setBoxRemoteControlPreset") && arg.getPayload().getPreset() != null) {
                    if (!com.ugreen.common.a.f27544e.contains(this.type)) {
                        com.ugreen.unisdk.h6magic.utlis.a.h(1, arg.getPayload().getPreset().intValue());
                        return;
                    }
                    if (com.ugreen.fitcloudsdk.k.c == null) {
                        p034c8.f fVar4 = com.ugreen.fitcloudsdk.k.f28224b;
                        kotlin.jvm.internal.h.d(fVar4);
                        com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar4);
                    }
                    com.ugreen.fitcloudsdk.j jVar4 = com.ugreen.fitcloudsdk.k.c;
                    kotlin.jvm.internal.h.d(jVar4);
                    jVar4.f(arg.getPayload().getPreset().intValue(), new k(this, i13), new k(this, i10));
                    return;
                }
                return;
            case 130134874:
                if (type.equals("getFirmwareUpdate")) {
                    getFirmwareUpdate(arg);
                    return;
                }
                return;
            case 161446822:
                type.equals("onBatteryChanged");
                return;
            case 231940966:
                if (type.equals("startFirmwareUpdate")) {
                    String str = this.caseotaPath;
                    if (str == null || str.length() == 0) {
                        postMagic(E.O(new Pair("uplodaProgress", "0"), new Pair("uploadState", 0)));
                        return;
                    } else {
                        downloadFirmware();
                        return;
                    }
                }
                return;
            case 1166057841:
                if (!type.equals("setBoxRemoteControlMode") || arg.getPayload().getMode() == null || com.ugreen.common.a.f27544e.contains(this.type)) {
                    return;
                }
                Integer mode = arg.getPayload().getMode();
                com.ugreen.unisdk.h6magic.utlis.a.h(0, mode != null ? mode.intValue() : 0);
                return;
            case 1212432434:
                if (type.equals("changeWallpaper")) {
                    if (!com.ugreen.common.a.f27544e.contains(this.type)) {
                        String wallpaper = arg.getPayload().getWallpaper();
                        Integer wallpaperID = arg.getPayload().getWallpaperID();
                        com.ugreen.unisdk.h6magic.utlis.a.g(wallpaper, wallpaperID != null ? wallpaperID.intValue() : 0, new k(this, 10), new i(this, arg, i14));
                        return;
                    }
                    Integer wallpaperID2 = arg.getPayload().getWallpaperID();
                    if (wallpaperID2 != null && 1 == wallpaperID2.intValue()) {
                        if (com.ugreen.fitcloudsdk.k.c == null) {
                            p034c8.f fVar5 = com.ugreen.fitcloudsdk.k.f28224b;
                            kotlin.jvm.internal.h.d(fVar5);
                            com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar5);
                        }
                        com.ugreen.fitcloudsdk.j jVar5 = com.ugreen.fitcloudsdk.k.c;
                        kotlin.jvm.internal.h.d(jVar5);
                        Activity activity = this.activity;
                        Context context = com.bumptech.glide.e.c;
                        if (context == null) {
                            kotlin.jvm.internal.h.n("mApplication");
                            throw null;
                        }
                        String str2 = context.getExternalFilesDir(null) + "/wallpaper/1.bin";
                        arg.getPayload().getWallpaperID();
                        jVar5.h(activity, str2, new r(i12));
                    } else {
                        if (com.ugreen.fitcloudsdk.k.c == null) {
                            p034c8.f fVar6 = com.ugreen.fitcloudsdk.k.f28224b;
                            kotlin.jvm.internal.h.d(fVar6);
                            com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar6);
                        }
                        com.ugreen.fitcloudsdk.j jVar6 = com.ugreen.fitcloudsdk.k.c;
                        kotlin.jvm.internal.h.d(jVar6);
                        Activity activity2 = this.activity;
                        Integer wallpaperID3 = arg.getPayload().getWallpaperID();
                        jVar6.g(activity2, wallpaperID3 != null ? wallpaperID3.intValue() : 0, arg.getPayload().getWallpaper(), new r(i11));
                    }
                    if (com.ugreen.fitcloudsdk.k.c == null) {
                        p034c8.f fVar7 = com.ugreen.fitcloudsdk.k.f28224b;
                        kotlin.jvm.internal.h.d(fVar7);
                        com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar7);
                    }
                    com.ugreen.fitcloudsdk.j jVar7 = com.ugreen.fitcloudsdk.k.c;
                    kotlin.jvm.internal.h.d(jVar7);
                    jVar7.f28221e = new k(this, 9);
                    if (com.ugreen.fitcloudsdk.k.c == null) {
                        p034c8.f fVar8 = com.ugreen.fitcloudsdk.k.f28224b;
                        kotlin.jvm.internal.h.d(fVar8);
                        com.ugreen.fitcloudsdk.k.c = new com.ugreen.fitcloudsdk.j(fVar8);
                    }
                    com.ugreen.fitcloudsdk.j jVar8 = com.ugreen.fitcloudsdk.k.c;
                    kotlin.jvm.internal.h.d(jVar8);
                    jVar8.f28222f = new i(this, arg, i15);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void trySyncLastBoxAndConnect() {
        String strI = this.curInfoMkv.i(this.address + "box_mac");
        if (strI == null || strI.length() == 0) {
            return;
        }
        connectBox(strI);
    }
}
