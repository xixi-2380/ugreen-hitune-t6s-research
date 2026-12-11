package com.tencent.bugly.crashreport.crash.jni;

import com.facebook.hermes.intl.Constants;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.at;
import com.tencent.bugly.proguard.be;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeCrashHandler f26349a;

    public a(NativeCrashHandler nativeCrashHandler) {
        this.f26349a = nativeCrashHandler;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        File[] fileArr;
        NativeCrashHandler nativeCrashHandler = this.f26349a;
        int i3 = 0;
        if (!ap.a(nativeCrashHandler.f26341d, "native_record_lock")) {
            al.a("[Native] Failed to lock file for handling native crash record.", new Object[0]);
            return;
        }
        if (!NativeCrashHandler.f26340n) {
            nativeCrashHandler.a(999, Constants.CASEFIRST_FALSE);
        }
        CrashDetailBean crashDetailBeanA = be.a(nativeCrashHandler.f26341d, NativeCrashHandler.f26338a, nativeCrashHandler.f26344g);
        if (crashDetailBeanA != null) {
            al.a("[Native] Get crash from native record.", new Object[0]);
            if (!nativeCrashHandler.f26348m.a(crashDetailBeanA, true)) {
                nativeCrashHandler.f26348m.b(crashDetailBeanA, false);
            }
            be.a(false, NativeCrashHandler.f26338a);
        }
        long jB = ap.b() - at.j;
        long jB2 = ap.b() + 86400000;
        File file = new File(NativeCrashHandler.f26338a);
        if (file.exists() && file.isDirectory()) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    Arrays.sort(fileArrListFiles, new P0.a(14));
                    int length = fileArrListFiles.length;
                    long length2 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    while (i3 < length) {
                        File file2 = fileArrListFiles[i3];
                        long jLastModified = file2.lastModified();
                        length2 += file2.length();
                        if (jLastModified < jB || jLastModified >= jB2 || length2 >= at.f26513i) {
                            fileArr = fileArrListFiles;
                            al.a("[Native] Delete record file: %s", file2.getAbsolutePath());
                            i10++;
                            if (file2.delete()) {
                                i11++;
                            }
                        } else {
                            fileArr = fileArrListFiles;
                        }
                        i3++;
                        fileArrListFiles = fileArr;
                    }
                    al.c("[Native] Number of record files overdue: %d, has deleted: %d", Integer.valueOf(i10), Integer.valueOf(i11));
                }
            } catch (Throwable th) {
                al.a(th);
            }
        }
        ap.b(nativeCrashHandler.f26341d, "native_record_lock");
    }
}
