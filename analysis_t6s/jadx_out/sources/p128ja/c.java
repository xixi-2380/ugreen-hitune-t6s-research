package p128ja;

import com.ugreen.iot.utils.h;
import com.ugreen.iot.viewModel.Q;
import java.util.Map;
import kotlin.collections.AbstractC1931a;
import kotlin.collections.AbstractC1938h;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33511b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f33510a = i3;
        this.f33511b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f33510a) {
            case 0:
                h hVar = (h) this.f33511b;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                hVar.invoke(bool);
                return m.f33901a;
            case 1:
                Q q3 = (Q) this.f33511b;
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                q3.invoke(bool2);
                return m.f33901a;
            case 2:
                return obj == ((AbstractC1931a) this.f33511b) ? "(this Collection)" : String.valueOf(obj);
            case 3:
                AbstractC1938h abstractC1938h = (AbstractC1938h) this.f33511b;
                Map.Entry it = (Map.Entry) obj;
                kotlin.jvm.internal.h.g(it, "it");
                StringBuilder sb2 = new StringBuilder();
                Object key = it.getKey();
                sb2.append(key == abstractC1938h ? "(this Map)" : String.valueOf(key));
                sb2.append('=');
                Object value = it.getValue();
                sb2.append(value != abstractC1938h ? String.valueOf(value) : "(this Map)");
                return sb2.toString();
            default:
                return ((A.m) this.f33511b).a(((Integer) obj).intValue());
        }
    }
}
