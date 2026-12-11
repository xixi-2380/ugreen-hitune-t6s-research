package com.ugreen.common;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f27665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f27666b;

    public j(Looper looper, Object obj, Function2 function2) {
        super(looper);
        this.f27665a = function2;
        this.f27666b = new WeakReference(obj);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        kotlin.jvm.internal.h.g(msg, "msg");
        Object obj = this.f27666b.get();
        if (obj != null) {
            this.f27665a.invoke(obj, msg);
        }
    }
}
