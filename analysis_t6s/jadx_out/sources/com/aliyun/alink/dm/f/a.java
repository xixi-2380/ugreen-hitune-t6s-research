package com.aliyun.alink.dm.f;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.aliyun.alink.dm.api.DeviceInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f14858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceInfo f14859b;

    /* JADX INFO: renamed from: com.aliyun.alink.dm.f.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0053a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f14860a = new a();
    }

    public static a a() {
        return C0053a.f14860a;
    }

    public void b() {
        this.f14859b = null;
    }

    public Context c() {
        return this.f14858a;
    }

    public DeviceInfo d() {
        return this.f14859b;
    }

    private a() {
        this.f14858a = null;
        this.f14859b = null;
    }

    public void a(Context context, DeviceInfo deviceInfo) {
        this.f14858a = context.getApplicationContext();
        this.f14859b = deviceInfo;
    }

    public boolean a(String str, String str2) {
        com.aliyun.alink.dm.k.a.a("LocalData", d.i("writeSPData() called with: key = [", str, "], data = [", str2, "]"));
        if (c() == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            SharedPreferences.Editor editorEdit = c().getSharedPreferences("linkkit-data", 0).edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return true;
        }
    }

    public String a(String str) {
        com.aliyun.alink.dm.k.a.a("LocalData", "readSPData() called with: key = [" + str + "]");
        if (c() == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return c().getSharedPreferences("linkkit-data", 0).getString(str, null);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
