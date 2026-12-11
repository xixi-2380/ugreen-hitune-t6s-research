package androidx.compose.material3;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: androidx.compose.material3.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0588k1 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.B f10313b;
    public final /* synthetic */ C0598m1 c;

    public C0588k1(ArrayList arrayList, kotlinx.coroutines.B b10, C0598m1 c0598m1) {
        this.f10312a = arrayList;
        this.f10313b = b10;
        this.c = c0598m1;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        androidx.compose.foundation.interaction.k kVar = (androidx.compose.foundation.interaction.k) obj;
        boolean z10 = kVar instanceof androidx.compose.foundation.interaction.i;
        ArrayList arrayList = this.f10312a;
        if (z10) {
            arrayList.add(kVar);
        } else if (kVar instanceof androidx.compose.foundation.interaction.j) {
            arrayList.remove(((androidx.compose.foundation.interaction.j) kVar).f8572a);
        } else if (kVar instanceof androidx.compose.foundation.interaction.f) {
            arrayList.add(kVar);
        } else if (kVar instanceof androidx.compose.foundation.interaction.g) {
            arrayList.remove(((androidx.compose.foundation.interaction.g) kVar).f8571a);
        } else if (kVar instanceof androidx.compose.foundation.interaction.p) {
            arrayList.add(kVar);
        } else if (kVar instanceof androidx.compose.foundation.interaction.q) {
            arrayList.remove(((androidx.compose.foundation.interaction.q) kVar).f8576a);
        } else if (kVar instanceof androidx.compose.foundation.interaction.o) {
            arrayList.remove(((androidx.compose.foundation.interaction.o) kVar).f8574a);
        }
        kotlinx.coroutines.D.A(this.f10313b, null, null, new FloatingActionButtonElevation$animateElevation$2$1$1$1(this.c, (androidx.compose.foundation.interaction.k) kotlin.collections.s.M0(arrayList), null), 3);
        return kotlin.m.f33901a;
    }
}
