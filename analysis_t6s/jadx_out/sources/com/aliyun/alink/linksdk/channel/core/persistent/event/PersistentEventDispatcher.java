package com.aliyun.alink.linksdk.channel.core.persistent.event;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.aliyun.alink.linksdk.tools.AError;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PersistentEventDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected HashMap<IOnPushListener, Boolean> f15293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected HashMap<IConnectionStateListener, Boolean> f15294b;
    protected HashMap<INetSessionStateListener, Boolean> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected b f15295d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final PersistentEventDispatcher f15296a;

        static {
            PersistentEventDispatcher persistentEventDispatcher = new PersistentEventDispatcher();
            f15296a = persistentEventDispatcher;
            persistentEventDispatcher.a();
        }
    }

    public static PersistentEventDispatcher getInstance() {
        return a.f15296a;
    }

    public void a() {
        if (this.f15295d == null) {
            this.f15295d = new b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:6:0x0037, B:8:0x003b, B:9:0x0048, B:11:0x004e, B:14:0x005b, B:16:0x0069, B:19:0x0072, B:55:0x01b0, B:32:0x0089, B:34:0x00c3, B:35:0x00cb, B:37:0x00d1, B:39:0x00e5, B:40:0x00ec, B:42:0x00f2, B:46:0x0180, B:48:0x0184, B:49:0x018c, B:51:0x0192, B:53:0x01a6, B:54:0x01ac, B:44:0x0123, B:45:0x0152), top: B:59:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0123 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:6:0x0037, B:8:0x003b, B:9:0x0048, B:11:0x004e, B:14:0x005b, B:16:0x0069, B:19:0x0072, B:55:0x01b0, B:32:0x0089, B:34:0x00c3, B:35:0x00cb, B:37:0x00d1, B:39:0x00e5, B:40:0x00ec, B:42:0x00f2, B:46:0x0180, B:48:0x0184, B:49:0x018c, B:51:0x0192, B:53:0x01a6, B:54:0x01ac, B:44:0x0123, B:45:0x0152), top: B:59:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0152 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:6:0x0037, B:8:0x003b, B:9:0x0048, B:11:0x004e, B:14:0x005b, B:16:0x0069, B:19:0x0072, B:55:0x01b0, B:32:0x0089, B:34:0x00c3, B:35:0x00cb, B:37:0x00d1, B:39:0x00e5, B:40:0x00ec, B:42:0x00f2, B:46:0x0180, B:48:0x0184, B:49:0x018c, B:51:0x0192, B:53:0x01a6, B:54:0x01ac, B:44:0x0123, B:45:0x0152), top: B:59:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0184 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:6:0x0037, B:8:0x003b, B:9:0x0048, B:11:0x004e, B:14:0x005b, B:16:0x0069, B:19:0x0072, B:55:0x01b0, B:32:0x0089, B:34:0x00c3, B:35:0x00cb, B:37:0x00d1, B:39:0x00e5, B:40:0x00ec, B:42:0x00f2, B:46:0x0180, B:48:0x0184, B:49:0x018c, B:51:0x0192, B:53:0x01a6, B:54:0x01ac, B:44:0x0123, B:45:0x0152), top: B:59:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0192 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:6:0x0037, B:8:0x003b, B:9:0x0048, B:11:0x004e, B:14:0x005b, B:16:0x0069, B:19:0x0072, B:55:0x01b0, B:32:0x0089, B:34:0x00c3, B:35:0x00cb, B:37:0x00d1, B:39:0x00e5, B:40:0x00ec, B:42:0x00f2, B:46:0x0180, B:48:0x0184, B:49:0x018c, B:51:0x0192, B:53:0x01a6, B:54:0x01ac, B:44:0x0123, B:45:0x0152), top: B:59:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00f2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0123, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x0152, please report this as an issue */
    public void broadcastMessage(int i3, String str, byte[] bArr, int i10, String str2) {
        HashMap<IConnectionStateListener, Boolean> map;
        StringBuilder sbN = d.n("broadcastMessage() called with: what = [", i3, "], method = [", str, "], content = [");
        sbN.append(bArr);
        sbN.append("], errorCode = [");
        sbN.append(i10);
        sbN.append("], message = [");
        sbN.append(str2);
        sbN.append("]");
        com.aliyun.alink.linksdk.channel.core.b.a.a("PersistentEventDispatch", sbN.toString());
        synchronized (this) {
            if (i3 == 3) {
                try {
                    HashMap<IOnPushListener, Boolean> map2 = this.f15293a;
                    if (map2 != null) {
                        map2.keySet();
                        for (IOnPushListener iOnPushListener : this.f15293a.keySet()) {
                            if (iOnPushListener.shouldHandle(str)) {
                                if (this.f15293a.get(iOnPushListener).booleanValue()) {
                                    this.f15295d.a(3, iOnPushListener, str, bArr);
                                } else {
                                    iOnPushListener.onCommand(str, bArr);
                                }
                            }
                        }
                    } else if (i3 != 1 || i3 == 2 || i3 == 7) {
                        if (i3 == 1) {
                            com.aliyun.alink.linksdk.channel.core.b.a.b("PersistentEventDispatch", "mqtt connected, method = [" + str + "], content = [" + bArr + "], errorCode = [" + i10 + "], message = [" + str2 + "]");
                        } else if (i3 == 2) {
                            com.aliyun.alink.linksdk.channel.core.b.a.c("PersistentEventDispatch", "mqtt disconnected, method = [" + str + "], content = [" + bArr + "], errorCode = [" + i10 + "], message = [" + str2 + "]");
                        } else {
                            com.aliyun.alink.linksdk.channel.core.b.a.d("PersistentEventDispatch", "mqtt connect fail, method = [" + str + "], content = [" + bArr + "], errorCode = [" + i10 + "], message = [" + str2 + "]");
                        }
                        map = this.f15294b;
                        if (map != null) {
                            for (IConnectionStateListener iConnectionStateListener : map.keySet()) {
                                if (this.f15294b.get(iConnectionStateListener).booleanValue()) {
                                    this.f15295d.a(i3, iConnectionStateListener, i10, str2);
                                } else {
                                    a(i3, iConnectionStateListener, i10, str2);
                                }
                            }
                        }
                    } else if (i3 == 5 || i3 == 6 || i3 == 4) {
                        com.aliyun.alink.linksdk.channel.core.b.a.d("PersistentEventDispatch", "mqtt session fail, what = [" + i3 + "], method = [" + str + "], content = [" + bArr + "], errorCode = [" + i10 + "], message = [" + str2 + "]");
                        HashMap<INetSessionStateListener, Boolean> map3 = this.c;
                        if (map3 != null) {
                            for (INetSessionStateListener iNetSessionStateListener : map3.keySet()) {
                                if (this.c.get(iNetSessionStateListener).booleanValue()) {
                                    this.f15295d.a(i3, iNetSessionStateListener, i10, (String) null);
                                } else {
                                    a(i3, iNetSessionStateListener);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else if (i3 != 1) {
                if (i3 == 1) {
                    com.aliyun.alink.linksdk.channel.core.b.a.b("PersistentEventDispatch", "mqtt connected, method = [" + str + "], content = [" + bArr + "], errorCode = [" + i10 + "], message = [" + str2 + "]");
                } else if (i3 == 2) {
                    com.aliyun.alink.linksdk.channel.core.b.a.c("PersistentEventDispatch", "mqtt disconnected, method = [" + str + "], content = [" + bArr + "], errorCode = [" + i10 + "], message = [" + str2 + "]");
                } else {
                    com.aliyun.alink.linksdk.channel.core.b.a.d("PersistentEventDispatch", "mqtt connect fail, method = [" + str + "], content = [" + bArr + "], errorCode = [" + i10 + "], message = [" + str2 + "]");
                }
                map = this.f15294b;
                if (map != null) {
                    while (r10.hasNext()) {
                        if (this.f15294b.get(iConnectionStateListener).booleanValue()) {
                            this.f15295d.a(i3, iConnectionStateListener, i10, str2);
                        } else {
                            a(i3, iConnectionStateListener, i10, str2);
                        }
                    }
                }
            } else {
                if (i3 == 1) {
                    com.aliyun.alink.linksdk.channel.core.b.a.b("PersistentEventDispatch", "mqtt connected, method = [" + str + "], content = [" + bArr + "], errorCode = [" + i10 + "], message = [" + str2 + "]");
                } else if (i3 == 2) {
                    com.aliyun.alink.linksdk.channel.core.b.a.c("PersistentEventDispatch", "mqtt disconnected, method = [" + str + "], content = [" + bArr + "], errorCode = [" + i10 + "], message = [" + str2 + "]");
                } else {
                    com.aliyun.alink.linksdk.channel.core.b.a.d("PersistentEventDispatch", "mqtt connect fail, method = [" + str + "], content = [" + bArr + "], errorCode = [" + i10 + "], message = [" + str2 + "]");
                }
                map = this.f15294b;
                if (map != null) {
                    while (r10.hasNext()) {
                        if (this.f15294b.get(iConnectionStateListener).booleanValue()) {
                            this.f15295d.a(i3, iConnectionStateListener, i10, str2);
                        } else {
                            a(i3, iConnectionStateListener, i10, str2);
                        }
                    }
                }
            }
        }
    }

    public void registerNetSessionStateListener(INetSessionStateListener iNetSessionStateListener, boolean z10) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("PersistentEventDispatch", "registerNetSessionStateListener()");
        synchronized (this) {
            try {
                if (iNetSessionStateListener == null) {
                    return;
                }
                if (this.c == null) {
                    this.c = new HashMap<>();
                }
                this.c.put(iNetSessionStateListener, Boolean.valueOf(z10));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void registerOnPushListener(IOnPushListener iOnPushListener, boolean z10) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("PersistentEventDispatch", "registerOnPushListener() needUISafety=" + z10);
        synchronized (this) {
            try {
                if (iOnPushListener == null) {
                    return;
                }
                if (this.f15293a == null) {
                    this.f15293a = new HashMap<>();
                }
                this.f15293a.put(iOnPushListener, Boolean.valueOf(z10));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void registerOnTunnelStateListener(IConnectionStateListener iConnectionStateListener, boolean z10) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("PersistentEventDispatch", "registerOnTunnelStateListener() called with: listener = [" + iConnectionStateListener + "], needUISafety = [" + z10 + "]");
        synchronized (this) {
            try {
                if (iConnectionStateListener == null) {
                    return;
                }
                if (this.f15294b == null) {
                    this.f15294b = new HashMap<>();
                }
                this.f15294b.put(iConnectionStateListener, Boolean.valueOf(z10));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterNetSessionStateListener(INetSessionStateListener iNetSessionStateListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("PersistentEventDispatch", "unregisterNetSessionStateListener()");
        synchronized (this) {
            if (iNetSessionStateListener != null) {
                try {
                    HashMap<INetSessionStateListener, Boolean> map = this.c;
                    if (map != null && map.size() > 0) {
                        this.c.remove(iNetSessionStateListener);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void unregisterOnPushListener(IOnPushListener iOnPushListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("PersistentEventDispatch", "unregisterOnPushListener() called with: listener = [" + iOnPushListener + "]");
        synchronized (this) {
            if (iOnPushListener != null) {
                try {
                    HashMap<IOnPushListener, Boolean> map = this.f15293a;
                    if (map != null && map.size() > 0) {
                        this.f15293a.remove(iOnPushListener);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void unregisterOnTunnelStateListener(IConnectionStateListener iConnectionStateListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("PersistentEventDispatch", "unregisterOnTunnelStateListener() called with: listener = [" + iConnectionStateListener + "]");
        synchronized (this) {
            if (iConnectionStateListener != null) {
                try {
                    HashMap<IConnectionStateListener, Boolean> map = this.f15294b;
                    if (map != null && map.size() > 0) {
                        this.f15294b.remove(iConnectionStateListener);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private PersistentEventDispatcher() {
        this.f15293a = null;
        this.f15294b = null;
        this.c = null;
        this.f15295d = null;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b extends Handler {
        public b() {
            super(Looper.getMainLooper());
        }

        public void a(int i3, Object obj, int i10, String str) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.what = i3;
            messageObtainMessage.obj = new a(obj, i10, str);
            sendMessageDelayed(messageObtainMessage, 10L);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj;
            if (message == null || (obj = message.obj) == null || !(obj instanceof a)) {
                return;
            }
            a aVar = (a) obj;
            Object obj2 = aVar.f15297a;
            if (obj2 instanceof IOnPushListener) {
                IOnPushListener iOnPushListener = (IOnPushListener) obj2;
                if (message.what == 3) {
                    iOnPushListener.onCommand(aVar.f15299d, aVar.f15300e);
                    return;
                }
                return;
            }
            if (obj2 instanceof IConnectionStateListener) {
                PersistentEventDispatcher.a(message.what, (IConnectionStateListener) obj2, aVar.c, aVar.f15298b);
            } else if (obj2 instanceof INetSessionStateListener) {
                PersistentEventDispatcher.a(message.what, (INetSessionStateListener) obj2);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f15297a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f15298b;
            public int c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public String f15299d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public byte[] f15300e;

            public a(Object obj, int i3, String str) {
                this.f15297a = obj;
                this.c = i3;
                this.f15298b = str;
            }

            public a(Object obj, String str, byte[] bArr) {
                this.f15297a = obj;
                this.f15299d = str;
                this.f15300e = bArr;
            }
        }

        public void a(int i3, Object obj, String str, byte[] bArr) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.what = i3;
            messageObtainMessage.obj = new a(obj, str, bArr);
            sendMessageDelayed(messageObtainMessage, 10L);
        }
    }

    public static void a(int i3, IConnectionStateListener iConnectionStateListener, int i10, String str) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("PersistentEventDispatch", "OnTunnelState()");
        if (iConnectionStateListener != null) {
            try {
                if (i3 == 1) {
                    iConnectionStateListener.onConnected();
                    return;
                }
                if (i3 == 2) {
                    iConnectionStateListener.onDisconnect();
                } else if (i3 == 7) {
                    AError aError = new AError();
                    aError.setCode(i10);
                    aError.setMsg(str);
                    iConnectionStateListener.onConnectFail(JSON.toJSONString(aError));
                }
            } catch (Exception unused) {
                com.aliyun.alink.linksdk.channel.core.b.a.d("PersistentEventDispatch", "catch exception from IConnectionStateListener");
            }
        }
    }

    public static void a(int i3, INetSessionStateListener iNetSessionStateListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("PersistentEventDispatch", "OnSessionState()");
        if (iNetSessionStateListener != null) {
            try {
                if (i3 == 5) {
                    iNetSessionStateListener.onSessionEffective();
                } else if (i3 == 6) {
                    iNetSessionStateListener.onSessionInvalid();
                } else if (i3 == 4) {
                    iNetSessionStateListener.onNeedLogin();
                }
            } catch (Exception unused) {
                com.aliyun.alink.linksdk.channel.core.b.a.d("PersistentEventDispatch", "catch exception from INetSessionStateListener");
            }
        }
    }
}
