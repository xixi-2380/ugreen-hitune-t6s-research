package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class M implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f11476a;

    public M(L l3) {
        this.f11476a = l3;
    }

    @Override // androidx.compose.ui.layout.H
    public final I a(J j, List list, long j2) {
        return this.f11476a.a(j, androidx.compose.ui.node.E.p(j), j2);
    }

    @Override // androidx.compose.ui.layout.H
    public final int b(InterfaceC0756m interfaceC0756m, List list, int i3) {
        ArrayList arrayListP = androidx.compose.ui.node.E.p(interfaceC0756m);
        L l3 = this.f11476a;
        l3.getClass();
        ArrayList arrayList = new ArrayList(arrayListP.size());
        int size = arrayListP.size();
        for (int i10 = 0; i10 < size; i10++) {
            List list2 = (List) arrayListP.get(i10);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                arrayList2.add(new K((InterfaceC0755l) list2.get(i11), IntrinsicMinMax.Max, IntrinsicWidthHeight.Width, 1));
            }
            arrayList.add(arrayList2);
        }
        return l3.a(new C0758o(interfaceC0756m, interfaceC0756m.getLayoutDirection()), arrayList, kotlin.reflect.full.a.b(0, i3, 7)).e();
    }

    @Override // androidx.compose.ui.layout.H
    public final int c(InterfaceC0756m interfaceC0756m, List list, int i3) {
        ArrayList arrayListP = androidx.compose.ui.node.E.p(interfaceC0756m);
        L l3 = this.f11476a;
        l3.getClass();
        ArrayList arrayList = new ArrayList(arrayListP.size());
        int size = arrayListP.size();
        for (int i10 = 0; i10 < size; i10++) {
            List list2 = (List) arrayListP.get(i10);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                arrayList2.add(new K((InterfaceC0755l) list2.get(i11), IntrinsicMinMax.Min, IntrinsicWidthHeight.Height, 1));
            }
            arrayList.add(arrayList2);
        }
        return l3.a(new C0758o(interfaceC0756m, interfaceC0756m.getLayoutDirection()), arrayList, kotlin.reflect.full.a.b(i3, 0, 13)).getHeight();
    }

    @Override // androidx.compose.ui.layout.H
    public final int d(InterfaceC0756m interfaceC0756m, List list, int i3) {
        ArrayList arrayListP = androidx.compose.ui.node.E.p(interfaceC0756m);
        L l3 = this.f11476a;
        l3.getClass();
        ArrayList arrayList = new ArrayList(arrayListP.size());
        int size = arrayListP.size();
        for (int i10 = 0; i10 < size; i10++) {
            List list2 = (List) arrayListP.get(i10);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                arrayList2.add(new K((InterfaceC0755l) list2.get(i11), IntrinsicMinMax.Min, IntrinsicWidthHeight.Width, 1));
            }
            arrayList.add(arrayList2);
        }
        return l3.a(new C0758o(interfaceC0756m, interfaceC0756m.getLayoutDirection()), arrayList, kotlin.reflect.full.a.b(0, i3, 7)).e();
    }

    @Override // androidx.compose.ui.layout.H
    public final int e(InterfaceC0756m interfaceC0756m, List list, int i3) {
        ArrayList arrayListP = androidx.compose.ui.node.E.p(interfaceC0756m);
        L l3 = this.f11476a;
        l3.getClass();
        ArrayList arrayList = new ArrayList(arrayListP.size());
        int size = arrayListP.size();
        for (int i10 = 0; i10 < size; i10++) {
            List list2 = (List) arrayListP.get(i10);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                arrayList2.add(new K((InterfaceC0755l) list2.get(i11), IntrinsicMinMax.Max, IntrinsicWidthHeight.Height, 1));
            }
            arrayList.add(arrayList2);
        }
        return l3.a(new C0758o(interfaceC0756m, interfaceC0756m.getLayoutDirection()), arrayList, kotlin.reflect.full.a.b(i3, 0, 13)).getHeight();
    }
}
