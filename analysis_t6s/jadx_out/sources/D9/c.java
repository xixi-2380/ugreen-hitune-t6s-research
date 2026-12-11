package D9;

import com.google.android.exoplayer2.AbstractC1141j;
import com.google.common.collect.W2;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.function.Supplier;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f927b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f926a = i3;
        this.f927b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        p051dc.a aVar;
        int i3 = this.f926a;
        Object obj = this.f927b;
        switch (i3) {
            case 0:
                d dVar = (d) obj;
                boolean z10 = l.f27667a;
                Log.d("TokenRefresh", "执行token刷新");
                try {
                    p051dc.a aVar2 = dVar.f929b;
                    Boolean bool = aVar2 != null ? (Boolean) aVar2.invoke() : null;
                    Log.d("TokenRefresh", "刷新结果: " + bool);
                    if (!h.b(bool, Boolean.TRUE) || (aVar = dVar.c) == null) {
                        return null;
                    }
                    return (String) aVar.invoke();
                } catch (Exception e10) {
                    boolean z11 = l.f27667a;
                    AbstractC1141j.z("刷新token失败: ", e10.getMessage(), "TokenRefresh");
                    return null;
                }
            default:
                return ((W2) obj).q0();
        }
    }
}
