package com.baidu.xclient.gdid.d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.xclient.gdid.e.d;

/* JADX INFO: loaded from: classes.dex */
public class b extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f19214a = "action_tir_mshield";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19215b = true;

    public final void a(Context context, Intent intent) {
        com.baidu.xclient.gdid.e.b.b().a(new c(this, intent, context));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            a(context, intent);
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
