package com.baidu.location.indoor.mapversion.b;

import android.content.Context;
import android.location.Location;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.e.o;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.net.URL;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f17033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f17034b;
    private String c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f17036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f17037f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17035d = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f17038g = "gcj02";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17039h = false;
    private d k = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HashMap<String, d> f17040i = new HashMap<>();
    private HashMap<String, double[][]> j = new HashMap<>();

    /* JADX INFO: renamed from: com.baidu.location.indoor.mapversion.b.a$a, reason: collision with other inner class name */
    public static class C0092a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f17041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f17042b;
        public double c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f17043d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f17044e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f17045f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f17046g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double f17047h;

        public C0092a(String str) {
            a(str);
        }

        public void a(String str) {
            String[] strArrSplit = str.trim().split("\\|");
            this.f17041a = Double.valueOf(strArrSplit[0]).doubleValue();
            this.f17042b = Double.valueOf(strArrSplit[1]).doubleValue();
            this.c = Double.valueOf(strArrSplit[2]).doubleValue();
            this.f17043d = Double.valueOf(strArrSplit[3]).doubleValue();
            this.f17044e = Double.valueOf(strArrSplit[4]).doubleValue();
            this.f17045f = Double.valueOf(strArrSplit[5]).doubleValue();
            this.f17046g = Double.valueOf(strArrSplit[6]).doubleValue();
            this.f17047h = Double.valueOf(strArrSplit[7]).doubleValue();
        }
    }

    public class b extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17049b;
        private String c;

        public b(String str, String str2) {
            this.f17049b = str;
            this.c = str2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String str;
            boolean zD;
            try {
                File file = new File(a.this.f17036e);
                if (!file.exists() || !file.isDirectory()) {
                    file.mkdirs();
                }
                HttpsURLConnection.setDefaultSSLSocketFactory(o.k());
                URL url = new URL(com.baidu.location.e.d.f16820f);
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setHostnameVerifier(new e(url));
                httpsURLConnection.addRequestProperty("Accept-encoding", "gzip");
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                StringBuilder sb2 = new StringBuilder("bldg=");
                sb2.append(this.f17049b);
                sb2.append("&md5=");
                String str2 = this.c;
                if (str2 == null) {
                    str2 = TmpConstant.GROUP_ROLE_UNKNOWN;
                }
                sb2.append(str2);
                outputStream.write(sb2.toString().getBytes());
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    String headerField = httpsURLConnection.getHeaderField("Hash");
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    File file2 = new File(file, a.this.a(this.f17049b, headerField));
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i3 = inputStream.read(bArr);
                        if (i3 < 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i3);
                        }
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    if (a.a(file2).equalsIgnoreCase(headerField)) {
                        a.this.b(this.f17049b, this.c);
                        a.this.c = this.f17049b;
                        zD = a.this.d();
                        str = "OK";
                    } else {
                        str = "Download failed";
                        file2.delete();
                        zD = false;
                    }
                } else if (responseCode == 304) {
                    a.this.c = this.f17049b;
                    zD = a.this.d();
                    str = "No roadnet update for " + this.f17049b + "," + this.c;
                } else {
                    if (responseCode == 204) {
                        str = "Not found bldg " + this.f17049b;
                        a.this.f17039h = true;
                    } else {
                        str = null;
                    }
                    zD = false;
                }
                if (a.this.f17034b != null) {
                    a.this.f17034b.a(zD, str);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            a.this.f17035d = false;
        }
    }

    public interface c {
        void a(boolean z10, String str);
    }

    public static class d implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f17050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f17051b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C0092a f17052d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public C0092a f17054f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public short[][] f17056h;
        public String c = "0|3";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C0092a f17053e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public C0092a f17055g = this.f17053e;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f17057i = "gcj02";

        public d(String str) {
            this.f17050a = str;
        }

        public double a(double d10) {
            C0092a c0092a = this.f17055g;
            return (d10 + c0092a.f17043d) * c0092a.c;
        }

        public double b(double d10) {
            C0092a c0092a = this.f17055g;
            return (d10 + c0092a.f17045f) * c0092a.f17044e;
        }

        public double c(double d10) {
            C0092a c0092a = this.f17055g;
            return (d10 / c0092a.c) - c0092a.f17043d;
        }

        public double d(double d10) {
            C0092a c0092a = this.f17055g;
            return (d10 / c0092a.f17044e) - c0092a.f17045f;
        }

        public C0092a a() {
            return this.f17055g;
        }

        public void b(String str) {
            String[] strArrSplit = str.split("\\t");
            this.f17051b = strArrSplit[1];
            this.f17052d = new C0092a(strArrSplit[2]);
            this.f17054f = new C0092a(strArrSplit[3]);
            C0092a c0092a = new C0092a(strArrSplit[4]);
            this.f17053e = c0092a;
            this.f17055g = c0092a;
            this.f17056h = (short[][]) Array.newInstance((Class<?>) Short.TYPE, (int) c0092a.f17046g, (int) c0092a.f17047h);
            for (int i3 = 0; i3 < this.f17055g.f17046g; i3++) {
                int i10 = 0;
                while (true) {
                    double d10 = i10;
                    double d11 = this.f17055g.f17047h;
                    if (d10 < d11) {
                        this.f17056h[i3][i10] = (short) (strArrSplit[5].charAt((((int) d11) * i3) + i10) - '0');
                        i10++;
                    }
                }
            }
            if (strArrSplit.length >= 7) {
                this.c = strArrSplit[6];
            }
        }

        public void a(String str) {
            C0092a c0092a;
            if (str != null) {
                String lowerCase = str.toLowerCase();
                this.f17057i = lowerCase;
                if (lowerCase.startsWith("wgs84")) {
                    c0092a = this.f17052d;
                } else if (this.f17057i.startsWith("bd09")) {
                    c0092a = this.f17054f;
                } else if (!this.f17057i.startsWith("gcj02")) {
                    return;
                } else {
                    c0092a = this.f17053e;
                }
                this.f17055g = c0092a;
            }
        }
    }

    public static class e implements HostnameVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private URL f17058a;

        public e(URL url) {
            this.f17058a = url;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f17058a.getHost().equals(str);
        }
    }

    private a(Context context) {
        this.f17036e = "rn";
        this.f17036e = new File(context.getCacheDir(), this.f17036e).getAbsolutePath();
    }

    public static a a() {
        return f17033a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(String str) {
        return str;
    }

    private String e(String str) {
        File file = new File(this.f17036e);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles(new com.baidu.location.indoor.mapversion.b.b(this, str));
            if (fileArrListFiles != null && fileArrListFiles.length == 1) {
                String[] strArrSplit = fileArrListFiles[0].getName().split("_");
                if (strArrSplit.length < 2) {
                    return null;
                }
                return strArrSplit[1];
            }
            for (int i3 = 0; fileArrListFiles != null && i3 < fileArrListFiles.length; i3++) {
                fileArrListFiles[i3].delete();
            }
        }
        return null;
    }

    private File f(String str) {
        return new File(this.f17036e + "/" + a(str, e(str)));
    }

    private boolean g(String str) {
        File fileF = f(str);
        return fileF.exists() && fileF.length() > 0;
    }

    private boolean h(String str) {
        return System.currentTimeMillis() - f(str).lastModified() > 1296000000;
    }

    private ArrayList<Double> i(String str) {
        double dDoubleValue;
        ArrayList<Double> arrayList = new ArrayList<>();
        int i3 = 0;
        while (i3 < str.length()) {
            if (str.charAt(i3) == ',') {
                int i10 = i3 + 1;
                i3 += 2;
                dDoubleValue = Integer.valueOf(str.substring(i10, i3)).intValue();
            } else if (str.charAt(i3) == '.') {
                int i11 = i3 + 1;
                i3 += 4;
                dDoubleValue = Double.valueOf(str.substring(i11, i3)).doubleValue();
            } else {
                int i12 = i3 + 2;
                double dIntValue = Integer.valueOf(str.substring(i3, i12)).intValue();
                i3 = i12;
                dDoubleValue = dIntValue;
            }
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        return arrayList;
    }

    private void j(String str) {
        String[] strArrSplit = str.split("\\t");
        String lowerCase = strArrSplit[1].split("_")[1].toLowerCase();
        try {
            if (this.f17040i.containsKey(lowerCase)) {
                ArrayList<Double> arrayListI = i(strArrSplit[5]);
                int length = this.f17040i.get(lowerCase).f17056h.length;
                int length2 = this.f17040i.get(lowerCase).f17056h[0].length;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length2);
                int i3 = 0;
                for (int i10 = 0; i10 < length; i10++) {
                    for (int i11 = 0; i11 < length2; i11++) {
                        if (this.f17040i.get(lowerCase).f17056h[i10][i11] <= 0 || this.f17040i.get(lowerCase).f17056h[i10][i11] == 9) {
                            dArr[i10][i11] = 0.0d;
                        } else {
                            dArr[i10][i11] = arrayListI.get(i3).doubleValue();
                            i3++;
                        }
                    }
                }
                this.j.put(lowerCase.toLowerCase(), dArr);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void k(String str) {
        if (this.f17035d) {
            return;
        }
        this.f17035d = true;
        b bVar = new b(str, e(str));
        this.f17037f = bVar;
        bVar.start();
    }

    public d b(String str) {
        return this.f17040i.get(str.toLowerCase());
    }

    public static a a(Context context) {
        if (f17033a == null) {
            f17033a = new a(context);
        }
        return f17033a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        String str = this.c;
        if (str == null) {
            return false;
        }
        File fileF = f(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (!com.baidu.location.indoor.mapversion.b.d.a(fileF, byteArrayOutputStream)) {
            return false;
        }
        this.f17040i.clear();
        this.j.clear();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.split("\\t")[1].split("_")[0].equals(MapBundleKey.MapObjKey.OBJ_GEO)) {
                    j(line);
                } else {
                    d dVar = new d(this.c);
                    dVar.b(line);
                    dVar.a(this.f17038g);
                    this.f17040i.put(dVar.f17051b.toLowerCase(), dVar);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        bufferedReader.close();
        return true;
    }

    public d c() {
        return this.k;
    }

    public void b() {
        this.f17040i.clear();
        this.j.clear();
        this.c = null;
        this.f17035d = false;
    }

    public double[][] c(String str) {
        return this.j.get(str.toLowerCase());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, String str2) {
        try {
            File file = new File(this.f17036e + "/" + a(str, str2));
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static String a(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(map);
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            fileInputStream.close();
            for (int length = 32 - string.length(); length > 0; length--) {
                string = "0" + string;
            }
            return string;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, String str2) {
        return androidx.compose.foundation.text.o.u(new StringBuilder(), d(str), "_", str2);
    }

    public void a(double d10, double d11) {
        if (this.k == null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            Location.distanceBetween(d11, d10, d11, d10 + 0.01d, fArr);
            double d12 = ((double) fArr[0]) / 0.01d;
            Location.distanceBetween(d11, d10, d11 + 0.01d, d10, fArr2);
            double d13 = ((double) fArr2[0]) / 0.01d;
            d dVar = new d("outdoor");
            this.k = dVar;
            dVar.f17051b = "out";
            dVar.f17055g = new C0092a("0|1.0|" + d12 + "|" + (-d10) + "|" + d13 + "|" + (-d11) + "|0|0");
        }
    }

    public void a(String str) {
        this.f17038g = str;
    }

    public void a(String str, c cVar) {
        String str2 = this.c;
        if ((str2 == null || !str.equals(str2)) && !this.f17039h) {
            this.f17034b = cVar;
            if (!g(str) || h(str)) {
                k(str);
                return;
            }
            this.c = str;
            d();
            c cVar2 = this.f17034b;
            if (cVar2 != null) {
                cVar2.a(true, "OK");
            }
        }
    }
}
