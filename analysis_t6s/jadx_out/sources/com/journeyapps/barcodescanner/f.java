package com.journeyapps.barcodescanner;

import android.graphics.Rect;
import android.util.Log;
import com.ugreen.iot.R;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23628b;

    public /* synthetic */ f(Object obj, int i3) {
        this.f23627a = i3;
        this.f23628b = obj;
    }

    public final void a() {
        int i3 = this.f23627a;
        Object obj = this.f23628b;
        switch (i3) {
            case 0:
                Iterator it = ((BarcodeView) obj).j.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).a();
                }
                break;
            case 1:
                k kVar = (k) obj;
                if (kVar.k) {
                    Log.d("k", "Camera closed; finishing activity");
                    kVar.f23657a.finish();
                }
                break;
        }
    }

    public final void c(Exception exc) {
        switch (this.f23627a) {
            case 0:
                Iterator it = ((BarcodeView) this.f23628b).j.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).c(exc);
                }
                break;
            case 1:
                k kVar = (k) this.f23628b;
                kVar.b(kVar.f23657a.getString(R.string.zxing_msg_camera_framework_bug));
                break;
        }
    }

    public final void e() {
        switch (this.f23627a) {
            case 0:
                Iterator it = ((BarcodeView) this.f23628b).j.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).e();
                }
                break;
            case 1:
                break;
            default:
                ViewfinderView viewfinderView = (ViewfinderView) this.f23628b;
                g gVar = viewfinderView.f23621i;
                if (gVar != null) {
                    Rect framingRect = gVar.getFramingRect();
                    r previewSize = viewfinderView.f23621i.getPreviewSize();
                    if (framingRect != null && previewSize != null) {
                        viewfinderView.j = framingRect;
                        viewfinderView.k = previewSize;
                    }
                }
                viewfinderView.invalidate();
                break;
        }
    }

    public final void g() {
        switch (this.f23627a) {
            case 0:
                Iterator it = ((BarcodeView) this.f23628b).j.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).g();
                }
                break;
        }
    }

    public final void j() {
        switch (this.f23627a) {
            case 0:
                Iterator it = ((BarcodeView) this.f23628b).j.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).j();
                }
                break;
        }
    }

    private final void b() {
    }

    private final void f() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void k() {
    }

    private final void l() {
    }

    private final void d(Exception exc) {
    }
}
