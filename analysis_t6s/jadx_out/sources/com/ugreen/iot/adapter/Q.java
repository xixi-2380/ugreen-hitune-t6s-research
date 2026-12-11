package com.ugreen.iot.adapter;

import F9.a0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.uikit.widget.UListItemView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.UUID;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Q implements p051dc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28267b;
    public final /* synthetic */ Object c;

    public /* synthetic */ Q(int i3, Object obj, Object obj2) {
        this.f28266a = i3;
        this.f28267b = obj;
        this.c = obj2;
    }

    @Override // p051dc.p
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Object objM708constructorimpl;
        switch (this.f28266a) {
            case 0:
                T t3 = (T) this.f28267b;
                Function1 function1 = (Function1) this.c;
                com.ugreen.common.base.a holder = (com.ugreen.common.base.a) obj;
                a0 binding = (a0) obj2;
                p022b9.i item = (p022b9.i) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                kotlin.jvm.internal.h.g(holder, "holder");
                kotlin.jvm.internal.h.g(binding, "binding");
                ConstraintLayout constraintLayout = binding.f1877a;
                kotlin.jvm.internal.h.g(item, "item");
                Object objInvoke = item.f13915b.invoke(item.f13914a);
                UListItemView uListItemView = binding.f1878b;
                uListItemView.setTitle(objInvoke instanceof Integer ? constraintLayout.getContext().getString(((Number) objInvoke).intValue()) : objInvoke.toString());
                uListItemView.setDescription(null);
                uListItemView.setSelected(item.c);
                uListItemView.setDividerShow(iIntValue != t3.f27552a.size() - 1);
                constraintLayout.setOnClickListener(new Y5.k(7, function1, item));
                break;
            default:
                Object obj5 = (UUID) this.f28267b;
                String mac = (String) this.c;
                String receivedService = (String) obj2;
                byte[] data = (byte[]) obj3;
                String str = (String) obj4;
                kotlin.jvm.internal.h.g((String) obj, "<unused var>");
                kotlin.jvm.internal.h.g(receivedService, "receivedService");
                kotlin.jvm.internal.h.g(data, "data");
                try {
                    objM708constructorimpl = Result.m708constructorimpl(UUID.fromString(str));
                } catch (Throwable th) {
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                }
                if (!Result.m714isFailureimpl(objM708constructorimpl)) {
                    obj5 = objM708constructorimpl;
                }
                UUID uuid = (UUID) obj5;
                w2.c cVar = p102ha.a.f30829i;
                kotlin.jvm.internal.h.d(uuid);
                cVar.getClass();
                kotlin.jvm.internal.h.g(mac, "mac");
                p102ha.a.g("notifyCallback onChanged: " + uuid);
                String string = uuid.toString();
                kotlin.jvm.internal.h.f(string, "toString(...)");
                String str2 = mac + "-" + receivedService + "-" + string;
                ArrayList arrayList = new ArrayList(data.length);
                for (byte b10 : data) {
                    arrayList.add(Integer.valueOf(b10 & 255));
                }
                int[] iArrD1 = kotlin.collections.s.d1(arrayList);
                p102ha.a.g("notifyCharacteristicValueChange: " + uuid + " " + kotlin.collections.p.D0(data, "", new com.ugreen.rnmodule.ear.controller.e(7)));
                LinkedHashMap linkedHashMap = p102ha.a.f30826f;
                Locale locale = Locale.getDefault();
                kotlin.jvm.internal.h.f(locale, "getDefault(...)");
                String upperCase = str2.toUpperCase(locale);
                kotlin.jvm.internal.h.f(upperCase, "toUpperCase(...)");
                Function1 function2 = (Function1) linkedHashMap.get(upperCase);
                if (function2 != null) {
                    function2.invoke(iArrD1);
                }
                break;
        }
        return kotlin.m.f33901a;
    }
}
