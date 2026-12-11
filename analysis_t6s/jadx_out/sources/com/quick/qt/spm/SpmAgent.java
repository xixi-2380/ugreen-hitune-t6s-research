package com.quick.qt.spm;

import android.content.Context;
import android.webkit.WebView;
import com.quick.qt.analytics.AnalyticsConfig;
import com.quick.qt.commonsdk.debug.UMLog;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.spm.ext.IWebViewJSBridgeEventListener;
import com.quick.qt.spm.ext.d;
import com.quick.qt.spm.ext.f;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class SpmAgent {
    private static final String TAG = "SpmAgent";
    public static a customProperties = a.CustomProperties;
    public static a transProperties = a.TransProperties;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum a {
        CustomProperties,
        TransProperties
    }

    public static void CALL(String str) {
        f.a().a(str);
    }

    public static void addWebViewJSBridgeEventListener(IWebViewJSBridgeEventListener iWebViewJSBridgeEventListener) {
        f.a().a(iWebViewJSBridgeEventListener);
    }

    public static void attach(WebView webView) {
        if (AnalyticsConfig.enable) {
            f.a().a(webView);
        } else {
            UMLog.mutlInfo(1, "您已关闭使用统计功能");
            UMRTLog.w(UMRTLog.RTLOG_TAG, "--->>> 已关闭使用统计功能 attach");
        }
    }

    public static void attachX5(Object obj) {
        if (AnalyticsConfig.enable) {
            f.a().a(obj);
        } else {
            UMLog.mutlInfo(1, "您已关闭使用统计功能");
            UMRTLog.w(UMRTLog.RTLOG_TAG, "--->>> 已关闭使用统计功能 attachX5");
        }
    }

    public static void detach() {
        f.a().b();
    }

    public static String env() {
        return f.a().c();
    }

    public static Map<String, Object> getEkvUrls(Context context) {
        return d.a().k();
    }

    public static Map<String, Object> getExeraArgs(Context context) {
        return d.a().j();
    }

    public static String getPageCnt() {
        return d.a().h();
    }

    public static Map<String, Object> getPageProperties(String str) {
        return d.a().g(str);
    }

    public static <T> T getPageProperty(String str, String str2, a aVar) {
        return (T) d.a().a(str, str2, aVar);
    }

    public static String getPageRef() {
        return d.a().g();
    }

    public static Map<String, Object> getPageUrls(Context context) {
        return d.a().l();
    }

    public static String getSpmCnt() {
        return d.a().d();
    }

    public static String getSpmPre() {
        return d.a().b();
    }

    public static String getSpmUrl() {
        return d.a().c();
    }

    public static String getSpmVersion() {
        return "1.9.2.PX";
    }

    public static String getUrlCnt() {
        return d.a().f();
    }

    public static String getUrlRef() {
        return d.a().e();
    }

    public static void init(Context context) {
        f.a().a(context);
    }

    public static void offerEkvUrl(Context context, String str) {
        d.a().e(str);
    }

    public static void offerPageUrl(Context context, String str) {
        d.a().d(str);
    }

    public static void pageBegin(Context context, String str, String str2, Map<String, Object> map) {
        d.a().a(str, "", str2, map);
    }

    public static void pageEnd(Context context) {
    }

    public static void setPageProperty(Context context, String str, Map<String, Object> map) {
        d.a().a(str, map);
    }

    public static void updateCurSpm(Context context, String str) {
        d.a().f(str);
    }

    public static void updateNextPageProperties(Map<String, Object> map) {
        d.a().a(map);
    }

    public static String version() {
        return "1.9.2.PX";
    }

    public static void pageEnd(Context context, String str) {
        d.a().a(context, str);
    }
}
