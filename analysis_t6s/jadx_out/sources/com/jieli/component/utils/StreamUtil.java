package com.jieli.component.utils;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class StreamUtil {
    public static void closeStream(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public static FileInputStream getFileInputStream(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("输入路径不能为空");
        }
        File file = new File(str);
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return getFileInputStream(file);
    }

    public static long readInputStreamLen(InputStream inputStream) {
        int iAvailable;
        if (inputStream == null) {
            return -1L;
        }
        try {
            iAvailable = inputStream.available();
        } catch (IOException e10) {
            e10.printStackTrace();
            iAvailable = -1;
        }
        return iAvailable;
    }

    public static FileInputStream getFileInputStream(File file) {
        if (!file.isDirectory()) {
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
                return new FileInputStream(file);
            } catch (IOException e10) {
                e10.printStackTrace();
                return null;
            }
        }
        throw new RuntimeException("输入路径不能为文件夹路径");
    }
}
