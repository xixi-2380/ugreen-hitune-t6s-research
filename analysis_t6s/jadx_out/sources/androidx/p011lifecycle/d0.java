package androidx.p011lifecycle;

import Ac.e;
import C0.f;
import android.app.Application;
import com.google.android.exoplayer2.P;
import com.swmansion.rnscreens.Y;
import io.mimi.sdk.testflow.activity.c;
import io.mimi.sdk.testflow.activity.usecase.b;
import p056e1.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13197a;

    public /* synthetic */ d0(int i3) {
        this.f13197a = i3;
    }

    @Override // androidx.p011lifecycle.k0
    public final i0 c(Class cls, f fVar) {
        switch (this.f13197a) {
            case 0:
                return new f0();
            case 1:
                Object obj = fVar.f522a.get(j0.f13212d);
                if (obj == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Application application = (Application) obj;
                return new c(new P(new Y(application), 19), new b(new h(application, 3)), new e(application, 2));
            default:
                return new io.mimi.sdk.testflow.fragment.e(0);
        }
    }
}
