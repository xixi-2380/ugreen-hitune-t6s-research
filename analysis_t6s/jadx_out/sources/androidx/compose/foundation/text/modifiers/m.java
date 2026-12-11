package androidx.compose.foundation.text.modifiers;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9345b;
    public boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f9346d = null;

    public m(String str, String str2) {
        this.f9344a = str;
        this.f9345b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.h.b(this.f9344a, mVar.f9344a) && kotlin.jvm.internal.h.b(this.f9345b, mVar.f9345b) && this.c == mVar.c && kotlin.jvm.internal.h.b(this.f9346d, mVar.f9346d);
    }

    public final int hashCode() {
        int iE = d1.e(o.d(this.f9344a.hashCode() * 31, 31, this.f9345b), 31, this.c);
        e eVar = this.f9346d;
        return iE + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + this.f9344a + ", substitution=" + this.f9345b + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.f9346d + ')';
    }
}
