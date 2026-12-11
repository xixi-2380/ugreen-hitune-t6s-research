package Sc;

import kotlin.collections.AbstractC1932b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends AbstractC1932b {
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f4710d;

    public b(c cVar) {
        this.f4710d = cVar;
    }

    @Override // kotlin.collections.AbstractC1932b
    public final void a() {
        int i3;
        Object[] objArr;
        do {
            i3 = this.c + 1;
            this.c = i3;
            objArr = this.f4710d.f4711a;
            if (i3 >= objArr.length) {
                break;
            }
        } while (objArr[i3] == null);
        if (i3 >= objArr.length) {
            this.f33838a = 2;
            return;
        }
        Object obj = objArr[i3];
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
        this.f33839b = obj;
        this.f33838a = 1;
    }
}
