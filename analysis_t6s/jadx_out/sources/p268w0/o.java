package p268w0;

import C4.F;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.lazy.grid.y;
import com.bumptech.glide.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.rx3.j;
import p078fc.b;
import p143l0.c;
import p143l0.h;
import p192p2.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f38024b;
    public final d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f38025d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f38026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f38027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f38028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f38029h;

    public o(Context context, c cVar) {
        e.g(context, "Context cannot be null");
        this.f38023a = context.getApplicationContext();
        this.f38024b = cVar;
        this.c = p.f38030d;
    }

    @Override // p268w0.h
    public final void a(b bVar) {
        synchronized (this.f38025d) {
            this.f38029h = bVar;
        }
        synchronized (this.f38025d) {
            try {
                if (this.f38029h == null) {
                    return;
                }
                if (this.f38027f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new F("emojiCompat", 1));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f38028g = threadPoolExecutor;
                    this.f38027f = threadPoolExecutor;
                }
                this.f38027f.execute(new j(this, 7));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f38025d) {
            try {
                this.f38029h = null;
                Handler handler = this.f38026e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f38026e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f38028g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f38027f = null;
                this.f38028g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final h c() {
        try {
            d dVar = this.c;
            Context context = this.f38023a;
            c cVar = this.f38024b;
            dVar.getClass();
            Object[] objArr = {cVar};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            y yVarA = p143l0.b.a(context, Collections.unmodifiableList(arrayList));
            int i3 = yVarA.f8886a;
            if (i3 != 0) {
                throw new RuntimeException(d1.m(i3, "fetchFonts failed (", ")"));
            }
            h[] hVarArr = (h[]) yVarA.f8887b.get(0);
            if (hVarArr == null || hVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return hVarArr[0];
        } catch (PackageManager.NameNotFoundException e10) {
            throw new RuntimeException("provider not found", e10);
        }
    }
}
