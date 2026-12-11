package com.ugreen.download;

import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.text.x;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h {
    public static void a(ZipFile zipFile, ZipEntry zipEntry, File file) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i3 = bufferedInputStream.read(bArr);
                    if (i3 == -1) {
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        bufferedInputStream.close();
                        return;
                    }
                    bufferedOutputStream.write(bArr, 0, i3);
                    try {
                        throw th;
                    } catch (Throwable th) {
                        R5.a.k(bufferedInputStream, th);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    R5.a.k(bufferedOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public static List b(String zipFilePath) {
        kotlin.jvm.internal.h.g(zipFilePath, "zipFilePath");
        File file = new File(zipFilePath);
        if (!file.exists() || !file.isFile()) {
            e("zip文件不存在或无效: ".concat(zipFilePath), "ZipUtil");
            return EmptyList.INSTANCE;
        }
        try {
            ZipFile zipFile = new ZipFile(file);
            try {
                ArrayList arrayList = new ArrayList();
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    String name = enumerationEntries.nextElement().getName();
                    kotlin.jvm.internal.h.f(name, "getName(...)");
                    arrayList.add(name);
                }
                zipFile.close();
                return arrayList;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(zipFile, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            e("获取zip条目失败: " + e10.getMessage(), "ZipUtil");
            e10.printStackTrace();
            return EmptyList.INSTANCE;
        }
    }

    public static final int c(String str, String str2) {
        kotlin.jvm.internal.h.g(str, "<this>");
        return Log.d(str2, str);
    }

    public static final int e(String str, String str2) {
        kotlin.jvm.internal.h.g(str, "<this>");
        return Log.e(str2, str);
    }

    public static final String f(File file) {
        if (file.exists() && file.isFile()) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i3 = fileInputStream.read(bArr);
                        if (i3 == -1) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i3);
                        e.printStackTrace();
                    }
                    fileInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb2 = new StringBuilder();
                    for (byte b10 : bArrDigest) {
                        String hexString = Integer.toHexString(b10 & 255);
                        if (hexString.length() < 2) {
                            sb2.append(0);
                        }
                        sb2.append(hexString);
                    }
                    String string = sb2.toString();
                    kotlin.jvm.internal.h.d(string);
                    return string;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        R5.a.k(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return "";
    }

    public static boolean g(String zipFilePath, String destDirPath, boolean z10, g gVar) {
        kotlin.jvm.internal.h.g(zipFilePath, "zipFilePath");
        kotlin.jvm.internal.h.g(destDirPath, "destDirPath");
        File file = new File(zipFilePath);
        if (!file.exists()) {
            String strConcat = "zip文件不存在: ".concat(zipFilePath);
            e(strConcat, "ZipUtil");
            if (gVar != null) {
                gVar.e(zipFilePath, new Throwable(strConcat));
                return false;
            }
        } else if (file.isFile()) {
            File file2 = new File(destDirPath);
            if (file2.exists() || file2.mkdirs()) {
                if (gVar != null) {
                    try {
                        file.length();
                        gVar.c(zipFilePath);
                    } catch (Exception e10) {
                        e("解压失败: " + e10.getMessage(), "ZipUtil");
                        e10.printStackTrace();
                        if (gVar != null) {
                            gVar.e(zipFilePath, e10);
                        }
                    }
                }
                c("开始解压: " + zipFilePath + " -> " + destDirPath, "ZipUtil");
                ZipFile zipFile = new ZipFile(file);
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    int size = zipFile.size();
                    int i3 = 0;
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        File file3 = new File(file2, zipEntryNextElement.getName());
                        String canonicalPath = file2.getCanonicalPath();
                        String canonicalPath2 = file3.getCanonicalPath();
                        kotlin.jvm.internal.h.d(canonicalPath2);
                        kotlin.jvm.internal.h.d(canonicalPath);
                        if (!x.v0(canonicalPath2, canonicalPath, false)) {
                            String str = "检测到非法路径: " + zipEntryNextElement.getName();
                            e(str, "ZipUtil");
                            if (gVar != null) {
                                gVar.e(zipFilePath, new Throwable(str));
                            }
                            zipFile.close();
                            return false;
                        }
                        if (!zipEntryNextElement.isDirectory()) {
                            File parentFile = file3.getParentFile();
                            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                                String str2 = "创建父目录失败: " + parentFile.getAbsolutePath();
                                e(str2, "ZipUtil");
                                if (gVar != null) {
                                    gVar.e(zipFilePath, new Throwable(str2));
                                }
                                zipFile.close();
                                return false;
                            }
                            a(zipFile, zipEntryNextElement, file3);
                            zipEntryNextElement.getSize();
                            if (gVar != null) {
                                String absolutePath = file3.getAbsolutePath();
                                kotlin.jvm.internal.h.f(absolutePath, "getAbsolutePath(...)");
                                zipEntryNextElement.getSize();
                                gVar.h(zipFilePath, absolutePath);
                            }
                        } else if (!file3.exists() && !file3.mkdirs()) {
                            String str3 = "创建目录失败: " + file3.getAbsolutePath();
                            e(str3, "ZipUtil");
                            if (gVar != null) {
                                gVar.e(zipFilePath, new Throwable(str3));
                            }
                            zipFile.close();
                            return false;
                        }
                        i3++;
                        int iP = p000a.a.p((i3 * 100) / size, 0, 100);
                        if (gVar != null) {
                            gVar.v(zipFilePath);
                        }
                        c("解压进度: " + iP + "% (" + i3 + "/" + size + ")", "ZipUtil");
                    }
                    zipFile.close();
                    c("解压完成: " + zipFilePath, "ZipUtil");
                    if (gVar != null) {
                        file2.listFiles();
                        gVar.s(zipFilePath, destDirPath);
                    }
                    if (z10) {
                        if (file.delete()) {
                            c("已删除zip文件: " + zipFilePath, "ZipUtil");
                            return true;
                        }
                        e("删除zip文件失败: " + zipFilePath, "ZipUtil");
                    }
                    return true;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        R5.a.k(zipFile, th);
                        throw th2;
                    }
                }
            }
            String strConcat2 = "创建目标目录失败: ".concat(destDirPath);
            e(strConcat2, "ZipUtil");
            if (gVar != null) {
                gVar.e(zipFilePath, new Throwable(strConcat2));
                return false;
            }
        } else {
            String strConcat3 = "不是有效的zip文件: ".concat(zipFilePath);
            e(strConcat3, "ZipUtil");
            if (gVar != null) {
                gVar.e(zipFilePath, new Throwable(strConcat3));
                return false;
            }
        }
        return false;
    }

    public static Object h(String str, String str2, org.bouncycastle.jcajce.util.a aVar, Continuation continuation) {
        return D.N(L.f35055b, new ZipTool$unzipAsync$2(str, str2, false, aVar, null), continuation);
    }
}
