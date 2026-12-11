package p030c4;

import C4.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f14055b = new e(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14056a;

    public /* synthetic */ e(int i3) {
        this.f14056a = i3;
    }

    @Override // p030c4.i
    public int d(Object obj) {
        c cVar = (c) obj;
        switch (this.f14056a) {
            case 1:
                String str = cVar.f13985a;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (G.f575a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            default:
                return cVar.f13985a.startsWith("OMX.google") ? 1 : 0;
        }
    }
}
