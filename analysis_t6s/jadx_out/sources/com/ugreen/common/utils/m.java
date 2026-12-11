package com.ugreen.common.utils;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f27695b = kotlin.d.b(new S8.a(this, 9));
    public l c;

    public m(Context context) {
        this.f27694a = context;
    }

    public final boolean a() {
        int i3 = Build.VERSION.SDK_INT;
        Lazy lazy = this.f27695b;
        if (i3 >= 28) {
            return ((LocationManager) lazy.getValue()).isLocationEnabled();
        }
        return ((LocationManager) lazy.getValue()).isProviderEnabled("gps") || ((LocationManager) lazy.getValue()).isProviderEnabled("network");
    }
}
