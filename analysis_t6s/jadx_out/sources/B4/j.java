package B4;

import C4.AbstractC0166a;
import C4.G;
import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import java.net.URLDecoder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f246h;

    @Override // B4.l
    public final void close() {
        if (this.f244f != null) {
            this.f244f = null;
            l();
        }
        this.f243e = null;
    }

    @Override // B4.l
    public final Uri getUri() {
        m mVar = this.f243e;
        if (mVar != null) {
            return mVar.f247a;
        }
        return null;
    }

    @Override // B4.l
    public final long h(m mVar) throws DataSourceException, ParserException {
        n();
        this.f243e = mVar;
        Uri uri = mVar.f247a;
        long j = mVar.f251f;
        String scheme = uri.getScheme();
        boolean zEquals = "data".equals(scheme);
        String strValueOf = String.valueOf(scheme);
        AbstractC0166a.f(zEquals, strValueOf.length() != 0 ? "Unsupported scheme: ".concat(strValueOf) : new String("Unsupported scheme: "));
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int i3 = G.f575a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            String strValueOf2 = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 23);
            sb2.append("Unexpected URI format: ");
            sb2.append(strValueOf2);
            throw ParserException.createForMalformedDataOfUnknownType(sb2.toString(), null);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f244f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                String strValueOf3 = String.valueOf(str);
                throw ParserException.createForMalformedDataOfUnknownType(strValueOf3.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(strValueOf3) : new String("Error while parsing Base64 encoded string: "), e10);
            }
        } else {
            this.f244f = URLDecoder.decode(str, com.google.common.base.h.f21518a.name()).getBytes(com.google.common.base.h.c);
        }
        long j2 = mVar.f250e;
        byte[] bArr = this.f244f;
        if (j2 > bArr.length) {
            this.f244f = null;
            throw new DataSourceException(2008);
        }
        int i10 = (int) j2;
        this.f245g = i10;
        int length = bArr.length - i10;
        this.f246h = length;
        if (j != -1) {
            this.f246h = (int) Math.min(length, j);
        }
        p(mVar);
        return j != -1 ? j : this.f246h;
    }

    @Override // B4.i
    public final int read(byte[] bArr, int i3, int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = this.f246h;
        if (i11 == 0) {
            return -1;
        }
        int iMin = Math.min(i10, i11);
        byte[] bArr2 = this.f244f;
        int i12 = G.f575a;
        System.arraycopy(bArr2, this.f245g, bArr, i3, iMin);
        this.f245g += iMin;
        this.f246h -= iMin;
        k(iMin);
        return iMin;
    }
}
