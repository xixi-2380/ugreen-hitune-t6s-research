package org.apache.commons.lang3.text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import org.apache.commons.lang3.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class h implements ListIterator, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f36454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f36455b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f36456d = g.c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f36457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f36458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f36459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36460h;

    static {
        h hVar = new h();
        hVar.f36456d = g.f36449a;
        d dVar = g.f36452e;
        if (dVar != null) {
            hVar.f36457e = dVar;
        }
        f fVar = g.f36453f;
        if (fVar != null) {
            hVar.f36458f = fVar;
        }
        f fVar2 = g.f36451d;
        if (fVar2 != null) {
            hVar.f36459g = fVar2;
        }
        hVar.f36460h = false;
        h hVar2 = new h();
        hVar2.f36456d = g.f36450b;
        if (dVar != null) {
            hVar2.f36457e = dVar;
        }
        if (fVar != null) {
            hVar2.f36458f = fVar;
        }
        if (fVar2 != null) {
            hVar2.f36459g = fVar2;
        }
        hVar2.f36460h = false;
    }

    public h() {
        f fVar = g.f36453f;
        this.f36457e = fVar;
        this.f36458f = fVar;
        this.f36459g = fVar;
        this.f36460h = true;
        this.f36454a = null;
    }

    public static boolean d(char[] cArr, int i3, int i10, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i3 + i13;
            if (i14 >= i10 || cArr[i14] != cArr[i11 + i13]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("add() is unsupported");
    }

    public final void b(String str, ArrayList arrayList) {
        if (j.e(str) && this.f36460h) {
            return;
        }
        arrayList.add(str);
    }

    public final void c() {
        if (this.f36455b == null) {
            char[] cArr = this.f36454a;
            String[] strArr = org.apache.commons.lang3.b.k;
            if (cArr == null) {
                this.f36455b = (String[]) f(null, 0).toArray(strArr);
            } else {
                this.f36455b = (String[]) f(cArr, cArr.length).toArray(strArr);
            }
        }
    }

    public final Object clone() {
        try {
            h hVar = (h) super.clone();
            char[] cArr = hVar.f36454a;
            if (cArr != null) {
                hVar.f36454a = (char[]) cArr.clone();
            }
            hVar.c = 0;
            hVar.f36455b = null;
            return hVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final int e(char[] cArr, int i3, int i10, StrBuilder strBuilder, ArrayList arrayList, int i11, int i12) {
        int i13;
        int size;
        strBuilder.clear();
        boolean z10 = i12 > 0;
        int size2 = 0;
        while (i3 < i10) {
            if (!z10) {
                int iA = this.f36456d.a(cArr, i3);
                if (iA > 0) {
                    b(strBuilder.substring(0, size2), arrayList);
                    return i3 + iA;
                }
                if (i12 <= 0 || !d(cArr, i3, i10, i11, i12)) {
                    int iA2 = this.f36458f.a(cArr, i3);
                    if (iA2 <= 0) {
                        iA2 = this.f36459g.a(cArr, i3);
                        if (iA2 > 0) {
                            strBuilder.append(cArr, i3, iA2);
                        } else {
                            i13 = i3 + 1;
                            strBuilder.append(cArr[i3]);
                            size = strBuilder.size();
                            int i14 = i13;
                            size2 = size;
                            i3 = i14;
                        }
                    }
                    i3 += iA2;
                } else {
                    i3 += i12;
                    z10 = true;
                }
            } else if (d(cArr, i3, i10, i11, i12)) {
                int i15 = i3 + i12;
                if (d(cArr, i15, i10, i11, i12)) {
                    strBuilder.append(cArr, i3, i12);
                    i3 += i12 * 2;
                    size2 = strBuilder.size();
                } else {
                    z10 = false;
                    i3 = i15;
                }
            } else {
                i13 = i3 + 1;
                strBuilder.append(cArr[i3]);
                size = strBuilder.size();
                int i16 = i13;
                size2 = size;
                i3 = i16;
            }
        }
        b(strBuilder.substring(0, size2), arrayList);
        return -1;
    }

    public List f(char[] cArr, int i3) {
        char[] cArr2;
        int i10;
        int iE;
        if (cArr == null || i3 == 0) {
            return Collections.EMPTY_LIST;
        }
        StrBuilder strBuilder = new StrBuilder();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 >= 0 && i11 < i3) {
            int i12 = i11;
            while (i12 < i3) {
                int iMax = Math.max(this.f36458f.a(cArr, i12), this.f36459g.a(cArr, i12));
                if (iMax == 0 || this.f36456d.a(cArr, i12) > 0 || this.f36457e.a(cArr, i12) > 0) {
                    break;
                }
                i12 += iMax;
            }
            if (i12 >= i3) {
                b("", arrayList);
                cArr2 = cArr;
                i10 = i3;
                iE = -1;
            } else {
                int iA = this.f36456d.a(cArr, i12);
                if (iA > 0) {
                    b("", arrayList);
                    cArr2 = cArr;
                    i10 = i3;
                    iE = i12 + iA;
                } else {
                    int iA2 = this.f36457e.a(cArr, i12);
                    if (iA2 > 0) {
                        int i13 = i12;
                        cArr2 = cArr;
                        i10 = i3;
                        iE = e(cArr2, i13 + iA2, i10, strBuilder, arrayList, i13, iA2);
                    } else {
                        cArr2 = cArr;
                        i10 = i3;
                        iE = e(cArr2, i12, i10, strBuilder, arrayList, 0, 0);
                    }
                }
            }
            if (iE >= i10) {
                b("", arrayList);
            }
            i11 = iE;
            cArr = cArr2;
            i3 = i10;
        }
        return arrayList;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        c();
        return this.c < this.f36455b.length;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        c();
        return this.c > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String[] strArr = this.f36455b;
        int i3 = this.c;
        this.c = i3 + 1;
        return strArr[i3];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        String[] strArr = this.f36455b;
        int i3 = this.c - 1;
        this.c = i3;
        return strArr[i3];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.c - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove() is unsupported");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("set() is unsupported");
    }

    public final String toString() {
        if (this.f36455b == null) {
            return "StrTokenizer[not tokenized yet]";
        }
        StringBuilder sb2 = new StringBuilder("StrTokenizer");
        c();
        ArrayList arrayList = new ArrayList(this.f36455b.length);
        arrayList.addAll(Arrays.asList(this.f36455b));
        sb2.append(arrayList);
        return sb2.toString();
    }
}
