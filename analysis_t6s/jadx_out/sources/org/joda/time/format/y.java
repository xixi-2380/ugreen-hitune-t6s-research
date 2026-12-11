package org.joda.time.format;

import java.util.ArrayList;
import java.util.List;
import org.joda.time.MutablePeriod;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class y implements F, E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F[] f36894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E[] f36895b;

    public y(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = list.size();
        for (int i3 = 0; i3 < size; i3 += 2) {
            Object obj = list.get(i3);
            if (obj instanceof F) {
                if (obj instanceof y) {
                    F[] fArr = ((y) obj).f36894a;
                    if (fArr != null) {
                        for (F f10 : fArr) {
                            arrayList.add(f10);
                        }
                    }
                } else {
                    arrayList.add(obj);
                }
            }
            Object obj2 = list.get(i3 + 1);
            if (obj2 instanceof E) {
                if (obj2 instanceof y) {
                    E[] eArr = ((y) obj2).f36895b;
                    if (eArr != null) {
                        for (E e10 : eArr) {
                            arrayList2.add(e10);
                        }
                    }
                } else {
                    arrayList2.add(obj2);
                }
            }
        }
        if (arrayList.size() <= 0) {
            this.f36894a = null;
        } else {
            this.f36894a = (F[]) arrayList.toArray(new F[arrayList.size()]);
        }
        if (arrayList2.size() <= 0) {
            this.f36895b = null;
        } else {
            this.f36895b = (E[]) arrayList2.toArray(new E[arrayList2.size()]);
        }
    }

    @Override // org.joda.time.format.F
    public final void a(StringBuffer stringBuffer, ye.f fVar) {
        for (F f10 : this.f36894a) {
            f10.a(stringBuffer, fVar);
        }
    }

    @Override // org.joda.time.format.F
    public final int b(ye.f fVar) {
        F[] fArr = this.f36894a;
        int length = fArr.length;
        int iB = 0;
        while (true) {
            length--;
            if (length < 0) {
                return iB;
            }
            iB += fArr[length].b(fVar);
        }
    }

    @Override // org.joda.time.format.F
    public final int c(ye.f fVar, int i3) {
        F[] fArr = this.f36894a;
        int length = fArr.length;
        int iC = 0;
        while (iC < i3) {
            length--;
            if (length < 0) {
                break;
            }
            iC += fArr[length].c(fVar, Integer.MAX_VALUE);
        }
        return iC;
    }

    @Override // org.joda.time.format.E
    public final int d(MutablePeriod mutablePeriod, String str, int i3) {
        E[] eArr = this.f36895b;
        if (eArr == null) {
            throw new UnsupportedOperationException();
        }
        int length = eArr.length;
        for (int i10 = 0; i10 < length && i3 >= 0; i10++) {
            i3 = eArr[i10].d(mutablePeriod, str, i3);
        }
        return i3;
    }
}
