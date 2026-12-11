package p087g9;

import androidx.media3.common.d;
import com.tencent.mars.xlog.Log;
import com.ugreen.care.domain.repo.e;
import com.ugreen.care.repo.b;
import com.ugreen.common.l;
import com.ugreen.common.session.a;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f30625a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f30626b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f30626b = linkedHashMap;
        b bVar = new b();
        if (linkedHashMap.containsKey(e.class)) {
            throw new IllegalStateException("Repository 已存在: ".concat(e.class.getSimpleName()));
        }
        linkedHashMap.put(e.class, bVar);
    }

    public static final IllegalStateException d(String str, String str2) {
        String strH = d.h("Repository not initialized for ", str, ", action=", str2);
        boolean z10 = l.f27667a;
        Log.e("GlobalRepositoryProvider", strH);
        return new IllegalStateException(strH);
    }

    @Override // com.ugreen.common.session.a
    public final void c(String appUrl, com.ugreen.common.session.b bVar) {
        h.g(appUrl, "appUrl");
    }

    public final e e() {
        Object obj;
        Object obj2 = f30626b.get(e.class);
        if (obj2 == null) {
            obj2 = null;
        }
        if (obj2 == null) {
            boolean z10 = l.f27667a;
            Log.e("GlobalRepositoryProvider", "Repository not initialized for " + e.class.getSimpleName() + ", use fallback repository");
            if (e.class.equals(e.class)) {
                obj = a.f30622a;
            } else {
                obj = e.class.equals(b.class) ? b.f30624a : null;
            }
            Object obj3 = obj != null ? obj : null;
            if (obj3 == null) {
                throw new IllegalStateException("Unsupported repository type for ".concat(e.class.getSimpleName()).toString());
            }
            obj2 = obj3;
        }
        return (e) obj2;
    }

    @Override // com.ugreen.common.session.a
    public final void a() {
    }

    @Override // com.ugreen.common.session.a
    public final void b() {
    }
}
