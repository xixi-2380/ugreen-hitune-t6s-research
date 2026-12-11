package M5;

import android.bluetooth.BluetoothAdapter;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.google.android.material.datepicker.MaterialCalendar;
import com.jmesh.blebase.state.BleScanState;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import p268w0.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3403b;
    public final Object c;

    public /* synthetic */ e(Object obj, int i3, int i10) {
        this.f3402a = i10;
        this.c = obj;
        this.f3403b = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        int i3 = 0;
        switch (this.f3402a) {
            case 0:
                try {
                    Thread.sleep(1500L);
                    synchronized (((M4.d) this.c)) {
                        try {
                            int i10 = this.f3403b;
                            M4.d dVar = (M4.d) this.c;
                            if (i10 == dVar.f3367b && ((BleScanState) dVar.f3368d) == BleScanState.STATE_IDLE) {
                                boolean zStartLeScan = ((BluetoothAdapter) J5.d.f2913a.f2917d).startLeScan(null, (d) dVar.f3369e);
                                M4.d dVar2 = (M4.d) this.c;
                                dVar2.c = false;
                                if (zStartLeScan) {
                                    dVar2.f3368d = BleScanState.STATE_SCANNING;
                                    ((d) dVar2.f3369e).b(true);
                                } else {
                                    ((d) dVar2.f3369e).d();
                                }
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Exception e10) {
                    synchronized (((M4.d) this.c)) {
                        try {
                            int i11 = this.f3403b;
                            M4.d dVar3 = (M4.d) this.c;
                            if (i11 == dVar3.f3367b && ((BleScanState) dVar3.f3368d) == BleScanState.STATE_IDLE) {
                                dVar3.c = false;
                                ((d) dVar3.f3369e).d();
                            }
                            boolean z10 = l.f27667a;
                            Log.e(LinkFormat.DOMAIN, "startLeScan-->" + e10.getMessage());
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            case 1:
                ((X4.c) this.c).i(this.f3403b);
                return;
            case 2:
                ((MaterialCalendar) this.c).f21157i.smoothScrollToPosition(this.f3403b);
                return;
            case 3:
                break;
            case 4:
                int i12 = this.f3403b;
                byte[] bArr = new byte[i12];
                p094h1.f fVar = (p094h1.f) this.c;
                System.arraycopy(fVar.f30767d.f35465f, 0, bArr, 0, i12);
                fVar.f30779r = p000a.b.p(bArr);
                fVar.getClass();
                p169n2.a.b("FileManage", "sendCrc--" + fVar.f30779r);
                return;
            case 5:
                int i13 = this.f3403b;
                byte[] bArr2 = new byte[i13];
                Ba.b bVar = (Ba.b) this.c;
                System.arraycopy(((p094h1.f) ((Ba.c) bVar.f376b).f378b).f30767d.f35465f, 0, bArr2, 0, i13);
                ((p094h1.f) ((Ba.c) bVar.f376b).f378b).f30779r = p000a.b.p(bArr2);
                ((p094h1.f) ((Ba.c) bVar.f376b).f378b).getClass();
                p169n2.a.b("FileManage", "sendCrc--" + ((p094h1.f) ((Ba.c) bVar.f376b).f378b).f30779r);
                return;
            case 6:
                com.ugreen.unisdk.h6magic.utlis.f fVar2 = (com.ugreen.unisdk.h6magic.utlis.f) this.c;
                int i14 = this.f3403b;
                p081g0.b bVar2 = (p081g0.b) fVar2.f29946b;
                if (bVar2 != null) {
                    bVar2.g(i14);
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                if (this.f3403b != 1) {
                    while (i3 < size) {
                        ((g) arrayList.get(i3)).a();
                        i3++;
                    }
                    return;
                } else {
                    while (i3 < size) {
                        ((g) arrayList.get(i3)).b();
                        i3++;
                    }
                    return;
                }
        }
        while (i3 < this.f3403b && (runnable = (Runnable) ((LinkedBlockingQueue) this.c).poll()) != null) {
            runnable.run();
            i3++;
        }
    }

    public e(int i3, LinkedBlockingQueue linkedBlockingQueue) {
        this.f3402a = 3;
        this.f3403b = i3;
        this.c = linkedBlockingQueue;
    }

    public e(List list, int i3, Throwable th) {
        this.f3402a = 7;
        com.bumptech.glide.e.g(list, "initCallbacks cannot be null");
        this.c = new ArrayList(list);
        this.f3403b = i3;
    }
}
