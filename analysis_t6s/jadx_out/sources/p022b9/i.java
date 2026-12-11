package p022b9;

import com.google.android.exoplayer2.AbstractC1141j;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f13915b;
    public final boolean c;

    public i(String str, Function1 function1, boolean z10) {
        this.f13914a = str;
        this.f13915b = function1;
        this.c = z10;
    }

    public static i a(i iVar, boolean z10) {
        String str = iVar.f13914a;
        Function1 function1 = iVar.f13915b;
        iVar.getClass();
        return new i(str, function1, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f13914a.equals(iVar.f13914a) && this.f13915b.equals(iVar.f13915b) && this.c == iVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.f13915b.hashCode() + (this.f13914a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectorItem(data=");
        sb2.append((Object) this.f13914a);
        sb2.append(", dataToName=");
        sb2.append(this.f13915b);
        sb2.append(", selected=");
        return AbstractC1141j.q(sb2, this.c, ")");
    }
}
