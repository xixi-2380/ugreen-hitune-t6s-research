package Y5;

import android.os.Build;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f6247b;

    public /* synthetic */ d(i iVar, int i3) {
        this.f6246a = i3;
        this.f6247b = iVar;
    }

    @Override // p051dc.a
    public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
        switch (this.f6246a) {
            case 0:
                i.i(this.f6247b);
                break;
            case 1:
                this.f6247b.m();
                break;
            case 2:
                i iVar = this.f6247b;
                if (iVar.l()) {
                    iVar.n(new d(iVar, 5));
                }
                return kotlin.m.f33901a;
            case 3:
                i iVar2 = this.f6247b;
                if (iVar2.l()) {
                    iVar2.n(new d(iVar2, 8));
                }
                return kotlin.m.f33901a;
            case 4:
                i iVar3 = this.f6247b;
                if (iVar3.l()) {
                    iVar3.n(new d(iVar3, 0));
                }
                return kotlin.m.f33901a;
            case 5:
                i iVar4 = this.f6247b;
                if (Settings.System.canWrite(iVar4.requireContext())) {
                    b bVar = iVar4.f6257d;
                    if (bVar == null) {
                        kotlin.jvm.internal.h.n("task");
                        throw null;
                    }
                    ((a) bVar).b();
                } else {
                    l lVar = iVar4.c;
                    if (lVar == null) {
                        kotlin.jvm.internal.h.n("pb");
                        throw null;
                    }
                    I2.b bVar2 = lVar.f6282p;
                    if (bVar2 != null) {
                        b bVar3 = iVar4.f6257d;
                        if (bVar3 == null) {
                            kotlin.jvm.internal.h.n("task");
                            throw null;
                        }
                        bVar2.c(((a) bVar3).c, kotlin.reflect.full.a.H("android.permission.WRITE_SETTINGS"), false);
                    }
                }
                return kotlin.m.f33901a;
            case 6:
                i.k(this.f6247b);
                break;
            case 7:
                i iVar5 = this.f6247b;
                if (iVar5.l()) {
                    iVar5.n(new d(iVar5, 6));
                }
                return kotlin.m.f33901a;
            default:
                int i3 = Build.VERSION.SDK_INT;
                i iVar6 = this.f6247b;
                if (i3 < 26) {
                    b bVar4 = iVar6.f6257d;
                    if (bVar4 == null) {
                        kotlin.jvm.internal.h.n("task");
                        throw null;
                    }
                    ((a) bVar4).b();
                } else if (new p055e0.l(iVar6.requireContext()).f30172a.areNotificationsEnabled()) {
                    b bVar5 = iVar6.f6257d;
                    if (bVar5 == null) {
                        kotlin.jvm.internal.h.n("task");
                        throw null;
                    }
                    ((a) bVar5).b();
                } else {
                    l lVar2 = iVar6.c;
                    if (lVar2 == null) {
                        kotlin.jvm.internal.h.n("pb");
                        throw null;
                    }
                    I2.b bVar6 = lVar2.f6282p;
                    if (bVar6 != null) {
                        b bVar7 = iVar6.f6257d;
                        if (bVar7 == null) {
                            kotlin.jvm.internal.h.n("task");
                            throw null;
                        }
                        bVar6.c(((a) bVar7).c, kotlin.reflect.full.a.H("android.permission.POST_NOTIFICATIONS"), false);
                    }
                }
                return kotlin.m.f33901a;
        }
        return kotlin.m.f33901a;
    }
}
