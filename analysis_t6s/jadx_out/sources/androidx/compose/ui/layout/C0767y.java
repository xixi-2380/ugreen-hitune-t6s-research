package androidx.compose.ui.layout;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.layout.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0767y implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f11528b;
    public final /* synthetic */ C c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I f11530e;

    public /* synthetic */ C0767y(I i3, C c, int i10, I i11, int i12) {
        this.f11527a = i12;
        this.c = c;
        this.f11529d = i10;
        this.f11530e = i11;
        this.f11528b = i3;
    }

    @Override // androidx.compose.ui.layout.I
    public final Map a() {
        switch (this.f11527a) {
            case 0:
                break;
        }
        return this.f11528b.a();
    }

    @Override // androidx.compose.ui.layout.I
    public final void b() {
        switch (this.f11527a) {
            case 0:
                int i3 = this.f11529d;
                final C c = this.c;
                c.f11458e = i3;
                this.f11530e.b();
                Set setEntrySet = c.f11463l.entrySet();
                Function1 function1 = new Function1() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$disposeUnusedSlotsInPostLookahead$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(Map.Entry<Object, a0> entry) {
                        boolean z10;
                        Object key = entry.getKey();
                        a0 value = entry.getValue();
                        int i10 = c.f11464m.i(key);
                        if (i10 < 0 || i10 >= c.f11458e) {
                            value.dispose();
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        return Boolean.valueOf(z10);
                    }
                };
                kotlin.jvm.internal.h.g(setEntrySet, "<this>");
                kotlin.collections.y.n0(setEntrySet, function1, true);
                break;
            default:
                int i10 = this.f11529d;
                C c10 = this.c;
                c10.f11457d = i10;
                this.f11530e.b();
                c10.c(c10.f11457d);
                break;
        }
    }

    @Override // androidx.compose.ui.layout.I
    public final int e() {
        switch (this.f11527a) {
            case 0:
                break;
        }
        return this.f11528b.e();
    }

    @Override // androidx.compose.ui.layout.I
    public final int getHeight() {
        switch (this.f11527a) {
            case 0:
                break;
        }
        return this.f11528b.getHeight();
    }
}
