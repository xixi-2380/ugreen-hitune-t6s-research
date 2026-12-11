package p192p2;

import android.net.Uri;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f36968a;

    public b(ArrayList arrayList) {
        this.f36968a = arrayList;
    }

    @Override // p192p2.a
    public final String a() {
        return ((a) this.f36968a.get(0)).a();
    }

    @Override // p192p2.a
    public final boolean b(Uri uri) {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f36968a;
            if (i3 >= arrayList.size()) {
                return false;
            }
            if (((a) arrayList.get(i3)).b(uri)) {
                return true;
            }
            i3++;
        }
    }

    @Override // p192p2.a
    public final boolean c() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return this.f36968a.equals(((b) obj).f36968a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f36968a.hashCode();
    }

    public final String toString() {
        return "MultiCacheKey:" + this.f36968a.toString();
    }
}
