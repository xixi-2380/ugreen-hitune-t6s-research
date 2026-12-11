package I5;

import android.os.Looper;
import android.util.Log;
import com.jmesh.blebase.exception.BleException;
import com.jmesh.blebase.exception.OtherException;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends L5.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2671f;

    public /* synthetic */ e(Object obj, int i3) {
        this.f2670e = i3;
        this.f2671f = obj;
    }

    public final void c(BleException bleException) {
        switch (this.f2670e) {
            case 0:
                ((Function1) this.f2671f).invoke(Boolean.FALSE);
                break;
            default:
                e eVar = (e) ((J5.e) this.f2671f).f2920g;
                if (eVar != null) {
                    eVar.c(new OtherException("exception occur while writing: " + bleException.getDescription()));
                }
                break;
        }
    }

    public final void d(int i3, int i10, byte[] bArr) {
        int i11 = this.f2670e;
        Object obj = this.f2671f;
        switch (i11) {
            case 0:
                if (i3 >= i10) {
                    ((Function1) obj).invoke(Boolean.TRUE);
                }
                break;
            default:
                J5.e eVar = (J5.e) obj;
                com.jmesh.blebase.bluetooth.b bVar = (com.jmesh.blebase.bluetooth.b) eVar.c;
                int size = eVar.f2915a - ((LinkedList) eVar.f2921h).size();
                if (((e) eVar.f2920g) != null) {
                    Log.e("e", "onSplit_writesuccess");
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    ((e) eVar.f2920g).d(size, eVar.f2915a, bArr);
                }
                if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
                    eVar.e();
                } else {
                    bVar.sendMessage(bVar.obtainMessage(51));
                }
                break;
        }
    }
}
