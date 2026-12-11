package com.ugreen.webview.refactor;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Base64;
import android.util.Log;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.model.ToWebBean;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.ProductsBean;
import com.ugreen.data.ResInfo;
import com.ugreen.data.Resources;
import com.ugreen.iot.R;
import com.ugreen.webview.PayloadBean;
import com.ugreen.webview.WebRepository;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import kotlin.text.x;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b$\u0010#J\u001d\u0010'\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b)\u0010\u001eJ\r\u0010*\u001a\u00020\u000f¢\u0006\u0004\b*\u0010\u0017J\r\u0010+\u001a\u00020\u000f¢\u0006\u0004\b+\u0010\u0017J\u0015\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\b¢\u0006\u0004\b-\u0010\u001aJ\r\u0010.\u001a\u00020\u000f¢\u0006\u0004\b.\u0010\u0017J\r\u0010/\u001a\u00020\u000f¢\u0006\u0004\b/\u0010\u0017J\r\u00100\u001a\u00020\u000f¢\u0006\u0004\b0\u0010\u0017J\u0015\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020\b¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u000f¢\u0006\u0004\b4\u0010\u0017J\r\u00105\u001a\u00020\u000f¢\u0006\u0004\b5\u0010\u0017J\r\u00106\u001a\u00020\u000f¢\u0006\u0004\b6\u0010\u0017J;\u0010<\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\b2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0:H\u0007¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010\u0017J\u000f\u0010?\u001a\u00020\u000fH\u0002¢\u0006\u0004\b?\u0010\u0017J\u000f\u0010@\u001a\u00020\u000fH\u0002¢\u0006\u0004\b@\u0010\u0017J\u0017\u0010B\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\nH\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\nH\u0002¢\u0006\u0004\bD\u0010CJ\u000f\u0010E\u001a\u00020\nH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u000fH\u0002¢\u0006\u0004\bG\u0010\u0017J\u000f\u0010H\u001a\u00020\u000fH\u0002¢\u0006\u0004\bH\u0010\u0017J\u000f\u0010I\u001a\u00020\u000fH\u0002¢\u0006\u0004\bI\u0010\u0017J\u0017\u0010J\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\bN\u0010CJ\u000f\u0010O\u001a\u00020\u000fH\u0002¢\u0006\u0004\bO\u0010\u0017J\u000f\u0010P\u001a\u00020\u000fH\u0002¢\u0006\u0004\bP\u0010\u0017J\u000f\u0010Q\u001a\u00020\u000fH\u0002¢\u0006\u0004\bQ\u0010\u0017J\u0017\u0010S\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020\bH\u0002¢\u0006\u0004\bS\u0010\u001aJ\u0017\u0010T\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020\bH\u0002¢\u0006\u0004\bT\u0010\u001aJ\u000f\u0010U\u001a\u00020\u000fH\u0002¢\u0006\u0004\bU\u0010\u0017J\u000f\u0010V\u001a\u00020\u000fH\u0002¢\u0006\u0004\bV\u0010\u0017J\u000f\u0010W\u001a\u00020\u000fH\u0002¢\u0006\u0004\bW\u0010\u0017J\u000f\u0010X\u001a\u00020\u000fH\u0002¢\u0006\u0004\bX\u0010\u0017J\u000f\u0010Y\u001a\u00020\u000fH\u0002¢\u0006\u0004\bY\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010ZR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010[R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\\R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010]R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010^R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010_R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010`R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001b\u0010h\u001a\u00020a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0017\u0010i\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bi\u0010]\u001a\u0004\bj\u0010\u0015R\u0017\u0010k\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bk\u0010]\u001a\u0004\bl\u0010\u0015R\u0014\u0010m\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010]R\u0014\u0010n\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR#\u0010t\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010e\u001a\u0004\br\u0010sR\u0016\u0010u\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010oR\u0014\u0010v\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\bv\u0010oR\u0018\u0010w\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010y\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010xR\u0016\u0010z\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010^R\u0014\u0010{\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b{\u0010oR\u0014\u0010}\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\"\u0010\u0081\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010\u0083\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010FR\u0016\u0010\u0085\u0001\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\u0015R\u0016\u0010\u0087\u0001\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u0015R\u0016\u0010\u0089\u0001\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u0015R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u008e\u0001"}, d2 = {"Lcom/ugreen/webview/refactor/BluetoothController;", "", "Landroid/app/Activity;", "activity", "Landroidx/lifecycle/C;", "lifecycleOwner", "Lcom/ugreen/webview/WebRepository;", "repository", "", "languageCode", "", "isShowPage", "Lcom/ugreen/webview/refactor/WebLogService;", "log", "Lkotlin/Function0;", "Lkotlin/m;", "syncBoxCallback", "onSppGiveUp", "<init>", "(Landroid/app/Activity;Landroidx/lifecycle/C;Lcom/ugreen/webview/WebRepository;Ljava/lang/String;ZLcom/ugreen/webview/refactor/WebLogService;Ldc/a;Ldc/a;)V", "getLanguageCode", "()Ljava/lang/String;", "connectOrPair", "()V", "dataBuffer", "writeBuffer", "(Ljava/lang/String;)V", "Lcom/ugreen/webview/PayloadBean;", "payload", "onBatteryUpdate", "(Lcom/ugreen/webview/PayloadBean;)V", "mac", "", "state", "btConnectStateUpdate", "(Ljava/lang/String;I)V", "bleConnectStateUpdate", "", "data", "sendBleData", "(Ljava/lang/String;[I)V", "disconnect", "unpair", "deleteDeviceAndFinish", "newName", "rename", "toLogin", "getInstructionsAndNotify", "finishFirstDeviceAddAttempt", "jsonString", "parseJsonString", "(Ljava/lang/String;)Z", "setTimeOutEvent", "removeCallbacksAndMessages", "bleUnEnableTip", "name", "path", "md5", "Lkotlin/Function1;", "otaStateCallback", "startEarphoneOta", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "addBleEnableListener", "gotoClassBand", "gotoConnectClass", "fromUserCommand", "blueToothConnect", "(Z)V", "markConnectStart", "gotoConnectSpp", "()Z", "startClassicSocket", "handleSppRetry", "sppConnectSuccess", "sendBTData", "([I)V", "notifyClassicState", "(I)V", "notifyBleState", "reportFirstDeviceAddState", "startBleNotify", "sendBatteryInfo", "json", "postInfo", "postBle", "notifyConnectFail", "handlerInit", "doHandler", "bleUnEnable", "getInstructions", "Landroid/app/Activity;", "Landroidx/lifecycle/C;", "Lcom/ugreen/webview/WebRepository;", "Ljava/lang/String;", "Z", "Lcom/ugreen/webview/refactor/WebLogService;", "Ldc/a;", "Lcom/tencent/mmkv/MMKV;", "curInfoMkv", "Lcom/tencent/mmkv/MMKV;", "envInfo$delegate", "Lkotlin/Lazy;", "getEnvInfo", "()Lcom/tencent/mmkv/MMKV;", "envInfo", "deviceType", "getDeviceType", "deviceName", "getDeviceName", "address", "classicState", "I", "", "uuidMap$delegate", "getUuidMap", "()Ljava/util/Map;", "uuidMap", "reConnectSppCount", "maxSppRetry", "lastClassicState", "Ljava/lang/Integer;", "lastBleState", "pendingUserConnect", "TIME_OUT_CODE", "", "TIME_OUT", "J", "Lcom/ugreen/common/j;", "Lcom/ugreen/webview/refactor/RefactoredWebViewActivity;", "handler", "Lcom/ugreen/common/j;", "isBle", "getSUUID", "sUUID", "getWUUID", "wUUID", "getNUUID", "nUUID", "Lcom/ugreen/track/b;", "getConnectTrackOptions", "()Lcom/ugreen/track/b;", "connectTrackOptions", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BluetoothController {
    private final long TIME_OUT;
    private final int TIME_OUT_CODE;
    private final Activity activity;
    private final String address;
    private final int classicState;
    private final MMKV curInfoMkv;
    private final String deviceName;
    private final String deviceType;

    /* JADX INFO: renamed from: envInfo$delegate, reason: from kotlin metadata */
    private final Lazy envInfo;
    private com.ugreen.common.j handler;
    private final boolean isShowPage;
    private final String languageCode;
    private Integer lastBleState;
    private Integer lastClassicState;
    private final C lifecycleOwner;
    private final WebLogService log;
    private final int maxSppRetry;
    private final p051dc.a onSppGiveUp;
    private boolean pendingUserConnect;
    private int reConnectSppCount;
    private final WebRepository repository;
    private final p051dc.a syncBoxCallback;

    /* JADX INFO: renamed from: uuidMap$delegate, reason: from kotlin metadata */
    private final Lazy uuidMap;

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.BluetoothController$getInstructions$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.BluetoothController$getInstructions$1", f = "BluetoothController.kt", l = {543}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $instructionSid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$instructionSid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return BluetoothController.this.new AnonymousClass1(this.$instructionSid, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ArrayList<ResInfo> resources;
            ResInfo resInfo;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                Zc.d dVar = L.f35055b;
                BluetoothController$getInstructions$1$result$1 bluetoothController$getInstructions$1$result$1 = new BluetoothController$getInstructions$1$result$1(BluetoothController.this, this.$instructionSid, null);
                this.label = 1;
                obj = D.N(dVar, bluetoothController$getInstructions$1$result$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            HttpResult httpResult = (HttpResult) obj;
            if (httpResult instanceof HttpResult.Success) {
                HttpResult.Success success = (HttpResult.Success) httpResult;
                Resources resources2 = (Resources) ((BaseResponse) success.getData()).getData();
                String url = (resources2 == null || (resources = resources2.getResources()) == null || (resInfo = resources.get(0)) == null) ? null : resInfo.getUrl();
                if (url != null && url.length() != 0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Resources resources3 = (Resources) ((BaseResponse) success.getData()).getData();
                    linkedHashMap.put("contentType", resources3 != null ? new Integer(resources3.getContentType()) : null);
                    linkedHashMap.put("booksUrl", url);
                    ToWebBean toWebBean = new ToWebBean("detail_update", linkedHashMap);
                    BluetoothController bluetoothController = BluetoothController.this;
                    String json = new Gson().toJson(toWebBean);
                    kotlin.jvm.internal.h.f(json, "toJson(...)");
                    bluetoothController.postInfo(json);
                }
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.BluetoothController$handleSppRetry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.BluetoothController$handleSppRetry$1", f = "BluetoothController.kt", l = {223}, m = "invokeSuspend")
    public static final class C17401 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $delayMs;
        int label;
        final /* synthetic */ BluetoothController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17401(long j, BluetoothController bluetoothController, Continuation<? super C17401> continuation) {
            super(2, continuation);
            this.$delayMs = j;
            this.this$0 = bluetoothController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new C17401(this.$delayMs, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                long j = this.$delayMs;
                this.label = 1;
                if (D.m(j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            this.this$0.startClassicSocket();
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((C17401) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.BluetoothController$startClassicSocket$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.BluetoothController$startClassicSocket$1", f = "BluetoothController.kt", l = {200}, m = "invokeSuspend")
    public static final class C17411 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.ugreen.webview.refactor.BluetoothController$startClassicSocket$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
        @Wb.c(c = "com.ugreen.webview.refactor.BluetoothController$startClassicSocket$1$1", f = "BluetoothController.kt", l = {}, m = "invokeSuspend")
        public static final class C01491 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ BluetoothController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01491(BluetoothController bluetoothController, Continuation<? super C01491> continuation) {
                super(2, continuation);
                this.this$0 = bluetoothController;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final kotlin.m invokeSuspend$lambda$0(BluetoothController bluetoothController, boolean z10) {
                if (z10) {
                    bluetoothController.sppConnectSuccess();
                } else {
                    bluetoothController.handleSppRetry();
                }
                return kotlin.m.f33901a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                return new C01491(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                Context applicationContext = this.this$0.activity.getApplicationContext();
                kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                J.c.p(applicationContext, this.this$0.address, this.this$0.getSUUID(), new e(this.this$0, 0));
                return kotlin.m.f33901a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
                return ((C01491) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
            }
        }

        public C17411(Continuation<? super C17411> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return BluetoothController.this.new C17411(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                Zc.d dVar = L.f35055b;
                C01491 c01491 = new C01491(BluetoothController.this, null);
                this.label = 1;
                if (D.N(dVar, c01491, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((C17411) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public /* synthetic */ BluetoothController(Activity activity, C c, WebRepository webRepository, String str, boolean z10, WebLogService webLogService, p051dc.a aVar, p051dc.a aVar2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, c, webRepository, str, z10, webLogService, aVar, (i3 & 128) != 0 ? new b(0) : aVar2);
    }

    private final void addBleEnableListener() {
        p102ha.a.c(new e(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m addBleEnableListener$lambda$3(BluetoothController bluetoothController, boolean z10) {
        bluetoothController.log.d("addBleEnableListener ble is enable: " + z10);
        if (!z10) {
            bluetoothController.bleUnEnableTip();
            bluetoothController.bleUnEnable();
        }
        return kotlin.m.f33901a;
    }

    private final void bleUnEnable() {
        notifyBleState(false);
        notifyConnectFail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bleUnEnableTip$lambda$14(BluetoothController bluetoothController) {
        Activity activity = bluetoothController.activity;
        String string = activity.getBaseContext().getString(R.string.ble_open);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        com.ugreen.common.utils.s.a(activity, string);
    }

    private final void blueToothConnect(boolean fromUserCommand) {
        boolean z10 = fromUserCommand || this.pendingUserConnect;
        if (z10) {
            this.pendingUserConnect = false;
        }
        this.log.d("blueToothConnect isBle: " + isBle() + ", userCommand: " + z10);
        markConnectStart(z10);
        if (gotoConnectSpp()) {
            return;
        }
        UUID uuid = p102ha.a.f30822a;
        if (p102ha.a.d(this.address)) {
            sendBatteryInfo();
            startBleNotify();
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mac", this.address);
        linkedHashMap.put("sUUID", getSUUID());
        linkedHashMap.put("nUUID", getNUUID());
        linkedHashMap.put("scan", Boolean.FALSE);
        we.d.b().e(new com.ugreen.common.c("con_ble", linkedHashMap, 4));
    }

    private final void doHandler() {
        this.log.d("doHandler time out...");
        notifyConnectFail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MMKV envInfo_delegate$lambda$1(BluetoothController bluetoothController) {
        return AbstractC1141j.i(bluetoothController.curInfoMkv.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
    }

    private final com.ugreen.track.b getConnectTrackOptions() {
        return new com.ugreen.track.b(this.deviceType, 6);
    }

    private final MMKV getEnvInfo() {
        return (MMKV) this.envInfo.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    private final void getInstructions() {
        Object next;
        String instructionEnSid;
        Object next2;
        String strJ = getEnvInfo().j(com.ugreen.common.g.f27659v, "");
        Type type = new TypeToken<ArrayList<ProductsBean>>() { // from class: com.ugreen.webview.refactor.BluetoothController$getInstructions$listType$1
        }.getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        ArrayList arrayList = (ArrayList) new Gson().fromJson(strJ, type);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (kotlin.jvm.internal.h.b(this.languageCode, "zh-Hans")) {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!kotlin.jvm.internal.h.b(((ProductsBean) next2).getProductName(), this.deviceType));
            ProductsBean productsBean = (ProductsBean) next2;
            if (productsBean != null) {
                instructionEnSid = productsBean.getInstructionZhSid();
            } else {
                instructionEnSid = null;
            }
        } else {
            Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!kotlin.jvm.internal.h.b(((ProductsBean) next).getProductName(), this.deviceType));
            ProductsBean productsBean2 = (ProductsBean) next;
            if (productsBean2 != null) {
                instructionEnSid = productsBean2.getInstructionEnSid();
            } else {
                instructionEnSid = null;
            }
        }
        if (instructionEnSid == null || instructionEnSid.length() == 0) {
            return;
        }
        D.A(A.h(this.lifecycleOwner), null, null, new AnonymousClass1(instructionEnSid, null), 3);
    }

    private final String getNUUID() {
        Object obj = getUuidMap().get("CHARACTERISTIC_RECEIVE");
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.String");
        return (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSUUID() {
        Map<?, ?> uuidMap;
        String str;
        if (isBle()) {
            uuidMap = getUuidMap();
            str = "BLESERVICE_ID";
        } else {
            uuidMap = getUuidMap();
            str = "SERVICE_ID";
        }
        Object obj = uuidMap.get(str);
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.String");
        return (String) obj;
    }

    private final Map<?, ?> getUuidMap() {
        return (Map) this.uuidMap.getValue();
    }

    private final String getWUUID() {
        Object obj = getUuidMap().get("CHARACTERISTIC_SEND");
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.String");
        return (String) obj;
    }

    private final void gotoClassBand() {
        String str = p128ja.k.f33531a;
        if (p128ja.k.k(this.activity, this.address)) {
            gotoConnectClass();
        } else {
            p128ja.k.g(this.activity, this.address, new r(1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m gotoClassBand$lambda$4(int i3) {
        return kotlin.m.f33901a;
    }

    private final void gotoConnectClass() {
        String str = p128ja.k.f33531a;
        boolean zM = p128ja.k.m(this.activity, this.address);
        Integer num = this.lastClassicState;
        if (num == null || num.intValue() != 0 || zM) {
            this.lastClassicState = 1;
            blueToothConnect(true);
        } else {
            if (this.pendingUserConnect) {
                markConnectStart(true);
            }
            com.ugreen.track.d.h(this.address);
            we.d.b().e(new com.ugreen.common.c("con_class", E.P(new Pair("mac", this.address)), 4));
        }
    }

    private final boolean gotoConnectSpp() {
        notifyClassicState(2);
        this.syncBoxCallback.invoke();
        if (isBle()) {
            return false;
        }
        startClassicSocket();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSppRetry() {
        int i3 = this.reConnectSppCount + 1;
        this.reConnectSppCount = i3;
        if (i3 <= this.maxSppRetry) {
            D.A(A.h(this.lifecycleOwner), null, null, new C17401(((long) i3) * 1000, this, null), 3);
        } else {
            this.log.d("SPP 重连超过上限，交还上层处理");
            com.ugreen.track.d.r(this.activity, this.address, false, getConnectTrackOptions());
            this.reConnectSppCount = 0;
            this.onSppGiveUp.invoke();
        }
    }

    private final void handlerInit() {
        Looper mainLooper = this.activity.getMainLooper();
        kotlin.jvm.internal.h.f(mainLooper, "getMainLooper(...)");
        Activity activity = this.activity;
        kotlin.jvm.internal.h.e(activity, "null cannot be cast to non-null type com.ugreen.webview.refactor.RefactoredWebViewActivity");
        this.handler = new com.ugreen.common.j(mainLooper, (RefactoredWebViewActivity) activity, new g(this, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m handlerInit$lambda$13(BluetoothController bluetoothController, RefactoredWebViewActivity refactoredWebViewActivity, Message msg) {
        kotlin.jvm.internal.h.g(refactoredWebViewActivity, "<unused var>");
        kotlin.jvm.internal.h.g(msg, "msg");
        if (msg.what == bluetoothController.TIME_OUT_CODE) {
            bluetoothController.doHandler();
        }
        return kotlin.m.f33901a;
    }

    private final boolean isBle() {
        Object obj = getUuidMap().get("ISBLE");
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) obj).booleanValue();
    }

    private final void markConnectStart(boolean fromUserCommand) {
        if (fromUserCommand) {
            if (isBle()) {
                com.ugreen.track.d.j(this.address);
                return;
            } else {
                com.ugreen.track.d.k(this.address);
                return;
            }
        }
        if (isBle()) {
            com.ugreen.track.d.e(this.address);
        } else {
            com.ugreen.track.d.g(this.address);
        }
    }

    private final void notifyBleState(boolean state) {
        if (!state) {
            com.ugreen.track.d.n(this.activity, this.address, false, new com.ugreen.track.a(this.deviceType, "8", 22));
        }
        String json = new Gson().toJson(new ToWebBean("ble_link_state", E.P(new Pair("ble_link_state", Boolean.valueOf(state)))));
        kotlin.jvm.internal.h.f(json, "toJson(...)");
        postInfo(json);
        reportFirstDeviceAddState();
    }

    private final void notifyClassicState(int state) {
        He.d dVar;
        if (state == 0 && !isBle()) {
            com.ugreen.track.d.r(this.activity, this.address, false, getConnectTrackOptions());
            V8.b bVar = J.c.f2842f;
            if (bVar != null && (dVar = bVar.f5357b) != null) {
                String address = ((BluetoothDevice) dVar.f2552a).getAddress();
                kotlin.jvm.internal.h.f(address, "getAddress(...)");
                J.c.s(address, (String) dVar.f2553b);
            }
        } else if (state == 0) {
            notifyBleState(false);
            UUID uuid = p102ha.a.f30822a;
            p102ha.a.a(this.address);
        }
        boolean zE = this.curInfoMkv.e(com.ugreen.common.g.f27625E, false);
        this.log.d("sendClassicState: " + state + ", isBleOta: " + zE + ", isBle: " + isBle());
        reportFirstDeviceAddState();
        if (isBle() && zE) {
            return;
        }
        if (state == 0) {
            p128ja.p.a();
        }
        this.log.d("sendClassicState: " + state + ", 通知经典连接状态...");
        String json = new Gson().toJson(new ToWebBean("bluetooth_link_state", E.P(new Pair("bluetooth_link_state", Integer.valueOf(state)))));
        kotlin.jvm.internal.h.f(json, "toJson(...)");
        postInfo(json);
    }

    private final void notifyConnectFail() {
        notifyClassicState(0);
        LinkedHashMap linkedHashMapS = androidx.media3.common.d.s("action", "connectState");
        linkedHashMapS.put("data", 1);
        String json = new Gson().toJson(new ToWebBean("aiAssistant", linkedHashMapS));
        kotlin.jvm.internal.h.f(json, "toJson(...)");
        postInfo(json);
    }

    private final void postBle(String json) {
        we.d.b().e(new com.ugreen.common.c("POST_BLE_TO_WEB", E.P(new Pair("json", json)), 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postInfo(String json) {
        we.d.b().e(new com.ugreen.common.c("POST_INFO_TO_WEB", E.P(new Pair("json", json)), 4));
    }

    private final void reportFirstDeviceAddState() {
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        boolean zBooleanValue;
        Object objM708constructorimpl3;
        if (kotlin.text.q.N0(this.address)) {
            return;
        }
        try {
            String str = p128ja.k.f33531a;
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(p128ja.k.m(this.activity, this.address)));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        boolean zBooleanValue2 = ((Boolean) objM708constructorimpl).booleanValue();
        boolean z10 = true;
        if (isBle()) {
            try {
                UUID uuid = p102ha.a.f30822a;
                if (!p102ha.a.d(this.address) || !p102ha.a.e(this.address)) {
                    z10 = false;
                }
                objM708constructorimpl2 = Result.m708constructorimpl(Boolean.valueOf(z10));
            } catch (Throwable th2) {
                objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th2));
            }
            Boolean bool2 = Boolean.FALSE;
            if (Result.m714isFailureimpl(objM708constructorimpl2)) {
                objM708constructorimpl2 = bool2;
            }
            zBooleanValue = ((Boolean) objM708constructorimpl2).booleanValue();
        } else {
            try {
                String mac = this.address;
                String uuid2 = getSUUID();
                kotlin.jvm.internal.h.g(mac, "mac");
                kotlin.jvm.internal.h.g(uuid2, "uuid");
                V8.b bVarC = V8.a.c(mac, uuid2);
                if (bVarC == null || !bVarC.d()) {
                    z10 = false;
                }
                objM708constructorimpl3 = Result.m708constructorimpl(Boolean.valueOf(z10));
            } catch (Throwable th3) {
                objM708constructorimpl3 = Result.m708constructorimpl(kotlin.f.a(th3));
            }
            Boolean bool3 = Boolean.FALSE;
            if (Result.m714isFailureimpl(objM708constructorimpl3)) {
                objM708constructorimpl3 = bool3;
            }
            zBooleanValue = ((Boolean) objM708constructorimpl3).booleanValue();
        }
        we.d.b().e(new com.ugreen.common.e(this.address, zBooleanValue2, zBooleanValue));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.ArrayList] */
    private final void sendBTData(int[] data) {
        ?? H2;
        kotlin.jvm.internal.h.g(data, "array");
        int length = data.length;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            bArr[i3] = (byte) (data[i3] & 255);
        }
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        Log.e("parseSendData", strEncodeToString);
        kotlin.jvm.internal.h.d(strEncodeToString);
        if (kotlin.text.q.z0(strEncodeToString, "3e7/", false)) {
            List<String> listSplit = new Regex("(?=3e7/)").split(strEncodeToString, 0);
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : listSplit) {
                if (!kotlin.text.q.N0((String) obj)) {
                    arrayList.add(obj);
                }
            }
            H2 = new ArrayList(u.h0(arrayList));
            for (String strConcat : arrayList) {
                if (!x.v0(strConcat, "3e7/", false)) {
                    strConcat = "3e7/".concat(strConcat);
                }
                H2.add(strConcat);
            }
        } else {
            H2 = kotlin.reflect.full.a.H(strEncodeToString);
        }
        int size = H2.size();
        String str = (String) kotlin.collections.s.E0(H2);
        if (str == null) {
            str = "";
        }
        Log.e("parseSendData", "segments size: " + size + ", str: " + str);
        Iterator it = H2.iterator();
        while (it.hasNext()) {
            ToWebBean toWebBean = new ToWebBean("fromUniApp", (String) it.next());
            Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
            this.log.d("sendBTData postData...");
            String json = gsonCreate.toJson(toWebBean);
            kotlin.jvm.internal.h.f(json, "toJson(...)");
            postBle(json);
        }
    }

    private final void sendBatteryInfo() {
        MMKV envInfo = getEnvInfo();
        String str = this.address;
        List list = com.ugreen.common.g.f27641a;
        String strJ = envInfo.j(str + com.ugreen.common.g.f27631K, "");
        String json = new Gson().toJson(new ToWebBean("battery_info", strJ != null ? strJ : ""));
        kotlin.jvm.internal.h.f(json, "toJson(...)");
        postInfo(json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sppConnectSuccess() {
        this.reConnectSppCount = 0;
        notifyBleState(true);
        com.ugreen.track.d.r(this.activity, this.address, true, getConnectTrackOptions());
        String mac = this.address;
        String uuid = getSUUID();
        e eVar = new e(this, 1);
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(uuid, "uuid");
        V8.b bVarC = V8.a.c(mac, uuid);
        if (bVarC != null) {
            bVarC.f5359e = eVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m sppConnectSuccess$lambda$5(BluetoothController bluetoothController, int[] data) {
        kotlin.jvm.internal.h.g(data, "data");
        bluetoothController.sendBTData(data);
        return kotlin.m.f33901a;
    }

    private final void startBleNotify() {
        UUID uuid = p102ha.a.f30822a;
        if (!p102ha.a.d(this.address) || !p102ha.a.e(this.address)) {
            p102ha.a.f(this.address, getSUUID(), getNUUID(), new e(this, 3));
        } else {
            notifyBleState(true);
            com.ugreen.track.d.n(this.activity, this.address, true, new com.ugreen.track.a(this.deviceType, "0", 22));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m startBleNotify$lambda$12(BluetoothController bluetoothController, boolean z10) {
        int i3 = 22;
        if (z10) {
            bluetoothController.notifyBleState(true);
            com.ugreen.track.d.n(bluetoothController.activity, bluetoothController.address, true, new com.ugreen.track.a(bluetoothController.deviceType, "0", i3));
        } else {
            com.ugreen.track.d.n(bluetoothController.activity, bluetoothController.address, false, new com.ugreen.track.a(bluetoothController.deviceType, "7", i3));
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startClassicSocket() {
        String str = p128ja.k.f33531a;
        boolean zO = p128ja.k.o(this.activity);
        this.log.d("startClassicSocket isBleEnable: " + zO + ", spp address: " + this.address + ", sUUID: " + getSUUID());
        if (zO && this.isShowPage) {
            String mac = this.address;
            String uuid = getSUUID();
            kotlin.jvm.internal.h.g(mac, "mac");
            kotlin.jvm.internal.h.g(uuid, "uuid");
            V8.b bVarC = V8.a.c(mac, uuid);
            if (bVarC == null || !bVarC.d()) {
                D.A(A.h(this.lifecycleOwner), null, null, new C17411(null), 3);
            } else {
                sppConnectSuccess();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m startEarphoneOta$lambda$17(BluetoothController bluetoothController, Function1 function1, int i3) {
        bluetoothController.log.d("onStartFirmwareUpdate progress: " + i3);
        if (-1 == i3) {
            function1.invoke(Boolean.FALSE);
            bluetoothController.curInfoMkv.n(com.ugreen.common.g.f27625E, false);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("uplodaProgress", Integer.valueOf(i3));
            linkedHashMap.put("uploadState", 2);
            String json = new Gson().toJson(new ToWebBean("earphone_ota", linkedHashMap));
            kotlin.jvm.internal.h.f(json, "toJson(...)");
            bluetoothController.postInfo(json);
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m startEarphoneOta$lambda$18(BluetoothController bluetoothController, Function1 function1, int i3) {
        LinkedHashMap linkedHashMapS = androidx.media3.common.d.s("uplodaProgress", "100");
        linkedHashMapS.put("uploadState", Integer.valueOf(i3));
        String json = new Gson().toJson(new ToWebBean("earphone_ota", linkedHashMapS));
        kotlin.jvm.internal.h.f(json, "toJson(...)");
        bluetoothController.postInfo(json);
        if (i3 == 0) {
            p128ja.p.a();
        }
        function1.invoke(Boolean.FALSE);
        bluetoothController.curInfoMkv.n(com.ugreen.common.g.f27625E, false);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public static final Map uuidMap_delegate$lambda$2(BluetoothController bluetoothController) {
        Object obj = com.ugreen.common.a.f27541a.get("Earphone");
        kotlin.jvm.internal.h.d(obj);
        Map map = (Map) obj;
        Object obj2 = map.get(map.containsKey(bluetoothController.deviceType) ? bluetoothController.deviceType : "default");
        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        return (Map) obj2;
    }

    public final void bleConnectStateUpdate(String mac, int state) {
        kotlin.jvm.internal.h.g(mac, "mac");
        if (mac.equals(this.address)) {
            WebLogService webLogService = this.log;
            String str = this.address;
            Integer num = this.lastBleState;
            StringBuilder sbQ = D0.c.q("蓝牙连接状态改变 ", state, str, "-", ", lastBleState: ");
            sbQ.append(num);
            webLogService.d(sbQ.toString());
            Integer num2 = this.lastBleState;
            if (num2 != null && state == num2.intValue()) {
                return;
            }
            this.lastBleState = Integer.valueOf(state);
            if (state == 5) {
                startBleNotify();
            }
            if (state == 0) {
                notifyBleState(false);
            }
        }
    }

    public final void bleUnEnableTip() {
        this.activity.runOnUiThread(new h(this, 2));
    }

    public final void btConnectStateUpdate(String mac, int state) {
        Integer num;
        Integer num2;
        kotlin.jvm.internal.h.g(mac, "mac");
        if (mac.equals(this.address)) {
            this.log.d("onEvent 经典 state " + state + ", lastClassicState: " + this.lastClassicState);
            if ((isBle() && state == 1) || (num = this.lastClassicState) == null || state != num.intValue()) {
                this.lastClassicState = Integer.valueOf(state);
                com.ugreen.track.d.o(this.activity, this.address, state == 1, getConnectTrackOptions());
                if (state == 1) {
                    blueToothConnect(false);
                    return;
                } else {
                    notifyClassicState(0);
                    return;
                }
            }
            if (state == 0) {
                com.ugreen.track.d.o(this.activity, this.address, false, getConnectTrackOptions());
                notifyClassicState(0);
            } else if (state == 1 && (num2 = this.lastClassicState) != null && state == num2.intValue()) {
                blueToothConnect(false);
            }
        }
    }

    public final void connectOrPair() {
        String str = p128ja.k.f33531a;
        if (!p128ja.k.o(this.activity)) {
            this.log.d("addBleEnableListener 11111111111111");
            bleUnEnable();
            return;
        }
        this.pendingUserConnect = true;
        this.log.d("toConnectDevice lastClassicState: " + this.lastClassicState + ", isBle: " + isBle() + ", address: " + this.address);
        gotoClassBand();
    }

    public final void deleteDeviceAndFinish() {
        we.d.b().e(new com.ugreen.common.c("device_delete", E.P(new Pair("mac", this.address), new Pair("deviceName", this.deviceType)), 4));
        Activity activity = this.activity;
        RefactoredWebViewActivity refactoredWebViewActivity = activity instanceof RefactoredWebViewActivity ? (RefactoredWebViewActivity) activity : null;
        if (refactoredWebViewActivity != null) {
            refactoredWebViewActivity.finish();
        }
    }

    public final void disconnect(PayloadBean payload) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mac", this.address);
        if (payload == null) {
            we.d.b().e(new com.ugreen.common.c("dis_class", linkedHashMap, 4));
            notifyClassicState(0);
        } else if (kotlin.jvm.internal.h.b(payload.isLink(), Boolean.TRUE)) {
            if (isBle()) {
                this.curInfoMkv.n(com.ugreen.common.g.f27625E, true);
            } else {
                this.curInfoMkv.n(com.ugreen.common.g.f27625E, false);
            }
        }
        if (isBle()) {
            we.d.b().e(new com.ugreen.common.c("dis_ble", linkedHashMap, 4));
            notifyBleState(false);
        }
    }

    public final void finishFirstDeviceAddAttempt() {
        String str = this.address;
        if (kotlin.text.q.N0(str)) {
            str = null;
        }
        if (str != null) {
            we.d.b().e(new com.ugreen.common.d(str));
        }
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final void getInstructionsAndNotify() {
        getInstructions();
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public final void onBatteryUpdate(PayloadBean payload) {
        String json = new Gson().toJson(payload);
        this.log.d("batteryUpdate json: " + json);
        if ((payload != null ? payload.getBattery() : null) == null || payload.getRight_battery() == null || payload.getBox_battery() == null) {
            return;
        }
        if (new p119ic.i(0, 100, 1).contains(payload.getBattery().intValue()) || new p119ic.i(0, 100, 1).contains(payload.getRight_battery().intValue()) || new p119ic.i(0, 100, 1).contains(payload.getBox_battery().intValue())) {
            removeCallbacksAndMessages();
            getEnvInfo().m(this.address + com.ugreen.common.g.f27631K, json);
            we.d.b().e(new com.ugreen.common.c("connect_success", E.P(new Pair("mac", this.address)), 4));
        }
    }

    public final boolean parseJsonString(String jsonString) {
        kotlin.jvm.internal.h.g(jsonString, "jsonString");
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            int i3 = jSONObject.getInt(az.f24045Z);
            int i10 = jSONObject.getInt("right_battery");
            this.log.d("parseJsonString battery: " + i3 + ", rightBattery: " + i10);
            if (i3 < 0 || i3 >= 101) {
                return i10 >= 0 && i10 < 101;
            }
            return true;
        } catch (Exception e10) {
            this.log.d("parseJsonString 解析JSON失败: " + e10.getMessage());
            return false;
        }
    }

    public final void removeCallbacksAndMessages() {
        com.ugreen.common.j jVar = this.handler;
        if (jVar != null) {
            jVar.removeCallbacksAndMessages(null);
        }
    }

    public final void rename(String newName) {
        kotlin.jvm.internal.h.g(newName, "newName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mac", this.address);
        linkedHashMap.put("name", newName);
        we.d.b().e(new com.ugreen.common.c("device_rename", linkedHashMap, 4));
    }

    public final void sendBleData(String mac, int[] data) {
        kotlin.jvm.internal.h.g(mac, "mac");
        kotlin.jvm.internal.h.g(data, "data");
        if (mac.equals(this.address)) {
            sendBTData(data);
        }
    }

    public final void setTimeOutEvent() {
        com.ugreen.common.j jVar = this.handler;
        Message messageObtainMessage = jVar != null ? jVar.obtainMessage() : null;
        if (messageObtainMessage != null) {
            messageObtainMessage.what = this.TIME_OUT_CODE;
        }
        com.ugreen.common.j jVar2 = this.handler;
        if (jVar2 != null) {
            kotlin.jvm.internal.h.d(messageObtainMessage);
            jVar2.sendMessageDelayed(messageObtainMessage, this.TIME_OUT);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    public final void startEarphoneOta(String name, String path, String md5, final Function1 otaStateCallback) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(path, "path");
        kotlin.jvm.internal.h.g(md5, "md5");
        kotlin.jvm.internal.h.g(otaStateCallback, "otaStateCallback");
        Pair pair = (Pair) com.ugreen.common.a.f27542b.get(name);
        final int i3 = 0;
        int iIntValue = pair != null ? ((Number) pair.getSecond()).intValue() : 0;
        String strA = com.ugreen.common.a.a(name);
        Lazy lazy = p128ja.p.f33566a;
        final int i10 = 1;
        p128ja.p.b(this.activity, this.address, iIntValue, strA, path, md5, "3.0.0", new Function1(this) { // from class: com.ugreen.webview.refactor.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BluetoothController f29960b;

            {
                this.f29960b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i11 = i3;
                int iIntValue2 = ((Integer) obj).intValue();
                switch (i11) {
                    case 0:
                        return BluetoothController.startEarphoneOta$lambda$17(this.f29960b, otaStateCallback, iIntValue2);
                    default:
                        return BluetoothController.startEarphoneOta$lambda$18(this.f29960b, otaStateCallback, iIntValue2);
                }
            }
        }, new Function1(this) { // from class: com.ugreen.webview.refactor.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BluetoothController f29960b;

            {
                this.f29960b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i11 = i10;
                int iIntValue2 = ((Integer) obj).intValue();
                switch (i11) {
                    case 0:
                        return BluetoothController.startEarphoneOta$lambda$17(this.f29960b, otaStateCallback, iIntValue2);
                    default:
                        return BluetoothController.startEarphoneOta$lambda$18(this.f29960b, otaStateCallback, iIntValue2);
                }
            }
        });
    }

    public final void toLogin() {
        we.d.b().e(new com.ugreen.common.c("intent_to_login", null, 6));
    }

    public final void unpair() {
        LinkedList linkedList;
        LinkedHashMap linkedHashMap;
        String str = p128ja.k.f33531a;
        String str2 = this.address;
        if (p128ja.k.f33534e == null || str2 == null || str2.length() == 0) {
            return;
        }
        for (BluetoothDevice bluetoothDevice : p128ja.k.c(p128ja.k.f33534e)) {
            if (x.n0(bluetoothDevice.getAddress(), str2, true)) {
                try {
                    Method method = bluetoothDevice.getClass().getMethod("removeBond", null);
                    kotlin.jvm.internal.h.f(method, "getMethod(...)");
                    method.invoke(bluetoothDevice, null);
                    p128ja.k.p("unpairDeviceByMac Device unpaired: " + str2);
                    p128ja.a aVar = p128ja.k.f33532b;
                    if (aVar != null && (linkedHashMap = aVar.f33504d) != null) {
                    }
                    p128ja.a aVar2 = p128ja.k.f33532b;
                    if (aVar2 == null || (linkedList = aVar2.c) == null) {
                        return;
                    }
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((p051dc.o) it.next()).invoke(str2, 0, Boolean.FALSE);
                        String str3 = p128ja.k.f33531a;
                        p128ja.k.p("onConnectStateChanged after unpair");
                    }
                    return;
                } catch (Exception e10) {
                    p128ja.k.p("unpairDeviceByMac Failed: " + e10.getMessage());
                    return;
                }
            }
        }
    }

    public final void writeBuffer(String dataBuffer) {
        kotlin.jvm.internal.h.g(dataBuffer, "dataBuffer");
        try {
            String strJ = F0.a.j(java.util.Base64.getDecoder().decode(dataBuffer));
            this.log.d("writeBufferToBT earphoneDetailMessage decoder: ".concat(strJ));
            if (isBle()) {
                UUID uuid = p102ha.a.f30822a;
                p102ha.a.h(this.address, F0.a.I(strJ), UUID.fromString(getSUUID()), UUID.fromString(getWUUID()));
            } else {
                J.c.h0(this.address, getSUUID(), F0.a.I(strJ));
            }
            Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            Result.m708constructorimpl(kotlin.f.a(th));
        }
    }

    public BluetoothController(Activity activity, C lifecycleOwner, WebRepository repository, String languageCode, boolean z10, WebLogService log, p051dc.a syncBoxCallback, p051dc.a onSppGiveUp) {
        int i3;
        final int i10 = 1;
        kotlin.jvm.internal.h.g(activity, "activity");
        kotlin.jvm.internal.h.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.h.g(repository, "repository");
        kotlin.jvm.internal.h.g(languageCode, "languageCode");
        kotlin.jvm.internal.h.g(log, "log");
        kotlin.jvm.internal.h.g(syncBoxCallback, "syncBoxCallback");
        kotlin.jvm.internal.h.g(onSppGiveUp, "onSppGiveUp");
        this.activity = activity;
        this.lifecycleOwner = lifecycleOwner;
        this.repository = repository;
        this.languageCode = languageCode;
        this.isShowPage = z10;
        this.log = log;
        this.syncBoxCallback = syncBoxCallback;
        this.onSppGiveUp = onSppGiveUp;
        this.curInfoMkv = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        final int i11 = 0;
        this.envInfo = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.webview.refactor.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BluetoothController f29962b;

            {
                this.f29962b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return BluetoothController.envInfo_delegate$lambda$1(this.f29962b);
                    default:
                        return BluetoothController.uuidMap_delegate$lambda$2(this.f29962b);
                }
            }
        });
        String stringExtra = activity.getIntent().getStringExtra("type");
        this.deviceType = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = activity.getIntent().getStringExtra("name");
        this.deviceName = stringExtra2 == null ? "" : stringExtra2;
        String stringExtra3 = activity.getIntent().getStringExtra("address");
        String str = stringExtra3 != null ? stringExtra3 : "";
        this.address = str;
        int intExtra = activity.getIntent().getIntExtra("classicState", 0);
        this.classicState = intExtra;
        this.uuidMap = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.webview.refactor.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BluetoothController f29962b;

            {
                this.f29962b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return BluetoothController.envInfo_delegate$lambda$1(this.f29962b);
                    default:
                        return BluetoothController.uuidMap_delegate$lambda$2(this.f29962b);
                }
            }
        });
        this.maxSppRetry = 5;
        this.TIME_OUT_CODE = 3000;
        this.TIME_OUT = 30000L;
        if (intExtra == 1) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        this.lastClassicState = i3;
        if (((ArrayList) J5.d.f2913a.f2920g).contains(str)) {
            this.lastClassicState = 1;
        }
        addBleEnableListener();
        handlerInit();
    }
}
