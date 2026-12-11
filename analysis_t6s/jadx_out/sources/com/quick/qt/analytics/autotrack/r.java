package com.quick.qt.analytics.autotrack;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f23798a = "yyyy-MM-dd";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f23799b = "yyyy-MM-dd HH:mm:ss.SSS";
    public static final String c = "yyyy-MM-dd HH:mm:ss";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map<String, ThreadLocal<SimpleDateFormat>> f23800d = new HashMap();

    public static String a(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            str = f23799b;
        }
        SimpleDateFormat simpleDateFormatB = b(str, Locale.getDefault());
        if (simpleDateFormatB == null) {
            return "";
        }
        try {
            return simpleDateFormatB.format(Long.valueOf(j));
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static boolean b(Date date) {
        try {
            return date.after(b(f23799b, Locale.getDefault()).parse("2015-05-15 10:24:00.000"));
        } catch (ParseException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    private static synchronized SimpleDateFormat b(final String str, final Locale locale) {
        ThreadLocal<SimpleDateFormat> threadLocal;
        try {
            threadLocal = f23800d.get(str);
            if (threadLocal == null) {
                threadLocal = new ThreadLocal<SimpleDateFormat>() { // from class: com.quick.qt.analytics.autotrack.r.1
                    @Override // java.lang.ThreadLocal
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public SimpleDateFormat initialValue() {
                        try {
                            return locale == null ? new SimpleDateFormat(str, Locale.getDefault()) : new SimpleDateFormat(str, locale);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            return null;
                        }
                    }
                };
                if (threadLocal.get() != null) {
                    f23800d.put(str, threadLocal);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return threadLocal.get();
    }

    public static String a(Date date) {
        return a(date, f23799b);
    }

    public static String a(Date date, String str) {
        return a(date, str, Locale.getDefault());
    }

    public static String a(Date date, Locale locale) {
        return a(date, f23799b, locale);
    }

    public static String a(Date date, String str, Locale locale) {
        if (TextUtils.isEmpty(str)) {
            str = f23799b;
        }
        SimpleDateFormat simpleDateFormatB = b(str, locale);
        if (simpleDateFormatB == null) {
            return "";
        }
        try {
            return simpleDateFormatB.format(date);
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static boolean a(long j) {
        try {
            Date date = b(f23799b, Locale.getDefault()).parse("2015-05-15 10:24:00.000");
            return date != null && date.getTime() < j;
        } catch (ParseException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static JSONObject a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof Date) {
                    jSONObject.put(next, a((Date) obj, Locale.CHINA));
                }
            }
            return jSONObject;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return jSONObject;
        }
    }

    public static Integer a() {
        try {
            Calendar calendar = Calendar.getInstance(Locale.getDefault());
            return Integer.valueOf((-(calendar.get(15) + calendar.get(16))) / AlcsConstUtils.HEARTBEAT_DEFAULT_TIME);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static double a(long j, long j2) {
        long j3 = j2 - j;
        if (j3 >= 0 && j3 <= 86400000) {
            try {
                return Double.parseDouble(String.format(Locale.CHINA, "%.3f", Float.valueOf(j3 / 1000.0f)));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return 0.0d;
    }

    public static long a(String str, Locale locale) {
        if (str != null && !str.trim().isEmpty()) {
            long jA = a(str, f23799b, locale);
            if (jA != -1) {
                return jA;
            }
            long jA2 = a(str, c, locale);
            if (jA2 != -1) {
                return jA2;
            }
            long jA3 = a(str, f23798a, locale);
            if (jA3 != -1) {
                return jA3;
            }
        }
        return -1L;
    }

    private static long a(String str, String str2, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, locale);
        simpleDateFormat.setLenient(false);
        ParsePosition parsePosition = new ParsePosition(0);
        Date date = simpleDateFormat.parse(str, parsePosition);
        if (date == null || parsePosition.getIndex() != str.length()) {
            return -1L;
        }
        return date.getTime();
    }
}
