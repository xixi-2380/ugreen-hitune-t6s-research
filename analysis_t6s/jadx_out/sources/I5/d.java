package I5;

import com.jmesh.blebase.exception.BleException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends L5.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f2669e;

    public d(a aVar) {
        this.f2669e = aVar;
    }

    public final void c(BleException bleException) {
        HashMap map = f.f2672a;
        f.g("mtu 设置失败: " + bleException.getDescription());
        this.f2669e.invoke();
    }
}
