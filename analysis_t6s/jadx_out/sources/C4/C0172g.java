package C4;

import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: C4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0172g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f601a;

    public C0172g(SparseBooleanArray sparseBooleanArray) {
        this.f601a = sparseBooleanArray;
    }

    public final int a(int i3) {
        SparseBooleanArray sparseBooleanArray = this.f601a;
        AbstractC0166a.h(i3, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0172g) {
            return this.f601a.equals(((C0172g) obj).f601a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f601a.hashCode();
    }
}
