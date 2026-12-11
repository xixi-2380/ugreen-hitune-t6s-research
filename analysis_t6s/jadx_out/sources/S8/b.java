package S8;

import coil.decode.i;
import coil.decode.v;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f4691a;

    public b(v vVar) {
        this.f4691a = vVar;
    }

    @Override // coil.decode.i
    public final Object a(Continuation continuation) {
        return D.H(new a(this, 0), (ContinuationImpl) continuation);
    }
}
