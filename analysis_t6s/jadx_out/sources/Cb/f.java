package Cb;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f715a;

    public f(ArrayList arrayList) {
        this.f715a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f715a.equals(((f) obj).f715a);
    }

    public final int hashCode() {
        return this.f715a.hashCode();
    }

    public final String toString() {
        return "TestTypeSelection(configurations=" + this.f715a + ')';
    }
}
