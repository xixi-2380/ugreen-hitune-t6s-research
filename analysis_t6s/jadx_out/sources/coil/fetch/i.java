package coil.fetch;

import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import coil.decode.o;
import java.io.File;
import kotlin.coroutines.Continuation;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f14299a;

    public i(File file) {
        this.f14299a = file;
    }

    @Override // coil.fetch.h
    public final Object a(Continuation continuation) {
        Path.Companion companion = Path.INSTANCE;
        File file = this.f14299a;
        return new l(new o(Path.Companion.get$default(companion, file, false, 1, (Object) null), FileSystem.SYSTEM, null, null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(kotlin.io.j.H0(file)), DataSource.DISK);
    }
}
