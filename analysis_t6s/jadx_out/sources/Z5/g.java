package Z5;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements bleshadow.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p123j1.a f6579b;
    public final p123j1.a c;

    public /* synthetic */ g(p123j1.a aVar, p123j1.a aVar2, int i3) {
        this.f6578a = i3;
        this.f6579b = aVar;
        this.c = aVar2;
    }

    @Override // p123j1.a
    public final Object get() {
        Object mVar;
        switch (this.f6578a) {
            case 0:
                int iIntValue = Integer.valueOf(Build.VERSION.SDK_INT).intValue();
                if (iIntValue < 23) {
                    mVar = new p113i6.m();
                } else {
                    mVar = iIntValue < 31 ? (p113i6.l) this.f6579b.get() : (p113i6.l) this.c.get();
                }
                p289y3.a.n(mVar);
                return mVar;
            case 1:
                int iIntValue2 = Integer.valueOf(Build.VERSION.SDK_INT).intValue();
                int iIntValue3 = ((Integer) this.f6579b.get()).intValue();
                boolean zBooleanValue = ((Boolean) this.c.get()).booleanValue();
                int iMin = Math.min(iIntValue2, iIntValue3);
                if (iMin < 23) {
                    return new String[0][];
                }
                if (iMin < 29) {
                    return new String[][]{new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}};
                }
                if (iMin < 31) {
                    return new String[][]{new String[]{"android.permission.ACCESS_FINE_LOCATION"}};
                }
                return zBooleanValue ? new String[][]{new String[]{"android.permission.BLUETOOTH_SCAN"}} : new String[][]{new String[]{"android.permission.BLUETOOTH_SCAN"}, new String[]{"android.permission.ACCESS_FINE_LOCATION"}};
            case 2:
                return new p045d6.e((p098h6.e) this.f6579b.get(), (p074f6.j) this.c.get());
            default:
                return new g6.j((p113i6.s) this.f6579b.get(), (p113i6.l) this.c.get());
        }
    }
}
