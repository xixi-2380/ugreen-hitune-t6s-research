package com.baidu.platform.comjni.engine;

import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MessageProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseArray<List<Handler>> f19068a = new SparseArray<>();

    public static void destroy() {
        int size = f19068a.size();
        for (int i3 = 0; i3 < size; i3++) {
            SparseArray<List<Handler>> sparseArray = f19068a;
            List<Handler> list = sparseArray.get(sparseArray.keyAt(i3));
            if (list != null) {
                list.clear();
            }
        }
        f19068a.clear();
    }

    public static void dispatchMessage(int i3, int i10, int i11, long j) {
        SparseArray<List<Handler>> sparseArray = f19068a;
        synchronized (sparseArray) {
            try {
                List<Handler> list = sparseArray.get(i3);
                if (list != null && !list.isEmpty()) {
                    for (Handler handler : list) {
                        Message messageObtain = Message.obtain(handler, i3, i10, i11, Long.valueOf(j));
                        if (i3 == 41 || (i3 == 39 && (i10 == 0 || i10 == 1))) {
                            handler.handleMessage(messageObtain);
                        } else {
                            messageObtain.sendToTarget();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void registerMessageHandler(int i3, Handler handler) {
        if (handler == null) {
            return;
        }
        SparseArray<List<Handler>> sparseArray = f19068a;
        synchronized (sparseArray) {
            try {
                List<Handler> list = sparseArray.get(i3);
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(handler);
                    sparseArray.put(i3, arrayList);
                } else if (!list.contains(handler)) {
                    list.add(handler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void unRegisterMessageHandler(int i3, Handler handler) {
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            SparseArray<List<Handler>> sparseArray = f19068a;
            synchronized (sparseArray) {
                try {
                    List<Handler> list = sparseArray.get(i3);
                    if (list != null) {
                        list.remove(handler);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
