package com.baidu.location.b;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import androidx.appcompat.widget.d1;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.developerextra.Battery;
import com.facebook.react.uimanager.ViewProps;
import com.realsil.sdk.bbpro.params.Mmi;
import com.yalantis.ucrop.view.CropImageView;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f16225f = "0";
    private static h j;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Handler f16234I;
    private int k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private double f16247l = 0.699999988079071d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f16248m = "3G|4G";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f16249n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f16250o = 307200;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f16251p = 15;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f16252q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private double f16253r = 3.5d;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private double f16254s = 3.0d;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private double f16255t = 0.5d;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f16256u = 300;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f16257v = 60;
    private int w = 0;
    private int x = 60;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f16258y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f16259z = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private b f16226A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f16227B = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f16228C = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f16229D = 0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f16230E = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f16231F = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f16232G = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f16233H = 500;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f16240a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Location f16241b = null;
    Location c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    StringBuilder f16242d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f16243e = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private byte[] f16235J = new byte[4];

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private byte[] f16236K = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f16237L = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private List<Byte> f16238M = null;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f16239N = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f16244g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    double f16245h = 116.22345545d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    double f16246i = 40.245667323d;

    public static class a implements HostnameVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private URL f16260a;

        public a(URL url) {
            this.f16260a = url;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return this.f16260a.getHost().equals(str);
        }
    }

    public class b extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f16261a = null;

        public b() {
            this.k = new HashMap();
        }

        public void a(String str) {
            this.f16261a = str;
            e("https://loc.map.baidu.com/cc.php");
        }

        @Override // com.baidu.location.e.g
        public void b() {
            this.f16842h = "https://loc.map.baidu.com/cc.php";
            String strEncode = Jni.encode(this.f16261a);
            this.f16261a = null;
            this.k.put("q", strEncode);
        }

        @Override // com.baidu.location.e.g
        public void a(boolean z10) {
            String str;
            if (z10 && (str = this.j) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.put("prod", com.baidu.location.e.b.f16805e);
                    jSONObject.put("uptime", System.currentTimeMillis());
                    h.this.e(jSONObject.toString());
                } catch (Exception unused) {
                }
            }
            Map<String, Object> map = this.k;
            if (map != null) {
                map.clear();
            }
        }
    }

    private h() {
        this.f16234I = null;
        this.f16234I = new Handler();
    }

    public static h a() {
        if (j == null) {
            j = new h();
        }
        return j;
    }

    private String b(String str) {
        Calendar calendar = Calendar.getInstance();
        return String.format(str, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
    }

    private void c() {
        if (this.f16239N) {
            return;
        }
        this.f16239N = true;
        d(com.baidu.location.e.b.f16805e);
        j();
        d();
    }

    private void d() {
        String[] strArrSplit = "9.4.0.1".split("\\.");
        int length = strArrSplit.length;
        byte[] bArr = this.f16235J;
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = 0;
        if (length >= 4) {
            length = 4;
        }
        for (int i3 = 0; i3 < length; i3++) {
            try {
                this.f16235J[i3] = (byte) (Integer.valueOf(strArrSplit[i3]).intValue() & 255);
            } catch (Exception unused) {
            }
        }
        this.f16236K = a(com.baidu.location.e.b.f16805e + ":" + com.baidu.location.e.b.a().c);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00fe A[PHI: r2
  0x00fe: PHI (r2v26 byte) = (r2v18 byte), (r2v30 byte) binds: [B:36:0x011e, B:30:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    private void e(Location location) {
        byte bearing;
        if (location == null) {
            return;
        }
        int longitude = (int) ((location.getLongitude() - this.f16241b.getLongitude()) * 1000000.0d);
        int latitude = (int) ((location.getLatitude() - this.f16241b.getLatitude()) * 1000000.0d);
        int i3 = !location.hasBearing() ? 1 : 0;
        int i10 = !location.hasSpeed() ? 1 : 0;
        char c = longitude > 0 ? (char) 0 : (char) 1;
        int iAbs = Math.abs(longitude);
        char c10 = latitude > 0 ? (char) 0 : (char) 1;
        int iAbs2 = Math.abs(latitude);
        if (this.f16237L > 1) {
            this.c = this.f16241b;
        }
        this.f16241b = location;
        if (this.c != null && location.getTime() > this.c.getTime() && this.f16241b.getTime() - this.c.getTime() < 5000) {
            long time = this.f16241b.getTime() - this.c.getTime();
            float[] fArr = new float[2];
            Location.distanceBetween(this.f16241b.getAltitude(), this.f16241b.getLongitude(), this.c.getLatitude(), this.c.getLongitude(), fArr);
            double speed = ((fArr[0] - (this.c.getSpeed() * time)) * 2.0f) / (time * time);
            if (speed > this.f16231F) {
                this.f16231F = (float) speed;
            }
        }
        this.f16238M.add(Byte.valueOf((byte) (iAbs & 255)));
        this.f16238M.add(Byte.valueOf((byte) ((iAbs & 65280) >> 8)));
        this.f16238M.add(Byte.valueOf((byte) (iAbs2 & 255)));
        this.f16238M.add(Byte.valueOf((byte) ((iAbs2 & 65280) >> 8)));
        if (i3 > 0) {
            bearing = c10 > 0 ? (byte) 96 : (byte) 32;
            if (c > 0) {
                bearing = (byte) (bearing | (-128));
            }
        } else {
            bearing = (byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & 31);
            if (c10 > 0) {
                bearing = (byte) (bearing | 64);
            }
            if (c > 0) {
                bearing = (byte) (bearing | (-128));
            }
        }
        this.f16238M.add(Byte.valueOf(bearing));
        if (i10 > 0) {
            this.f16238M.add((byte) -128);
        } else {
            this.f16238M.add(Byte.valueOf((byte) (((byte) (((int) ((((double) location.getSpeed()) * 3.6d) / 4.0d)) & 255)) & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT)));
        }
    }

    private boolean f() {
        if (this.f16227B) {
            if (!this.f16228C) {
                if (this.f16230E < this.f16255t) {
                    this.f16228C = true;
                    this.f16229D = this.f16251p;
                }
                return true;
            }
            if (this.f16230E >= this.f16255t) {
                this.f16229D = 0;
                this.f16228C = false;
                return true;
            }
            int i3 = this.f16229D + this.f16251p;
            this.f16229D = i3;
            if (i3 <= this.f16256u || System.currentTimeMillis() - this.f16232G > this.f16257v * 1000) {
                return true;
            }
        } else {
            if (this.f16230E >= this.f16253r || this.f16231F >= this.f16254s) {
                this.f16227B = true;
                return true;
            }
            if (this.w == 1 && System.currentTimeMillis() - this.f16232G > this.x * 1000) {
                return true;
            }
        }
        return false;
    }

    private void g() {
        this.f16238M = null;
        this.f16243e = 0L;
        this.f16237L = 0;
        this.f16241b = null;
        this.c = null;
        this.f16230E = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16231F = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    private void h() {
        if (this.f16243e == 0 || System.currentTimeMillis() - this.f16243e < this.f16251p * 1000) {
            return;
        }
        if (com.baidu.location.f.getServiceContext().getSharedPreferences("loc_navi_mode", 4).getBoolean("is_navi_on", false)) {
            g();
            return;
        }
        if (this.f16249n == 1 && !f()) {
            g();
            return;
        }
        if (com.baidu.location.e.b.f16805e.equals("com.ubercab.driver")) {
            if (e()) {
                g();
                return;
            }
        } else if (!a(com.baidu.location.e.b.f16805e, com.baidu.location.f.getServiceContext())) {
            g();
            return;
        }
        List<Byte> list = this.f16238M;
        if (list != null) {
            try {
                int size = list.size();
                this.f16238M.set(0, Byte.valueOf((byte) (size & 255)));
                this.f16238M.set(1, Byte.valueOf((byte) ((65280 & size) >> 8)));
                this.f16238M.set(3, Byte.valueOf((byte) (this.f16237L & 255)));
                byte[] bArr = new byte[size];
                for (int i3 = 0; i3 < size; i3++) {
                    bArr[i3] = this.f16238M.get(i3).byteValue();
                }
                File file = new File(com.baidu.location.e.o.h(), "baidu/tempdata");
                if (!file.exists()) {
                    file.mkdirs();
                }
                if (file.exists()) {
                    File file2 = new File(file, "intime.dat");
                    if (file2.exists()) {
                        file2.delete();
                    }
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                        bufferedOutputStream.write(bArr);
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        new j(this).start();
                    } catch (Exception unused) {
                    }
                }
                g();
                this.f16232G = System.currentTimeMillis();
            } catch (Exception unused2) {
            }
        }
    }

    private void i() {
        List<Byte> list;
        byte b10;
        this.f16238M.add((byte) 0);
        this.f16238M.add((byte) 0);
        if (f16225f.equals("0")) {
            list = this.f16238M;
            b10 = -82;
        } else {
            list = this.f16238M;
            b10 = -66;
        }
        list.add(Byte.valueOf(b10));
        this.f16238M.add((byte) 0);
        this.f16238M.add(Byte.valueOf(this.f16235J[0]));
        this.f16238M.add(Byte.valueOf(this.f16235J[1]));
        this.f16238M.add(Byte.valueOf(this.f16235J[2]));
        this.f16238M.add(Byte.valueOf(this.f16235J[3]));
        int length = this.f16236K.length;
        this.f16238M.add(Byte.valueOf((byte) ((length + 1) & 255)));
        for (int i3 = 0; i3 < length; i3++) {
            this.f16238M.add(Byte.valueOf(this.f16236K[i3]));
        }
    }

    private void j() {
        if (System.currentTimeMillis() - this.f16259z > 86400000) {
            if (this.f16226A == null) {
                this.f16226A = new b();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(com.baidu.location.e.b.a().a(false));
            stringBuffer.append(com.baidu.location.b.b.a().d());
            this.f16226A.a(stringBuffer.toString());
        }
        k();
    }

    private void c(int i3) {
        if (i3 == 0) {
            return;
        }
        try {
            File file = new File(d1.p(com.baidu.location.e.n.f16861a, "/grtcf.dat", new StringBuilder()));
            if (!file.exists()) {
                File file2 = new File(com.baidu.location.e.n.f16861a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                randomAccessFile.writeInt(0);
                randomAccessFile.seek(8L);
                byte[] bytes = "1980_01_01:0".getBytes();
                randomAccessFile.writeInt(bytes.length);
                randomAccessFile.write(bytes);
                randomAccessFile.seek(200L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.seek(800L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(8L);
            byte[] bytes2 = (b("%d_%02d_%02d") + ":" + i3).getBytes();
            randomAccessFile2.writeInt(bytes2.length);
            randomAccessFile2.write(bytes2);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    private void d(Location location) {
        this.f16243e = System.currentTimeMillis();
        b((int) (location.getTime() / 1000));
        b((int) (location.getLongitude() * 1000000.0d));
        b((int) (location.getLatitude() * 1000000.0d));
        int i3 = !location.hasBearing() ? 1 : 0;
        int i10 = !location.hasSpeed() ? 1 : 0;
        if (i3 > 0) {
            this.f16238M.add((byte) 32);
        } else {
            this.f16238M.add(Byte.valueOf((byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & (-33))));
        }
        if (i10 > 0) {
            this.f16238M.add((byte) -128);
        } else {
            this.f16238M.add(Byte.valueOf((byte) (((byte) (((int) ((((double) location.getSpeed()) * 3.6d) / 4.0d)) & 255)) & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT)));
        }
        this.f16241b = location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        try {
            File file = new File(d1.p(com.baidu.location.e.n.f16861a, "/grtcf.dat", new StringBuilder()));
            if (!file.exists()) {
                File file2 = new File(com.baidu.location.e.n.f16861a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                randomAccessFile.writeInt(0);
                randomAccessFile.seek(8L);
                byte[] bytes = "1980_01_01:0".getBytes();
                randomAccessFile.writeInt(bytes.length);
                randomAccessFile.write(bytes);
                randomAccessFile.seek(200L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.seek(800L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(2L);
            int i3 = randomAccessFile2.readInt();
            int i10 = 1;
            while (i10 <= i3) {
                randomAccessFile2.seek(i10 * 2048);
                int i11 = randomAccessFile2.readInt();
                byte[] bArr = new byte[i11];
                randomAccessFile2.read(bArr, 0, i11);
                if (new String(bArr).contains(com.baidu.location.e.b.f16805e)) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 >= i3) {
                randomAccessFile2.seek(2L);
                randomAccessFile2.writeInt(i10);
            }
            randomAccessFile2.seek(i10 * 2048);
            byte[] bytes2 = str.getBytes();
            randomAccessFile2.writeInt(bytes2.length);
            randomAccessFile2.write(bytes2);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    public void b() {
        if (this.f16239N) {
            this.f16239N = false;
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(File file, String str) {
        String string = UUID.randomUUID().toString();
        try {
            HttpsURLConnection.setDefaultSSLSocketFactory(com.baidu.location.e.o.k());
            URL url = new URL(str);
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
            httpsURLConnection.setReadTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
            httpsURLConnection.setConnectTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setRequestProperty("Charset", "utf-8");
            httpsURLConnection.setHostnameVerifier(new a(url));
            httpsURLConnection.setRequestProperty("connection", "close");
            httpsURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + string);
            if (file == null || !file.exists()) {
                return "0";
            }
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            StringBuffer stringBuffer = new StringBuffer("--");
            stringBuffer.append(string);
            stringBuffer.append("\r\n");
            stringBuffer.append("Content-Disposition: form-data; name=\"location_dat\"; filename=\"" + file.getName() + "\"\r\n");
            stringBuffer.append("Content-Type: application/octet-stream; charset=utf-8\r\n\r\n");
            dataOutputStream.write(stringBuffer.toString().getBytes());
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i3 = fileInputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                dataOutputStream.write(bArr, 0, i3);
            }
            fileInputStream.close();
            dataOutputStream.write("\r\n".getBytes());
            dataOutputStream.write(("--" + string + "--\r\n").getBytes());
            dataOutputStream.flush();
            dataOutputStream.close();
            int responseCode = httpsURLConnection.getResponseCode();
            outputStream.close();
            httpsURLConnection.disconnect();
            int i10 = this.f16258y + 400;
            this.f16258y = i10;
            c(i10);
            return responseCode == 200 ? "1" : "0";
        } catch (MalformedURLException | IOException unused) {
            return "0";
        } catch (Exception e10) {
            e10.printStackTrace();
            return "0";
        }
    }

    private void b(int i3) {
        byte[] bArrA = a(i3);
        for (int i10 = 0; i10 < 4; i10++) {
            this.f16238M.add(Byte.valueOf(bArrA[i10]));
        }
    }

    private void d(String str) {
        try {
            File file = new File(d1.p(com.baidu.location.e.n.f16861a, "/grtcf.dat", new StringBuilder()));
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(2L);
                int i3 = randomAccessFile.readInt();
                randomAccessFile.seek(8L);
                int i10 = randomAccessFile.readInt();
                if (i10 < 4096) {
                    byte[] bArr = new byte[i10];
                    randomAccessFile.read(bArr, 0, i10);
                    String str2 = new String(bArr);
                    if (str2.contains(b("%d_%02d_%02d")) && str2.contains(":")) {
                        try {
                            String[] strArrSplit = str2.split(":");
                            if (strArrSplit.length > 1) {
                                this.f16258y = Integer.valueOf(strArrSplit[1]).intValue();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                for (int i11 = 1; i11 <= i3; i11++) {
                    randomAccessFile.seek(i11 * 2048);
                    int i12 = randomAccessFile.readInt();
                    if (i12 <= 4096) {
                        byte[] bArr2 = new byte[i12];
                        randomAccessFile.read(bArr2, 0, i12);
                        String str3 = new String(bArr2);
                        if (str != null && str3.contains(str)) {
                            c(str3);
                            break;
                        }
                    }
                }
                randomAccessFile.close();
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Location location) {
        c(location);
        h();
    }

    public void a(Location location) {
        if (!this.f16239N) {
            c();
        }
        boolean z10 = ((double) Battery.a().f()) < this.f16247l * 100.0d;
        if (this.k == 1 && z10 && this.f16248m.contains(com.baidu.location.d.d.a(com.baidu.location.d.b.a().e()))) {
            if (this.f16249n != 1 || this.f16258y <= this.f16250o) {
                this.f16234I.post(new i(this, location));
            }
        }
    }

    private boolean a(String str, Context context) {
        return true;
    }

    private void c(Location location) {
        if (System.currentTimeMillis() - this.f16240a < this.f16233H || location == null) {
            return;
        }
        if (location.hasSpeed() && location.getSpeed() > this.f16230E) {
            this.f16230E = location.getSpeed();
        }
        try {
            if (this.f16238M == null) {
                this.f16238M = new ArrayList();
                i();
                d(location);
            } else {
                e(location);
            }
        } catch (Exception unused) {
        }
        this.f16237L++;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b A[Catch: Exception -> 0x005e, TRY_LEAVE, TryCatch #2 {Exception -> 0x005e, blocks: (B:25:0x0056, B:27:0x005b), top: B:35:0x0056 }] */
    private boolean e() throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        FileLock fileLockTryLock = null;
        fileChannel = null;
        RandomAccessFile randomAccessFile2 = null;
        boolean z10 = false;
        try {
            try {
                File file = new File(com.baidu.location.e.o.f() + File.separator + "gflk.dat");
                if (!file.exists()) {
                    file.createNewFile();
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    try {
                        fileLockTryLock = channel.tryLock();
                    } catch (Exception unused) {
                        z10 = true;
                    } catch (Throwable th) {
                        th = th;
                        fileChannel = channel;
                        if (fileChannel != null) {
                            try {
                                fileChannel.close();
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                            } catch (Exception unused2) {
                                throw th;
                            }
                        } else if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        throw th;
                    }
                    if (fileLockTryLock != null) {
                        fileLockTryLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    randomAccessFile.close();
                } catch (Exception unused3) {
                    randomAccessFile2 = randomAccessFile;
                    if (randomAccessFile2 != null) {
                        randomAccessFile2.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception unused4) {
            }
        } catch (Exception unused5) {
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
        return z10;
    }

    private byte[] a(int i3) {
        return new byte[]{(byte) (i3 & 255), (byte) ((65280 & i3) >> 8), (byte) ((16711680 & i3) >> 16), (byte) ((i3 & (-16777216)) >> 24)};
    }

    private void c(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(ViewProps.ON)) {
                    this.k = jSONObject.getInt(ViewProps.ON);
                }
                if (jSONObject.has("bash")) {
                    this.f16247l = jSONObject.getDouble("bash");
                }
                if (jSONObject.has("net")) {
                    this.f16248m = jSONObject.getString("net");
                }
                if (jSONObject.has("tcon")) {
                    this.f16249n = jSONObject.getInt("tcon");
                }
                if (jSONObject.has("tcsh")) {
                    this.f16250o = jSONObject.getInt("tcsh");
                }
                if (jSONObject.has("per")) {
                    this.f16251p = jSONObject.getInt("per");
                }
                if (jSONObject.has("chdron")) {
                    this.f16252q = jSONObject.getInt("chdron");
                }
                if (jSONObject.has("spsh")) {
                    this.f16253r = jSONObject.getDouble("spsh");
                }
                if (jSONObject.has("acsh")) {
                    this.f16254s = jSONObject.getDouble("acsh");
                }
                if (jSONObject.has("stspsh")) {
                    this.f16255t = jSONObject.getDouble("stspsh");
                }
                if (jSONObject.has("drstsh")) {
                    this.f16256u = jSONObject.getInt("drstsh");
                }
                if (jSONObject.has("stper")) {
                    this.f16257v = jSONObject.getInt("stper");
                }
                if (jSONObject.has("nondron")) {
                    this.w = jSONObject.getInt("nondron");
                }
                if (jSONObject.has("nondrper")) {
                    this.x = jSONObject.getInt("nondrper");
                }
                if (jSONObject.has("uptime")) {
                    this.f16259z = jSONObject.getLong("uptime");
                }
                k();
            } catch (JSONException unused) {
            }
        }
    }

    private byte[] a(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes();
        byte bNextInt = (byte) new SecureRandom().nextInt(255);
        byte bNextInt2 = (byte) new SecureRandom().nextInt(255);
        byte[] bArr = new byte[bytes.length + 2];
        int length = bytes.length;
        int i3 = 0;
        int i10 = 0;
        while (i3 < length) {
            bArr[i10] = (byte) (bytes[i3] ^ bNextInt);
            i3++;
            i10++;
        }
        bArr[i10] = bNextInt;
        bArr[i10 + 1] = bNextInt2;
        return bArr;
    }

    private void k() {
    }
}
