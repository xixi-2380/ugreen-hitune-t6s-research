package androidx.room;

import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: renamed from: androidx.room.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1021b implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f13600d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f13601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13602b;
    public final int c;

    static {
        new C1021b(EmptyList.INSTANCE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    public C1021b(List matches, int i3, int i10) {
        kotlin.jvm.internal.h.g(matches, "matches");
        this.f13601a = matches;
        this.f13602b = i3;
        this.c = i10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1021b other = (C1021b) obj;
        kotlin.jvm.internal.h.g(other, "other");
        int i3 = kotlin.jvm.internal.h.i(this.c, other.c);
        return i3 != 0 ? i3 : kotlin.jvm.internal.h.i(this.f13602b, other.f13602b);
    }
}
