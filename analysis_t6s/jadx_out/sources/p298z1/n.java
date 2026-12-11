package p298z1;

import A3.a;
import J1.b;
import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData$Justification;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f39461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f39462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1.b f39463g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(b bVar, a aVar, C1.b bVar2) {
        super(16);
        this.f39461e = bVar;
        this.f39462f = aVar;
        this.f39463g = bVar2;
    }

    @Override // A3.a
    public final Object H0(b bVar) {
        float f10 = bVar.f2859a;
        float f11 = bVar.f2860b;
        String str = ((C1.b) bVar.f2863f).f529a;
        String str2 = ((C1.b) bVar.f2864g).f529a;
        float f12 = bVar.c;
        float f13 = bVar.f2861d;
        float f14 = bVar.f2862e;
        b bVar2 = this.f39461e;
        bVar2.f2859a = f10;
        bVar2.f2860b = f11;
        bVar2.f2863f = str;
        bVar2.f2864g = str2;
        bVar2.c = f12;
        bVar2.f2861d = f13;
        bVar2.f2862e = f14;
        String str3 = (String) this.f39462f.H0(bVar2);
        C1.b bVar3 = (C1.b) (bVar.f2861d == 1.0f ? bVar.f2864g : bVar.f2863f);
        String str4 = bVar3.f530b;
        float f15 = bVar3.c;
        DocumentData$Justification documentData$Justification = bVar3.f531d;
        int i3 = bVar3.f532e;
        float f16 = bVar3.f533f;
        float f17 = bVar3.f534g;
        int i10 = bVar3.f535h;
        int i11 = bVar3.f536i;
        float f18 = bVar3.j;
        boolean z10 = bVar3.k;
        PointF pointF = bVar3.f537l;
        PointF pointF2 = bVar3.f538m;
        C1.b bVar4 = this.f39463g;
        bVar4.f529a = str3;
        bVar4.f530b = str4;
        bVar4.c = f15;
        bVar4.f531d = documentData$Justification;
        bVar4.f532e = i3;
        bVar4.f533f = f16;
        bVar4.f534g = f17;
        bVar4.f535h = i10;
        bVar4.f536i = i11;
        bVar4.j = f18;
        bVar4.k = z10;
        bVar4.f537l = pointF;
        bVar4.f538m = pointF2;
        return bVar4;
    }
}
