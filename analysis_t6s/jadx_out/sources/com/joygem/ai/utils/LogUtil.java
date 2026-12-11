package com.joygem.ai.utils;

import R5.a;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.load.resource.bitmap.C1041c;
import com.doubaosdk.doubaoagentsdk.callback.OnLogPrintListener;
import com.joygem.ai.JoyGemOperate;
import com.quick.qt.analytics.autotrack.r;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.j;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.c;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/joygem/ai/utils/LogUtil;", "", "<init>", "()V", "Landroid/content/Context;", j.al, "", "getLocalLogPath", "(Landroid/content/Context;)Ljava/lang/String;", MapBundleKey.MapObjKey.OBJ_LEVEL, "tag", "message", "Lkotlin/m;", "writeToFile", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/joygem/ai/utils/LogType;", "logType", "logFilePath", "init", "(Landroid/content/Context;Lcom/joygem/ai/utils/LogType;Ljava/lang/String;)V", LinkFormat.DOMAIN, "(Ljava/lang/String;Ljava/lang/String;)V", az.aC, "w", "e", "", "isWriteFile", "Z", "isPrint", "Ljava/io/File;", "logFile", "Ljava/io/File;", "Lcom/doubaosdk/doubaoagentsdk/callback/OnLogPrintListener;", "onLogPrintListener", "Lcom/doubaosdk/doubaoagentsdk/callback/OnLogPrintListener;", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LogUtil {
    private static boolean isPrint;
    private static boolean isWriteFile;
    private static File logFile;
    public static final LogUtil INSTANCE = new LogUtil();
    private static final OnLogPrintListener onLogPrintListener = new C1041c(28);

    private LogUtil() {
    }

    private final String getLocalLogPath(Context context) throws IOException {
        String str = context.getExternalFilesDir(null) + "/startburstsdk_log/log/";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str, "joygem_log.txt");
        if (!file2.exists()) {
            file2.createNewFile();
        }
        String path = file2.getPath();
        h.f(path, "getPath(...)");
        return path;
    }

    public static /* synthetic */ void init$default(LogUtil logUtil, Context context, LogType logType, String str, int i3, Object obj) throws IOException {
        if ((i3 & 2) != 0) {
            logType = LogType.CLOSE;
        }
        logUtil.init(context, logType, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLogPrintListener$lambda$1(String str, String str2) throws IOException {
        LogUtil logUtil = INSTANCE;
        h.d(str);
        h.d(str2);
        logUtil.writeToFile("DEBUG", str, str2);
    }

    private final void writeToFile(String level, String tag, String message) throws IOException {
        File file = logFile;
        if (file != null) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                File file2 = logFile;
                h.d(file2);
                File parentFile2 = file2.getParentFile();
                if (parentFile2 != null) {
                    parentFile2.mkdirs();
                }
            }
            File file3 = logFile;
            h.d(file3);
            if (!file3.exists()) {
                File file4 = logFile;
                h.d(file4);
                file4.createNewFile();
            }
            String strS0 = x.s0(message, JoyGemOperate.INSTANCE.getProjectId(), WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD);
            String str = new SimpleDateFormat(r.f23799b, Locale.getDefault()).format(new Date()) + ' ' + level + '/' + tag + ": " + strS0 + '\n';
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            try {
                byte[] bytes = str.getBytes(c.f35000a);
                h.f(bytes, "getBytes(...)");
                fileOutputStream.write(bytes);
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a.k(fileOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    public final void d(String tag, String message) throws IOException {
        h.g(tag, "tag");
        h.g(message, "message");
        if (isWriteFile) {
            writeToFile("DEBUG", tag, message);
        }
        if (isPrint) {
            Log.d(tag, message);
        }
    }

    public final void e(String tag, String message) throws IOException {
        h.g(tag, "tag");
        h.g(message, "message");
        if (isWriteFile) {
            writeToFile("ERROR", tag, message);
        }
        if (isPrint) {
            Log.e(tag, message);
        }
    }

    public final void i(String tag, String message) throws IOException {
        h.g(tag, "tag");
        h.g(message, "message");
        if (isWriteFile) {
            writeToFile("INFO", tag, message);
        }
        if (isPrint) {
            Log.i(tag, message);
        }
    }

    public final void init(Context context, LogType logType, String logFilePath) throws IOException {
        File parentFile;
        h.g(context, "context");
        h.g(logType, "logType");
        h.g(logFilePath, "logFilePath");
        LogType logType2 = LogType.ALL;
        boolean z10 = logType == logType2 || logType == LogType.SIMPLE;
        isWriteFile = z10;
        isPrint = logType == logType2;
        if (z10) {
            if (TextUtils.isEmpty(logFilePath)) {
                logFilePath = getLocalLogPath(context);
            }
            p169n2.a.c = "";
            p169n2.a.f36109d = onLogPrintListener;
            File file = new File(logFilePath);
            File parentFile2 = file.getParentFile();
            if (parentFile2 != null && !parentFile2.exists() && (parentFile = file.getParentFile()) != null) {
                parentFile.mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            logFile = file;
        }
    }

    public final void w(String tag, String message) throws IOException {
        h.g(tag, "tag");
        h.g(message, "message");
        if (isWriteFile) {
            writeToFile("WARN", tag, message);
        }
        if (isPrint) {
            Log.w(tag, message);
        }
    }
}
