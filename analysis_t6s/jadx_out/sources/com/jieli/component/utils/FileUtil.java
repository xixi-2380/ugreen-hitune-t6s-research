package com.jieli.component.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.jieli.component.Logcat;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FileUtil {
    public static final int FILE_TYPE_PIC = 1;
    public static final int FILE_TYPE_UNKNOWN = 0;
    public static final int FILE_TYPE_VIDEO = 2;
    private static final String TAG = "FileUtil";

    public static boolean bitmapToFile(Bitmap bitmap, String str, int i3) throws Throwable {
        if (bitmap != null && !TextUtils.isEmpty(str)) {
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, i3, fileOutputStream2);
                        try {
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                        return true;
                    } catch (IOException e11) {
                        e = e11;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e14) {
                    e = e14;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return false;
    }

    public static boolean bytesToFile(byte[] bArr, String str) throws Throwable {
        if (bArr == null || TextUtils.isEmpty(str)) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                try {
                    fileOutputStream2.write(bArr);
                    try {
                        fileOutputStream2.close();
                        return true;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                        return true;
                    }
                } catch (IOException e11) {
                    e = e11;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream == null) {
                        return false;
                    }
                    try {
                        fileOutputStream.close();
                        return false;
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e14) {
            e = e14;
        }
    }

    public static boolean checkFileExist(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static byte[] compress(byte[] bArr) throws IOException {
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[1024];
        while (!deflater.finished()) {
            try {
                byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
            } catch (Throwable th) {
                byteArrayOutputStream.close();
                throw th;
            }
        }
        deflater.end();
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static String compressForZip(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
            zipOutputStream.putNextEntry(new ZipEntry("file_json.txt"));
            zipOutputStream.write(str.getBytes());
            zipOutputStream.closeEntry();
            zipOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Logcat.e("sen", "compressForZip--->size==" + byteArray.length);
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            FileOutputStream fileOutputStream = new FileOutputStream(createFilePath(context, "zip") + File.separator + "output.zip");
            fileOutputStream.write(byteArray);
            fileOutputStream.flush();
            fileOutputStream.close();
            return Base64.encodeToString(byteArray, 0);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return null;
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static void copyFromAssetsToSdcard(Context context, boolean z10, String str, String str2) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        IOException e10;
        FileNotFoundException e11;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str2);
        if (z10 || !file.exists()) {
            try {
                try {
                    context = context.getResources().getAssets().open(str);
                    try {
                        fileOutputStream = new FileOutputStream(str2);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i3 = context.read(bArr, 0, 1024);
                                if (i3 >= 0) {
                                    fileOutputStream.write(bArr, 0, i3);
                                } else {
                                    try {
                                        break;
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                }
                            }
                            fileOutputStream.close();
                        } catch (FileNotFoundException e13) {
                            e11 = e13;
                            e11.printStackTrace();
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                }
                            }
                            if (context == 0) {
                                return;
                            }
                        } catch (IOException e15) {
                            e10 = e15;
                            e10.printStackTrace();
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                }
                            }
                            if (context == 0) {
                                return;
                            }
                        }
                    } catch (FileNotFoundException e17) {
                        fileOutputStream = null;
                        e11 = e17;
                    } catch (IOException e18) {
                        fileOutputStream = null;
                        e10 = e18;
                    } catch (Throwable th2) {
                        str = 0;
                        th = th2;
                        if (str != 0) {
                            try {
                                str.close();
                            } catch (IOException e19) {
                                e19.printStackTrace();
                            }
                        }
                        if (context == 0) {
                            throw th;
                        }
                        try {
                            context.close();
                            throw th;
                        } catch (IOException e20) {
                            e20.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (FileNotFoundException e21) {
                fileOutputStream = null;
                e11 = e21;
                context = 0;
            } catch (IOException e22) {
                fileOutputStream = null;
                e10 = e22;
                context = 0;
            } catch (Throwable th4) {
                str = 0;
                th = th4;
                context = 0;
            }
            try {
                context.close();
            } catch (IOException e23) {
                e23.printStackTrace();
            }
        }
    }

    public static String createFilePath(Context context, String... strArr) {
        File externalFilesDir;
        if (context == null || strArr == null || strArr.length == 0 || (externalFilesDir = context.getExternalFilesDir(null)) == null || !externalFilesDir.exists()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(externalFilesDir.getPath());
        if (sb2.toString().endsWith("/")) {
            sb2 = new StringBuilder(sb2.substring(0, sb2.lastIndexOf("/")));
        }
        for (String str : strArr) {
            sb2.append("/");
            sb2.append(str);
            File file = new File(sb2.toString());
            if ((!file.exists() || file.isFile()) && !file.mkdir()) {
                Logcat.w(TAG, "create dir failed. filePath = " + ((Object) sb2));
                break;
            }
        }
        return sb2.toString();
    }

    public static String decompressForZip(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrDecode);
            ZipInputStream zipInputStream = new ZipInputStream(byteArrayInputStream);
            zipInputStream.getNextEntry();
            byte[] bArr = new byte[1048576];
            while (true) {
                int i3 = zipInputStream.read(bArr, 0, 1048576);
                if (i3 <= 0) {
                    Logcat.e("sen", "decompressForZip--->size==" + byteArrayOutputStream.size());
                    zipInputStream.close();
                    byteArrayInputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toString("UTF-8");
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static void deleteFile(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            if (file.delete()) {
                Logcat.i(TAG, "delete file success! path" + file.getPath());
                return;
            }
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                if (file.delete()) {
                    Logcat.i(TAG, "delete empty file success!");
                    return;
                }
                return;
            }
            for (File file2 : fileArrListFiles) {
                deleteFile(file2);
            }
            if (file.delete()) {
                Logcat.i(TAG, "delete empty file success!");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.FileInputStream] */
    public static byte[] getBytes(String str) throws Throwable {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray = null;
        if (str == 0 || str.isEmpty()) {
            return null;
        }
        ?? file = new File((String) str);
        try {
            try {
                str = new FileInputStream((File) file);
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i3 = str.read(bArr);
                            if (i3 != -1) {
                                byteArrayOutputStream.write(bArr, 0, i3);
                            } else {
                                try {
                                    break;
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                            }
                        }
                        byteArrayOutputStream.close();
                        byteArray = byteArrayOutputStream.toByteArray();
                    } catch (FileNotFoundException e11) {
                        e = e11;
                        e.printStackTrace();
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                        }
                        if (str != 0) {
                        }
                        return byteArray;
                    } catch (IOException e13) {
                        e = e13;
                        e.printStackTrace();
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                        }
                        if (str != 0) {
                        }
                        return byteArray;
                    }
                } catch (FileNotFoundException e15) {
                    e = e15;
                    byteArrayOutputStream = null;
                } catch (IOException e16) {
                    e = e16;
                    byteArrayOutputStream = null;
                } catch (Throwable th2) {
                    file = 0;
                    th = th2;
                    if (file != 0) {
                        try {
                            file.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                        }
                        file.toByteArray();
                    }
                    if (str != 0) {
                        try {
                            str.close();
                        } catch (IOException e18) {
                            e18.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e19) {
            e = e19;
            str = 0;
            byteArrayOutputStream = null;
        } catch (IOException e20) {
            e = e20;
            str = 0;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            file = 0;
            th = th4;
            str = 0;
        }
        try {
            str.close();
        } catch (IOException e21) {
            e21.printStackTrace();
        }
        return byteArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static byte[] getFromRaw(Context context, int i3) throws Throwable {
        byte[] bArr;
        ?? r3 = 0;
        bArr = null;
        byte[] bArr2 = null;
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i3);
                try {
                    Runtime runtime = Runtime.getRuntime();
                    int iFreeMemory = 512000;
                    if (runtime != null && runtime.freeMemory() < 512000) {
                        iFreeMemory = (int) runtime.freeMemory();
                    }
                    byte[] bArr3 = new byte[iFreeMemory];
                    byte[] bArr4 = new byte[1024];
                    int i10 = 0;
                    while (true) {
                        int i11 = inputStreamOpenRawResource.read(bArr4, 0, 1024);
                        if (i11 < 0) {
                            break;
                        }
                        int i12 = i10 + i11;
                        if (i12 <= iFreeMemory) {
                            System.arraycopy(bArr4, 0, bArr3, i10, i11);
                            i10 = i12;
                        }
                    }
                    if (i10 > 0) {
                        bArr2 = new byte[i10];
                        System.arraycopy(bArr3, 0, bArr2, 0, i10);
                    }
                    try {
                        inputStreamOpenRawResource.close();
                        r3 = bArr2;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                        r3 = bArr2;
                    }
                } catch (Exception e11) {
                    e = e11;
                    byte[] bArr5 = bArr2;
                    inputStream = inputStreamOpenRawResource;
                    bArr = bArr5;
                    e.printStackTrace();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    r3 = bArr;
                } catch (Throwable th) {
                    th = th;
                    r3 = inputStreamOpenRawResource;
                    if (r3 != 0) {
                        try {
                            r3.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e14) {
            e = e14;
            bArr = null;
        }
        return r3;
    }

    public static int judgeFileType(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str.endsWith(PictureMimeType.PNG) || str.endsWith(".PNG") || str.endsWith(".JPEG") || str.endsWith(PictureMimeType.JPEG) || str.endsWith(PictureMimeType.JPG) || str.endsWith(".JPG")) {
            return 1;
        }
        return (str.endsWith(".mov") || str.endsWith(".MOV") || str.endsWith(PictureMimeType.MP4) || str.endsWith(".MP4") || str.endsWith(PictureMimeType.AVI) || str.endsWith(".AVI")) ? 2 : 0;
    }

    public static String splicingFilePath(Context context, String str, String str2, String str3, String str4) {
        File externalFilesDir;
        String path = Environment.getExternalStorageDirectory().getPath();
        if (Build.VERSION.SDK_INT >= 29) {
            if (context == null || (externalFilesDir = context.getExternalFilesDir(null)) == null) {
                return "";
            }
            path = externalFilesDir.getPath();
        }
        if (TextUtils.isEmpty(str)) {
            return path;
        }
        String str5 = File.separator;
        if (str.contains(str5)) {
            for (String str6 : str.split(str5)) {
                if (!TextUtils.isEmpty(str6)) {
                    path = d1.p(File.separator, str6, o.w(path));
                    File file = new File(path);
                    if (!file.exists() && file.mkdir()) {
                        Logcat.w(TAG, "create root dir success! path : " + path);
                    }
                }
            }
        } else {
            path = o.o(path, str5, str);
            File file2 = new File(path);
            if (!file2.exists() && file2.mkdir()) {
                Logcat.w(TAG, "create root dir success! path : " + path);
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return path;
        }
        StringBuilder sbW = o.w(path);
        String str7 = File.separator;
        String strP = d1.p(str7, str2, sbW);
        File file3 = new File(strP);
        if (!file3.exists() && file3.mkdir()) {
            Logcat.w(TAG, "create one dir success!");
        }
        if (TextUtils.isEmpty(str3)) {
            return strP;
        }
        String strO = o.o(strP, str7, str3);
        File file4 = new File(strO);
        if (!file4.exists() && file4.mkdir()) {
            Logcat.w(TAG, "create two dir success!");
        }
        if (TextUtils.isEmpty(str4)) {
            return strO;
        }
        String strO2 = o.o(strO, str7, str4);
        File file5 = new File(strO2);
        if (!file5.exists() && file5.mkdir()) {
            Logcat.w(TAG, "create three sub dir success!");
        }
        return strO2;
    }

    public static byte[] uncompress(byte[] bArr) throws IOException {
        Inflater inflater = new Inflater();
        inflater.reset();
        inflater.setInput(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[1024];
        while (!inflater.finished()) {
            try {
                try {
                    Logcat.e("sen", " ---->" + inflater.needsDictionary());
                    int iInflate = inflater.inflate(bArr2);
                    if (iInflate == 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr2, 0, iInflate);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } catch (Throwable th) {
                byteArrayOutputStream.close();
                throw th;
            }
        }
        inflater.end();
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }
}
