package p293y9;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39369b;
    public final String c;

    public a(String languageCode, String name, String remark) {
        h.g(languageCode, "languageCode");
        h.g(name, "name");
        h.g(remark, "remark");
        this.f39368a = languageCode;
        this.f39369b = name;
        this.c = remark;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f39368a, aVar.f39368a) && h.b(this.f39369b, aVar.f39369b) && h.b(this.c, aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + o.d(this.f39368a.hashCode() * 31, 31, this.f39369b);
    }

    public final String toString() {
        return d1.p(this.c, ")", d.o("LanguageText(languageCode=", this.f39368a, ", name=", this.f39369b, ", remark="));
    }
}
