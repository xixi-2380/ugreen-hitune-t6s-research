package androidx.compose.ui.text.font;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f12240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f12241b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f12243e;

    public A(k kVar, s sVar, int i3, int i10, Object obj) {
        this.f12240a = kVar;
        this.f12241b = sVar;
        this.c = i3;
        this.f12242d = i10;
        this.f12243e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return kotlin.jvm.internal.h.b(this.f12240a, a2.f12240a) && kotlin.jvm.internal.h.b(this.f12241b, a2.f12241b) && this.c == a2.c && this.f12242d == a2.f12242d && kotlin.jvm.internal.h.b(this.f12243e, a2.f12243e);
    }

    public final int hashCode() {
        k kVar = this.f12240a;
        int iC = androidx.compose.foundation.text.o.c(this.f12242d, androidx.compose.foundation.text.o.c(this.c, (((kVar == null ? 0 : kVar.hashCode()) * 31) + this.f12241b.f12268a) * 31, 31), 31);
        Object obj = this.f12243e;
        return iC + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TypefaceRequest(fontFamily=");
        sb2.append(this.f12240a);
        sb2.append(", fontWeight=");
        sb2.append(this.f12241b);
        sb2.append(", fontStyle=");
        String str2 = "Invalid";
        int i3 = this.c;
        if (i3 == 0) {
            str = ReactProgressBarViewManager.DEFAULT_STYLE;
        } else {
            str = i3 == 1 ? "Italic" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", fontSynthesis=");
        int i10 = this.f12242d;
        if (i10 == 0) {
            str2 = "None";
        } else if (i10 == 1) {
            str2 = "All";
        } else if (i10 == 2) {
            str2 = "Weight";
        } else if (i10 == 3) {
            str2 = "Style";
        }
        sb2.append((Object) str2);
        sb2.append(", resourceLoaderCacheKey=");
        return androidx.compose.foundation.text.o.r(sb2, this.f12243e, ')');
    }
}
