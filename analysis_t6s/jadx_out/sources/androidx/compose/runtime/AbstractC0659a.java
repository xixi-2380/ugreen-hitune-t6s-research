package androidx.compose.runtime;

import android.os.Looper;
import kotlin.Lazy;

/* JADX INFO: renamed from: androidx.compose.runtime.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0659a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f10673a = kotlin.d.b(new p051dc.a() { // from class: androidx.compose.runtime.ActualAndroid_androidKt$DefaultMonotonicFrameClock$2
        @Override // p051dc.a
        public final U invoke() {
            return Looper.getMainLooper() != null ? B.f10603a : w0.f10991a;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f10674b;

    static {
        long id2;
        try {
            id2 = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id2 = -1;
        }
        f10674b = id2;
    }
}
