package kotlin.io;

import Q3.l;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import kotlin.collections.p;
import kotlin.text.q;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j extends p000a.a {
    public static void F0(File file, File file2) throws IOException {
        if (!file.exists()) {
            throw new NoSuchFileException(file, null, "The source file doesn't exist.", 2, null);
        }
        if (file2.exists() && !file2.delete()) {
            throw new FileAlreadyExistsException(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new FileSystemException(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                l.o(fileInputStream, fileOutputStream);
                fileOutputStream.close();
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                R5.a.k(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static boolean G0(File file) {
        FileWalkDirection direction = FileWalkDirection.BOTTOM_UP;
        kotlin.jvm.internal.h.g(direction, "direction");
        g gVar = new g(new i(file, direction));
        while (true) {
            boolean z10 = true;
            while (gVar.hasNext()) {
                File file2 = (File) gVar.next();
                if (file2.delete() || !file2.exists()) {
                    if (z10) {
                    }
                }
                z10 = false;
            }
            return z10;
        }
    }

    public static String H0(File file) {
        kotlin.jvm.internal.h.g(file, "<this>");
        String name = file.getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        return q.e1('.', name, "");
    }

    public static byte[] I0(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i3 = (int) length;
            byte[] bArrCopyOf = new byte[i3];
            int i10 = i3;
            int i11 = 0;
            while (i10 > 0) {
                int i12 = fileInputStream.read(bArrCopyOf, i11, i10);
                if (i12 < 0) {
                    break;
                }
                i10 -= i12;
                i11 += i12;
            }
            if (i10 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i11);
                kotlin.jvm.internal.h.f(bArrCopyOf, "copyOf(...)");
            } else {
                int i13 = fileInputStream.read();
                if (i13 != -1) {
                    a aVar = new a(8193);
                    aVar.write(i13);
                    l.o(fileInputStream, aVar);
                    int size = aVar.size() + i3;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrA = aVar.a();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    kotlin.jvm.internal.h.f(bArrCopyOf, "copyOf(...)");
                    p.g0(bArrA, i3, 0, bArrCopyOf, aVar.size());
                }
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static File J0(File file) {
        int length;
        int iK0;
        File file2 = new File("image_cache");
        String path = file2.getPath();
        kotlin.jvm.internal.h.f(path, "getPath(...)");
        char c = File.separatorChar;
        int iK1 = q.K0(path, c, 0, 4);
        if (iK1 == 0) {
            if (path.length() <= 1 || path.charAt(1) != c || (iK0 = q.K0(path, c, 2, 4)) < 0) {
                length = 1;
            } else {
                int iK2 = q.K0(path, c, iK0 + 1, 4);
                length = iK2 >= 0 ? iK2 + 1 : path.length();
            }
        } else if (iK1 <= 0 || path.charAt(iK1 - 1) != ':') {
            length = (iK1 == -1 && q.E0(path, ':')) ? path.length() : 0;
        } else {
            length = iK1 + 1;
        }
        if (length > 0) {
            return file2;
        }
        String string = file.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        if ((string.length() == 0) || q.E0(string, c)) {
            return new File(string + file2);
        }
        return new File(string + c + file2);
    }
}
