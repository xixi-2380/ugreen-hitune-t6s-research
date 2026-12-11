package p251u1;

import com.facebook.react.bridge.ReactApplicationContext;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends ResponseBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReactApplicationContext f37773b;
    public final ResponseBody c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37774d;

    public b(ReactApplicationContext reactApplicationContext, String str, ResponseBody responseBody, boolean z10) {
        this.f37773b = reactApplicationContext;
        this.f37772a = str;
        this.c = responseBody;
        this.f37774d = z10;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentLength */
    public final long getContentLength() {
        return this.c.getContentLength();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentType */
    public final MediaType get$contentType() {
        return this.c.get$contentType();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: source */
    public final BufferedSource getBodySource() {
        return Okio.buffer(new a(this, this.c.getBodySource()));
    }
}
