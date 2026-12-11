package androidx.compose.ui.layout;

import androidx.compose.ui.node.C0785q;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.layout.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0765w implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11520b;
    public final /* synthetic */ Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0766x f11521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f11522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f11523f;

    public C0765w(int i3, int i10, Map map, C0766x c0766x, C c, Function1 function1) {
        this.f11519a = i3;
        this.f11520b = i10;
        this.c = map;
        this.f11521d = c0766x;
        this.f11522e = c;
        this.f11523f = function1;
    }

    @Override // androidx.compose.ui.layout.I
    public final Map a() {
        return this.c;
    }

    @Override // androidx.compose.ui.layout.I
    public final void b() {
        C0785q c0785q;
        androidx.compose.ui.node.B b10 = this.f11522e.f11455a;
        boolean zF = this.f11521d.F();
        Function1 function1 = this.f11523f;
        if (!zF || (c0785q = ((androidx.compose.ui.node.r) b10.f11577z.c).f11746J) == null) {
            function1.invoke(((androidx.compose.ui.node.r) b10.f11577z.c).f11644h);
        } else {
            function1.invoke(c0785q.f11644h);
        }
    }

    @Override // androidx.compose.ui.layout.I
    public final int e() {
        return this.f11519a;
    }

    @Override // androidx.compose.ui.layout.I
    public final int getHeight() {
        return this.f11520b;
    }
}
