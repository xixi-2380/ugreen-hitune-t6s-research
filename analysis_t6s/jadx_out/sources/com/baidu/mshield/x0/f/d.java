package com.baidu.mshield.x0.f;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f18498a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Looper looper, String[] strArr) {
        super(looper);
        this.f18498a = strArr;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mInstrumentation");
            declaredField.setAccessible(true);
            this.f18498a[0] = declaredField.get(objInvoke).getClass().getCanonicalName();
            Method declaredMethod = Class.forName("android.app.ActivityManagerNative").getDeclaredMethod("getDefault", null);
            declaredMethod.setAccessible(true);
            this.f18498a[1] = declaredMethod.invoke(null, null).getClass().getCanonicalName();
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
        super.handleMessage(message);
    }
}
