package androidx.compose.foundation.interaction;

import androidx.compose.runtime.InterfaceC0662b0;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8570b;
    public final /* synthetic */ InterfaceC0662b0 c;

    public /* synthetic */ e(ArrayList arrayList, InterfaceC0662b0 interfaceC0662b0, int i3) {
        this.f8569a = i3;
        this.f8570b = arrayList;
        this.c = interfaceC0662b0;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f8569a) {
            case 0:
                k kVar = (k) obj;
                boolean z10 = kVar instanceof b;
                ArrayList arrayList = this.f8570b;
                if (z10) {
                    arrayList.add(kVar);
                } else if (kVar instanceof c) {
                    arrayList.remove(((c) kVar).f8568a);
                } else if (kVar instanceof a) {
                    arrayList.remove(((a) kVar).f8567a);
                }
                this.c.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            case 1:
                k kVar2 = (k) obj;
                boolean z11 = kVar2 instanceof f;
                ArrayList arrayList2 = this.f8570b;
                if (z11) {
                    arrayList2.add(kVar2);
                } else if (kVar2 instanceof g) {
                    arrayList2.remove(((g) kVar2).f8571a);
                }
                this.c.setValue(Boolean.valueOf(!arrayList2.isEmpty()));
                break;
            case 2:
                k kVar3 = (k) obj;
                boolean z12 = kVar3 instanceof i;
                ArrayList arrayList3 = this.f8570b;
                if (z12) {
                    arrayList3.add(kVar3);
                } else if (kVar3 instanceof j) {
                    arrayList3.remove(((j) kVar3).f8572a);
                }
                this.c.setValue(Boolean.valueOf(!arrayList3.isEmpty()));
                break;
            default:
                k kVar4 = (k) obj;
                boolean z13 = kVar4 instanceof p;
                ArrayList arrayList4 = this.f8570b;
                if (z13) {
                    arrayList4.add(kVar4);
                } else if (kVar4 instanceof q) {
                    arrayList4.remove(((q) kVar4).f8576a);
                } else if (kVar4 instanceof o) {
                    arrayList4.remove(((o) kVar4).f8574a);
                }
                this.c.setValue(Boolean.valueOf(!arrayList4.isEmpty()));
                break;
        }
        return kotlin.m.f33901a;
    }
}
