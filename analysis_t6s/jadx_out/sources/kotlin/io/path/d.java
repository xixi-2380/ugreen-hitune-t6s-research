package kotlin.io.path;

import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Path f33883a = Paths.get("", new String[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Path f33884b = Paths.get("..", new String[0]);

    public static Path a(Path path, Path base) {
        Path path2;
        h.g(base, "base");
        Path pathNormalize = base.normalize();
        Path pathNormalize2 = path.normalize();
        Path pathRelativize = pathNormalize.relativize(pathNormalize2);
        int iMin = Math.min(pathNormalize.getNameCount(), pathNormalize2.getNameCount());
        for (int i3 = 0; i3 < iMin; i3++) {
            Path name = pathNormalize.getName(i3);
            Path path3 = f33884b;
            if (!h.b(name, path3)) {
                break;
            }
            if (!h.b(pathNormalize2.getName(i3), path3)) {
                throw new IllegalArgumentException("Unable to compute relative path");
            }
        }
        if (pathNormalize2.equals(pathNormalize) || !pathNormalize.equals(f33883a)) {
            path2 = pathNormalize2;
            String string = pathRelativize.toString();
            String separator = pathRelativize.getFileSystem().getSeparator();
            h.f(separator, "getSeparator(...)");
            path2 = x.m0(string, separator, false) ? pathRelativize.getFileSystem().getPath(q.C0(pathRelativize.getFileSystem().getSeparator().length(), string), new String[0]) : pathRelativize;
        }
        path2 = pathNormalize2;
        h.d(path2);
        return path2;
    }
}
