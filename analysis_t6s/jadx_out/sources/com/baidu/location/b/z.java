package com.baidu.location.b;

import android.location.Location;
import android.net.wifi.ScanResult;
import android.os.Build;
import androidx.appcompat.widget.d1;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.google.android.exoplayer2.AbstractC1141j;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f16437B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f16438a = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private a f16439z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ArrayList<String> f16418b = new ArrayList<>();
    private static ArrayList<String> c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList<String> f16419d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f16420e = d1.p(com.baidu.location.e.n.f16861a, "/yo.dat", new StringBuilder());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f16421f = d1.p(com.baidu.location.e.n.f16861a, "/yoh.dat", new StringBuilder());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f16422g = d1.p(com.baidu.location.e.n.f16861a, "/yom.dat", new StringBuilder());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f16423h = d1.p(com.baidu.location.e.n.f16861a, "/yol.dat", new StringBuilder());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f16424i = d1.p(com.baidu.location.e.n.f16861a, "/yor.dat", new StringBuilder());
    private static File j = null;
    private static int k = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f16425l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f16426m = 16;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f16427n = 2048;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static double f16428o = 0.0d;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static double f16429p = 0.1d;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static double f16430q = 30.0d;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static double f16431r = 100.0d;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static int f16432s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static int f16433t = 64;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static int f16434u = 128;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Location f16435v = null;
    private static Location w = null;
    private static Location x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static com.baidu.location.d.l f16436y = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static z f16416A = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static long f16417C = 0;

    public class a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f16440a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f16441b = 0;
        int c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<String> f16443e = new ArrayList<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16444f = true;

        public a() {
            this.k = new HashMap();
        }

        public synchronized void a() {
            ExecutorService executorServiceC;
            String strD;
            String strD2;
            int i3;
            if (this.f16440a) {
                return;
            }
            int i10 = com.baidu.location.e.g.f16841q;
            if (i10 > 4 && (i3 = this.c) < i10) {
                this.c = i3 + 1;
                return;
            }
            this.c = 0;
            this.f16440a = true;
            this.f16441b = 0;
            try {
                ArrayList<String> arrayList = this.f16443e;
                if (arrayList == null || arrayList.size() < 1) {
                    if (this.f16443e == null) {
                        this.f16443e = new ArrayList<>();
                    }
                    this.f16441b = 0;
                    int length = 0;
                    while (true) {
                        String strA = null;
                        String strB = this.f16441b < 2 ? z.b() : null;
                        if (strB == null && this.f16441b != 1 && this.f16444f) {
                            this.f16441b = 2;
                            try {
                                strA = k.a();
                            } catch (Exception unused) {
                            }
                        } else {
                            this.f16441b = 1;
                            strA = strB;
                        }
                        if (strA == null) {
                            break;
                        }
                        if (!strA.contains("err!")) {
                            this.f16443e.add(strA);
                            length += strA.length();
                            if (length >= com.baidu.location.e.a.f16793h) {
                                break;
                            }
                        }
                    }
                }
                ArrayList<String> arrayList2 = this.f16443e;
                if (arrayList2 == null || arrayList2.size() < 1) {
                    ArrayList<String> arrayList3 = this.f16443e;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    this.f16440a = false;
                    return;
                }
                if (this.f16441b != 1) {
                    executorServiceC = x.a().c();
                    if (executorServiceC != null) {
                        strD2 = com.baidu.location.e.o.d();
                        a(executorServiceC, strD2);
                    } else {
                        strD = com.baidu.location.e.o.d();
                        e(strD);
                    }
                } else {
                    executorServiceC = x.a().c();
                    if (executorServiceC != null) {
                        strD2 = com.baidu.location.e.d.c;
                        a(executorServiceC, strD2);
                    } else {
                        strD = com.baidu.location.e.d.c;
                        e(strD);
                    }
                }
            } catch (Exception unused2) {
                ArrayList<String> arrayList4 = this.f16443e;
                if (arrayList4 != null) {
                    arrayList4.clear();
                }
            }
        }

        @Override // com.baidu.location.e.g
        public void b() {
            Map<String, Object> map;
            String str;
            if (this.f16441b != 1) {
                this.f16842h = com.baidu.location.e.o.d();
            }
            this.f16843i = 2;
            if (this.f16443e != null) {
                for (int i3 = 0; i3 < this.f16443e.size(); i3++) {
                    if (this.f16441b == 1) {
                        map = this.k;
                        str = "cldc[";
                    } else {
                        map = this.k;
                        str = "cltr[";
                    }
                    map.put(d1.m(i3, str, "]"), this.f16443e.get(i3));
                }
                this.k.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
                if (this.f16441b != 1) {
                    this.k.put("qt", "cltrg");
                }
            }
        }

        @Override // com.baidu.location.e.g
        public void a(boolean z10) {
            if (z10 && this.j != null) {
                ArrayList<String> arrayList = this.f16443e;
                if (arrayList != null) {
                    arrayList.clear();
                }
                try {
                    JSONObject jSONObject = new JSONObject(this.j);
                    if (jSONObject.has("ison") && jSONObject.getInt("ison") == 0) {
                        this.f16444f = false;
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            Map<String, Object> map = this.k;
            if (map != null) {
                map.clear();
            }
            this.f16440a = false;
        }
    }

    private z() {
        String strI;
        this.f16439z = null;
        this.f16437B = 0;
        this.f16439z = new a();
        this.f16437B = 0;
        if (Build.VERSION.SDK_INT <= 28 || (strI = com.baidu.location.e.o.i()) == null) {
            return;
        }
        f16420e = strI.concat("/yo2.dat");
        f16421f = strI.concat("/yoh2.dat");
        f16422g = strI.concat("/yom2.dat");
        f16423h = strI.concat("/yol2.dat");
        f16424i = strI.concat("/yor2.dat");
    }

    private static synchronized int a(List<String> list, int i3) {
        if (list != null && i3 <= 256) {
            if (i3 >= 0) {
                try {
                    if (j == null) {
                        File file = new File(f16420e);
                        j = file;
                        if (!file.exists()) {
                            j = null;
                            return -2;
                        }
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(j, "rw");
                    if (randomAccessFile.length() < 1) {
                        randomAccessFile.close();
                        return -3;
                    }
                    long j2 = i3;
                    randomAccessFile.seek(j2);
                    int i10 = randomAccessFile.readInt();
                    int i11 = randomAccessFile.readInt();
                    int i12 = randomAccessFile.readInt();
                    int i13 = randomAccessFile.readInt();
                    long j3 = randomAccessFile.readLong();
                    if (a(i10, i11, i12, i13, j3)) {
                        int i14 = 1;
                        if (i11 >= 1) {
                            byte[] bArr = new byte[f16427n];
                            int i15 = k;
                            while (i15 > 0 && i11 > 0) {
                                randomAccessFile.seek(((long) ((((i10 + i11) - i14) % i12) * i13)) + j3);
                                int i16 = randomAccessFile.readInt();
                                if (i16 > 0 && i16 < i13) {
                                    randomAccessFile.read(bArr, 0, i16);
                                    int i17 = i16 - 1;
                                    if (bArr[i17] == 0) {
                                        list.add(new String(bArr, 0, i17));
                                    }
                                }
                                i15--;
                                i11--;
                                i14 = 1;
                            }
                            randomAccessFile.seek(j2);
                            randomAccessFile.writeInt(i10);
                            randomAccessFile.writeInt(i11);
                            randomAccessFile.writeInt(i12);
                            randomAccessFile.writeInt(i13);
                            randomAccessFile.writeLong(j3);
                            randomAccessFile.close();
                            return k - i15;
                        }
                    }
                    randomAccessFile.close();
                    return -4;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return -5;
                }
            }
        }
        return -1;
    }

    public static String b() {
        return f();
    }

    public static void d() {
        f16425l = 0;
        a(1, false);
        a(2, false);
        a(3, false);
        f16425l = 8;
    }

    public static String e() {
        File file = new File(f16422g);
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(20L);
                int i3 = randomAccessFile.readInt();
                if (i3 > 128) {
                    String str = "&p1=" + i3;
                    randomAccessFile.seek(20L);
                    randomAccessFile.writeInt(0);
                    randomAccessFile.close();
                    return str;
                }
                randomAccessFile.close();
            } catch (Exception unused) {
            }
        }
        File file2 = new File(f16423h);
        if (file2.exists()) {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                randomAccessFile2.seek(20L);
                int i10 = randomAccessFile2.readInt();
                if (i10 > 256) {
                    String str2 = "&p2=" + i10;
                    randomAccessFile2.seek(20L);
                    randomAccessFile2.writeInt(0);
                    randomAccessFile2.close();
                    return str2;
                }
                randomAccessFile2.close();
            } catch (Exception unused2) {
            }
        }
        File file3 = new File(f16424i);
        if (file3.exists()) {
            try {
                RandomAccessFile randomAccessFile3 = new RandomAccessFile(file3, "rw");
                randomAccessFile3.seek(20L);
                int i11 = randomAccessFile3.readInt();
                if (i11 > 512) {
                    String str3 = "&p3=" + i11;
                    randomAccessFile3.seek(20L);
                    randomAccessFile3.writeInt(0);
                    randomAccessFile3.close();
                    return str3;
                }
                randomAccessFile3.close();
            } catch (Exception unused3) {
            }
        }
        return null;
    }

    private static String f() {
        String strA = null;
        for (int i3 = 1; i3 < 5; i3++) {
            strA = a(i3);
            if (strA != null) {
                return strA;
            }
        }
        a(f16419d, f16433t);
        try {
            if (f16419d.size() > 0) {
                String str = f16419d.get(0);
                try {
                    f16419d.remove(0);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                strA = str;
            }
        } catch (ArrayIndexOutOfBoundsException unused2) {
        }
        if (strA != null) {
            return strA;
        }
        a(f16419d, f16432s);
        try {
            if (f16419d.size() > 0) {
                String str2 = f16419d.get(0);
                try {
                    f16419d.remove(0);
                } catch (ArrayIndexOutOfBoundsException unused3) {
                }
                strA = str2;
            }
        } catch (ArrayIndexOutOfBoundsException unused4) {
        }
        if (strA != null) {
            return strA;
        }
        a(f16419d, f16434u);
        try {
            if (f16419d.size() <= 0) {
                return strA;
            }
            String str3 = f16419d.get(0);
            try {
                f16419d.remove(0);
            } catch (ArrayIndexOutOfBoundsException unused5) {
            }
            return str3;
        } catch (ArrayIndexOutOfBoundsException unused6) {
            return strA;
        }
    }

    public void c() {
        if (com.baidu.location.d.m.a().k() && !com.baidu.location.e.o.b()) {
            this.f16439z.a();
        }
    }

    public static synchronized z a() {
        try {
            if (f16416A == null) {
                f16416A = new z();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16416A;
    }

    private static void b(String str) {
        e(str);
    }

    private static void c(String str) {
        e(str);
    }

    private static void d(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return;
            }
            File file2 = new File(com.baidu.location.e.n.f16861a);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (!file.createNewFile()) {
                file = null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(32);
            randomAccessFile.writeInt(2048);
            randomAccessFile.writeInt(5120);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    private static synchronized void e(String str) {
        ArrayList<String> arrayList;
        try {
            if (str.contains("err!")) {
                return;
            }
            int i3 = com.baidu.location.e.o.f16903p;
            if (i3 == 1) {
                arrayList = f16418b;
            } else if (i3 == 2) {
                arrayList = c;
            } else if (i3 != 3) {
                return;
            } else {
                arrayList = f16419d;
            }
            if (arrayList == null) {
                return;
            }
            if (arrayList.size() <= f16426m) {
                arrayList.add(str);
            }
            if (arrayList.size() >= f16426m) {
                a(i3, false);
            }
            while (arrayList.size() > f16426m) {
                arrayList.remove(0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static String a(int i3) {
        String str;
        ArrayList<String> arrayList;
        String str2 = null;
        if (i3 == 1) {
            str = f16421f;
            arrayList = f16418b;
        } else if (i3 == 2) {
            str = f16422g;
            arrayList = c;
        } else {
            if (i3 == 3) {
                str = f16423h;
            } else {
                if (i3 != 4) {
                    return null;
                }
                str = f16424i;
            }
            arrayList = f16419d;
        }
        if (arrayList == null) {
            return null;
        }
        if (arrayList.size() < 1) {
            a(str, arrayList);
        }
        synchronized (z.class) {
            int size = arrayList.size();
            if (size > 0) {
                int i10 = size - 1;
                try {
                    String str3 = arrayList.get(i10);
                    try {
                        arrayList.remove(i10);
                    } catch (Exception unused) {
                    }
                    str2 = str3;
                } catch (Exception unused2) {
                }
            }
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0035  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0063 A[Catch: Exception -> 0x00e8, TryCatch #0 {Exception -> 0x00e8, blocks: (B:27:0x0038, B:28:0x005c, B:31:0x0063, B:33:0x0067, B:40:0x00cb, B:35:0x0098, B:42:0x00cf, B:45:0x00e4), top: B:48:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 A[Catch: Exception -> 0x00e8, TryCatch #0 {Exception -> 0x00e8, blocks: (B:27:0x0038, B:28:0x005c, B:31:0x0063, B:33:0x0067, B:40:0x00cb, B:35:0x0098, B:42:0x00cf, B:45:0x00e4), top: B:48:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0098 A[Catch: Exception -> 0x00e8, TryCatch #0 {Exception -> 0x00e8, blocks: (B:27:0x0038, B:28:0x005c, B:31:0x0063, B:33:0x0067, B:40:0x00cb, B:35:0x0098, B:42:0x00cf, B:45:0x00e4), top: B:48:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cf A[EDGE_INSN: B:51:0x00cf->B:42:0x00cf BREAK  A[LOOP:0: B:28:0x005c->B:40:0x00cb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x0067, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x0098, please report this as an issue */
    private static void a(int i3, boolean z10) {
        String str;
        ArrayList<String> arrayList;
        File file;
        RandomAccessFile randomAccessFile;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int size;
        int i15;
        int i16;
        try {
            if (i3 != 1) {
                if (i3 == 2) {
                    str = f16422g;
                    if (z10) {
                    }
                    file = new File(str);
                    if (!file.exists()) {
                        d(str);
                    }
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.seek(4L);
                    i10 = randomAccessFile.readInt();
                    i11 = randomAccessFile.readInt();
                    i12 = randomAccessFile.readInt();
                    i13 = randomAccessFile.readInt();
                    i14 = randomAccessFile.readInt();
                    size = arrayList.size();
                    while (true) {
                        i15 = 0;
                        if (size <= f16425l) {
                            break;
                        }
                        if (z10) {
                            i14++;
                        }
                        if (i12 >= i10) {
                            if (!z10) {
                                i15 = 1;
                                break;
                            }
                            randomAccessFile.seek((i13 * i11) + 128);
                            byte[] bytes = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes.length);
                            randomAccessFile.write(bytes, 0, bytes.length);
                            arrayList.remove(0);
                            i16 = i13 + 1;
                            if (i16 <= i12) {
                                i15 = i16;
                            }
                            i13 = i15;
                        } else {
                            randomAccessFile.seek((i11 * i12) + 128);
                            byte[] bytes2 = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes2.length);
                            randomAccessFile.write(bytes2, 0, bytes2.length);
                            arrayList.remove(0);
                            i12++;
                        }
                        size--;
                    }
                    randomAccessFile.seek(12L);
                    randomAccessFile.writeInt(i12);
                    randomAccessFile.writeInt(i13);
                    randomAccessFile.writeInt(i14);
                    randomAccessFile.close();
                    if (i15 != 0 || i3 >= 4) {
                        return;
                    }
                    a(i3 + 1, true);
                    return;
                }
                if (i3 == 3) {
                    str = f16423h;
                    if (z10) {
                    }
                    file = new File(str);
                    if (!file.exists()) {
                        d(str);
                    }
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.seek(4L);
                    i10 = randomAccessFile.readInt();
                    i11 = randomAccessFile.readInt();
                    i12 = randomAccessFile.readInt();
                    i13 = randomAccessFile.readInt();
                    i14 = randomAccessFile.readInt();
                    size = arrayList.size();
                    while (true) {
                        i15 = 0;
                        if (size <= f16425l) {
                            break;
                            break;
                        }
                        if (z10) {
                            i14++;
                        }
                        if (i12 >= i10) {
                            if (!z10) {
                                i15 = 1;
                                break;
                            }
                            randomAccessFile.seek((i13 * i11) + 128);
                            byte[] bytes3 = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes3.length);
                            randomAccessFile.write(bytes3, 0, bytes3.length);
                            arrayList.remove(0);
                            i16 = i13 + 1;
                            if (i16 <= i12) {
                                i15 = i16;
                            }
                            i13 = i15;
                        } else {
                            randomAccessFile.seek((i11 * i12) + 128);
                            byte[] bytes4 = (arrayList.get(0) + (char) 0).getBytes();
                            randomAccessFile.writeInt(bytes4.length);
                            randomAccessFile.write(bytes4, 0, bytes4.length);
                            arrayList.remove(0);
                            i12++;
                        }
                        size--;
                    }
                    randomAccessFile.seek(12L);
                    randomAccessFile.writeInt(i12);
                    randomAccessFile.writeInt(i13);
                    randomAccessFile.writeInt(i14);
                    randomAccessFile.close();
                    if (i15 != 0) {
                        return;
                    } else {
                        return;
                    }
                }
                if (i3 != 4) {
                    return;
                }
                str = f16424i;
                if (!z10) {
                    return;
                }
                arrayList = f16419d;
                file = new File(str);
                if (!file.exists()) {
                    d(str);
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(4L);
                i10 = randomAccessFile.readInt();
                i11 = randomAccessFile.readInt();
                i12 = randomAccessFile.readInt();
                i13 = randomAccessFile.readInt();
                i14 = randomAccessFile.readInt();
                size = arrayList.size();
                while (true) {
                    i15 = 0;
                    if (size <= f16425l) {
                        break;
                        break;
                    }
                    if (z10) {
                        i14++;
                    }
                    if (i12 >= i10) {
                        if (!z10) {
                            i15 = 1;
                            break;
                        }
                        randomAccessFile.seek((i13 * i11) + 128);
                        byte[] bytes5 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes5.length);
                        randomAccessFile.write(bytes5, 0, bytes5.length);
                        arrayList.remove(0);
                        i16 = i13 + 1;
                        if (i16 <= i12) {
                            i15 = i16;
                        }
                        i13 = i15;
                    } else {
                        randomAccessFile.seek((i11 * i12) + 128);
                        byte[] bytes6 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes6.length);
                        randomAccessFile.write(bytes6, 0, bytes6.length);
                        arrayList.remove(0);
                        i12++;
                    }
                    size--;
                }
                randomAccessFile.seek(12L);
                randomAccessFile.writeInt(i12);
                randomAccessFile.writeInt(i13);
                randomAccessFile.writeInt(i14);
                randomAccessFile.close();
                if (i15 != 0) {
                    return;
                } else {
                    return;
                }
                arrayList = c;
                file = new File(str);
                if (!file.exists()) {
                    d(str);
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(4L);
                i10 = randomAccessFile.readInt();
                i11 = randomAccessFile.readInt();
                i12 = randomAccessFile.readInt();
                i13 = randomAccessFile.readInt();
                i14 = randomAccessFile.readInt();
                size = arrayList.size();
                while (true) {
                    i15 = 0;
                    if (size <= f16425l) {
                        break;
                        break;
                    }
                    if (z10) {
                        i14++;
                    }
                    if (i12 >= i10) {
                        if (!z10) {
                            i15 = 1;
                            break;
                        }
                        randomAccessFile.seek((i13 * i11) + 128);
                        byte[] bytes7 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes7.length);
                        randomAccessFile.write(bytes7, 0, bytes7.length);
                        arrayList.remove(0);
                        i16 = i13 + 1;
                        if (i16 <= i12) {
                            i15 = i16;
                        }
                        i13 = i15;
                    } else {
                        randomAccessFile.seek((i11 * i12) + 128);
                        byte[] bytes8 = (arrayList.get(0) + (char) 0).getBytes();
                        randomAccessFile.writeInt(bytes8.length);
                        randomAccessFile.write(bytes8, 0, bytes8.length);
                        arrayList.remove(0);
                        i12++;
                    }
                    size--;
                }
                randomAccessFile.seek(12L);
                randomAccessFile.writeInt(i12);
                randomAccessFile.writeInt(i13);
                randomAccessFile.writeInt(i14);
                randomAccessFile.close();
                if (i15 != 0) {
                    return;
                } else {
                    return;
                }
            }
            str = f16421f;
            if (z10) {
                return;
            }
            randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(4L);
            i10 = randomAccessFile.readInt();
            i11 = randomAccessFile.readInt();
            i12 = randomAccessFile.readInt();
            i13 = randomAccessFile.readInt();
            i14 = randomAccessFile.readInt();
            size = arrayList.size();
            while (true) {
                i15 = 0;
                if (size <= f16425l) {
                    break;
                    break;
                }
                if (z10) {
                    i14++;
                }
                if (i12 >= i10) {
                    if (!z10) {
                        i15 = 1;
                        break;
                    }
                    randomAccessFile.seek((i13 * i11) + 128);
                    byte[] bytes9 = (arrayList.get(0) + (char) 0).getBytes();
                    randomAccessFile.writeInt(bytes9.length);
                    randomAccessFile.write(bytes9, 0, bytes9.length);
                    arrayList.remove(0);
                    i16 = i13 + 1;
                    if (i16 <= i12) {
                        i15 = i16;
                    }
                    i13 = i15;
                } else {
                    randomAccessFile.seek((i11 * i12) + 128);
                    byte[] bytes10 = (arrayList.get(0) + (char) 0).getBytes();
                    randomAccessFile.writeInt(bytes10.length);
                    randomAccessFile.write(bytes10, 0, bytes10.length);
                    arrayList.remove(0);
                    i12++;
                }
                size--;
            }
            randomAccessFile.seek(12L);
            randomAccessFile.writeInt(i12);
            randomAccessFile.writeInt(i13);
            randomAccessFile.writeInt(i14);
            randomAccessFile.close();
            if (i15 != 0) {
                return;
            } else {
                return;
            }
        } catch (Exception unused) {
            return;
        }
        arrayList = f16418b;
        file = new File(str);
        if (!file.exists()) {
            d(str);
        }
    }

    public static void a(com.baidu.location.d.a aVar, com.baidu.location.d.l lVar, Location location, String str, String str2) {
        com.baidu.location.c.h hVarA;
        com.baidu.location.c.h.b bVar;
        com.baidu.location.c.h.a aVar2;
        BDLocation bDLocation;
        String string;
        String strEncode;
        String strEncode2;
        String strEncode3;
        if (com.baidu.location.developerextra.d.a().f16761a) {
            int i3 = 0;
            if ((com.baidu.location.e.o.f16908u == 3 && !a(location, lVar) && !a(location, false)) || aVar == null || aVar.c()) {
                return;
            }
            if (com.baidu.location.e.o.a(com.baidu.location.f.getServiceContext())) {
                hVarA = com.baidu.location.c.h.a();
                bVar = com.baidu.location.c.h.b.IS_MIX_MODE;
                aVar2 = com.baidu.location.c.h.a.NO_NEED_TO_LOG;
                bDLocation = null;
            } else {
                hVarA = com.baidu.location.c.h.a();
                bVar = com.baidu.location.c.h.b.IS_NOT_MIX_MODE;
                aVar2 = com.baidu.location.c.h.a.NO_NEED_TO_LOG;
                bDLocation = null;
            }
            BDLocation bDLocationA = hVarA.a(aVar, lVar, bDLocation, bVar, aVar2);
            if (bDLocationA != null && bDLocationA.getLocType() != 67) {
                String networkLocationType = bDLocationA.getNetworkLocationType() != null ? bDLocationA.getNetworkLocationType() : null;
                if (networkLocationType != null && networkLocationType.equals("cl")) {
                    i3 = 1;
                } else if (networkLocationType != null && networkLocationType.equals("wf")) {
                    i3 = 2;
                }
                StringBuilder sbW = androidx.compose.foundation.text.o.w(str);
                sbW.append(String.format(Locale.CHINA, "&ofl=%s|%d|%f|%f|%d", "1", Integer.valueOf(i3), Double.valueOf(bDLocationA.getLongitude()), Double.valueOf(bDLocationA.getLatitude()), Integer.valueOf((int) bDLocationA.getRadius())));
                string = sbW.toString();
            } else {
                StringBuilder sbW2 = androidx.compose.foundation.text.o.w(str);
                Locale locale = Locale.CHINA;
                sbW2.append("&ofl=1|0");
                string = sbW2.toString();
            }
            if (aVar.a()) {
                com.baidu.location.d.l lVar2 = !a(location, lVar) ? null : lVar;
                String strP = d1.p(com.baidu.location.e.o.a(aVar, lVar2, location, string, 1), str2, new StringBuilder());
                if (strP != null) {
                    if (Build.VERSION.SDK_INT > 28) {
                        strEncode3 = Jni.encodeTp4(strP);
                    } else {
                        String strEncodeTp4 = Jni.encodeTp4(strP);
                        strEncode3 = (strEncodeTp4 == null || strEncodeTp4.length() >= 1000) ? Jni.encode(strP) : strEncodeTp4;
                    }
                    a(strEncode3);
                    w = location;
                    f16435v = location;
                    if (lVar2 != null) {
                        f16436y = lVar2;
                        return;
                    }
                    return;
                }
                return;
            }
            if (lVar != 0 && lVar.m() && a(location, lVar)) {
                if (!a(location) && !com.baidu.location.d.b.a().d()) {
                    string = D0.c.k("&cfr=1", string);
                } else if (!a(location) && com.baidu.location.d.b.a().d()) {
                    string = D0.c.k("&cfr=3", string);
                } else if (com.baidu.location.d.b.a().d()) {
                    string = D0.c.k("&cfr=2", string);
                }
                String strP2 = d1.p(com.baidu.location.e.o.a(aVar, lVar, location, string, 2), str2, new StringBuilder());
                if (strP2 != null) {
                    if (Build.VERSION.SDK_INT > 28) {
                        strEncode2 = Jni.encodeTp4(strP2);
                    } else {
                        String strEncodeTp5 = Jni.encodeTp4(strP2);
                        strEncode2 = (strEncodeTp5 == null || strEncodeTp5.length() >= 1000) ? Jni.encode(strP2) : strEncodeTp5;
                    }
                    b(strEncode2);
                    x = location;
                    f16435v = location;
                    f16436y = lVar;
                    return;
                }
                return;
            }
            if (!a(location) && !com.baidu.location.d.b.a().d()) {
                string = D0.c.k("&cfr=1", string);
            } else if (!a(location) && com.baidu.location.d.b.a().d()) {
                string = D0.c.k("&cfr=3", string);
            } else if (com.baidu.location.d.b.a().d()) {
                string = D0.c.k("&cfr=2", string);
            }
            com.baidu.location.d.l lVar3 = !a(location, lVar) ? null : lVar;
            String strP3 = d1.p(com.baidu.location.e.o.a(aVar, lVar3, location, string, 3), str2, new StringBuilder());
            if (strP3 != null) {
                if (Build.VERSION.SDK_INT > 28) {
                    strEncode = Jni.encodeTp4(strP3);
                } else {
                    String strEncodeTp6 = Jni.encodeTp4(strP3);
                    strEncode = (strEncodeTp6 == null || strEncodeTp6.length() >= 1000) ? Jni.encode(strP3) : strEncodeTp6;
                }
                c(strEncode);
                f16435v = location;
                if (lVar3 != null) {
                    f16436y = lVar3;
                }
            }
        }
    }

    private static void a(String str) {
        e(str);
    }

    private static boolean a(int i3, int i10, int i11, int i12, long j2) {
        return i3 >= 0 && i3 < i11 && i10 >= 0 && i10 <= i11 && i11 >= 0 && i11 <= 1024 && i12 >= 128 && i12 <= 1024;
    }

    private static boolean a(Location location) {
        if (location == null) {
            return false;
        }
        Location location2 = w;
        if (location2 == null || f16435v == null) {
            w = location;
            return true;
        }
        double dDistanceTo = location.distanceTo(location2);
        return ((double) location.distanceTo(f16435v)) > ((((double) com.baidu.location.e.o.f16882T) * dDistanceTo) + ((((double) com.baidu.location.e.o.f16881S) * dDistanceTo) * dDistanceTo)) + ((double) com.baidu.location.e.o.f16883U);
    }

    private static boolean a(Location location, com.baidu.location.d.l lVar) {
        List<ScanResult> list;
        boolean z10 = false;
        if (location != null && lVar != null && (list = lVar.f16709a) != null && !list.isEmpty()) {
            if (lVar.b(f16436y)) {
                return false;
            }
            z10 = true;
            if (x == null) {
                x = location;
            }
        }
        return z10;
    }

    public static boolean a(Location location, boolean z10) {
        return com.baidu.location.d.g.a(f16435v, location, z10);
    }

    private static boolean a(String str, List<String> list) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(8L);
            int i3 = randomAccessFile.readInt();
            int i10 = randomAccessFile.readInt();
            int i11 = randomAccessFile.readInt();
            byte[] bArr = new byte[f16427n];
            int i12 = f16425l + 1;
            boolean z10 = false;
            while (i12 > 0 && i10 > 0) {
                if (i10 < i11) {
                    i11 = 0;
                }
                try {
                    randomAccessFile.seek(AbstractC1141j.a(i10, 1, i3, 128));
                    int i13 = randomAccessFile.readInt();
                    if (i13 > 0 && i13 < i3) {
                        randomAccessFile.read(bArr, 0, i13);
                        int i14 = i13 - 1;
                        if (bArr[i14] == 0) {
                            list.add(0, new String(bArr, 0, i14));
                            z10 = true;
                        }
                    }
                    i12--;
                    i10--;
                } catch (Exception unused) {
                    return z10;
                }
            }
            randomAccessFile.seek(12L);
            randomAccessFile.writeInt(i10);
            randomAccessFile.writeInt(i11);
            randomAccessFile.close();
            return z10;
        } catch (Exception unused2) {
            return false;
        }
    }
}
