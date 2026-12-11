package S1;

import N1.g;
import R1.h;
import R1.o;
import R1.p;
import R1.q;
import R1.r;
import com.bumptech.glide.load.data.k;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final N1.f f4630b = N1.f.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G1.d f4631a;

    public a(G1.d dVar) {
        this.f4631a = dVar;
    }

    @Override // R1.r
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // R1.r
    public final q b(Object obj, int i3, int i10, g gVar) {
        h hVar = (h) obj;
        G1.d dVar = this.f4631a;
        if (dVar != null) {
            o oVar = (o) dVar.f2105b;
            p pVarA = p.a(hVar);
            Object objA = oVar.a(pVarA);
            ArrayDeque arrayDeque = p.f4411b;
            synchronized (arrayDeque) {
                arrayDeque.offer(pVarA);
            }
            h hVar2 = (h) objA;
            if (hVar2 == null) {
                oVar.d(p.a(hVar), hVar);
            } else {
                hVar = hVar2;
            }
        }
        return new q(hVar, new k(hVar, ((Integer) gVar.c(f4630b)).intValue()));
    }
}
