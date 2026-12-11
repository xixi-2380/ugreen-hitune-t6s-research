package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAAuthParams;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15220a = "[AlcsLPBS]DefaultICAStorage";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final String f15221b = "asKey_pre_";
    protected static final String c = "asToken_pre_";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f15222f = "DefaultICAStoragePerf";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected SharedPreferences f15223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected SharedPreferences.Editor f15224e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f15225g;

    public a(Context context) {
        this.f15225g = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences(f15222f, 0);
        this.f15223d = sharedPreferences;
        this.f15224e = sharedPreferences.edit();
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b.f
    public void a(String str, String str2, String str3) {
        this.f15224e.putString(f15221b + str, str2);
        this.f15224e.putString(c + str, str3);
        this.f15224e.apply();
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b.f
    public ICAAuthParams a(String str) {
        String string = this.f15223d.getString(f15221b + str, null);
        String string2 = this.f15223d.getString(c + str, null);
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            ICAAuthParams iCAAuthParams = new ICAAuthParams();
            iCAAuthParams.accessKey = string;
            iCAAuthParams.accessToken = string2;
            return iCAAuthParams;
        }
        ALog.e(f15220a, "getAccessInfo empty id:" + str);
        return null;
    }
}
