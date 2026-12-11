package kotlin.io.path;

import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g extends com.bumptech.glide.c {
    public static final FileVisitResult W(ArrayList arrayList, o oVar, Path path, Path path2, Path path3, o oVar2, Path path4) {
        try {
            if (!arrayList.isEmpty()) {
                X(path4);
                Object objK0 = s.K0(arrayList);
                h.f(objK0, "last(...)");
                Path path5 = (Path) objK0;
                if (!Files.isSymbolicLink(path4) && Files.isSameFile(path4, path5)) {
                    throw new FileSystemLoopException(path4.toString());
                }
            }
            int i3 = f.f33885a[((CopyActionResult) oVar.invoke(a.f33882a, path4, Y(path, path2, path3, path4))).ordinal()];
            if (i3 == 1) {
                return FileVisitResult.CONTINUE;
            }
            if (i3 == 2) {
                return FileVisitResult.TERMINATE;
            }
            if (i3 == 3) {
                return FileVisitResult.SKIP_SUBTREE;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e10) {
            return Z(oVar2, path, path2, path3, path4, e10);
        }
    }

    public static final void X(Path path) throws IllegalFileNameException {
        h.g(path, "<this>");
        Path fileName = path.getFileName();
        String string = fileName != null ? fileName.toString() : null;
        if (string == null) {
            string = "";
        }
        int iHashCode = string.hashCode();
        if (iHashCode != 46) {
            if (iHashCode != 1518) {
                if (iHashCode != 45679) {
                    if (iHashCode != 45724) {
                        if (iHashCode != 1472) {
                            if (iHashCode != 1473 || !string.equals("./")) {
                                return;
                            }
                        } else if (!string.equals("..")) {
                            return;
                        }
                    } else if (!string.equals("..\\")) {
                        return;
                    }
                } else if (!string.equals("../")) {
                    return;
                }
            } else if (!string.equals(".\\")) {
                return;
            }
        } else if (!string.equals(".")) {
            return;
        }
        throw new IllegalFileNameException(path);
    }

    public static final Path Y(Path base, Path path, Path path2, Path path3) throws IllegalFileNameException {
        h.g(base, "base");
        try {
            Path pathResolve = path.resolve(d.a(path3, base).toString());
            if (pathResolve.normalize().startsWith(path2)) {
                return pathResolve;
            }
            throw new IllegalFileNameException(path3, pathResolve, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(e10.getMessage() + "\nthis path: " + path3 + "\nbase path: " + base, e10);
        }
    }

    public static final FileVisitResult Z(o oVar, Path path, Path path2, Path path3, Path path4, Exception exc) {
        int i3 = f.f33886b[((OnErrorResult) oVar.invoke(path4, Y(path, path2, path3, path4), exc)).ordinal()];
        if (i3 == 1) {
            return FileVisitResult.TERMINATE;
        }
        if (i3 == 2) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
