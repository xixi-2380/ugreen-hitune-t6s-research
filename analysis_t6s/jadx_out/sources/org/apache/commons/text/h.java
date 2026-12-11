package org.apache.commons.text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class h implements ListIterator, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f36520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f36521b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p105hd.d f36522d = p105hd.e.f30840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p195p6.a f36523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p105hd.c f36524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p105hd.d f36525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36526h;

    static {
        h hVar = new h();
        hVar.f36522d = p105hd.e.f30838a;
        p105hd.a aVar = p105hd.e.f30839b;
        hVar.f36523e = aVar;
        p105hd.c cVar = p105hd.e.c;
        hVar.f36524f = cVar;
        p105hd.c cVar2 = p105hd.e.f30842f;
        if (cVar2 != null) {
            hVar.f36525g = cVar2;
        }
        hVar.f36526h = false;
        h hVar2 = new h();
        p105hd.a aVar2 = p105hd.e.f30841e;
        if (aVar2 == null) {
            hVar2.f36522d = cVar;
        } else {
            hVar2.f36522d = aVar2;
        }
        hVar2.f36523e = aVar;
        hVar2.f36524f = cVar;
        if (cVar2 != null) {
            hVar2.f36525g = cVar2;
        }
        hVar2.f36526h = false;
    }

    public h() {
        p105hd.c cVar = p105hd.e.c;
        this.f36523e = cVar;
        this.f36524f = cVar;
        this.f36525g = cVar;
        this.f36526h = true;
        this.f36520a = null;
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
        if ((str == null || str.length() == 0) && this.f36526h) {
            return;
        }
        arrayList.add(str);
    }

    public final void c() {
        if (this.f36521b == null) {
            char[] cArr = this.f36520a;
            if (cArr == null) {
                List listF = f(null, 0);
                this.f36521b = (String[]) listF.toArray(new String[listF.size()]);
            } else {
                List listF2 = f(cArr, cArr.length);
                this.f36521b = (String[]) listF2.toArray(new String[listF2.size()]);
            }
        }
    }

    public final Object clone() {
        try {
            h hVar = (h) super.clone();
            char[] cArr = hVar.f36520a;
            if (cArr != null) {
                hVar.f36520a = (char[]) cArr.clone();
            }
            hVar.c = 0;
            hVar.f36521b = null;
            return hVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final int e(char[] cArr, int i3, int i10, TextStringBuilder textStringBuilder, ArrayList arrayList, int i11, int i12) {
        int i13;
        int size;
        textStringBuilder.clear();
        boolean z10 = i12 > 0;
        int size2 = 0;
        while (i3 < i10) {
            if (!z10) {
                int iA = this.f36522d.a(cArr, i3);
                if (iA > 0) {
                    b(textStringBuilder.substring(0, size2), arrayList);
                    return i3 + iA;
                }
                if (i12 <= 0 || !d(cArr, i3, i10, i11, i12)) {
                    this.f36524f.getClass();
                    int iA2 = this.f36525g.a(cArr, i3);
                    if (iA2 > 0) {
                        textStringBuilder.append(cArr, i3, iA2);
                        i3 += iA2;
                    } else {
                        i13 = i3 + 1;
                        textStringBuilder.append(cArr[i3]);
                        size = textStringBuilder.size();
                        int i14 = i13;
                        size2 = size;
                        i3 = i14;
                    }
                } else {
                    i3 += i12;
                    z10 = true;
                }
            } else if (d(cArr, i3, i10, i11, i12)) {
                int i15 = i3 + i12;
                if (d(cArr, i15, i10, i11, i12)) {
                    textStringBuilder.append(cArr, i3, i12);
                    i3 += i12 * 2;
                    size2 = textStringBuilder.size();
                } else {
                    z10 = false;
                    i3 = i15;
                }
            } else {
                i13 = i3 + 1;
                textStringBuilder.append(cArr[i3]);
                size = textStringBuilder.size();
                int i16 = i13;
                size2 = size;
                i3 = i16;
            }
        }
        b(textStringBuilder.substring(0, size2), arrayList);
        return -1;
    }

    public List f(char[] cArr, int i3) {
        char[] cArr2;
        int i10;
        int iE;
        if (cArr == null || i3 == 0) {
            return Collections.EMPTY_LIST;
        }
        TextStringBuilder textStringBuilder = new TextStringBuilder();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 >= 0 && i11 < i3) {
            int i12 = i11;
            while (i12 < i3) {
                this.f36524f.getClass();
                int iMax = Math.max(0, this.f36525g.a(cArr, i12));
                if (iMax == 0 || this.f36522d.a(cArr, i12) > 0 || this.f36523e.a(cArr, i12) > 0) {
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
                int iA = this.f36522d.a(cArr, i12);
                if (iA > 0) {
                    b("", arrayList);
                    cArr2 = cArr;
                    i10 = i3;
                    iE = i12 + iA;
                } else {
                    int iA2 = this.f36523e.a(cArr, i12);
                    if (iA2 > 0) {
                        int i13 = i12;
                        cArr2 = cArr;
                        i10 = i3;
                        iE = e(cArr2, i13 + iA2, i10, textStringBuilder, arrayList, i13, iA2);
                    } else {
                        cArr2 = cArr;
                        i10 = i3;
                        iE = e(cArr2, i12, i10, textStringBuilder, arrayList, 0, 0);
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
        return this.c < this.f36521b.length;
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
        String[] strArr = this.f36521b;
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
        String[] strArr = this.f36521b;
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
        if (this.f36521b == null) {
            return "StringTokenizer[not tokenized yet]";
        }
        StringBuilder sb2 = new StringBuilder("StringTokenizer");
        c();
        ArrayList arrayList = new ArrayList(this.f36521b.length);
        Collections.addAll(arrayList, this.f36521b);
        sb2.append(arrayList);
        return sb2.toString();
    }
}
