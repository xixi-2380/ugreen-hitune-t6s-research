package com.ugreen.webview.refactor;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.activity.A;
import androidx.appcompat.widget.d1;
import androidx.fragment.app.M;
import androidx.p011lifecycle.C0963v;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.model.ToWebBean;
import com.ugreen.webview.WebEvent;
import com.ugreen.webview.WebRepository;
import com.ugreen.webview.databinding.ActivityWebviewBinding;
import com.yalantis.ucrop.UCrop;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.text.Regex;
import kotlin.text.x;
import kotlinx.coroutines.D;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\u0018\u0000 e2\u00020\u0001:\u0002efB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J)\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0015¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b-\u0010$J\u0011\u0010.\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b.\u0010$J\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010\u0003J\u000f\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010\u0003J\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010\u0003R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00109R\u0016\u0010D\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u0016\u0010E\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010BR\u0016\u0010%\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010]\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006i²\u0006\u0014\u0010h\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030g8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/ugreen/webview/refactor/RefactoredWebViewActivity;", "Landroidx/fragment/app/M;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/m;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onStop", "Lcom/ugreen/common/c;", "event", "onEvent", "(Lcom/ugreen/common/c;)V", "onBackPressed", "onDestroy", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "setLanguage", "deviceType", "initData", "(Ljava/lang/String;)V", "loadWasm", "()Ljava/lang/String;", "pageType", "buildStartUrl", "(I)Ljava/lang/String;", "Lcom/ugreen/webview/refactor/RefactoredWebViewActivity$WebViewUrlDecision;", "decideWebViewBaseUrl", "()Lcom/ugreen/webview/refactor/RefactoredWebViewActivity$WebViewUrlDecision;", "getWebViewMajorVersion", "()Ljava/lang/Integer;", "getCurrentWebViewPackageVersion", "getWebViewUserAgentVersion", "handleBackPressed", "addOnBackPressedDispatcher", "normalizeLanguage", "Lcom/ugreen/webview/databinding/ActivityWebviewBinding;", "binding", "Lcom/ugreen/webview/databinding/ActivityWebviewBinding;", "Lcom/tencent/mmkv/MMKV;", "curInfoMkv", "Lcom/tencent/mmkv/MMKV;", "mLanguageCode", "Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/WebView;", "Lcom/ugreen/webview/WebRepository;", "repository", "Lcom/ugreen/webview/WebRepository;", "", "isBle", "Z", "sUUID", "isStartOta", "isShowPage", "I", "Lcom/ugreen/webview/refactor/WebViewUiManager;", "webViewUiManager", "Lcom/ugreen/webview/refactor/WebViewUiManager;", "Lcom/ugreen/webview/refactor/WebJsBridge;", "jsBridge", "Lcom/ugreen/webview/refactor/WebJsBridge;", "Lcom/ugreen/webview/refactor/WebCommandDispatcher;", "commandDispatcher", "Lcom/ugreen/webview/refactor/WebCommandDispatcher;", "Lcom/ugreen/webview/refactor/BluetoothController;", "bluetoothController", "Lcom/ugreen/webview/refactor/BluetoothController;", "Lcom/ugreen/webview/refactor/AiAssistantController;", "aiAssistantController", "Lcom/ugreen/webview/refactor/AiAssistantController;", "Lcom/ugreen/webview/refactor/OtaUpdateController;", "otaUpdateController", "Lcom/ugreen/webview/refactor/OtaUpdateController;", "Lcom/ugreen/webview/refactor/MagicBoxController;", "magicBoxController", "Lcom/ugreen/webview/refactor/MagicBoxController;", "Lcom/ugreen/webview/refactor/NetworkStateController;", "networkStateController", "Lcom/ugreen/webview/refactor/NetworkStateController;", "Lcom/ugreen/webview/refactor/WebLogService;", "webLogService", "Lcom/ugreen/webview/refactor/WebLogService;", "Lcom/ugreen/common/utils/o;", "permissionCoordinator", "Lcom/ugreen/common/utils/o;", "Companion", "WebViewUrlDecision", "", "uuidMap", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefactoredWebViewActivity extends M {
    private static final String WEBVIEW_URL_LEGACY = "file:///android_asset/static/device/index-legacy.html";
    private static final String WEBVIEW_URL_MODERN = "file:///android_asset/static/device/index.html";
    private static final int WEBVIEW_VERSION_THRESHOLD = 100;
    private AiAssistantController aiAssistantController;
    private ActivityWebviewBinding binding;
    private BluetoothController bluetoothController;
    private WebCommandDispatcher commandDispatcher;
    private final MMKV curInfoMkv;
    private boolean isBle;
    private boolean isShowPage;
    private boolean isStartOta;
    private WebJsBridge jsBridge;
    private String mLanguageCode;
    private MagicBoxController magicBoxController;
    private NetworkStateController networkStateController;
    private OtaUpdateController otaUpdateController;
    private int pageType;
    private com.ugreen.common.utils.o permissionCoordinator;
    private WebRepository repository;
    private String sUUID;
    private WebLogService webLogService;
    private WebView webView;
    private WebViewUiManager webViewUiManager;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/ugreen/webview/refactor/RefactoredWebViewActivity$WebViewUrlDecision;", "", "baseUrl", "", "useModernWebView", "", "webViewMajorVersion", "", "reason", "<init>", "(Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "getUseModernWebView", "()Z", "getWebViewMajorVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReason", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;)Lcom/ugreen/webview/refactor/RefactoredWebViewActivity$WebViewUrlDecision;", "equals", "other", "hashCode", "toString", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WebViewUrlDecision {
        private final String baseUrl;
        private final String reason;
        private final boolean useModernWebView;
        private final Integer webViewMajorVersion;

        public WebViewUrlDecision(String baseUrl, boolean z10, Integer num, String reason) {
            kotlin.jvm.internal.h.g(baseUrl, "baseUrl");
            kotlin.jvm.internal.h.g(reason, "reason");
            this.baseUrl = baseUrl;
            this.useModernWebView = z10;
            this.webViewMajorVersion = num;
            this.reason = reason;
        }

        public static /* synthetic */ WebViewUrlDecision copy$default(WebViewUrlDecision webViewUrlDecision, String str, boolean z10, Integer num, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = webViewUrlDecision.baseUrl;
            }
            if ((i3 & 2) != 0) {
                z10 = webViewUrlDecision.useModernWebView;
            }
            if ((i3 & 4) != 0) {
                num = webViewUrlDecision.webViewMajorVersion;
            }
            if ((i3 & 8) != 0) {
                str2 = webViewUrlDecision.reason;
            }
            return webViewUrlDecision.copy(str, z10, num, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getUseModernWebView() {
            return this.useModernWebView;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getWebViewMajorVersion() {
            return this.webViewMajorVersion;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final WebViewUrlDecision copy(String baseUrl, boolean useModernWebView, Integer webViewMajorVersion, String reason) {
            kotlin.jvm.internal.h.g(baseUrl, "baseUrl");
            kotlin.jvm.internal.h.g(reason, "reason");
            return new WebViewUrlDecision(baseUrl, useModernWebView, webViewMajorVersion, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WebViewUrlDecision)) {
                return false;
            }
            WebViewUrlDecision webViewUrlDecision = (WebViewUrlDecision) other;
            return kotlin.jvm.internal.h.b(this.baseUrl, webViewUrlDecision.baseUrl) && this.useModernWebView == webViewUrlDecision.useModernWebView && kotlin.jvm.internal.h.b(this.webViewMajorVersion, webViewUrlDecision.webViewMajorVersion) && kotlin.jvm.internal.h.b(this.reason, webViewUrlDecision.reason);
        }

        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final String getReason() {
            return this.reason;
        }

        public final boolean getUseModernWebView() {
            return this.useModernWebView;
        }

        public final Integer getWebViewMajorVersion() {
            return this.webViewMajorVersion;
        }

        public int hashCode() {
            int iE = d1.e(this.baseUrl.hashCode() * 31, 31, this.useModernWebView);
            Integer num = this.webViewMajorVersion;
            return this.reason.hashCode() + ((iE + (num == null ? 0 : num.hashCode())) * 31);
        }

        public String toString() {
            String str = this.baseUrl;
            boolean z10 = this.useModernWebView;
            Integer num = this.webViewMajorVersion;
            String str2 = this.reason;
            StringBuilder sbP = androidx.media3.common.d.p("WebViewUrlDecision(baseUrl=", str, ", useModernWebView=", z10, ", webViewMajorVersion=");
            sbP.append(num);
            sbP.append(", reason=");
            sbP.append(str2);
            sbP.append(")");
            return sbP.toString();
        }
    }

    public RefactoredWebViewActivity() {
        MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        this.curInfoMkv = mmkvB;
        this.mLanguageCode = mmkvB.j(com.ugreen.common.g.f27622B, "zh-Hans");
        this.sUUID = "";
        this.isShowPage = true;
    }

    private final void addOnBackPressedDispatcher() {
        getOnBackPressedDispatcher().a(this, new A() { // from class: com.ugreen.webview.refactor.RefactoredWebViewActivity.addOnBackPressedDispatcher.1
            {
                super(true);
            }

            @Override // androidx.activity.A
            public void handleOnBackPressed() {
                RefactoredWebViewActivity.this.handleBackPressed();
            }
        });
    }

    private final String buildStartUrl(int pageType) throws Throwable {
        Throwable th;
        boolean z10;
        boolean z11;
        boolean jsonString;
        String strH;
        WebViewUrlDecision webViewUrlDecisionDecideWebViewBaseUrl = decideWebViewBaseUrl();
        String baseUrl = webViewUrlDecisionDecideWebViewBaseUrl.getBaseUrl();
        WebLogService webLogService = this.webLogService;
        if (webLogService == null) {
            kotlin.jvm.internal.h.n("webLogService");
            throw null;
        }
        webLogService.d("buildStartUrl: sdk=" + Build.VERSION.SDK_INT + ", webViewMajorVersion=" + webViewUrlDecisionDecideWebViewBaseUrl.getWebViewMajorVersion() + ", useModernWebView=" + webViewUrlDecisionDecideWebViewBaseUrl.getUseModernWebView() + ", reason=" + webViewUrlDecisionDecideWebViewBaseUrl.getReason() + ", baseUrl=" + baseUrl);
        MMKV mmkvI = AbstractC1141j.i(this.curInfoMkv.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
        String stringExtra = getIntent().getStringExtra("type");
        String str = "";
        String str2 = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = getIntent().getStringExtra("name");
        String str3 = stringExtra2 == null ? "" : stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("address");
        String str4 = stringExtra3 == null ? "" : stringExtra3;
        int intExtra = getIntent().getIntExtra("cleanType", 0);
        String str5 = "#/earphone/index/equipment";
        if (pageType == 1) {
            String strJ = this.curInfoMkv.j("userId", "");
            if (strJ != null && strJ.length() != 0) {
                if (intExtra == 1) {
                    WebView webView = this.webView;
                    if (webView != null) {
                        webView.setVisibility(8);
                    }
                    StringBuilder sbO = androidx.media3.common.d.o("direct=1&userID=", strJ, "&platform=android&language=", this.mLanguageCode, "&clean=");
                    sbO.append(intExtra);
                    strH = sbO.toString();
                } else {
                    strH = androidx.media3.common.d.h("direct=1&userID=", strJ, "&platform=android&language=", this.mLanguageCode);
                }
                str = strH;
                str5 = "#/earphone/ai-assistant/ai-recording-recording";
            }
        } else {
            boolean z12 = getIntent().getIntExtra("classicState", 0) == 1;
            try {
                if (((ArrayList) J5.d.f2913a.f2920g).contains(str4)) {
                    z12 = true;
                }
                th = null;
            } catch (Throwable th2) {
                WebLogService webLogService2 = this.webLogService;
                if (webLogService2 == null) {
                    kotlin.jvm.internal.h.n("webLogService");
                    throw null;
                }
                th = null;
                webLogService2.d("buildStartUrl: read classic connectedMacs failed: " + th2.getMessage());
            }
            try {
                z10 = p102ha.a.d(str4) && p102ha.a.e(str4);
                if (!this.isBle) {
                    String uuid = this.sUUID;
                    kotlin.jvm.internal.h.g(uuid, "uuid");
                    V8.b bVarC = V8.a.c(str4, uuid);
                    z10 = bVarC != null && bVarC.d();
                }
            } catch (Throwable th3) {
                WebLogService webLogService3 = this.webLogService;
                if (webLogService3 == null) {
                    kotlin.jvm.internal.h.n("webLogService");
                    throw th;
                }
                webLogService3.d("buildStartUrl: check ble/spp state failed: " + th3.getMessage());
            }
            if (!z10) {
                z12 = false;
            }
            int i3 = z12 ? 2 : 0;
            String str6 = this.mLanguageCode;
            Charset charset = StandardCharsets.UTF_8;
            String strEncode = URLEncoder.encode(str2, charset.toString());
            String strEncode2 = URLEncoder.encode(str3, charset.toString());
            String str7 = p128ja.k.f33531a;
            boolean zO = p128ja.k.o(this);
            String strJ2 = this.curInfoMkv.j("userId", "");
            String strEncode3 = URLEncoder.encode(str4, charset.toString());
            boolean zContains = com.ugreen.common.a.f27547h.contains(str2);
            boolean z13 = z12;
            StringBuilder sbO2 = androidx.media3.common.d.o("language=", str6, "&locale_name=", strEncode, "&platform=android&device_name=");
            sbO2.append(strEncode2);
            sbO2.append("&phoneBleName=&bluetoothIsOpen=");
            sbO2.append(zO);
            sbO2.append("&userID=");
            D0.c.v(i3, strJ2, "&bluetooth_link_state=", "&ble_link_state=", sbO2);
            sbO2.append(z10);
            sbO2.append("&mac=");
            sbO2.append(strEncode3);
            sbO2.append("&isXfAi=");
            sbO2.append(zContains);
            String string = sbO2.toString();
            String strI = this.curInfoMkv.i(str4.concat("box_mac"));
            if (strI == null || strI.length() == 0) {
                z11 = false;
            } else {
                MMKV mmkv = this.curInfoMkv;
                String str8 = com.ugreen.common.g.f27630J;
                z11 = false;
                boolean zE = mmkv.e(strI + str8, false);
                string = string + "&boxMac=" + URLEncoder.encode(strI, charset.toString()) + "&readUserGuide=" + zE;
                this.curInfoMkv.n(strI + str8, true);
            }
            String strJ3 = mmkvI.j(str4 + com.ugreen.common.g.f27631K, "");
            if (((this.isBle && z10) || (z13 && z10)) && strJ3 != null && strJ3.length() != 0) {
                string = androidx.compose.foundation.text.o.o(string, "&battery=", strJ3);
            }
            BluetoothController bluetoothController = this.bluetoothController;
            if (bluetoothController != null) {
                jsonString = bluetoothController.parseJsonString(strJ3 != null ? strJ3 : "");
            } else {
                jsonString = z11;
            }
            if (jsonString || z10) {
                BluetoothController bluetoothController2 = this.bluetoothController;
                if (bluetoothController2 != null) {
                    bluetoothController2.removeCallbacksAndMessages();
                }
            } else {
                BluetoothController bluetoothController3 = this.bluetoothController;
                if (bluetoothController3 != null) {
                    bluetoothController3.setTimeOutEvent();
                }
            }
            str = string;
            str5 = "#/earphone/index/equipment";
        }
        return D0.c.l(baseUrl, str5, "?", str);
    }

    private final WebViewUrlDecision decideWebViewBaseUrl() {
        boolean z10;
        Integer webViewMajorVersion = getWebViewMajorVersion();
        String str = WEBVIEW_URL_LEGACY;
        if (webViewMajorVersion != null) {
            z10 = webViewMajorVersion.intValue() > 100;
            if (z10) {
                str = WEBVIEW_URL_MODERN;
            }
            return new WebViewUrlDecision(str, z10, webViewMajorVersion, "webview-version");
        }
        z10 = Build.VERSION.SDK_INT < 31;
        boolean z11 = !z10;
        if (!z10) {
            str = WEBVIEW_URL_MODERN;
        }
        return new WebViewUrlDecision(str, z11, null, "sdk-fallback");
    }

    private final String getCurrentWebViewPackageVersion() {
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        if (Build.VERSION.SDK_INT < 26) {
            String[] strArr = {"com.android.chrome", "com.google.android.webview", "com.android.webview", "com.huawei.webview"};
            for (int i3 = 0; i3 < 4; i3++) {
                try {
                    objM708constructorimpl2 = Result.m708constructorimpl(getPackageManager().getPackageInfo(strArr[i3], 0).versionName);
                } catch (Throwable th) {
                    objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th));
                }
                if (Result.m714isFailureimpl(objM708constructorimpl2)) {
                    objM708constructorimpl2 = null;
                }
                String str = (String) objM708constructorimpl2;
                if (str != null && str.length() != 0) {
                    return str;
                }
            }
            return null;
        }
        try {
            PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
            objM708constructorimpl = Result.m708constructorimpl(currentWebViewPackage != null ? currentWebViewPackage.versionName : null);
        } catch (Throwable th2) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th2));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            WebLogService webLogService = this.webLogService;
            if (webLogService == null) {
                kotlin.jvm.internal.h.n("webLogService");
                throw null;
            }
            webLogService.d("getCurrentWebViewPackageVersion failed: " + thM711exceptionOrNullimpl.getMessage());
        }
        return (String) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
    }

    private final Integer getWebViewMajorVersion() {
        String currentWebViewPackageVersion = getCurrentWebViewPackageVersion();
        String webViewUserAgentVersion = getWebViewUserAgentVersion();
        String str = webViewUserAgentVersion == null ? currentWebViewPackageVersion : webViewUserAgentVersion;
        Integer numW0 = str != null ? x.w0(kotlin.text.q.h1(str, ".")) : null;
        WebLogService webLogService = this.webLogService;
        if (webLogService == null) {
            kotlin.jvm.internal.h.n("webLogService");
            throw null;
        }
        StringBuilder sbO = androidx.media3.common.d.o("getWebViewMajorVersion: packageVersion=", currentWebViewPackageVersion, ", userAgentVersion=", webViewUserAgentVersion, ", majorVersion=");
        sbO.append(numW0);
        webLogService.d(sbO.toString());
        return numW0;
    }

    private final String getWebViewUserAgentVersion() {
        Object objM708constructorimpl;
        WebSettings settings;
        String userAgentString;
        try {
            WebView webView = this.webView;
            if (webView != null && (settings = webView.getSettings()) != null && (userAgentString = settings.getUserAgentString()) != null) {
                kotlin.text.m mVarFind$default = Regex.find$default(new Regex("(?:Chrome|CriOS)/([0-9]+(?:\\.[0-9]+)*)"), userAgentString, 0, 2, null);
                objM708constructorimpl = Result.m708constructorimpl(mVarFind$default != null ? (String) kotlin.collections.s.F0(1, ((kotlin.text.n) mVarFind$default).a()) : null);
                Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                if (thM711exceptionOrNullimpl != null) {
                    WebLogService webLogService = this.webLogService;
                    if (webLogService == null) {
                        kotlin.jvm.internal.h.n("webLogService");
                        throw null;
                    }
                    webLogService.d("getWebViewUserAgentVersion failed: " + thM711exceptionOrNullimpl.getMessage());
                }
                return (String) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
            }
            return null;
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleBackPressed() {
        if (this.isStartOta) {
            return;
        }
        WebView webView = this.webView;
        if (webView == null || !webView.canGoBack()) {
            finish();
            return;
        }
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.goBack();
        }
    }

    private final void initData(String deviceType) {
        Lazy lazyB = kotlin.d.b(new f(deviceType, 3));
        Object obj = initData$lambda$15(lazyB).get("ISBLE");
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.isBle = zBooleanValue;
        Object obj2 = initData$lambda$15(lazyB).get(zBooleanValue ? "BLESERVICE_ID" : "SERVICE_ID");
        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.String");
        this.sUUID = (String) obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public static final Map initData$lambda$14(String str) {
        Object obj = com.ugreen.common.a.f27541a.get("Earphone");
        kotlin.jvm.internal.h.d(obj);
        Map map = (Map) obj;
        if (!map.containsKey(str)) {
            str = "default";
        }
        Object obj2 = map.get(str);
        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        return (Map) obj2;
    }

    private static final Map<?, ?> initData$lambda$15(Lazy lazy) {
        return (Map) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String loadWasm() {
        String strConcat;
        String strEncodeToString = null;
        try {
            InputStream inputStreamOpen = getAssets().open("static/device/assets/sql-wasm.wasm");
            try {
                kotlin.jvm.internal.h.d(inputStreamOpen);
                byte[] bArrU = Q3.l.U(inputStreamOpen);
                R5.a.k(inputStreamOpen, null);
                strEncodeToString = Base64.encodeToString(bArrU, 0);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (IOException unused) {
        }
        return (strEncodeToString == null || (strConcat = "data:application/wasm;base64,".concat(strEncodeToString)) == null) ? "" : strConcat;
    }

    private final void normalizeLanguage() {
        String str = this.mLanguageCode;
        if (str != null && kotlin.text.q.z0(str, "in", false)) {
            this.mLanguageCode = "id";
        }
        if (kotlin.collections.p.c0(this.mLanguageCode, new String[]{"zh", "zh-Hans", "en", "ja", "es", "ru", "tr", "th", "vi", "in", "id", "de", "fr", "ko", "pt", "pt-BR", "ar"})) {
            return;
        }
        this.mLanguageCode = "en";
    }

    private static final kotlin.m onActivityResult$lambda$25$lambda$24(RefactoredWebViewActivity refactoredWebViewActivity, String dataUrl) {
        kotlin.jvm.internal.h.g(dataUrl, "dataUrl");
        MagicBoxController magicBoxController = refactoredWebViewActivity.magicBoxController;
        if (magicBoxController == null) {
            kotlin.jvm.internal.h.n("magicBoxController");
            throw null;
        }
        magicBoxController.changeImage(true);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("data", dataUrl);
        String json = new Gson().toJson(new ToWebBean("magic_image", linkedHashMap));
        WebViewUiManager webViewUiManager = refactoredWebViewActivity.webViewUiManager;
        if (webViewUiManager != null) {
            kotlin.jvm.internal.h.d(json);
            webViewUiManager.postInfo(json);
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onCreate$lambda$0(RefactoredWebViewActivity refactoredWebViewActivity, boolean z10) {
        AiAssistantController aiAssistantController;
        if (!z10 && (aiAssistantController = refactoredWebViewActivity.aiAssistantController) != null) {
            if (aiAssistantController == null) {
                kotlin.jvm.internal.h.n("aiAssistantController");
                throw null;
            }
            aiAssistantController.stopRecording(true);
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onCreate$lambda$1(RefactoredWebViewActivity refactoredWebViewActivity, boolean z10) {
        refactoredWebViewActivity.isStartOta = z10;
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onCreate$lambda$10(RefactoredWebViewActivity refactoredWebViewActivity, WebEvent event) {
        kotlin.jvm.internal.h.g(event, "event");
        WebCommandDispatcher webCommandDispatcher = refactoredWebViewActivity.commandDispatcher;
        if (webCommandDispatcher != null) {
            webCommandDispatcher.dispatch(event);
            return kotlin.m.f33901a;
        }
        kotlin.jvm.internal.h.n("commandDispatcher");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onCreate$lambda$13$lambda$12(RefactoredWebViewActivity refactoredWebViewActivity) {
        BluetoothController bluetoothController;
        WebCommandDispatcher webCommandDispatcher = refactoredWebViewActivity.commandDispatcher;
        if (webCommandDispatcher == null) {
            kotlin.jvm.internal.h.n("commandDispatcher");
            throw null;
        }
        webCommandDispatcher.onInitConnect(refactoredWebViewActivity.isBle);
        String str = p128ja.k.f33531a;
        if (!p128ja.k.o(refactoredWebViewActivity) && (bluetoothController = refactoredWebViewActivity.bluetoothController) != null) {
            bluetoothController.bleUnEnableTip();
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onCreate$lambda$2(RefactoredWebViewActivity refactoredWebViewActivity) {
        MagicBoxController magicBoxController = refactoredWebViewActivity.magicBoxController;
        if (magicBoxController != null) {
            magicBoxController.trySyncLastBoxAndConnect();
            return kotlin.m.f33901a;
        }
        kotlin.jvm.internal.h.n("magicBoxController");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onCreate$lambda$3(RefactoredWebViewActivity refactoredWebViewActivity, boolean z10) {
        refactoredWebViewActivity.isStartOta = z10;
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onCreate$lambda$5(RefactoredWebViewActivity refactoredWebViewActivity, String name, String path, String md5) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(path, "path");
        kotlin.jvm.internal.h.g(md5, "md5");
        BluetoothController bluetoothController = refactoredWebViewActivity.bluetoothController;
        if (bluetoothController != null) {
            bluetoothController.startEarphoneOta(name, path, md5, new m(refactoredWebViewActivity, 0));
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onCreate$lambda$5$lambda$4(RefactoredWebViewActivity refactoredWebViewActivity, boolean z10) {
        refactoredWebViewActivity.isStartOta = z10;
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$9$lambda$7(RefactoredWebViewActivity refactoredWebViewActivity) {
        return (refactoredWebViewActivity.isFinishing() || refactoredWebViewActivity.isDestroyed()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m onCreate$lambda$9$lambda$8(RefactoredWebViewActivity refactoredWebViewActivity, String json) {
        kotlin.jvm.internal.h.g(json, "json");
        WebViewUiManager webViewUiManager = refactoredWebViewActivity.webViewUiManager;
        if (webViewUiManager != null) {
            webViewUiManager.postInfo(json);
        }
        return kotlin.m.f33901a;
    }

    @Override // androidx.fragment.app.M, androidx.activity.o, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String strEncodeToString;
        Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        com.ugreen.common.utils.o oVar = this.permissionCoordinator;
        if (oVar == null) {
            kotlin.jvm.internal.h.n("permissionCoordinator");
            throw null;
        }
        if (requestCode == 101 && resultCode == -1) {
            if (data == null || (data2 = data.getData()) == null) {
                return;
            }
            UCrop.Options options = new UCrop.Options();
            options.setToolbarColor(0);
            options.setStatusBarColor(0);
            RefactoredWebViewActivity refactoredWebViewActivity = oVar.f27697a;
            UCrop.of(data2, Uri.fromFile(new File(refactoredWebViewActivity.getCacheDir(), "cropped_image.jpg"))).withAspectRatio(16.0f, 9.0f).withMaxResultSize(320, 172).withOptions(options).start(refactoredWebViewActivity);
            return;
        }
        if (requestCode == 69 && resultCode == -1) {
            kotlin.jvm.internal.h.d(data);
            Uri output = UCrop.getOutput(data);
            if (output != null) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(new File(String.valueOf(output.getPath())));
                    try {
                        byte[] bArrU = Q3.l.U(fileInputStream);
                        fileInputStream.close();
                        strEncodeToString = Base64.encodeToString(bArrU, 0);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            R5.a.k(fileInputStream, th);
                            throw th2;
                        }
                    }
                } catch (IOException unused) {
                    strEncodeToString = null;
                }
                String strConcat = strEncodeToString != null ? "data:image/jpeg;base64,".concat(strEncodeToString) : null;
                if (strConcat != null) {
                    onActivityResult$lambda$25$lambda$24(this, strConcat);
                }
            }
        }
    }

    @Override // androidx.activity.o, android.app.Activity
    public void onBackPressed() {
        handleBackPressed();
    }

    @Override // androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Throwable {
        WebViewUiManager webViewUiManager;
        boolean zContainsKey;
        super.onCreate(savedInstanceState);
        com.gyf.immersionbar.g gVarA = com.gyf.immersionbar.m.f22291a.a(this);
        gVarA.f22285h.getClass();
        gVarA.j();
        gVarA.f22285h.f22261a = Color.parseColor("#F1F3F5");
        gVarA.f();
        gVarA.d();
        ActivityWebviewBinding activityWebviewBindingInflate = ActivityWebviewBinding.inflate(getLayoutInflater());
        this.binding = activityWebviewBindingInflate;
        if (activityWebviewBindingInflate == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        setContentView(activityWebviewBindingInflate.getRoot());
        Lazy lazy = com.ugreen.common.session.c.f27675e;
        if (!p000a.a.M().b()) {
            finish();
            return;
        }
        setLanguage();
        normalizeLanguage();
        String stringExtra = getIntent().getStringExtra("type");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (com.ugreen.common.a.f27544e.contains(stringExtra) && !com.ugreen.common.utils.g.f27686a) {
            Context applicationContext = getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application == null) {
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.e("FitCloudInitializer", "FitCloudSDK init skipped: applicationContext is not Application");
            } else {
                synchronized (com.ugreen.common.utils.g.f27687b) {
                    if (!com.ugreen.common.utils.g.f27686a) {
                        com.ugreen.common.utils.g.i(new S8.a(application, 8));
                    }
                }
            }
        }
        final int i3 = 0;
        this.pageType = getIntent().getIntExtra("pageType", 0);
        initData(stringExtra);
        this.repository = new WebRepository();
        this.webLogService = new WebLogService(this, this, (com.ugreen.care.domain.repo.h) p087g9.h.f30633a.e(com.ugreen.care.domain.repo.h.class));
        final int i10 = 1;
        this.networkStateController = new NetworkStateController(this, new m(this, i10));
        this.permissionCoordinator = new com.ugreen.common.utils.o(this);
        C0963v c0963vH = androidx.p011lifecycle.A.h(this);
        WebRepository webRepository = this.repository;
        kotlin.jvm.internal.h.d(webRepository);
        final int i11 = 2;
        m mVar = new m(this, i11);
        WebLogService webLogService = this.webLogService;
        if (webLogService == null) {
            kotlin.jvm.internal.h.n("webLogService");
            throw null;
        }
        MagicBoxController magicBoxController = new MagicBoxController(this, c0963vH, webRepository, mVar, webLogService);
        this.magicBoxController = magicBoxController;
        magicBoxController.changeImage(false);
        WebRepository webRepository2 = this.repository;
        kotlin.jvm.internal.h.d(webRepository2);
        String str = this.mLanguageCode;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        boolean z11 = this.isShowPage;
        WebLogService webLogService2 = this.webLogService;
        if (webLogService2 == null) {
            kotlin.jvm.internal.h.n("webLogService");
            throw null;
        }
        this.bluetoothController = new BluetoothController(this, this, webRepository2, str2, z11, webLogService2, new p051dc.a(this) { // from class: com.ugreen.webview.refactor.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ RefactoredWebViewActivity f29982b;

            {
                this.f29982b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return RefactoredWebViewActivity.onCreate$lambda$13$lambda$12(this.f29982b);
                    case 1:
                        return RefactoredWebViewActivity.onCreate$lambda$2(this.f29982b);
                    case 2:
                        return Boolean.valueOf(RefactoredWebViewActivity.onCreate$lambda$9$lambda$7(this.f29982b));
                    default:
                        return this.f29982b.loadWasm();
                }
            }
        }, null, 128, null);
        C0963v c0963vH2 = androidx.p011lifecycle.A.h(this);
        WebRepository webRepository3 = this.repository;
        kotlin.jvm.internal.h.d(webRepository3);
        final int i12 = 3;
        m mVar2 = new m(this, i12);
        WebLogService webLogService3 = this.webLogService;
        if (webLogService3 == null) {
            kotlin.jvm.internal.h.n("webLogService");
            throw null;
        }
        this.otaUpdateController = new OtaUpdateController(this, c0963vH2, webRepository3, mVar2, webLogService3, new p051dc.o() { // from class: com.ugreen.webview.refactor.o
            @Override // p051dc.o
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return RefactoredWebViewActivity.onCreate$lambda$5(this.f29983a, (String) obj, (String) obj2, (String) obj3);
            }
        });
        NetworkStateController networkStateController = this.networkStateController;
        if (networkStateController != null) {
            C0963v c0963vH3 = androidx.p011lifecycle.A.h(this);
            WebRepository webRepository4 = this.repository;
            kotlin.jvm.internal.h.d(webRepository4);
            String str3 = this.sUUID;
            WebLogService webLogService4 = this.webLogService;
            if (webLogService4 == null) {
                kotlin.jvm.internal.h.n("webLogService");
                throw null;
            }
            this.aiAssistantController = new AiAssistantController(this, c0963vH3, webRepository4, str3, networkStateController, webLogService4);
        }
        BluetoothController bluetoothController = this.bluetoothController;
        if (bluetoothController != null) {
            C0963v c0963vH4 = androidx.p011lifecycle.A.h(this);
            AiAssistantController aiAssistantController = this.aiAssistantController;
            if (aiAssistantController == null) {
                kotlin.jvm.internal.h.n("aiAssistantController");
                throw null;
            }
            OtaUpdateController otaUpdateController = this.otaUpdateController;
            if (otaUpdateController == null) {
                kotlin.jvm.internal.h.n("otaUpdateController");
                throw null;
            }
            MagicBoxController magicBoxController2 = this.magicBoxController;
            if (magicBoxController2 == null) {
                kotlin.jvm.internal.h.n("magicBoxController");
                throw null;
            }
            com.ugreen.common.utils.o oVar = this.permissionCoordinator;
            if (oVar == null) {
                kotlin.jvm.internal.h.n("permissionCoordinator");
                throw null;
            }
            boolean z12 = this.isShowPage;
            p051dc.a aVar = new p051dc.a(this) { // from class: com.ugreen.webview.refactor.n

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ RefactoredWebViewActivity f29982b;

                {
                    this.f29982b = this;
                }

                @Override // p051dc.a
                public final Object invoke() {
                    switch (i11) {
                        case 0:
                            return RefactoredWebViewActivity.onCreate$lambda$13$lambda$12(this.f29982b);
                        case 1:
                            return RefactoredWebViewActivity.onCreate$lambda$2(this.f29982b);
                        case 2:
                            return Boolean.valueOf(RefactoredWebViewActivity.onCreate$lambda$9$lambda$7(this.f29982b));
                        default:
                            return this.f29982b.loadWasm();
                    }
                }
            };
            WebLogService webLogService5 = this.webLogService;
            if (webLogService5 == null) {
                kotlin.jvm.internal.h.n("webLogService");
                throw null;
            }
            this.commandDispatcher = new WebCommandDispatcher(this, c0963vH4, bluetoothController, aiAssistantController, otaUpdateController, magicBoxController2, oVar, z12, aVar, webLogService5, new m(this, 4));
        }
        WebJsBridge webJsBridge = new WebJsBridge(new m(this, 5), new p051dc.a(this) { // from class: com.ugreen.webview.refactor.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ RefactoredWebViewActivity f29982b;

            {
                this.f29982b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return RefactoredWebViewActivity.onCreate$lambda$13$lambda$12(this.f29982b);
                    case 1:
                        return RefactoredWebViewActivity.onCreate$lambda$2(this.f29982b);
                    case 2:
                        return Boolean.valueOf(RefactoredWebViewActivity.onCreate$lambda$9$lambda$7(this.f29982b));
                    default:
                        return this.f29982b.loadWasm();
                }
            }
        });
        this.jsBridge = webJsBridge;
        ActivityWebviewBinding activityWebviewBinding = this.binding;
        if (activityWebviewBinding == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        WebView webView = activityWebviewBinding.wv;
        this.webView = webView;
        if (webView != null) {
            int i13 = this.pageType;
            WebLogService webLogService6 = this.webLogService;
            if (webLogService6 == null) {
                kotlin.jvm.internal.h.n("webLogService");
                throw null;
            }
            webViewUiManager = new WebViewUiManager(webView, webJsBridge, i13, webLogService6, new p051dc.a(this) { // from class: com.ugreen.webview.refactor.n

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ RefactoredWebViewActivity f29982b;

                {
                    this.f29982b = this;
                }

                @Override // p051dc.a
                public final Object invoke() {
                    switch (i3) {
                        case 0:
                            return RefactoredWebViewActivity.onCreate$lambda$13$lambda$12(this.f29982b);
                        case 1:
                            return RefactoredWebViewActivity.onCreate$lambda$2(this.f29982b);
                        case 2:
                            return Boolean.valueOf(RefactoredWebViewActivity.onCreate$lambda$9$lambda$7(this.f29982b));
                        default:
                            return this.f29982b.loadWasm();
                    }
                }
            });
        } else {
            webViewUiManager = null;
        }
        this.webViewUiManager = webViewUiManager;
        if (webViewUiManager != null) {
            webViewUiManager.init();
        }
        we.d dVarB = we.d.b();
        synchronized (dVarB) {
            zContainsKey = dVarB.f38312b.containsKey(this);
        }
        if (!zContainsKey) {
            we.d.b().i(this);
        }
        String strBuildStartUrl = buildStartUrl(this.pageType);
        WebLogService webLogService7 = this.webLogService;
        if (webLogService7 == null) {
            kotlin.jvm.internal.h.n("webLogService");
            throw null;
        }
        webLogService7.d("load url: " + strBuildStartUrl);
        WebViewUiManager webViewUiManager2 = this.webViewUiManager;
        if (webViewUiManager2 != null) {
            webViewUiManager2.load(strBuildStartUrl);
        }
        addOnBackPressedDispatcher();
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public void onDestroy() {
        boolean zContainsKey;
        super.onDestroy();
        this.isStartOta = false;
        this.isShowPage = false;
        this.curInfoMkv.n(com.ugreen.common.g.f27625E, false);
        this.curInfoMkv.n(com.ugreen.common.g.f27626F, false);
        NetworkStateController networkStateController = this.networkStateController;
        if (networkStateController != null) {
            networkStateController.cleanup();
        }
        String stringExtra = getIntent().getStringExtra("address");
        String strI = this.curInfoMkv.i(stringExtra + "box_mac");
        if (strI != null && strI.length() != 0) {
            we.d.b().e(new com.ugreen.common.c("box_dis", androidx.media3.common.d.s("boxmac", strI), 4));
        }
        BluetoothController bluetoothController = this.bluetoothController;
        if (bluetoothController != null) {
            bluetoothController.removeCallbacksAndMessages();
        }
        BluetoothController bluetoothController2 = this.bluetoothController;
        if (bluetoothController2 != null) {
            bluetoothController2.finishFirstDeviceAddAttempt();
        }
        D.i(androidx.p011lifecycle.A.h(this), null);
        WebViewUiManager webViewUiManager = this.webViewUiManager;
        if (webViewUiManager != null) {
            webViewUiManager.destroy();
        }
        we.d dVarB = we.d.b();
        synchronized (dVarB) {
            zContainsKey = dVarB.f38312b.containsKey(this);
        }
        if (zContainsKey) {
            we.d.b().k(this);
        }
        if (this.bluetoothController != null) {
            AiAssistantController aiAssistantController = this.aiAssistantController;
            if (aiAssistantController != null) {
                aiAssistantController.cleanup();
            } else {
                kotlin.jvm.internal.h.n("aiAssistantController");
                throw null;
            }
        }
    }

    @we.j(threadMode = ThreadMode.MAIN)
    public final void onEvent(com.ugreen.common.c event) {
        String str;
        WebViewUiManager webViewUiManager;
        WebViewUiManager webViewUiManager2;
        kotlin.jvm.internal.h.g(event, "event");
        Map map = event.f27560b;
        String str2 = event.f27559a;
        if (kotlin.jvm.internal.h.b(str2, "POST_INFO_TO_WEB")) {
            Object obj = map != null ? map.get("json") : null;
            str = obj instanceof String ? (String) obj : null;
            if (str == null || (webViewUiManager2 = this.webViewUiManager) == null) {
                return;
            }
            webViewUiManager2.postInfo(str);
            return;
        }
        if (kotlin.jvm.internal.h.b(str2, "POST_BLE_TO_WEB")) {
            Object obj2 = map != null ? map.get("json") : null;
            str = obj2 instanceof String ? (String) obj2 : null;
            if (str == null || (webViewUiManager = this.webViewUiManager) == null) {
                return;
            }
            webViewUiManager.postBle(str);
            return;
        }
        if (kotlin.jvm.internal.h.b(str2, "bt_con_state")) {
            kotlin.jvm.internal.h.d(map);
            Object obj3 = map.get("mac");
            kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.String");
            String str3 = (String) obj3;
            kotlin.jvm.internal.h.d(map);
            Object obj4 = map.get("state");
            kotlin.jvm.internal.h.e(obj4, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj4).intValue();
            BluetoothController bluetoothController = this.bluetoothController;
            if (bluetoothController != null) {
                bluetoothController.btConnectStateUpdate(str3, iIntValue);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.h.b(str2, "ble_con_state")) {
            kotlin.jvm.internal.h.d(map);
            Object obj5 = map.get("mac");
            kotlin.jvm.internal.h.e(obj5, "null cannot be cast to non-null type kotlin.String");
            String str4 = (String) obj5;
            kotlin.jvm.internal.h.d(map);
            Object obj6 = map.get("state");
            kotlin.jvm.internal.h.e(obj6, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) obj6).intValue();
            BluetoothController bluetoothController2 = this.bluetoothController;
            if (bluetoothController2 != null) {
                bluetoothController2.bleConnectStateUpdate(str4, iIntValue2);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.h.b(str2, "ble_data")) {
            kotlin.jvm.internal.h.d(map);
            Object obj7 = map.get("mac");
            kotlin.jvm.internal.h.e(obj7, "null cannot be cast to non-null type kotlin.String");
            String str5 = (String) obj7;
            kotlin.jvm.internal.h.d(map);
            Object obj8 = map.get("data");
            kotlin.jvm.internal.h.e(obj8, "null cannot be cast to non-null type kotlin.IntArray");
            int[] iArr = (int[]) obj8;
            BluetoothController bluetoothController3 = this.bluetoothController;
            if (bluetoothController3 != null) {
                bluetoothController3.sendBleData(str5, iArr);
            }
        }
    }

    @Override // androidx.fragment.app.M, androidx.activity.o, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.h.g(permissions, "permissions");
        kotlin.jvm.internal.h.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1000) {
            MMKV mmkv = com.ugreen.common.utils.n.f27696a;
            if (grantResults.length != 0 && grantResults[0] == 0) {
                mmkv.o(0, "permission_mic_count");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("action", "micPermission");
                linkedHashMap.put("data", 1);
                String json = new Gson().toJson(new ToWebBean("aiAssistant", linkedHashMap));
                WebViewUiManager webViewUiManager = this.webViewUiManager;
                if (webViewUiManager != null) {
                    kotlin.jvm.internal.h.d(json);
                    webViewUiManager.postInfo(json);
                }
                String json2 = new Gson().toJson(new ToWebBean("permission_listener", E.N(new Pair("showPhotoPermission", Boolean.FALSE))));
                WebViewUiManager webViewUiManager2 = this.webViewUiManager;
                if (webViewUiManager2 != null) {
                    kotlin.jvm.internal.h.d(json2);
                    webViewUiManager2.postInfo(json2);
                    return;
                }
                return;
            }
            mmkv.o(mmkv.g("permission_mic_count") + 1, "permission_mic_count");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("action", "micPermission");
            linkedHashMap2.put("data", -2);
            String json3 = new Gson().toJson(new ToWebBean("aiAssistant", linkedHashMap2));
            WebViewUiManager webViewUiManager3 = this.webViewUiManager;
            if (webViewUiManager3 != null) {
                kotlin.jvm.internal.h.d(json3);
                webViewUiManager3.postInfo(json3);
            }
            String json4 = new Gson().toJson(new ToWebBean("permission_listener", E.N(new Pair("showPhotoPermission", Boolean.FALSE))));
            WebViewUiManager webViewUiManager4 = this.webViewUiManager;
            if (webViewUiManager4 != null) {
                kotlin.jvm.internal.h.d(json4);
                webViewUiManager4.postInfo(json4);
            }
        }
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.isShowPage && this.pageType != 1) {
            this.isShowPage = true;
            WebCommandDispatcher webCommandDispatcher = this.commandDispatcher;
            if (webCommandDispatcher == null) {
                kotlin.jvm.internal.h.n("commandDispatcher");
                throw null;
            }
            webCommandDispatcher.toConnectDevice();
        }
        this.curInfoMkv.n(com.ugreen.common.g.f27626F, true);
        this.isShowPage = true;
        WebViewUiManager webViewUiManager = this.webViewUiManager;
        if (webViewUiManager != null) {
            webViewUiManager.postRaw("{ type: 'appOnShow' }");
        }
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public void onStop() {
        super.onStop();
        this.isShowPage = false;
        WebViewUiManager webViewUiManager = this.webViewUiManager;
        if (webViewUiManager != null) {
            webViewUiManager.postRaw("{ type: 'appOnHide' }");
        }
    }

    public final void setLanguage() {
        Configuration configuration = new Configuration();
        if (kotlin.jvm.internal.h.b(this.mLanguageCode, "zh") || kotlin.jvm.internal.h.b(this.mLanguageCode, "zh-Hans")) {
            configuration.locale = Locale.CHINESE;
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "en")) {
            configuration.locale = Locale.ENGLISH;
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "ja")) {
            configuration.locale = Locale.JAPAN;
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "es")) {
            configuration.locale = new Locale("es");
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "ru")) {
            configuration.locale = new Locale("ru");
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "tr")) {
            configuration.locale = new Locale("tr");
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "th")) {
            configuration.locale = new Locale("th");
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "vi")) {
            configuration.locale = new Locale("vi");
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "in")) {
            configuration.locale = new Locale("in");
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "de")) {
            configuration.locale = new Locale("de");
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "fr")) {
            configuration.locale = new Locale("fr");
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "ko")) {
            configuration.locale = new Locale("ko");
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "pt") || kotlin.jvm.internal.h.b(this.mLanguageCode, "pt-BR")) {
            configuration.locale = new Locale("pt");
        } else if (kotlin.jvm.internal.h.b(this.mLanguageCode, "ar")) {
            configuration.locale = new Locale("ar");
        } else {
            configuration.locale = Locale.getDefault();
        }
        createConfigurationContext(configuration);
        getResources().updateConfiguration(configuration, getResources().getDisplayMetrics());
    }
}
