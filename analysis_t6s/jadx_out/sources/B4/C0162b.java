package B4;

import C4.G;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: B4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0162b extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AssetManager f224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InputStream f226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f228i;

    public C0162b(Context context) {
        super(false);
        this.f224e = context.getAssets();
    }

    @Override // B4.l
    public final void close() {
        this.f225f = null;
        try {
            try {
                InputStream inputStream = this.f226g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f226g = null;
                if (this.f228i) {
                    this.f228i = false;
                    l();
                }
            } catch (IOException e10) {
                throw new AssetDataSource$AssetDataSourceException(e10, 2000);
            }
        } catch (Throwable th) {
            this.f226g = null;
            if (this.f228i) {
                this.f228i = false;
                l();
            }
            throw th;
        }
    }

    @Override // B4.l
    public final Uri getUri() {
        return this.f225f;
    }

    @Override // B4.l
    public final long h(m mVar) throws AssetDataSource$AssetDataSourceException {
        try {
            Uri uri = mVar.f247a;
            long j = mVar.f250e;
            this.f225f = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            n();
            InputStream inputStreamOpen = this.f224e.open(path, 1);
            this.f226g = inputStreamOpen;
            if (inputStreamOpen.skip(j) < j) {
                throw new AssetDataSource$AssetDataSourceException(null, 2008);
            }
            long j2 = mVar.f251f;
            if (j2 != -1) {
                this.f227h = j2;
            } else {
                long jAvailable = this.f226g.available();
                this.f227h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f227h = -1L;
                }
            }
            this.f228i = true;
            p(mVar);
            return this.f227h;
        } catch (AssetDataSource$AssetDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new AssetDataSource$AssetDataSourceException(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // B4.i
    public final int read(byte[] bArr, int i3, int i10) throws AssetDataSource$AssetDataSourceException {
        if (i10 == 0) {
            return 0;
        }
        long j = this.f227h;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i10 = (int) Math.min(j, i10);
            } catch (IOException e10) {
                throw new AssetDataSource$AssetDataSourceException(e10, 2000);
            }
        }
        InputStream inputStream = this.f226g;
        int i11 = G.f575a;
        int i12 = inputStream.read(bArr, i3, i10);
        if (i12 == -1) {
            return -1;
        }
        long j2 = this.f227h;
        if (j2 != -1) {
            this.f227h = j2 - ((long) i12);
        }
        k(i12);
        return i12;
    }
}
