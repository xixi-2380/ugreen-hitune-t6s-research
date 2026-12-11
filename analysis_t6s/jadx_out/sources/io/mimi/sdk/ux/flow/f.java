package io.mimi.sdk.ux.flow;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import io.mimi.sdk.ux.flow.view.StepFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.y;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f32572a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f32573b = new HashMap();
    public static final com.ugreen.iot.base.c c = new com.ugreen.iot.base.c(new Function2() { // from class: io.mimi.sdk.ux.flow.FlowCoordinatorFactory$callback$1
        public final void invoke(Activity activity, Bundle out) {
            kotlin.jvm.internal.h.g(activity, "activity");
            kotlin.jvm.internal.h.g(out, "out");
            e eVarA = f.a(activity);
            if (eVarA != null) {
                out.putString("coordinator_id", (String) eVarA.c.getValue());
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Activity) obj, (Bundle) obj2);
            return kotlin.m.f33901a;
        }
    }, 1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f32574d;

    public static e a(Activity activity) {
        Object next;
        Object next2;
        H h10;
        e eVar;
        Map.Entry entry;
        kotlin.jvm.internal.h.g(activity, "activity");
        Set setEntrySet = f32572a.entrySet();
        kotlin.jvm.internal.h.f(setEntrySet, "activityInstances.entries");
        Iterator it = setEntrySet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            entry = (Map.Entry) next;
            kotlin.jvm.internal.h.f(entry, "(_, ref)");
        } while (!kotlin.jvm.internal.h.b(((WeakReference) entry.getValue()).get(), activity));
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null && (eVar = (e) entry2.getKey()) != null) {
            return eVar;
        }
        Set setEntrySet2 = f32573b.entrySet();
        kotlin.jvm.internal.h.f(setEntrySet2, "fragmentInstances.entries");
        Iterator it2 = setEntrySet2.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            Map.Entry entry3 = (Map.Entry) next2;
            kotlin.jvm.internal.h.f(entry3, "(_, ref)");
            h10 = (H) ((WeakReference) entry3.getValue()).get();
        } while (!kotlin.jvm.internal.h.b(h10 != null ? h10.getActivity() : null, activity));
        Map.Entry entry4 = (Map.Entry) next2;
        if (entry4 != null) {
            return (e) entry4.getKey();
        }
        return null;
    }

    public static e b(Object obj, Bundle bundle, HashMap map, Application application) {
        Object next;
        String string = bundle != null ? bundle.getString("coordinator_id") : null;
        Iterator it = map.keySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.h.b((String) ((e) next).c.getValue(), string));
        e eVar = (e) next;
        if (eVar == null) {
            eVar = new e(obj instanceof M, new o());
        }
        map.put(eVar, new WeakReference(obj));
        List list = eVar.f32570b.f32587a;
        ArrayList<p> arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            y.l0(((d) it2.next()).f32568a, arrayList);
        }
        for (p pVar : arrayList) {
            AbstractC0924k0 abstractC0924k0E = eVar.e();
            kotlin.jvm.internal.h.g(pVar, "<this>");
            H hE = abstractC0924k0E.E(String.valueOf(pVar.hashCode()));
            StepFragment stepFragment = hE instanceof StepFragment ? (StepFragment) hE : null;
            if (stepFragment != null) {
                stepFragment.f32600b = pVar;
            }
        }
        if (!f32574d) {
            application.registerActivityLifecycleCallbacks(c);
            f32574d = true;
        }
        return eVar;
    }
}
