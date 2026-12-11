package coil.disk;

import android.os.StatFs;
import java.io.File;
import kotlinx.coroutines.L;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Path f14248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileSystem f14249b = FileSystem.SYSTEM;
    public double c = 0.02d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f14250d = 10485760;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f14251e = 262144000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Zc.d f14252f = L.f35055b;

    public final i a() {
        long jR;
        Path path = this.f14248a;
        if (path == null) {
            throw new IllegalStateException("directory == null");
        }
        if (this.c > 0.0d) {
            try {
                File file = path.toFile();
                file.mkdir();
                StatFs statFs = new StatFs(file.getAbsolutePath());
                jR = p000a.a.r((long) (this.c * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), this.f14250d, this.f14251e);
            } catch (Exception unused) {
                jR = this.f14250d;
            }
        } else {
            jR = 0;
        }
        return new i(jR, this.f14252f, this.f14249b, path);
    }
}
