package com.aliyun.alink.linksdk.tmp.utils;

import android.content.Context;
import android.os.Environment;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tools.ALog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DiskUtil {
    private static final String TAG = "[Tmp]DiskUtil";

    public static String getDiskCacheDir(Context context) {
        return ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? context.getExternalCacheDir().getPath() : context.getCacheDir().getPath();
    }

    public static File getDiskCacheDirWithAppend(Context context, String str) {
        return new File(d1.p(File.separator, str, o.w(getDiskCacheDir(context))));
    }

    public static String readFully(Reader reader) throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            while (true) {
                int i3 = reader.read(cArr);
                if (i3 == -1) {
                    return stringWriter.toString();
                }
                stringWriter.write(cArr, 0, i3);
            }
        } finally {
            reader.close();
        }
    }

    public static String readFully(InputStream inputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 != -1) {
                    byteArrayOutputStream.write(bArr, 0, i3);
                } else {
                    String string = byteArrayOutputStream.toString("UTF-8");
                    try {
                        return string;
                    } catch (Exception e10) {
                        return string;
                    }
                }
                try {
                    inputStream.close();
                } catch (Exception e11) {
                    d.w(e11, new StringBuilder("readFully close:"), TAG);
                }
            }
        } catch (Exception e12) {
            ALog.e(TAG, "readFully InputStream:" + e12.toString());
            try {
                return null;
            } catch (Exception e13) {
                return null;
            }
        } finally {
            inputStream.close();
        }
    }
}
