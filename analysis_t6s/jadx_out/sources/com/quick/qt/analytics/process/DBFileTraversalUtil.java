package com.quick.qt.analytics.process;

import android.text.TextUtils;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.utils.FileLockCallback;
import com.quick.qt.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DBFileTraversalUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ExecutorService f24569a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static FileLockUtil f24570b = new FileLockUtil();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a {
        void a();
    }

    public static void traverseDBFiles(final String str, final FileLockCallback fileLockCallback, final a aVar) {
        final File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            f24569a.execute(new Runnable() { // from class: com.quick.qt.analytics.process.DBFileTraversalUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String prefix4DBPath = UMConfigure.getDBPathAdapter().getPrefix4DBPath();
                        if (TextUtils.isEmpty(prefix4DBPath)) {
                            prefix4DBPath = com.quick.qt.analytics.process.a.c;
                        }
                        for (File file2 : file.listFiles()) {
                            String name = file2.getName();
                            if (name.endsWith(com.quick.qt.analytics.process.a.f24591e) && name.startsWith(prefix4DBPath) && name.indexOf(com.quick.qt.analytics.process.a.c) >= 0) {
                                DBFileTraversalUtil.f24570b.doFileOperateion(file2, fileLockCallback);
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> file: " + file2.getName());
                            }
                        }
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.a();
                        }
                    } catch (Throwable th) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "读取 子进程db文件：" + str + " 失败");
                        th.printStackTrace();
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> end *** ");
                }
            });
        }
    }
}
