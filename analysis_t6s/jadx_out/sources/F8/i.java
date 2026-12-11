package F8;

import Nb.InterfaceC0242b;
import Nb.r;
import android.view.View;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.S;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.tool.BaseCbManager;
import io.reactivex.rxjava3.internal.operators.observable.C1882p;
import io.reactivex.rxjava3.internal.operators.observable.l0;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Nb.d, C4.j, BaseCbManager.CallbackImpl, o0.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1739b;

    public /* synthetic */ i(int i3, HistoryRecord historyRecord) {
        this.f1738a = i3;
        this.f1739b = historyRecord;
    }

    @Override // Nb.d
    public void a(InterfaceC0242b interfaceC0242b) {
        o this$0 = (o) this.f1739b;
        int i3 = this.f1738a;
        kotlin.jvm.internal.h.g(this$0, "this$0");
        try {
            Nb.o oVar = this$0.c;
            if (oVar == null) {
                kotlin.jvm.internal.h.n("notifyObservable");
                throw null;
            }
            TimeUnit timeUnit = TimeUnit.SECONDS;
            io.reactivex.rxjava3.internal.schedulers.d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
            Objects.requireNonNull(timeUnit, "unit is null");
            Objects.requireNonNull(dVar, "scheduler is null");
            int i10 = 0;
            interfaceC0242b.setCancellable(new j(i10, new C1882p(new l0(oVar, 10L, dVar, (r) null), new E8.a(interfaceC0242b, 1), i10).n(new Ac.e(this$0, 5), g.c, io.reactivex.rxjava3.internal.functions.c.c)));
            try {
                this$0.b(new byte[]{(byte) com.topstep.fitcloud.sdk.v2.ota.c.OTA_CMD_START.f26939a, (byte) i3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
            } catch (Exception e10) {
                interfaceC0242b.tryOnError(e10);
            }
        } catch (Exception e11) {
            interfaceC0242b.tryOnError(e11);
        }
    }

    @Override // C4.j
    public void invoke(Object obj) {
        ((S) obj).p((C) this.f1739b, this.f1738a);
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public void onCallback(Object obj) {
        ((IBluetoothEventCallback) obj).onHistoryRecordChange(this.f1738a, (HistoryRecord) this.f1739b);
    }

    @Override // o0.q
    public boolean perform(View view, o0.i iVar) {
        ((SideSheetBehavior) this.f1739b).w(this.f1738a);
        return true;
    }

    public /* synthetic */ i(Object obj, int i3) {
        this.f1739b = obj;
        this.f1738a = i3;
    }
}
