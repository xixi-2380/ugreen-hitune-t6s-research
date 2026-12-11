package p169n2;

import android.text.TextUtils;
import android.util.Log;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.doubaosdk.doubaoagentsdk.callback.OnLogPrintListener;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.quick.qt.analytics.autotrack.r;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f36107a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f36108b = false;
    public static String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static OnLogPrintListener f36109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SimpleDateFormat f36110e = new SimpleDateFormat(r.f23799b);

    public static void a(String str) {
        if (f36107a) {
            return;
        }
        if (f36108b) {
            d("SobLog", str);
        }
        OnLogPrintListener onLogPrintListener = f36109d;
        if (onLogPrintListener != null) {
            onLogPrintListener.onPrint("SobLog", str);
        } else {
            Log.d("SobLog", str);
        }
    }

    public static void b(String str, String str2) {
        if (f36107a) {
            return;
        }
        int length = 800 - str.length();
        while (str2.length() > length) {
            Log.d(str, str2.substring(0, length));
            str2 = str2.substring(length);
        }
        if (f36108b) {
            d(str, str2);
        }
        OnLogPrintListener onLogPrintListener = f36109d;
        if (onLogPrintListener != null) {
            onLogPrintListener.onPrint(str, str2);
        } else {
            Log.d("SobLog", str2);
        }
    }

    public static void c(String str, String str2) {
        if (f36107a) {
            return;
        }
        OnLogPrintListener onLogPrintListener = f36109d;
        if (onLogPrintListener != null) {
            onLogPrintListener.onPrint(str, str2);
        } else {
            Log.i(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (TextUtils.isEmpty(c)) {
            c = AiAgentSdk.getInstance().getSdkPath() + "log/startburstsdk_log.txt";
        }
        File file = new File(c);
        if (file.length() > 31457280) {
            file.delete();
        }
        String str3 = f36110e.format(new Date(System.currentTimeMillis()));
        try {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
            }
            FileWriter fileWriter = new FileWriter(file, true);
            fileWriter.append((CharSequence) (str3 + ":   " + str + ": " + str2 + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE));
            fileWriter.close();
        } catch (IOException e10) {
            Log.e("SobLog", "Failed to write log to file!");
            e10.printStackTrace();
        }
    }

    public static void e(String str, String str2) {
        if (f36107a) {
            return;
        }
        if (f36108b) {
            d(str, str2);
        }
        OnLogPrintListener onLogPrintListener = f36109d;
        if (onLogPrintListener != null) {
            onLogPrintListener.onPrint(str, str2);
        } else {
            Log.d(str, str2);
        }
    }
}
