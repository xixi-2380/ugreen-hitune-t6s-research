package B4;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f212b;
    public Uri c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map f213d;

    public C(l lVar) {
        lVar.getClass();
        this.f211a = lVar;
        this.c = Uri.EMPTY;
        this.f213d = Collections.EMPTY_MAP;
    }

    @Override // B4.l
    public final void b(D d10) {
        d10.getClass();
        this.f211a.b(d10);
    }

    @Override // B4.l
    public final void close() {
        this.f211a.close();
    }

    @Override // B4.l
    public final Map e() {
        return this.f211a.e();
    }

    @Override // B4.l
    public final Uri getUri() {
        return this.f211a.getUri();
    }

    @Override // B4.l
    public final long h(m mVar) {
        this.c = mVar.f247a;
        this.f213d = Collections.EMPTY_MAP;
        l lVar = this.f211a;
        long jH = lVar.h(mVar);
        Uri uri = lVar.getUri();
        uri.getClass();
        this.c = uri;
        this.f213d = lVar.e();
        return jH;
    }

    @Override // B4.i
    public final int read(byte[] bArr, int i3, int i10) {
        int i11 = this.f211a.read(bArr, i3, i10);
        if (i11 != -1) {
            this.f212b += (long) i11;
        }
        return i11;
    }
}
