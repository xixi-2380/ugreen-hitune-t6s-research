package p168n1;

import coil.request.m;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36106a;

    public a(boolean z10) {
        this.f36106a = z10;
    }

    @Override // p168n1.b
    public final String a(Object obj, m mVar) {
        File file = (File) obj;
        if (!this.f36106a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
