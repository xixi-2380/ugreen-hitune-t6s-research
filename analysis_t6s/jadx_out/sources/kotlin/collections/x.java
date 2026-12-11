package kotlin.collections;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x extends w {
    public static void j0(List list) {
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static void k0(List list, Comparator comparator) {
        kotlin.jvm.internal.h.g(list, "<this>");
        kotlin.jvm.internal.h.g(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
