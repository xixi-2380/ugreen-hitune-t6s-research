package androidx.p011lifecycle;

import kotlin.Result;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.sync.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class W implements InterfaceC0966y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lifecycle$Event f13177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f13178b;
    public final /* synthetic */ B c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Lifecycle$Event f13179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2122k f13180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f13181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function2 f13182g;

    public W(Lifecycle$Event lifecycle$Event, Ref$ObjectRef ref$ObjectRef, B b10, Lifecycle$Event lifecycle$Event2, C2122k c2122k, d dVar, Function2 function2) {
        this.f13177a = lifecycle$Event;
        this.f13178b = ref$ObjectRef;
        this.c = b10;
        this.f13179d = lifecycle$Event2;
        this.f13180e = c2122k;
        this.f13181f = dVar;
        this.f13182g = function2;
    }

    /* JADX WARN: Type inference failed for: r4v9, types: [T, kotlinx.coroutines.x0] */
    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
        Lifecycle$Event lifecycle$Event2 = this.f13177a;
        Ref$ObjectRef ref$ObjectRef = this.f13178b;
        if (lifecycle$Event == lifecycle$Event2) {
            ref$ObjectRef.element = D.A(this.c, null, null, new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1(this.f13181f, this.f13182g, null), 3);
            return;
        }
        if (lifecycle$Event == this.f13179d) {
            InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) ref$ObjectRef.element;
            if (interfaceC2117g0 != null) {
                interfaceC2117g0.a(null);
            }
            ref$ObjectRef.element = null;
        }
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            this.f13180e.resumeWith(Result.m708constructorimpl(m.f33901a));
        }
    }
}
