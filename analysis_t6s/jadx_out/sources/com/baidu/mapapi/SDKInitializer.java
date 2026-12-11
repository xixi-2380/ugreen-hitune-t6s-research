package com.baidu.mapapi;

import android.content.Context;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SDKInitializer {
    public static final String SDK_BROADCAST_ACTION_STRING_NETWORK_ERROR = "network error";
    public static final String SDK_BROADTCAST_ACTION_STRING_PERMISSION_CHECK_ERROR = "permission check error";
    public static final String SDK_BROADTCAST_ACTION_STRING_PERMISSION_CHECK_OK = "permission check ok";
    public static final String SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE = "error_code";
    public static final String SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_MESSAGE = "error_message";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static CoordType f17258a = CoordType.BD09LL;

    private SDKInitializer() {
    }

    public static boolean getAgreePrivacy() {
        return com.baidu.mapsdkplatform.comapi.b.c();
    }

    public static CoordType getCoordType() {
        return f17258a;
    }

    public static void initialize(Context context) {
        com.baidu.mapsdkplatform.comapi.b.a(context, false, null, null, null);
    }

    public static boolean isHttpsEnable() {
        return HttpClient.isHttpsEnable;
    }

    public static void setAgreePrivacy(Context context, boolean z10) {
        com.baidu.mapsdkplatform.comapi.b.a(context, z10);
    }

    public static void setApiKey(String str) {
        PermissionCheck.setApiKey(str);
    }

    public static void setCommonInfo(a aVar) {
        com.baidu.mapsdkplatform.comapi.b.a(aVar);
    }

    public static void setCoordType(CoordType coordType) {
        f17258a = coordType;
    }

    public static void initialize(String str, Context context) {
        com.baidu.mapsdkplatform.comapi.b.a(context, false, null, str, null);
    }

    public static void initialize(Context context, boolean z10, String str, String str2) {
        com.baidu.mapsdkplatform.comapi.b.a(context, z10, str, str2, null);
    }

    public static void setHttpsEnable(boolean z10) {
    }
}
