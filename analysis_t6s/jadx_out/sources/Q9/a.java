package Q9;

import com.google.zxing.g;
import com.google.zxing.h;
import com.journeyapps.barcodescanner.l;
import com.ugreen.qrcode.view.ViewfinderView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4315a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4316b;

    public /* synthetic */ a() {
    }

    @Override // com.google.zxing.h
    public final void a(g gVar) {
        switch (this.f4315a) {
            case 0:
                ArrayList arrayList = ((ViewfinderView) this.f4316b).f29421e;
                synchronized (arrayList) {
                    try {
                        arrayList.add(gVar);
                        int size = arrayList.size();
                        if (size > 20) {
                            arrayList.subList(0, size - 10).clear();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                l lVar = (l) this.f4316b;
                if (lVar != null) {
                    lVar.a(gVar);
                    return;
                }
                return;
        }
    }

    public a(ViewfinderView viewfinderView) {
        this.f4316b = viewfinderView;
    }
}
