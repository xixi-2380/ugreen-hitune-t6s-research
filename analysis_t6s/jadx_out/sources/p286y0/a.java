package p286y0;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends MediaDataSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f39107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f39108b;

    public a(g gVar) {
        this.f39108b = gVar;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i3, int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j2 = this.f39107a;
            g gVar = this.f39108b;
            if (j2 != j) {
                if (j2 >= 0 && j >= j2 + ((long) gVar.f39109a.available())) {
                    return -1;
                }
                gVar.c(j);
                this.f39107a = j;
            }
            if (i10 > gVar.f39109a.available()) {
                i10 = gVar.f39109a.available();
            }
            int i11 = gVar.read(bArr, i3, i10);
            if (i11 >= 0) {
                this.f39107a += (long) i11;
                return i11;
            }
        } catch (IOException unused) {
        }
        this.f39107a = -1L;
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
