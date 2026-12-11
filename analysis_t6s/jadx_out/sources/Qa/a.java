package Qa;

import androidx.compose.foundation.text.o;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4318b;
    public final String c;

    public a(int i3, String tag, String str) {
        h.g(tag, "tag");
        this.f4317a = i3;
        this.f4318b = tag;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f4317a == aVar.f4317a && h.b(this.f4318b, aVar.f4318b) && this.c.equals(aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + o.d(Integer.hashCode(this.f4317a) * 31, 31, this.f4318b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LogMsg(priority=");
        sb2.append(this.f4317a);
        sb2.append(", tag=");
        sb2.append(this.f4318b);
        sb2.append(", message=");
        return o.t(sb2, this.c, ')');
    }
}
