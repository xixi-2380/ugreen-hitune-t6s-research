package kotlin.io;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33875b;
    public File[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33876d;

    @Override // kotlin.io.h
    public final File a() {
        boolean z10 = this.f33875b;
        File file = this.f33879a;
        if (!z10) {
            this.f33875b = true;
            return file;
        }
        File[] fileArr = this.c;
        if (fileArr != null && this.f33876d >= fileArr.length) {
            return null;
        }
        if (fileArr == null) {
            File[] fileArrListFiles = file.listFiles();
            this.c = fileArrListFiles;
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return null;
            }
        }
        File[] fileArr2 = this.c;
        kotlin.jvm.internal.h.d(fileArr2);
        int i3 = this.f33876d;
        this.f33876d = i3 + 1;
        return fileArr2[i3];
    }
}
