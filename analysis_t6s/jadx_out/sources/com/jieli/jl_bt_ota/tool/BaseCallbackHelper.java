package com.jieli.jl_bt_ota.tool;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseCallbackHelper<T> {
    protected final ArrayList<T> callbacks = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f22807a = new Handler(Looper.getMainLooper());

    public boolean addCallback(T t3) {
        if (t3 == null) {
            return false;
        }
        boolean zContains = this.callbacks.contains(t3);
        return !zContains ? this.callbacks.add(t3) : zContains;
    }

    public void callbackEvent(ICallbackHandler<T> iCallbackHandler) {
        if (iCallbackHandler == null) {
            return;
        }
        CallbackRunnable callbackRunnable = new CallbackRunnable(this.callbacks, iCallbackHandler);
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            callbackRunnable.run();
        } else {
            this.f22807a.post(callbackRunnable);
        }
    }

    public void release() {
        this.callbacks.clear();
        this.f22807a.removeCallbacksAndMessages(null);
    }

    public boolean removeCallback(T t3) {
        if (t3 == null || this.callbacks.isEmpty()) {
            return false;
        }
        return this.callbacks.remove(t3);
    }
}
