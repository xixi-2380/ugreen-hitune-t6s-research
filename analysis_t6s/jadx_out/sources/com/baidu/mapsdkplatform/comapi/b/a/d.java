package com.baidu.mapsdkplatform.comapi.b.a;

import com.baidu.mapsdkplatform.comapi.util.h;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f18076a;

    public d(c cVar) {
        this.f18076a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        File[] fileArrListFiles;
        if (h.a().b() == null) {
            return;
        }
        File file = new File(c.f18072a);
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        try {
            Arrays.sort(fileArrListFiles, new e());
        } catch (Exception unused) {
        }
        int length = fileArrListFiles.length;
        if (length > 10) {
            length = 10;
        }
        for (int i3 = 0; i3 < length; i3++) {
            File file2 = fileArrListFiles[i3];
            if (!file2.isDirectory() && file2.exists() && file2.isFile() && file2.getName().contains(c.f18073b)) {
                if (file2.getName().endsWith(".txt")) {
                    this.f18076a.a(file2);
                } else if (file2.getName().endsWith(".zip") && file2.exists()) {
                    this.f18076a.a(file2);
                }
            }
        }
        if (fileArrListFiles.length > 10) {
            this.f18076a.a(fileArrListFiles);
        }
    }
}
