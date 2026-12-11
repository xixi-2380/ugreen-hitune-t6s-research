package com.baidu.location.e;

import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.developerextra.Battery;
import com.quick.qt.analytics.autotrack.r;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;
import p167n.B;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static float f16863A = 2.3f;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static float f16864B = 3.8f;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static int f16865C = 3;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static int f16866D = 10;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static int f16867E = 2;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static int f16868F = 7;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static int f16869G = 20;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static int f16870H = 70;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static int f16871I = 120;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static float f16872J = 2.0f;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static float f16873K = 10.0f;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static float f16874L = 50.0f;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static float f16875M = 200.0f;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static int f16876N = 16;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static int f16877O = 32;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static float f16878P = 0.9f;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static int f16879Q = 10000;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static float f16880R = 0.5f;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static float f16881S = 0.0f;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static float f16882T = 0.1f;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static int f16883U = 30;
    public static int V = 100;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static int f16884W = 0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static int f16885X = 0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static int f16886Y = 0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static int f16887Z = 420000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f16888a = false;
    public static double aA = -0.10000000149011612d;
    public static int aB = 0;
    public static int aC = 0;
    public static int aD = 1;
    public static int aE = 1;
    public static int aF = 0;
    public static float aG = 0.8f;
    public static float aH = 0.2f;
    public static boolean aI = false;
    public static int aJ = -1;
    public static int aK = 10;
    public static int aL = 3;
    public static int aM = 40;
    public static double[] aN = null;
    public static int aO = 1;
    public static int aP = 1;
    public static int aQ = 1;
    public static boolean aa = true;

    /* JADX INFO: renamed from: ab, reason: collision with root package name */
    public static boolean f16889ab = true;
    public static int ac = 20;

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    public static int f16890ad = 300;

    /* JADX INFO: renamed from: ae, reason: collision with root package name */
    public static int f16891ae = 1000;
    public static int af = Integer.MAX_VALUE;
    public static long ag = 900000;
    public static long ah = 420000;
    public static long ai = 180000;
    public static long aj = 0;
    public static long ak = 15;
    public static long al = 300000;
    public static int am = 1000;
    public static int an = 0;
    public static int ao = 30000;
    public static int ap = 30000;
    public static float aq = 10.0f;
    public static float ar = 6.0f;
    public static float as = 10.0f;
    public static int at = 60;
    public static int au = 70;
    public static int av = 6;
    public static String aw = null;
    public static boolean ax = false;
    public static int ay = 16;
    public static float az = 0.75f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f16892b = false;
    public static boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f16893d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f16894e = "no";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f16895f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f16896g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f16897h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f16898i = false;
    public static boolean j = false;
    public static boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f16899l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f16900m = "gcj02";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f16901n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f16902o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f16903p = 3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static double f16904q = 0.0d;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static double f16905r = 0.0d;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static double f16906s = 0.0d;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static double f16907t = 0.0d;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f16908u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static byte[] f16909v = null;
    public static boolean w = false;
    public static int x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static float f16910y = 1.1f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static float f16911z = 2.2f;
    private static String aS = Build.MANUFACTURER;
    public static boolean aR = false;

    public static double a(double d10, double d11, double d12, double d13) {
        float[] fArr = new float[1];
        Location.distanceBetween(d10, d11, d12, d13, fArr);
        return fArr[0];
    }

    public static int b(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (Exception unused) {
            return 2;
        }
    }

    public static int c(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode", -1);
        } catch (Exception unused) {
            return -1;
        }
    }

    public static long d(String str) {
        try {
            return new SimpleDateFormat(r.c).parse(str).getTime() / 1000;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    public static String e() {
        String path;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                if (Environment.getExternalStorageState().equals("mounted")) {
                    path = Environment.getExternalStorageDirectory().getPath();
                } else {
                    path = null;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else {
            path = null;
        }
        if (path == null && Build.VERSION.SDK_INT > 28 && com.baidu.location.f.getServiceContext() != null) {
            try {
                path = com.baidu.location.f.getServiceContext().getExternalFilesDir(Environment.DIRECTORY_MOVIES).getAbsolutePath();
            } catch (Exception unused) {
                path = null;
            }
        }
        if (path != null) {
            try {
                File file = new File(path.concat("/baidu/tempdata"));
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return path;
    }

    public static String f() {
        String strE = e();
        if (strE == null) {
            return null;
        }
        return strE.concat("/baidu/tempdata");
    }

    public static String g() {
        try {
            File file = new File(com.baidu.location.f.getServiceContext().getFilesDir() + File.separator + "lldt");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        } catch (Exception unused) {
            return null;
        }
    }

    public static int h(Context context) {
        int iA = a(context, "android.permission.ACCESS_FINE_LOCATION") | a(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (c(context) != 0 && iA == 1) {
            return 1;
        }
        if (c(context) == 0 || iA == 1) {
            return (c(context) >= 1 || iA != 1) ? 0 : -1;
        }
        return -2;
    }

    public static String i() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(com.baidu.location.f.getServiceContext().getFilesDir());
            String str = File.separator;
            sb2.append(str);
            sb2.append("/baidu/tempdata");
            File file = new File(sb2.toString());
            if (!file.exists()) {
                file.mkdirs();
            }
            return com.baidu.location.f.getServiceContext().getFilesDir().getPath() + str + "/baidu/tempdata";
        } catch (Exception unused) {
            return null;
        }
    }

    public static String j() {
        return c("ro.mediatek.platform");
    }

    public static SSLSocketFactory k() throws Exception {
        TrustManager[] trustManagerArr = {new p()};
        SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
        sSLContext.init(null, trustManagerArr, new SecureRandom());
        return sSLContext.getSocketFactory();
    }

    public static boolean l() {
        if (com.baidu.location.f.getServiceContext() == null) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 31 && a(com.baidu.location.f.getServiceContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 && a(com.baidu.location.f.getServiceContext(), "android.permission.ACCESS_COARSE_LOCATION") == 1;
    }

    public static int a(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0 ? 1 : 0;
        } catch (Exception unused) {
            return 1;
        }
    }

    public static Object b(Object obj, String str) throws Exception {
        Field declaredField = obj.getClass().getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    public static String c() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet6Address) && inetAddressNextElement.getHostAddress() != null && !inetAddressNextElement.getHostAddress().startsWith("fe80:")) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String d() {
        return "https://daup.map.baidu.com/cltr/rcvr";
    }

    public static String e(Context context) {
        int iA = a(context, "android.permission.ACCESS_COARSE_LOCATION");
        int iA2 = a(context, "android.permission.ACCESS_FINE_LOCATION");
        int iA3 = a(context, "android.permission.READ_PHONE_STATE");
        if (Build.VERSION.SDK_INT >= 29) {
            return androidx.compose.foundation.text.o.h(iA3, a(context, "android.permission.ACCESS_BACKGROUND_LOCATION"), "|", androidx.media3.common.d.l(iA, iA2, "&per=", "|", "|"));
        }
        StringBuilder sbL = androidx.media3.common.d.l(iA, iA2, "&per=", "|", "|");
        sbL.append(iA3);
        return sbL.toString();
    }

    public static String f(Context context) {
        int type = -1;
        if (context != null) {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                    type = activeNetworkInfo.getType();
                }
            } catch (Throwable unused) {
            }
        }
        return B.b(type, "&netc=");
    }

    public static String g(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String h() {
        try {
            File file = new File(com.baidu.location.f.getServiceContext().getFilesDir() + File.separator + "/baidu/tempdata");
            if (!file.exists()) {
                file.mkdirs();
            }
            return com.baidu.location.f.getServiceContext().getFilesDir().getPath();
        } catch (Exception unused) {
            return null;
        }
    }

    public static int a(Object obj, String str) throws Exception {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return ((Integer) declaredMethod.invoke(obj, null)).intValue();
    }

    public static boolean b() {
        return false;
    }

    public static String c(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                if (TextUtils.isEmpty(line)) {
                    return null;
                }
                return line;
            } catch (Exception unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean d(Context context) {
        int iA;
        if (context != null) {
            try {
                iA = a(context, "android.permission.ACCESS_COARSE_LOCATION");
            } catch (Exception e10) {
                e10.printStackTrace();
                iA = 1;
            }
            boolean z10 = iA == 1;
            if (!z10) {
                return z10;
            }
            try {
                return Settings.Secure.getInt(context.getContentResolver(), "location_mode", 1) != 0 ? z10 : false;
            } catch (Exception unused) {
                return z10;
            }
        }
        return true;
    }

    public static int a(String str, String str2, String str3) {
        int iIndexOf;
        int length;
        int iIndexOf2;
        String strSubstring;
        if (str != null && !str.equals("") && (iIndexOf = str.indexOf(str2)) != -1 && (iIndexOf2 = str.indexOf(str3, (length = str2.length() + iIndexOf))) != -1 && (strSubstring = str.substring(length, iIndexOf2)) != null && !strSubstring.equals("")) {
            try {
                return Integer.parseInt(strSubstring);
            } catch (NumberFormatException unused) {
            }
        }
        return Integer.MIN_VALUE;
    }

    public static boolean b(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static String a() {
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(5);
        return String.format(Locale.CHINA, "%d-%02d-%02d %02d:%02d:%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(i3), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)));
    }

    public static boolean b(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String a(com.baidu.location.d.a aVar, com.baidu.location.d.l lVar, Location location, String str, int i3) {
        return a(aVar, lVar, location, str, i3, false);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static byte[] b(byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        Throwable th;
        IOException e10;
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            try {
                try {
                    byte[] bArr2 = new byte[2048];
                    while (true) {
                        int i3 = gZIPInputStream.read(bArr2);
                        if (i3 < 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i3);
                    }
                } catch (IOException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (Throwable th2) {
                th = th2;
                if (gZIPInputStream != null) {
                    try {
                        gZIPInputStream.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e14) {
            gZIPInputStream = null;
            e10 = e14;
        } catch (Throwable th3) {
            gZIPInputStream = null;
            th = th3;
            if (gZIPInputStream != null) {
                gZIPInputStream.close();
            }
            throw th;
        }
        gZIPInputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static String a(com.baidu.location.d.a aVar, com.baidu.location.d.l lVar, Location location, String str, int i3, boolean z10) {
        String strD;
        String strC;
        StringBuffer stringBuffer = new StringBuffer(2048);
        if (aVar != null && (strC = com.baidu.location.d.b.a().c(aVar)) != null) {
            stringBuffer.append(strC);
        }
        if (lVar != null) {
            if (i3 == 0) {
                strD = z10 ? lVar.b() : lVar.c();
            } else {
                strD = lVar.d();
            }
            if (strD != null) {
                stringBuffer.append(strD);
            }
        }
        if (location != null) {
            String strB = (f16893d == 0 || i3 == 0) ? com.baidu.location.d.g.b(location) : com.baidu.location.d.g.c(location);
            if (strB != null) {
                stringBuffer.append(strB);
            }
        }
        String strA = b.a().a(i3 == 0);
        if (strA != null) {
            stringBuffer.append(strA);
        }
        if (str != null) {
            stringBuffer.append(str);
        }
        String strD2 = Battery.a().d();
        if (!TextUtils.isEmpty(strD2)) {
            stringBuffer.append("&bc=");
            stringBuffer.append(strD2);
        }
        stringBuffer.append(com.baidu.location.d.g.a().m());
        String strB2 = com.baidu.location.d.b.a().b(aVar);
        if (strB2 != null) {
            if (stringBuffer.length() + strB2.length() < 2000) {
                stringBuffer.append(strB2);
            }
        }
        String string = stringBuffer.toString();
        if (location != null && lVar != null) {
            try {
                float speed = location.getSpeed();
                int i10 = f16893d;
                int i11 = lVar.i();
                int iA = lVar.a();
                boolean zJ = lVar.j();
                if (speed < ar && ((i10 == 1 || i10 == 0) && (i11 < at || zJ))) {
                    f16903p = 1;
                    return string;
                }
                if (speed < as && ((i10 == 1 || i10 == 0 || i10 == 3) && (i11 < au || iA > av))) {
                    f16903p = 2;
                    return string;
                }
            } catch (Exception unused) {
                f16903p = 3;
                return string;
            }
        }
        f16903p = 3;
        return string;
    }

    public static String a(String str) {
        return Jni.en1(f16901n + ";" + str);
    }

    public static String a(byte[] bArr, String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (z10) {
                hexString = hexString.toUpperCase();
            }
            if (hexString.length() == 1) {
                sb2.append("0");
            }
            sb2.append(hexString);
            sb2.append(str);
        }
        return sb2.toString();
    }

    public static String a(byte[] bArr, boolean z10) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.reset();
            messageDigest.update(bArr);
            return a(messageDigest.digest(), "", z10);
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static boolean a(double d10, double d11) {
        return Math.abs(d10 - d11) <= 1.192092896E-7d;
    }

    public static boolean a(float f10, float f11) {
        return Math.abs(f10 - f11) <= 1.1920929E-7f;
    }

    public static boolean a(Context context) {
        NetworkInfo[] allNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            try {
                allNetworkInfo = connectivityManager.getAllNetworkInfo();
            } catch (Exception unused) {
                allNetworkInfo = null;
            }
            if (allNetworkInfo != null) {
                for (NetworkInfo networkInfo : allNetworkInfo) {
                    if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean a(Location location) {
        String str;
        if (location != null && (str = aS) != null && "huawei".equalsIgnoreCase(str)) {
            try {
                Bundle extras = location.getExtras();
                if (extras != null && (extras.getInt("SourceType") & 128) == 128) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean a(BDLocation bDLocation) {
        int locType = bDLocation.getLocType();
        return (locType > 100 && locType < 200) || locType == 62;
    }

    public static byte[] a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }
}
