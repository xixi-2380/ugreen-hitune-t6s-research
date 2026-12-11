package S0;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4622b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4623d;

    public c(int i3, int i10, String str, String str2) {
        this.f4621a = i3;
        this.f4622b = i10;
        this.c = str;
        this.f4623d = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c other = (c) obj;
        h.g(other, "other");
        int i3 = this.f4621a - other.f4621a;
        return i3 == 0 ? this.f4622b - other.f4622b : i3;
    }
}
