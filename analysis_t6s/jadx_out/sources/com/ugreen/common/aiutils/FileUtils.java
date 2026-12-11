package com.ugreen.common.aiutils;

import android.os.Environment;
import android.util.Log;
import androidx.compose.foundation.text.o;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class FileUtils {
    private static final int MAX_LOG_LENGTH = 4000;

    public static boolean deleteDirectory(String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            str = o.m(str, str2);
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        boolean zDeleteDirectory = true;
        for (File file2 : file.listFiles()) {
            if (!file2.isFile()) {
                if (file2.isDirectory() && !(zDeleteDirectory = deleteDirectory(file2.getAbsolutePath()))) {
                    break;
                }
            } else {
                zDeleteDirectory = file2.delete();
                if (!zDeleteDirectory) {
                    break;
                }
            }
        }
        if (zDeleteDirectory) {
            return file.delete();
        }
        return false;
    }

    public static String getSDPath() {
        return (Environment.getExternalStorageState().equals("mounted") ? Environment.getExternalStorageDirectory() : null).toString();
    }

    public static void longLog(String str, String str2) {
        if (str2.length() <= 4000) {
            Log.d(str, str2);
            return;
        }
        int length = str2.length() / 4000;
        int i3 = 0;
        while (i3 <= length) {
            int i10 = i3 + 1;
            int i11 = i10 * 4000;
            if (i11 >= str2.length()) {
                Log.d(str, str2.substring(i3 * 4000));
            } else {
                Log.d(str, str2.substring(i3 * 4000, i11));
            }
            i3 = i10;
        }
    }

    public static void saveToFile(String str, String str2) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            fileOutputStream.write(str2.getBytes());
            fileOutputStream.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public static void writeFile(String str, byte[] bArr) {
        boolean z10;
        try {
            File file = new File(str);
            if (file.exists()) {
                z10 = true;
            } else {
                file.createNewFile();
                z10 = false;
            }
            FileChannel channel = new FileOutputStream(str, z10).getChannel();
            channel.write(ByteBuffer.wrap(bArr));
            channel.force(true);
            channel.close();
        } catch (FileNotFoundException e10) {
            e10.printStackTrace();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }
}
