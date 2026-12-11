package com.jieli.jl_rcsp.tool.callback;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseCallbackManager<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<T> f23360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f23361b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface CallbackImpl<T> {
        void onPost(T t3);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class CallbackRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CallbackImpl<T> f23362a;

        public CallbackRunnable(CallbackImpl<T> callbackImpl) {
            this.f23362a = callbackImpl;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BaseCallbackManager.this.f23360a.isEmpty() || this.f23362a == null) {
                return;
            }
            Iterator it = new ArrayList(BaseCallbackManager.this.f23360a).iterator();
            while (it.hasNext()) {
                this.f23362a.onPost((T) it.next());
            }
        }
    }

    public BaseCallbackManager() {
        this(new Handler(Looper.getMainLooper()));
    }

    public void callbackEvent(CallbackImpl<T> callbackImpl) {
        if (callbackImpl == null) {
            return;
        }
        CallbackRunnable callbackRunnable = new CallbackRunnable(callbackImpl);
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            this.f23361b.post(callbackRunnable);
        } else {
            callbackRunnable.run();
        }
    }

    public void registerCallback(T t3) {
        if (t3 == null || this.f23360a.contains(t3)) {
            return;
        }
        this.f23360a.add(t3);
    }

    public void release() {
        this.f23360a.clear();
        this.f23361b.removeCallbacksAndMessages(null);
    }

    public void unregisterCallback(T t3) {
        if (t3 == null || this.f23360a.isEmpty()) {
            return;
        }
        this.f23360a.remove(t3);
    }

    public BaseCallbackManager(Handler handler) {
        this.f23360a = new ArrayList<>();
        this.f23361b = handler == null ? new Handler(Looper.getMainLooper()) : handler;
    }
}
