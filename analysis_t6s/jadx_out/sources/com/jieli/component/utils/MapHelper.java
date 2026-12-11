package com.jieli.component.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MapHelper {
    public static boolean startBaiduNavi(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("baidumap://map/navi?query=" + str + "&src=andr.baidu.openAPIdemo"));
        context.startActivity(intent);
        return true;
    }

    public static boolean startGaoDeNavi(Context context, double d10, double d11) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("androidamap://navi?sourceApplication=appname&lat=" + d10 + "&lon=" + d11 + "&dev=0&style=2"));
        context.startActivity(intent);
        return true;
    }

    public static boolean startTengXunNavi(String str, Context context, String str2, double d10, double d11) {
        StringBuilder sb2 = new StringBuilder("qqmap://map/routeplan?type=drive&fromcoord=CurrentLocation");
        if (!TextUtils.isEmpty(str2)) {
            sb2.append("&to=");
            sb2.append(str2);
        }
        sb2.append("&tocoord=");
        sb2.append(d10);
        sb2.append(",");
        sb2.append(d11);
        sb2.append("&referer=");
        sb2.append(str);
        Intent intent = new Intent();
        intent.setData(Uri.parse(sb2.toString()));
        context.startActivity(intent);
        return true;
    }

    public static boolean startGaoDeNavi(Context context, String str, double d10, double d11) {
        Intent intent = new Intent();
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setPackage(Constants.PACKAGE_NAME_MAP_GAODE);
        StringBuilder sbO = d.o("androidamap://navi?sourceApplication=", context.getPackageName(), "&poiname=", str, "&lat=");
        sbO.append(d10);
        sbO.append("&lon=");
        sbO.append(d11);
        sbO.append("&dev=1&style=2");
        intent.setData(Uri.parse(sbO.toString()));
        context.startActivity(intent);
        return true;
    }
}
