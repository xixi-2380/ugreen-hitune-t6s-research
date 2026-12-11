package com.baidu.mapsdkplatform.comapi.commonutils;

import android.content.Context;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver;
import com.baidu.platform.comapi.util.f;
import com.baidu.platform.comjni.map.commonmemcache.NACommonMemCache;
import com.quick.qt.analytics.pro.az;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SysUpdateUtil implements SysUpdateObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static NACommonMemCache f18079a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18080b = false;
    private static String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f18081d;

    public SysUpdateUtil() {
        f18079a = f.c();
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver
    public void init(String str) {
        if (f18079a != null) {
            if (TextUtils.isEmpty(str)) {
                str = SyncSysInfo.getPhoneInfoCache();
            }
            f18079a.a(str);
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver
    public void updateNetworkInfo(Context context) {
        NetworkUtil.updateNetworkProxy(context);
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver
    public void updateNetworkProxy(Context context) {
        NetworkInfo activeNetworkInfo = NetworkUtil.getActiveNetworkInfo(context);
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return;
        }
        String lowerCase = activeNetworkInfo.getTypeName().toLowerCase();
        if (lowerCase.equals(TmpConstant.TMP_MODEL_TYPE_ALI_WIFI) && activeNetworkInfo.isConnected()) {
            f18080b = false;
            return;
        }
        if (lowerCase.equals("mobile") || (lowerCase.equals(TmpConstant.TMP_MODEL_TYPE_ALI_WIFI) && !NetworkUtil.isWifiConnected(activeNetworkInfo))) {
            String extraInfo = activeNetworkInfo.getExtraInfo();
            f18080b = false;
            if (extraInfo == null) {
                String defaultHost = Proxy.getDefaultHost();
                int defaultPort = Proxy.getDefaultPort();
                if (defaultHost == null || defaultHost.length() <= 0) {
                    return;
                }
                if ("10.0.0.172".equals(defaultHost.trim())) {
                    c = "10.0.0.172";
                    f18081d = defaultPort;
                    f18080b = true;
                    return;
                } else {
                    if ("10.0.0.200".equals(defaultHost.trim())) {
                        c = "10.0.0.200";
                        f18081d = 80;
                        f18080b = true;
                        return;
                    }
                    return;
                }
            }
            String lowerCase2 = extraInfo.toLowerCase();
            if (lowerCase2.startsWith("cmwap") || lowerCase2.startsWith("uniwap") || lowerCase2.startsWith("3gwap")) {
                c = "10.0.0.172";
                f18081d = 80;
                f18080b = true;
            } else if (lowerCase2.startsWith("ctwap")) {
                c = "10.0.0.200";
                f18081d = 80;
                f18080b = true;
            } else if (lowerCase2.startsWith("cmnet") || lowerCase2.startsWith("uninet") || lowerCase2.startsWith("ctnet") || lowerCase2.startsWith("3gnet")) {
                f18080b = false;
            }
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver
    public void updatePhoneInfo(String str) {
        NACommonMemCache nACommonMemCache = f18079a;
        if (nACommonMemCache != null) {
            String strB = nACommonMemCache.b("logstatistics");
            f18079a.a(str);
            f18079a.b("logstatistics", strB);
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver
    public void updateZid(String str) {
        NACommonMemCache nACommonMemCache = f18079a;
        if (nACommonMemCache != null) {
            nACommonMemCache.a(az.al, str);
        }
    }
}
