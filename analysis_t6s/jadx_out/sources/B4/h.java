package B4;

import C4.G;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ContentResolver f238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AssetFileDescriptor f240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FileInputStream f241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f242i;
    public boolean j;

    public h(Context context) {
        super(false);
        this.f238e = context.getContentResolver();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // B4.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r5 = this;
            r0 = 0
            r5.f239f = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.f241h     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            if (r3 == 0) goto L12
            r3.close()     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            goto L12
        Le:
            r3 = move-exception
            goto L44
        L10:
            r3 = move-exception
            goto L3e
        L12:
            r5.f241h = r0
            android.content.res.AssetFileDescriptor r3 = r5.f240g     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            if (r3 == 0) goto L20
            r3.close()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            goto L20
        L1c:
            r1 = move-exception
            goto L32
        L1e:
            r3 = move-exception
            goto L2c
        L20:
            r5.f240g = r0
            boolean r0 = r5.j
            if (r0 == 0) goto L2b
            r5.j = r2
            r5.l()
        L2b:
            return
        L2c:
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r4 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.f240g = r0
            boolean r0 = r5.j
            if (r0 == 0) goto L3d
            r5.j = r2
            r5.l()
        L3d:
            throw r1
        L3e:
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r4 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> Le
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.f241h = r0
            android.content.res.AssetFileDescriptor r4 = r5.f240g     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            if (r4 == 0) goto L52
            r4.close()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            goto L52
        L4e:
            r1 = move-exception
            goto L64
        L50:
            r3 = move-exception
            goto L5e
        L52:
            r5.f240g = r0
            boolean r0 = r5.j
            if (r0 == 0) goto L5d
            r5.j = r2
            r5.l()
        L5d:
            throw r3
        L5e:
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r4 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.f240g = r0
            boolean r0 = r5.j
            if (r0 == 0) goto L6f
            r5.j = r2
            r5.l()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: B4.h.close():void");
    }

    @Override // B4.l
    public final Uri getUri() {
        return this.f239f;
    }

    @Override // B4.l
    public final long h(m mVar) throws ContentDataSource$ContentDataSourceException {
        try {
            Uri uri = mVar.f247a;
            long j = mVar.f251f;
            long j2 = mVar.f250e;
            this.f239f = uri;
            n();
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f238e.openAssetFileDescriptor(uri, "r");
            this.f240g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
                sb2.append("Could not open file descriptor for: ");
                sb2.append(strValueOf);
                throw new ContentDataSource$ContentDataSourceException(new IOException(sb2.toString()), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f241h = fileInputStream;
            if (length != -1 && j2 > length) {
                throw new ContentDataSource$ContentDataSourceException(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(startOffset + j2) - startOffset;
            if (jSkip != j2) {
                throw new ContentDataSource$ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f242i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f242i = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSource$ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j3 = length - jSkip;
                this.f242i = j3;
                if (j3 < 0) {
                    throw new ContentDataSource$ContentDataSourceException(null, 2008);
                }
            }
            if (j != -1) {
                long j9 = this.f242i;
                this.f242i = j9 == -1 ? j : Math.min(j9, j);
            }
            this.j = true;
            p(mVar);
            return j != -1 ? j : this.f242i;
        } catch (ContentDataSource$ContentDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new ContentDataSource$ContentDataSourceException(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // B4.i
    public final int read(byte[] bArr, int i3, int i10) throws ContentDataSource$ContentDataSourceException {
        if (i10 == 0) {
            return 0;
        }
        long j = this.f242i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i10 = (int) Math.min(j, i10);
            } catch (IOException e10) {
                throw new ContentDataSource$ContentDataSourceException(e10, 2000);
            }
        }
        FileInputStream fileInputStream = this.f241h;
        int i11 = G.f575a;
        int i12 = fileInputStream.read(bArr, i3, i10);
        if (i12 == -1) {
            return -1;
        }
        long j2 = this.f242i;
        if (j2 != -1) {
            this.f242i = j2 - ((long) i12);
        }
        k(i12);
        return i12;
    }
}
