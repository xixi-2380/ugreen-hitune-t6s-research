package p105hd;

import java.util.Arrays;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final char[] f30836e;

    public b(char[] cArr) {
        char[] cArr2 = (char[]) cArr.clone();
        this.f30836e = cArr2;
        Arrays.sort(cArr2);
    }

    @Override // p105hd.d
    public final int a(char[] cArr, int i3) {
        return Arrays.binarySearch(this.f30836e, cArr[i3]) >= 0 ? 1 : 0;
    }

    public final String toString() {
        return super.toString() + Arrays.toString(this.f30836e);
    }
}
