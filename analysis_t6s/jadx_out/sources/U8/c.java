package U8;

import kotlin.Lazy;
import kotlin.d;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends ResponseBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ResponseBody f5243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.bouncycastle.jcajce.util.a f5244b;
    public final Lazy c = d.b(new S8.a(this, 1));

    public c(ResponseBody responseBody, org.bouncycastle.jcajce.util.a aVar) {
        this.f5243a = responseBody;
        this.f5244b = aVar;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentLength */
    public final long getContentLength() {
        return this.f5243a.getContentLength();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentType */
    public final MediaType getMediaType() {
        return this.f5243a.getMediaType();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: source */
    public final BufferedSource getSource() {
        return (BufferedSource) this.c.getValue();
    }
}
