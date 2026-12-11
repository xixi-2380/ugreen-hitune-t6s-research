package B4;

import C4.G;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RandomAccessFile f297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f300h;

    @Override // B4.l
    public final void close() {
        this.f298f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f297e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f297e = null;
                if (this.f300h) {
                    this.f300h = false;
                    l();
                }
            } catch (IOException e10) {
                throw new FileDataSource$FileDataSourceException(e10, 2000);
            }
        } catch (Throwable th) {
            this.f297e = null;
            if (this.f300h) {
                this.f300h = false;
                l();
            }
            throw th;
        }
    }

    @Override // B4.l
    public final Uri getUri() {
        return this.f298f;
    }

    @Override // B4.l
    public final long h(m mVar) throws FileDataSource$FileDataSourceException {
        Uri uri = mVar.f247a;
        long j = mVar.f250e;
        this.f298f = uri;
        n();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f297e = randomAccessFile;
            try {
                randomAccessFile.seek(j);
                long length = mVar.f251f;
                if (length == -1) {
                    length = this.f297e.length() - j;
                }
                this.f299g = length;
                if (length < 0) {
                    throw new FileDataSource$FileDataSourceException(null, null, 2008);
                }
                this.f300h = true;
                p(mVar);
                return this.f299g;
            } catch (IOException e10) {
                throw new FileDataSource$FileDataSourceException(e10, 2000);
            }
        } catch (FileNotFoundException e11) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSource$FileDataSourceException(e11, (G.f575a < 21 || !t.b(e11.getCause())) ? 2005 : 2006);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sbO = androidx.media3.common.d.o("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbO.append(fragment);
            throw new FileDataSource$FileDataSourceException(sbO.toString(), e11, 1004);
        } catch (SecurityException e12) {
            throw new FileDataSource$FileDataSourceException(e12, 2006);
        } catch (RuntimeException e13) {
            throw new FileDataSource$FileDataSourceException(e13, 2000);
        }
    }

    @Override // B4.i
    public final int read(byte[] bArr, int i3, int i10) throws FileDataSource$FileDataSourceException {
        if (i10 == 0) {
            return 0;
        }
        long j = this.f299g;
        if (j == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f297e;
            int i11 = G.f575a;
            int i12 = randomAccessFile.read(bArr, i3, (int) Math.min(j, i10));
            if (i12 > 0) {
                this.f299g -= (long) i12;
                k(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new FileDataSource$FileDataSourceException(e10, 2000);
        }
    }
}
