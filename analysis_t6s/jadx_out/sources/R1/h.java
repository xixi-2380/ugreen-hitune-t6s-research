package R1;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements N1.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f4396b;
    public final URL c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public URL f4399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile byte[] f4400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4401h;

    public h(URL url) {
        l lVar = i.f4402a;
        p071f2.f.c(url, "Argument must not be null");
        this.c = url;
        this.f4397d = null;
        p071f2.f.c(lVar, "Argument must not be null");
        this.f4396b = lVar;
    }

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        if (this.f4400g == null) {
            this.f4400g = c().getBytes(N1.d.f3511a);
        }
        messageDigest.update(this.f4400g);
    }

    public final String c() {
        String str = this.f4397d;
        if (str != null) {
            return str;
        }
        URL url = this.c;
        p071f2.f.c(url, "Argument must not be null");
        return url.toString();
    }

    public final URL d() {
        if (this.f4399f == null) {
            if (TextUtils.isEmpty(this.f4398e)) {
                String string = this.f4397d;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.c;
                    p071f2.f.c(url, "Argument must not be null");
                    string = url.toString();
                }
                this.f4398e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f4399f = new URL(this.f4398e);
        }
        return this.f4399f;
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (c().equals(hVar.c()) && this.f4396b.equals(hVar.f4396b)) {
                return true;
            }
        }
        return false;
    }

    @Override // N1.d
    public final int hashCode() {
        if (this.f4401h == 0) {
            int iHashCode = c().hashCode();
            this.f4401h = iHashCode;
            this.f4401h = this.f4396b.hashCode() + (iHashCode * 31);
        }
        return this.f4401h;
    }

    public final String toString() {
        return c();
    }

    public h(String str) {
        l lVar = i.f4402a;
        this.c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f4397d = str;
            p071f2.f.c(lVar, "Argument must not be null");
            this.f4396b = lVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
