package com.ugreen.commonui.utils;

import android.os.Build;
import com.ugreen.iot.R;
import kotlin.collections.EmptyList;
import kotlin.collections.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f27745f;

    static {
        f27745f = new c(Build.VERSION.SDK_INT >= 31 ? EmptyList.INSTANCE : t.b0("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"), R.string.permission_rationale_title_location, R.string.permission_rationale_location, R.string.permission_reject_title_location, R.string.permission_reject_location);
    }
}
