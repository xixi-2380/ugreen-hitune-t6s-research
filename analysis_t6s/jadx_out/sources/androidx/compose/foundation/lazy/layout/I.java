package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class I implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.r f8934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f8935b;
    public final int c;

    public I(p119ic.i iVar, t tVar) {
        B5.b bVarM = tVar.m();
        final int i3 = iVar.f31153a;
        if (i3 < 0) {
            throw new IllegalStateException("negative nearestRange.first");
        }
        final int iMin = Math.min(iVar.f31154b, bVarM.f319a - 1);
        if (iMin < i3) {
            androidx.collection.r rVar = androidx.collection.x.f8092a;
            kotlin.jvm.internal.h.e(rVar, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
            this.f8934a = rVar;
            this.f8935b = new Object[0];
            this.c = 0;
            return;
        }
        int i10 = (iMin - i3) + 1;
        this.f8935b = new Object[i10];
        this.c = i3;
        final androidx.collection.r rVar2 = new androidx.collection.r(i10);
        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C0482e) obj);
                return kotlin.m.f33901a;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0029  */
            public final void invoke(C0482e c0482e) {
                Object c0480c;
                Function1 key = c0482e.c.getKey();
                int i11 = i3;
                int i12 = c0482e.f8940a;
                int iMax = Math.max(i11, i12);
                int iMin2 = Math.min(iMin, (c0482e.f8941b + i12) - 1);
                if (iMax > iMin2) {
                    return;
                }
                while (true) {
                    if (key == null) {
                        c0480c = new C0480c(iMax);
                    } else {
                        c0480c = key.invoke(Integer.valueOf(iMax - i12));
                        if (c0480c == null) {
                            c0480c = new C0480c(iMax);
                        }
                    }
                    androidx.collection.r rVar3 = rVar2;
                    int iB = rVar3.b(c0480c);
                    if (iB < 0) {
                        iB = ~iB;
                    }
                    rVar3.f8082b[iB] = c0480c;
                    rVar3.c[iB] = iMax;
                    I i13 = this;
                    i13.f8935b[iMax - i13.c] = c0480c;
                    if (iMax == iMin2) {
                        return;
                    } else {
                        iMax++;
                    }
                }
            }
        };
        androidx.compose.runtime.collection.d dVar = (androidx.compose.runtime.collection.d) bVarM.f320b;
        bVarM.e(i3);
        bVarM.e(iMin);
        if (iMin < i3) {
            throw new IllegalArgumentException(("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i3 + ')').toString());
        }
        int iH = t.h(i3, dVar);
        int i11 = ((C0482e) dVar.f10719a[iH]).f8940a;
        while (i11 <= iMin) {
            C0482e c0482e = (C0482e) dVar.f10719a[iH];
            function1.invoke(c0482e);
            i11 += c0482e.f8941b;
            iH++;
        }
        this.f8934a = rVar2;
    }

    public final Object a(int i3) {
        int i10 = i3 - this.c;
        if (i10 < 0) {
            return null;
        }
        Object[] objArr = this.f8935b;
        kotlin.jvm.internal.h.g(objArr, "<this>");
        if (i10 <= objArr.length - 1) {
            return objArr[i10];
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.w
    public final int b(Object obj) {
        androidx.collection.r rVar = this.f8934a;
        int iC = rVar.c(obj);
        if (iC >= 0) {
            return rVar.c[iC];
        }
        return -1;
    }
}
