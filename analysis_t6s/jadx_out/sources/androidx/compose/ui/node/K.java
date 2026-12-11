package androidx.compose.ui.node;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K implements androidx.compose.ui.layout.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11639b;
    public final /* synthetic */ Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f11640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ L f11641e;

    public K(int i3, int i10, Map map, Function1 function1, L l3) {
        this.f11638a = i3;
        this.f11639b = i10;
        this.c = map;
        this.f11640d = function1;
        this.f11641e = l3;
    }

    @Override // androidx.compose.ui.layout.I
    public final Map a() {
        return this.c;
    }

    @Override // androidx.compose.ui.layout.I
    public final void b() {
        this.f11640d.invoke(this.f11641e.f11644h);
    }

    @Override // androidx.compose.ui.layout.I
    public final int e() {
        return this.f11638a;
    }

    @Override // androidx.compose.ui.layout.I
    public final int getHeight() {
        return this.f11639b;
    }
}
