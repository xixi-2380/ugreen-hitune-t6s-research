package com.baidu.location.developerextra;

import android.content.SharedPreferences;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.Jni;
import com.baidu.location.b.x;
import com.baidu.location.e.n;
import com.baidu.location.e.o;
import com.baidu.location.service.LocationService;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.iflytek.sparkchain.utils.DataUtil;
import com.quick.qt.analytics.pro.j;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static d f16756i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f16757l = d1.p(n.f16861a, "/conlts.dat", new StringBuilder());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f16758m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f16759n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f16760o = 0;
    private a j = null;
    private long k = 604800;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16761a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16762b = true;
    public boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16763d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16764e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16765f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16766g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16767h = false;

    public class a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f16768a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f16769b = false;
        boolean c = false;

        public a() {
            this.k = new HashMap();
        }

        public void a(String str, boolean z10) {
            if (this.c) {
                return;
            }
            this.c = true;
            this.f16768a = str;
            this.f16769b = z10;
            ExecutorService executorServiceC = x.a().c();
            if (z10) {
                a(executorServiceC, true, "loc.map.baidu.com");
            } else if (executorServiceC != null) {
                a(executorServiceC, com.baidu.location.e.d.f16818d);
            } else {
                e(com.baidu.location.e.d.f16818d);
            }
        }

        @Override // com.baidu.location.e.g
        public void b() {
            Map<String, Object> map;
            String str;
            this.f16843i = 2;
            String strEncode = Jni.encode(this.f16768a);
            this.f16768a = null;
            if (this.f16769b) {
                map = this.k;
                str = "grid";
            } else {
                map = this.k;
                str = "conf";
            }
            map.put("qt", str);
            this.k.put(TmpConstant.KEY_IOT_PERFORMANCE_EVENT_REQ, strEncode);
        }

        @Override // com.baidu.location.e.g
        public void a(boolean z10) {
            String str;
            if (!z10 || (str = this.j) == null) {
                d.this.b((String) null);
            } else if (this.f16769b) {
                d.this.a(this.f16845m);
            } else {
                d.this.b(str);
            }
            Map<String, Object> map = this.k;
            if (map != null) {
                map.clear();
            }
            this.c = false;
        }
    }

    private d() {
    }

    public static d a() {
        if (f16756i == null) {
            f16756i = new d();
        }
        return f16756i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        String str = "&ver=" + o.x + "&usr=" + com.baidu.location.e.b.a().b() + "&app=" + com.baidu.location.e.b.f16805e + "&prod=" + com.baidu.location.e.b.f16806f;
        if (this.j == null) {
            this.j = new a();
        }
        if (o.b()) {
            return;
        }
        this.j.a(str, false);
    }

    private void f() {
        String strP = d1.p(n.f16861a, "/config.dat", new StringBuilder());
        byte[] bytes = String.format(Locale.CHINA, "{\"ver\":\"%d\",\"gps\":\"%.1f|%.1f|%.1f|%.1f|%d|%d|%d|%d|%d|%d|%d\",\"up\":\"%.1f|%.1f|%.1f|%.1f\",\"wf\":\"%d|%.1f|%d|%.1f\",\"ab\":\"%.2f|%.2f|%d|%d\",\"gpc\":\"%d|%d|%d|%d|%d|%d\",\"zxd\":\"%.1f|%.1f|%d|%d|%d\",\"shak\":\"%d|%d|%.1f\",\"dmx\":%d}", Integer.valueOf(o.x), Float.valueOf(o.f16910y), Float.valueOf(o.f16911z), Float.valueOf(o.f16863A), Float.valueOf(o.f16864B), Integer.valueOf(o.f16865C), Integer.valueOf(o.f16866D), Integer.valueOf(o.f16867E), Integer.valueOf(o.f16868F), Integer.valueOf(o.f16869G), Integer.valueOf(o.f16870H), Integer.valueOf(o.f16871I), Float.valueOf(o.f16872J), Float.valueOf(o.f16873K), Float.valueOf(o.f16874L), Float.valueOf(o.f16875M), Integer.valueOf(o.f16876N), Float.valueOf(o.f16878P), Integer.valueOf(o.f16879Q), Float.valueOf(o.f16880R), Float.valueOf(o.f16881S), Float.valueOf(o.f16882T), Integer.valueOf(o.f16883U), Integer.valueOf(o.V), Integer.valueOf(o.aa ? 1 : 0), Integer.valueOf(o.f16889ab ? 1 : 0), Integer.valueOf(o.ac), Integer.valueOf(o.f16891ae), Long.valueOf(o.ak), Integer.valueOf(o.an), Float.valueOf(o.ar), Float.valueOf(o.as), Integer.valueOf(o.at), Integer.valueOf(o.au), Integer.valueOf(o.av), Integer.valueOf(o.ao), Integer.valueOf(o.ap), Float.valueOf(o.aq), Integer.valueOf(o.am)).getBytes();
        try {
            File file = new File(strP);
            if (!file.exists()) {
                File file2 = new File(n.f16861a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(0L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(0L);
            randomAccessFile2.writeBoolean(true);
            randomAccessFile2.seek(2L);
            randomAccessFile2.writeInt(bytes.length);
            randomAccessFile2.write(bytes);
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    private void g() {
        byte[] bArr;
        try {
            File file = new File(d1.p(n.f16861a, "/config.dat", new StringBuilder()));
            if (!file.exists()) {
                File file2 = new File(n.f16861a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (!file.createNewFile()) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(0L);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.writeBoolean(false);
                randomAccessFile.close();
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            randomAccessFile2.seek(1L);
            randomAccessFile2.writeBoolean(true);
            randomAccessFile2.seek(1024L);
            randomAccessFile2.writeDouble(o.f16906s);
            randomAccessFile2.writeDouble(o.f16907t);
            randomAccessFile2.writeBoolean(o.w);
            if (o.w && (bArr = o.f16909v) != null) {
                randomAccessFile2.write(bArr);
            }
            randomAccessFile2.close();
        } catch (Exception unused) {
        }
    }

    private void h() {
        try {
            File file = new File(d1.p(n.f16861a, "/config.dat", new StringBuilder()));
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                if (randomAccessFile.readBoolean()) {
                    randomAccessFile.seek(2L);
                    int i3 = randomAccessFile.readInt();
                    byte[] bArr = new byte[i3];
                    randomAccessFile.read(bArr, 0, i3);
                    a(new String(bArr));
                }
                randomAccessFile.seek(1L);
                if (randomAccessFile.readBoolean()) {
                    randomAccessFile.seek(1024L);
                    o.f16906s = randomAccessFile.readDouble();
                    o.f16907t = randomAccessFile.readDouble();
                    boolean z10 = randomAccessFile.readBoolean();
                    o.w = z10;
                    if (z10) {
                        byte[] bArr2 = new byte[625];
                        o.f16909v = bArr2;
                        randomAccessFile.read(bArr2, 0, 625);
                    }
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
        if (o.f16902o) {
            String str = com.baidu.location.f.replaceFileName;
        }
    }

    private void i() {
        try {
            File file = new File(f16757l);
            if (file.exists()) {
                return;
            }
            File file2 = new File(n.f16861a);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (!file.createNewFile()) {
                file = null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(128);
            randomAccessFile.writeInt(0);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    private void j() {
        try {
            File file = new File(f16757l);
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(4L);
                int i3 = randomAccessFile.readInt();
                if (i3 > 3000) {
                    randomAccessFile.close();
                    f16760o = 0;
                    i();
                    return;
                }
                int i10 = randomAccessFile.readInt();
                randomAccessFile.seek(128L);
                byte[] bArr = new byte[i3];
                int i11 = 0;
                while (i11 < i10) {
                    randomAccessFile.seek((i3 * i11) + 128);
                    int i12 = randomAccessFile.readInt();
                    if (i12 > 0 && i12 < i3) {
                        randomAccessFile.read(bArr, 0, i12);
                        int i13 = i12 - 1;
                        if (bArr[i13] == 0) {
                            String str = new String(bArr, 0, i13);
                            com.baidu.location.e.b.a();
                            if (str.equals(com.baidu.location.e.b.f16805e)) {
                                f16758m = randomAccessFile.readInt();
                                f16760o = i11;
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i11++;
                }
                if (i11 == i10) {
                    f16760o = i10;
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
    }

    public void b() {
        h();
    }

    public void d() {
        if (System.currentTimeMillis() - com.baidu.location.e.e.a().c() > this.k * 1000) {
            com.baidu.location.e.e.a().b(System.currentTimeMillis());
            LocationService.a().postDelayed(new e(this), 1000L);
        }
    }

    private void a(int i3) {
        this.f16761a = (i3 & 1) == 1;
        this.f16762b = (i3 & 2) == 2;
        this.c = (i3 & 4) == 4;
        this.f16763d = (i3 & 8) == 8;
        this.f16765f = (i3 & DataUtil.SIZE_64K) == 65536;
        this.f16766g = (i3 & 131072) == 131072;
        if ((i3 & 16) == 16) {
            this.f16764e = false;
        }
    }

    private void b(int i3) {
        File file = new File(f16757l);
        if (!file.exists()) {
            i();
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(4L);
            int i10 = randomAccessFile.readInt();
            int i11 = randomAccessFile.readInt();
            randomAccessFile.seek((i10 * f16760o) + 128);
            byte[] bytes = (com.baidu.location.e.b.f16805e + (char) 0).getBytes();
            randomAccessFile.writeInt(bytes.length);
            randomAccessFile.write(bytes, 0, bytes.length);
            randomAccessFile.writeInt(i3);
            if (i11 == f16760o) {
                randomAccessFile.seek(8L);
                randomAccessFile.writeInt(i11 + 1);
            }
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        f16759n = -1;
        if (str != null) {
            try {
                if (a(str)) {
                    f();
                }
            } catch (Exception unused) {
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("ctr")) {
                    f16759n = Integer.parseInt(jSONObject.getString("ctr"));
                }
            } catch (Exception unused2) {
            }
            try {
                j();
                int i3 = f16759n;
                if (i3 != -1) {
                    b(i3);
                } else {
                    i3 = f16758m;
                    if (i3 == -1) {
                        i3 = -1;
                    }
                }
                if (i3 != -1) {
                    a(i3);
                }
            } catch (Exception unused3) {
            }
        }
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean z10 = (jSONObject.has("ipen") && jSONObject.getInt("ipen") == 0) ? false : true;
            int i3 = jSONObject.has("ipvt") ? jSONObject.getInt("ipvt") : 14400000;
            int i10 = jSONObject.has("ipvn") ? jSONObject.getInt("ipvn") : 10;
            SharedPreferences.Editor editorEdit = com.baidu.location.f.getServiceContext().getSharedPreferences("MapCoreServicePre", 0).edit();
            editorEdit.putBoolean("ipLocInfoUpload", z10);
            editorEdit.putInt("ipValidTime", i3);
            editorEdit.putInt("ipLocInfoUploadTimesPerDay", i10);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        try {
            if (bArr.length < 640) {
                o.w = false;
                o.f16907t = o.f16905r + 0.025d;
                o.f16906s = o.f16904q - 0.025d;
            } else {
                o.w = true;
                o.f16906s = Double.longBitsToDouble(((((long) bArr[7]) & 255) << 56) | ((((long) bArr[6]) & 255) << 48) | ((((long) bArr[5]) & 255) << 40) | ((((long) bArr[4]) & 255) << 32) | ((((long) bArr[3]) & 255) << 24) | ((((long) bArr[2]) & 255) << 16) | ((((long) bArr[1]) & 255) << 8) | (((long) bArr[0]) & 255));
                o.f16907t = Double.longBitsToDouble((((long) bArr[8]) & 255) | ((((long) bArr[15]) & 255) << 56) | ((((long) bArr[14]) & 255) << 48) | ((((long) bArr[13]) & 255) << 40) | ((((long) bArr[12]) & 255) << 32) | ((((long) bArr[11]) & 255) << 24) | ((((long) bArr[10]) & 255) << 16) | ((((long) bArr[9]) & 255) << 8));
                o.f16909v = new byte[625];
                for (int i3 = 0; i3 < 625; i3++) {
                    o.f16909v[i3] = bArr[i3 + 16];
                }
            }
            g();
        } catch (Exception unused) {
        }
    }

    private boolean a(String str) {
        boolean z10;
        int i3;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("ipconf")) {
                    try {
                        try {
                            a(jSONObject.getJSONObject("ipconf"));
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                    }
                }
                try {
                    if (jSONObject.has("is_check_Per")) {
                        try {
                            if (jSONObject.getInt("is_check_Per") > 0) {
                                o.ax = true;
                            }
                        } catch (Exception unused3) {
                        }
                    }
                    int i10 = Integer.parseInt(jSONObject.getString("ver"));
                    if (i10 > o.x) {
                        o.x = i10;
                        z10 = false;
                        if (jSONObject.has("gps")) {
                            try {
                                String[] strArrSplit = jSONObject.getString("gps").split("\\|");
                                i3 = 2;
                                if (strArrSplit.length > 10) {
                                    String str2 = strArrSplit[0];
                                    if (str2 != null && !str2.equals("")) {
                                        o.f16910y = Float.parseFloat(strArrSplit[0]);
                                    }
                                    String str3 = strArrSplit[1];
                                    if (str3 != null && !str3.equals("")) {
                                        o.f16911z = Float.parseFloat(strArrSplit[1]);
                                    }
                                    String str4 = strArrSplit[2];
                                    if (str4 != null && !str4.equals("")) {
                                        o.f16863A = Float.parseFloat(strArrSplit[2]);
                                    }
                                    String str5 = strArrSplit[3];
                                    if (str5 != null && !str5.equals("")) {
                                        o.f16864B = Float.parseFloat(strArrSplit[3]);
                                    }
                                    String str6 = strArrSplit[4];
                                    if (str6 != null && !str6.equals("")) {
                                        o.f16865C = Integer.parseInt(strArrSplit[4]);
                                    }
                                    String str7 = strArrSplit[5];
                                    if (str7 != null && !str7.equals("")) {
                                        o.f16866D = Integer.parseInt(strArrSplit[5]);
                                    }
                                    String str8 = strArrSplit[6];
                                    if (str8 != null && !str8.equals("")) {
                                        o.f16867E = Integer.parseInt(strArrSplit[6]);
                                    }
                                    String str9 = strArrSplit[7];
                                    if (str9 != null && !str9.equals("")) {
                                        o.f16868F = Integer.parseInt(strArrSplit[7]);
                                    }
                                    String str10 = strArrSplit[8];
                                    if (str10 != null && !str10.equals("")) {
                                        o.f16869G = Integer.parseInt(strArrSplit[8]);
                                    }
                                    String str11 = strArrSplit[9];
                                    if (str11 != null && !str11.equals("")) {
                                        o.f16870H = Integer.parseInt(strArrSplit[9]);
                                    }
                                    String str12 = strArrSplit[10];
                                    if (str12 != null && !str12.equals("")) {
                                        o.f16871I = Integer.parseInt(strArrSplit[10]);
                                    }
                                }
                            } catch (Exception unused4) {
                            }
                        } else {
                            i3 = 2;
                        }
                        if (jSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE)) {
                            String[] strArrSplit2 = jSONObject.getString(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE).split("\\|");
                            if (strArrSplit2.length > 3) {
                                String str13 = strArrSplit2[0];
                                if (str13 != null && !str13.equals("")) {
                                    o.f16872J = Float.parseFloat(strArrSplit2[0]);
                                }
                                String str14 = strArrSplit2[1];
                                if (str14 != null && !str14.equals("")) {
                                    o.f16873K = Float.parseFloat(strArrSplit2[1]);
                                }
                                String str15 = strArrSplit2[i3];
                                if (str15 != null && !str15.equals("")) {
                                    o.f16874L = Float.parseFloat(strArrSplit2[i3]);
                                }
                                String str16 = strArrSplit2[3];
                                if (str16 != null && !str16.equals("")) {
                                    o.f16875M = Float.parseFloat(strArrSplit2[3]);
                                }
                            }
                        }
                        if (jSONObject.has("wf")) {
                            String[] strArrSplit3 = jSONObject.getString("wf").split("\\|");
                            if (strArrSplit3.length > 3) {
                                String str17 = strArrSplit3[0];
                                if (str17 != null && !str17.equals("")) {
                                    o.f16876N = Integer.parseInt(strArrSplit3[0]);
                                }
                                String str18 = strArrSplit3[1];
                                if (str18 != null && !str18.equals("")) {
                                    o.f16878P = Float.parseFloat(strArrSplit3[1]);
                                }
                                String str19 = strArrSplit3[i3];
                                if (str19 != null && !str19.equals("")) {
                                    o.f16879Q = Integer.parseInt(strArrSplit3[i3]);
                                }
                                String str20 = strArrSplit3[3];
                                if (str20 != null && !str20.equals("")) {
                                    o.f16880R = Float.parseFloat(strArrSplit3[3]);
                                }
                            }
                        }
                        if (jSONObject.has(j.bc)) {
                            String[] strArrSplit4 = jSONObject.getString(j.bc).split("\\|");
                            if (strArrSplit4.length > 3) {
                                String str21 = strArrSplit4[0];
                                if (str21 != null && !str21.equals("")) {
                                    o.f16881S = Float.parseFloat(strArrSplit4[0]);
                                }
                                String str22 = strArrSplit4[1];
                                if (str22 != null && !str22.equals("")) {
                                    o.f16882T = Float.parseFloat(strArrSplit4[1]);
                                }
                                String str23 = strArrSplit4[i3];
                                if (str23 != null && !str23.equals("")) {
                                    o.f16883U = Integer.parseInt(strArrSplit4[i3]);
                                }
                                String str24 = strArrSplit4[3];
                                if (str24 != null && !str24.equals("")) {
                                    o.V = Integer.parseInt(strArrSplit4[3]);
                                }
                            }
                        }
                        if (jSONObject.has("zxd")) {
                            String[] strArrSplit5 = jSONObject.getString("zxd").split("\\|");
                            if (strArrSplit5.length > 4) {
                                String str25 = strArrSplit5[0];
                                if (str25 != null && !str25.equals("")) {
                                    o.ar = Float.parseFloat(strArrSplit5[0]);
                                }
                                String str26 = strArrSplit5[1];
                                if (str26 != null && !str26.equals("")) {
                                    o.as = Float.parseFloat(strArrSplit5[1]);
                                }
                                String str27 = strArrSplit5[i3];
                                if (str27 != null && !str27.equals("")) {
                                    o.at = Integer.parseInt(strArrSplit5[i3]);
                                }
                                String str28 = strArrSplit5[3];
                                if (str28 != null && !str28.equals("")) {
                                    o.au = Integer.parseInt(strArrSplit5[3]);
                                }
                                String str29 = strArrSplit5[4];
                                if (str29 != null && !str29.equals("")) {
                                    o.av = Integer.parseInt(strArrSplit5[4]);
                                }
                            }
                        }
                        if (jSONObject.has("gpc")) {
                            String[] strArrSplit6 = jSONObject.getString("gpc").split("\\|");
                            if (strArrSplit6.length > 5) {
                                String str30 = strArrSplit6[0];
                                if (str30 != null && !str30.equals("")) {
                                    if (Integer.parseInt(strArrSplit6[0]) > 0) {
                                        o.aa = true;
                                    } else {
                                        o.aa = false;
                                    }
                                }
                                String str31 = strArrSplit6[1];
                                if (str31 != null && !str31.equals("")) {
                                    if (Integer.parseInt(strArrSplit6[1]) > 0) {
                                        o.f16889ab = true;
                                    } else {
                                        o.f16889ab = false;
                                    }
                                }
                                String str32 = strArrSplit6[i3];
                                if (str32 != null && !str32.equals("")) {
                                    o.ac = Integer.parseInt(strArrSplit6[i3]);
                                }
                                String str33 = strArrSplit6[3];
                                if (str33 != null && !str33.equals("")) {
                                    o.f16891ae = Integer.parseInt(strArrSplit6[3]);
                                }
                                String str34 = strArrSplit6[4];
                                if (str34 != null && !str34.equals("")) {
                                    int i11 = Integer.parseInt(strArrSplit6[4]);
                                    if (i11 > 0) {
                                        long j = i11;
                                        o.ak = j;
                                        long j2 = j * 60000;
                                        o.ag = j2;
                                        o.al = j2 >> i3;
                                    } else {
                                        o.f16902o = false;
                                    }
                                }
                                String str35 = strArrSplit6[5];
                                if (str35 != null && !str35.equals("")) {
                                    o.an = Integer.parseInt(strArrSplit6[5]);
                                }
                            }
                        }
                        if (jSONObject.has("shak")) {
                            String[] strArrSplit7 = jSONObject.getString("shak").split("\\|");
                            if (strArrSplit7.length > i3) {
                                String str36 = strArrSplit7[0];
                                if (str36 != null && !str36.equals("")) {
                                    o.ao = Integer.parseInt(strArrSplit7[0]);
                                }
                                String str37 = strArrSplit7[1];
                                if (str37 != null && !str37.equals("")) {
                                    o.ap = Integer.parseInt(strArrSplit7[1]);
                                }
                                String str38 = strArrSplit7[2];
                                if (str38 != null && !str38.equals("")) {
                                    o.aq = Float.parseFloat(strArrSplit7[2]);
                                }
                            }
                        }
                        if (jSONObject.has("dmx")) {
                            o.am = jSONObject.getInt("dmx");
                        }
                        return true;
                    }
                } catch (Exception unused5) {
                }
            } catch (Exception unused6) {
            }
            return z10;
        }
        z10 = false;
        return z10;
    }

    public void c() {
    }
}
