package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.w;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f8897b;

    public /* synthetic */ i(w wVar, int i3) {
        this.f8896a = i3;
        this.f8897b = wVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f8896a) {
            case 0:
                Object obj3 = ((n) obj).j;
                w wVar = this.f8897b;
                return R5.a.l(Integer.valueOf(wVar.b(obj3)), Integer.valueOf(wVar.b(((n) obj2).j)));
            case 1:
                Object obj4 = ((n) obj2).j;
                w wVar2 = this.f8897b;
                return R5.a.l(Integer.valueOf(wVar2.b(obj4)), Integer.valueOf(wVar2.b(((n) obj).j)));
            case 2:
                Object obj5 = ((androidx.compose.foundation.lazy.grid.r) obj).f8862b;
                w wVar3 = this.f8897b;
                return R5.a.l(Integer.valueOf(wVar3.b(obj5)), Integer.valueOf(wVar3.b(((androidx.compose.foundation.lazy.grid.r) obj2).f8862b)));
            default:
                Object obj6 = ((androidx.compose.foundation.lazy.grid.r) obj2).f8862b;
                w wVar4 = this.f8897b;
                return R5.a.l(Integer.valueOf(wVar4.b(obj6)), Integer.valueOf(wVar4.b(((androidx.compose.foundation.lazy.grid.r) obj).f8862b)));
        }
    }
}
