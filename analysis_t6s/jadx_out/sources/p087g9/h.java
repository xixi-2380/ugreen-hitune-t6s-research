package p087g9;

import androidx.media3.common.d;
import com.google.common.base.t;
import com.tencent.mars.xlog.Log;
import com.ugreen.care.domain.repo.g;
import com.ugreen.care.domain.repo.k;
import com.ugreen.care.repo.c;
import com.ugreen.care.repo.languagepack.f;
import com.ugreen.common.l;
import com.ugreen.common.session.a;
import com.ugreen.iot.base.b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f30633a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f30634b = new LinkedHashMap();
    public static final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile b f30635d;

    public static final IllegalStateException d(String str, String str2) {
        String strH = d.h("Repository not initialized for ", str, ", action=", str2);
        boolean z10 = l.f27667a;
        Log.e("SessionRepositoryProvider", strH);
        return new IllegalStateException(strH);
    }

    public static void g(Class cls, Object obj) {
        LinkedHashMap linkedHashMap = f30634b;
        if (linkedHashMap.containsKey(cls)) {
            throw new IllegalStateException("Repository 已存在: ".concat(cls.getSimpleName()));
        }
        linkedHashMap.put(cls, obj);
    }

    @Override // com.ugreen.common.session.a
    public final void a() {
        LinkedHashMap linkedHashMap = f30634b;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            it.next();
        }
        linkedHashMap.clear();
    }

    @Override // com.ugreen.common.session.a
    public final void b() {
        for (Object obj : f30634b.values()) {
            if (obj instanceof com.ugreen.care.domain.repo.b) {
                ((com.ugreen.care.domain.repo.b) obj).f27492d.set(true);
            }
        }
    }

    @Override // com.ugreen.common.session.a
    public final void c(String appUrl, com.ugreen.common.session.b bVar) {
        kotlin.jvm.internal.h.g(appUrl, "appUrl");
        a();
        g(k.class, new com.ugreen.care.repo.d(new t(appUrl, 1), new com.ugreen.care.repo.remote.a()));
        g(com.ugreen.care.domain.repo.h.class, new c());
        g(g.class, new f());
        c.set(false);
    }

    public final Object e(Class cls) {
        Object obj;
        Object obj2 = f30634b.get(cls);
        if (obj2 == null) {
            obj2 = null;
        }
        if (obj2 != null) {
            return obj2;
        }
        boolean z10 = l.f27667a;
        Log.e("SessionRepositoryProvider", "Repository not initialized for " + cls.getSimpleName() + ", navigate to login");
        b bVar = f30635d;
        if (bVar != null && c.compareAndSet(false, true)) {
            bVar.invoke(cls.getSimpleName());
        }
        if (cls.equals(k.class)) {
            obj = g.f30630a;
        } else if (cls.equals(com.ugreen.care.domain.repo.d.class)) {
            obj = d.f30627a;
        } else if (cls.equals(com.ugreen.care.domain.repo.h.class)) {
            obj = f.f30629a;
        } else {
            obj = cls.equals(g.class) ? e.f30628a : null;
        }
        Object obj3 = obj != null ? obj : null;
        if (obj3 != null) {
            return obj3;
        }
        throw new IllegalStateException("Unsupported repository type for ".concat(cls.getSimpleName()).toString());
    }

    public final k f() {
        return (k) e(k.class);
    }
}
