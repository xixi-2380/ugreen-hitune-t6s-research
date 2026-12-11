package p181o2;

import java.io.File;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f36233a;

    public a(File file) {
        this.f36233a = file;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        return h.b(this.f36233a, ((a) obj).f36233a);
    }

    public final int hashCode() {
        return this.f36233a.hashCode();
    }
}
