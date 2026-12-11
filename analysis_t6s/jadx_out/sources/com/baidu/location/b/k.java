package com.baidu.location.b;

import com.google.android.exoplayer2.AbstractC1141j;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static k f16266a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f16267b = "Temp_in.dat";
    private static File c = new File(com.baidu.location.e.n.f16861a, f16267b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static StringBuffer f16268d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f16269e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f16270f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f16271g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f16272h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static long f16273i = 0;
    private static long j = 0;
    private static double k = 0.0d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static double f16274l = 0.0d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f16275m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f16276n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f16277o = 0;

    public static String a() {
        int i3;
        File file = c;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(c, "rw");
            randomAccessFile.seek(0L);
            int i10 = randomAccessFile.readInt();
            int i11 = randomAccessFile.readInt();
            int i12 = randomAccessFile.readInt();
            if (!a(i10, i11, i12)) {
                randomAccessFile.close();
                c();
                return null;
            }
            if (i11 != 0 && i11 != i12) {
                int i13 = 1;
                long jA = AbstractC1141j.a(i11, 1, 1024, 12);
                randomAccessFile.seek(jA);
                int i14 = randomAccessFile.readInt();
                byte[] bArr = new byte[i14];
                randomAccessFile.seek(jA + 4);
                for (int i15 = 0; i15 < i14; i15++) {
                    bArr[i15] = randomAccessFile.readByte();
                }
                String str = new String(bArr);
                int i16 = com.baidu.location.e.o.f16891ae;
                if (i10 < i16) {
                    i3 = i11 + 1;
                } else {
                    if (i11 != i16) {
                        i13 = 1 + i11;
                    }
                    i3 = i13;
                }
                randomAccessFile.seek(4L);
                randomAccessFile.writeInt(i3);
                randomAccessFile.close();
                return str;
            }
            randomAccessFile.close();
            return null;
        } catch (IOException unused) {
        }
    }

    private static void b() {
        f16269e = true;
        f16268d = null;
        f16270f = 0;
        f16271g = 0;
        f16272h = 0L;
        f16273i = 0L;
        j = 0L;
        k = 0.0d;
        f16274l = 0.0d;
        f16275m = 0;
        f16276n = 0;
        f16277o = 0;
    }

    private static boolean c() {
        if (c.exists()) {
            c.delete();
        }
        if (!c.getParentFile().exists()) {
            c.getParentFile().mkdirs();
        }
        try {
            c.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(c, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(0);
            randomAccessFile.writeInt(1);
            randomAccessFile.close();
            b();
            return c.exists();
        } catch (IOException unused) {
            return false;
        }
    }

    private static boolean a(int i3, int i10, int i11) {
        int i12;
        int i13;
        return i3 >= 0 && i3 <= (i12 = com.baidu.location.e.o.f16891ae) && i10 >= 0 && i10 <= (i13 = i3 + 1) && i11 >= 1 && i11 <= i13 && i11 <= i12;
    }
}
