package com.jieli.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class HandlerManager {
    private static volatile HandlerManager mInstance;
    private final Set<Handler.Callback> callbacks = new HashSet();
    private final Handler mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.component.utils.HandlerManager.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            Iterator it = HandlerManager.this.callbacks.iterator();
            while (it.hasNext()) {
                ((Handler.Callback) it.next()).handleMessage(message);
            }
            return false;
        }
    });

    private HandlerManager() {
    }

    public static HandlerManager getInstance() {
        if (mInstance == null) {
            synchronized (HandlerManager.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new HandlerManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    public void addMsgCallback(Handler.Callback callback) {
        this.callbacks.add(callback);
    }

    public Handler getMainHandler() {
        return this.mHandler;
    }

    public void removeMsgCallback(Handler.Callback callback) {
        this.callbacks.remove(callback);
    }
}
