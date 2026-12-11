package com.quick.qt.commonsdk.stateless;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.statistics.UMServerURL;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;
import com.quick.qt.commonsdk.statistics.common.ULog;
import java.io.File;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f24828a = 273;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f24829b = null;
    private static HandlerThread c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Handler f24830d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f24832f = 274;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f24833g = 275;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f24834h = 512;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static a f24835i = null;
    private static IntentFilter j = null;
    private static boolean k = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Object f24831e = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static LinkedList<String> f24836l = new LinkedList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static BroadcastReceiver f24837m = new BroadcastReceiver() { // from class: com.quick.qt.commonsdk.stateless.b.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ConnectivityManager connectivityManager;
            if (context == null || intent == null) {
                return;
            }
            try {
                if (intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    return;
                }
                Context unused = b.f24829b = context.getApplicationContext();
                if (b.f24829b == null || (connectivityManager = (ConnectivityManager) b.f24829b.getSystemService("connectivity")) == null) {
                    return;
                }
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>网络断连： 2号数据仓");
                    boolean unused2 = b.k = false;
                } else {
                    boolean unused3 = b.k = true;
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>网络可用： 触发2号数据仓信封消费动作。");
                    b.b(274);
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(context, th);
            }
        }
    };

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a extends FileObserver {
        public a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i3, String str) {
            if ((i3 & 8) != 8) {
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            b.a(274);
        }
    }

    public b(Context context) {
        synchronized (f24831e) {
            try {
                if (context != null) {
                    try {
                        Context applicationContext = context.getApplicationContext();
                        f24829b = applicationContext;
                        if (applicationContext != null && c == null) {
                            HandlerThread handlerThread = new HandlerThread("SL-NetWorkSender");
                            c = handlerThread;
                            handlerThread.start();
                            if (f24835i == null) {
                                String str = f24829b.getFilesDir() + File.separator + com.quick.qt.commonsdk.stateless.a.f24824f;
                                File file = new File(str);
                                if (!file.exists()) {
                                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓目录不存在，创建之。");
                                    file.mkdir();
                                }
                                a aVar = new a(str);
                                f24835i = aVar;
                                aVar.startWatching();
                                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓File Monitor启动.");
                            }
                            if (f24830d == null) {
                                f24830d = new Handler(c.getLooper()) { // from class: com.quick.qt.commonsdk.stateless.b.2
                                    @Override // android.os.Handler
                                    public void handleMessage(Message message) {
                                        int i3 = message.what;
                                        if (i3 != 512) {
                                            switch (i3) {
                                                case 273:
                                                    b.m();
                                                    return;
                                                case 274:
                                                    b.o();
                                                    return;
                                                case 275:
                                                    b.q();
                                                    break;
                                                default:
                                                    return;
                                            }
                                        }
                                        b.r();
                                    }
                                };
                            }
                            if (DeviceConfig.checkPermission(f24829b, "android.permission.ACCESS_NETWORK_STATE")) {
                                ULog.i("walle", "[stateless] begin register receiver");
                                if (j == null) {
                                    IntentFilter intentFilter = new IntentFilter();
                                    j = intentFilter;
                                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                                    if (f24837m != null) {
                                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：注册网络状态监听器。");
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            f24829b.registerReceiver(f24837m, j, 2);
                                        } else {
                                            f24829b.registerReceiver(f24837m, j);
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        UMCrashManager.reportCrash(context, th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void b(int i3) {
        Handler handler;
        try {
            if (!k || (handler = f24830d) == null || handler.hasMessages(i3)) {
                return;
            }
            Message messageObtainMessage = f24830d.obtainMessage();
            messageObtainMessage.what = i3;
            f24830d.sendMessage(messageObtainMessage);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f24829b, th);
        }
    }

    public static void c() {
        b(275);
    }

    public static void d() {
        b(512);
    }

    private static void j() {
        File[] fileArrC = d.c(f24829b);
        if (fileArrC != null) {
            if (f24836l.size() > 0) {
                f24836l.clear();
            }
            for (File file : fileArrC) {
                f24836l.add(file.getAbsolutePath());
            }
        }
    }

    private static String k() {
        try {
            String strPeek = f24836l.peek();
            if (strPeek == null) {
                return strPeek;
            }
            try {
                f24836l.removeFirst();
                return strPeek;
            } catch (Throwable unused) {
                return strPeek;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    private static void l() {
        String strPollFirst;
        byte[] bArrA;
        if (f24836l.size() <= 0) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> todoList无内容，无需处理。");
            return;
        }
        do {
            strPollFirst = f24836l.pollFirst();
            if (!TextUtils.isEmpty(strPollFirst)) {
                File file = new File(strPollFirst);
                if (file.exists()) {
                    c cVar = new c(f24829b);
                    try {
                        bArrA = d.a(strPollFirst);
                    } catch (Exception unused) {
                        bArrA = null;
                    }
                    String name = file.getName();
                    if (cVar.a(bArrA, d.c(d.d(name)), com.quick.qt.commonsdk.stateless.a.j, !TextUtils.isEmpty(name) ? name.substring(0, 1) : az.aG) && !file.delete()) {
                        file.delete();
                    }
                } else {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 信封文件不存在，处理下一个文件。");
                }
            }
        } while (strPollFirst != null);
        f24836l.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m() {
        File fileA;
        byte[] bArrA;
        if (!k || f24829b == null) {
            return;
        }
        do {
            try {
                fileA = d.a(f24829b);
                if (fileA != null && fileA.getParentFile() != null && !TextUtils.isEmpty(fileA.getParentFile().getName())) {
                    c cVar = new c(f24829b);
                    String str = new String(Base64.decode(fileA.getParentFile().getName(), 0));
                    if (com.quick.qt.commonsdk.internal.a.f24782a.equalsIgnoreCase(str) || com.quick.qt.commonsdk.internal.a.f24783b.equalsIgnoreCase(str) || com.quick.qt.commonsdk.internal.a.f24777D.equalsIgnoreCase(str)) {
                        new File(fileA.getAbsolutePath()).delete();
                    } else {
                        ULog.i("walle", "[stateless] handleProcessNext, pathUrl is " + str);
                        try {
                            bArrA = d.a(fileA.getAbsolutePath());
                        } catch (Exception unused) {
                            bArrA = null;
                        }
                        String str2 = az.aG;
                        if (UMServerURL.PATH_SHARE.equalsIgnoreCase(str)) {
                            str2 = "s";
                        }
                        if (UMServerURL.PATH_PUSH_LAUNCH.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_REGIST.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_LOG.equalsIgnoreCase(str)) {
                            str2 = "p";
                        }
                        if (!cVar.a(bArrA, str, "", str2)) {
                            ULog.i("walle", "[stateless] Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.i("walle", "[stateless] Send envelope file success, delete it.");
                        File file = new File(fileA.getAbsolutePath());
                        if (!file.delete()) {
                            ULog.i("walle", "[stateless] Failed to delete already processed file. We try again after delete failed.");
                            file.delete();
                        }
                    }
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f24829b, th);
            }
        } while (fileA != null);
        n();
    }

    private static void n() {
        try {
            File file = new File(f24829b.getFilesDir() + File.separator + com.quick.qt.commonsdk.stateless.a.f24823e);
            if (file.exists() && file.isDirectory()) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：删除stateless目录。");
                d.a(file);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o() {
        if (!k || f24829b == null) {
            return;
        }
        j();
        l();
        c();
    }

    private static void p() {
        try {
            File file = new File(f24829b.getFilesDir() + File.separator + com.quick.qt.commonsdk.stateless.a.f24823e);
            if (file.exists() && file.isDirectory()) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>2号数据仓：检测到stateless目录。");
                b(273);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q() {
        p();
    }

    public static boolean a() {
        synchronized (f24831e) {
            try {
                return f24835i != null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b() {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>信封构建成功： 触发2号数据仓信封消费动作。");
        b(274);
    }

    public static void a(int i3) {
        Handler handler;
        if (!k || (handler = f24830d) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i3;
        f24830d.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r() {
    }
}
