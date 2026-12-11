package com.facebook.react.packagerconnection;

import C4.AbstractC0166a;
import M4.d;
import Nb.p;
import Y5.f;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.fragment.app.AbstractC0924k0;
import com.facebook.react.bridge.Callback;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.runtime.ReactSurfaceImpl;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.layoutanimation.LayoutAnimationController;
import com.facebook.react.views.scroll.MaintainVisibleScrollPositionHelper;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.C1152v;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.P;
import com.google.android.exoplayer2.W;
import com.google.android.exoplayer2.e0;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.e;
import com.google.common.util.concurrent.w;
import com.jieli.bluetooth_connect.data.HistoryRecordDbHelper;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.jl_rcsp.task.UriTransferTask;
import com.journeyapps.barcodescanner.BarcodeView;
import com.journeyapps.barcodescanner.g;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.swmansion.rnscreens.C1395n;
import com.swmansion.rnscreens.C1396o;
import com.swmansion.rnscreens.InterfaceC1405y;
import com.swmansion.rnscreens.NativeProxy;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.worklets.AndroidUIScheduler;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.WelcomeActivity;
import com.ugreen.iot.ui.dialog.demo.b;
import com.ugreen.iot.ui.l;
import com.ugreen.iot.ui.n;
import com.ugreen.mimi.presentation.MimiProfileActivity;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.logging.Level;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.text.q;
import p085g5.c;
import p085g5.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20318b;

    public /* synthetic */ a(C1152v c1152v, W w) {
        this.f20317a = 8;
        this.f20318b = w;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x00c1 A[EXC_TOP_SPLITTER, LOOP:1: B:141:0x00c1->B:158:0x00c1, LOOP_START, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x00cd A[Catch: all -> 0x00e5, TryCatch #1 {all -> 0x00e5, blocks: (B:20:0x00c1, B:22:0x00cd, B:24:0x00db, B:26:0x00e1, B:29:0x00e7, B:30:0x00ed), top: B:141:0x00c1 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00e1 A[Catch: all -> 0x00e5, TryCatch #1 {all -> 0x00e5, blocks: (B:20:0x00c1, B:22:0x00cd, B:24:0x00db, B:26:0x00e1, B:29:0x00e7, B:30:0x00ed), top: B:141:0x00c1 }] */
    @Override // java.lang.Runnable
    public final void run() {
        p137k8.a aVar;
        p pVar;
        BleDisconnectedException bleDisconnectedException;
        int i3 = 2;
        boolean z10 = true;
        char c = 1;
        switch (this.f20317a) {
            case 0:
                ((ReconnectingWebSocket) this.f20318b).delayedReconnect();
                return;
            case 1:
                ReactInstance.initializeEagerTurboModules$lambda$3((ReactInstance) this.f20318b);
                return;
            case 2:
                ReactSurfaceImpl.clear$lambda$4((ReactSurfaceImpl) this.f20318b);
                return;
            case 3:
                ((com.facebook.react.uimanager.a) this.f20318b).invoke();
                return;
            case 4:
                ((com.facebook.react.uimanager.a) this.f20318b).invoke();
                return;
            case 5:
                ((b) this.f20318b).invoke();
                return;
            case 6:
                LayoutAnimationController.initializeFromConfig$lambda$0((Callback) this.f20318b);
                return;
            case 7:
                ((MaintainVisibleScrollPositionHelper) this.f20318b).computeTargetView();
                return;
            case 8:
                W w = (W) this.f20318b;
                try {
                    synchronized (w) {
                    }
                    try {
                        w.f20702a.a(w.f20704d, w.f20705e);
                        return;
                    } finally {
                        w.b(true);
                    }
                } catch (ExoPlaybackException e10) {
                    AbstractC0166a.l("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
                    throw new RuntimeException(e10);
                }
            case 9:
                ((e0) this.f20318b).d();
                return;
            case 10:
                ((e) this.f20318b).g();
                return;
            case 11:
                try {
                    AbstractC1141j.x((AutoCloseable) this.f20318b);
                    return;
                } catch (Exception e11) {
                    if (e11 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    w.f22113a.a().log(Level.WARNING, "thrown by close()", (Throwable) e11);
                    return;
                }
            case 12:
                ((HistoryRecordDbHelper) this.f20318b).lambda$clearAllHistoryRecord$4();
                return;
            case 13:
                ((TransferTask) this.f20318b).d();
                return;
            case 14:
                ((UriTransferTask) this.f20318b).l();
                return;
            case 15:
                g.a((BarcodeView) ((P) this.f20318b).f20693b);
                return;
            case 16:
                C1395n c1395n = (C1395n) this.f20318b;
                ConcurrentHashMap concurrentHashMap = NativeProxy.f26108a;
                if (c1395n.f26185p) {
                    return;
                }
                c1395n.f26185p = true;
                c1395n.d(c1395n);
                return;
            case 17:
                ((C1396o) this.f20318b).g();
                return;
            case 18:
                InterfaceC1405y interfaceC1405y = (InterfaceC1405y) this.f20318b;
                if (interfaceC1405y != null) {
                    ((ScreenFragment) interfaceC1405y).n().bringToFront();
                    return;
                }
                return;
            case 19:
                ((AndroidUIScheduler) this.f20318b).lambda$new$0();
                return;
            case 20:
                ((UIManagerModule) this.f20318b).getUIImplementation().dispatchViewUpdates(-1);
                return;
            case 21:
                com.ugreen.care.repo.device.setup.b bVar = (com.ugreen.care.repo.device.setup.b) this.f20318b;
                bVar.f27511f = false;
                bVar.a();
                return;
            case 22:
                ((f) this.f20318b).invoke();
                return;
            case 23:
                WelcomeActivity welcomeActivity = (WelcomeActivity) this.f20318b;
                if (welcomeActivity.f28457m || welcomeActivity.isFinishing() || welcomeActivity.isDestroyed()) {
                    return;
                }
                welcomeActivity.f28457m = true;
                String string = welcomeActivity.getString(R.string.personal_information_protection_terms);
                String string2 = welcomeActivity.getString(R.string.user_agreement);
                h.f(string2, "getString(...)");
                String string3 = welcomeActivity.getString(R.string.privacy_policy);
                h.f(string3, "getString(...)");
                String string4 = welcomeActivity.getString(R.string.personal_information_protection_terms_tip);
                h.f(string4, "getString(...)");
                SpannableString spannableString = new SpannableString(string4);
                int color = welcomeActivity.getColor(R.color.color_font_secondary);
                int color2 = welcomeActivity.getColor(R.color.color_font_primary);
                spannableString.setSpan(new ForegroundColorSpan(color), 0, string4.length(), 33);
                for (Pair pair : t.b0(new Pair(string2, new l(welcomeActivity, 4)), new Pair(string3, new l(welcomeActivity, 5)))) {
                    Object objComponent1 = pair.component1();
                    h.f(objComponent1, "component1(...)");
                    String str = (String) objComponent1;
                    p051dc.a aVar2 = (p051dc.a) pair.component2();
                    int iL0 = q.L0(string4, str, 0, false, 6);
                    if (iL0 >= 0) {
                        int length = str.length() + iL0;
                        spannableString.setSpan(new ForegroundColorSpan(color2), iL0, length, 33);
                        spannableString.setSpan(new com.ugreen.iot.ui.f(aVar2, color2, i3), iL0, length, 33);
                    }
                }
                com.ugreen.uikit.dialog.P pA = com.ugreen.uikit.dialog.e0.a(string, 0, false, 0, 0, spannableString, 0, welcomeActivity.getString(R.string.agree_and_continue), 0, welcomeActivity.getString(R.string.exit), null, 4191674);
                AbstractC0924k0 supportFragmentManager = welcomeActivity.getSupportFragmentManager();
                h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                com.ugreen.uikit.dialog.P.H(pA, supportFragmentManager, null, welcomeActivity, new n(welcomeActivity, c == true ? 1 : 0), 10);
                return;
            case 24:
                MimiProfileActivity mimiProfileActivity = (MimiProfileActivity) this.f20318b;
                if (mimiProfileActivity.isFinishing() || mimiProfileActivity.isDestroyed()) {
                    return;
                }
                mimiProfileActivity.finish();
                return;
            case 25:
                d dVar = (d) this.f20318b;
                dVar.c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) dVar.f3369e;
                androidx.customview.widget.g gVar = sideSheetBehavior.f21344i;
                if (gVar != null && gVar.h()) {
                    dVar.a(dVar.f3367b);
                    return;
                } else {
                    if (sideSheetBehavior.f21343h == 2) {
                        sideSheetBehavior.x(dVar.f3367b);
                        return;
                    }
                    return;
                }
            case 26:
                ((c) this.f20318b).s(true);
                return;
            case 27:
                k kVar = (k) this.f20318b;
                boolean zIsPopupShowing = kVar.f30510h.isPopupShowing();
                kVar.s(zIsPopupShowing);
                kVar.f30513m = zIsPopupShowing;
                return;
            case 28:
                ((TextInputLayout) this.f20318b).f21426d.requestLayout();
                return;
            default:
                p137k8.c cVar = (p137k8.c) this.f20318b;
                while (cVar.f33779d) {
                    try {
                        Object objTake = ((PriorityBlockingQueue) cVar.c.f29946b).take();
                        h.f(objTake, "q.take()");
                        p137k8.a aVar3 = (p137k8.a) objTake;
                        j8.a operation = aVar3.f33773a;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        h.g(operation, "operation");
                        Ne.b bVar2 = Ne.d.f3853a;
                        bVar2.o("Fc#Operation");
                        bVar2.b("STARTED  %s(%d)", operation.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(operation)));
                        bVar2.o("Fc#Operation");
                        bVar2.e("RUNNING  %s(%d)", operation.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(operation)));
                        z zVar = new z(8);
                        aVar3.a(zVar, cVar.f33778b);
                        zVar.O();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        bVar2.o("Fc#Operation");
                        bVar2.b("FINISHED  %s(%d) in %d ms", operation.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(operation)), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                    } catch (InterruptedException e12) {
                        synchronized (cVar) {
                            if (!cVar.f33779d) {
                                synchronized (cVar) {
                                    while (!((PriorityBlockingQueue) cVar.c.f29946b).isEmpty()) {
                                        try {
                                            aVar = (p137k8.a) ((PriorityBlockingQueue) cVar.c.f29946b).poll();
                                            if (aVar != null) {
                                                pVar = aVar.f33774b;
                                                bleDisconnectedException = cVar.f33780e;
                                                if (bleDisconnectedException != null) {
                                                    h.n("disconnectionException");
                                                    throw null;
                                                }
                                                pVar.tryOnError(bleDisconnectedException);
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    Ne.b bVar3 = Ne.d.f3853a;
                                    bVar3.o("Fc#OperationQueue");
                                    bVar3.b("Terminated (%s)", cVar.f33777a);
                                    return;
                                }
                            }
                            Ne.b bVar4 = Ne.d.f3853a;
                            bVar4.o("Fc#OperationQueue");
                            bVar4.n(e12, "Error while processing connection operation queue", new Object[0]);
                        }
                    }
                }
                synchronized (cVar) {
                    while (!((PriorityBlockingQueue) cVar.c.f29946b).isEmpty()) {
                        aVar = (p137k8.a) ((PriorityBlockingQueue) cVar.c.f29946b).poll();
                        if (aVar != null) {
                            pVar = aVar.f33774b;
                            bleDisconnectedException = cVar.f33780e;
                            if (bleDisconnectedException != null) {
                                h.n("disconnectionException");
                                throw null;
                            }
                            pVar.tryOnError(bleDisconnectedException);
                        }
                    }
                }
                Ne.b bVar5 = Ne.d.f3853a;
                bVar5.o("Fc#OperationQueue");
                bVar5.b("Terminated (%s)", cVar.f33777a);
                return;
        }
    }

    public /* synthetic */ a(Object obj, int i3) {
        this.f20317a = i3;
        this.f20318b = obj;
    }
}
