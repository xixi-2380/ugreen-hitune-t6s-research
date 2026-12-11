package Vb;

import java.util.Comparator;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5381b = new a(0);
    public static final a c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5382a;

    public /* synthetic */ a(int i3) {
        this.f5382a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f5382a) {
            case 0:
                Comparable a2 = (Comparable) obj;
                Comparable b10 = (Comparable) obj2;
                h.g(a2, "a");
                h.g(b10, "b");
                return a2.compareTo(b10);
            default:
                Comparable a10 = (Comparable) obj;
                Comparable b11 = (Comparable) obj2;
                h.g(a10, "a");
                h.g(b11, "b");
                return b11.compareTo(a10);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f5382a) {
            case 0:
                return c;
            default:
                return f5381b;
        }
    }
}
