package com.jieli.jl_bt_ota.util;

import D0.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.d1;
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
    private static final String f22907a = "ota:";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f22908b = "logcat";
    private static boolean c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f22909d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f22910e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SuppressLint({"ConstantLocale"})
    private static final SimpleDateFormat f22911f = new SimpleDateFormat("yyyyMMddHHmmss.SSS", Locale.getDefault());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static SaveLogFileThread f22912g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static Context f22913h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static ILogOutput f22914i = null;
    public static boolean isTest = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ILogOutput {
        void output(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SaveLogFileThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LinkedBlockingQueue<byte[]> f22915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f22916b;
        private volatile boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile boolean f22917d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f22918e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private FileOutputStream f22919f;

        public SaveLogFileThread(Context context) {
            super("SaveLogFileThread");
            this.f22915a = new LinkedBlockingQueue<>();
            this.f22916b = context;
        }

        public void addLog(byte[] bArr) {
            if (bArr != null) {
                try {
                    this.f22915a.put(bArr);
                    a();
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
        }

        public synchronized void closeSaveFile() {
            this.f22917d = false;
            a();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            this.f22917d = a(this.f22916b);
            synchronized (this.f22915a) {
                while (this.f22917d) {
                    if (this.f22915a.isEmpty()) {
                        this.c = true;
                        try {
                            this.f22915a.wait();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        this.c = false;
                        byte[] bArrPoll = this.f22915a.poll();
                        if (bArrPoll != null && (fileOutputStream = this.f22919f) != null) {
                            try {
                                fileOutputStream.write(bArrPoll);
                                this.f22918e += (long) bArrPoll.length;
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            if (this.f22918e >= JL_Log.FILE_SIZE_LIMIT) {
                                try {
                                    this.f22919f.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                                this.f22917d = a(this.f22916b);
                            }
                        }
                    }
                }
            }
            this.f22917d = false;
            this.c = false;
            this.f22915a.clear();
            FileOutputStream fileOutputStream2 = this.f22919f;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            SaveLogFileThread unused = JL_Log.f22912g = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f22918e = 0L;
            this.f22917d = this.f22916b != null;
            super.start();
        }

        private void a() {
            if (this.c) {
                synchronized (this.f22915a) {
                    this.f22915a.notify();
                }
            }
        }

        private boolean a(Context context) {
            if (context == null) {
                return false;
            }
            if (TextUtils.isEmpty(JL_Log.f22910e)) {
                String unused = JL_Log.f22910e = JL_Log.b(context, "logcat");
            }
            try {
                this.f22919f = new FileOutputStream(JL_Log.f22910e + "/ota_log_app_" + JL_Log.d() + ".txt", true);
                this.f22918e = 0L;
                return true;
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
                return false;
            }
        }
    }

    public static void addLogOutput(String str) {
        if (f22909d) {
            if (f22912g == null) {
                a(f22913h);
                SystemClock.sleep(20L);
            }
            SaveLogFileThread saveLogFileThread = f22912g;
            if (saveLogFileThread != null) {
                saveLogFileThread.addLog(str.getBytes());
            }
        }
    }

    private static void c(int i3, String str, String str2) {
        String strA = a(a(i3), str, str2);
        ILogOutput iLogOutput = f22914i;
        if (iLogOutput != null) {
            iLogOutput.output(strA);
        } else {
            if (i3 < SAVE_LOG_LEVEL) {
                return;
            }
            addLogOutput(strA);
        }
    }

    public static void d(String str, String str2) {
        a(2, str, str2);
    }

    public static void e(String str, String str2) {
        a(5, str, str2);
    }

    public static boolean getSaveLogFile() {
        return f22909d;
    }

    public static String getSaveLogPath(Context context) {
        return b(context, "logcat");
    }

    public static void i(String str, String str2) {
        a(3, str, str2);
    }

    public static boolean isIsLog() {
        return c;
    }

    public static void setIsSaveLogFile(Context context, boolean z10) {
        f22909d = z10;
        if (z10) {
            a(context);
        } else {
            c();
        }
    }

    public static void setIsTest(boolean z10) {
        isTest = z10;
    }

    public static void setLog(boolean z10) {
        c = z10;
    }

    public static void setLogOutput(ILogOutput iLogOutput) {
        f22914i = iLogOutput;
    }

    public static void v(String str, String str2) {
        a(1, str, str2);
    }

    public static void w(String str, String str2) {
        a(4, str, str2);
    }

    private static String b(String str) {
        return c.k(f22907a, str);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static String d() {
        return f22911f.format(Calendar.getInstance().getTime());
    }

    private static String a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        c.C(sb2, d(), "   ", str, "   ");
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

    private static void c() {
        SaveLogFileThread saveLogFileThread = f22912g;
        if (saveLogFileThread != null) {
            saveLogFileThread.closeSaveFile();
            f22912g = null;
        }
        f22913h = null;
    }

    private static void b(int i3, String str, String str2) {
        System.out.printf(Locale.ENGLISH, "%s\t%s\t%s%n", a(i3), str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(Context context, String... strArr) {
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
                w("jieli", "create dir failed. filePath = " + ((Object) sb2));
                break;
            }
        }
        return sb2.toString();
    }

    private static String a(String str, String str2) {
        Locale locale = Locale.ENGLISH;
        return d.h("[", str, "] >>> ", str2);
    }

    private static String a(int i3) {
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

    private static void a(int i3, String str, String str2) {
        String strB = b(str);
        if (c) {
            if (isTest) {
                b(i3, strB, str2);
            } else if (i3 == 1) {
                Log.v(strB, str2);
            } else if (i3 == 2) {
                Log.d(strB, str2);
            } else if (i3 == 3) {
                Log.i(strB, str2);
            } else if (i3 == 4) {
                Log.w(strB, str2);
            } else if (i3 != 5) {
                return;
            } else {
                Log.e(strB, str2);
            }
        }
        c(i3, strB, str2);
    }

    private static void a(Context context) {
        SaveLogFileThread saveLogFileThread = f22912g;
        if (saveLogFileThread == null || !saveLogFileThread.f22917d) {
            if (f22913h == null) {
                if (context == null) {
                    context = CommonUtil.getMainContext();
                }
                f22913h = context;
            }
            SaveLogFileThread saveLogFileThread2 = new SaveLogFileThread(f22913h);
            f22912g = saveLogFileThread2;
            saveLogFileThread2.start();
        }
    }
}
