package A;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p[] f11a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12b;
    public boolean c = true;

    public d(o oVar, p[] pVarArr) {
        this.f11a = pVarArr;
        pVarArr[0].a(oVar.f36d, Integer.bitCount(oVar.f34a) * 2, 0);
        this.f12b = 0;
        a();
    }

    public final void a() {
        int i3 = this.f12b;
        p[] pVarArr = this.f11a;
        p pVar = pVarArr[i3];
        if (pVar.c < pVar.f38b) {
            return;
        }
        while (-1 < i3) {
            int iB = b(i3);
            if (iB == -1) {
                p pVar2 = pVarArr[i3];
                int i10 = pVar2.c;
                Object[] objArr = pVar2.f37a;
                if (i10 < objArr.length) {
                    int length = objArr.length;
                    pVar2.c = i10 + 1;
                    iB = b(i3);
                }
            }
            if (iB != -1) {
                this.f12b = iB;
                return;
            }
            if (i3 > 0) {
                p pVar3 = pVarArr[i3 - 1];
                int i11 = pVar3.c;
                int length2 = pVar3.f37a.length;
                pVar3.c = i11 + 1;
            }
            pVarArr[i3].a(o.f33e.f36d, 0, 0);
            i3--;
        }
        this.c = false;
    }

    public final int b(int i3) {
        p[] pVarArr = this.f11a;
        p pVar = pVarArr[i3];
        int i10 = pVar.c;
        if (i10 < pVar.f38b) {
            return i3;
        }
        Object[] objArr = pVar.f37a;
        if (i10 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i10];
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        o oVar = (o) obj;
        if (i3 == 6) {
            p pVar2 = pVarArr[i3 + 1];
            Object[] objArr2 = oVar.f36d;
            pVar2.a(objArr2, objArr2.length, 0);
        } else {
            pVarArr[i3 + 1].a(oVar.f36d, Integer.bitCount(oVar.f34a) * 2, 0);
        }
        return b(i3 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.c) {
            throw new NoSuchElementException();
        }
        Object next = this.f11a[this.f12b].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
