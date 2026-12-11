package kotlinx.coroutines.rx3;

import Nb.p;
import kotlin.coroutines.Continuation;
import kotlin.m;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f35361a;

    public h(p pVar) {
        this.f35361a = pVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        this.f35361a.onNext(obj);
        return m.f33901a;
    }
}
