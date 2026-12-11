package p079fd;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30416b;
    public final int c;

    public g(int i3, int i10) {
        this.f30416b = i3;
        this.c = i10;
    }

    @Override // p079fd.c
    public final boolean b(int i3, StringWriter stringWriter) throws IOException {
        if (i3 < this.f30416b || i3 > this.c) {
            return false;
        }
        stringWriter.write("&#");
        stringWriter.write(Integer.toString(i3, 10));
        stringWriter.write(59);
        return true;
    }
}
