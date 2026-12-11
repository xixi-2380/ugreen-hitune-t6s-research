package p098h6;

import Ba.m;
import Nb.o;
import Nb.x;
import com.swmansion.rnscreens.Y;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f30798a = new Y(11);

    public c(x xVar) {
        new Thread(new m(13, this, xVar)).start();
    }

    @Override // p098h6.a
    public final o b(p019b6.c cVar) {
        return new C1869c(new p095h3.c(1, this, cVar), 1);
    }
}
