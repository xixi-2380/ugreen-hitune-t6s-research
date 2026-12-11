package A3;

import A.n;
import android.content.Context;
import android.util.Log;
import com.facebook.imagepipeline.cache.g;
import com.facebook.imagepipeline.cache.m;
import com.facebook.soloader.t;
import com.facebook.soloader.u;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f52a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f53b;
    public final int c;

    public c(Context context, int i3) {
        this.f52a = context;
        this.c = i3;
        n nVar = new n(1);
        this.f53b = nVar;
        nVar.v(context.getApplicationInfo().sourceDir);
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [A3.d[], java.io.Serializable] */
    public n a() {
        Context context = this.f52a;
        n nVar = this.f53b;
        c cVar = new c(context, nVar);
        int i3 = 0;
        a aVar = new a(i3, context, nVar);
        m mVar = new m(1);
        b bVar = new b(context, i3);
        e eVar = new e(0);
        eVar.f55b = this.c;
        return new n(2, (Serializable) new d[]{cVar, aVar, mVar, bVar, eVar, new p031c5.e(), new g(1), new m(1)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // A3.d
    public boolean o(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        int i3;
        n nVar = this.f53b;
        Context context = this.f52a;
        String str = context.getApplicationInfo().sourceDir;
        if (new File(str).exists() && nVar.v(str)) {
            for (int i10 = 0; i10 < uVarArr.length; i10++) {
                Object[] objArr = uVarArr[i10];
                if (objArr instanceof t) {
                    uVarArr[i10] = ((t) objArr).a(context);
                }
            }
            return true;
        }
        int i11 = this.c;
        synchronized (nVar) {
            i3 = nVar.f32b;
        }
        if (i11 == i3) {
            return false;
        }
        Log.w("soloader.recovery.DetectDataAppMove", "Context was updated (perhaps by another thread)");
        return true;
    }

    public c(Context context, n nVar) {
        int i3;
        this.f52a = context;
        this.f53b = nVar;
        synchronized (nVar) {
            i3 = nVar.f32b;
        }
        this.c = i3;
    }
}
