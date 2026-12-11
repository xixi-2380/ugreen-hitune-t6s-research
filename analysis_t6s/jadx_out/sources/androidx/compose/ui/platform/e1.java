package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.C0684j0;
import androidx.compose.runtime.C0701s0;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC2121j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 implements InterfaceC0966y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.internal.e f11946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0684j0 f11947b;
    public final /* synthetic */ C0701s0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f11948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f11949e;

    public e1(kotlinx.coroutines.internal.e eVar, C0684j0 c0684j0, C0701s0 c0701s0, Ref$ObjectRef ref$ObjectRef, View view) {
        this.f11946a = eVar;
        this.f11947b = c0684j0;
        this.c = c0701s0;
        this.f11948d = ref$ObjectRef;
        this.f11949e = view;
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
        boolean z10;
        int i3 = d1.f11944a[lifecycle$Event.ordinal()];
        InterfaceC2121j interfaceC2121jX = null;
        if (i3 == 1) {
            kotlinx.coroutines.D.A(this.f11946a, null, CoroutineStart.UNDISPATCHED, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.f11948d, this.c, c, this, this.f11949e, null), 1);
            return;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 != 4) {
                    return;
                }
                this.c.w();
                return;
            } else {
                C0701s0 c0701s0 = this.c;
                synchronized (c0701s0.f10861b) {
                    c0701s0.f10875s = true;
                }
                return;
            }
        }
        C0684j0 c0684j0 = this.f11947b;
        if (c0684j0 != null) {
            androidx.compose.runtime.P p3 = c0684j0.f10767b;
            synchronized (p3.f10659a) {
                try {
                    synchronized (p3.f10659a) {
                        z10 = p3.f10661d;
                    }
                    if (!z10) {
                        ArrayList arrayList = p3.f10660b;
                        p3.f10660b = p3.c;
                        p3.c = arrayList;
                        p3.f10661d = true;
                        int size = arrayList.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            ((Continuation) arrayList.get(i10)).resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
                        }
                        arrayList.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0701s0 c0701s1 = this.c;
        synchronized (c0701s1.f10861b) {
            if (c0701s1.f10875s) {
                c0701s1.f10875s = false;
                interfaceC2121jX = c0701s1.x();
            }
        }
        if (interfaceC2121jX != null) {
            ((C2122k) interfaceC2121jX).resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
        }
    }
}
