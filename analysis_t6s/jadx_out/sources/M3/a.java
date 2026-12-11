package M3;

import C4.C0172g;
import C4.j;
import C4.k;
import Ob.i;
import Y0.u;
import Y0.w;
import Y0.x;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.appcompat.widget.d1;
import kotlin.jvm.internal.h;
import p111i4.g;
import p242t2.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements j, k, i, e, g, w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3345a;

    public /* synthetic */ a(int i3) {
        this.f3345a = i3;
    }

    public static /* bridge */ /* synthetic */ AutofillId d(Object obj) {
        return (AutofillId) obj;
    }

    public static /* bridge */ /* synthetic */ ContentCaptureSession e(Object obj) {
        return (ContentCaptureSession) obj;
    }

    @Override // C4.k
    public void a(Object obj, C0172g c0172g) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    @Override // p242t2.e
    /* JADX INFO: renamed from: apply */
    public boolean mo0apply(Object obj) {
        p192p2.a it = (p192p2.a) obj;
        h.g(it, "it");
        return true;
    }

    @Override // p111i4.g
    public boolean b(int i3, int i10, int i11, int i12, int i13) {
        if (i10 == 67 && i11 == 79 && i12 == 77 && (i13 == 77 || i3 == 2)) {
            return true;
        }
        if (i10 == 77 && i11 == 76 && i12 == 76) {
            return i13 == 84 || i3 == 2;
        }
        return false;
    }

    @Override // Y0.w
    public void c(u uVar, x xVar, boolean z10) {
        switch (this.f3345a) {
            case 27:
                uVar.f(xVar);
                break;
            case 28:
                uVar.a(xVar);
                break;
            default:
                uVar.e(xVar);
                break;
        }
    }

    @Override // C4.j
    public void invoke(Object obj) {
        int i3 = this.f3345a;
        throw d1.h(obj);
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        Throwable it = (Throwable) obj;
        h.g(it, "it");
        return !(it instanceof IllegalStateException);
    }
}
