package com.quick.qt.commonsdk.framework;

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
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.c;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;
import com.quick.qt.commonsdk.statistics.common.ULog;
import com.quick.qt.commonsdk.statistics.idtracking.ImprintHandler;
import com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class a implements UMImprintChangeCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HandlerThread f24753a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f24754b = null;
    private static Handler c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24755d = 200;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f24756e = 273;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f24757f = 274;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f24758g = 512;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f24759h = 769;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static FileObserverC0129a f24760i = null;
    private static ConnectivityManager j = null;
    private static NetworkInfo k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static IntentFilter f24761l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f24762m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static ArrayList<UMSenderStateNotify> f24763n = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f24766q = "report_policy";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f24767r = "report_interval";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f24769t = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f24770u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f24771v = 90;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static BroadcastReceiver f24772y;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Object f24764o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static ReentrantLock f24765p = new ReentrantLock();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f24768s = false;
    private static int w = 3;
    private static Object x = new Object();

    /* JADX INFO: renamed from: com.quick.qt.commonsdk.framework.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class FileObserverC0129a extends FileObserver {
        public FileObserverC0129a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i3, String str) {
            if ((i3 & 8) != 8) {
                return;
            }
            ULog.d("--->>> envelope file created >>> " + str);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            a.c(273);
        }
    }

    static {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            j = (ConnectivityManager) appContext.getSystemService("connectivity");
        }
        f24772y = new BroadcastReceiver() { // from class: com.quick.qt.commonsdk.framework.a.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                int size;
                if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    Context appContext2 = UMModuleRegister.getAppContext();
                    try {
                        if (a.j != null) {
                            NetworkInfo unused = a.k = a.j.getActiveNetworkInfo();
                            if (a.k == null || !a.k.isAvailable()) {
                                ULog.i("--->>> network disconnected.");
                                boolean unused2 = a.f24762m = false;
                                return;
                            }
                            ULog.i("--->>> network isAvailable, check if there are any files to send.");
                            boolean unused3 = a.f24762m = true;
                            synchronized (a.f24764o) {
                                try {
                                    if (a.f24763n != null && (size = a.f24763n.size()) > 0) {
                                        for (int i3 = 0; i3 < size; i3++) {
                                            ((UMSenderStateNotify) a.f24763n.get(i3)).onConnectionAvailable();
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "网络状态通知：尝试发送 MSG_PROCESS_NEXT");
                            a.d();
                            a.k.getType();
                        }
                    } catch (Throwable th2) {
                        UMCrashManager.reportCrash(appContext2, th2);
                    }
                }
            }
        };
    }

    public a(Context context, Handler handler) {
        j = (ConnectivityManager) UMModuleRegister.getAppContext().getSystemService("connectivity");
        c = handler;
        try {
            if (f24753a == null) {
                HandlerThread handlerThread = new HandlerThread("NetWorkSender");
                f24753a = handlerThread;
                handlerThread.start();
                if (f24760i == null) {
                    FileObserverC0129a fileObserverC0129a = new FileObserverC0129a(UMFrUtils.getEnvelopeDirPath(context));
                    f24760i = fileObserverC0129a;
                    fileObserverC0129a.startWatching();
                    ULog.d("--->>> FileMonitor has already started!");
                }
                n();
                if (f24754b == null) {
                    f24754b = new Handler(f24753a.getLooper()) { // from class: com.quick.qt.commonsdk.framework.a.2
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            int i3 = message.what;
                            if (i3 != 273) {
                                if (i3 == 274) {
                                    a.p();
                                    return;
                                } else {
                                    if (i3 != 512) {
                                        return;
                                    }
                                    a.q();
                                    return;
                                }
                            }
                            ULog.d("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
                            try {
                                if (a.f24765p.tryLock(1L, TimeUnit.SECONDS)) {
                                    try {
                                        a.r();
                                    } catch (Throwable unused) {
                                    }
                                    a.f24765p.unlock();
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                    };
                }
                ImprintHandler.getImprintService(context).registImprintCallback(f24766q, this);
                ImprintHandler.getImprintService(context).registImprintCallback(f24767r, this);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }

    public static int b() {
        int i3;
        synchronized (x) {
            i3 = w;
        }
        return i3;
    }

    public static void c() {
    }

    public static void d() {
        if (f24765p.tryLock()) {
            try {
                b(273);
            } finally {
                f24765p.unlock();
            }
        }
    }

    public static void e() {
        a(274, 3000);
    }

    private void n() {
        synchronized (x) {
            try {
                if ("11".equals(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f24766q, "11"))) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                    f24768s = true;
                    w = 3;
                    int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f24767r, "3")).intValue();
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + iIntValue);
                    if (iIntValue < 1 || iIntValue > 90) {
                        w = 3;
                    } else {
                        w = iIntValue * 1000;
                    }
                } else {
                    f24768s = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void o() {
        if (f24753a != null) {
            f24753a = null;
        }
        if (f24754b != null) {
            f24754b = null;
        }
        if (c != null) {
            c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p() {
        int size;
        synchronized (f24764o) {
            try {
                ArrayList<UMSenderStateNotify> arrayList = f24763n;
                if (arrayList != null && (size = arrayList.size()) > 0) {
                    for (int i3 = 0; i3 < size; i3++) {
                        f24763n.get(i3).onSenderIdle();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r() {
        ULog.d("--->>> handleProcessNext: Enter...");
        if (f24762m) {
            Context appContext = UMModuleRegister.getAppContext();
            try {
                if (UMFrUtils.envelopeFileNumber(appContext) > 0) {
                    ULog.d("--->>> The envelope file exists.");
                    if (UMFrUtils.envelopeFileNumber(appContext) > 200) {
                        ULog.d("--->>> Number of envelope files is greater than 200, remove old files first.");
                        UMFrUtils.removeRedundantEnvelopeFiles(appContext, 200);
                    }
                    File envelopeFile = UMFrUtils.getEnvelopeFile(appContext);
                    if (envelopeFile != null) {
                        String path = envelopeFile.getPath();
                        ULog.d("--->>> Ready to send envelope file [" + path + "].");
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> Ready to send envelope file [ " + path + "].");
                        if (!new c(appContext).a(envelopeFile)) {
                            ULog.d("--->>> Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.d("--->>> Send envelope file success, delete it.");
                        if (!UMFrUtils.removeEnvelopeFile(envelopeFile)) {
                            ULog.d("--->>> Failed to delete already processed file. We try again after delete failed.");
                            UMFrUtils.removeEnvelopeFile(envelopeFile);
                        }
                        c(273);
                        return;
                    }
                }
                e();
            } catch (Throwable th) {
                UMCrashManager.reportCrash(appContext, th);
            }
        }
    }

    @Override // com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        synchronized (x) {
            try {
                if (f24766q.equals(str)) {
                    if ("11".equals(str2)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                        f24768s = true;
                    } else {
                        f24768s = false;
                    }
                }
                if (f24767r.equals(str)) {
                    int iIntValue = Integer.valueOf(str2).intValue();
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + iIntValue);
                    if (iIntValue < 1 || iIntValue > 90) {
                        w = 3000;
                    } else {
                        w = iIntValue * 1000;
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> really set report_interval value to: " + w);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(int i3) {
        Handler handler;
        if (!f24762m || (handler = f24754b) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i3;
        f24754b.sendMessage(messageObtainMessage);
    }

    public static void a(Context context) {
        if (j != null || context == null) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        j = connectivityManager;
        if (connectivityManager != null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> createCMIfNeeded:注册网络状态监听器。");
            b(context);
        }
    }

    public static void b(Context context) {
        if (DeviceConfig.checkPermission(context, "android.permission.ACCESS_NETWORK_STATE") && j != null && f24761l == null) {
            IntentFilter intentFilter = new IntentFilter();
            f24761l = intentFilter;
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            if (f24772y != null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 注册网络状态监听器。");
                if (Build.VERSION.SDK_INT >= 33) {
                    context.registerReceiver(f24772y, f24761l, 2);
                } else {
                    context.registerReceiver(f24772y, f24761l);
                }
            }
        }
    }

    public static void a(UMSenderStateNotify uMSenderStateNotify) {
        synchronized (f24764o) {
            try {
                if (f24763n == null) {
                    f24763n = new ArrayList<>();
                }
                if (uMSenderStateNotify != null) {
                    for (int i3 = 0; i3 < f24763n.size(); i3++) {
                        if (uMSenderStateNotify == f24763n.get(i3)) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> addConnStateObserver: input item has exist.");
                            return;
                        }
                    }
                    f24763n.add(uMSenderStateNotify);
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), th);
            }
        }
    }

    private static void b(int i3) {
        Handler handler;
        if (!f24762m || (handler = f24754b) == null || handler.hasMessages(i3)) {
            return;
        }
        Message messageObtainMessage = f24754b.obtainMessage();
        messageObtainMessage.what = i3;
        f24754b.sendMessage(messageObtainMessage);
    }

    public static boolean a() {
        boolean z10;
        synchronized (x) {
            z10 = f24768s;
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q() {
    }

    private static void a(int i3, long j2) {
        Handler handler;
        if (!f24762m || (handler = f24754b) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i3;
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> sendMsgDelayed: " + j2);
        f24754b.sendMessageDelayed(messageObtainMessage, j2);
    }

    private static void a(int i3, int i10) {
        Handler handler;
        if (!f24762m || (handler = f24754b) == null) {
            return;
        }
        handler.removeMessages(i3);
        Message messageObtainMessage = f24754b.obtainMessage();
        messageObtainMessage.what = i3;
        f24754b.sendMessageDelayed(messageObtainMessage, i10);
    }
}
