package com.ugreen.download;

import android.util.Log;
import androidx.compose.foundation.text.o;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.io.j;
import kotlin.text.q;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f28202a = new d();

    public static void a(String resourcePath, List resourceFiles) {
        kotlin.jvm.internal.h.g(resourcePath, "resourcePath");
        kotlin.jvm.internal.h.g(resourceFiles, "resourceFiles");
        if (resourcePath.length() == 0) {
            Log.e("FileTool", "resourcePath 为空，无法删除");
            return;
        }
        if (resourceFiles.isEmpty()) {
            Log.d("FileTool", "resourceFiles 为空，无需删除");
            return;
        }
        h.c("开始精确删除资源文件, resourcePath: " + resourcePath + ", 文件数量: " + resourceFiles.size(), "FileTool");
        Iterator it = resourceFiles.iterator();
        int i3 = 0;
        int i10 = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!q.N0(str)) {
                String separator = File.separator;
                kotlin.jvm.internal.h.f(separator, "separator");
                String strConcat = x.m0(resourcePath, separator, false) ? resourcePath.concat(str) : o.o(resourcePath, separator, str);
                try {
                    File file = new File(strConcat);
                    if (!file.exists()) {
                        h.c("文件不存在，跳过: " + strConcat, "FileTool");
                    } else if (j.G0(file)) {
                        i3++;
                        h.c("删除成功: " + strConcat, "FileTool");
                    } else {
                        i10++;
                        h.e("删除失败: " + strConcat, "FileTool");
                    }
                } catch (Exception e10) {
                    i10++;
                    h.e("删除异常: " + strConcat + ", " + e10.getMessage(), "FileTool");
                    e10.printStackTrace();
                }
            }
        }
        h.c("精确删除完成, 成功: " + i3 + ", 失败: " + i10, "FileTool");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00db, code lost:
    
        if (kotlinx.coroutines.D.N(r1, r2, r9) == r10) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.ugreen.download.d] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.ugreen.download.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.ugreen.download.f] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r15, java.lang.String r16, java.lang.String r17, long r18, okhttp3.ResponseBody r20, java.lang.String r21, com.ugreen.download.f r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.download.d.b(java.lang.String, java.lang.String, java.lang.String, long, okhttp3.ResponseBody, java.lang.String, com.ugreen.download.f, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00da A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:30:0x00d1, B:32:0x00da, B:34:0x00f3, B:43:0x0159, B:45:0x0168, B:47:0x016f, B:51:0x01ae), top: B:62:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f3 A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:30:0x00d1, B:32:0x00da, B:34:0x00f3, B:43:0x0159, B:45:0x0168, B:47:0x016f, B:51:0x01ae), top: B:62:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0133  */
    /* JADX WARN: Code duplicated, block: B:37:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0135 -> B:38:0x0141). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x014a -> B:39:0x0143). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(long r29, okhttp3.ResponseBody r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, com.ugreen.download.f r35, kotlin.coroutines.jvm.internal.ContinuationImpl r36) {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.download.d.c(long, okhttp3.ResponseBody, java.lang.String, java.lang.String, java.lang.String, com.ugreen.download.f, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
