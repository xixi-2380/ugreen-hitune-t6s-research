package p210q8;

import Nb.p;
import Nb.q;
import Ob.f;
import android.app.ActivityManager;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.h;
import no.nordicsemi.android.dfu.DfuServiceController;
import no.nordicsemi.android.dfu.DfuServiceInitiator;
import no.nordicsemi.android.dfu.DfuServiceListenerHelper;
import p021b8.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37463a;

    public p(Context context) {
        h.g(context, "context");
        this.f37463a = context;
    }

    public static final void b(final p pVar, BluetoothDevice device, File file, Nb.p pVar2) {
        h.g(device, "$device");
        h.g(file, "$file");
        String name = l.class.getName();
        Context context = pVar.f37463a;
        Object systemService = context.getSystemService("activity");
        h.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        Iterator<ActivityManager.RunningServiceInfo> it = ((ActivityManager) systemService).getRunningServices(Integer.MAX_VALUE).iterator();
        while (it.hasNext()) {
            if (name.equals(it.next().service.getClassName())) {
                pVar2.tryOnError(c.e(FcDfuException.Companion, 2147483646, 6));
                return;
            }
        }
        new Ref$IntRef();
        final o oVar = new o();
        DfuServiceListenerHelper.registerProgressListener(context, oVar);
        DfuServiceInitiator forceDfu = new DfuServiceInitiator(device.getAddress()).setDeviceName(device.getName()).setKeepBond(false).setForceDfu(false);
        int i3 = Build.VERSION.SDK_INT;
        DfuServiceInitiator unsafeExperimentalButtonlessServiceInSecureDfuEnabled = forceDfu.setPacketsReceiptNotificationsEnabled(false).setPacketsReceiptNotificationsValue(12).setPrepareDataObjectDelay(400L).setUnsafeExperimentalButtonlessServiceInSecureDfuEnabled(true);
        unsafeExperimentalButtonlessServiceInSecureDfuEnabled.setZip((Uri) null, file.getAbsolutePath());
        if (i3 >= 26) {
            DfuServiceInitiator.createDfuNotificationChannel(context);
            unsafeExperimentalButtonlessServiceInSecureDfuEnabled.setForeground(true);
        }
        unsafeExperimentalButtonlessServiceInSecureDfuEnabled.setDisableNotification(true);
        final DfuServiceController dfuServiceControllerStart = unsafeExperimentalButtonlessServiceInSecureDfuEnabled.start(context, l.class);
        pVar2.setCancellable(new f() { // from class: q8.n
            @Override // Ob.f
            public final void cancel() {
                p.c(this.f37461a, oVar, dfuServiceControllerStart);
            }
        });
    }

    public static final void c(p pVar, o oVar, DfuServiceController dfuServiceController) {
        DfuServiceListenerHelper.unregisterProgressListener(pVar.f37463a, oVar);
        dfuServiceController.abort();
    }

    @Override // p210q8.r
    public final C1869c a(final File file, final BluetoothDevice device, boolean z10) {
        h.g(file, "file");
        h.g(device, "device");
        return new C1869c(new q() { // from class: q8.m
            @Override // Nb.q
            public final void o(p pVar) {
                p.b(this.f37459a, device, file, pVar);
            }
        }, 1);
    }

    @Override // p210q8.r
    public final void release() {
    }
}
