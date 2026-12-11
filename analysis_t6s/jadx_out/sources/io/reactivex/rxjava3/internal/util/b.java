package io.reactivex.rxjava3.internal.util;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f33078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f33079b;
    public int c;

    public b() {
        Object[] objArr = new Object[5];
        this.f33078a = objArr;
        this.f33079b = objArr;
    }

    public final boolean a(Ae.c cVar) {
        Object[] objArr;
        Object[] objArr2 = this.f33078a;
        while (true) {
            if (objArr2 == null) {
                return false;
            }
            for (int i3 = 0; i3 < 4 && (objArr = objArr2[i3]) != null; i3++) {
                if (NotificationLite.acceptFull(objArr, cVar)) {
                    return true;
                }
            }
            objArr2 = objArr2[4];
        }
    }

    public final void b(Object obj) {
        int i3 = this.c;
        if (i3 == 4) {
            Object[] objArr = new Object[5];
            this.f33079b[4] = objArr;
            this.f33079b = objArr;
            i3 = 0;
        }
        this.f33079b[i3] = obj;
        this.c = i3 + 1;
    }

    public final void c(a aVar) {
        Object obj;
        for (Object[] objArr = this.f33078a; objArr != null; objArr = objArr[4]) {
            for (int i3 = 0; i3 < 4 && (obj = objArr[i3]) != null; i3++) {
                if (aVar.test(obj)) {
                    return;
                }
            }
        }
    }
}
