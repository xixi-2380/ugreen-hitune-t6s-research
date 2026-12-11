package com.ugreen.webview.refactor;

import android.content.Intent;
import android.net.Uri;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.luck.picture.lib.config.SelectMimeType;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.model.ToWebBean;
import com.ugreen.webview.ArgBean;
import com.ugreen.webview.PayloadBean;
import com.ugreen.webview.WebEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0018¢\u0006\u0004\b%\u0010!J\u0015\u0010(\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010/R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00100R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00101R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00102R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00103R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010<\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R#\u0010B\u001a\n >*\u0004\u0018\u00010=0=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00109\u001a\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lcom/ugreen/webview/refactor/WebCommandDispatcher;", "", "Lcom/ugreen/webview/refactor/RefactoredWebViewActivity;", com.quick.qt.analytics.pro.j.al, "Lkotlinx/coroutines/B;", "scope", "Lcom/ugreen/webview/refactor/BluetoothController;", "bluetooth", "Lcom/ugreen/webview/refactor/AiAssistantController;", "ai", "Lcom/ugreen/webview/refactor/OtaUpdateController;", "ota", "Lcom/ugreen/webview/refactor/MagicBoxController;", "magic", "Lcom/ugreen/common/utils/o;", "permission", "", "isShowPage", "Lkotlin/Function0;", "isActivityActive", "Lcom/ugreen/webview/refactor/WebLogService;", "log", "Lkotlin/Function1;", "", "Lkotlin/m;", "postToWeb", "<init>", "(Lcom/ugreen/webview/refactor/RefactoredWebViewActivity;Lkotlinx/coroutines/B;Lcom/ugreen/webview/refactor/BluetoothController;Lcom/ugreen/webview/refactor/AiAssistantController;Lcom/ugreen/webview/refactor/OtaUpdateController;Lcom/ugreen/webview/refactor/MagicBoxController;Lcom/ugreen/common/utils/o;ZLdc/a;Lcom/ugreen/webview/refactor/WebLogService;Lkotlin/jvm/functions/Function1;)V", "Lcom/ugreen/webview/PayloadBean;", "payload", "dispatchTracking", "(Lcom/ugreen/webview/PayloadBean;)V", "sendConfig", "()V", "isBle", "onInitConnect", "(Z)V", "toConnectDevice", "Lcom/ugreen/webview/WebEvent;", "event", "dispatch", "(Lcom/ugreen/webview/WebEvent;)V", "Lcom/ugreen/webview/refactor/RefactoredWebViewActivity;", "Lkotlinx/coroutines/B;", "Lcom/ugreen/webview/refactor/BluetoothController;", "Lcom/ugreen/webview/refactor/AiAssistantController;", "Lcom/ugreen/webview/refactor/OtaUpdateController;", "Lcom/ugreen/webview/refactor/MagicBoxController;", "Lcom/ugreen/common/utils/o;", "Z", "Ldc/a;", "Lcom/ugreen/webview/refactor/WebLogService;", "Lkotlin/jvm/functions/Function1;", "Lcom/tencent/mmkv/MMKV;", "curInfoMkv", "Lcom/tencent/mmkv/MMKV;", "envInfo$delegate", "Lkotlin/Lazy;", "getEnvInfo", "()Lcom/tencent/mmkv/MMKV;", "envInfo", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "gson$delegate", "getGson", "()Lcom/google/gson/Gson;", "gson", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebCommandDispatcher {
    private final AiAssistantController ai;
    private final BluetoothController bluetooth;
    private final RefactoredWebViewActivity context;
    private final MMKV curInfoMkv;

    /* JADX INFO: renamed from: envInfo$delegate, reason: from kotlin metadata */
    private final Lazy envInfo;

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    private final Lazy gson;
    private final p051dc.a isActivityActive;
    private final boolean isShowPage;
    private final WebLogService log;
    private final MagicBoxController magic;
    private final OtaUpdateController ota;
    private final com.ugreen.common.utils.o permission;
    private final Function1 postToWeb;
    private final B scope;

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.WebCommandDispatcher$sendConfig$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.WebCommandDispatcher$sendConfig$1", f = "WebCommandDispatcher.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return WebCommandDispatcher.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("device_name", WebCommandDispatcher.this.bluetooth.getDeviceName());
            linkedHashMap.put("locale_name", WebCommandDispatcher.this.bluetooth.getDeviceType());
            linkedHashMap.put(az.f24034N, WebCommandDispatcher.this.bluetooth.getLanguageCode());
            boolean z10 = false;
            linkedHashMap.put("product_type", new Integer(0));
            linkedHashMap.put("platform", "android");
            linkedHashMap.put("version", WebCommandDispatcher.this.context.getPackageManager().getPackageInfo(WebCommandDispatcher.this.context.getPackageName(), 0).versionName);
            linkedHashMap.put("SSID", "");
            MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
            String strJ = mmkvB.j("userId", "");
            String strJ2 = mmkvB.j("token", "");
            String strJ3 = mmkvB.j(ak.f23976a, "");
            if (x.n0(strJ, "", false) || x.n0(strJ2, "", false) || x.n0(strJ3, "", false)) {
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.i("isLoginApp", "isLoginApp false");
            } else {
                boolean z12 = com.ugreen.common.l.f27667a;
                Log.i("isLoginApp", "isLoginApp true");
                z10 = true;
            }
            linkedHashMap.put("isVisitor", Boolean.valueOf(!z10));
            linkedHashMap.put("source", "native");
            String str = p128ja.k.f33531a;
            linkedHashMap.put("phoneBleName", p128ja.k.j(WebCommandDispatcher.this.context));
            linkedHashMap.put("VW", Boolean.TRUE);
            ToWebBean toWebBean = new ToWebBean("config", linkedHashMap);
            Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
            Function1 function1 = WebCommandDispatcher.this.postToWeb;
            String json = gsonCreate.toJson(toWebBean);
            kotlin.jvm.internal.h.f(json, "toJson(...)");
            function1.invoke(json);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("BTSwitch", new Integer(100));
            ToWebBean toWebBean2 = new ToWebBean("BT", linkedHashMap2);
            Function1 function2 = WebCommandDispatcher.this.postToWeb;
            String json2 = new Gson().toJson(toWebBean2);
            kotlin.jvm.internal.h.f(json2, "toJson(...)");
            function2.invoke(json2);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public WebCommandDispatcher(RefactoredWebViewActivity context, B scope, BluetoothController bluetooth, AiAssistantController ai, OtaUpdateController ota, MagicBoxController magic, com.ugreen.common.utils.o permission, boolean z10, p051dc.a isActivityActive, WebLogService log, Function1 postToWeb) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(bluetooth, "bluetooth");
        kotlin.jvm.internal.h.g(ai, "ai");
        kotlin.jvm.internal.h.g(ota, "ota");
        kotlin.jvm.internal.h.g(magic, "magic");
        kotlin.jvm.internal.h.g(permission, "permission");
        kotlin.jvm.internal.h.g(isActivityActive, "isActivityActive");
        kotlin.jvm.internal.h.g(log, "log");
        kotlin.jvm.internal.h.g(postToWeb, "postToWeb");
        this.context = context;
        this.scope = scope;
        this.bluetooth = bluetooth;
        this.ai = ai;
        this.ota = ota;
        this.magic = magic;
        this.permission = permission;
        this.isShowPage = z10;
        this.isActivityActive = isActivityActive;
        this.log = log;
        this.postToWeb = postToWeb;
        this.curInfoMkv = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        int i3 = 1;
        this.envInfo = kotlin.d.b(new p(this, i3));
        this.gson = kotlin.d.b(new b(i3));
    }

    private static final kotlin.m dispatch$lambda$3(WebCommandDispatcher webCommandDispatcher, boolean z10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("showPhotoPermission", Boolean.valueOf(z10));
        Function1 function1 = webCommandDispatcher.postToWeb;
        String json = new Gson().toJson(new ToWebBean("permission_listener", linkedHashMap));
        kotlin.jvm.internal.h.f(json, "toJson(...)");
        function1.invoke(json);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m dispatch$lambda$4(WebCommandDispatcher webCommandDispatcher) {
        webCommandDispatcher.bluetooth.connectOrPair();
        webCommandDispatcher.sendConfig();
        return kotlin.m.f33901a;
    }

    private final void dispatchTracking(PayloadBean payload) {
        String eventName = payload.getEventName();
        String string = eventName != null ? kotlin.text.q.l1(eventName).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            this.log.d("tracking ignored: eventName is required");
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> properties = payload.getProperties();
        if (properties != null) {
            for (Map.Entry<String, Object> entry : properties.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!kotlin.text.q.N0(key)) {
                    linkedHashMap.put(kotlin.text.q.l1(key).toString(), value);
                }
            }
        }
        this.log.d("tracking eventName=" + string + ", properties=" + linkedHashMap + ", options=" + payload.getOptions());
        if (linkedHashMap.isEmpty()) {
            linkedHashMap.put("default", "default");
        }
        R5.a.q(this.context, string, linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MMKV envInfo_delegate$lambda$0(WebCommandDispatcher webCommandDispatcher) {
        return AbstractC1141j.i(webCommandDispatcher.curInfoMkv.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
    }

    private final MMKV getEnvInfo() {
        return (MMKV) this.envInfo.getValue();
    }

    private final Gson getGson() {
        return (Gson) this.gson.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson gson_delegate$lambda$1() {
        return new GsonBuilder().disableHtmlEscaping().create();
    }

    private final void sendConfig() {
        B b10 = this.scope;
        Zc.e eVar = L.f35054a;
        D.A(b10, kotlinx.coroutines.internal.m.f35302a, null, new AnonymousClass1(null), 2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void dispatch(WebEvent event) {
        Uri uri;
        kotlin.jvm.internal.h.g(event, "event");
        if (((Boolean) this.isActivityActive.invoke()).booleanValue()) {
            ArgBean arg = event.getArgs().getData().getArg();
            this.log.d("=====接收前端信息: onWebEvent arg type: " + arg.getType() + ", arg: " + arg);
            String type = arg.getType();
            int i3 = 0;
            switch (type.hashCode()) {
                case -1916690342:
                    if (type.equals("connectBluetoothDevice") && this.isShowPage) {
                        this.bluetooth.connectOrPair();
                    }
                    break;
                case -1911080933:
                    if (type.equals("getInstructions")) {
                        this.bluetooth.getInstructionsAndNotify();
                        break;
                    }
                    break;
                case -1753756354:
                    if (type.equals("cleanAIRecordingDB")) {
                        this.ai.cleanAiDb(arg.getSuccess() == 1);
                        break;
                    }
                    break;
                case -1701611132:
                    if (type.equals("chooseImage")) {
                        com.ugreen.common.utils.o oVar = this.permission;
                        oVar.getClass();
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType(SelectMimeType.SYSTEM_IMAGE);
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{SelectMimeType.SYSTEM_IMAGE});
                        oVar.f27697a.startActivityForResult(intent, 101);
                        break;
                    }
                    break;
                case -1263204667:
                    if (type.equals("openURL") && (uri = Uri.parse(arg.getPayload().getUrl())) != null) {
                        this.context.startActivity(new Intent("android.intent.action.VIEW", uri));
                    }
                    break;
                case -1203215391:
                    if (type.equals("deleteDevice")) {
                        this.bluetooth.deleteDeviceAndFinish();
                        break;
                    }
                    break;
                case -1172322898:
                    if (type.equals("toLogin")) {
                        this.bluetooth.toLogin();
                        break;
                    }
                    break;
                case -1159899850:
                    if (type.equals("batteryUpdate")) {
                        this.bluetooth.onBatteryUpdate(arg.getPayload());
                        break;
                    }
                    break;
                case -983638536:
                    if (type.equals("navigateBack")) {
                        this.context.finish();
                        break;
                    }
                    break;
                case -934594754:
                    if (type.equals("rename")) {
                        BluetoothController bluetoothController = this.bluetooth;
                        String name = arg.getPayload().getName();
                        bluetoothController.rename(name != null ? name : "");
                        break;
                    }
                    break;
                case -904361400:
                    if (type.equals("reAuthentications")) {
                        this.ai.checkJoyAiAuthThenNotify();
                        break;
                    }
                    break;
                case -510974360:
                    if (type.equals("disconnectBluetoothDevice")) {
                        this.bluetooth.disconnect(arg.getPayload());
                        break;
                    }
                    break;
                case -502838835:
                    if (type.equals("updateDeviceInfo")) {
                        this.magic.connectBox(arg.getPayload().getInfo().getBoxMac());
                        break;
                    }
                    break;
                case 2993430:
                    if (type.equals("aiXF")) {
                        this.ai.dispatchXf(arg, this.postToWeb);
                        break;
                    }
                    break;
                case 138062884:
                    if (type.equals("earphoneOta")) {
                        this.ota.dispatchEarphone(arg, this.postToWeb);
                        break;
                    }
                    break;
                case 951525624:
                    if (type.equals("earphoneCaseChange")) {
                        this.magic.dispatch(arg);
                        break;
                    }
                    break;
                case 1223951742:
                    if (type.equals("earphoneDetailMessage")) {
                        BluetoothController bluetoothController2 = this.bluetooth;
                        String dataBuffer = arg.getPayload().getDataBuffer();
                        bluetoothController2.writeBuffer(dataBuffer != null ? dataBuffer : "");
                        break;
                    }
                    break;
                case 1270488759:
                    if (type.equals("tracking")) {
                        dispatchTracking(arg.getPayload());
                        break;
                    }
                    break;
                case 1336006763:
                    if (type.equals("webViewLog")) {
                        this.log.handleWebViewLog(arg);
                        break;
                    }
                    break;
                case 1769124758:
                    if (type.equals("aiAssistant")) {
                        if (!kotlin.jvm.internal.h.b(arg.getAction(), "requestMicPermission")) {
                            this.ai.dispatch(arg, this.postToWeb, new p(this, i3));
                        } else {
                            com.ugreen.common.utils.o oVar2 = this.permission;
                            oVar2.getClass();
                            int iG = com.ugreen.common.utils.n.f27696a.g("permission_mic_count");
                            boolean z10 = com.ugreen.common.l.f27667a;
                            Log.i("PermissionCoordinator", "countMic: " + iG);
                            RefactoredWebViewActivity refactoredWebViewActivity = oVar2.f27697a;
                            boolean zO = p055e0.b.o(refactoredWebViewActivity, "android.permission.RECORD_AUDIO");
                            if (iG < 1 || zO) {
                                dispatch$lambda$3(this, iG < 1);
                            } else {
                                dispatch$lambda$3(this, false);
                            }
                            p055e0.b.n(refactoredWebViewActivity, new String[]{"android.permission.RECORD_AUDIO"}, 1000);
                        }
                        break;
                    }
                    break;
                case 2005670501:
                    if (type.equals("logUpload")) {
                        this.log.logUpload(arg.getPayload().getStartTime(), arg.getPayload().getEndTime());
                        break;
                    }
                    break;
                case 2105862449:
                    if (type.equals("unpairBluetoothDevice")) {
                        this.bluetooth.unpair();
                        break;
                    }
                    break;
            }
        }
    }

    public final void onInitConnect(boolean isBle) {
        this.bluetooth.connectOrPair();
        sendConfig();
        this.magic.trySyncLastBoxAndConnect();
    }

    public final void toConnectDevice() {
        this.bluetooth.connectOrPair();
    }
}
