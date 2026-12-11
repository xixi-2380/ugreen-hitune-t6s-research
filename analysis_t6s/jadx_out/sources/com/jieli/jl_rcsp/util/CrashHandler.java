package com.jieli.jl_rcsp.util;

import D0.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    public static final String TAG = "CrashHandler";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile CrashHandler f23460e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f23461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f23462b;
    public final Map<String, String> c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OnExceptionListener f23463d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnExceptionListener {
        void onException(Throwable th);
    }

    public static CrashHandler getInstance() {
        if (f23460e == null) {
            synchronized (CrashHandler.class) {
                try {
                    if (f23460e == null) {
                        f23460e = new CrashHandler();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f23460e;
    }

    public final boolean a(Throwable th) {
        if (th == null) {
            return false;
        }
        OnExceptionListener onExceptionListener = this.f23463d;
        if (onExceptionListener != null) {
            onExceptionListener.onException(th);
        }
        a(this.f23462b);
        b(th);
        return true;
    }

    public final String b(Throwable th) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : this.c.entrySet()) {
            c.C(sb2, entry.getKey(), "=", entry.getValue(), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            cause.printStackTrace(printWriter);
        }
        printWriter.close();
        sb2.append(stringWriter.toString());
        JL_Log.e(TAG, "saveCrashInfo2File", sb2.toString());
        return null;
    }

    public void init(Context context) {
        this.f23462b = context;
        if (this.f23461a == null) {
            this.f23461a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public void setOnExceptionListener(OnExceptionListener onExceptionListener) {
        this.f23463d = onExceptionListener;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        if (thread == null || th == null) {
            return;
        }
        if (!a(th) && (uncaughtExceptionHandler = this.f23461a) != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
            return;
        }
        try {
            Thread.sleep(3000L);
        } catch (InterruptedException e10) {
            JL_Log.e(TAG, "uncaughtException", "InterruptedException error : " + a((Exception) e10));
        }
        this.f23461a = null;
        this.f23462b = null;
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    public final void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return;
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 1);
            if (packageInfo != null) {
                String str = packageInfo.versionName;
                if (str == null) {
                    str = TmpConstant.GROUP_ROLE_UNKNOWN;
                }
                String str2 = packageInfo.versionCode + "";
                this.c.put("versionName", str);
                this.c.put("versionCode", str2);
            }
        } catch (PackageManager.NameNotFoundException e10) {
            JL_Log.e(TAG, "collectDeviceInfo", "an error occured when collect package info : " + a((Exception) e10));
        }
        for (Field field : Build.class.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                if (field.get(null) != null) {
                    this.c.put(field.getName(), field.get(null).toString());
                    JL_Log.d(TAG, field.getName(), "" + field.get(null));
                }
            } catch (Exception e11) {
                JL_Log.e(TAG, "collectDeviceInfo", "an error occured when collect crash info : " + a(e11));
            }
        }
    }

    public final String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        return exc.toString();
    }
}
