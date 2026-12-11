package p308zd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1928x;
import p130jd.InterfaceC1912g;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC1928x f39642a;

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        return this.f39642a;
    }

    public final a h() {
        InterfaceC1912g[] interfaceC1912gArr = this.f39642a.f33710a;
        if (interfaceC1912gArr.length == 0) {
            return null;
        }
        return a.h(interfaceC1912gArr[0]);
    }

    public final a[] i() {
        AbstractC1928x abstractC1928x = this.f39642a;
        int length = abstractC1928x.f33710a.length;
        a[] aVarArr = new a[length];
        for (int i3 = 0; i3 != length; i3++) {
            aVarArr[i3] = a.h(abstractC1928x.f33710a[i3]);
        }
        return aVarArr;
    }
}
