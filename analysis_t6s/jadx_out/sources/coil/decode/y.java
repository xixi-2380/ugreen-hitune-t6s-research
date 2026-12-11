package coil.decode;

import java.io.File;
import kotlin.jvm.internal.Lambda;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f14242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14243b;
    public BufferedSource c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lambda f14244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Path f14245e;

    /* JADX WARN: Multi-variable type inference failed */
    public y(BufferedSource bufferedSource, p051dc.a aVar, w wVar) {
        this.f14242a = wVar;
        this.c = bufferedSource;
        this.f14244d = (Lambda) aVar;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [dc.a, java.lang.Object, kotlin.jvm.internal.Lambda] */
    @Override // coil.decode.v
    public final synchronized Path a() {
        Throwable th;
        Long lValueOf;
        try {
            if (this.f14243b) {
                throw new IllegalStateException("closed");
            }
            Path path = this.f14245e;
            if (path != null) {
                return path;
            }
            ?? r3 = this.f14244d;
            kotlin.jvm.internal.h.d(r3);
            File file = (File) r3.invoke();
            if (!file.isDirectory()) {
                throw new IllegalStateException("cacheDirectory must be a directory.");
            }
            Path path2 = Path.Companion.get$default(Path.INSTANCE, File.createTempFile("tmp", null, file), false, 1, (Object) null);
            BufferedSink bufferedSinkBuffer = Okio.buffer(FileSystem.SYSTEM.sink(path2, false));
            try {
                BufferedSource bufferedSource = this.c;
                kotlin.jvm.internal.h.d(bufferedSource);
                lValueOf = Long.valueOf(bufferedSinkBuffer.writeAll(bufferedSource));
                try {
                    bufferedSinkBuffer.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th4) {
                        kotlin.d.a(th3, th4);
                    }
                }
                th = th3;
                lValueOf = null;
            }
            if (th != null) {
                throw th;
            }
            kotlin.jvm.internal.h.d(lValueOf);
            this.c = null;
            this.f14245e = path2;
            this.f14244d = null;
            return path2;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    @Override // coil.decode.v
    public final synchronized Path c() {
        if (this.f14243b) {
            throw new IllegalStateException("closed");
        }
        return this.f14245e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f14243b = true;
            BufferedSource bufferedSource = this.c;
            if (bufferedSource != null) {
                coil.util.k.a(bufferedSource);
            }
            Path path = this.f14245e;
            if (path != null) {
                FileSystem.SYSTEM.delete(path);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // coil.decode.v
    public final w d() {
        return this.f14242a;
    }

    @Override // coil.decode.v
    public final synchronized BufferedSource l() {
        if (this.f14243b) {
            throw new IllegalStateException("closed");
        }
        BufferedSource bufferedSource = this.c;
        if (bufferedSource != null) {
            return bufferedSource;
        }
        FileSystem fileSystem = FileSystem.SYSTEM;
        Path path = this.f14245e;
        kotlin.jvm.internal.h.d(path);
        BufferedSource bufferedSourceBuffer = Okio.buffer(fileSystem.source(path));
        this.c = bufferedSourceBuffer;
        return bufferedSourceBuffer;
    }
}
