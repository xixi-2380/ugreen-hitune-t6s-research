package p130jd;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: jd.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1926v implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33704a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1927w f33705b;

    public C1926v(AbstractC1927w abstractC1927w) {
        this.f33705b = abstractC1927w;
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f33704a < this.f33705b.f33709a.length;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        int i3 = this.f33704a;
        InterfaceC1912g[] interfaceC1912gArr = this.f33705b.f33709a;
        if (i3 >= interfaceC1912gArr.length) {
            throw new NoSuchElementException();
        }
        this.f33704a = i3 + 1;
        return interfaceC1912gArr[i3];
    }
}
