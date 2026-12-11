package com.iflytek.sparkchain.utils;

import android.content.Context;
import android.os.Environment;
import android.os.MemoryFile;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.iflytek.sparkchain.media.record.c;
import com.iflytek.sparkchain.utils.log.LogUtil;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FileUtil {
    private static final String CHILD_FOLDER_NAME = "res";
    private static final String FOLDER_NAME = "msc";
    private static final String FORMAT_PCM = "pcm";
    private static final String FORMAT_WAV = "wav";
    public static final String RES_SUFFIX = ".jet";
    private static String userPath = "";

    public static boolean checkFileMD5(String str, String str2) {
        if (str.equals(Encrypter.getFileMd5(new File(str2)))) {
            return true;
        }
        deleteFile(str2);
        return false;
    }

    public static String codeString(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            int i3 = (bufferedInputStream.read() << 8) + bufferedInputStream.read();
            if (i3 == 4094) {
                return "Unicode";
            }
            if (i3 != 61371) {
                return i3 != 65279 ? "GBK" : "YTF-16BE";
            }
            return "UTF-8";
        } catch (FileNotFoundException | IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static void copyAssetsFile(Context context, String str, String str2) throws Throwable {
        Throwable th;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                makeDir(str2);
                FileOutputStream fileOutputStream2 = new FileOutputStream(str2, false);
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i3 = inputStreamOpen.read(bArr);
                        if (i3 <= 0) {
                            inputStreamOpen.close();
                            fileOutputStream2.close();
                            return;
                        }
                        fileOutputStream2.write(bArr, 0, i3);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    if (fileOutputStream == null) {
                        throw th;
                    }
                    fileOutputStream.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamOpen = null;
        }
    }

    public static void deleteFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static boolean formatPcm(String str, String str2, int i3) {
        if (TextUtils.isEmpty(str) || FORMAT_PCM.equals(str)) {
            return true;
        }
        if (FORMAT_WAV.equals(str)) {
            return pcm2Wav(str2, i3);
        }
        LogUtil.e("format not supported");
        return false;
    }

    public static String getResFilePath(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = System.currentTimeMillis() + "";
        }
        String absolutePath = ("mounted".equals(Environment.getExternalStorageState()) ? Environment.getExternalStorageDirectory() : context.getFilesDir()).getAbsolutePath();
        if (!absolutePath.endsWith("/")) {
            absolutePath = absolutePath.concat("/");
        }
        String strM = o.m(o.m(absolutePath, "msc/"), "res/");
        File file = new File(strM);
        if (!file.exists()) {
            file.mkdirs();
        }
        String strM2 = o.m(strM, str);
        return !strM2.endsWith(RES_SUFFIX) ? strM2.concat(RES_SUFFIX) : strM2;
    }

    public static String getUserPath(Context context) {
        if (!TextUtils.isEmpty(userPath)) {
            return userPath;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (!absolutePath.endsWith("/")) {
            absolutePath = absolutePath.concat("/");
        }
        String strM = o.m(absolutePath, "msclib/");
        File file = new File(strM);
        if (!file.exists()) {
            file.mkdirs();
        }
        userPath = strM;
        return strM;
    }

    public static void makeDir(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!str.endsWith("/")) {
            file = file.getParentFile();
        }
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static boolean pcm2Wav(String str, int i3) {
        try {
            c cVar = new c(new File(str), i3);
            cVar.c();
            cVar.a();
            return true;
        } catch (IOException e10) {
            LogUtil.e(e10);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public static byte[] readFile(String str) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        byte[] bArr;
        IOException e10;
        FileInputStream fileInputStream2 = null;
        byte[] bArr2 = null;
        fileInputStream2 = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    return null;
                }
                fileInputStream = new FileInputStream(file);
                try {
                    bArr2 = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr2);
                    try {
                        fileInputStream.close();
                        return bArr2;
                    } catch (IOException e11) {
                        e10 = e11;
                        LogUtil.e(e10);
                        return bArr2;
                    }
                } catch (Exception e12) {
                    e = e12;
                    byte[] bArr3 = bArr2;
                    fileInputStream2 = fileInputStream;
                    bArr = bArr3;
                    LogUtil.e(e);
                    if (fileInputStream2 != null) {
                        return bArr;
                    }
                    try {
                        fileInputStream2.close();
                        return bArr;
                    } catch (IOException e13) {
                        bArr2 = bArr;
                        e10 = e13;
                        LogUtil.e(e10);
                        return bArr2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e14) {
                            LogUtil.e(e14);
                        }
                    }
                    throw th;
                }
            } catch (Exception e15) {
                e = e15;
                bArr = null;
            }
        } catch (Throwable th3) {
            FileInputStream fileInputStream3 = fileInputStream2;
            th = th3;
            fileInputStream = fileInputStream3;
        }
        LogUtil.e(e);
        if (fileInputStream2 != null) {
            return bArr;
        }
        fileInputStream2.close();
        return bArr;
    }

    public static byte[] readFileFromAssets(Context context, String str) throws Throwable {
        byte[] bArr;
        IOException e10;
        InputStream inputStream = null;
        byte[] bArr2 = null;
        inputStream = null;
        try {
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                try {
                    bArr2 = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr2);
                    try {
                        inputStreamOpen.close();
                        return bArr2;
                    } catch (IOException e11) {
                        e10 = e11;
                        LogUtil.e(e10);
                        return bArr2;
                    }
                } catch (Exception e12) {
                    e = e12;
                    byte[] bArr3 = bArr2;
                    inputStream = inputStreamOpen;
                    bArr = bArr3;
                    LogUtil.e(e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e13) {
                            bArr2 = bArr;
                            e10 = e13;
                            LogUtil.e(e10);
                            return bArr2;
                        }
                    }
                    return bArr;
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStreamOpen;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e14) {
                            LogUtil.e(e14);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e15) {
            e = e15;
            bArr = null;
        }
    }

    public static boolean saveFile(MemoryFile memoryFile, long j, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        if (memoryFile == null || TextUtils.isEmpty(str)) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    deleteFile(str);
                    makeDir(str);
                    fileOutputStream = new FileOutputStream(str);
                    try {
                        byte[] bArr = new byte[DataUtil.SIZE_64K];
                        int i3 = 0;
                        while (true) {
                            long j2 = i3;
                            if (j2 >= j) {
                                fileOutputStream.close();
                                return true;
                            }
                            long j3 = j - j2;
                            if (j3 > 65536) {
                                j3 = 65536;
                            }
                            int i10 = (int) j3;
                            memoryFile.readBytes(bArr, i3, 0, i10);
                            fileOutputStream.write(bArr, 0, i10);
                            i3 += i10;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        fileOutputStream2 = fileOutputStream;
                        LogUtil.e(e);
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
            }
        } catch (Exception unused2) {
        }
    }

    public static boolean saveFile(ConcurrentLinkedQueue<byte[]> concurrentLinkedQueue, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                makeDir(str);
                fileOutputStream = new FileOutputStream(str);
                try {
                    Iterator<byte[]> it = concurrentLinkedQueue.iterator();
                    while (it.hasNext()) {
                        fileOutputStream.write(it.next());
                    }
                    fileOutputStream.close();
                    return true;
                } catch (Exception e10) {
                    e = e10;
                    fileOutputStream2 = fileOutputStream;
                    LogUtil.e(e);
                    if (fileOutputStream2 == null) {
                        return false;
                    }
                    try {
                        fileOutputStream2.close();
                        return false;
                    } catch (Exception e11) {
                        LogUtil.e(e11);
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e12) {
                            LogUtil.e(e12);
                        }
                    }
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = fileOutputStream2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003b A[Catch: Exception -> 0x003e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x003e, blocks: (B:23:0x0030, B:29:0x003b), top: B:37:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static boolean saveFile(byte[] bArr, String str, boolean z10, int i3) throws Throwable {
        Throwable th;
        RandomAccessFile randomAccessFile;
        Exception e10;
        RandomAccessFile randomAccessFile2 = null;
        try {
            if (!z10) {
                try {
                    try {
                        deleteFile(str);
                    } catch (Exception e11) {
                        e10 = e11;
                        LogUtil.e(e10);
                        bArr = 0;
                        bArr = 0;
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                        }
                        return bArr;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            }
            makeDir(str);
            randomAccessFile = new RandomAccessFile(str, "rw");
            try {
                if (z10) {
                    randomAccessFile.seek(i3 < 0 ? randomAccessFile.length() : i3);
                } else {
                    randomAccessFile.setLength(0L);
                }
                randomAccessFile.write(bArr);
                randomAccessFile.close();
                return true;
            } catch (Exception e12) {
                e10 = e12;
                randomAccessFile2 = randomAccessFile;
                LogUtil.e(e10);
                bArr = 0;
                bArr = 0;
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
                return bArr;
            } catch (Throwable th3) {
                th = th3;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        }
    }
}
