package coil.decode;

import java.io.Closeable;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f14225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileSystem f14226b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Closeable f14227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BufferedSource f14229f;

    public o(Path path, FileSystem fileSystem, String str, Closeable closeable) {
        this.f14225a = path;
        this.f14226b = fileSystem;
        this.c = str;
        this.f14227d = closeable;
    }

    @Override // coil.decode.v
    public final synchronized Path a() {
        if (this.f14228e) {
            throw new IllegalStateException("closed");
        }
        return this.f14225a;
    }

    @Override // coil.decode.v
    public final Path c() {
        return a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f14228e = true;
            BufferedSource bufferedSource = this.f14229f;
            if (bufferedSource != null) {
                coil.util.k.a(bufferedSource);
            }
            Closeable closeable = this.f14227d;
            if (closeable != null) {
                coil.util.k.a(closeable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // coil.decode.v
    public final w d() {
        return null;
    }

    @Override // coil.decode.v
    public final synchronized BufferedSource l() {
        if (this.f14228e) {
            throw new IllegalStateException("closed");
        }
        BufferedSource bufferedSource = this.f14229f;
        if (bufferedSource != null) {
            return bufferedSource;
        }
        BufferedSource bufferedSourceBuffer = Okio.buffer(this.f14226b.source(this.f14225a));
        this.f14229f = bufferedSourceBuffer;
        return bufferedSourceBuffer;
    }
}
