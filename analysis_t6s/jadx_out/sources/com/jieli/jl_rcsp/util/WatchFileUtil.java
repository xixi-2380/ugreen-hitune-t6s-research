package com.jieli.jl_rcsp.util;

import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class WatchFileUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f23477a = "WatchFileUtil";

    public static boolean deleteFile(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return file.delete();
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                deleteFile(file2.getPath());
            }
        }
        return file.delete();
    }

    public static String getDirPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = File.separator;
        if (str.equals(str2)) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(str2);
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    public static String getFileName(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = File.separator;
        if (str.equals(str2)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(str2);
        if (iLastIndexOf == -1) {
            return str;
        }
        int i3 = iLastIndexOf + 1;
        return i3 == str.length() ? getFileName(str.substring(0, iLastIndexOf)) : str.substring(i3);
    }

    public static String getJsonFileName(String str) {
        String fileName = getFileName(str);
        if (TextUtils.isEmpty(fileName)) {
            return fileName;
        }
        int iLastIndexOf = fileName.lastIndexOf(".");
        if (iLastIndexOf != -1) {
            fileName = fileName.substring(0, iLastIndexOf);
        }
        return o.m(fileName, ".json");
    }

    public static boolean isFileExist(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isFile();
    }

    public static String obtainUpdateFilePath(String str, String str2) {
        File[] fileArrListFiles;
        String strObtainUpdateFilePath = null;
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        if (file.isFile()) {
            if (str.endsWith(str2)) {
                return str;
            }
            return null;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                strObtainUpdateFilePath = obtainUpdateFilePath(file2.getPath(), str2);
                if (strObtainUpdateFilePath != null) {
                    return strObtainUpdateFilePath;
                }
            }
        }
        return strObtainUpdateFilePath;
    }

    public static byte[] readFileData(String str) {
        Throwable th;
        FileInputStream fileInputStream;
        IOException e10;
        byte[] bArr;
        FileNotFoundException e11;
        byte[] bArr2;
        IOException e12;
        FileInputStream fileInputStream2 = null;
        bArr = null;
        byte[] bArr3 = null;
        FileInputStream fileInputStream3 = null;
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (file.exists()) {
            try {
                if (file.isFile()) {
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            byte[] bArr4 = new byte[fileInputStream.available()];
                            int i3 = fileInputStream.read(bArr4);
                            bArr3 = new byte[i3];
                            System.arraycopy(bArr4, 0, bArr3, 0, i3);
                            try {
                                fileInputStream.close();
                                return bArr3;
                            } catch (IOException e13) {
                                e12 = e13;
                                e12.printStackTrace();
                                return bArr3;
                            }
                        } catch (FileNotFoundException e14) {
                            e11 = e14;
                            byte[] bArr5 = bArr3;
                            fileInputStream3 = fileInputStream;
                            bArr2 = bArr5;
                            e11.printStackTrace();
                            JL_Log.w(f23477a, "readFileData", "file not found");
                            if (fileInputStream3 == null) {
                                return bArr2;
                            }
                            try {
                                fileInputStream3.close();
                                return bArr2;
                            } catch (IOException e15) {
                                bArr3 = bArr2;
                                e12 = e15;
                                e12.printStackTrace();
                                return bArr3;
                            }
                        } catch (IOException e16) {
                            e10 = e16;
                            byte[] bArr6 = bArr3;
                            fileInputStream2 = fileInputStream;
                            bArr = bArr6;
                            e10.printStackTrace();
                            JL_Log.w(f23477a, "readFileData", "error : " + e10.getMessage());
                            if (fileInputStream2 == null) {
                                return bArr;
                            }
                            try {
                                fileInputStream2.close();
                                return bArr;
                            } catch (IOException e17) {
                                e17.printStackTrace();
                                return bArr;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e18) {
                                    e18.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException e19) {
                        e11 = e19;
                        bArr2 = null;
                    } catch (IOException e20) {
                        e10 = e20;
                        bArr = null;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        }
        JL_Log.w(f23477a, "readFileData", "file path not exist.");
        return null;
    }
}
