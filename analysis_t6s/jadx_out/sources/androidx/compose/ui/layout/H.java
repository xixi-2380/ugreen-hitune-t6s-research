package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface H {
    I a(J j, List list, long j2);

    default int b(InterfaceC0756m interfaceC0756m, List list, int i3) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new K((InterfaceC0755l) list.get(i10), IntrinsicMinMax.Max, IntrinsicWidthHeight.Width, 1));
        }
        return a(new C0758o(interfaceC0756m, interfaceC0756m.getLayoutDirection()), arrayList, kotlin.reflect.full.a.b(0, i3, 7)).e();
    }

    default int c(InterfaceC0756m interfaceC0756m, List list, int i3) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new K((InterfaceC0755l) list.get(i10), IntrinsicMinMax.Min, IntrinsicWidthHeight.Height, 1));
        }
        return a(new C0758o(interfaceC0756m, interfaceC0756m.getLayoutDirection()), arrayList, kotlin.reflect.full.a.b(i3, 0, 13)).getHeight();
    }

    default int d(InterfaceC0756m interfaceC0756m, List list, int i3) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new K((InterfaceC0755l) list.get(i10), IntrinsicMinMax.Min, IntrinsicWidthHeight.Width, 1));
        }
        return a(new C0758o(interfaceC0756m, interfaceC0756m.getLayoutDirection()), arrayList, kotlin.reflect.full.a.b(0, i3, 7)).e();
    }

    default int e(InterfaceC0756m interfaceC0756m, List list, int i3) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new K((InterfaceC0755l) list.get(i10), IntrinsicMinMax.Max, IntrinsicWidthHeight.Height, 1));
        }
        return a(new C0758o(interfaceC0756m, interfaceC0756m.getLayoutDirection()), arrayList, kotlin.reflect.full.a.b(i3, 0, 13)).getHeight();
    }
}
