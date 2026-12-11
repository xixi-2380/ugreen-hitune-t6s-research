package com.ugreen.common.utils;

import android.content.Context;
import android.util.Log;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static String a(File file) throws NoSuchAlgorithmException, IOException {
        kotlin.jvm.internal.h.g(file, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        byte[] bArr = new byte[8192];
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i3 = fileInputStream.read(bArr);
                if (i3 == -1) {
                    fileInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.h.f(bArrDigest, "digest(...)");
                    return kotlin.collections.p.D0(bArrDigest, "", new com.ugreen.common.dbmigr.e(1));
                }
                messageDigest.update(bArr, 0, i3);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(fileInputStream, th);
                    throw th2;
                }
            }
        }
    }

    public static String b(String sourceFilePath, String str, String str2, boolean z10) {
        kotlin.jvm.internal.h.g(sourceFilePath, "sourceFilePath");
        try {
            File file = new File(sourceFilePath);
            if (str2 == null || str2.length() == 0) {
                str2 = file.getName();
            }
            String name = file.getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            if (kotlin.text.q.z0(name, PictureMimeType.WAV, false)) {
                kotlin.jvm.internal.h.d(str2);
                if (!kotlin.text.q.z0(str2, PictureMimeType.WAV, false)) {
                    str2 = str2.concat(PictureMimeType.WAV);
                }
            }
            if (z10) {
                File file2 = new File(str);
                if (!file2.exists()) {
                    boolean zMkdirs = file2.mkdirs();
                    Log.i("FileUtil", file2.getPath() + " mkdirs目录结果: " + zMkdirs);
                }
            }
            File file3 = new File(str, str2);
            Log.i("FileUtil", "copyFile: " + file3.getPath());
            if (file3.exists()) {
                file3.delete();
            }
            file3.createNewFile();
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            byte[] bArr = new byte[1024];
            while (true) {
                int i3 = fileInputStream.read(bArr);
                if (i3 <= 0) {
                    fileInputStream.close();
                    fileOutputStream.close();
                    Log.i("FileUtil", "copyFile: " + file3.getPath());
                    return file3.getPath();
                }
                fileOutputStream.write(bArr, 0, i3);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static void c(File file) {
        if (!file.isDirectory()) {
            if (file.delete()) {
                return;
            }
            Log.w("Delete", "Failed:" + file.getAbsolutePath());
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                kotlin.jvm.internal.h.d(file2);
                c(file2);
            }
        }
        if (file.delete()) {
            return;
        }
        Log.w("Delete", "Failed:" + file.getAbsolutePath());
    }

    public static String d(Context context, String child) {
        String string;
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(child, "child");
        String path = new File(context.getExternalFilesDir("startburstsdk_XLog"), child).getPath();
        kotlin.jvm.internal.h.d(path);
        try {
            Path path2 = Paths.get(child, new String[0]);
            Path path3 = Paths.get(path, new String[0]);
            if (!Files.exists(path3, new LinkOption[0])) {
                Files.createDirectories(path3, new FileAttribute[0]);
            }
            Path pathResolve = path3.resolve(path2.getFileName());
            Files.copy(path2, pathResolve, StandardCopyOption.REPLACE_EXISTING);
            string = pathResolve.toAbsolutePath().toString();
        } catch (Exception e10) {
            System.out.println((Object) D0.c.k("文件拷贝失败：", e10.getMessage()));
            string = "";
        }
        return String.valueOf(string);
    }

    public static String e(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        String path = new File(context.getExternalFilesDir("startburstsdk_XLog"), "/startburstsdk_XLog/audio_zip_files/").getPath();
        kotlin.jvm.internal.h.f(path, "getPath(...)");
        return path;
    }

    public static String f(Context context, String text, String str, String fileName) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(fileName, "fileName");
        File externalFilesDir = context.getExternalFilesDir(str);
        char c = File.separatorChar;
        File file = new File(externalFilesDir, "/cache/" + c);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(context.getExternalFilesDir(str), "/cache/" + c + fileName + ".txt");
        String path = file2.getPath();
        StringBuilder sb2 = new StringBuilder("testFileUri: ");
        sb2.append(path);
        Log.i("FileUtil", sb2.toString());
        if (!file2.exists()) {
            file2.createNewFile();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bytes = text.getBytes(kotlin.text.c.f35000a);
            kotlin.jvm.internal.h.f(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
            return file2.getPath();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
