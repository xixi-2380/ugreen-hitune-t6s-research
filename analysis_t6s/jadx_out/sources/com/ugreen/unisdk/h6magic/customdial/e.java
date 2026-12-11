package com.ugreen.unisdk.h6magic.customdial;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.p011lifecycle.N;
import com.google.gson.Gson;
import com.jieli.bmp_convert.BmpConvert;
import com.jieli.jl_bt_ota.util.PreferencesHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile e f29903g;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f29906d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BmpConvert f29908f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f29904a = new N();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f29905b = new N();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f29907e = e.class.getSimpleName();

    public e(Context context) {
        this.c = new ArrayList();
        this.f29906d = new HashMap();
        Context applicationContext = context.getApplicationContext();
        this.f29908f = new BmpConvert();
        SharedPreferences sharedPreferences = PreferencesHelper.getSharedPreferences(applicationContext);
        String string = sharedPreferences.getString("key_custom_dial_list", "");
        if (!TextUtils.isEmpty(string)) {
            this.c = (List) new Gson().fromJson(string, new b().getType());
        }
        String string2 = sharedPreferences.getString("key_custom_dial_use_ids", "");
        if (!TextUtils.isEmpty(string2)) {
            this.f29906d = (Map) new Gson().fromJson(string2, new c().getType());
        }
        p265va.c.e().registerOnWatchCallback(new d(this, 0));
    }
}
