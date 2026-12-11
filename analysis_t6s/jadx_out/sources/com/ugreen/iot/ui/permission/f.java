package com.ugreen.iot.ui.permission;

import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0910d0;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0949g;
import com.facebook.react.runtime.q;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.utils.l;
import com.ugreen.common.utils.m;
import com.ugreen.common.utils.n;
import com.ugreen.iot.R;
import com.ugreen.iot.base.k;
import com.ugreen.uikit.dialog.P;
import com.ugreen.uikit.dialog.e0;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements InterfaceC0949g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f28826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FunctionReferenceImpl f28827b;
    public final Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f28828d = kotlin.d.b(new b(this, 0));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f28829e = kotlin.d.b(new b(this, 1));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.activity.result.f f28830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.activity.result.f f28831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.activity.result.f f28832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f28833i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f28834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f28835m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public BleBlockReason f28836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public BleBlockReason f28837o;

    /* JADX WARN: Multi-variable type inference failed */
    public f(k kVar, Function1 function1, BleBlockReason bleBlockReason, Function1 function2) {
        this.f28826a = kVar;
        this.f28827b = (FunctionReferenceImpl) function1;
        this.c = function2;
        final int i3 = 0;
        this.f28830f = kVar.registerForActivityResult(new C0910d0(3), new androidx.activity.result.c(this) { // from class: com.ugreen.iot.ui.permission.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f28822b;

            {
                this.f28822b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                androidx.activity.result.b it = (androidx.activity.result.b) obj;
                switch (i3) {
                    case 0:
                        h.g(it, "it");
                        this.f28822b.i();
                        break;
                    case 1:
                        h.g(it, "it");
                        this.f28822b.i();
                        break;
                    default:
                        h.g(it, "it");
                        this.f28822b.i();
                        break;
                }
            }
        });
        final int i10 = 1;
        this.f28831g = kVar.registerForActivityResult(new C0910d0(3), new androidx.activity.result.c(this) { // from class: com.ugreen.iot.ui.permission.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f28822b;

            {
                this.f28822b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                androidx.activity.result.b it = (androidx.activity.result.b) obj;
                switch (i10) {
                    case 0:
                        h.g(it, "it");
                        this.f28822b.i();
                        break;
                    case 1:
                        h.g(it, "it");
                        this.f28822b.i();
                        break;
                    default:
                        h.g(it, "it");
                        this.f28822b.i();
                        break;
                }
            }
        });
        final int i11 = 2;
        this.f28832h = kVar.registerForActivityResult(new C0910d0(3), new androidx.activity.result.c(this) { // from class: com.ugreen.iot.ui.permission.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f28822b;

            {
                this.f28822b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                androidx.activity.result.b it = (androidx.activity.result.b) obj;
                switch (i11) {
                    case 0:
                        h.g(it, "it");
                        this.f28822b.i();
                        break;
                    case 1:
                        h.g(it, "it");
                        this.f28822b.i();
                        break;
                    default:
                        h.g(it, "it");
                        this.f28822b.i();
                        break;
                }
            }
        });
        this.f28833i = new g(false, bleBlockReason == BleBlockReason.PERMISSION_DENIED ? BlePermissionState.PERMANENTLY_DENIED : BlePermissionState.UNKNOWN, false, Build.VERSION.SDK_INT >= 31);
        this.f28836n = bleBlockReason;
        kVar.getLifecycle().a(this);
    }

    public static boolean e() {
        Object objM708constructorimpl;
        try {
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(J5.d.f2913a.b()));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        return ((Boolean) objM708constructorimpl).booleanValue();
    }

    public static void k(f fVar, int i3, String str, int i10, int i11, String str2, BleBlockReason bleBlockReason, p051dc.a aVar, int i12) {
        k kVar = fVar.f28826a;
        String str3 = (i12 & 2) != 0 ? null : str;
        int i13 = (i12 & 4) != 0 ? 0 : R.string.ble_permission_turn_on_bluetooth_content;
        int i14 = (i12 & 8) != 0 ? 0 : i10;
        int i15 = (i12 & 16) == 0 ? R.raw.lottie_ble_enable_guide : 0;
        if (kVar.getSupportFragmentManager().R() || kVar.getSupportFragmentManager().E(str2) != null) {
            fVar.f28837o = null;
            return;
        }
        P pA = e0.a(null, i3, false, i14, i15, str3, i13, null, i11, null, 400, 4061965);
        AbstractC0924k0 supportFragmentManager = kVar.getSupportFragmentManager();
        h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        P.H(pA, supportFragmentManager, str2, kVar, new q(fVar, bleBlockReason, aVar), 8);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.FunctionReferenceImpl] */
    public final void b(g gVar) {
        BleBlockReason bleBlockReasonB = this.f28833i.b();
        this.f28833i = gVar;
        this.f28827b.invoke(gVar);
        BleBlockReason bleBlockReasonB2 = gVar.b();
        Function1 function1 = this.c;
        if (bleBlockReasonB2 != bleBlockReasonB && this.f28836n != gVar.b() && this.f28836n != null) {
            this.f28836n = null;
            function1.invoke(null);
        }
        BleBlockReason bleBlockReasonB3 = gVar.b();
        if (bleBlockReasonB3 == null) {
            if (this.f28836n == null) {
                return;
            }
            this.f28836n = null;
            function1.invoke(null);
            return;
        }
        int[] iArr = e.f28825a;
        int i3 = iArr[bleBlockReasonB3.ordinal()];
        if (i3 != 1) {
            if (i3 != 2 && i3 != 3) {
                return;
            }
        } else if (gVar.f28839b != BlePermissionState.PERMANENTLY_DENIED) {
            return;
        }
        if (this.f28836n == bleBlockReasonB3 || this.f28837o == bleBlockReasonB3) {
            return;
        }
        this.f28837o = bleBlockReasonB3;
        int i10 = iArr[bleBlockReasonB3.ordinal()];
        k kVar = this.f28826a;
        if (i10 != 1) {
            if (i10 == 2) {
                k(this, R.string.ble_permission_turn_on_bluetooth_title, null, 0, R.string.got_it, "BleScanBluetoothDialog", BleBlockReason.BLUETOOTH_DISABLED, new BlePermissionController$showBluetoothEnableDialog$1(this), 10);
                return;
            } else {
                if (i10 != 3) {
                    return;
                }
                k(this, R.string.ble_permission_turn_on_gps_title, kVar.getString(R.string.ble_permission_turn_on_gps_content, kVar.getString(R.string.app_name)), R.mipmap.img_location_enable_guide, R.string.permission_status_disabled, "BleScanLocationDialog", BleBlockReason.LOCATION_DISABLED, new BlePermissionController$showLocationEnableDialog$1(this), 20);
                return;
            }
        }
        String string = kVar.getString(R.string.app_name);
        h.f(string, "getString(...)");
        if (Build.VERSION.SDK_INT >= 31) {
            k(this, R.string.ble_permission_turn_on_bluetooth_permission_title, kVar.getString(R.string.ble_permission_turn_on_bluetooth_permission_content, string), R.mipmap.img_ble_permission, R.string.permission_status_disabled, "BleScanPermissionDialog", BleBlockReason.PERMISSION_DENIED, new BlePermissionController$showPermissionSettingsDialog$1(this), 20);
        } else {
            k(this, R.string.ble_permission_turn_on_location_title, kVar.getString(R.string.ble_permission_turn_on_location_content, string), R.mipmap.img_location_enable_guide, R.string.permission_status_disabled, "BleScanPermissionDialog", BleBlockReason.PERMISSION_DENIED, new BlePermissionController$showPermissionSettingsDialog$2(this), 20);
        }
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void c(C owner) {
        h.g(owner, "owner");
        if (this.j) {
            i();
        }
    }

    public final void f(androidx.activity.result.f fVar, Intent intent) {
        try {
            fVar.a(intent);
        } catch (ActivityNotFoundException unused) {
            i();
        } catch (IllegalStateException unused2) {
            i();
        } catch (SecurityException unused3) {
            i();
        }
    }

    public final void g() {
        BleBlockReason bleBlockReasonB = this.f28833i.b();
        int i3 = bleBlockReasonB == null ? -1 : e.f28825a[bleBlockReasonB.ordinal()];
        if (i3 == 1) {
            if (this.f28833i.f28839b == BlePermissionState.PERMANENTLY_DENIED) {
                h();
                return;
            } else {
                j();
                return;
            }
        }
        if (i3 == 2) {
            f(this.f28830f, new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
        } else {
            if (i3 != 3) {
                return;
            }
            f(this.f28831g, new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        }
    }

    public final void h() {
        f(this.f28832h, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", this.f28826a.getPackageName(), null)));
    }

    public final g i() {
        BlePermissionState blePermissionState;
        MMKV mmkv = n.f27696a;
        if (n.a(this.f28826a)) {
            blePermissionState = BlePermissionState.GRANTED;
        } else if (this.f28835m) {
            blePermissionState = BlePermissionState.REQUESTING;
        } else {
            BlePermissionState blePermissionState2 = this.f28833i.f28839b;
            BlePermissionState blePermissionState3 = BlePermissionState.PERMANENTLY_DENIED;
            blePermissionState = blePermissionState2 == blePermissionState3 ? blePermissionState3 : BlePermissionState.DENIED;
        }
        g gVar = new g(J5.d.f2913a.c(), blePermissionState, e(), Build.VERSION.SDK_INT >= 31 || ((m) this.f28828d.getValue()).a());
        b(gVar);
        return gVar;
    }

    public final void j() {
        if (this.f28835m || !this.j) {
            return;
        }
        k kVar = this.f28826a;
        if (n.a(kVar)) {
            i();
            return;
        }
        this.f28835m = true;
        b(g.a(this.f28833i, BlePermissionState.REQUESTING, false, false, 13));
        D.A(A.h(kVar), null, null, new BlePermissionController$requestPermission$1(this, null), 3);
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onDestroy(C c) {
        if (this.k) {
            com.ugreen.common.utils.a aVar = (com.ugreen.common.utils.a) this.f28829e.getValue();
            aVar.getClass();
            try {
                aVar.f27679a.unregisterReceiver(aVar.c);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            m mVar = (m) this.f28828d.getValue();
            l lVar = mVar.c;
            if (lVar != null) {
                mVar.f27694a.getContentResolver().unregisterContentObserver(lVar);
                mVar.c = null;
            }
            this.k = false;
        }
        this.f28826a.getLifecycle().c(this);
    }

    public final void start() {
        if (!this.j) {
            this.j = true;
            if (!this.k) {
                com.ugreen.common.utils.a aVar = (com.ugreen.common.utils.a) this.f28829e.getValue();
                aVar.getClass();
                aVar.c = new B6.a(aVar);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
                aVar.f27679a.registerReceiver(aVar.c, intentFilter);
                if (Build.VERSION.SDK_INT < 31) {
                    m mVar = (m) this.f28828d.getValue();
                    a aVar2 = new a(this, 1);
                    mVar.getClass();
                    Context context = mVar.f27694a;
                    l lVar = mVar.c;
                    if (lVar != null) {
                        context.getContentResolver().unregisterContentObserver(lVar);
                        mVar.c = null;
                    }
                    mVar.c = new l(aVar2, mVar, new Handler(Looper.getMainLooper()));
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Secure.getUriFor("location_mode");
                    l lVar2 = mVar.c;
                    h.d(lVar2);
                    contentResolver.registerContentObserver(uriFor, false, lVar2);
                }
                this.k = true;
            }
        }
        g gVarI = i();
        if (this.f28834l || gVarI.f28839b == BlePermissionState.GRANTED || !gVarI.f28838a) {
            return;
        }
        this.f28834l = true;
        j();
    }
}
