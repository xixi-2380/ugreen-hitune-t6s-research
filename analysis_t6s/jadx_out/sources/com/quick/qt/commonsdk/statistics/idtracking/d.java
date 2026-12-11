package com.quick.qt.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.commonsdk.config.FieldManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f24901a = ak.b().b(ak.f23985m);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f24902b = "key_umeng_sp_honor_oaid";
    private static final String c = "honor_oaid";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f24903d;

    public d(Context context) {
        super(c);
        this.f24903d = context;
    }

    @Override // com.quick.qt.commonsdk.statistics.idtracking.a
    public String f() {
        if (!FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25037G)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = this.f24903d.getSharedPreferences(f24901a, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString(f24902b, "");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
