package com.ugreen.iot.base;

import android.content.Intent;
import android.os.Process;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.mars.xlog.Log;
import com.ugreen.iot.ui.SplashActivity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MyApplication f28378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f28379b = Thread.getDefaultUncaughtExceptionHandler();

    public r(MyApplication myApplication) {
        this.f28378a = myApplication;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable ex) {
        MyApplication myApplication = this.f28378a;
        kotlin.jvm.internal.h.g(thread, "thread");
        kotlin.jvm.internal.h.g(ex, "ex");
        try {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e("GlobalException App crashed", ex.getMessage());
            Log.e("GlobalException App crashed", android.util.Log.getStackTraceString(ex));
            Log.appenderFlushSync(true);
            Log.LogInstance logInstance = com.ugreen.common.l.f27668b;
            if (logInstance != null) {
                logInstance.appenderFlushSync();
            }
            Log.i("DiffCode", "domestic crashReport");
            CrashReport.postCatchedException(ex, thread);
            Intent intent = new Intent(myApplication, (Class<?>) SplashActivity.class);
            intent.setFlags(335577088);
            intent.putExtra("from_crash", true);
            Thread.sleep(300L);
            myApplication.startActivity(intent);
            Process.killProcess(Process.myPid());
            System.exit(1);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        } catch (Exception unused) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f28379b;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, ex);
            }
        }
    }
}
