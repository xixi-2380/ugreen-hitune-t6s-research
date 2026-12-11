package com.jieli.bluetooth_connect.tool;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseCbManager<T> {
    private final ArrayList<T> mListeners = new ArrayList<>();
    private final Handler mUIHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface CallbackImpl<T> {
        void onCallback(T t3);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class CallbackRunnable implements Runnable {
        private final CallbackImpl<T> mImpl;

        public CallbackRunnable(CallbackImpl<T> callbackImpl) {
            this.mImpl = callbackImpl;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mImpl == null || BaseCbManager.this.mListeners.isEmpty()) {
                return;
            }
            Iterator it = new ArrayList(BaseCbManager.this.mListeners).iterator();
            while (it.hasNext()) {
                this.mImpl.onCallback((T) it.next());
            }
        }
    }

    public boolean addListener(T t3) {
        if (t3 == null) {
            return false;
        }
        if (this.mListeners.contains(t3)) {
            return true;
        }
        return this.mListeners.add(t3);
    }

    public void callbackEvent(CallbackImpl<T> callbackImpl) {
        if (callbackImpl == null) {
            return;
        }
        CallbackRunnable callbackRunnable = new CallbackRunnable(callbackImpl);
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            this.mUIHandler.post(callbackRunnable);
        } else {
            callbackRunnable.run();
        }
    }

    public void destroy() {
        this.mListeners.clear();
        this.mUIHandler.removeCallbacksAndMessages(null);
    }

    public boolean removeListener(T t3) {
        if (t3 == null || this.mListeners.isEmpty()) {
            return false;
        }
        return this.mListeners.remove(t3);
    }
}
