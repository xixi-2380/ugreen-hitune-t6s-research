package coil.disk;

import kotlinx.coroutines.AbstractC2133w;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileSystem f14280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f14281b;

    public i(long j, AbstractC2133w abstractC2133w, FileSystem fileSystem, Path path) {
        this.f14280a = fileSystem;
        this.f14281b = new f(j, abstractC2133w, fileSystem, path);
    }
}
