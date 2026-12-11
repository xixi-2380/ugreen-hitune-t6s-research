package p223rb;

import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.T;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f37531a;

    public a(i iVar) {
        this.f37531a = iVar;
    }

    @Override // com.google.android.exoplayer2.S
    public final void s(int i3) {
        p051dc.a aVar;
        if (i3 != 4 || (aVar = (p051dc.a) this.f37531a.c) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // com.google.android.exoplayer2.S
    public final void w(PlaybackException error) {
        h.g(error, "error");
        Function1 function1 = (Function1) this.f37531a.f34683d;
        if (function1 != null) {
            function1.invoke(i.j(error));
        }
    }
}
