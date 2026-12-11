package com.jieli.jl_fatfs.utils;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ZipUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f22947a = "ZipUtil";

    public static void a(String str, String str2, ZipOutputStream zipOutputStream) throws Exception {
        if (zipOutputStream == null) {
            return;
        }
        File file = new File(o.m(str, str2));
        if (!file.isFile()) {
            String[] list = file.list();
            if (list != null) {
                if (list.length <= 0) {
                    StringBuilder sbW = o.w(str2);
                    sbW.append(File.separator);
                    zipOutputStream.putNextEntry(new ZipEntry(sbW.toString()));
                    zipOutputStream.closeEntry();
                }
                for (String str3 : list) {
                    StringBuilder sbW2 = o.w(str2);
                    sbW2.append(File.separator);
                    sbW2.append(str3);
                    a(str, sbW2.toString(), zipOutputStream);
                }
                return;
            }
            return;
        }
        ZipEntry zipEntry = new ZipEntry(str2);
        FileInputStream fileInputStream = new FileInputStream(file);
        zipOutputStream.putNextEntry(zipEntry);
        byte[] bArr = new byte[4096];
        while (true) {
            int i3 = fileInputStream.read(bArr);
            if (i3 == -1) {
                zipOutputStream.closeEntry();
                return;
            }
            zipOutputStream.write(bArr, 0, i3);
        }
    }

    public static List<File> getFileList(String str, boolean z10, boolean z11) throws Exception {
        ArrayList arrayList = new ArrayList();
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                zipInputStream.close();
                return arrayList;
            }
            String name = nextEntry.getName();
            if (nextEntry.isDirectory()) {
                File file = new File(AbstractC1141j.l(1, 0, name));
                if (z10) {
                    arrayList.add(file);
                }
            } else {
                File file2 = new File(name);
                if (z11) {
                    arrayList.add(file2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f9 A[LOOP:1: B:43:0x00f2->B:45:0x00f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0100 A[EDGE_INSN: B:69:0x0100->B:46:0x0100 BREAK  A[LOOP:1: B:43:0x00f2->B:45:0x00f9], SYNTHETIC] */
    public static void unZipFolder(String str, String str2) throws Exception {
        String canonicalPath;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        int i3;
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                zipInputStream.close();
                return;
            }
            String name = nextEntry.getName();
            if (name.contains("../")) {
                throw new SecurityException("unZipFolder : Invalid path.".concat(name));
            }
            if (nextEntry.isDirectory()) {
                String strP = d1.p(File.separator, AbstractC1141j.l(1, 0, name), o.w(str2));
                File file = new File(strP);
                if (file.exists()) {
                    if (!WatchFileUtil.deleteFile(strP)) {
                        JL_Log.d(f22947a, "unZipFolder", "Failed to delete folder. " + strP);
                    }
                } else if (!file.mkdirs()) {
                    JL_Log.d(f22947a, "unZipFolder", "mkdirs failed." + strP);
                }
                String canonicalPath2 = file.getCanonicalPath();
                if (!canonicalPath2.startsWith(str2)) {
                    throw new SecurityException("unZipFolder : mkdir failed.".concat(canonicalPath2));
                }
            } else {
                String strP2 = d1.p(File.separator, name, o.w(str2));
                JL_Log.d(f22947a, "unZipFolder", "path : " + strP2);
                File file2 = new File(strP2);
                if (!file2.exists()) {
                    for (File parentFile = file2.getParentFile(); parentFile != null && (parentFile.exists() || parentFile.mkdirs()); parentFile = parentFile.getParentFile()) {
                    }
                    if (file2.createNewFile()) {
                        canonicalPath = file2.getCanonicalPath();
                        if (canonicalPath.startsWith(str2)) {
                            throw new SecurityException("unZipFolder : create file failed.".concat(canonicalPath));
                        }
                        fileOutputStream = new FileOutputStream(file2);
                        bArr = new byte[1024];
                        while (true) {
                            i3 = zipInputStream.read(bArr);
                            if (i3 != -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i3);
                            fileOutputStream.flush();
                        }
                        fileOutputStream.close();
                    } else {
                        continue;
                    }
                } else if (!file2.delete() || file2.createNewFile()) {
                    canonicalPath = file2.getCanonicalPath();
                    if (canonicalPath.startsWith(str2)) {
                        throw new SecurityException("unZipFolder : create file failed.".concat(canonicalPath));
                    }
                    fileOutputStream = new FileOutputStream(file2);
                    bArr = new byte[1024];
                    while (true) {
                        i3 = zipInputStream.read(bArr);
                        if (i3 != -1) {
                            break;
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i3);
                            fileOutputStream.flush();
                        }
                    }
                    fileOutputStream.close();
                }
            }
        }
    }

    public static InputStream upZip(String str, String str2) throws Exception {
        ZipFile zipFile = new ZipFile(str);
        return zipFile.getInputStream(zipFile.getEntry(str2));
    }

    public static void zipFolder(String str, String str2) throws Exception {
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(str2));
        File file = new File(str);
        a(file.getParent() + File.separator, file.getName(), zipOutputStream);
        zipOutputStream.finish();
        zipOutputStream.close();
    }

    public static void unZipFolder(String str, String str2, String str3) throws Exception {
        File file = new File(str2, str3);
        if (file.exists()) {
            WatchFileUtil.deleteFile(file.getPath());
        }
        if (file.mkdirs()) {
            str2 = file.getPath();
        }
        unZipFolder(str, str2);
    }
}
