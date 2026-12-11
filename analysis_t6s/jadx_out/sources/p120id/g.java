package p120id;

import java.io.IOException;
import java.io.StringWriter;
import org.apache.commons.lang3.Range;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31178b = true;
    public final Range c;

    public g(int i3, int i10) {
        this.c = Range.between(Integer.valueOf(i3), Integer.valueOf(i10));
    }

    @Override // p120id.c
    public final boolean b(int i3, StringWriter stringWriter) throws IOException {
        if (this.f31178b != this.c.contains(Integer.valueOf(i3))) {
            return false;
        }
        stringWriter.write("&#");
        stringWriter.write(Integer.toString(i3, 10));
        stringWriter.write(59);
        return true;
    }
}
