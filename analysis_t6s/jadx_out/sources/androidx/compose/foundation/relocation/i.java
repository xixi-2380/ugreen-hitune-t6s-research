package androidx.compose.foundation.relocation;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.E;
import androidx.compose.ui.platform.N;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f9165a;

    public i(a aVar) {
        this.f9165a = aVar;
    }

    @Override // androidx.compose.foundation.relocation.c
    public final Object N(InterfaceC0759p interfaceC0759p, p051dc.a aVar, ContinuationImpl continuationImpl) {
        View view = (View) E.o(this.f9165a, N.f11855f);
        long jO = AbstractC0760q.o(interfaceC0759p);
        F.d dVar = (F.d) aVar.invoke();
        F.d dVarK = dVar != null ? dVar.k(jO) : null;
        if (dVarK != null) {
            view.requestRectangleOnScreen(new Rect((int) dVarK.f1555a, (int) dVarK.f1556b, (int) dVarK.c, (int) dVarK.f1557d), false);
        }
        return m.f33901a;
    }
}
