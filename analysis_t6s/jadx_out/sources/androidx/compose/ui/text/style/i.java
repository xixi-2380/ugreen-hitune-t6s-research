package androidx.compose.ui.text.style;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f12414b = new i(0);
    public static final i c = new i(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f12415d = new i(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12416a;

    public i(int i3) {
        this.f12416a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            return this.f12416a == ((i) obj).f12416a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f12416a;
    }

    public final String toString() {
        int i3 = this.f12416a;
        if (i3 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i3 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i3 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + p195p6.a.o(", ", arrayList) + ']';
    }
}
