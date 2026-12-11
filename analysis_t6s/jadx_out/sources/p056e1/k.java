package p056e1;

import com.facebook.imagepipeline.nativecode.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30186e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(String str, String str2, int i3) {
        super(str, str2, 2);
        this.f30186e = i3;
    }

    @Override // p056e1.c
    public final boolean b() {
        switch (this.f30186e) {
            case 0:
                if (!super.b() || !b.M("MULTI_PROCESS")) {
                    return false;
                }
                boolean z10 = p042d1.b.f29996a;
                if (l.f30188b.b()) {
                    return n.f30194a.getStatics().isMultiProcessEnabled();
                }
                throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
            default:
                if (b.M("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
