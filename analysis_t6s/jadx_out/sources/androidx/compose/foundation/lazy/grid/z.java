package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.C0482e;
import java.util.ArrayList;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f8888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f8889b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f8893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f8894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8895i;

    public z(i iVar) {
        this.f8888a = iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new w(0, 0));
        this.f8889b = arrayList;
        this.f8892f = -1;
        this.f8893g = new ArrayList();
        this.f8894h = EmptyList.INSTANCE;
    }

    public final int a() {
        return ((int) Math.sqrt((((double) d()) * 1.0d) / ((double) this.f8895i))) + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    public final y b(int i3) {
        ?? r3;
        int i10 = this.f8895i;
        int i11 = i3 * i10;
        int iD = d() - i11;
        if (i10 > iD) {
            i10 = iD;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 == this.f8894h.size()) {
            r3 = this.f8894h;
        } else {
            ArrayList arrayList = new ArrayList(i10);
            for (int i12 = 0; i12 < i10; i12++) {
                arrayList.add(new C0477c(1));
            }
            this.f8894h = arrayList;
            r3 = arrayList;
        }
        return new y(i11, r3);
    }

    public final int c(int i3) {
        if (d() <= 0) {
            return 0;
        }
        if (i3 < d()) {
            return i3 / this.f8895i;
        }
        throw new IllegalArgumentException("ItemIndex > total count");
    }

    public final int d() {
        return this.f8888a.f8832b.f319a;
    }

    public final int e(int i3) {
        C0482e c0482eI = this.f8888a.f8832b.i(i3);
        int i10 = i3 - c0482eI.f8940a;
        return (int) ((C0477c) ((h) c0482eI.c).f8829a.invoke(x.f8885a, Integer.valueOf(i10))).f8824a;
    }
}
