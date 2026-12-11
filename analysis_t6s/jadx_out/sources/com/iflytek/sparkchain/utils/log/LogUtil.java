package com.iflytek.sparkchain.utils.log;

import D0.c;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.foundation.text.o;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class LogUtil {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int f22608A = 6;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int f22609D = 2;
    private static final String DEFAULT_MESSAGE = "A.I.Kit";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int f22610E = 5;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final int f22611I = 3;
    private static boolean IS_SHOW_LOG = true;
    private static final int JSON = 7;
    private static final int JSON_INDENT = 4;
    private static final String LINE_SEPARATOR = System.getProperty("line.separator");
    private static final int V = 1;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final int f22612W = 4;

    public static void a() {
        printLog(6, null, DEFAULT_MESSAGE);
    }

    public static void d() {
        printLog(2, null, DEFAULT_MESSAGE);
    }

    public static void e() {
        printLog(5, null, DEFAULT_MESSAGE);
    }

    public static void i() {
        printLog(3, null, DEFAULT_MESSAGE);
    }

    public static void init(boolean z10) {
        IS_SHOW_LOG = z10;
    }

    public static void json(String str) {
        printLog(7, null, str);
    }

    private static void printLine(String str, boolean z10) {
        Log.w(str, z10 ? "╔═══════════════════════════════════════════════════════════════════════════════════════" : "╚═══════════════════════════════════════════════════════════════════════════════════════");
    }

    private static void printLog(int i3, String str, Object obj) {
        if (IS_SHOW_LOG) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String fileName = stackTrace[4].getFileName();
            String methodName = stackTrace[4].getMethodName();
            int lineNumber = stackTrace[4].getLineNumber();
            if (str == null) {
                str = fileName;
            }
            String str2 = methodName.substring(0, 1).toUpperCase() + methodName.substring(1);
            StringBuilder sbQ = c.q("[ (", lineNumber, fileName, ":", ")#");
            sbQ.append(str2);
            sbQ.append(" ] ");
            String string = obj == null ? "Log with null Object" : obj.toString();
            if (string != null && i3 != 7) {
                sbQ.append(string);
            }
            String string2 = sbQ.toString();
            switch (i3) {
                case 1:
                    Log.v(str, string2);
                    break;
                case 2:
                    Log.d(str, string2);
                    break;
                case 3:
                    Log.i(str, string2);
                    break;
                case 4:
                    Log.w(str, string2);
                    break;
                case 5:
                    Log.e(str, string2);
                    break;
                case 6:
                    Log.wtf(str, string2);
                    break;
                case 7:
                    if (TextUtils.isEmpty(string)) {
                        Log.d(str, "Empty or Null json content");
                    } else {
                        try {
                            String string3 = string.startsWith("{") ? new JSONObject(string).toString(4) : string.startsWith("[") ? new JSONArray(string).toString(4) : null;
                            printLine(str, true);
                            StringBuilder sbW = o.w(string2);
                            String str3 = LINE_SEPARATOR;
                            sbW.append(str3);
                            sbW.append(string3);
                            String[] strArrSplit = sbW.toString().split(str3);
                            StringBuilder sb2 = new StringBuilder();
                            for (String str4 : strArrSplit) {
                                sb2.append("║ ");
                                sb2.append(str4);
                                sb2.append(LINE_SEPARATOR);
                            }
                            if (sb2.toString().length() > 3200) {
                                Log.w(str, "jsonContent.length = " + sb2.toString().length());
                                int length = sb2.toString().length() / 3200;
                                int i10 = 0;
                                while (i10 <= length) {
                                    int i11 = i10 + 1;
                                    int i12 = i11 * 3200;
                                    Log.w(str, i12 >= sb2.toString().length() ? sb2.toString().substring(i10 * 3200) : sb2.toString().substring(i10 * 3200, i12));
                                    i10 = i11;
                                }
                            } else {
                                Log.w(str, sb2.toString());
                            }
                            printLine(str, false);
                        } catch (JSONException e10) {
                            e(str, e10.getCause().getMessage() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + string);
                            return;
                        }
                    }
                    break;
            }
        }
    }

    public static void v() {
        printLog(1, null, DEFAULT_MESSAGE);
    }

    public static void w() {
        printLog(4, null, DEFAULT_MESSAGE);
    }

    public static void a(Object obj) {
        printLog(6, null, obj);
    }

    public static void d(Object obj) {
        printLog(2, null, obj);
    }

    public static void e(Object obj) {
        printLog(5, null, obj);
    }

    public static void i(Object obj) {
        printLog(3, null, obj);
    }

    public static void json(String str, String str2) {
        printLog(7, str, str2);
    }

    public static void v(Object obj) {
        printLog(1, null, obj);
    }

    public static void w(Object obj) {
        printLog(4, null, obj);
    }

    public static void a(String str, Object obj) {
        printLog(6, str, obj);
    }

    public static void d(String str, Object obj) {
        printLog(2, str, obj);
    }

    public static void e(String str, Object obj) {
        printLog(5, str, obj);
    }

    public static void i(String str, Object obj) {
        printLog(3, str, obj);
    }

    public static void v(String str, String str2) {
        printLog(1, str, str2);
    }

    public static void w(String str, Object obj) {
        printLog(4, str, obj);
    }
}
