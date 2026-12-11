package com.ugreen.iot.ui.user;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.hermes.intl.Constants;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import java.io.File;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UserWebViewActivity f29035a;

    public o0(UserWebViewActivity userWebViewActivity) {
        this.f29035a = userWebViewActivity;
    }

    @JavascriptInterface
    public final void postMessage(String str) {
        JSONObject jSONObject;
        String string;
        final String str2;
        if (str == null || (string = (jSONObject = new JSONObject(str)).getString("method")) == null) {
            return;
        }
        final int i3 = 2;
        final int i10 = 1;
        final int i11 = 3;
        final UserWebViewActivity userWebViewActivity = this.f29035a;
        switch (string) {
            case "getAccountMergeInfo":
                int i12 = UserWebViewActivity.w;
                if (userWebViewActivity.A()) {
                    final String strOptString = jSONObject.optString("callbackId");
                    Eb.f fVar = userWebViewActivity.f28958i;
                    if (fVar != null) {
                        ((WebView) fVar.f1382f).post(new Runnable() { // from class: com.ugreen.iot.ui.user.n0
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i13 = i3;
                                String str3 = "";
                                String str4 = strOptString;
                                UserWebViewActivity userWebViewActivity2 = userWebViewActivity;
                                switch (i13) {
                                    case 0:
                                        String str5 = (String) userWebViewActivity2.f28959l.get(str4);
                                        if (str5 != null) {
                                            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(userWebViewActivity2), null, null, new UserWebViewActivity$handleUploadFeedbackImages$1(userWebViewActivity2, str5, null), 3);
                                        } else {
                                            userWebViewActivity2.C(kotlin.collections.E.O(new Pair("action", "uploadFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, 41007), new Pair("message", "temp image not found: ".concat(str4))));
                                        }
                                        break;
                                    case 1:
                                        int i14 = UserWebViewActivity.w;
                                        if (kotlin.text.q.N0(str4)) {
                                            boolean z10 = com.ugreen.common.l.f27667a;
                                            Log.e("UserWebViewActivity", "openExternalLink url is blank");
                                        } else {
                                            try {
                                                userWebViewActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str4)));
                                            } catch (Exception e10) {
                                                boolean z11 = com.ugreen.common.l.f27667a;
                                                AbstractC1141j.z("openExternalLink failed: ", e10.getMessage(), "UserWebViewActivity");
                                                return;
                                            }
                                        }
                                        break;
                                    case 2:
                                        int i15 = UserWebViewActivity.w;
                                        Pair pair = new Pair("action", "getAccountMergeInfo");
                                        Pair pair2 = new Pair(TmpConstant.PAYLOAD_CODE, 0);
                                        Pair pair3 = new Pair("message", "");
                                        MMKV mmkv = userWebViewActivity2.f28352b;
                                        String strJ = mmkv.j("languageCode", "zh-Hans");
                                        if (strJ == null) {
                                            strJ = "";
                                        }
                                        String str6 = (kotlin.text.q.z0(strJ, "zh", false) || kotlin.text.q.z0(strJ, "zh-Hans", false)) ? "zh-CN" : "en-US";
                                        int i16 = p246ta.a.f37747a;
                                        int identifier = userWebViewActivity2.getResources().getIdentifier("status_bar_height", "dimen", "android");
                                        Pair pair4 = new Pair("safeAreaTop", Integer.valueOf((int) (((identifier > 0 ? userWebViewActivity2.getResources().getDimensionPixelSize(identifier) : 0) / userWebViewActivity2.getResources().getDisplayMetrics().density) + 0.5f)));
                                        Pair pair5 = new Pair(Constants.LOCALE, str6);
                                        Pair pair6 = new Pair(TmpConstant.KEY_CLIENT_ID, "IOT");
                                        Pair pair7 = new Pair("apiBaseURL", com.ugreen.net.a.c);
                                        Pair pair8 = new Pair("forceMerge", Boolean.valueOf(userWebViewActivity2.f28969v));
                                        String strJ2 = mmkv.j("languageCode", "zh-Hans");
                                        if (strJ2 == null) {
                                            strJ2 = "";
                                        }
                                        String str7 = strJ2.equals("zh") ? "zh-Hans" : strJ2.equals("in") ? "id" : strJ2;
                                        MapBuilder mapBuilder = new MapBuilder();
                                        String strJ3 = mmkv.j("countryId", "");
                                        if (strJ3 == null) {
                                            strJ3 = "";
                                        }
                                        mapBuilder.put("countryCode", strJ3);
                                        mapBuilder.put(az.f24034N, str7);
                                        String strJ4 = mmkv.j("token", "");
                                        if (strJ4 == null) {
                                            strJ4 = "";
                                        }
                                        mapBuilder.put("Authorization", strJ4);
                                        String MODEL = Build.MODEL;
                                        kotlin.jvm.internal.h.f(MODEL, "MODEL");
                                        mapBuilder.put("x-ugreen-app-deviceType", MODEL);
                                        String BRAND = Build.BRAND;
                                        kotlin.jvm.internal.h.f(BRAND, "BRAND");
                                        mapBuilder.put("x-ugreen-app-deviceBrand", BRAND);
                                        mapBuilder.put("x-ugreen-app-system", AnalyticsConstants.SDK_TYPE);
                                        mapBuilder.put("x-ugreen-app-name", "Ugreen Audio");
                                        mapBuilder.put("x-ugreen-app-serialNo", "com.ugreen.iot.home");
                                        mapBuilder.put("x-ugreen-app-systemVersion", com.ugreen.common.utils.b.b());
                                        try {
                                            str3 = userWebViewActivity2.getPackageManager().getPackageInfo(userWebViewActivity2.getPackageName(), 0).versionName;
                                            break;
                                        } catch (PackageManager.NameNotFoundException unused) {
                                        }
                                        mapBuilder.put("x-ugreen-app-version", str3 + "(" + com.ugreen.common.utils.b.a(userWebViewActivity2) + ")");
                                        userWebViewActivity2.C(kotlin.collections.E.O(pair, pair2, pair3, new Pair("data", kotlin.collections.E.O(pair4, pair5, pair6, pair7, pair8, new Pair("headerJson", mapBuilder.build()))), new Pair("callbackId", str4)));
                                        break;
                                    default:
                                        String str8 = (String) userWebViewActivity2.f28959l.remove(str4);
                                        if (str8 != null) {
                                            new File(str8).delete();
                                        }
                                        userWebViewActivity2.C(kotlin.collections.E.O(new Pair("action", "deleteFeedbackImage"), new Pair(TmpConstant.PAYLOAD_CODE, 0), new Pair("message", ""), new Pair("data", p167n.B.f("tempImageId", str4))));
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                }
                return;
            case "requestTokenRefresh":
                Eb.f fVar2 = userWebViewActivity.f28958i;
                if (fVar2 != null) {
                    ((WebView) fVar2.f1382f).post(new m0(userWebViewActivity, i10));
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            case "uploadFeedbackImages":
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("tempImageId") : null;
                str2 = strOptString2 != null ? strOptString2 : "";
                Eb.f fVar3 = userWebViewActivity.f28958i;
                if (fVar3 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                final int i13 = 0;
                ((WebView) fVar3.f1382f).post(new Runnable() { // from class: com.ugreen.iot.ui.user.n0
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i14 = i13;
                        String str3 = "";
                        String str4 = str2;
                        UserWebViewActivity userWebViewActivity2 = userWebViewActivity;
                        switch (i14) {
                            case 0:
                                String str5 = (String) userWebViewActivity2.f28959l.get(str4);
                                if (str5 != null) {
                                    kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(userWebViewActivity2), null, null, new UserWebViewActivity$handleUploadFeedbackImages$1(userWebViewActivity2, str5, null), 3);
                                } else {
                                    userWebViewActivity2.C(kotlin.collections.E.O(new Pair("action", "uploadFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, 41007), new Pair("message", "temp image not found: ".concat(str4))));
                                }
                                break;
                            case 1:
                                int i15 = UserWebViewActivity.w;
                                if (kotlin.text.q.N0(str4)) {
                                    boolean z10 = com.ugreen.common.l.f27667a;
                                    Log.e("UserWebViewActivity", "openExternalLink url is blank");
                                } else {
                                    try {
                                        userWebViewActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str4)));
                                    } catch (Exception e10) {
                                        boolean z11 = com.ugreen.common.l.f27667a;
                                        AbstractC1141j.z("openExternalLink failed: ", e10.getMessage(), "UserWebViewActivity");
                                        return;
                                    }
                                }
                                break;
                            case 2:
                                int i16 = UserWebViewActivity.w;
                                Pair pair = new Pair("action", "getAccountMergeInfo");
                                Pair pair2 = new Pair(TmpConstant.PAYLOAD_CODE, 0);
                                Pair pair3 = new Pair("message", "");
                                MMKV mmkv = userWebViewActivity2.f28352b;
                                String strJ = mmkv.j("languageCode", "zh-Hans");
                                if (strJ == null) {
                                    strJ = "";
                                }
                                String str6 = (kotlin.text.q.z0(strJ, "zh", false) || kotlin.text.q.z0(strJ, "zh-Hans", false)) ? "zh-CN" : "en-US";
                                int i17 = p246ta.a.f37747a;
                                int identifier = userWebViewActivity2.getResources().getIdentifier("status_bar_height", "dimen", "android");
                                Pair pair4 = new Pair("safeAreaTop", Integer.valueOf((int) (((identifier > 0 ? userWebViewActivity2.getResources().getDimensionPixelSize(identifier) : 0) / userWebViewActivity2.getResources().getDisplayMetrics().density) + 0.5f)));
                                Pair pair5 = new Pair(Constants.LOCALE, str6);
                                Pair pair6 = new Pair(TmpConstant.KEY_CLIENT_ID, "IOT");
                                Pair pair7 = new Pair("apiBaseURL", com.ugreen.net.a.c);
                                Pair pair8 = new Pair("forceMerge", Boolean.valueOf(userWebViewActivity2.f28969v));
                                String strJ2 = mmkv.j("languageCode", "zh-Hans");
                                if (strJ2 == null) {
                                    strJ2 = "";
                                }
                                String str7 = strJ2.equals("zh") ? "zh-Hans" : strJ2.equals("in") ? "id" : strJ2;
                                MapBuilder mapBuilder = new MapBuilder();
                                String strJ3 = mmkv.j("countryId", "");
                                if (strJ3 == null) {
                                    strJ3 = "";
                                }
                                mapBuilder.put("countryCode", strJ3);
                                mapBuilder.put(az.f24034N, str7);
                                String strJ4 = mmkv.j("token", "");
                                if (strJ4 == null) {
                                    strJ4 = "";
                                }
                                mapBuilder.put("Authorization", strJ4);
                                String MODEL = Build.MODEL;
                                kotlin.jvm.internal.h.f(MODEL, "MODEL");
                                mapBuilder.put("x-ugreen-app-deviceType", MODEL);
                                String BRAND = Build.BRAND;
                                kotlin.jvm.internal.h.f(BRAND, "BRAND");
                                mapBuilder.put("x-ugreen-app-deviceBrand", BRAND);
                                mapBuilder.put("x-ugreen-app-system", AnalyticsConstants.SDK_TYPE);
                                mapBuilder.put("x-ugreen-app-name", "Ugreen Audio");
                                mapBuilder.put("x-ugreen-app-serialNo", "com.ugreen.iot.home");
                                mapBuilder.put("x-ugreen-app-systemVersion", com.ugreen.common.utils.b.b());
                                try {
                                    str3 = userWebViewActivity2.getPackageManager().getPackageInfo(userWebViewActivity2.getPackageName(), 0).versionName;
                                    break;
                                } catch (PackageManager.NameNotFoundException unused) {
                                }
                                mapBuilder.put("x-ugreen-app-version", str3 + "(" + com.ugreen.common.utils.b.a(userWebViewActivity2) + ")");
                                userWebViewActivity2.C(kotlin.collections.E.O(pair, pair2, pair3, new Pair("data", kotlin.collections.E.O(pair4, pair5, pair6, pair7, pair8, new Pair("headerJson", mapBuilder.build()))), new Pair("callbackId", str4)));
                                break;
                            default:
                                String str8 = (String) userWebViewActivity2.f28959l.remove(str4);
                                if (str8 != null) {
                                    new File(str8).delete();
                                }
                                userWebViewActivity2.C(kotlin.collections.E.O(new Pair("action", "deleteFeedbackImage"), new Pair(TmpConstant.PAYLOAD_CODE, 0), new Pair("message", ""), new Pair("data", p167n.B.f("tempImageId", str4))));
                                break;
                        }
                    }
                });
                return;
            case "closePage":
                Eb.f fVar4 = userWebViewActivity.f28958i;
                if (fVar4 != null) {
                    ((WebView) fVar4.f1382f).post(new m0(userWebViewActivity, 4));
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            case "logObjectKey":
                Eb.f fVar5 = userWebViewActivity.f28958i;
                if (fVar5 != null) {
                    ((WebView) fVar5.f1382f).post(new m0(userWebViewActivity, 5));
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            case "getAuthConfig":
                Eb.f fVar6 = userWebViewActivity.f28958i;
                if (fVar6 != null) {
                    ((WebView) fVar6.f1382f).post(new m0(userWebViewActivity, i3));
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            case "accountMergeFinish":
                int i14 = UserWebViewActivity.w;
                if (userWebViewActivity.A()) {
                    Eb.f fVar7 = userWebViewActivity.f28958i;
                    if (fVar7 != null) {
                        ((WebView) fVar7.f1382f).post(new m0(userWebViewActivity, i11));
                        return;
                    } else {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                }
                return;
            case "openExternalLink":
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("params");
                String strOptString3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("url") : null;
                str2 = strOptString3 != null ? strOptString3 : "";
                Eb.f fVar8 = userWebViewActivity.f28958i;
                if (fVar8 != null) {
                    ((WebView) fVar8.f1382f).post(new Runnable() { // from class: com.ugreen.iot.ui.user.n0
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i15 = i10;
                            String str3 = "";
                            String str4 = str2;
                            UserWebViewActivity userWebViewActivity2 = userWebViewActivity;
                            switch (i15) {
                                case 0:
                                    String str5 = (String) userWebViewActivity2.f28959l.get(str4);
                                    if (str5 != null) {
                                        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(userWebViewActivity2), null, null, new UserWebViewActivity$handleUploadFeedbackImages$1(userWebViewActivity2, str5, null), 3);
                                    } else {
                                        userWebViewActivity2.C(kotlin.collections.E.O(new Pair("action", "uploadFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, 41007), new Pair("message", "temp image not found: ".concat(str4))));
                                    }
                                    break;
                                case 1:
                                    int i16 = UserWebViewActivity.w;
                                    if (kotlin.text.q.N0(str4)) {
                                        boolean z10 = com.ugreen.common.l.f27667a;
                                        Log.e("UserWebViewActivity", "openExternalLink url is blank");
                                    } else {
                                        try {
                                            userWebViewActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str4)));
                                        } catch (Exception e10) {
                                            boolean z11 = com.ugreen.common.l.f27667a;
                                            AbstractC1141j.z("openExternalLink failed: ", e10.getMessage(), "UserWebViewActivity");
                                            return;
                                        }
                                    }
                                    break;
                                case 2:
                                    int i17 = UserWebViewActivity.w;
                                    Pair pair = new Pair("action", "getAccountMergeInfo");
                                    Pair pair2 = new Pair(TmpConstant.PAYLOAD_CODE, 0);
                                    Pair pair3 = new Pair("message", "");
                                    MMKV mmkv = userWebViewActivity2.f28352b;
                                    String strJ = mmkv.j("languageCode", "zh-Hans");
                                    if (strJ == null) {
                                        strJ = "";
                                    }
                                    String str6 = (kotlin.text.q.z0(strJ, "zh", false) || kotlin.text.q.z0(strJ, "zh-Hans", false)) ? "zh-CN" : "en-US";
                                    int i18 = p246ta.a.f37747a;
                                    int identifier = userWebViewActivity2.getResources().getIdentifier("status_bar_height", "dimen", "android");
                                    Pair pair4 = new Pair("safeAreaTop", Integer.valueOf((int) (((identifier > 0 ? userWebViewActivity2.getResources().getDimensionPixelSize(identifier) : 0) / userWebViewActivity2.getResources().getDisplayMetrics().density) + 0.5f)));
                                    Pair pair5 = new Pair(Constants.LOCALE, str6);
                                    Pair pair6 = new Pair(TmpConstant.KEY_CLIENT_ID, "IOT");
                                    Pair pair7 = new Pair("apiBaseURL", com.ugreen.net.a.c);
                                    Pair pair8 = new Pair("forceMerge", Boolean.valueOf(userWebViewActivity2.f28969v));
                                    String strJ2 = mmkv.j("languageCode", "zh-Hans");
                                    if (strJ2 == null) {
                                        strJ2 = "";
                                    }
                                    String str7 = strJ2.equals("zh") ? "zh-Hans" : strJ2.equals("in") ? "id" : strJ2;
                                    MapBuilder mapBuilder = new MapBuilder();
                                    String strJ3 = mmkv.j("countryId", "");
                                    if (strJ3 == null) {
                                        strJ3 = "";
                                    }
                                    mapBuilder.put("countryCode", strJ3);
                                    mapBuilder.put(az.f24034N, str7);
                                    String strJ4 = mmkv.j("token", "");
                                    if (strJ4 == null) {
                                        strJ4 = "";
                                    }
                                    mapBuilder.put("Authorization", strJ4);
                                    String MODEL = Build.MODEL;
                                    kotlin.jvm.internal.h.f(MODEL, "MODEL");
                                    mapBuilder.put("x-ugreen-app-deviceType", MODEL);
                                    String BRAND = Build.BRAND;
                                    kotlin.jvm.internal.h.f(BRAND, "BRAND");
                                    mapBuilder.put("x-ugreen-app-deviceBrand", BRAND);
                                    mapBuilder.put("x-ugreen-app-system", AnalyticsConstants.SDK_TYPE);
                                    mapBuilder.put("x-ugreen-app-name", "Ugreen Audio");
                                    mapBuilder.put("x-ugreen-app-serialNo", "com.ugreen.iot.home");
                                    mapBuilder.put("x-ugreen-app-systemVersion", com.ugreen.common.utils.b.b());
                                    try {
                                        str3 = userWebViewActivity2.getPackageManager().getPackageInfo(userWebViewActivity2.getPackageName(), 0).versionName;
                                        break;
                                    } catch (PackageManager.NameNotFoundException unused) {
                                    }
                                    mapBuilder.put("x-ugreen-app-version", str3 + "(" + com.ugreen.common.utils.b.a(userWebViewActivity2) + ")");
                                    userWebViewActivity2.C(kotlin.collections.E.O(pair, pair2, pair3, new Pair("data", kotlin.collections.E.O(pair4, pair5, pair6, pair7, pair8, new Pair("headerJson", mapBuilder.build()))), new Pair("callbackId", str4)));
                                    break;
                                default:
                                    String str8 = (String) userWebViewActivity2.f28959l.remove(str4);
                                    if (str8 != null) {
                                        new File(str8).delete();
                                    }
                                    userWebViewActivity2.C(kotlin.collections.E.O(new Pair("action", "deleteFeedbackImage"), new Pair(TmpConstant.PAYLOAD_CODE, 0), new Pair("message", ""), new Pair("data", p167n.B.f("tempImageId", str4))));
                                    break;
                            }
                        }
                    });
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            case "selectFeedbackImages":
                Eb.f fVar9 = userWebViewActivity.f28958i;
                if (fVar9 != null) {
                    ((WebView) fVar9.f1382f).post(new m0(userWebViewActivity, 6));
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            case "deleteFeedbackImage":
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("params");
                String strOptString4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("tempImageId") : null;
                str2 = strOptString4 != null ? strOptString4 : "";
                Eb.f fVar10 = userWebViewActivity.f28958i;
                if (fVar10 != null) {
                    ((WebView) fVar10.f1382f).post(new Runnable() { // from class: com.ugreen.iot.ui.user.n0
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i15 = i11;
                            String str3 = "";
                            String str4 = str2;
                            UserWebViewActivity userWebViewActivity2 = userWebViewActivity;
                            switch (i15) {
                                case 0:
                                    String str5 = (String) userWebViewActivity2.f28959l.get(str4);
                                    if (str5 != null) {
                                        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(userWebViewActivity2), null, null, new UserWebViewActivity$handleUploadFeedbackImages$1(userWebViewActivity2, str5, null), 3);
                                    } else {
                                        userWebViewActivity2.C(kotlin.collections.E.O(new Pair("action", "uploadFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, 41007), new Pair("message", "temp image not found: ".concat(str4))));
                                    }
                                    break;
                                case 1:
                                    int i16 = UserWebViewActivity.w;
                                    if (kotlin.text.q.N0(str4)) {
                                        boolean z10 = com.ugreen.common.l.f27667a;
                                        Log.e("UserWebViewActivity", "openExternalLink url is blank");
                                    } else {
                                        try {
                                            userWebViewActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str4)));
                                        } catch (Exception e10) {
                                            boolean z11 = com.ugreen.common.l.f27667a;
                                            AbstractC1141j.z("openExternalLink failed: ", e10.getMessage(), "UserWebViewActivity");
                                            return;
                                        }
                                    }
                                    break;
                                case 2:
                                    int i17 = UserWebViewActivity.w;
                                    Pair pair = new Pair("action", "getAccountMergeInfo");
                                    Pair pair2 = new Pair(TmpConstant.PAYLOAD_CODE, 0);
                                    Pair pair3 = new Pair("message", "");
                                    MMKV mmkv = userWebViewActivity2.f28352b;
                                    String strJ = mmkv.j("languageCode", "zh-Hans");
                                    if (strJ == null) {
                                        strJ = "";
                                    }
                                    String str6 = (kotlin.text.q.z0(strJ, "zh", false) || kotlin.text.q.z0(strJ, "zh-Hans", false)) ? "zh-CN" : "en-US";
                                    int i18 = p246ta.a.f37747a;
                                    int identifier = userWebViewActivity2.getResources().getIdentifier("status_bar_height", "dimen", "android");
                                    Pair pair4 = new Pair("safeAreaTop", Integer.valueOf((int) (((identifier > 0 ? userWebViewActivity2.getResources().getDimensionPixelSize(identifier) : 0) / userWebViewActivity2.getResources().getDisplayMetrics().density) + 0.5f)));
                                    Pair pair5 = new Pair(Constants.LOCALE, str6);
                                    Pair pair6 = new Pair(TmpConstant.KEY_CLIENT_ID, "IOT");
                                    Pair pair7 = new Pair("apiBaseURL", com.ugreen.net.a.c);
                                    Pair pair8 = new Pair("forceMerge", Boolean.valueOf(userWebViewActivity2.f28969v));
                                    String strJ2 = mmkv.j("languageCode", "zh-Hans");
                                    if (strJ2 == null) {
                                        strJ2 = "";
                                    }
                                    String str7 = strJ2.equals("zh") ? "zh-Hans" : strJ2.equals("in") ? "id" : strJ2;
                                    MapBuilder mapBuilder = new MapBuilder();
                                    String strJ3 = mmkv.j("countryId", "");
                                    if (strJ3 == null) {
                                        strJ3 = "";
                                    }
                                    mapBuilder.put("countryCode", strJ3);
                                    mapBuilder.put(az.f24034N, str7);
                                    String strJ4 = mmkv.j("token", "");
                                    if (strJ4 == null) {
                                        strJ4 = "";
                                    }
                                    mapBuilder.put("Authorization", strJ4);
                                    String MODEL = Build.MODEL;
                                    kotlin.jvm.internal.h.f(MODEL, "MODEL");
                                    mapBuilder.put("x-ugreen-app-deviceType", MODEL);
                                    String BRAND = Build.BRAND;
                                    kotlin.jvm.internal.h.f(BRAND, "BRAND");
                                    mapBuilder.put("x-ugreen-app-deviceBrand", BRAND);
                                    mapBuilder.put("x-ugreen-app-system", AnalyticsConstants.SDK_TYPE);
                                    mapBuilder.put("x-ugreen-app-name", "Ugreen Audio");
                                    mapBuilder.put("x-ugreen-app-serialNo", "com.ugreen.iot.home");
                                    mapBuilder.put("x-ugreen-app-systemVersion", com.ugreen.common.utils.b.b());
                                    try {
                                        str3 = userWebViewActivity2.getPackageManager().getPackageInfo(userWebViewActivity2.getPackageName(), 0).versionName;
                                        break;
                                    } catch (PackageManager.NameNotFoundException unused) {
                                    }
                                    mapBuilder.put("x-ugreen-app-version", str3 + "(" + com.ugreen.common.utils.b.a(userWebViewActivity2) + ")");
                                    userWebViewActivity2.C(kotlin.collections.E.O(pair, pair2, pair3, new Pair("data", kotlin.collections.E.O(pair4, pair5, pair6, pair7, pair8, new Pair("headerJson", mapBuilder.build()))), new Pair("callbackId", str4)));
                                    break;
                                default:
                                    String str8 = (String) userWebViewActivity2.f28959l.remove(str4);
                                    if (str8 != null) {
                                        new File(str8).delete();
                                    }
                                    userWebViewActivity2.C(kotlin.collections.E.O(new Pair("action", "deleteFeedbackImage"), new Pair(TmpConstant.PAYLOAD_CODE, 0), new Pair("message", ""), new Pair("data", p167n.B.f("tempImageId", str4))));
                                    break;
                            }
                        }
                    });
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            default:
                return;
        }
    }

    @JavascriptInterface
    public final void requestTokenRefresh() {
        UserWebViewActivity userWebViewActivity = this.f29035a;
        Eb.f fVar = userWebViewActivity.f28958i;
        if (fVar != null) {
            ((WebView) fVar.f1382f).post(new m0(userWebViewActivity, 0));
        } else {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
    }
}
