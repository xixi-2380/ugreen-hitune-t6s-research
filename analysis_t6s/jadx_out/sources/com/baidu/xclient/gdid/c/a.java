package com.baidu.xclient.gdid.c;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.xclient.gdid.c;
import com.baidu.xclient.gdid.e.d;
import com.luck.picture.lib.config.FileSizeUnit;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f19208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f19209b;
    public static long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f19210d;

    public static int a(long j) {
        try {
            if (g()) {
                String upperCase = Build.BOARD.trim().toUpperCase();
                if (upperCase.startsWith("SQW100-")) {
                    return 3072;
                }
                if (!upperCase.startsWith("SQC100-") && !upperCase.startsWith("SQK100-") && !upperCase.startsWith("SQN100-") && !upperCase.startsWith("SQR100-") && !upperCase.startsWith("STA100-") && !upperCase.startsWith("STK100-") && !upperCase.startsWith("STL100-") && !upperCase.startsWith("STR100-")) {
                    if (upperCase.startsWith("STJ100-")) {
                        return 1536;
                    }
                }
                return 2048;
            }
            float f10 = j / 1024.0f;
            if (f10 > 10.0f) {
                return 12288;
            }
            if (f10 > 8.0f) {
                return 10240;
            }
            if (f10 > 7.0f) {
                return 8192;
            }
            if (f10 > 5.0f) {
                return 6144;
            }
            if (f10 > 4.0f) {
                return 5120;
            }
            if (f10 > 3.0f) {
                return 4096;
            }
            if (f10 > 2.0f) {
                return 3072;
            }
            if (f10 > 1.0f) {
                return 2048;
            }
            if (f10 > 0.75f) {
                return 1024;
            }
            if (f10 > 0.5f) {
                return 768;
            }
            return f10 > 0.25f ? 512 : 0;
        } catch (Throwable th) {
            d.a(th);
            return 0;
        }
    }

    public static long b() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return -1L;
            }
            if (f19210d == 0) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f19210d = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            }
            return f19210d;
        } catch (Throwable th) {
            d.a(th);
            return -1L;
        }
    }

    public static long c() {
        try {
            if (f19208a == 0) {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                f19208a = ((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount());
            }
            return f19208a;
        } catch (Throwable th) {
            d.a(th);
            return -1L;
        }
    }

    public static long d() {
        try {
            if (f19209b == 0) {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                f19209b = ((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks());
            }
            return f19209b;
        } catch (Throwable th) {
            d.a(th);
            return -1L;
        }
    }

    @SuppressLint({"DefaultLocale"})
    public static long e() {
        BufferedReader bufferedReader;
        String line;
        File fileA = com.baidu.mshield.b.e.a.a(c.f19201b, "/proc/meminfo");
        long j = 0;
        if (fileA != null) {
            try {
                if (fileA.exists()) {
                    try {
                        bufferedReader = new BufferedReader(new FileReader(fileA));
                        do {
                            try {
                                line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    d.a(th);
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    return 0L;
                                } catch (Throwable th2) {
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (Throwable th3) {
                                            d.a(th3);
                                        }
                                    }
                                    throw th2;
                                }
                            }
                        } while (!line.startsWith("MemTotal:"));
                        String upperCase = line.substring(9).trim().toUpperCase();
                        int iIndexOf = upperCase.indexOf(" KB");
                        if (iIndexOf > 0) {
                            long jA = a(upperCase.substring(0, iIndexOf));
                            if (jA > 0) {
                                j = jA / 1024;
                            }
                        }
                        bufferedReader.close();
                        return j;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = null;
                    }
                }
            } catch (Throwable th5) {
                d.a(th5);
            }
        }
        return 0L;
    }

    public static int f(Context context) {
        try {
            return context.getResources().getConfiguration().orientation == 2 ? 0 : 1;
        } catch (Throwable th) {
            d.a(th);
            return 1;
        }
    }

    public static int g(Context context) {
        try {
            BatteryManager batteryManager = (BatteryManager) context.getSystemService("batterymanager");
            if (batteryManager == null) {
                return 0;
            }
            return batteryManager.getIntProperty(4);
        } catch (Throwable th) {
            d.a(th);
            return 0;
        }
    }

    public static boolean h(Context context) {
        try {
            int intExtra = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("status", -1);
            return intExtra == 2 || intExtra == 5;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }

    public static long a() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return -1L;
            }
            if (c == 0) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                c = ((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount());
            }
            return c;
        } catch (Throwable th) {
            d.a(th);
            return -1L;
        }
    }

    public static long b(Context context) {
        try {
            long jC = c(context);
            return jC <= 0 ? e() : jC;
        } catch (Throwable th) {
            d.a(th);
            return 0L;
        }
    }

    @SuppressLint({"NewApi"})
    public static long c(Context context) {
        if (context != null) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                if (activityManager == null) {
                    return 0L;
                }
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo.totalMem / FileSizeUnit.MB;
            } catch (Throwable th) {
                d.a(th);
            }
        }
        return 0L;
    }

    public static String d(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            int i3 = (int) (memoryInfo.availMem / FileSizeUnit.MB);
            if (i3 % 1024 == 0) {
                return String.format("%d %s", Integer.valueOf(i3 / 1024), "GB");
            }
            return (i3 < 1024 || i3 % 512 != 0) ? a(Long.valueOf(i3)) : String.format("%.1f %s", Float.valueOf(i3 / 1024.0f), "GB");
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public static String e(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        int i3 = point.x;
        return point.y + "X" + i3;
    }

    public static String f() {
        try {
            return Build.MANUFACTURER.trim();
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public static boolean g() {
        try {
            return f().toUpperCase().equals("BLACKBERRY") || f().equals("RIM");
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }

    public static long a(String str) {
        try {
            return Long.valueOf(str).longValue();
        } catch (NumberFormatException e10) {
            d.a(e10);
            return Long.MIN_VALUE;
        }
    }

    public static String a(Context context) {
        try {
            int iA = a(b(context));
            if (iA <= 0) {
                return null;
            }
            if (iA % 1024 == 0) {
                return String.format("%d %s", Integer.valueOf(iA / 1024), "GB");
            }
            return (iA < 1024 || iA % 512 != 0) ? a(Long.valueOf(iA)) : String.format("%.1f %s", Float.valueOf(iA / 1024.0f), "GB");
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public static String a(Long l3) {
        try {
            return l3.longValue() >= 10240 ? String.format("%.2f %s", Float.valueOf(l3.longValue() / 1024.0f), "GB") : String.format("%d %s", l3, "MB");
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }
}
