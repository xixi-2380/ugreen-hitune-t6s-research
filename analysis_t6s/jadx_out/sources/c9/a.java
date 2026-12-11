package c9;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14187b;
    public final String c;

    public a(String objectKey, String accessUrl, String eTag) {
        h.g(objectKey, "objectKey");
        h.g(accessUrl, "accessUrl");
        h.g(eTag, "eTag");
        this.f14186a = objectKey;
        this.f14187b = accessUrl;
        this.c = eTag;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f14186a, aVar.f14186a) && h.b(this.f14187b, aVar.f14187b) && h.b(this.c, aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + o.d(this.f14186a.hashCode() * 31, 31, this.f14187b);
    }

    public final String toString() {
        return d1.p(this.c, ")", d.o("UploadedFile(objectKey=", this.f14186a, ", accessUrl=", this.f14187b, ", eTag="));
    }
}
