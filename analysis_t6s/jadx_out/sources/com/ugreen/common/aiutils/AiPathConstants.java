package com.ugreen.common.aiutils;

import android.content.Context;
import com.quick.qt.analytics.pro.j;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/ugreen/common/aiutils/AiPathConstants;", "", "<init>", "()V", "DIR_AI_RESOURCE", "", "DIR_AI_TEMP", "getLanguagePackParentDir", j.al, "Landroid/content/Context;", "getZipTempDir", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AiPathConstants {
    public static final String DIR_AI_RESOURCE = "ugreenai";
    public static final String DIR_AI_TEMP = "ugreenai_temp";
    public static final AiPathConstants INSTANCE = new AiPathConstants();

    private AiPathConstants() {
    }

    public final String getLanguagePackParentDir(Context context) {
        String absolutePath;
        h.g(context, "context");
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null || (absolutePath = externalFilesDir.getAbsolutePath()) == null) {
            absolutePath = context.getFilesDir().getAbsolutePath();
        }
        File file = new File(absolutePath, DIR_AI_RESOURCE);
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath2 = file.getAbsolutePath();
        h.f(absolutePath2, "getAbsolutePath(...)");
        return absolutePath2;
    }

    public final String getZipTempDir(Context context) {
        String absolutePath;
        h.g(context, "context");
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null || (absolutePath = externalFilesDir.getAbsolutePath()) == null) {
            absolutePath = context.getFilesDir().getAbsolutePath();
        }
        File file = new File(absolutePath, DIR_AI_TEMP);
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath2 = file.getAbsolutePath();
        h.f(absolutePath2, "getAbsolutePath(...)");
        return absolutePath2;
    }
}
