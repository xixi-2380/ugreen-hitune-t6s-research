package C4;

import android.os.Handler;
import android.os.Message;
import com.jieli.bluetooth_connect.impl.BluetoothBrEdr;
import com.jieli.bluetooth_connect.impl.BluetoothDiscovery;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.bluetooth_connect.impl.BluetoothPair;
import com.jieli.bluetooth_connect.tool.ReConnectHelper;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.jl_rcsp.task.logcat.ReadLogcatTask;
import com.jieli.jl_rcsp.task.nfc.NfcSyncTask;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f606b;

    public /* synthetic */ i(Object obj, int i3) {
        this.f605a = i3;
        this.f606b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f605a) {
            case 0:
                m mVar = (m) this.f606b;
                for (l lVar : mVar.f612d) {
                    k kVar = mVar.c;
                    if (!lVar.f609d && lVar.c) {
                        C0172g c0172gF = lVar.f608b.f();
                        lVar.f608b = new C0171f(0);
                        lVar.c = false;
                        kVar.a(lVar.f607a, c0172gF);
                    }
                    if (mVar.f611b.f565a.hasMessages(0)) {
                        return true;
                    }
                }
                return true;
            case 1:
                return ((BluetoothBrEdr) this.f606b).lambda$new$0(message);
            case 2:
                return ((BluetoothDiscovery) this.f606b).lambda$new$0(message);
            case 3:
                return ((BluetoothManager) this.f606b).lambda$new$0(message);
            case 4:
                return ((BluetoothPair) this.f606b).lambda$new$0(message);
            case 5:
                return ((ReConnectHelper) this.f606b).lambda$new$0(message);
            case 6:
                return ((com.jieli.jl_bt_ota.impl.BluetoothDiscovery) this.f606b).a(message);
            case 7:
                return ((TransferTask) this.f606b).a(message);
            case 8:
                return ((ReadLogcatTask) this.f606b).a(message);
            case 9:
                return ((NfcSyncTask) this.f606b).a(message);
            default:
                ((p199pa.d) this.f606b).getClass();
                int i3 = message.what;
                return true;
        }
    }
}
