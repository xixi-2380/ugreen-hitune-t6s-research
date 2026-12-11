package Dc;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.p;
import kotlin.collections.q;
import kotlin.collections.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f1052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1053b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f1055e;

    public a(int... numbers) {
        List listE1;
        kotlin.jvm.internal.h.g(numbers, "numbers");
        this.f1052a = numbers;
        Integer numX0 = p.x0(0, numbers);
        this.f1053b = numX0 != null ? numX0.intValue() : -1;
        Integer numX1 = p.x0(1, numbers);
        this.c = numX1 != null ? numX1.intValue() : -1;
        Integer numX2 = p.x0(2, numbers);
        this.f1054d = numX2 != null ? numX2.intValue() : -1;
        if (numbers.length <= 3) {
            listE1 = EmptyList.INSTANCE;
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException(D0.c.m(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), numbers.length, '.'));
            }
            listE1 = s.e1(new q(numbers).subList(3, numbers.length));
        }
        this.f1055e = listE1;
    }

    public final boolean a(int i3, int i10, int i11) {
        int i12 = this.f1053b;
        if (i12 > i3) {
            return true;
        }
        if (i12 < i3) {
            return false;
        }
        int i13 = this.c;
        if (i13 > i10) {
            return true;
        }
        return i13 >= i10 && this.f1054d >= i11;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1053b == aVar.f1053b && this.c == aVar.c && this.f1054d == aVar.f1054d && kotlin.jvm.internal.h.b(this.f1055e, aVar.f1055e);
    }

    public final int hashCode() {
        int i3 = this.f1053b;
        int i10 = (i3 * 31) + this.c + i3;
        int i11 = (i10 * 31) + this.f1054d + i10;
        return this.f1055e.hashCode() + (i11 * 31) + i11;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i3 : this.f1052a) {
            if (i3 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i3));
        }
        return arrayList.isEmpty() ? "unknown" : s.I0(arrayList, ".", null, null, null, 62);
    }
}
