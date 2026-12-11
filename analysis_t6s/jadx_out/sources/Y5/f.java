package Y5;

import C4.C0168c;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothHeadset;
import android.content.Context;
import android.content.Intent;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.p;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.L0;
import androidx.core.view.X;
import androidx.fragment.app.M;
import com.facebook.react.views.modal.ReactModalHostView;
import com.google.common.reflect.x;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.ugreen.aiaudio.platform.android.y;
import com.ugreen.common.utils.q;
import com.ugreen.data.EnvData;
import com.ugreen.iot.ui.dev.ManualScanDeviceActivity;
import com.ugreen.iot.ui.dev.ScanDeviceActivity;
import com.ugreen.iot.ui.dialog.u;
import com.ugreen.iot.ui.dialog.w;
import com.ugreen.iot.ui.permission.BleBlockReason;
import com.ugreen.uikit.dialog.Y;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6251b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(int i3, Object obj, Object obj2) {
        this.f6250a = i3;
        this.f6251b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:264:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:267:0x0401  */
    /* JADX WARN: Code duplicated, block: B:269:0x040b A[LOOP:2: B:265:0x03fb->B:269:0x040b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:274:0x0419  */
    /* JADX WARN: Code duplicated, block: B:276:0x0422  */
    /* JADX WARN: Code duplicated, block: B:279:0x042b  */
    /* JADX WARN: Code duplicated, block: B:280:0x042e  */
    /* JADX WARN: Code duplicated, block: B:282:0x0432  */
    /* JADX WARN: Code duplicated, block: B:284:0x0436  */
    /* JADX WARN: Code duplicated, block: B:286:0x043a  */
    /* JADX WARN: Code duplicated, block: B:326:0x0411 A[SYNTHETIC] */
    @Override // p051dc.a
    public final Object invoke() {
        l lVar;
        l lVar2;
        b bVar;
        l lVar3;
        l lVar4;
        int i3 = this.f6250a;
        kotlin.m mVar = kotlin.m.f33901a;
        Object obj = this.c;
        Object obj2 = this.f6251b;
        switch (i3) {
            case 0:
                i iVar = (i) obj2;
                Map map = (Map) obj;
                kotlin.jvm.internal.h.d(map);
                if (iVar.l()) {
                    l lVar5 = iVar.c;
                    if (lVar5 == null) {
                        kotlin.jvm.internal.h.n("pb");
                        throw null;
                    }
                    lVar5.f6277i.clear();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        if (((Boolean) entry.getValue()).booleanValue()) {
                            l lVar6 = iVar.c;
                            if (lVar6 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar6.f6277i.add(str);
                            l lVar7 = iVar.c;
                            if (lVar7 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar7.j.remove(str);
                            l lVar8 = iVar.c;
                            if (lVar8 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar8.k.remove(str);
                        } else if (iVar.shouldShowRequestPermissionRationale(str)) {
                            arrayList.add(str);
                            l lVar9 = iVar.c;
                            if (lVar9 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar9.j.add(str);
                        } else {
                            arrayList2.add(str);
                            l lVar10 = iVar.c;
                            if (lVar10 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar10.k.add(str);
                            l lVar11 = iVar.c;
                            if (lVar11 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar11.j.remove(str);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 34) {
                        l lVar12 = iVar.c;
                        if (lVar12 == null) {
                            kotlin.jvm.internal.h.n("pb");
                            throw null;
                        }
                        if (lVar12.f6277i.contains(PermissionConfig.READ_MEDIA_VISUAL_USER_SELECTED)) {
                            l lVar13 = iVar.c;
                            if (lVar13 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            if (lVar13.j.contains(PermissionConfig.READ_MEDIA_IMAGES)) {
                                l lVar14 = iVar.c;
                                if (lVar14 == null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                lVar14.j.remove(PermissionConfig.READ_MEDIA_IMAGES);
                                arrayList.remove(PermissionConfig.READ_MEDIA_IMAGES);
                                l lVar15 = iVar.c;
                                if (lVar15 == null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                lVar15.f6279m.add(PermissionConfig.READ_MEDIA_IMAGES);
                            } else {
                                l lVar16 = iVar.c;
                                if (lVar16 == null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                if (lVar16.k.contains(PermissionConfig.READ_MEDIA_IMAGES)) {
                                    l lVar17 = iVar.c;
                                    if (lVar17 == null) {
                                        kotlin.jvm.internal.h.n("pb");
                                        throw null;
                                    }
                                    lVar17.k.remove(PermissionConfig.READ_MEDIA_IMAGES);
                                    arrayList2.remove(PermissionConfig.READ_MEDIA_IMAGES);
                                    l lVar18 = iVar.c;
                                    if (lVar18 == null) {
                                        kotlin.jvm.internal.h.n("pb");
                                        throw null;
                                    }
                                    lVar18.f6279m.add(PermissionConfig.READ_MEDIA_IMAGES);
                                }
                            }
                            l lVar19 = iVar.c;
                            if (lVar19 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            if (lVar19.j.contains(PermissionConfig.READ_MEDIA_VIDEO)) {
                                l lVar20 = iVar.c;
                                if (lVar20 == null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                lVar20.j.remove(PermissionConfig.READ_MEDIA_VIDEO);
                                arrayList.remove(PermissionConfig.READ_MEDIA_VIDEO);
                                l lVar21 = iVar.c;
                                if (lVar21 == null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                lVar21.f6279m.add(PermissionConfig.READ_MEDIA_VIDEO);
                            } else {
                                l lVar22 = iVar.c;
                                if (lVar22 == null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                if (lVar22.k.contains(PermissionConfig.READ_MEDIA_VIDEO)) {
                                    l lVar23 = iVar.c;
                                    if (lVar23 == null) {
                                        kotlin.jvm.internal.h.n("pb");
                                        throw null;
                                    }
                                    lVar23.k.remove(PermissionConfig.READ_MEDIA_VIDEO);
                                    arrayList2.remove(PermissionConfig.READ_MEDIA_VIDEO);
                                    l lVar24 = iVar.c;
                                    if (lVar24 == null) {
                                        kotlin.jvm.internal.h.n("pb");
                                        throw null;
                                    }
                                    lVar24.f6279m.add(PermissionConfig.READ_MEDIA_VIDEO);
                                }
                            }
                        }
                    }
                    ArrayList<String> arrayList3 = new ArrayList();
                    l lVar25 = iVar.c;
                    if (lVar25 == null) {
                        kotlin.jvm.internal.h.n("pb");
                        throw null;
                    }
                    arrayList3.addAll(lVar25.j);
                    l lVar26 = iVar.c;
                    if (lVar26 == null) {
                        kotlin.jvm.internal.h.n("pb");
                        throw null;
                    }
                    arrayList3.addAll(lVar26.k);
                    for (String str2 : arrayList3) {
                        if (T4.c.a(iVar.requireContext(), str2) == 0) {
                            l lVar27 = iVar.c;
                            if (lVar27 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar27.j.remove(str2);
                            l lVar28 = iVar.c;
                            if (lVar28 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar28.f6277i.add(str2);
                        }
                    }
                    l lVar29 = iVar.c;
                    if (lVar29 == null) {
                        kotlin.jvm.internal.h.n("pb");
                        throw null;
                    }
                    int size = lVar29.f6277i.size();
                    l lVar30 = iVar.c;
                    if (lVar30 == null) {
                        kotlin.jvm.internal.h.n("pb");
                        throw null;
                    }
                    if (size == lVar30.f6272d.size()) {
                        b bVar2 = iVar.f6257d;
                        if (bVar2 == null) {
                            kotlin.jvm.internal.h.n("task");
                            throw null;
                        }
                        ((a) bVar2).b();
                    } else {
                        l lVar31 = iVar.c;
                        if (lVar31 == null) {
                            kotlin.jvm.internal.h.n("pb");
                            throw null;
                        }
                        if (lVar31.f6282p == null || arrayList.isEmpty()) {
                            l lVar32 = iVar.c;
                            if (lVar32 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            if (lVar32.f6283q != null) {
                                if (arrayList2.isEmpty()) {
                                    l lVar33 = iVar.c;
                                    if (lVar33 == null) {
                                        kotlin.jvm.internal.h.n("pb");
                                        throw null;
                                    }
                                    if (!lVar33.f6278l.isEmpty()) {
                                    }
                                    lVar4 = iVar.c;
                                    if (lVar4 == null) {
                                        kotlin.jvm.internal.h.n("pb");
                                        throw null;
                                    }
                                    lVar4.f6275g = false;
                                }
                                l lVar34 = iVar.c;
                                if (lVar34 == null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                lVar34.f6278l.clear();
                                l lVar35 = iVar.c;
                                if (lVar35 == null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                x xVar = lVar35.f6283q;
                                kotlin.jvm.internal.h.d(xVar);
                                b bVar3 = iVar.f6257d;
                                if (bVar3 == null) {
                                    kotlin.jvm.internal.h.n("task");
                                    throw null;
                                }
                                X1.b bVar4 = ((a) bVar3).f6244d;
                                l lVar36 = iVar.c;
                                if (lVar36 == null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                xVar.x(bVar4, new ArrayList(lVar36.k));
                            }
                            lVar = iVar.c;
                            if (lVar != null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            for (String str3 : lVar.f6279m) {
                                lVar3 = iVar.c;
                                if (lVar3 != null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                lVar3.j.add(str3);
                            }
                            lVar2 = iVar.c;
                            if (lVar2 != null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar2.f6279m.clear();
                            bVar = iVar.f6257d;
                            if (bVar != null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            ((a) bVar).b();
                            lVar4 = iVar.c;
                            if (lVar4 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar4.f6275g = false;
                        } else {
                            l lVar37 = iVar.c;
                            if (lVar37 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            I2.b bVar5 = lVar37.f6282p;
                            if (bVar5 == null) {
                                kotlin.jvm.internal.h.d(null);
                                if (iVar.f6257d == null) {
                                    kotlin.jvm.internal.h.n("task");
                                    throw null;
                                }
                                l lVar38 = iVar.c;
                                if (lVar38 == null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                new ArrayList(lVar38.j);
                                throw null;
                            }
                            b bVar6 = iVar.f6257d;
                            if (bVar6 == null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            c cVar = ((a) bVar6).c;
                            l lVar39 = iVar.c;
                            if (lVar39 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            bVar5.c(cVar, new ArrayList(lVar39.j), false);
                            l lVar40 = iVar.c;
                            if (lVar40 == null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar40.f6278l.addAll(arrayList2);
                        }
                        l lVar41 = iVar.c;
                        if (lVar41 == null) {
                            kotlin.jvm.internal.h.n("pb");
                            throw null;
                        }
                        if (!lVar41.f6275g) {
                            lVar = iVar.c;
                            if (lVar != null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            while (r1.hasNext()) {
                                lVar3 = iVar.c;
                                if (lVar3 != null) {
                                    kotlin.jvm.internal.h.n("pb");
                                    throw null;
                                }
                                lVar3.j.add(str3);
                            }
                            lVar2 = iVar.c;
                            if (lVar2 != null) {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                            lVar2.f6279m.clear();
                            bVar = iVar.f6257d;
                            if (bVar != null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            ((a) bVar).b();
                        }
                        lVar4 = iVar.c;
                        if (lVar4 == null) {
                            kotlin.jvm.internal.h.n("pb");
                            throw null;
                        }
                        lVar4.f6275g = false;
                    }
                }
                return mVar;
            case 1:
                return ReactModalHostView.showOrUpdate$lambda$3((ReactModalHostView) obj2, (p) obj);
            case 2:
                return Integer.valueOf(((AudioManager) ((N.a) obj2).f3506a).abandonAudioFocus((com.ugreen.aiaudio.platform.android.e) obj));
            case 3:
                return Integer.valueOf(y.b((N.a) obj2, (AudioFocusRequest) obj));
            case 4:
                M m2 = (M) obj2;
                String str4 = (String) obj;
                Handler handler = q.f27702a;
                Window window = m2.getWindow();
                View decorView = window != null ? window.getDecorView() : null;
                if (decorView == null || !decorView.isAttachedToWindow()) {
                    q.a(m2, str4);
                } else {
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    L0 l0A = X.a(decorView);
                    if (l0A == null || !l0A.f12715a.q(8)) {
                        q.a(m2, str4);
                    } else {
                        Context applicationContext = m2.getApplicationContext();
                        kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                        InputMethodManager inputMethodManager = (InputMethodManager) applicationContext.getSystemService(InputMethodManager.class);
                        if (inputMethodManager != null) {
                            inputMethodManager.hideSoftInputFromWindow(decorView.getWindowToken(), 0);
                        }
                        C0168c c0168c = new C0168c();
                        c0168c.f591a = false;
                        com.facebook.react.devsupport.f fVar = new com.facebook.react.devsupport.f(c0168c, decorView, applicationContext, str4, 4);
                        AbstractC0872f0.q(decorView, new com.ugreen.common.utils.p(c0168c, decorView, fVar, applicationContext, str4));
                        q.f27702a.postDelayed(fVar, 800L);
                    }
                }
                return mVar;
            case 5:
                ManualScanDeviceActivity manualScanDeviceActivity = (ManualScanDeviceActivity) obj2;
                com.ugreen.iot.ui.dialog.g gVar = (com.ugreen.iot.ui.dialog.g) obj;
                int i10 = ManualScanDeviceActivity.f28486q;
                String strJ = manualScanDeviceActivity.f28352b.j("AppUpdateFileUrl", "");
                kotlin.jvm.internal.h.d(strJ);
                if (!kotlin.text.q.N0(strJ)) {
                    manualScanDeviceActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
                }
                gVar.dismiss();
                return mVar;
            case 6:
                ScanDeviceActivity scanDeviceActivity = (ScanDeviceActivity) obj;
                int i11 = ScanDeviceActivity.w;
                ((com.ugreen.iot.ui.dialog.g) obj2).dismiss();
                String strJ2 = scanDeviceActivity.f28352b.j("AppUpdateFileUrl", "");
                kotlin.jvm.internal.h.d(strJ2);
                if (!kotlin.text.q.N0(strJ2)) {
                    scanDeviceActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ2)));
                }
                return mVar;
            case 7:
                ((u) obj2).a().n((EnvData) obj);
                return mVar;
            case 8:
                w wVar = (w) obj2;
                if (((Y) wVar.f28659g) == ((Y) obj)) {
                    wVar.f28659g = null;
                }
                return mVar;
            case 9:
                com.ugreen.iot.ui.permission.f fVar2 = (com.ugreen.iot.ui.permission.f) obj2;
                BleBlockReason bleBlockReason = (BleBlockReason) obj;
                fVar2.f28837o = null;
                if (fVar2.f28833i.b() == bleBlockReason && fVar2.f28836n != bleBlockReason) {
                    fVar2.f28836n = bleBlockReason;
                    fVar2.c.invoke(bleBlockReason);
                }
                return mVar;
            case 10:
                p128ja.k.a((BluetoothAdapter) obj2, 2, (BluetoothA2dp) obj);
                return mVar;
            default:
                p128ja.k.a((BluetoothAdapter) obj2, 1, (BluetoothHeadset) obj);
                return mVar;
        }
    }
}
