package p235s8;

import K8.b;
import android.content.SharedPreferences;
import io.reactivex.rxjava3.subjects.f;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.h;
import p034c8.e;
import p304z8.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f37673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f37674b;
    public final LinkedHashMap c;

    public l(e connector, k configFeature, b processLifecycleObserver, SharedPreferences sharedPreferences) {
        h.g(connector, "connector");
        h.g(configFeature, "configFeature");
        h.g(processLifecycleObserver, "processLifecycleObserver");
        h.g(sharedPreferences, "sharedPreferences");
        this.f37673a = connector;
        this.f37674b = sharedPreferences;
        new AtomicReference(f.f33129d);
        new AtomicInteger(0);
        this.c = new LinkedHashMap();
        Iterator it = c.a().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Integer numValueOf = Integer.valueOf(iIntValue);
            this.c.put(numValueOf, Integer.valueOf(this.f37674b.getInt("syncTimes" + iIntValue, 0)));
        }
    }
}
