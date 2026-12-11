package com.ugreen.aiaudio.vendor.sparkchain;

import com.tencent.mmkv.MMKV;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.iot.base.MyApplication;
import com.ugreen.iot.ui.MainActivity;
import com.ugreen.iot.viewModel.MainTab;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27370b;

    public /* synthetic */ B(Object obj, int i3) {
        this.f27369a = i3;
        this.f27370b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0227  */
    /* JADX WARN: Code duplicated, block: B:109:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0096 A[LOOP:0: B:21:0x0064->B:32:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d1 A[LOOP:2: B:38:0x00a1->B:49:0x00d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x0036  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        com.ugreen.rnmodule.ear.controller.k kVar;
        Object next;
        String str2;
        Pair pair;
        String str3;
        Object next2;
        String str4;
        String str5;
        MainTab mainTab = null;
        switch (this.f27369a) {
            case 0:
                E e10 = (E) this.f27370b;
                String detail = (String) obj;
                InterfaceC1473v interfaceC1473v = (InterfaceC1473v) obj2;
                kotlin.jvm.internal.h.g(detail, "detail");
                E.d(e10, interfaceC1473v == null ? AiDiagnosticLevel.INFO : AiDiagnosticLevel.ERROR, "AI_SPARKCHAIN_TTS_PLAYBACK", detail, interfaceC1473v, 32);
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) this.f27370b;
                ca.a tabItem = (ca.a) obj;
                ((Integer) obj2).getClass();
                int i3 = MainActivity.f28444t;
                kotlin.jvm.internal.h.g(tabItem, "tabItem");
                for (MainTab mainTab2 : MainTab.values()) {
                    if (mainTab2.getTabId() == tabItem.f14188a) {
                        mainTab = mainTab2;
                        if (mainTab != null) {
                            mainActivity.G().f29231e.d(mainTab, "tab");
                        }
                        return kotlin.m.f33901a;
                    }
                }
                if (mainTab != null) {
                    mainActivity.G().f29231e.d(mainTab, "tab");
                }
                return kotlin.m.f33901a;
            case 2:
                com.ugreen.iot.ui.fragment.home.d dVar = (com.ugreen.iot.ui.fragment.home.d) this.f27370b;
                String mac = (String) obj;
                Integer num = (Integer) obj2;
                int iIntValue = num.intValue();
                kotlin.jvm.internal.h.g(mac, "mac");
                MMKV mmkv = com.ugreen.iot.utils.k.f29085b;
                boolean zE = mmkv.e(com.ugreen.common.g.f27626F, false);
                boolean zE2 = mmkv.e(com.ugreen.common.g.f27627G, false);
                if (iIntValue == 0 && !zE && !zE2) {
                    MyApplication myApplication = F0.a.f1568a;
                    if (myApplication == null) {
                        kotlin.jvm.internal.h.n("app");
                        throw null;
                    }
                    com.ugreen.track.d.n(myApplication, mac, false, new com.ugreen.track.a((String) null, "8", 23));
                }
                if (zE) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("mac", mac);
                    linkedHashMap.put("state", num);
                    we.d.b().e(new com.ugreen.common.c("ble_con_state", linkedHashMap, 4));
                } else if (zE2) {
                    if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                        com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                    }
                    S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                    if (aVar != null && (str = aVar.f4692a) != null && str.equalsIgnoreCase(mac) && (kVar = aVar.f4696f) != null) {
                        kVar.invoke(mac, num);
                    }
                } else if (iIntValue == 5) {
                    dVar.invoke(mac, num);
                }
                return kotlin.m.f33901a;
            case 3:
                com.ugreen.iot.ui.fragment.home.d dVar2 = (com.ugreen.iot.ui.fragment.home.d) this.f27370b;
                String mac2 = (String) obj;
                String nickname = (String) obj2;
                kotlin.jvm.internal.h.g(mac2, "mac");
                kotlin.jvm.internal.h.g(nickname, "nickname");
                dVar2.invoke(mac2, nickname);
                break;
            case 4:
                com.ugreen.iot.ui.fragment.home.d dVar3 = (com.ugreen.iot.ui.fragment.home.d) this.f27370b;
                String deviceName = (String) obj;
                String mac3 = (String) obj2;
                kotlin.jvm.internal.h.g(deviceName, "deviceName");
                kotlin.jvm.internal.h.g(mac3, "mac");
                dVar3.invoke(deviceName, mac3);
                break;
            case 5:
                com.ugreen.iot.ui.fragment.home.d dVar4 = (com.ugreen.iot.ui.fragment.home.d) this.f27370b;
                String mac4 = (String) obj;
                String deviceName2 = (String) obj2;
                kotlin.jvm.internal.h.g(mac4, "mac");
                kotlin.jvm.internal.h.g(deviceName2, "deviceName");
                dVar4.invoke(mac4, deviceName2);
                break;
            case 6:
                com.facebook.react.bridge.b bVar = (com.facebook.react.bridge.b) this.f27370b;
                String mac5 = (String) obj;
                String deviceName3 = (String) obj2;
                kotlin.jvm.internal.h.g(mac5, "mac");
                kotlin.jvm.internal.h.g(deviceName3, "deviceName");
                bVar.invoke(mac5, deviceName3);
                break;
            case 7:
                char[] cArr = (char[]) this.f27370b;
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                kotlin.jvm.internal.h.g(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                int iM0 = kotlin.text.q.M0(DelimitedRangesSequence, cArr, iIntValue2, false);
                if (iM0 < 0) {
                    return null;
                }
                return new Pair(Integer.valueOf(iM0), 1);
            default:
                List list = (List) this.f27370b;
                CharSequence DelimitedRangesSequence2 = (CharSequence) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                kotlin.jvm.internal.h.g(DelimitedRangesSequence2, "$this$DelimitedRangesSequence");
                if (list.size() == 1) {
                    String str6 = (String) kotlin.collections.s.S0(list);
                    int iL0 = kotlin.text.q.L0(DelimitedRangesSequence2, str6, iIntValue3, false, 4);
                    if (iL0 < 0) {
                        pair = null;
                    } else {
                        pair = new Pair(Integer.valueOf(iL0), str6);
                    }
                } else {
                    i = iIntValue3 >= 0 ? iIntValue3 : 0;
                    p119ic.i iVar = new p119ic.i(i, DelimitedRangesSequence2.length(), 1);
                    int i10 = iVar.c;
                    int i11 = iVar.f31154b;
                    if (DelimitedRangesSequence2 instanceof String) {
                        if ((i10 <= 0 || i > i11) && (i10 >= 0 || i11 > i)) {
                            pair = null;
                        } else {
                            int i12 = i;
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str5 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str4 = (String) next2;
                                    if (str4 != null) {
                                        pair = new Pair(Integer.valueOf(i12), str4);
                                    } else if (i12 != i11) {
                                        i12 += i10;
                                    } else {
                                        pair = null;
                                    }
                                } while (!kotlin.text.x.p0(0, i12, str5.length(), str5, (String) DelimitedRangesSequence2, false));
                                str4 = (String) next2;
                                if (str4 != null) {
                                    pair = new Pair(Integer.valueOf(i12), str4);
                                } else if (i12 != i11) {
                                    i12 += i10;
                                } else {
                                    pair = null;
                                }
                            }
                        }
                    } else if ((i10 <= 0 || i > i11) && (i10 >= 0 || i11 > i)) {
                        pair = null;
                    } else {
                        int i13 = i;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str3 = (String) next;
                                } else {
                                    next = null;
                                }
                                str2 = (String) next;
                                if (str2 != null) {
                                    pair = new Pair(Integer.valueOf(i13), str2);
                                } else if (i13 != i11) {
                                    i13 += i10;
                                } else {
                                    pair = null;
                                }
                            } while (!kotlin.text.q.S0(str3, false, 0, DelimitedRangesSequence2, i13, str3.length()));
                            str2 = (String) next;
                            if (str2 != null) {
                                pair = new Pair(Integer.valueOf(i13), str2);
                            } else if (i13 != i11) {
                                i13 += i10;
                            } else {
                                pair = null;
                            }
                        }
                    }
                }
                if (pair != null) {
                    return new Pair(pair.getFirst(), Integer.valueOf(((String) pair.getSecond()).length()));
                }
                return null;
        }
        return kotlin.m.f33901a;
    }
}
