package androidx.compose.ui.draganddrop;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import androidx.compose.ui.graphics.AbstractC0722e;
import androidx.compose.ui.graphics.C0721d;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T.c f11029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11030b;
    public final Function1 c;

    public a(T.c cVar, long j, Function1 function1) {
        this.f11029a = cVar;
        this.f11030b = j;
        this.c = function1;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        G.b bVar = new G.b();
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        Canvas canvas2 = AbstractC0722e.f11237a;
        C0721d c0721d = new C0721d();
        c0721d.f11234a = canvas;
        G.a aVar = bVar.f2092a;
        T.b bVar2 = aVar.f2089a;
        LayoutDirection layoutDirection2 = aVar.f2090b;
        InterfaceC0735s interfaceC0735s = aVar.c;
        long j = aVar.f2091d;
        aVar.f2089a = this.f11029a;
        aVar.f2090b = layoutDirection;
        aVar.c = c0721d;
        aVar.f2091d = this.f11030b;
        c0721d.m();
        this.c.invoke(bVar);
        c0721d.h();
        aVar.f2089a = bVar2;
        aVar.f2090b = layoutDirection2;
        aVar.c = interfaceC0735s;
        aVar.f2091d = j;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j = this.f11030b;
        float fD = F.f.d(j);
        T.c cVar = this.f11029a;
        point.set(cVar.L(fD / cVar.b()), cVar.L(F.f.b(j) / cVar.b()));
        point2.set(point.x / 2, point.y / 2);
    }
}
