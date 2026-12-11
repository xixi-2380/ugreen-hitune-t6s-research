package androidx.compose.foundation.text2;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;
import kotlinx.coroutines.channels.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SecureTextFieldController$passwordRevealFilter$1 extends FunctionReferenceImpl implements p051dc.a {
    public SecureTextFieldController$passwordRevealFilter$1(Object obj) {
        super(0, obj, f.class, "scheduleHide", "scheduleHide()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m164invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m164invoke() {
        f fVar = (f) this.receiver;
        if (fVar.f9540d.g(m.f33901a) instanceof i) {
            fVar.f9538a.K(-1);
        }
    }
}
