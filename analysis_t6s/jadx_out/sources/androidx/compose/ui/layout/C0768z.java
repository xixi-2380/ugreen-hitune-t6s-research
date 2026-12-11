package androidx.compose.ui.layout;

import androidx.compose.ui.node.AbstractC0793z;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.layout.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0768z extends AbstractC0793z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f11531b;
    public final /* synthetic */ Function2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0768z(C c, Function2 function2, String str) {
        super(str);
        this.f11531b = c;
        this.c = function2;
    }

    @Override // androidx.compose.ui.layout.H
    public final I a(J j, List list, long j2) {
        C c = this.f11531b;
        C0766x c0766x = c.f11461h;
        c0766x.f11524a = j.getLayoutDirection();
        c0766x.f11525b = j.b();
        c0766x.c = j.i0();
        boolean zF = j.F();
        Function2 function2 = this.c;
        if (zF || c.f11455a.f11559d == null) {
            c.f11457d = 0;
            I i3 = (I) function2.invoke(c0766x, new T.a(j2));
            return new C0767y(i3, c, c.f11457d, i3, 1);
        }
        c.f11458e = 0;
        I i10 = (I) function2.invoke(c.f11462i, new T.a(j2));
        return new C0767y(i10, c, c.f11458e, i10, 0);
    }
}
