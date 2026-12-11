package com.baidu.platform.comjni.base.longlink;

import D0.c;
import android.util.Log;
import androidx.media3.common.d;
import com.baidu.platform.comapi.b;
import com.baidu.platform.comapi.longlink.ELongLinkStatus;
import com.baidu.platform.comapi.longlink.LongLinkDataCallback;
import com.baidu.platform.comapi.longlink.LongLinkFileData;
import com.baidu.platform.comjni.JNIBaseApi;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class NALongLink extends JNIBaseApi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<Integer, LinkedList<Object>> f19066a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ELongLinkStatus[] f19067b = {ELongLinkStatus.OK, ELongLinkStatus.SendFormatError, ELongLinkStatus.SendUnRegistered, ELongLinkStatus.SendLimited, ELongLinkStatus.SendDataLenLimited, ELongLinkStatus.SendInvalidReqID, ELongLinkStatus.ResultConnectError, ELongLinkStatus.ResultSendError, ELongLinkStatus.ResultTimeout, ELongLinkStatus.ResultServerError, ELongLinkStatus.CloudStop, ELongLinkStatus.CloudRestart};

    public static long create() {
        return nativeCreate();
    }

    public static boolean init(long j, String str, String str2) {
        return nativeInit(j, str, str2);
    }

    private static native long nativeCreate();

    private static native boolean nativeInit(long j, String str, String str2);

    private static native boolean nativeRegister(long j, int i3);

    private static native int nativeRelease(long j);

    private static native int nativeSendData(long j, int i3, int i10, byte[] bArr);

    private static native int nativeSendFileData(long j, int i3, int i10, String str, ArrayList<LongLinkFileData> arrayList);

    private static native boolean nativeStart(long j);

    private static native boolean nativeStop(long j);

    private static native boolean nativeUnRegister(long j, int i3);

    public static boolean onJNILongLinkDataCallback(int i3, int i10, int i11, byte[] bArr, boolean z10) throws Exception {
        LinkedList linkedList;
        StringBuilder sbL = d.l(i3, i10, "onJNILongLinkDataCallback:", " status:", " reqId:");
        sbL.append(i11);
        sbL.append(" isPush:");
        sbL.append(z10);
        Log.e("JNILongLink", sbL.toString());
        if (i10 < 0 || i10 >= f19067b.length) {
            Log.e("JNILongLink", "invalid status = " + i10);
            if (b.e()) {
                throw new IndexOutOfBoundsException();
            }
            return false;
        }
        if (bArr == null || bArr.length <= 0) {
            bArr = new byte[0];
        }
        synchronized (NALongLink.class) {
            try {
                LinkedList<Object> linkedList2 = f19066a.get(Integer.valueOf(i3));
                linkedList = linkedList2 != null ? new LinkedList(linkedList2) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (linkedList == null || linkedList.size() <= 0) {
            return true;
        }
        for (Object obj : linkedList) {
            if (obj != null) {
                try {
                    if (obj instanceof LongLinkDataCallback) {
                        ELongLinkStatus eLongLinkStatus = f19067b[i10];
                        eLongLinkStatus.setRequestId(i11);
                        String name = obj.getClass().getName();
                        Log.d("JNILongLink", "className = " + name);
                        ((LongLinkDataCallback) obj).onReceiveData(eLongLinkStatus, i11, bArr, z10);
                        Log.d("JNILongLink", "className = " + name + "done");
                    }
                } catch (Exception e10) {
                    Log.e("JNILongLink", "className = " + obj.getClass().getName() + ",exception = " + e10.toString());
                    if (b.e()) {
                        throw e10;
                    }
                }
            }
        }
        return true;
    }

    public static boolean register(long j, int i3, Object obj) {
        boolean z10;
        if (obj != null) {
            StringBuilder sbP = c.p(i3, "register moduleId = ", ", callback = ");
            sbP.append(obj.getClass().getName());
            Log.e("JNILongLink", sbP.toString());
        } else {
            Log.e("JNILongLink", "register moduleId = " + i3 + ", callback = " + obj);
        }
        synchronized (NALongLink.class) {
            try {
                LinkedList<Object> linkedList = f19066a.get(Integer.valueOf(i3));
                if (linkedList == null) {
                    LinkedList<Object> linkedList2 = new LinkedList<>();
                    linkedList2.add(obj);
                    f19066a.put(Integer.valueOf(i3), linkedList2);
                    z10 = true;
                } else {
                    if (!linkedList.contains(obj)) {
                        linkedList.add(obj);
                        f19066a.put(Integer.valueOf(i3), linkedList);
                    }
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            return nativeRegister(j, i3);
        }
        return true;
    }

    public static int release(long j) {
        return nativeRelease(j);
    }

    public static int sendData(long j, int i3, int i10, byte[] bArr) {
        return nativeSendData(j, i3, i10, bArr);
    }

    public static int sendFileData(long j, int i3, int i10, String str, ArrayList<LongLinkFileData> arrayList) {
        return nativeSendFileData(j, i3, i10, str, arrayList);
    }

    public static boolean start(long j) {
        return nativeStart(j);
    }

    public static boolean stop(long j) {
        return nativeStop(j);
    }

    public static boolean unRegister(long j, int i3, Object obj) {
        LinkedList<Object> linkedList;
        if (obj != null) {
            StringBuilder sbP = c.p(i3, "unegister moduleId = ", ", callback = ");
            sbP.append(obj.getClass().getName());
            Log.e("JNILongLink", sbP.toString());
        } else {
            Log.e("JNILongLink", "unregister moduleId = " + i3 + ", callback = " + obj);
        }
        synchronized (NALongLink.class) {
            try {
                linkedList = f19066a.get(Integer.valueOf(i3));
                if (linkedList != null) {
                    if (obj != null) {
                        linkedList.remove(obj);
                    }
                    if (linkedList.isEmpty()) {
                        f19066a.remove(Integer.valueOf(i3));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (linkedList == null) {
            return false;
        }
        if (linkedList.isEmpty()) {
            return nativeUnRegister(j, i3);
        }
        return true;
    }
}
