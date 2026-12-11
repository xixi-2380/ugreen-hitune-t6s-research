package androidx.compose.foundation.lazy.grid;

import androidx.appcompat.widget.y1;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y1 f8834b;

    public /* synthetic */ j(y1 y1Var, int i3) {
        this.f8833a = i3;
        this.f8834b = y1Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f8833a) {
            case 0:
                y1 y1Var = this.f8834b;
                return R5.a.l(Integer.valueOf(((androidx.compose.foundation.lazy.layout.w) y1Var.f8008b).b(((r) obj).f8862b)), Integer.valueOf(((androidx.compose.foundation.lazy.layout.w) y1Var.f8008b).b(((r) obj2).f8862b)));
            default:
                y1 y1Var2 = this.f8834b;
                return R5.a.l(Integer.valueOf(((androidx.compose.foundation.lazy.layout.w) y1Var2.f8008b).b(((r) obj2).f8862b)), Integer.valueOf(((androidx.compose.foundation.lazy.layout.w) y1Var2.f8008b).b(((r) obj).f8862b)));
        }
    }
}
