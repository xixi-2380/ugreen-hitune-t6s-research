package p251u1;

import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends ResponseBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ResponseBody f37777b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReactApplicationContext f37778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FileOutputStream f37779e;
    public long c = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37780f = false;

    public d(ReactApplicationContext reactApplicationContext, String str, ResponseBody responseBody, String str2, boolean z10) throws IOException {
        this.f37778d = reactApplicationContext;
        this.f37776a = str;
        this.f37777b = responseBody;
        if (str2 != null) {
            boolean z11 = !z10;
            String strReplace = str2.replace("?append=true", "");
            File file = new File(strReplace);
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                throw new IllegalStateException("Couldn't create dir: " + parentFile);
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            this.f37779e = new FileOutputStream(new File(strReplace), z11);
        }
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentLength */
    public final long getContentLength() {
        ResponseBody responseBody = this.f37777b;
        if (responseBody.getContentLength() > 2147483647L) {
            return 2147483647L;
        }
        return responseBody.getContentLength();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentType */
    public final MediaType get$contentType() {
        return this.f37777b.get$contentType();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: source */
    public final BufferedSource getBodySource() {
        return Okio.buffer(new c(this));
    }
}
