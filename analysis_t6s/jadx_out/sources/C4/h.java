package C4;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.content.IntentSender;
import androidx.activity.C0309l;
import com.facebook.react.jstasks.HeadlessJsTaskConfig;
import com.facebook.react.jstasks.HeadlessJsTaskContext;
import com.facebook.react.modules.toast.ToastModule;
import com.jieli.bluetooth_connect.data.HistoryRecordDbHelper;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import java.io.Serializable;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f603b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f604d;

    public /* synthetic */ h(Object obj, int i3, Object obj2, int i10) {
        this.f602a = i10;
        this.c = obj;
        this.f603b = i3;
        this.f604d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f602a) {
            case 0:
                CopyOnWriteArraySet<l> copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                j jVar = (j) this.f604d;
                for (l lVar : copyOnWriteArraySet) {
                    if (!lVar.f609d) {
                        int i3 = this.f603b;
                        if (i3 != -1) {
                            lVar.f608b.c(i3);
                        }
                        lVar.c = true;
                        jVar.invoke(lVar.f607a);
                    }
                }
                break;
            case 1:
                C0309l c0309l = (C0309l) this.c;
                Serializable serializable = ((p068f.a) this.f604d).f30285a;
                String str = (String) c0309l.f7495a.get(Integer.valueOf(this.f603b));
                if (str != null) {
                    androidx.activity.result.h hVar = (androidx.activity.result.h) c0309l.f7498e.get(str);
                    if ((hVar != null ? hVar.f7488a : null) == null) {
                        c0309l.f7500g.remove(str);
                        c0309l.f7499f.put(str, serializable);
                    } else {
                        androidx.activity.result.c cVar = hVar.f7488a;
                        kotlin.jvm.internal.h.e(cVar, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
                        if (c0309l.f7497d.remove(str)) {
                            cVar.onActivityResult(serializable);
                        }
                    }
                    break;
                }
                break;
            case 2:
                ((C0309l) this.c).a(this.f603b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f604d));
                break;
            case 3:
                ((androidx.profileinstaller.c) ((androidx.compose.foundation.lazy.staggeredgrid.n) this.c).c).h(this.f603b, this.f604d);
                break;
            case 4:
                ((HistoryRecordDbHelper) this.c).lambda$saveHistoryRecord$0((BluetoothDevice) this.f604d, this.f603b);
                break;
            case 5:
                BluetoothOTAManager.a((IActionCallback) this.c, (byte[]) this.f604d, this.f603b);
                break;
            case 6:
                ((HeadlessJsTaskContext) this.c).startTask((HeadlessJsTaskConfig) this.f604d, this.f603b);
                break;
            default:
                ToastModule.show$lambda$0((ToastModule) this.c, (String) this.f604d, this.f603b);
                break;
        }
    }

    public /* synthetic */ h(Object obj, Object obj2, int i3, int i10) {
        this.f602a = i10;
        this.c = obj;
        this.f604d = obj2;
        this.f603b = i3;
    }
}
