package R1;

import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import io.netty.util.internal.StringUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f4405b;
    public volatile Map c;

    public l(Map map) {
        this.f4405b = Collections.unmodifiableMap(map);
    }

    @Override // R1.i
    public final Map a() {
        if (this.c == null) {
            synchronized (this) {
                try {
                    if (this.c == null) {
                        this.c = Collections.unmodifiableMap(b());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }

    public final HashMap b() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f4405b.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                String str = ((k) list.get(i3)).f4404a;
                if (!TextUtils.isEmpty(str)) {
                    sb2.append(str);
                    if (i3 != list.size() - 1) {
                        sb2.append(StringUtil.COMMA);
                    }
                }
            }
            String string = sb2.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put(entry.getKey(), string);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f4405b.equals(((l) obj).f4405b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4405b.hashCode();
    }

    public final String toString() {
        return d1.t(new StringBuilder("LazyHeaders{headers="), this.f4405b, '}');
    }
}
