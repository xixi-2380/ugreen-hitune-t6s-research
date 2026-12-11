package org.apache.commons.text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class f implements ListIterator, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f36512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f36513b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f36514d = e.c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f36515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f36516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f36517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36518h;

    static {
        f fVar = new f();
        fVar.f36514d = e.f36507a;
        b bVar = e.f36510e;
        if (bVar != null) {
            fVar.f36515e = bVar;
        }
        d dVar = e.f36511f;
        if (dVar != null) {
            fVar.f36516f = dVar;
        }
        d dVar2 = e.f36509d;
        if (dVar2 != null) {
            fVar.f36517g = dVar2;
        }
        fVar.f36518h = false;
        f fVar2 = new f();
        fVar2.f36514d = e.f36508b;
        if (bVar != null) {
            fVar2.f36515e = bVar;
        }
        if (dVar != null) {
            fVar2.f36516f = dVar;
        }
        if (dVar2 != null) {
            fVar2.f36517g = dVar2;
        }
        fVar2.f36518h = false;
    }

    public f() {
        d dVar = e.f36511f;
        this.f36515e = dVar;
        this.f36516f = dVar;
        this.f36517g = dVar;
        this.f36518h = true;
        this.f36512a = null;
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
        if ((str == null || str.length() == 0) && this.f36518h) {
            return;
        }
        arrayList.add(str);
    }

    public final void c() {
        if (this.f36513b == null) {
            char[] cArr = this.f36512a;
            if (cArr == null) {
                List listF = f(null, 0);
                this.f36513b = (String[]) listF.toArray(new String[listF.size()]);
            } else {
                List listF2 = f(cArr, cArr.length);
                this.f36513b = (String[]) listF2.toArray(new String[listF2.size()]);
            }
        }
    }

    public final Object clone() {
        try {
            f fVar = (f) super.clone();
            char[] cArr = fVar.f36512a;
            if (cArr != null) {
                fVar.f36512a = (char[]) cArr.clone();
            }
            fVar.c = 0;
            fVar.f36513b = null;
            return fVar;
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
                int iA = this.f36514d.a(cArr, i3);
                if (iA > 0) {
                    b(strBuilder.substring(0, size2), arrayList);
                    return i3 + iA;
                }
                if (i12 <= 0 || !d(cArr, i3, i10, i11, i12)) {
                    int iA2 = this.f36516f.a(cArr, i3);
                    if (iA2 <= 0) {
                        iA2 = this.f36517g.a(cArr, i3);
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
                int iMax = Math.max(this.f36516f.a(cArr, i12), this.f36517g.a(cArr, i12));
                if (iMax == 0 || this.f36514d.a(cArr, i12) > 0 || this.f36515e.a(cArr, i12) > 0) {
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
                int iA = this.f36514d.a(cArr, i12);
                if (iA > 0) {
                    b("", arrayList);
                    cArr2 = cArr;
                    i10 = i3;
                    iE = i12 + iA;
                } else {
                    int iA2 = this.f36515e.a(cArr, i12);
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
        return this.c < this.f36513b.length;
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
        String[] strArr = this.f36513b;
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
        String[] strArr = this.f36513b;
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
        if (this.f36513b == null) {
            return "StrTokenizer[not tokenized yet]";
        }
        StringBuilder sb2 = new StringBuilder("StrTokenizer");
        c();
        ArrayList arrayList = new ArrayList(this.f36513b.length);
        Collections.addAll(arrayList, this.f36513b);
        sb2.append(arrayList);
        return sb2.toString();
    }
}
