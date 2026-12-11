package com.ugreen.iot.ui.fragment.home;

import android.os.Bundle;
import com.ugreen.iot.adapter.C1547k;
import com.ugreen.uikit.dialog.C1713l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28773a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DevicesFragment f28774b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p(DevicesFragment devicesFragment, C1713l c1713l) {
        this.c = c1713l;
        this.f28774b = devicesFragment;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f28773a) {
            case 0:
                return DevicesFragment$showNearbyDeviceAppUpgradeDialog$1.invokeSuspend$lambda$2$lambda$1((C1713l) this.c, this.f28774b);
            default:
                List actions = kotlin.collections.s.z0(4, (ArrayList) this.c);
                DevicesFragment devicesFragment = this.f28774b;
                i iVar = new i(devicesFragment, 8);
                kotlin.jvm.internal.h.g(actions, "actions");
                com.ugreen.iot.ui.dialog.r rVar = new com.ugreen.iot.ui.dialog.r();
                rVar.f28643b = actions;
                rVar.c = iVar;
                Bundle bundle = new Bundle();
                ArrayList arrayList = new ArrayList(u.h0(actions));
                Iterator it = actions.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1547k) it.next()).f28302a);
                }
                bundle.putStringArrayList("action_ids", new ArrayList<>(arrayList));
                ArrayList arrayList2 = new ArrayList(u.h0(actions));
                Iterator it2 = actions.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(((C1547k) it2.next()).f28303b));
                }
                bundle.putIntegerArrayList("action_icons", new ArrayList<>(arrayList2));
                ArrayList arrayList3 = new ArrayList(u.h0(actions));
                Iterator it3 = actions.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((C1547k) it3.next()).c);
                }
                bundle.putStringArrayList("action_texts", new ArrayList<>(arrayList3));
                rVar.setArguments(bundle);
                rVar.show(devicesFragment.requireActivity().getSupportFragmentManager(), "DeviceActionMoreDialog");
                return kotlin.m.f33901a;
        }
    }

    public /* synthetic */ p(DevicesFragment devicesFragment, ArrayList arrayList) {
        this.f28774b = devicesFragment;
        this.c = arrayList;
    }
}
