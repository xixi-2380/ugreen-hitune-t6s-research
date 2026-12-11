package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b;

import android.util.Base64;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAAuthPairs;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAAuthParams;
import com.aliyun.alink.linksdk.alcs.lpbs.utils.RandomUtils;
import com.aliyun.alink.linksdk.alcs.lpbs.utils.SecureUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15226a = "2";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f15227b = "0";
    public static final String c = "1";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f15228d = "Xtau@iot";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f15229e = "Yx3DdsyetbSezlvc";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f15230f = "1";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f15231g = "001";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f15232h = "[AlcsLPBS]ICAAuthInfoCreater";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f15233i = 8;
    private static final int j = 16;

    public static ICAAuthPairs a(String str) {
        String randomString = RandomUtils.getRandomString(8);
        String randomString2 = RandomUtils.getRandomString(16);
        ICAAuthParams iCAAuthParamsA = a(randomString, randomString2, str);
        ICAAuthPairs iCAAuthPairs = new ICAAuthPairs(iCAAuthParamsA.accessKey, iCAAuthParamsA.accessToken, randomString, randomString2);
        StringBuilder sbO = androidx.media3.common.d.o("authCode:", randomString, " secret:", randomString2, " ak:");
        sbO.append(iCAAuthParamsA.accessKey);
        sbO.append(" at:");
        androidx.media3.common.d.C(sbO, iCAAuthParamsA.accessToken, f15232h);
        return iCAAuthPairs;
    }

    public static ICAAuthParams a(String str, String str2, String str3) {
        ICAAuthParams iCAAuthParams = new ICAAuthParams();
        String strL = D0.c.l(str, "1", str3, "001");
        iCAAuthParams.accessKey = strL;
        iCAAuthParams.accessToken = Base64.encodeToString(SecureUtils.getHMacSha1Str(strL, str2), 2);
        return iCAAuthParams;
    }
}
