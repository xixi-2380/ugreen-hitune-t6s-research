package p105hd;

import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30837e;

    @Override // p105hd.d
    public final int a(char[] cArr, int i3) {
        switch (this.f30837e) {
            case 0:
                return 0;
            default:
                return cArr[i3] <= ' ' ? 1 : 0;
        }
    }
}
