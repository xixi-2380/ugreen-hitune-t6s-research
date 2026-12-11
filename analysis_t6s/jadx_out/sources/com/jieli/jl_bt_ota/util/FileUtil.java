package com.jieli.jl_bt_ota.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FileUtil {
    public static final int FILE_TYPE_PIC = 1;
    public static final int FILE_TYPE_UNKNOWN = 0;
    public static final int FILE_TYPE_VIDEO = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f22906a = "FileUtil";

    private static String a(Context context) {
        File externalFilesDir;
        return (Build.VERSION.SDK_INT < 29 || context == null || (externalFilesDir = context.getExternalFilesDir(null)) == null) ? Environment.getExternalStorageDirectory().getPath() : externalFilesDir.getPath();
    }

    public static boolean bitmapToFile(Bitmap bitmap, String str, int i3) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap != null && !TextUtils.isEmpty(str)) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(str);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, i3, fileOutputStream);
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                        return true;
                    } catch (IOException e11) {
                        e = e11;
                        fileOutputStream2 = fileOutputStream;
                        e.printStackTrace();
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.flush();
                                fileOutputStream2.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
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
                fileOutputStream = fileOutputStream2;
            }
        }
        return false;
    }

    public static boolean bytesToFile(byte[] bArr, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bArr == null || TextUtils.isEmpty(str)) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str);
                try {
                    fileOutputStream.write(bArr);
                    try {
                        fileOutputStream.close();
                        return true;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                        return true;
                    }
                } catch (IOException e11) {
                    e = e11;
                    fileOutputStream2 = fileOutputStream;
                    e.printStackTrace();
                    if (fileOutputStream2 == null) {
                        return false;
                    }
                    try {
                        fileOutputStream2.close();
                        return false;
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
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
                fileOutputStream = fileOutputStream2;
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

    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0078 A[Catch: IOException -> 0x0092, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0092, blocks: (B:30:0x004b, B:52:0x0078, B:62:0x008e), top: B:81:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:62:0x008e A[Catch: IOException -> 0x0092, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0092, blocks: (B:30:0x004b, B:52:0x0078, B:62:0x008e), top: B:81:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:78:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static void copyFromAssetsToSdcard(Context context, boolean z10, String str, String str2) throws Throwable {
        IOException e10;
        FileNotFoundException e11;
        FileOutputStream fileOutputStream;
        IOException e12;
        FileNotFoundException e13;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str2);
        if (!z10 && (z10 || file.exists())) {
            return;
        }
        try {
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
                                    } catch (IOException e14) {
                                        e14.printStackTrace();
                                    }
                                }
                            }
                            fileOutputStream.close();
                            context.close();
                        } catch (FileNotFoundException e15) {
                            e13 = e15;
                            e13.printStackTrace();
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                }
                            }
                            if (context == 0) {
                            } else {
                                context.close();
                            }
                        } catch (IOException e17) {
                            e12 = e17;
                            e12.printStackTrace();
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e18) {
                                    e18.printStackTrace();
                                }
                            }
                            if (context == 0) {
                            } else {
                                context.close();
                            }
                        }
                    } catch (FileNotFoundException e19) {
                        e11 = e19;
                        FileNotFoundException fileNotFoundException = e11;
                        fileOutputStream = null;
                        e13 = fileNotFoundException;
                        e13.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (context == 0) {
                            context.close();
                        }
                    } catch (IOException e20) {
                        e10 = e20;
                        IOException iOException = e10;
                        fileOutputStream = null;
                        e12 = iOException;
                        e12.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (context == 0) {
                            context.close();
                        }
                    } catch (Throwable th) {
                        str = 0;
                        th = th;
                        if (str != 0) {
                            try {
                                str.close();
                            } catch (IOException e21) {
                                e21.printStackTrace();
                            }
                        }
                        if (context == 0) {
                            throw th;
                        }
                        try {
                            context.close();
                            throw th;
                        } catch (IOException e22) {
                            e22.printStackTrace();
                            throw th;
                        }
                    }
                } catch (IOException e23) {
                    e23.printStackTrace();
                }
            } catch (FileNotFoundException e24) {
                e11 = e24;
                context = 0;
            } catch (IOException e25) {
                e10 = e25;
                context = 0;
            } catch (Throwable th2) {
                str = 0;
                th = th2;
                context = 0;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void deleteFile(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            if (file.delete()) {
                JL_Log.i(f22906a, "delete file success!");
                return;
            }
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                if (file.delete()) {
                    JL_Log.i(f22906a, "delete empty file success!");
                    return;
                }
                return;
            }
            for (File file2 : fileArrListFiles) {
                deleteFile(file2);
            }
            if (file.delete()) {
                JL_Log.i(f22906a, "delete empty file success!");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.FileInputStream] */
    public static byte[] getBytes(String str) throws Throwable {
        Throwable th;
        IOException e10;
        ByteArrayOutputStream byteArrayOutputStream;
        FileNotFoundException e11;
        Throwable th2;
        byte[] byteArray = null;
        ?? r3 = 0;
        byteArray = null;
        byteArray = null;
        if (str == 0 || str.isEmpty()) {
            return null;
        }
        File file = new File((String) str);
        try {
            try {
                try {
                    str = new FileInputStream(file);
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
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                }
                            }
                            byteArrayOutputStream.close();
                            byteArray = byteArrayOutputStream.toByteArray();
                            str.close();
                        } catch (FileNotFoundException e13) {
                            e11 = e13;
                            e11.printStackTrace();
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                }
                                byteArray = byteArrayOutputStream.toByteArray();
                            }
                            if (str != 0) {
                                str.close();
                            }
                            return byteArray;
                        } catch (IOException e15) {
                            e10 = e15;
                            e10.printStackTrace();
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                }
                                byteArray = byteArrayOutputStream.toByteArray();
                            }
                            if (str != 0) {
                                str.close();
                            }
                            return byteArray;
                        }
                    } catch (FileNotFoundException e17) {
                        e11 = e17;
                        byteArrayOutputStream = null;
                    } catch (IOException e18) {
                        e10 = e18;
                        byteArrayOutputStream = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (r3 != 0) {
                            try {
                                r3.close();
                            } catch (IOException e19) {
                                e19.printStackTrace();
                            }
                            r3.toByteArray();
                        }
                        if (str != 0) {
                            try {
                                str.close();
                            } catch (IOException e20) {
                                e20.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    File file2 = file;
                    th2 = th;
                    r3 = file2;
                    if (r3 != 0) {
                        r3.close();
                        r3.toByteArray();
                    }
                    if (str != 0) {
                        str.close();
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e21) {
                e11 = e21;
                str = 0;
                byteArrayOutputStream = null;
            } catch (IOException e22) {
                e10 = e22;
                str = 0;
                byteArrayOutputStream = null;
            } catch (Throwable th5) {
                file = null;
                th = th5;
                str = 0;
                File file3 = file;
                th2 = th;
                r3 = file3;
                if (r3 != 0) {
                    r3.close();
                    r3.toByteArray();
                }
                if (str != 0) {
                    str.close();
                }
                throw th2;
            }
        } catch (IOException e23) {
            e23.printStackTrace();
        }
        return byteArray;
    }

    public static byte[] getFromRaw(Context context, int i3) throws Throwable {
        byte[] bArr;
        IOException e10;
        InputStream inputStream = null;
        bArr = null;
        byte[] bArr2 = null;
        inputStream = null;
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
                        e10.printStackTrace();
                        return bArr2;
                    }
                    if (i10 > 0) {
                        bArr2 = new byte[i10];
                        System.arraycopy(bArr3, 0, bArr2, 0, i10);
                    }
                    try {
                        inputStreamOpenRawResource.close();
                        return bArr2;
                    } catch (IOException e11) {
                        e10 = e11;
                    }
                } catch (Exception e12) {
                    e = e12;
                    byte[] bArr5 = bArr2;
                    inputStream = inputStreamOpenRawResource;
                    bArr = bArr5;
                    e.printStackTrace();
                    if (inputStream == null) {
                        return bArr;
                    }
                    try {
                        inputStream.close();
                        return bArr;
                    } catch (IOException e13) {
                        bArr2 = bArr;
                        e10 = e13;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStreamOpenRawResource;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e15) {
                e = e15;
                bArr = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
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
        String strA = a(context);
        if (!TextUtils.isEmpty(str)) {
            String str5 = File.separator;
            if (str.contains(str5)) {
                for (String str6 : str.split(str5)) {
                    if (!TextUtils.isEmpty(str6)) {
                        strA = d1.p(File.separator, str6, o.w(strA));
                        File file = new File(strA);
                        if (!file.exists() && file.mkdir()) {
                            JL_Log.w(f22906a, "create root dir success! path : " + strA);
                        }
                    }
                }
            } else {
                strA = o.o(strA, str5, str);
                File file2 = new File(strA);
                if (!file2.exists() && file2.mkdir()) {
                    JL_Log.w(f22906a, "create root dir success! path : " + strA);
                }
            }
            if (TextUtils.isEmpty(str2)) {
                return strA;
            }
            StringBuilder sbW = o.w(strA);
            String str7 = File.separator;
            String strP = d1.p(str7, str2, sbW);
            File file3 = new File(strP);
            if (!file3.exists() && file3.mkdir()) {
                JL_Log.w(f22906a, "create one dir success!");
            }
            if (TextUtils.isEmpty(str3)) {
                return strP;
            }
            String strO = o.o(strP, str7, str3);
            File file4 = new File(strO);
            if (!file4.exists() && file4.mkdir()) {
                JL_Log.w(f22906a, "create two dir success!");
            }
            if (TextUtils.isEmpty(str4)) {
                return strO;
            }
            strA = o.o(strO, str7, str4);
            File file5 = new File(strA);
            if (!file5.exists() && file5.mkdir()) {
                JL_Log.w(f22906a, "create three sub dir success!");
            }
        }
        return strA;
    }
}
