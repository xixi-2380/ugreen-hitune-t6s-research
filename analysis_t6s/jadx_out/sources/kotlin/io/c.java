package kotlin.io;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33871b;
    public File[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33873e;

    @Override // kotlin.io.h
    public final File a() {
        boolean z10 = this.f33873e;
        File file = this.f33879a;
        if (!z10 && this.c == null) {
            File[] fileArrListFiles = file.listFiles();
            this.c = fileArrListFiles;
            if (fileArrListFiles == null) {
                this.f33873e = true;
            }
        }
        File[] fileArr = this.c;
        if (fileArr == null || this.f33872d >= fileArr.length) {
            if (this.f33871b) {
                return null;
            }
            this.f33871b = true;
            return file;
        }
        kotlin.jvm.internal.h.d(fileArr);
        int i3 = this.f33872d;
        this.f33872d = i3 + 1;
        return fileArr[i3];
    }
}
