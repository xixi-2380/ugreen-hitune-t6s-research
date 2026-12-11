package com.jieli.jl_rcsp.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.quick.qt.analytics.pro.az;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class JL_Log {
    public static long FILE_SIZE_LIMIT = 314572800;
    public static final int LEVEL_DEBUG = 2;
    public static final int LEVEL_ERROR = 5;
    public static final int LEVEL_INFO = 3;
    public static final int LEVEL_VERBOSE = 1;
    public static final int LEVEL_WARN = 4;
    public static int SAVE_LOG_LEVEL = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f23464a = "JL";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f23465b = "logcat";
    public static boolean c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f23466d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f23467e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f23468f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f23469g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SuppressLint({"ConstantLocale"})
    public static final SimpleDateFormat f23470h = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.ENGLISH);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static SaveLogFileThread f23471i = null;
    public static boolean isLogCrash = true;
    public static ILogOutput j;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ILogOutput {
        void output(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SaveLogFileThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedBlockingQueue<byte[]> f23472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f23473b;
        public volatile boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f23474d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f23475e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public FileOutputStream f23476f;

        public SaveLogFileThread(Context context) {
            super("SaveLogFileThread");
            this.f23472a = new LinkedBlockingQueue<>();
            this.f23473b = context;
        }

        public void addLog(byte[] bArr) {
            if (bArr != null) {
                try {
                    this.f23472a.put(bArr);
                    a();
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
        }

        public synchronized void closeSaveFile() {
            this.f23474d = false;
            a();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            this.f23474d = a(this.f23473b);
            synchronized (this.f23472a) {
                while (this.f23474d) {
                    if (this.f23472a.isEmpty()) {
                        this.c = true;
                        try {
                            this.f23472a.wait();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        this.c = false;
                        byte[] bArrPoll = this.f23472a.poll();
                        if (bArrPoll != null && (fileOutputStream = this.f23476f) != null) {
                            try {
                                fileOutputStream.write(bArrPoll);
                                this.f23475e += (long) bArrPoll.length;
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            if (this.f23475e >= JL_Log.FILE_SIZE_LIMIT) {
                                try {
                                    this.f23476f.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                                this.f23474d = a(this.f23473b);
                            }
                        }
                    }
                }
            }
            this.f23474d = false;
            this.c = false;
            this.f23472a.clear();
            FileOutputStream fileOutputStream2 = this.f23476f;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            SaveLogFileThread unused = JL_Log.f23471i = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f23475e = 0L;
            this.f23474d = this.f23473b != null;
            super.start();
        }

        public final void a() {
            if (this.c) {
                synchronized (this.f23472a) {
                    this.f23472a.notify();
                }
            }
        }

        public final boolean a(Context context) {
            if (context == null) {
                return false;
            }
            if (TextUtils.isEmpty(JL_Log.f23469g)) {
                String unused = JL_Log.f23469g = JL_Log.getSaveLogPath(context);
            }
            try {
                this.f23476f = new FileOutputStream(JL_Log.f23469g + "/" + JL_Log.f() + JL_Log.e() + ".txt", true);
                this.f23475e = 0L;
                return true;
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
                return false;
            }
        }
    }

    public static void addLogOutput(String str) {
        if (!f23467e || str == null) {
            return;
        }
        if (f23471i == null) {
            a(f23468f);
            SystemClock.sleep(20L);
        }
        f23471i.addLog(str.getBytes());
    }

    public static void configureLog(Context context, boolean z10, boolean z11) {
        c = z10;
        f23467e = z11;
        if (!z11) {
            f23468f = null;
            d();
            return;
        }
        f23468f = context;
        if (isLogCrash && context != null) {
            try {
                CrashHandler.getInstance().init(f23468f);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        a(context);
    }

    public static void d(String str, String str2) {
        a(2, str, str2);
    }

    public static void e(String str, String str2) {
        a(5, str, str2);
    }

    public static String f() {
        if (TextUtils.isEmpty(f23464a)) {
            return "app_log_";
        }
        return d1.p(f23464a, "_log_", new StringBuilder());
    }

    public static boolean getSaveLogFile() {
        return f23467e;
    }

    public static String getSaveLogPath(Context context) {
        return a(context, f23465b);
    }

    public static void i(String str, String str2) {
        a(3, str, str2);
    }

    public static boolean isLog() {
        return c;
    }

    public static void setLogOutput(ILogOutput iLogOutput) {
        j = iLogOutput;
    }

    public static void setTagPrefix(String str) {
        f23464a = str;
    }

    public static void setUseTest(boolean z10) {
        f23466d = z10;
    }

    public static void v(String str, String str2) {
        a(1, str, str2);
    }

    public static void w(String str, String str2) {
        a(4, str, str2);
    }

    public static String b(String str) {
        return o.u(new StringBuilder(), f23464a, ":", str);
    }

    public static void d(String str, String str2, String str3) {
        d(str, a(str2, str3));
    }

    public static void e(String str, String str2, String str3) {
        e(str, a(str2, str3));
    }

    public static void i(String str, String str2, String str3) {
        i(str, a(str2, str3));
    }

    public static void v(String str, String str2, String str3) {
        v(str, a(str2, str3));
    }

    public static void w(String str, String str2, String str3) {
        w(str, a(str2, str3));
    }

    public static void d() {
        SaveLogFileThread saveLogFileThread = f23471i;
        if (saveLogFileThread != null) {
            saveLogFileThread.closeSaveFile();
            f23471i = null;
        }
    }

    public static String e() {
        return f23470h.format(Calendar.getInstance().getTime());
    }

    public static void a(Context context) {
        SaveLogFileThread saveLogFileThread = f23471i;
        if (saveLogFileThread == null || !saveLogFileThread.f23474d) {
            SaveLogFileThread saveLogFileThread2 = new SaveLogFileThread(context);
            f23471i = saveLogFileThread2;
            saveLogFileThread2.start();
        }
    }

    public static String a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(e());
        sb2.append("   ");
        sb2.append(str);
        sb2.append("   ");
        if (str2 == null) {
            str2 = TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        sb2.append(str2);
        sb2.append(" :  ");
        if (str3 == null) {
            str3 = TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        return d1.p(str3, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, sb2);
    }

    public static void b(int i3, String str, String str2) {
        String strA = a(a(i3), str, str2);
        ILogOutput iLogOutput = j;
        if (iLogOutput != null) {
            iLogOutput.output(strA);
        } else {
            if (i3 < SAVE_LOG_LEVEL) {
                return;
            }
            addLogOutput(strA);
        }
    }

    public static String a(String str, String str2) {
        Locale locale = Locale.ENGLISH;
        return d.h("[", str, "] >>> ", str2);
    }

    public static String a(int i3) {
        if (i3 == 1) {
            return az.aE;
        }
        if (i3 == 2) {
            return LinkFormat.DOMAIN;
        }
        if (i3 == 3) {
            return az.aC;
        }
        if (i3 == 4) {
            return "w";
        }
        if (i3 != 5) {
            return "";
        }
        return "e";
    }

    public static void a(int i3, String str, String str2) {
        String strB = b(str);
        if (c) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 != 5) {
                                return;
                            }
                            if (f23466d) {
                                TestLog.e(strB, str2);
                            } else {
                                Log.e(strB, str2);
                            }
                        } else if (f23466d) {
                            TestLog.w(strB, str2);
                        } else {
                            Log.w(strB, str2);
                        }
                    } else if (f23466d) {
                        TestLog.i(strB, str2);
                    } else {
                        Log.i(strB, str2);
                    }
                } else if (f23466d) {
                    TestLog.d(strB, str2);
                } else {
                    Log.d(strB, str2);
                }
            } else if (f23466d) {
                TestLog.v(strB, str2);
            } else {
                Log.v(strB, str2);
            }
        }
        b(i3, strB, str2);
    }

    public static String a(Context context, String... strArr) {
        File externalFilesDir;
        if (context == null || strArr == null || strArr.length == 0 || (externalFilesDir = context.getExternalFilesDir(null)) == null || !externalFilesDir.exists()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(externalFilesDir.getPath());
        if (sb2.toString().endsWith("/")) {
            sb2 = new StringBuilder(sb2.substring(0, sb2.lastIndexOf("/")));
        }
        for (String str : strArr) {
            sb2.append("/");
            sb2.append(str);
            File file = new File(sb2.toString());
            if ((!file.exists() || file.isFile()) && !file.mkdir()) {
                w("jieli", "createFilePath", "create dir failed. filePath = " + ((Object) sb2));
                break;
            }
        }
        return sb2.toString();
    }
}
