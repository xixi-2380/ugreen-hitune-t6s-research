package com.ugreen.iot.ui.fragment.home;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import androidx.p011lifecycle.Lifecycle$State;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dialog.v;
import com.ugreen.iot.ui.dialog.w;
import com.ugreen.iot.viewModel.C1619g0;
import com.ugreen.iot.viewModel.MainTab;
import com.ugreen.uikit.dialog.C1709h;
import com.ugreen.uikit.dialog.V;
import com.ugreen.uikit.dialog.Y;
import com.ugreen.uikit.dialog.Z;
import com.ugreen.uikit.dialog.a0;
import com.ugreen.uikit.dialog.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/ugreen/data/DeviceBean;", TmpConstant.DEVICES, "Lkotlin/m;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.home.DevicesFragment$initObserver$8", f = "DevicesFragment.kt", l = {}, m = "invokeSuspend")
final class DevicesFragment$initObserver$8 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DevicesFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicesFragment$initObserver$8(DevicesFragment devicesFragment, Continuation<? super DevicesFragment$initObserver$8> continuation) {
        super(2, continuation);
        this.this$0 = devicesFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DevicesFragment$initObserver$8 devicesFragment$initObserver$8 = new DevicesFragment$initObserver$8(this.this$0, continuation);
        devicesFragment$initObserver$8.L$0 = obj;
        return devicesFragment$initObserver$8;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x0113  */
    /* JADX WARN: Code duplicated, block: B:71:0x0120  */
    /* JADX WARN: Code duplicated, block: B:73:0x0123  */
    /* JADX WARN: Code duplicated, block: B:81:0x0134  */
    /* JADX WARN: Code duplicated, block: B:86:0x0141  */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Y y6;
        V v3;
        v vVar;
        AbstractC0924k0 supportFragmentManager;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        List<DeviceBean> list = (List) this.L$0;
        DevicesFragment devicesFragment = this.this$0;
        devicesFragment.getClass();
        devicesFragment.J("nearby unadded devices changed, size=" + list.size());
        if (list.isEmpty()) {
            w wVar = devicesFragment.f28739q;
            if (wVar != null) {
                wVar.f28660h = E.J();
                wVar.c();
            }
        } else if (devicesFragment.getView() != null && devicesFragment.getLifecycle().b().isAtLeast(Lifecycle$State.STARTED) && !devicesFragment.isHidden() && ((C1619g0) devicesFragment.f28733i.getValue()).j.getValue() == MainTab.Device && devicesFragment.c.e(com.ugreen.common.g.f27623C, true) && ((Boolean) devicesFragment.v().f29126h.f35163a.getValue()).booleanValue()) {
            M activity = devicesFragment.getActivity();
            if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                H hE = supportFragmentManager.E("DealDevDialog");
                com.ugreen.iot.ui.dialog.q qVar = hE instanceof com.ugreen.iot.ui.dialog.q ? (com.ugreen.iot.ui.dialog.q) hE : null;
                if (qVar != null) {
                    qVar.dismissAllowingStateLoss();
                }
            }
            devicesFragment.f28740r = true;
            w wVar2 = devicesFragment.f28739q;
            if (wVar2 != null) {
                AbstractC0924k0 abstractC0924k0 = (AbstractC0924k0) wVar2.f28654a;
                Resources resources = (Resources) wVar2.c;
                ArrayList<v> arrayList = new ArrayList();
                for (DeviceBean deviceBean : list) {
                    String mac = deviceBean.getMac();
                    if (mac == null) {
                        mac = deviceBean.getBleMac();
                        if (mac != null || kotlin.text.q.N0(mac)) {
                            mac = null;
                        }
                        if (mac == null && ((mac = deviceBean.getBoxmac()) == null || kotlin.text.q.N0(mac))) {
                            mac = null;
                        }
                    } else {
                        if (kotlin.text.q.N0(mac)) {
                            mac = null;
                        }
                        if (mac == null) {
                            mac = deviceBean.getBleMac();
                            if (mac != null) {
                                mac = null;
                            } else {
                                mac = null;
                            }
                            if (mac == null) {
                                mac = null;
                            }
                        }
                    }
                    if (mac == null) {
                        vVar = null;
                    } else {
                        String name = deviceBean.getName();
                        if (name == null) {
                            name = deviceBean.getTypeName();
                            if (name != null || kotlin.text.q.N0(name)) {
                                name = null;
                            }
                            if (name == null) {
                                name = mac;
                            }
                        } else {
                            if (kotlin.text.q.N0(name)) {
                                name = null;
                            }
                            if (name == null) {
                                name = deviceBean.getTypeName();
                                if (name != null) {
                                    name = null;
                                } else {
                                    name = null;
                                }
                                if (name == null) {
                                    name = mac;
                                }
                            }
                        }
                        String shortImageSrc = deviceBean.getShortImageSrc();
                        if (shortImageSrc == null) {
                            shortImageSrc = deviceBean.getImageLocal();
                            if (shortImageSrc != null || kotlin.text.q.N0(shortImageSrc)) {
                                shortImageSrc = null;
                            }
                        } else {
                            if (kotlin.text.q.N0(shortImageSrc)) {
                                shortImageSrc = null;
                            }
                            if (shortImageSrc == null) {
                                shortImageSrc = deviceBean.getImageLocal();
                                if (shortImageSrc != null) {
                                    shortImageSrc = null;
                                } else {
                                    shortImageSrc = null;
                                }
                            }
                        }
                        vVar = new v(mac, deviceBean, new a0(mac, name, shortImageSrc, R.drawable.ic_device_found_placeholder));
                    }
                    if (vVar != null) {
                        arrayList.add(vVar);
                    }
                }
                int iM = E.M(u.h0(arrayList));
                if (iM < 16) {
                    iM = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
                for (v vVar2 : arrayList) {
                    Pair pair = new Pair(vVar2.f28652a, vVar2.f28653b);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                wVar2.f28660h = linkedHashMap;
                ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((v) it.next()).c);
                }
                if (arrayList2.isEmpty()) {
                    wVar2.f28660h = E.J();
                    wVar2.c();
                } else {
                    String quantityString = resources.getQuantityString(R.plurals.home_device_found_title, arrayList2.size(), Integer.valueOf(arrayList2.size()));
                    kotlin.jvm.internal.h.f(quantityString, "getQuantityString(...)");
                    Y y10 = (Y) wVar2.f28659g;
                    if (y10 == null) {
                        H hE2 = abstractC0924k0.E("HomeDeviceFoundDialog");
                        if (hE2 instanceof Y) {
                            y10 = (Y) hE2;
                            y6 = y10;
                        } else {
                            y6 = null;
                        }
                    } else {
                        y6 = y10;
                    }
                    if (y6 != null) {
                        wVar2.f28659g = y6;
                        Bundle arguments = y6.getArguments();
                        int iIntValue = 0;
                        if (arguments != null) {
                            arguments.putCharSequence("arg_title", quantityString);
                            arguments.putInt("arg_title_res", 0);
                        }
                        if (y6.f29709n != null) {
                            y6.A(quantityString, ((Boolean) y6.f29712q.getValue()).booleanValue());
                        }
                        if (arrayList2.isEmpty()) {
                            throw new IllegalArgumentException("devices must not be empty");
                        }
                        List listE1 = kotlin.collections.s.e1(arrayList2);
                        a0 a0Var = (a0) kotlin.collections.s.F0(y6.f29711p, y6.f29710o);
                        String str = a0Var != null ? a0Var.f29720a : null;
                        if (str != null) {
                            Iterator it2 = listE1.iterator();
                            int i3 = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    i3 = -1;
                                    break;
                                }
                                if (kotlin.jvm.internal.h.b(((a0) it2.next()).f29720a, str)) {
                                    break;
                                }
                                i3++;
                            }
                            Integer numValueOf = i3 >= 0 ? Integer.valueOf(i3) : null;
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            }
                        }
                        int i10 = iIntValue;
                        y6.f29710o = listE1;
                        y6.f29711p = i10;
                        y6.f29716u = Integer.valueOf(i10);
                        Bundle arguments2 = y6.getArguments();
                        if (arguments2 != null) {
                            arguments2.putParcelableArrayList("arg_device_found_dialog_devices", new ArrayList<>(listE1));
                            arguments2.putInt("arg_device_found_dialog_init_position", i10);
                        }
                        Eb.b bVar = y6.f29709n;
                        if (bVar != null && (v3 = y6.f29715t) != null) {
                            v3.a(listE1, new com.facebook.react.devsupport.l(y6, bVar, v3, i10, listE1, 1));
                        }
                    } else if (!abstractC0924k0.R()) {
                        Y yB = e0.b(1380, quantityString, resources.getString(R.string.scan_device_connect_now), arrayList2, p174n9.a.d());
                        wVar2.f28659g = yB;
                        M m2 = (M) wVar2.f28655b;
                        p192p2.d dVar = (p192p2.d) wVar2.f28661i;
                        Z z10 = new Z();
                        z10.c = (p051dc.a) wVar2.f28656d;
                        z10.f29718e = new K5.d(wVar2, 20);
                        z10.f29765d = new Y5.f(8, wVar2, yB);
                        z10.f29763a = new C1709h(2, yB, z10.f29763a, z10);
                        yB.f29714s = dVar;
                        yB.G(abstractC0924k0, "HomeDeviceFoundDialog", m2, z10);
                    }
                }
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(List<? extends DeviceBean> list, Continuation<? super kotlin.m> continuation) {
        return ((DevicesFragment$initObserver$8) create(list, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
