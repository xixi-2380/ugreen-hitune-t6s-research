package com.quick.qt.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.commonsdk.config.FieldManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class j extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f24922a = ak.b().b(ak.f23985m);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f24923b = "key_umeng_sp_oaid";
    public static final String c = "key_umeng_sp_oaid_required_time";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f24924d = "oaid";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f24925e;

    public j(Context context) {
        super(f24924d);
        this.f24925e = context;
    }

    @Override // com.quick.qt.commonsdk.statistics.idtracking.a
    public String f() {
        if (!FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25037G)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = this.f24925e.getSharedPreferences(f24922a, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString(f24923b, "");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
