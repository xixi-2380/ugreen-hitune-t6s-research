package Y5;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6285e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(l lVar, int i3) {
        super(lVar);
        this.f6285e = i3;
    }

    @Override // Y5.b
    public final void a(List permissions) throws IllegalAccessException, NoSuchFieldException {
        switch (this.f6285e) {
            case 0:
                kotlin.jvm.internal.h.g(permissions, "permissions");
                l lVar = this.f6242a;
                i iVarC = lVar.c();
                iVarC.c = lVar;
                iVarC.f6257d = this;
                iVarC.f6259f.a("android.permission.ACCESS_BACKGROUND_LOCATION");
                break;
            case 1:
                kotlin.jvm.internal.h.g(permissions, "permissions");
                l lVar2 = this.f6242a;
                i iVarC2 = lVar2.c();
                iVarC2.c = lVar2;
                iVarC2.f6257d = this;
                iVarC2.f6263l.a("android.permission.BODY_SENSORS_BACKGROUND");
                break;
            case 2:
                kotlin.jvm.internal.h.g(permissions, "permissions");
                l lVar3 = this.f6242a;
                HashSet hashSet = new HashSet(lVar3.f6277i);
                hashSet.addAll(permissions);
                if (!hashSet.isEmpty()) {
                    lVar3.e(hashSet, this);
                } else {
                    b();
                }
                break;
            case 3:
                kotlin.jvm.internal.h.g(permissions, "permissions");
                l lVar4 = this.f6242a;
                i iVarC3 = lVar4.c();
                iVarC3.c = lVar4;
                iVarC3.f6257d = this;
                if (Build.VERSION.SDK_INT >= 26) {
                    Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                    intent.putExtra("android.provider.extra.APP_PACKAGE", iVarC3.requireActivity().getPackageName());
                    iVarC3.k.a(intent);
                } else if (iVarC3.l()) {
                    iVarC3.n(new d(iVarC3, 0));
                }
                break;
            case 4:
                kotlin.jvm.internal.h.g(permissions, "permissions");
                l lVar5 = this.f6242a;
                i iVarC4 = lVar5.c();
                iVarC4.c = lVar5;
                iVarC4.f6257d = this;
                if (!Settings.canDrawOverlays(iVarC4.requireContext())) {
                    Intent intent2 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                    intent2.setData(Uri.parse("package:" + iVarC4.requireActivity().getPackageName()));
                    iVarC4.f6260g.a(intent2);
                } else {
                    iVarC4.m();
                }
                break;
            default:
                kotlin.jvm.internal.h.g(permissions, "permissions");
                l lVar6 = this.f6242a;
                i iVarC5 = lVar6.c();
                iVarC5.c = lVar6;
                iVarC5.f6257d = this;
                if (!Settings.System.canWrite(iVarC5.requireContext())) {
                    Intent intent3 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                    intent3.setData(Uri.parse("package:" + iVarC5.requireActivity().getPackageName()));
                    iVarC5.f6261h.a(intent3);
                } else if (iVarC5.l()) {
                    iVarC5.n(new d(iVarC5, 5));
                }
                break;
        }
    }

    @Override // Y5.b
    public final void request() throws IllegalAccessException, NoSuchFieldException {
        switch (this.f6285e) {
            case 0:
                l lVar = this.f6242a;
                LinkedHashSet linkedHashSet = lVar.f6273e;
                if (linkedHashSet.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    if (Build.VERSION.SDK_INT < 29) {
                        linkedHashSet.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                        lVar.f6276h.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                        b();
                        return;
                    }
                    if (T4.c.a(lVar.a(), "android.permission.ACCESS_BACKGROUND_LOCATION") == 0) {
                        b();
                        return;
                    }
                    boolean z10 = T4.c.a(lVar.a(), "android.permission.ACCESS_FINE_LOCATION") == 0;
                    boolean z11 = T4.c.a(lVar.a(), "android.permission.ACCESS_COARSE_LOCATION") == 0;
                    if (z10 || z11) {
                        if (lVar.f6282p == null) {
                            a(EmptyList.INSTANCE);
                            return;
                        }
                        ArrayList arrayListD0 = t.d0("android.permission.ACCESS_BACKGROUND_LOCATION");
                        I2.b bVar = lVar.f6282p;
                        if (bVar != null) {
                            bVar.c(this.c, arrayListD0, true);
                            return;
                        } else {
                            kotlin.jvm.internal.h.d(null);
                            throw null;
                        }
                    }
                }
                b();
                return;
            case 1:
                l lVar2 = this.f6242a;
                LinkedHashSet linkedHashSet2 = lVar2.f6273e;
                if (linkedHashSet2.contains("android.permission.BODY_SENSORS_BACKGROUND")) {
                    if (Build.VERSION.SDK_INT < 33) {
                        linkedHashSet2.remove("android.permission.BODY_SENSORS_BACKGROUND");
                        lVar2.f6276h.add("android.permission.BODY_SENSORS_BACKGROUND");
                        b();
                        return;
                    } else {
                        if (T4.c.a(lVar2.a(), "android.permission.BODY_SENSORS_BACKGROUND") == 0) {
                            b();
                            return;
                        }
                        if (T4.c.a(lVar2.a(), "android.permission.BODY_SENSORS") == 0) {
                            if (lVar2.f6282p == null) {
                                a(EmptyList.INSTANCE);
                                return;
                            }
                            ArrayList arrayListD1 = t.d0("android.permission.BODY_SENSORS_BACKGROUND");
                            I2.b bVar2 = lVar2.f6282p;
                            if (bVar2 != null) {
                                bVar2.c(this.c, arrayListD1, true);
                                return;
                            } else {
                                kotlin.jvm.internal.h.d(null);
                                throw null;
                            }
                        }
                    }
                }
                b();
                return;
            case 2:
                ArrayList arrayList = new ArrayList();
                l lVar3 = this.f6242a;
                LinkedHashSet<String> linkedHashSet3 = lVar3.f6272d;
                for (String str : linkedHashSet3) {
                    if (T4.c.a(lVar3.a(), str) == 0) {
                        lVar3.f6277i.add(str);
                    } else {
                        arrayList.add(str);
                    }
                }
                if (arrayList.isEmpty()) {
                    b();
                    return;
                }
                if (!lVar3.f6274f || lVar3.f6282p == null) {
                    lVar3.e(linkedHashSet3, this);
                    return;
                }
                lVar3.f6274f = false;
                lVar3.j.addAll(arrayList);
                I2.b bVar3 = lVar3.f6282p;
                if (bVar3 != null) {
                    bVar3.c(this.c, arrayList, true);
                    return;
                } else {
                    kotlin.jvm.internal.h.d(null);
                    throw null;
                }
            case 3:
                l lVar4 = this.f6242a;
                if (lVar4.f6273e.contains("android.permission.POST_NOTIFICATIONS")) {
                    if (new p055e0.l(lVar4.a()).f30172a.areNotificationsEnabled()) {
                        b();
                        return;
                    }
                    if (lVar4.f6282p != null) {
                        ArrayList arrayListD2 = t.d0("android.permission.POST_NOTIFICATIONS");
                        I2.b bVar4 = lVar4.f6282p;
                        if (bVar4 != null) {
                            bVar4.c(this.c, arrayListD2, true);
                            return;
                        } else {
                            kotlin.jvm.internal.h.d(null);
                            throw null;
                        }
                    }
                }
                b();
                return;
            case 4:
                l lVar5 = this.f6242a;
                LinkedHashSet linkedHashSet4 = lVar5.f6273e;
                if (!linkedHashSet4.contains("android.permission.SYSTEM_ALERT_WINDOW")) {
                    b();
                    return;
                }
                if (lVar5.d() < 23) {
                    lVar5.f6277i.add("android.permission.SYSTEM_ALERT_WINDOW");
                    linkedHashSet4.remove("android.permission.SYSTEM_ALERT_WINDOW");
                    b();
                    return;
                } else {
                    if (Settings.canDrawOverlays(lVar5.a())) {
                        b();
                        return;
                    }
                    if (lVar5.f6282p == null) {
                        b();
                        return;
                    }
                    ArrayList arrayListD3 = t.d0("android.permission.SYSTEM_ALERT_WINDOW");
                    I2.b bVar5 = lVar5.f6282p;
                    if (bVar5 != null) {
                        bVar5.c(this.c, arrayListD3, true);
                        return;
                    } else {
                        kotlin.jvm.internal.h.d(null);
                        throw null;
                    }
                }
            default:
                l lVar6 = this.f6242a;
                LinkedHashSet linkedHashSet5 = lVar6.f6273e;
                if (!linkedHashSet5.contains("android.permission.WRITE_SETTINGS")) {
                    b();
                    return;
                }
                if (lVar6.d() < 23) {
                    lVar6.f6277i.add("android.permission.WRITE_SETTINGS");
                    linkedHashSet5.remove("android.permission.WRITE_SETTINGS");
                    b();
                    return;
                } else {
                    if (Settings.System.canWrite(lVar6.a())) {
                        b();
                        return;
                    }
                    if (lVar6.f6282p == null) {
                        b();
                        return;
                    }
                    ArrayList arrayListD4 = t.d0("android.permission.WRITE_SETTINGS");
                    I2.b bVar6 = lVar6.f6282p;
                    if (bVar6 != null) {
                        bVar6.c(this.c, arrayListD4, true);
                        return;
                    } else {
                        kotlin.jvm.internal.h.d(null);
                        throw null;
                    }
                }
        }
    }
}
