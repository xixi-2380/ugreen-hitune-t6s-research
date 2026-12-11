package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f20445d;

    public z(Context context, String str, boolean z10) {
        super(new File(androidx.compose.foundation.text.o.u(new StringBuilder(), context.getApplicationInfo().dataDir, "/", str)), z10 ? 1 : 0);
        this.f20445d = context;
    }

    public static void i(File file, byte b10, boolean z10) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(0L);
                randomAccessFile.write(b10);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                if (z10) {
                    randomAccessFile.getFD().sync();
                }
                randomAccessFile.close();
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (SyncFailedException e10) {
            Log.w("fb-UnpackingSoSource", "state file sync failed", e10);
        }
    }

    @Override // com.facebook.soloader.u
    public void d(int i3) {
        File file = this.f20423a;
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new IOException("cannot mkdir: " + file);
        }
        if (!file.canWrite() && !file.setWritable(true)) {
            throw new IOException("error adding " + file.getCanonicalPath() + " write permission");
        }
        q qVar = null;
        try {
            try {
                q qVarD = v.d(file, new File(file, "dso_lock"));
                try {
                    r.h("fb-UnpackingSoSource", "locked dso store " + file);
                    if (!file.canWrite() && !file.setWritable(true)) {
                        throw new IOException("error adding " + file.getCanonicalPath() + " write permission");
                    }
                    if (!h(qVarD, i3)) {
                        String str = "dso store is up-to-date: " + file;
                        if (r.f(4, "fb-UnpackingSoSource")) {
                            Log.i("fb-UnpackingSoSource", str);
                        }
                        qVar = qVarD;
                    }
                    if (qVar != null) {
                        r.h("fb-UnpackingSoSource", "releasing dso store lock for " + file);
                        qVar.close();
                    } else {
                        r.h("fb-UnpackingSoSource", "not releasing dso store lock for " + file + " (syncer thread started)");
                    }
                    if (!file.canWrite() || file.setWritable(false)) {
                        return;
                    }
                    throw new IOException("error removing " + file.getCanonicalPath() + " write permission");
                } catch (Throwable th) {
                    th = th;
                    qVar = qVarD;
                    if (qVar != null) {
                        r.h("fb-UnpackingSoSource", "releasing dso store lock for " + file);
                        qVar.close();
                    } else {
                        r.h("fb-UnpackingSoSource", "not releasing dso store lock for " + file + " (syncer thread started)");
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (!file.canWrite() || file.setWritable(false)) {
                throw th3;
            }
            throw new IOException("error removing " + file.getCanonicalPath() + " write permission");
        }
    }

    public byte[] e() {
        Parcel parcelObtain = Parcel.obtain();
        y yVarG = g();
        try {
            x[] xVarArrC = yVarG.c();
            parcelObtain.writeInt(xVarArrC.length);
            for (x xVar : xVarArrC) {
                parcelObtain.writeString(xVar.f20443a);
                parcelObtain.writeString(xVar.f20444b);
            }
            yVarG.close();
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th) {
            try {
                yVarG.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public x[] f() {
        y yVarG = g();
        try {
            x[] xVarArrC = yVarG.c();
            yVarG.close();
            return xVarArrC;
        } catch (Throwable th) {
            try {
                yVarG.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public abstract y g();

    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f A[Catch: all -> 0x0094, IOException -> 0x0097, TRY_LEAVE, TryCatch #1 {IOException -> 0x0097, blocks: (B:34:0x0079, B:36:0x007f), top: B:90:0x0079, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:90:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x007f, please report this as an issue */
    public final boolean h(q qVar, int i3) throws IOException {
        byte b10;
        boolean z10;
        RandomAccessFile randomAccessFile;
        File file = this.f20423a;
        File file2 = new File(file, "dso_state");
        byte[] bArrE = e();
        if ((i3 & 2) != 0) {
            b10 = 0;
        } else {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(new File(file, "dso_deps"), "rw");
                try {
                    if (randomAccessFile2.length() != 0) {
                        int length = (int) randomAccessFile2.length();
                        byte[] bArr = new byte[length];
                        if (randomAccessFile2.read(bArr) != length) {
                            r.h("fb-UnpackingSoSource", "short read of so store deps file: marking unclean");
                        } else {
                            z10 = !Arrays.equals(bArr, bArrE);
                            randomAccessFile2.close();
                        }
                        if (z10) {
                            b10 = 0;
                        } else {
                            randomAccessFile = new RandomAccessFile(file2, "rw");
                            try {
                                if (randomAccessFile.length() == 1) {
                                    try {
                                        b10 = randomAccessFile.readByte();
                                        if (b10 == 1) {
                                            r.h("fb-UnpackingSoSource", "dso store " + file + " regeneration not needed: state file clean");
                                        } else {
                                            b10 = 0;
                                        }
                                    } catch (IOException e10) {
                                        r.h("fb-UnpackingSoSource", "dso store " + file + " regeneration interrupted: " + e10.getMessage());
                                    }
                                } else {
                                    b10 = 0;
                                }
                                randomAccessFile.close();
                            } catch (Throwable th) {
                                try {
                                    randomAccessFile.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        }
                    }
                    randomAccessFile2.close();
                    z10 = true;
                    if (z10) {
                        randomAccessFile = new RandomAccessFile(file2, "rw");
                        if (randomAccessFile.length() == 1) {
                            b10 = randomAccessFile.readByte();
                            if (b10 == 1) {
                                r.h("fb-UnpackingSoSource", "dso store " + file + " regeneration not needed: state file clean");
                            } else {
                                b10 = 0;
                            }
                        } else {
                            b10 = 0;
                        }
                        randomAccessFile.close();
                    } else {
                        b10 = 0;
                    }
                } catch (Throwable th3) {
                    try {
                        randomAccessFile2.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            } catch (IOException e11) {
                Log.w("fb-UnpackingSoSource", "failed to compare whether deps changed", e11);
            }
        }
        if (b10 == 1) {
            return false;
        }
        boolean z11 = (i3 & 4) == 0;
        r.h("fb-UnpackingSoSource", "so store dirty: regenerating");
        i(file2, (byte) 0, z11);
        File[] fileArrListFiles = file.listFiles(new T5.k(1));
        if (fileArrListFiles == null) {
            throw new IOException("unable to list directory " + file);
        }
        for (File file3 : fileArrListFiles) {
            r.h("fb-UnpackingSoSource", "Deleting " + file3);
            v.b(file3);
        }
        y yVarG = g();
        try {
            yVarG.d(file);
            yVarG.close();
            RandomAccessFile randomAccessFile3 = new RandomAccessFile(new File(file, "dso_deps"), "rw");
            try {
                randomAccessFile3.write(bArrE);
                randomAccessFile3.setLength(randomAccessFile3.getFilePointer());
                randomAccessFile3.close();
                com.ReactNativeBlobUtil.l lVar = new com.ReactNativeBlobUtil.l(this, z11, file2, qVar);
                if ((i3 & 1) != 0) {
                    new Thread(lVar, "SoSync:" + file.getName()).start();
                } else {
                    lVar.run();
                }
                return true;
            } catch (Throwable th5) {
                try {
                    randomAccessFile3.close();
                    throw th5;
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                    throw th5;
                }
            }
        } catch (Throwable th7) {
            try {
                yVarG.close();
                throw th7;
            } catch (Throwable th8) {
                th7.addSuppressed(th8);
                throw th7;
            }
        }
    }
}
