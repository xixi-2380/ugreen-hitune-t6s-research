package androidx.compose.foundation.draganddrop;

import android.graphics.Canvas;
import android.graphics.Picture;
import androidx.compose.ui.graphics.AbstractC0722e;
import androidx.compose.ui.graphics.C0721d;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.node.D;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LG/c;", "Lkotlin/m;", "invoke", "(LG/c;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class CacheDrawScopeDragShadowCallback$cachePicture$1$1 extends Lambda implements Function1 {
    final /* synthetic */ int $height;
    final /* synthetic */ Picture $picture;
    final /* synthetic */ int $width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheDrawScopeDragShadowCallback$cachePicture$1$1(Picture picture, int i3, int i10) {
        super(1);
        this.$picture = picture;
        this.$width = i3;
        this.$height = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((G.c) obj);
        return m.f33901a;
    }

    public final void invoke(G.c cVar) {
        Canvas canvasBeginRecording = this.$picture.beginRecording(this.$width, this.$height);
        Canvas canvas = AbstractC0722e.f11237a;
        C0721d c0721d = new C0721d();
        c0721d.f11234a = canvasBeginRecording;
        D d10 = (D) cVar;
        LayoutDirection layoutDirection = d10.getLayoutDirection();
        G.b bVar = d10.f11578a;
        long jC = bVar.c();
        T.b bVar2 = ((G.b) d10.f11578a.f2093b.c).f2092a.f2089a;
        G.b bVar3 = ((D) cVar).f11578a;
        A3.a aVar = bVar3.f2093b;
        LayoutDirection layoutDirection2 = ((G.b) aVar.c).f2092a.f2090b;
        InterfaceC0735s interfaceC0735sB0 = aVar.B0();
        long jF0 = bVar3.f2093b.F0();
        A3.a aVar2 = bVar3.f2093b;
        G.a aVar3 = ((G.b) aVar2.c).f2092a;
        aVar3.f2089a = d10;
        aVar3.f2090b = layoutDirection;
        aVar3.c = c0721d;
        aVar2.Q0(jC);
        c0721d.m();
        d10.a();
        c0721d.h();
        A3.a aVar4 = bVar3.f2093b;
        G.a aVar5 = ((G.b) aVar4.c).f2092a;
        aVar5.f2089a = bVar2;
        aVar5.f2090b = layoutDirection2;
        aVar5.c = interfaceC0735sB0;
        aVar4.Q0(jF0);
        this.$picture.endRecording();
        AbstractC0722e.a(bVar.f2093b.B0()).drawPicture(this.$picture);
    }
}
