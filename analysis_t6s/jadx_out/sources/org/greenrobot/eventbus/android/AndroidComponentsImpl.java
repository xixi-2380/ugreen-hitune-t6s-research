package org.greenrobot.eventbus.android;

import com.th3rdwave.safeareacontext.g;
import p192p2.c;
import p192p2.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class AndroidComponentsImpl {
    public static final AndroidComponentsImpl c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f36701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f36702b;

    static {
        AndroidComponentsImpl androidComponentsImpl = null;
        if (g.E()) {
            try {
                androidComponentsImpl = (AndroidComponentsImpl) AndroidComponentsImpl.class.getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
        }
        c = androidComponentsImpl;
    }

    public AndroidComponentsImpl() {
        c cVar = new c();
        d dVar = new d(27);
        this.f36701a = cVar;
        this.f36702b = dVar;
    }
}
