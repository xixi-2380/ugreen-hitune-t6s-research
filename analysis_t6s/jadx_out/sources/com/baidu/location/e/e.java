package com.baidu.location.e;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class e {
    static e c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f16823a = "firll.dat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f16824b = 3164;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f16825d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f16826e = 20;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f16827f = 40;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f16828g = 60;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f16829h = 80;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f16830i = 100;

    private long a(int i3) throws Throwable {
        String strG = o.g();
        if (strG == null) {
            return -1L;
        }
        StringBuilder sbW = androidx.compose.foundation.text.o.w(strG);
        sbW.append(File.separator);
        sbW.append(this.f16823a);
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(sbW.toString(), "rw");
                try {
                    randomAccessFile2.seek(i3);
                    int i10 = randomAccessFile2.readInt();
                    long j = randomAccessFile2.readLong();
                    if (i10 == randomAccessFile2.readInt()) {
                        try {
                            randomAccessFile2.close();
                        } catch (IOException unused) {
                        }
                        return j;
                    }
                    randomAccessFile2.close();
                    return -1L;
                } catch (Exception unused2) {
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    return -1L;
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused4) {
            }
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public long b() {
        return a(this.f16826e);
    }

    public long c() {
        return a(this.f16828g);
    }

    public void b(long j) {
        a(this.f16828g, j);
    }

    public static e a() {
        if (c == null) {
            c = new e();
        }
        return c;
    }

    private void a(int i3, long j) {
        String strG = o.g();
        if (strG == null) {
            return;
        }
        StringBuilder sbW = androidx.compose.foundation.text.o.w(strG);
        sbW.append(File.separator);
        sbW.append(this.f16823a);
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(sbW.toString(), "rw");
            randomAccessFile.seek(i3);
            randomAccessFile.writeInt(this.f16824b);
            randomAccessFile.writeLong(j);
            randomAccessFile.writeInt(this.f16824b);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    public void a(long j) {
        a(this.f16826e, j);
    }
}
