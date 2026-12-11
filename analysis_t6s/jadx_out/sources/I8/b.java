package I8;

import Q8.l;
import android.graphics.Bitmap;
import com.topstep.fitcloud.sdk.v2.utils.dial.DialDrawer$Position;
import com.topstep.fitcloud.sdk.v2.utils.dial.DialWriter$WriterException;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import org.bouncycastle.pqc.crypto.xmss.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2725b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Serializable f2726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Serializable f2729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2730h;

    public b(p pVar) {
        this.f2724a = 0;
        this.f2725b = -1;
        this.f2726d = null;
        this.f2727e = null;
        this.f2728f = null;
        this.f2729g = null;
        this.f2730h = null;
        this.c = pVar;
    }

    public static int a(int i3, int i10, int i11, byte[] bArr) {
        for (int i12 = 0; i12 < i11; i12++) {
            i3 = l.f4314a[(i3 ^ bArr[i10 + i12]) & 255] ^ (i3 >> 8);
        }
        return i3;
    }

    public static void b(File file, File file2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i3 = fileInputStream.read(bArr);
                    if (i3 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        fileInputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i3);
                    try {
                        throw th;
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th5) {
                        th3.addSuppressed(th5);
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            throw th6;
        }
    }

    public static void c(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length();
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#DialWriter");
        bVar.l("check_crc16 fileSize:%d", Long.valueOf(length));
        int i3 = (int) (length - 512);
        byte[] bArr = new byte[i3];
        randomAccessFile.seek(512L);
        randomAccessFile.readFully(bArr, 0, i3);
        for (int i10 = 372; i10 < 404; i10++) {
            bArr[i10] = -1;
        }
        int i11 = (int) (length - 1520);
        int iA = a(a(0, 12, 740, bArr), 1008, i11, bArr);
        if (iA == 0) {
            bArr[372] = 0;
            iA = a(a(0, 12, 740, bArr), 1008, i11, bArr);
        }
        randomAccessFile.seek(518L);
        randomAccessFile.write(new byte[]{(byte) (iA & 255), (byte) ((iA >> 8) & 255)});
    }

    public static long e(int i3, byte[] bArr) {
        return ((((long) bArr[i3 + 3]) & 255) << 24) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16);
    }

    public static int f(int i3, byte[] bArr) {
        return ((bArr[i3 + 1] & 255) << 8) | (bArr[i3] & 255);
    }

    public File d() {
        File file = (File) this.c;
        if (((File) this.f2726d) != null) {
            try {
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("Fc#DialWriter");
                bVar.e("copy bin file from %s to %s", file.getAbsoluteFile(), ((File) this.f2726d).getAbsolutePath());
                b(file, (File) this.f2726d);
                file = (File) this.f2726d;
            } catch (IOException e10) {
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o("Fc#DialWriter");
                bVar2.n(e10, "Copy bin failed", new Object[0]);
                throw new DialWriter$WriterException(0, e10);
            } catch (Exception e11) {
                Ne.b bVar3 = Ne.d.f3853a;
                bVar3.o("Fc#DialWriter");
                bVar3.n(e11, "Copy bin failed", new Object[0]);
                throw new DialWriter$WriterException(-1, e11);
            }
        }
        Ne.b bVar4 = Ne.d.f3853a;
        bVar4.o("Fc#DialWriter");
        bVar4.e("start modify bin file:%s", file.getAbsolutePath());
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                if (((f) this.f2730h) == null) {
                    this.f2730h = new f();
                }
                f fVar = (f) this.f2730h;
                Bitmap bitmap = (Bitmap) this.f2727e;
                Bitmap bitmap2 = (Bitmap) this.f2728f;
                DialDrawer$Position dialDrawer$Position = (DialDrawer$Position) this.f2729g;
                int i3 = this.f2724a;
                int i10 = this.f2725b;
                fVar.getClass();
                f.a(randomAccessFile, bitmap, bitmap2, dialDrawer$Position, i3, i10);
                randomAccessFile.close();
                return file;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        randomAccessFile.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
        } catch (DialWriter$WriterException e12) {
            throw e12;
        } catch (EOFException e13) {
            e = e13;
            Ne.b bVar5 = Ne.d.f3853a;
            bVar5.o("Fc#DialWriter");
            bVar5.n(e, "Modify bin failed", new Object[0]);
            throw new DialWriter$WriterException(1, e);
        } catch (IOException e14) {
            Ne.b bVar6 = Ne.d.f3853a;
            bVar6.o("Fc#DialWriter");
            bVar6.n(e14, "Modify bin failed", new Object[0]);
            throw new DialWriter$WriterException(0, e14);
        } catch (ArrayIndexOutOfBoundsException e15) {
            e = e15;
            Ne.b bVar7 = Ne.d.f3853a;
            bVar7.o("Fc#DialWriter");
            bVar7.n(e, "Modify bin failed", new Object[0]);
            throw new DialWriter$WriterException(1, e);
        } catch (Exception e16) {
            Ne.b bVar8 = Ne.d.f3853a;
            bVar8.o("Fc#DialWriter");
            bVar8.n(e16, "Modify bin failed", new Object[0]);
            throw new DialWriter$WriterException(-1, e16);
        }
    }

    public b(File file, Bitmap bitmap, Bitmap bitmap2, DialDrawer$Position dialDrawer$Position) {
        this.f2724a = -1;
        this.f2725b = 0;
        this.f2730h = null;
        this.c = file;
        this.f2727e = bitmap;
        this.f2728f = bitmap2;
        this.f2729g = dialDrawer$Position;
    }

    public b(File file, Bitmap bitmap, Bitmap bitmap2, DialDrawer$Position dialDrawer$Position, int i3) {
        this.f2724a = -1;
        this.f2730h = null;
        this.c = file;
        this.f2727e = bitmap;
        this.f2728f = bitmap2;
        this.f2729g = dialDrawer$Position;
        this.f2725b = 1;
    }
}
