package N;

import android.bluetooth.le.ScanRecord;
import android.os.Build;
import android.os.ParcelUuid;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p113i6.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements p126j6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3508b;

    public /* synthetic */ e(Object obj, Object obj2) {
        this.f3507a = obj;
        this.f3508b = obj2;
    }

    @Override // p126j6.b
    public byte[] a(int i3) {
        return ((ScanRecord) this.f3507a).getManufacturerSpecificData(i3);
    }

    @Override // p126j6.b
    public SparseArray b() {
        return ((ScanRecord) this.f3507a).getManufacturerSpecificData();
    }

    public AutofillId c(long j) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionE = M3.a.e(this.f3507a);
        a aVarC = F0.a.C((View) this.f3508b);
        Objects.requireNonNull(aVarC);
        return c.a(contentCaptureSessionE, M3.a.d(aVarC.f3506a), j);
    }

    @Override // p126j6.b
    public List d() {
        return ((ScanRecord) this.f3507a).getServiceUuids();
    }

    @Override // p126j6.b
    public List e() {
        ScanRecord scanRecord = (ScanRecord) this.f3507a;
        if (Build.VERSION.SDK_INT >= 29) {
            return scanRecord.getServiceSolicitationUuids();
        }
        t tVar = (t) this.f3508b;
        byte[] bytes = scanRecord.getBytes();
        tVar.getClass();
        return (List) t.b(bytes).f2553b;
    }

    @Override // p126j6.b
    public byte[] f(ParcelUuid parcelUuid) {
        return ((ScanRecord) this.f3507a).getServiceData(parcelUuid);
    }

    public j g(AutofillId autofillId, long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return new j(c.c(M3.a.e(this.f3507a), autofillId, j));
        }
        return null;
    }

    @Override // p126j6.b
    public byte[] getBytes() {
        return ((ScanRecord) this.f3507a).getBytes();
    }

    @Override // p126j6.b
    public String getDeviceName() {
        return ((ScanRecord) this.f3507a).getDeviceName();
    }

    public void h(AutofillId autofillId, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            c.e((ContentCaptureSession) this.f3507a, autofillId, str);
        }
    }

    public void i(ArrayList arrayList) {
        View view = (View) this.f3508b;
        int i3 = Build.VERSION.SDK_INT;
        Object obj = this.f3507a;
        if (i3 >= 34) {
            d.a((ContentCaptureSession) obj, arrayList);
            return;
        }
        if (i3 >= 29) {
            ContentCaptureSession contentCaptureSession = (ContentCaptureSession) obj;
            ViewStructure viewStructureB = c.b(contentCaptureSession, view);
            b.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            c.d(contentCaptureSession, viewStructureB);
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                c.d(contentCaptureSession, (ViewStructure) arrayList.get(i10));
            }
            ViewStructure viewStructureB2 = c.b(contentCaptureSession, view);
            b.a(viewStructureB2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            c.d(contentCaptureSession, viewStructureB2);
        }
    }

    public void j(long[] jArr) {
        View view = (View) this.f3508b;
        int i3 = Build.VERSION.SDK_INT;
        Object obj = this.f3507a;
        if (i3 >= 34) {
            ContentCaptureSession contentCaptureSessionE = M3.a.e(obj);
            a aVarC = F0.a.C(view);
            Objects.requireNonNull(aVarC);
            c.f(contentCaptureSessionE, M3.a.d(aVarC.f3506a), jArr);
            return;
        }
        if (i3 >= 29) {
            ContentCaptureSession contentCaptureSessionE2 = M3.a.e(obj);
            ViewStructure viewStructureB = c.b(contentCaptureSessionE2, view);
            b.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            c.d(contentCaptureSessionE2, viewStructureB);
            a aVarC2 = F0.a.C(view);
            Objects.requireNonNull(aVarC2);
            c.f(contentCaptureSessionE2, M3.a.d(aVarC2.f3506a), jArr);
            ViewStructure viewStructureB2 = c.b(contentCaptureSessionE2, view);
            b.a(viewStructureB2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            c.d(contentCaptureSessionE2, viewStructureB2);
        }
    }
}
