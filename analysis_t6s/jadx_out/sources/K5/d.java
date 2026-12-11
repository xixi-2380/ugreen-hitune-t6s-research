package K5;

import F9.S;
import F9.a0;
import K9.l;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.input.pointer.r;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.swmansion.rnscreens.C1382a;
import com.swmansion.rnscreens.H;
import com.swmansion.rnscreens.Z;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1433a0;
import com.ugreen.aiaudio.contract.C1445g0;
import com.ugreen.aiaudio.contract.C1451j0;
import com.ugreen.aiaudio.contract.C1457m0;
import com.ugreen.aiaudio.contract.C1470t0;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.D;
import com.ugreen.aiaudio.contract.F0;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.J0;
import com.ugreen.aiaudio.contract.L0;
import com.ugreen.aiaudio.contract.P0;
import com.ugreen.aiaudio.contract.R0;
import com.ugreen.aiaudio.contract.V0;
import com.ugreen.aiaudio.core.h;
import com.ugreen.aiaudio.vendor.joygem.j;
import com.ugreen.aiaudio.vendor.joygem.p;
import com.ugreen.care.domain.model.SelectorItemType;
import com.ugreen.common.map.CoordType;
import com.ugreen.common.utils.DrawableBuilder$ShapeType;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.adapter.C1547k;
import com.ugreen.iot.adapter.I;
import com.ugreen.iot.adapter.J;
import com.ugreen.iot.adapter.T;
import com.ugreen.iot.base.MyApplication;
import com.ugreen.iot.ui.dialog.A;
import com.ugreen.iot.ui.dialog.k;
import com.ugreen.iot.ui.dialog.w;
import com.ugreen.iot.ui.map.MapLocationActivity;
import com.ugreen.iot.viewModel.C1625j0;
import com.ugreen.rnmodule.ear.C1695j;
import com.ugreen.rnmodule.ear.UGRNEarphoneOtaModule;
import com.ugreen.rnmodule.ear.model.ApiBooleanResult;
import com.ugreen.uikit.widget.UListItemView;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.E;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlin.text.q;
import kotlinx.coroutines.flow.U0;
import p022b9.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3075b;

    public /* synthetic */ d(h hVar, D d10) {
        this.f3074a = 7;
        this.f3075b = d10;
    }

    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Object, java.util.Map] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3;
        int i10;
        int i11;
        int i12 = this.f3074a;
        m mVar = m.f33901a;
        Object obj2 = this.f3075b;
        switch (i12) {
            case 0:
                return String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(((byte[]) obj2)[((Integer) obj).intValue() + 7] & 255)}, 1));
            case 1:
                return NativeAnimatedModule.userDrivenScrollEnded$lambda$2$lambda$1((Set) obj2, (ReadableArrayBuilder) obj);
            case 2:
                return Boolean.valueOf(ReactScrollViewHelper.removeScrollListener$lambda$0((ReactScrollViewHelper.ScrollListener) obj2, (WeakReference) obj));
            case 3:
                return Boolean.valueOf(ReactScrollViewHelper.removeLayoutChangeListener$lambda$2((ReactScrollViewHelper.LayoutChangeListener) obj2, (WeakReference) obj));
            case 4:
                return Float.valueOf(((H) obj2).n().getHeight());
            case 5:
                return Double.valueOf(((ReadableArray) obj2).getDouble(((Integer) obj).intValue()));
            case 6:
                Z.b((Z) obj2, (C1382a) obj);
                return mVar;
            case 7:
                D d10 = (D) obj2;
                InterfaceC1473v error = (InterfaceC1473v) obj;
                kotlin.jvm.internal.h.g(error, "error");
                if (d10 instanceof B0) {
                    return new C1470t0(error);
                }
                if (d10 instanceof V0) {
                    return new R0(error);
                }
                if (d10 instanceof J0) {
                    return new F0(error);
                }
                if (d10 instanceof P0) {
                    return new L0(error);
                }
                if (d10 instanceof C1445g0) {
                    return new C1433a0(error);
                }
                if (d10 instanceof C1457m0) {
                    return new C1451j0(error);
                }
                throw new NoWhenBranchMatchedException();
            case 8:
                InterfaceC1473v it = (InterfaceC1473v) obj;
                kotlin.jvm.internal.h.g(it, "it");
                ((j) obj2).o(it);
                return mVar;
            case 9:
                p pVar = (p) obj2;
                InterfaceC1473v it2 = (InterfaceC1473v) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                if (pVar.g()) {
                    AiDiagnosticLevel aiDiagnosticLevel = AiDiagnosticLevel.WARN;
                    String str = "tts_playback_error_ignored,errorType=" + it2.getClass().getSimpleName() + ",generation=" + pVar.f27294b;
                    C1471u c1471u = it2 instanceof C1471u ? (C1471u) it2 : null;
                    pVar.i(aiDiagnosticLevel, str, c1471u != null ? c1471u.f27098a : null);
                }
                return mVar;
            case 10:
                com.ugreen.care.repo.device.setup.b bVar = (com.ugreen.care.repo.device.setup.b) obj2;
                p008a9.c device = (p008a9.c) obj;
                kotlin.jvm.internal.h.g(device, "device");
                LinkedHashMap linkedHashMap = bVar.f27509d;
                String strA = device.a();
                if (q.N0(strA)) {
                    strA = device.c();
                }
                linkedHashMap.put(strA, device);
                if (!bVar.f27511f) {
                    bVar.f27511f = true;
                    bVar.f27510e.postDelayed(bVar.f27512g, 300L);
                }
                return mVar;
            case 11:
                ((com.ugreen.iot.ui.fragment.datamanager.d) obj2).invoke((androidx.activity.result.b) obj);
                return Boolean.TRUE;
            case 12:
                Function1 it3 = (Function1) obj;
                kotlin.jvm.internal.h.g(it3, "it");
                Boolean bool = (Boolean) it3.invoke((androidx.activity.result.b) obj2);
                bool.booleanValue();
                return bool;
            case 13:
                return com.ugreen.db.room.base.dao.devicemanager.a.b((com.ugreen.db.room.base.dao.devicemanager.e) obj2, (Continuation) obj);
            case 14:
                kotlin.jvm.internal.h.g((ConstraintLayout) obj, "it");
                p051dc.a aVar = ((I) obj2).f28251h;
                if (aVar != null) {
                    aVar.invoke();
                }
                return mVar;
            case 15:
                S binding = (S) obj;
                kotlin.jvm.internal.h.g(binding, "binding");
                r rVar = new r();
                rVar.f11432b = DrawableBuilder$ShapeType.RECTANGLE;
                com.ugreen.common.utils.d dVar = new com.ugreen.common.utils.d();
                dVar.f27682a = CropImageView.DEFAULT_ASPECT_RATIO;
                dVar.f27683b = CropImageView.DEFAULT_ASPECT_RATIO;
                dVar.c = CropImageView.DEFAULT_ASPECT_RATIO;
                dVar.f27684d = CropImageView.DEFAULT_ASPECT_RATIO;
                rVar.c = dVar;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                rVar.f11433d = linkedHashMap2;
                Context context = (Context) ((J) obj2).f28252d;
                Resources resources = context.getResources();
                kotlin.jvm.internal.h.f(resources, "getResources(...)");
                rVar.f11431a = true;
                rVar.f11434e = resources;
                linkedHashMap2.put(new int[]{R.attr.state_pressed}, Integer.valueOf(context.getColor(com.ugreen.iot.R.color.bg_product_press)));
                linkedHashMap2.put(new int[0], Integer.valueOf(context.getColor(com.ugreen.iot.R.color.color_bg_2)));
                dVar.f27682a = 12.0f;
                dVar.f27683b = 12.0f;
                dVar.c = 12.0f;
                dVar.f27684d = 12.0f;
                binding.f1854a.setBackground(rVar.a());
                return mVar;
            case 16:
                a0 binding2 = (a0) obj;
                kotlin.jvm.internal.h.g(binding2, "binding");
                UListItemView uListItemView = binding2.f1878b;
                int i13 = com.ugreen.iot.adapter.S.f28268a[((T) obj2).c.ordinal()];
                if (i13 == 1) {
                    i3 = com.ugreen.iot.R.drawable.selector_single_choice;
                } else {
                    if (i13 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i3 = com.ugreen.iot.R.drawable.selector_check;
                }
                uListItemView.setRightIconRes(i3);
                return mVar;
            case 17:
                k kVar = (k) obj2;
                i it4 = (i) obj;
                kotlin.jvm.internal.h.g(it4, "it");
                U0 u3 = kVar.f28625h;
                Iterable<i> iterable = (Iterable) u3.getValue();
                ArrayList arrayList = new ArrayList(u.h0(iterable));
                for (i iVarA : iterable) {
                    if (kVar.f28623f == SelectorItemType.Single) {
                        if (kotlin.jvm.internal.h.b(iVarA, it4)) {
                            Iterable iterable2 = (Iterable) u3.getValue();
                            if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                                i10 = 0;
                            } else {
                                Iterator it5 = iterable2.iterator();
                                i10 = 0;
                                while (it5.hasNext()) {
                                    if (((i) it5.next()).c && (i10 = i10 + 1) < 0) {
                                        t.f0();
                                        throw null;
                                    }
                                }
                            }
                            iVarA = (i10 > 1 || !iVarA.c) ? i.a(iVarA, !iVarA.c) : i.a(iVarA, true);
                        } else {
                            iVarA = i.a(iVarA, false);
                        }
                    } else if (kotlin.jvm.internal.h.b(iVarA, it4)) {
                        iVarA = i.a(it4, !iVarA.c);
                    }
                    arrayList.add(iVarA);
                }
                u3.l(null, arrayList);
                return mVar;
            case 18:
                com.ugreen.iot.ui.dialog.r rVar2 = (com.ugreen.iot.ui.dialog.r) obj2;
                C1547k action = (C1547k) obj;
                kotlin.jvm.internal.h.g(action, "action");
                com.ugreen.iot.ui.fragment.home.i iVar = rVar2.c;
                if (iVar != null) {
                    iVar.invoke(action);
                }
                rVar2.dismiss();
                return mVar;
            case 19:
                String searchText = (String) obj;
                kotlin.jvm.internal.h.g(searchText, "searchText");
                ((com.ugreen.iot.ui.dialog.u) obj2).a().o(searchText);
                return mVar;
            case 20:
                w wVar = (w) obj2;
                com.ugreen.uikit.dialog.a0 item = (com.ugreen.uikit.dialog.a0) obj;
                kotlin.jvm.internal.h.g(item, "item");
                DeviceBean deviceBean = (DeviceBean) wVar.f28660h.get(item.f29720a);
                wVar.f28660h = E.J();
                if (deviceBean != null) {
                    ((com.ugreen.iot.ui.fragment.home.i) wVar.f28657e).invoke(deviceBean);
                }
                return mVar;
            case 21:
                A a2 = (A) obj2;
                i it6 = (i) obj;
                kotlin.jvm.internal.h.g(it6, "it");
                U0 u5 = a2.f28565g;
                Iterable<i> iterable3 = (Iterable) u5.getValue();
                ArrayList arrayList2 = new ArrayList(u.h0(iterable3));
                for (i iVarA2 : iterable3) {
                    if (a2.f28564f == SelectorItemType.Single) {
                        if (kotlin.jvm.internal.h.b(iVarA2, it6)) {
                            Iterable iterable4 = (Iterable) u5.getValue();
                            if ((iterable4 instanceof Collection) && ((Collection) iterable4).isEmpty()) {
                                i11 = 0;
                            } else {
                                Iterator it7 = iterable4.iterator();
                                i11 = 0;
                                while (it7.hasNext()) {
                                    if (((i) it7.next()).c && (i11 = i11 + 1) < 0) {
                                        t.f0();
                                        throw null;
                                    }
                                }
                            }
                            iVarA2 = (i11 > 1 || !iVarA2.c) ? i.a(iVarA2, !iVarA2.c) : i.a(iVarA2, true);
                        } else {
                            iVarA2 = i.a(iVarA2, false);
                        }
                    } else if (kotlin.jvm.internal.h.b(iVarA2, it6)) {
                        iVarA2 = i.a(it6, !iVarA2.c);
                    }
                    arrayList2.add(iVarA2);
                }
                u5.l(null, arrayList2);
                if (a2.f28564f == SelectorItemType.Single) {
                    a2.dismiss();
                }
                return mVar;
            case 22:
                MapLocationActivity mapLocationActivity = (MapLocationActivity) obj2;
                l9.e eVar = (l9.e) obj;
                if (eVar == null) {
                    int i14 = MapLocationActivity.f28792s;
                } else {
                    String str2 = mapLocationActivity.f28796q;
                    if (str2 == null) {
                        str2 = "MapPage";
                    }
                    String str3 = mapLocationActivity.f28797r;
                    if (str3 == null) {
                        str3 = "";
                    }
                    com.ugreen.iot.ui.map.d.g(str2, str3, eVar);
                    C1625j0 c1625j0H = mapLocationActivity.H();
                    CoordType value = eVar.c;
                    kotlin.jvm.internal.h.g(value, "value");
                    c1625j0H.f29241b.d(value.name(), "key_coord_type");
                    mapLocationActivity.runOnUiThread(new com.jieli.jl_bt_ota.impl.e(8, mapLocationActivity, eVar));
                }
                return mVar;
            case 23:
                com.ugreen.iot.ui.fragment.home.i iVar2 = (com.ugreen.iot.ui.fragment.home.i) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 0) {
                    MyApplication myApplication = F0.a.f1568a;
                    if (myApplication == null) {
                        kotlin.jvm.internal.h.n("app");
                        throw null;
                    }
                    com.ugreen.track.d.m(myApplication);
                }
                iVar2.invoke(num);
                return mVar;
            case 24:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                ((com.ugreen.iot.ui.fragment.home.i) obj2).invoke(bool2);
                return mVar;
            case 25:
                com.ugreen.mimi.api.d dVar2 = (com.ugreen.mimi.api.d) obj2;
                l nextState = (l) obj;
                kotlin.jvm.internal.h.g(nextState, "nextState");
                U0 u9 = dVar2.f29314f;
                u9.getClass();
                u9.l(null, nextState);
                if (nextState instanceof K9.c) {
                    dVar2.p();
                }
                return mVar;
            case 26:
                return UGRNEarphoneOtaModule.downloadFirmware$lambda$3((Callback) obj2, ((Integer) obj).intValue());
            case 27:
                return UGRNEarphoneOtaModule.downloadFirmware$lambda$5((Promise) obj2, (ApiBooleanResult) obj);
            case 28:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                ((C1695j) obj2).invoke(bool3);
                return mVar;
            default:
                int[] bytes = (int[]) obj;
                kotlin.jvm.internal.h.g(bytes, "bytes");
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) p128ja.e.f33514a.get((p128ja.d) obj2);
                if (copyOnWriteArraySet != null) {
                    Iterator it8 = copyOnWriteArraySet.iterator();
                    while (it8.hasNext()) {
                        ((Function1) it8.next()).invoke(bytes);
                    }
                }
                return mVar;
        }
    }

    public /* synthetic */ d(com.ugreen.db.room.base.dao.devicemanager.e eVar, String str) {
        this.f3074a = 13;
        this.f3075b = eVar;
    }

    public /* synthetic */ d(Object obj, int i3) {
        this.f3074a = i3;
        this.f3075b = obj;
    }
}
