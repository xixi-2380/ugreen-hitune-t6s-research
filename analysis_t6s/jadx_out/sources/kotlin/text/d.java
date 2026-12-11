package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35006a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35007b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p119ic.i f35008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f35010f;

    public d(e eVar) {
        this.f35010f = eVar;
        int iP = p000a.a.p(0, 0, eVar.f35011a.length());
        this.f35007b = iP;
        this.c = iP;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0079  */
    public final void a() {
        Pair pair;
        int i3 = this.c;
        if (i3 < 0) {
            this.f35006a = 0;
            this.f35008d = null;
            return;
        }
        e eVar = this.f35010f;
        int i10 = eVar.f35012b;
        if (i10 > 0) {
            int i11 = this.f35009e + 1;
            this.f35009e = i11;
            if (i11 >= i10) {
                this.f35008d = new p119ic.i(this.f35007b, q.H0(eVar.f35011a), 1);
                this.c = -1;
            } else if (i3 > eVar.f35011a.length() && (pair = (Pair) eVar.c.invoke(eVar.f35011a, Integer.valueOf(this.c))) != null) {
                int iIntValue = ((Number) pair.component1()).intValue();
                int iIntValue2 = ((Number) pair.component2()).intValue();
                this.f35008d = p000a.a.D0(this.f35007b, iIntValue);
                int i12 = iIntValue + iIntValue2;
                this.f35007b = i12;
                this.c = i12 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f35008d = new p119ic.i(this.f35007b, q.H0(eVar.f35011a), 1);
                this.c = -1;
            }
        } else if (i3 > eVar.f35011a.length()) {
            this.f35008d = new p119ic.i(this.f35007b, q.H0(eVar.f35011a), 1);
            this.c = -1;
        } else {
            int iIntValue3 = ((Number) pair.component1()).intValue();
            int iIntValue4 = ((Number) pair.component2()).intValue();
            this.f35008d = p000a.a.D0(this.f35007b, iIntValue3);
            int i13 = iIntValue3 + iIntValue4;
            this.f35007b = i13;
            this.c = i13 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f35006a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f35006a == -1) {
            a();
        }
        return this.f35006a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f35006a == -1) {
            a();
        }
        if (this.f35006a == 0) {
            throw new NoSuchElementException();
        }
        p119ic.i iVar = this.f35008d;
        kotlin.jvm.internal.h.e(iVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f35008d = null;
        this.f35006a = -1;
        return iVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
