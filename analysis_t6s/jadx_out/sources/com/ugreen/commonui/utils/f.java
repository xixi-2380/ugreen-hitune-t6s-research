package com.ugreen.commonui.utils;

import android.os.Build;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f27748f;

    static {
        f27748f = new f(kotlin.reflect.full.a.H(Build.VERSION.SDK_INT >= 33 ? "android.permission.POST_NOTIFICATIONS" : ""), R.string.permission_rationale_title_notification, R.string.permission_rationale_notification, R.string.permission_reject_title_notification, R.string.permission_reject_notification);
    }
}
