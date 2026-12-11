package androidx.compose.material.ripple;

import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.Y;
import androidx.compose.runtime.InterfaceC0662b0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import kotlin.collections.s;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f9742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f9743b;

    public e(l lVar, B b10) {
        this.f9742a = lVar;
        this.f9743b = b10;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        float f10;
        androidx.compose.foundation.interaction.k kVar = (androidx.compose.foundation.interaction.k) obj;
        boolean z10 = kVar instanceof androidx.compose.foundation.interaction.p;
        B b10 = this.f9743b;
        l lVar = this.f9742a;
        if (z10) {
            lVar.e((androidx.compose.foundation.interaction.p) kVar, b10);
        } else if (kVar instanceof androidx.compose.foundation.interaction.q) {
            lVar.g(((androidx.compose.foundation.interaction.q) kVar).f8576a);
        } else if (kVar instanceof androidx.compose.foundation.interaction.o) {
            lVar.g(((androidx.compose.foundation.interaction.o) kVar).f8574a);
        } else {
            p pVar = lVar.f9769a;
            InterfaceC0662b0 interfaceC0662b0 = pVar.f9774b;
            ArrayList arrayList = pVar.f9775d;
            boolean z11 = kVar instanceof androidx.compose.foundation.interaction.i;
            if (z11) {
                arrayList.add(kVar);
            } else if (kVar instanceof androidx.compose.foundation.interaction.j) {
                arrayList.remove(((androidx.compose.foundation.interaction.j) kVar).f8572a);
            } else if (kVar instanceof androidx.compose.foundation.interaction.f) {
                arrayList.add(kVar);
            } else if (kVar instanceof androidx.compose.foundation.interaction.g) {
                arrayList.remove(((androidx.compose.foundation.interaction.g) kVar).f8571a);
            } else if (kVar instanceof androidx.compose.foundation.interaction.b) {
                arrayList.add(kVar);
            } else if (kVar instanceof androidx.compose.foundation.interaction.c) {
                arrayList.remove(((androidx.compose.foundation.interaction.c) kVar).f8568a);
            } else if (kVar instanceof androidx.compose.foundation.interaction.a) {
                arrayList.remove(((androidx.compose.foundation.interaction.a) kVar).f8567a);
            }
            androidx.compose.foundation.interaction.k kVar2 = (androidx.compose.foundation.interaction.k) s.M0(arrayList);
            if (!kotlin.jvm.internal.h.b(pVar.f9776e, kVar2)) {
                if (kVar2 != null) {
                    if (z11) {
                        f10 = ((f) interfaceC0662b0.getValue()).c;
                    } else if (kVar instanceof androidx.compose.foundation.interaction.f) {
                        f10 = ((f) interfaceC0662b0.getValue()).f9745b;
                    } else {
                        f10 = kVar instanceof androidx.compose.foundation.interaction.b ? ((f) interfaceC0662b0.getValue()).f9744a : CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    Y y6 = m.f9770a;
                    if (!(kVar2 instanceof androidx.compose.foundation.interaction.i) && ((kVar2 instanceof androidx.compose.foundation.interaction.f) || (kVar2 instanceof androidx.compose.foundation.interaction.b))) {
                        y6 = new Y(45, AbstractC0393v.f8275d, 2);
                    }
                    D.A(b10, null, null, new StateLayer$handleInteraction$1(pVar, f10, y6, null), 3);
                } else {
                    androidx.compose.foundation.interaction.k kVar3 = pVar.f9776e;
                    Y y10 = m.f9770a;
                    if (!(kVar3 instanceof androidx.compose.foundation.interaction.i) && !(kVar3 instanceof androidx.compose.foundation.interaction.f) && (kVar3 instanceof androidx.compose.foundation.interaction.b)) {
                        y10 = new Y(150, AbstractC0393v.f8275d, 2);
                    }
                    D.A(b10, null, null, new StateLayer$handleInteraction$2(pVar, y10, null), 3);
                }
                pVar.f9776e = kVar2;
            }
        }
        return kotlin.m.f33901a;
    }
}
