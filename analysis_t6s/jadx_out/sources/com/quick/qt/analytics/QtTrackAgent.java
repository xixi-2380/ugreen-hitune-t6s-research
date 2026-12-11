package com.quick.qt.analytics;

import android.content.Context;
import android.view.View;
import com.quick.qt.analytics.exposure.QTExposureConfig;
import com.quick.qt.analytics.exposure.QTExposureData;
import com.quick.qt.analytics.login.IUserIdChangeListener;
import com.quick.qt.analytics.share.ShareResultHandler;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class QtTrackAgent {
    public static void addExposureView(View view, QTExposureData qTExposureData) {
        MobclickAgent.addExposureView(view, qTExposureData);
    }

    public static void addUserIdChangeListener(IUserIdChangeListener iUserIdChangeListener) {
        MobclickAgent.addUserIdChangeListener(iUserIdChangeListener);
    }

    public static void clearGlobalProperties(Context context) {
        MobclickAgent.clearGlobalProperties(context);
    }

    public static void clearSuperProperties(Context context) {
        MobclickAgent.clearSuperProperties(context);
    }

    public static JSONObject constructSystemParams(Context context) {
        return MobclickAgent.constructSystemParams(context);
    }

    public static void disableActivityPageCollection() {
        MobclickAgent.disableActivityPageCollection();
    }

    public static void disableExposureCollection() {
        MobclickAgent.disableExposureCollection();
    }

    public static void disableSDK() {
        MobclickAgent.disableSDK();
    }

    public static void enableActivityPageCollection() {
        MobclickAgent.enableActivityPageCollection();
    }

    public static void enableExposureCollection() {
        MobclickAgent.enableExposureCollection();
    }

    public static void enableFragmentPageCollection(boolean z10) {
        MobclickAgent.enableFragmentPageCollection(z10);
    }

    public static void enableSDK() {
        MobclickAgent.enableSDK();
    }

    public static void enableUrlFlat(Context context, boolean z10) {
        MobclickAgent.enableUrlFlat(context, z10);
    }

    public static void eventTimerEnd(String str) {
        MobclickAgent.eventTimerEnd(str);
    }

    public static void eventTimerPause(String str) {
        MobclickAgent.eventTimerPause(str);
    }

    public static void eventTimerResume(String str) {
        MobclickAgent.eventTimerResume(str);
    }

    public static String eventTimerStart(Context context, String str) {
        return MobclickAgent.eventTimerStart(context, str);
    }

    public static b getAgent() {
        return MobclickAgent.getAgent();
    }

    public static String getGlobalProperties(Context context) {
        return MobclickAgent.getGlobalProperties(context);
    }

    public static Object getGlobalProperty(Context context, String str) {
        return MobclickAgent.getGlobalProperty(context, str);
    }

    public static Map<String, String> getRefShareParams(Context context) {
        return com.quick.qt.analytics.share.a.a(context);
    }

    public static String getSuperProperties(Context context) {
        return MobclickAgent.getSuperProperties(context);
    }

    public static Object getSuperProperty(Context context, String str) {
        return MobclickAgent.getSuperProperty(context, str);
    }

    public static void ignoreView(View view) {
        MobclickAgent.ignoreView(view);
    }

    public static void ignoreViewType(Class cls) {
        MobclickAgent.ignoreViewType(cls);
    }

    public static void onAutoEvent(Context context, String str, Map<String, Object> map, Map<String, Object> map2) {
        MobclickAgent.onAutoEvent(context, str, map, map2);
    }

    public static void onEvent(Context context, String str) {
        MobclickAgent.onEvent(context, str);
    }

    public static void onEventObject(Context context, String str, Map<String, Object> map) {
        MobclickAgent.onEventObject(context, str, map);
    }

    public static void onKillProcess(Context context) throws InterruptedException {
        MobclickAgent.onKillProcess(context);
    }

    public static void onPageEnd(String str) {
        MobclickAgent.onPageEnd(str);
    }

    public static void onPageStart(String str) {
        MobclickAgent.onPageStart(str);
    }

    public static void onPause(Context context) {
        MobclickAgent.onPause(context);
    }

    public static void onProfileSignIn(String str) {
        MobclickAgent.onProfileSignIn(str);
    }

    public static void onProfileSignOff() {
        MobclickAgent.onProfileSignOff();
    }

    public static void onResume(Context context) {
        MobclickAgent.onResume(context);
    }

    public static void registerABTestProperty(Context context, JSONArray jSONArray) {
        MobclickAgent.registerABTestProperty(context, jSONArray);
    }

    public static void registerGlobalProperties(Context context, Map<String, Object> map) {
        MobclickAgent.registerGlobalProperties(context, map);
    }

    public static void registerSuperProperty(Context context, String str, Object obj) {
        MobclickAgent.registerSuperProperty(context, str, obj);
    }

    public static void removeExposureView(View view, String str) {
        MobclickAgent.removeExposureView(view, str);
    }

    public static void reportError(Context context, String str) {
        MobclickAgent.reportError(context, str);
    }

    public static void reportUserInfo(Context context, String str, String str2) {
        MobclickAgent.reportUserInfo(context, str, str2);
    }

    public static void requestShareParams(Context context, String str, Map<String, String> map, int i3, ShareResultHandler shareResultHandler) {
        com.quick.qt.analytics.share.a.a(context, str, map, i3, shareResultHandler);
    }

    public static void setAutoEventEnabled(boolean z10) {
        MobclickAgent.setAutoEventEnabled(z10);
    }

    public static void setExposureConfig(QTExposureConfig qTExposureConfig) {
        MobclickAgent.setExposureConfig(qTExposureConfig);
    }

    public static void setLocation(double d10, double d11) {
        MobclickAgent.setLocation(d10, d11);
    }

    public static void setPageCollectionMode(MobclickAgent.PageMode pageMode) {
        MobclickAgent.setPageCollectionMode(pageMode);
    }

    public static void setPageProperty(Context context, String str, Map<String, Object> map) {
        MobclickAgent.setPageProperty(context, str, map);
    }

    public static void setSecret(Context context, String str) {
        MobclickAgent.setSecret(context, str);
    }

    public static void setTimerProperties(String str, Map<String, Object> map) {
        MobclickAgent.setTimerProperties(str, map);
    }

    public static void setViewEventID(View view, String str) {
        MobclickAgent.setViewEventID(view, str);
    }

    public static void setViewProperties(View view, JSONObject jSONObject) {
        MobclickAgent.setViewProperties(view, jSONObject);
    }

    public static void skipMe(Context context, String str) {
        MobclickAgent.skipMe(context, str);
    }

    public static void unregisterGlobalProperty(Context context, String str) {
        MobclickAgent.unregisterGlobalProperty(context, str);
    }

    public static void unregisterSuperProperty(Context context, String str) {
        MobclickAgent.unregisterSuperProperty(context, str);
    }

    public static void onEvent(Context context, String str, String str2) {
        MobclickAgent.onEvent(context, str, str2);
    }

    public static void onEventObject(Context context, String str, Map<String, Object> map, String str2) {
        MobclickAgent.onEventObject(context, str, map, str2);
    }

    public static void onProfileSignIn(String str, String str2) {
        MobclickAgent.onProfileSignIn(str, str2);
    }

    public static void reportError(Context context, Throwable th) {
        MobclickAgent.reportError(context, th);
    }

    public static void onEvent(Context context, String str, Map<String, String> map) {
        MobclickAgent.onEvent(context, str, map);
    }
}
