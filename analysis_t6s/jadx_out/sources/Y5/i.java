package Y5;

import B4.RunnableC0163c;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import androidx.fragment.app.C0910d0;
import androidx.fragment.app.H;
import com.google.common.reflect.x;
import com.luck.picture.lib.permissions.PermissionUtil;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LY5/i;", "Landroidx/fragment/app/H;", "<init>", "()V", "permissionx_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f6256b = new Handler(Looper.getMainLooper());
    public l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f6257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.activity.result.f f6258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.activity.result.f f6259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.activity.result.f f6260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.activity.result.f f6261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.activity.result.f f6262i;
    public final androidx.activity.result.f j;
    public final androidx.activity.result.f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.activity.result.f f6263l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.activity.result.f f6264m;

    public i() {
        final int i3 = 0;
        androidx.activity.result.f fVarRegisterForActivityResult = registerForActivityResult(new C0910d0(1), new androidx.activity.result.c(this) { // from class: Y5.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f6253b;

            {
                this.f6253b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                switch (i3) {
                    case 0:
                        i iVar = this.f6253b;
                        iVar.n(new f(0, iVar, (Map) obj));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        final int i10 = 1;
                        final i iVar2 = this.f6253b;
                        iVar2.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i10) {
                                    case 0:
                                        Boolean bool2 = bool;
                                        kotlin.jvm.internal.h.d(bool2);
                                        final boolean zBooleanValue = bool2.booleanValue();
                                        final i iVar3 = iVar2;
                                        if (iVar3.l()) {
                                            final int i11 = 0;
                                            iVar3.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i11) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar4 = iVar3;
                                                            if (z10) {
                                                                l lVar = iVar4.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar4.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar4.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar4.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar4.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar4.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar4.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar4.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar4.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar4.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar4.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar4.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar4.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar4.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar5 = iVar3;
                                                            if (z11) {
                                                                l lVar8 = iVar5.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar5.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar5.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar5.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar5.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar5.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar5.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar5.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar5.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar5.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar5.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar5.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar5.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar5.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool3 = bool;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue2 = bool3.booleanValue();
                                        final i iVar4 = iVar2;
                                        if (iVar4.l()) {
                                            final int i12 = 1;
                                            iVar4.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i12) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar5 = iVar4;
                                                            if (z10) {
                                                                l lVar = iVar5.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar5.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar5.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar5.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar5.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar5.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar5.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar5.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar5.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar5.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar5.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar5.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar5.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar5.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar6 = iVar4;
                                                            if (z11) {
                                                                l lVar8 = iVar6.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar6.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar6.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar6.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar6.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar6.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar6.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar6.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar6.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar6.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar6.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar6.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar6.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar6.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    case 2:
                        i iVar3 = this.f6253b;
                        iVar3.n(new d(iVar3, 1));
                        return;
                    case 3:
                        i iVar4 = this.f6253b;
                        iVar4.n(new d(iVar4, 2));
                        return;
                    case 4:
                        i iVar5 = this.f6253b;
                        iVar5.n(new d(iVar5, 7));
                        return;
                    case 5:
                        i iVar6 = this.f6253b;
                        iVar6.n(new d(iVar6, 4));
                        return;
                    case 6:
                        i iVar7 = this.f6253b;
                        iVar7.n(new d(iVar7, 3));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        final int i11 = 0;
                        final i iVar8 = this.f6253b;
                        iVar8.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i11) {
                                    case 0:
                                        Boolean bool3 = bool2;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar8;
                                        if (iVar9.l()) {
                                            final int i12 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i12) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar10 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar10.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar10.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar10.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar10.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar10.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar10.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar10.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar10.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar10.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar10.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar10.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar10.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar10.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar10.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar11.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar11.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar11.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar11.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar11.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar11.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar11.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar11.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar11.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar11.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar11.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar11.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar11.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool2;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar8;
                                        if (iVar10.l()) {
                                            final int i13 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i13) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    default:
                        i iVar9 = this.f6253b;
                        if (iVar9.l()) {
                            b bVar = iVar9.f6257d;
                            if (bVar == null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            l lVar = iVar9.c;
                            if (lVar != null) {
                                bVar.a(new ArrayList(lVar.f6280n));
                                return;
                            } else {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        kotlin.jvm.internal.h.f(fVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.f6258e = fVarRegisterForActivityResult;
        final int i10 = 1;
        androidx.activity.result.f fVarRegisterForActivityResult2 = registerForActivityResult(new C0910d0(2), new androidx.activity.result.c(this) { // from class: Y5.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f6253b;

            {
                this.f6253b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                switch (i10) {
                    case 0:
                        i iVar = this.f6253b;
                        iVar.n(new f(0, iVar, (Map) obj));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        final int i11 = 1;
                        final i iVar2 = this.f6253b;
                        iVar2.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i11) {
                                    case 0:
                                        Boolean bool3 = bool;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar2;
                                        if (iVar9.l()) {
                                            final int i12 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i12) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar2;
                                        if (iVar10.l()) {
                                            final int i13 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i13) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    case 2:
                        i iVar3 = this.f6253b;
                        iVar3.n(new d(iVar3, 1));
                        return;
                    case 3:
                        i iVar4 = this.f6253b;
                        iVar4.n(new d(iVar4, 2));
                        return;
                    case 4:
                        i iVar5 = this.f6253b;
                        iVar5.n(new d(iVar5, 7));
                        return;
                    case 5:
                        i iVar6 = this.f6253b;
                        iVar6.n(new d(iVar6, 4));
                        return;
                    case 6:
                        i iVar7 = this.f6253b;
                        iVar7.n(new d(iVar7, 3));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        final int i12 = 0;
                        final i iVar8 = this.f6253b;
                        iVar8.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i12) {
                                    case 0:
                                        Boolean bool3 = bool2;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar8;
                                        if (iVar9.l()) {
                                            final int i13 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i13) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool2;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar8;
                                        if (iVar10.l()) {
                                            final int i14 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i14) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    default:
                        i iVar9 = this.f6253b;
                        if (iVar9.l()) {
                            b bVar = iVar9.f6257d;
                            if (bVar == null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            l lVar = iVar9.c;
                            if (lVar != null) {
                                bVar.a(new ArrayList(lVar.f6280n));
                                return;
                            } else {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        kotlin.jvm.internal.h.f(fVarRegisterForActivityResult2, "registerForActivityResult(...)");
        this.f6259f = fVarRegisterForActivityResult2;
        final int i11 = 2;
        androidx.activity.result.f fVarRegisterForActivityResult3 = registerForActivityResult(new C0910d0(3), new androidx.activity.result.c(this) { // from class: Y5.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f6253b;

            {
                this.f6253b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                switch (i11) {
                    case 0:
                        i iVar = this.f6253b;
                        iVar.n(new f(0, iVar, (Map) obj));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        final int i12 = 1;
                        final i iVar2 = this.f6253b;
                        iVar2.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i12) {
                                    case 0:
                                        Boolean bool3 = bool;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar2;
                                        if (iVar9.l()) {
                                            final int i13 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i13) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar2;
                                        if (iVar10.l()) {
                                            final int i14 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i14) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    case 2:
                        i iVar3 = this.f6253b;
                        iVar3.n(new d(iVar3, 1));
                        return;
                    case 3:
                        i iVar4 = this.f6253b;
                        iVar4.n(new d(iVar4, 2));
                        return;
                    case 4:
                        i iVar5 = this.f6253b;
                        iVar5.n(new d(iVar5, 7));
                        return;
                    case 5:
                        i iVar6 = this.f6253b;
                        iVar6.n(new d(iVar6, 4));
                        return;
                    case 6:
                        i iVar7 = this.f6253b;
                        iVar7.n(new d(iVar7, 3));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        final int i13 = 0;
                        final i iVar8 = this.f6253b;
                        iVar8.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i13) {
                                    case 0:
                                        Boolean bool3 = bool2;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar8;
                                        if (iVar9.l()) {
                                            final int i14 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i14) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool2;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar8;
                                        if (iVar10.l()) {
                                            final int i15 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i15) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    default:
                        i iVar9 = this.f6253b;
                        if (iVar9.l()) {
                            b bVar = iVar9.f6257d;
                            if (bVar == null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            l lVar = iVar9.c;
                            if (lVar != null) {
                                bVar.a(new ArrayList(lVar.f6280n));
                                return;
                            } else {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        kotlin.jvm.internal.h.f(fVarRegisterForActivityResult3, "registerForActivityResult(...)");
        this.f6260g = fVarRegisterForActivityResult3;
        final int i12 = 3;
        androidx.activity.result.f fVarRegisterForActivityResult4 = registerForActivityResult(new C0910d0(3), new androidx.activity.result.c(this) { // from class: Y5.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f6253b;

            {
                this.f6253b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                switch (i12) {
                    case 0:
                        i iVar = this.f6253b;
                        iVar.n(new f(0, iVar, (Map) obj));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        final int i13 = 1;
                        final i iVar2 = this.f6253b;
                        iVar2.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i13) {
                                    case 0:
                                        Boolean bool3 = bool;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar2;
                                        if (iVar9.l()) {
                                            final int i14 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i14) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar2;
                                        if (iVar10.l()) {
                                            final int i15 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i15) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    case 2:
                        i iVar3 = this.f6253b;
                        iVar3.n(new d(iVar3, 1));
                        return;
                    case 3:
                        i iVar4 = this.f6253b;
                        iVar4.n(new d(iVar4, 2));
                        return;
                    case 4:
                        i iVar5 = this.f6253b;
                        iVar5.n(new d(iVar5, 7));
                        return;
                    case 5:
                        i iVar6 = this.f6253b;
                        iVar6.n(new d(iVar6, 4));
                        return;
                    case 6:
                        i iVar7 = this.f6253b;
                        iVar7.n(new d(iVar7, 3));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        final int i14 = 0;
                        final i iVar8 = this.f6253b;
                        iVar8.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i14) {
                                    case 0:
                                        Boolean bool3 = bool2;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar8;
                                        if (iVar9.l()) {
                                            final int i15 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i15) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool2;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar8;
                                        if (iVar10.l()) {
                                            final int i16 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i16) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    default:
                        i iVar9 = this.f6253b;
                        if (iVar9.l()) {
                            b bVar = iVar9.f6257d;
                            if (bVar == null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            l lVar = iVar9.c;
                            if (lVar != null) {
                                bVar.a(new ArrayList(lVar.f6280n));
                                return;
                            } else {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        kotlin.jvm.internal.h.f(fVarRegisterForActivityResult4, "registerForActivityResult(...)");
        this.f6261h = fVarRegisterForActivityResult4;
        final int i13 = 4;
        androidx.activity.result.f fVarRegisterForActivityResult5 = registerForActivityResult(new C0910d0(3), new androidx.activity.result.c(this) { // from class: Y5.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f6253b;

            {
                this.f6253b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                switch (i13) {
                    case 0:
                        i iVar = this.f6253b;
                        iVar.n(new f(0, iVar, (Map) obj));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        final int i14 = 1;
                        final i iVar2 = this.f6253b;
                        iVar2.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i14) {
                                    case 0:
                                        Boolean bool3 = bool;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar2;
                                        if (iVar9.l()) {
                                            final int i15 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i15) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar2;
                                        if (iVar10.l()) {
                                            final int i16 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i16) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    case 2:
                        i iVar3 = this.f6253b;
                        iVar3.n(new d(iVar3, 1));
                        return;
                    case 3:
                        i iVar4 = this.f6253b;
                        iVar4.n(new d(iVar4, 2));
                        return;
                    case 4:
                        i iVar5 = this.f6253b;
                        iVar5.n(new d(iVar5, 7));
                        return;
                    case 5:
                        i iVar6 = this.f6253b;
                        iVar6.n(new d(iVar6, 4));
                        return;
                    case 6:
                        i iVar7 = this.f6253b;
                        iVar7.n(new d(iVar7, 3));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        final int i15 = 0;
                        final i iVar8 = this.f6253b;
                        iVar8.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i15) {
                                    case 0:
                                        Boolean bool3 = bool2;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar8;
                                        if (iVar9.l()) {
                                            final int i16 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i16) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool2;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar8;
                                        if (iVar10.l()) {
                                            final int i17 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i17) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    default:
                        i iVar9 = this.f6253b;
                        if (iVar9.l()) {
                            b bVar = iVar9.f6257d;
                            if (bVar == null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            l lVar = iVar9.c;
                            if (lVar != null) {
                                bVar.a(new ArrayList(lVar.f6280n));
                                return;
                            } else {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        kotlin.jvm.internal.h.f(fVarRegisterForActivityResult5, "registerForActivityResult(...)");
        this.f6262i = fVarRegisterForActivityResult5;
        final int i14 = 5;
        androidx.activity.result.f fVarRegisterForActivityResult6 = registerForActivityResult(new C0910d0(3), new androidx.activity.result.c(this) { // from class: Y5.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f6253b;

            {
                this.f6253b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                switch (i14) {
                    case 0:
                        i iVar = this.f6253b;
                        iVar.n(new f(0, iVar, (Map) obj));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        final int i15 = 1;
                        final i iVar2 = this.f6253b;
                        iVar2.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i15) {
                                    case 0:
                                        Boolean bool3 = bool;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar2;
                                        if (iVar9.l()) {
                                            final int i16 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i16) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar2;
                                        if (iVar10.l()) {
                                            final int i17 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i17) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    case 2:
                        i iVar3 = this.f6253b;
                        iVar3.n(new d(iVar3, 1));
                        return;
                    case 3:
                        i iVar4 = this.f6253b;
                        iVar4.n(new d(iVar4, 2));
                        return;
                    case 4:
                        i iVar5 = this.f6253b;
                        iVar5.n(new d(iVar5, 7));
                        return;
                    case 5:
                        i iVar6 = this.f6253b;
                        iVar6.n(new d(iVar6, 4));
                        return;
                    case 6:
                        i iVar7 = this.f6253b;
                        iVar7.n(new d(iVar7, 3));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        final int i16 = 0;
                        final i iVar8 = this.f6253b;
                        iVar8.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i16) {
                                    case 0:
                                        Boolean bool3 = bool2;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar8;
                                        if (iVar9.l()) {
                                            final int i17 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i17) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool2;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar8;
                                        if (iVar10.l()) {
                                            final int i18 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i18) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    default:
                        i iVar9 = this.f6253b;
                        if (iVar9.l()) {
                            b bVar = iVar9.f6257d;
                            if (bVar == null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            l lVar = iVar9.c;
                            if (lVar != null) {
                                bVar.a(new ArrayList(lVar.f6280n));
                                return;
                            } else {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        kotlin.jvm.internal.h.f(fVarRegisterForActivityResult6, "registerForActivityResult(...)");
        this.j = fVarRegisterForActivityResult6;
        final int i15 = 6;
        androidx.activity.result.f fVarRegisterForActivityResult7 = registerForActivityResult(new C0910d0(3), new androidx.activity.result.c(this) { // from class: Y5.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f6253b;

            {
                this.f6253b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                switch (i15) {
                    case 0:
                        i iVar = this.f6253b;
                        iVar.n(new f(0, iVar, (Map) obj));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        final int i16 = 1;
                        final i iVar2 = this.f6253b;
                        iVar2.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i16) {
                                    case 0:
                                        Boolean bool3 = bool;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar2;
                                        if (iVar9.l()) {
                                            final int i17 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i17) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar2;
                                        if (iVar10.l()) {
                                            final int i18 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i18) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    case 2:
                        i iVar3 = this.f6253b;
                        iVar3.n(new d(iVar3, 1));
                        return;
                    case 3:
                        i iVar4 = this.f6253b;
                        iVar4.n(new d(iVar4, 2));
                        return;
                    case 4:
                        i iVar5 = this.f6253b;
                        iVar5.n(new d(iVar5, 7));
                        return;
                    case 5:
                        i iVar6 = this.f6253b;
                        iVar6.n(new d(iVar6, 4));
                        return;
                    case 6:
                        i iVar7 = this.f6253b;
                        iVar7.n(new d(iVar7, 3));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        final int i17 = 0;
                        final i iVar8 = this.f6253b;
                        iVar8.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i17) {
                                    case 0:
                                        Boolean bool3 = bool2;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar8;
                                        if (iVar9.l()) {
                                            final int i18 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i18) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool2;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar8;
                                        if (iVar10.l()) {
                                            final int i19 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i19) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    default:
                        i iVar9 = this.f6253b;
                        if (iVar9.l()) {
                            b bVar = iVar9.f6257d;
                            if (bVar == null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            l lVar = iVar9.c;
                            if (lVar != null) {
                                bVar.a(new ArrayList(lVar.f6280n));
                                return;
                            } else {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        kotlin.jvm.internal.h.f(fVarRegisterForActivityResult7, "registerForActivityResult(...)");
        this.k = fVarRegisterForActivityResult7;
        final int i16 = 7;
        androidx.activity.result.f fVarRegisterForActivityResult8 = registerForActivityResult(new C0910d0(2), new androidx.activity.result.c(this) { // from class: Y5.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f6253b;

            {
                this.f6253b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                switch (i16) {
                    case 0:
                        i iVar = this.f6253b;
                        iVar.n(new f(0, iVar, (Map) obj));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        final int i17 = 1;
                        final i iVar2 = this.f6253b;
                        iVar2.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i17) {
                                    case 0:
                                        Boolean bool3 = bool;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar2;
                                        if (iVar9.l()) {
                                            final int i18 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i18) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar2;
                                        if (iVar10.l()) {
                                            final int i19 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i19) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    case 2:
                        i iVar3 = this.f6253b;
                        iVar3.n(new d(iVar3, 1));
                        return;
                    case 3:
                        i iVar4 = this.f6253b;
                        iVar4.n(new d(iVar4, 2));
                        return;
                    case 4:
                        i iVar5 = this.f6253b;
                        iVar5.n(new d(iVar5, 7));
                        return;
                    case 5:
                        i iVar6 = this.f6253b;
                        iVar6.n(new d(iVar6, 4));
                        return;
                    case 6:
                        i iVar7 = this.f6253b;
                        iVar7.n(new d(iVar7, 3));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        final int i18 = 0;
                        final i iVar8 = this.f6253b;
                        iVar8.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i18) {
                                    case 0:
                                        Boolean bool3 = bool2;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar8;
                                        if (iVar9.l()) {
                                            final int i19 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i19) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool2;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar8;
                                        if (iVar10.l()) {
                                            final int i110 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i110) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    default:
                        i iVar9 = this.f6253b;
                        if (iVar9.l()) {
                            b bVar = iVar9.f6257d;
                            if (bVar == null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            l lVar = iVar9.c;
                            if (lVar != null) {
                                bVar.a(new ArrayList(lVar.f6280n));
                                return;
                            } else {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        kotlin.jvm.internal.h.f(fVarRegisterForActivityResult8, "registerForActivityResult(...)");
        this.f6263l = fVarRegisterForActivityResult8;
        final int i17 = 8;
        androidx.activity.result.f fVarRegisterForActivityResult9 = registerForActivityResult(new C0910d0(3), new androidx.activity.result.c(this) { // from class: Y5.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f6253b;

            {
                this.f6253b = this;
            }

            @Override // androidx.activity.result.c
            public final void onActivityResult(Object obj) {
                switch (i17) {
                    case 0:
                        i iVar = this.f6253b;
                        iVar.n(new f(0, iVar, (Map) obj));
                        return;
                    case 1:
                        final Boolean bool = (Boolean) obj;
                        final int i18 = 1;
                        final i iVar2 = this.f6253b;
                        iVar2.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i18) {
                                    case 0:
                                        Boolean bool3 = bool;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar2;
                                        if (iVar9.l()) {
                                            final int i19 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i19) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar2;
                                        if (iVar10.l()) {
                                            final int i110 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i110) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    case 2:
                        i iVar3 = this.f6253b;
                        iVar3.n(new d(iVar3, 1));
                        return;
                    case 3:
                        i iVar4 = this.f6253b;
                        iVar4.n(new d(iVar4, 2));
                        return;
                    case 4:
                        i iVar5 = this.f6253b;
                        iVar5.n(new d(iVar5, 7));
                        return;
                    case 5:
                        i iVar6 = this.f6253b;
                        iVar6.n(new d(iVar6, 4));
                        return;
                    case 6:
                        i iVar7 = this.f6253b;
                        iVar7.n(new d(iVar7, 3));
                        return;
                    case 7:
                        final Boolean bool2 = (Boolean) obj;
                        final int i19 = 0;
                        final i iVar8 = this.f6253b;
                        iVar8.n(new p051dc.a() { // from class: Y5.e
                            @Override // p051dc.a
                            public final Object invoke() {
                                switch (i19) {
                                    case 0:
                                        Boolean bool3 = bool2;
                                        kotlin.jvm.internal.h.d(bool3);
                                        final boolean zBooleanValue = bool3.booleanValue();
                                        final i iVar9 = iVar8;
                                        if (iVar9.l()) {
                                            final int i110 = 0;
                                            iVar9.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i110) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue;
                                                            i iVar11 = iVar9;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue;
                                                            i iVar12 = iVar9;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        Boolean bool4 = bool2;
                                        kotlin.jvm.internal.h.d(bool4);
                                        final boolean zBooleanValue2 = bool4.booleanValue();
                                        final i iVar10 = iVar8;
                                        if (iVar10.l()) {
                                            final int i111 = 1;
                                            iVar10.n(new p051dc.a() { // from class: Y5.h
                                                /* JADX WARN: Code duplicated, block: B:131:0x018b  */
                                                /* JADX WARN: Code duplicated, block: B:133:0x018f  */
                                                /* JADX WARN: Code duplicated, block: B:136:0x0197  */
                                                /* JADX WARN: Code duplicated, block: B:63:0x00be  */
                                                /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
                                                /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
                                                @Override // p051dc.a
                                                public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
                                                    b bVar;
                                                    b bVar2;
                                                    switch (i111) {
                                                        case 0:
                                                            boolean z10 = zBooleanValue2;
                                                            i iVar11 = iVar10;
                                                            if (z10) {
                                                                l lVar = iVar11.c;
                                                                if (lVar == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar.f6277i.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar2 = iVar11.c;
                                                                if (lVar2 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar2.j.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar3 = iVar11.c;
                                                                if (lVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar3.k.remove("android.permission.BODY_SENSORS_BACKGROUND");
                                                                b bVar3 = iVar11.f6257d;
                                                                if (bVar3 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar3).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale = iVar11.shouldShowRequestPermissionRationale("android.permission.BODY_SENSORS_BACKGROUND");
                                                                l lVar4 = iVar11.c;
                                                                if (lVar4 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar4.f6282p != null && zShouldShowRequestPermissionRationale) {
                                                                    ArrayList arrayList = new ArrayList();
                                                                    arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar5 = iVar11.c;
                                                                    if (lVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar4 = lVar5.f6282p;
                                                                    if (bVar4 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar11.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar5 = iVar11.f6257d;
                                                                    if (bVar5 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar4.c(((a) bVar5).c, arrayList, false);
                                                                } else if (lVar4.f6283q == null || zShouldShowRequestPermissionRationale) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                } else {
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    arrayList2.add("android.permission.BODY_SENSORS_BACKGROUND");
                                                                    l lVar6 = iVar11.c;
                                                                    if (lVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar = lVar6.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar);
                                                                    b bVar6 = iVar11.f6257d;
                                                                    if (bVar6 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar.x(((a) bVar6).f6244d, arrayList2);
                                                                }
                                                                l lVar7 = iVar11.c;
                                                                if (lVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar7.f6275g) {
                                                                    bVar = iVar11.f6257d;
                                                                    if (bVar != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                        default:
                                                            boolean z11 = zBooleanValue2;
                                                            i iVar12 = iVar10;
                                                            if (z11) {
                                                                l lVar8 = iVar12.c;
                                                                if (lVar8 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar8.f6277i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar9 = iVar12.c;
                                                                if (lVar9 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar9.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar10 = iVar12.c;
                                                                if (lVar10 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                lVar10.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                b bVar7 = iVar12.f6257d;
                                                                if (bVar7 == null) {
                                                                    kotlin.jvm.internal.h.n("task");
                                                                    throw null;
                                                                }
                                                                ((a) bVar7).b();
                                                            } else {
                                                                boolean zShouldShowRequestPermissionRationale2 = iVar12.shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                l lVar11 = iVar12.c;
                                                                if (lVar11 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (lVar11.f6282p != null && zShouldShowRequestPermissionRationale2) {
                                                                    ArrayList arrayList3 = new ArrayList();
                                                                    arrayList3.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar12 = iVar12.c;
                                                                    if (lVar12 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    I2.b bVar8 = lVar12.f6282p;
                                                                    if (bVar8 == null) {
                                                                        kotlin.jvm.internal.h.d(null);
                                                                        if (iVar12.f6257d != null) {
                                                                            throw null;
                                                                        }
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    b bVar9 = iVar12.f6257d;
                                                                    if (bVar9 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    bVar8.c(((a) bVar9).c, arrayList3, false);
                                                                } else if (lVar11.f6283q == null || zShouldShowRequestPermissionRationale2) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                } else {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    arrayList4.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                                                                    l lVar13 = iVar12.c;
                                                                    if (lVar13 == null) {
                                                                        kotlin.jvm.internal.h.n("pb");
                                                                        throw null;
                                                                    }
                                                                    x xVar2 = lVar13.f6283q;
                                                                    kotlin.jvm.internal.h.d(xVar2);
                                                                    b bVar10 = iVar12.f6257d;
                                                                    if (bVar10 == null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    xVar2.x(((a) bVar10).f6244d, arrayList4);
                                                                }
                                                                l lVar14 = iVar12.c;
                                                                if (lVar14 == null) {
                                                                    kotlin.jvm.internal.h.n("pb");
                                                                    throw null;
                                                                }
                                                                if (!lVar14.f6275g) {
                                                                    bVar2 = iVar12.f6257d;
                                                                    if (bVar2 != null) {
                                                                        kotlin.jvm.internal.h.n("task");
                                                                        throw null;
                                                                    }
                                                                    ((a) bVar2).b();
                                                                }
                                                            }
                                                            return kotlin.m.f33901a;
                                                    }
                                                }
                                            });
                                        }
                                        break;
                                }
                                return kotlin.m.f33901a;
                            }
                        });
                        return;
                    default:
                        i iVar9 = this.f6253b;
                        if (iVar9.l()) {
                            b bVar = iVar9.f6257d;
                            if (bVar == null) {
                                kotlin.jvm.internal.h.n("task");
                                throw null;
                            }
                            l lVar = iVar9.c;
                            if (lVar != null) {
                                bVar.a(new ArrayList(lVar.f6280n));
                                return;
                            } else {
                                kotlin.jvm.internal.h.n("pb");
                                throw null;
                            }
                        }
                        return;
                }
            }
        });
        kotlin.jvm.internal.h.f(fVarRegisterForActivityResult9, "registerForActivityResult(...)");
        this.f6264m = fVarRegisterForActivityResult9;
    }

    public static void i(i iVar) throws IllegalAccessException, NoSuchFieldException {
        if (Build.VERSION.SDK_INT < 26) {
            b bVar = iVar.f6257d;
            if (bVar != null) {
                ((a) bVar).b();
                return;
            } else {
                kotlin.jvm.internal.h.n("task");
                throw null;
            }
        }
        if (iVar.requireActivity().getPackageManager().canRequestPackageInstalls()) {
            b bVar2 = iVar.f6257d;
            if (bVar2 != null) {
                ((a) bVar2).b();
                return;
            } else {
                kotlin.jvm.internal.h.n("task");
                throw null;
            }
        }
        l lVar = iVar.c;
        if (lVar == null) {
            kotlin.jvm.internal.h.n("pb");
            throw null;
        }
        I2.b bVar3 = lVar.f6282p;
        if (bVar3 != null) {
            b bVar4 = iVar.f6257d;
            if (bVar4 != null) {
                bVar3.c(((a) bVar4).c, kotlin.reflect.full.a.H("android.permission.REQUEST_INSTALL_PACKAGES"), false);
            } else {
                kotlin.jvm.internal.h.n("task");
                throw null;
            }
        }
    }

    public static void k(i iVar) throws IllegalAccessException, NoSuchFieldException {
        if (Build.VERSION.SDK_INT < 30) {
            b bVar = iVar.f6257d;
            if (bVar != null) {
                ((a) bVar).b();
                return;
            } else {
                kotlin.jvm.internal.h.n("task");
                throw null;
            }
        }
        if (Environment.isExternalStorageManager()) {
            b bVar2 = iVar.f6257d;
            if (bVar2 != null) {
                ((a) bVar2).b();
                return;
            } else {
                kotlin.jvm.internal.h.n("task");
                throw null;
            }
        }
        l lVar = iVar.c;
        if (lVar == null) {
            kotlin.jvm.internal.h.n("pb");
            throw null;
        }
        I2.b bVar3 = lVar.f6282p;
        if (bVar3 != null) {
            b bVar4 = iVar.f6257d;
            if (bVar4 != null) {
                bVar3.c(((a) bVar4).c, kotlin.reflect.full.a.H("android.permission.MANAGE_EXTERNAL_STORAGE"), false);
            } else {
                kotlin.jvm.internal.h.n("task");
                throw null;
            }
        }
    }

    public final boolean l() {
        if (this.c != null && this.f6257d != null && getContext() != null) {
            return true;
        }
        Log.w("PermissionX", "PermissionBuilder and ChainTask should not be null at this time, so we can do nothing in this case.");
        return false;
    }

    public final void m() throws IllegalAccessException, NoSuchFieldException {
        if (l()) {
            if (Settings.canDrawOverlays(requireContext())) {
                b bVar = this.f6257d;
                if (bVar != null) {
                    ((a) bVar).b();
                    return;
                } else {
                    kotlin.jvm.internal.h.n("task");
                    throw null;
                }
            }
            if (this.c == null) {
                kotlin.jvm.internal.h.n("pb");
                throw null;
            }
            l lVar = this.c;
            if (lVar == null) {
                kotlin.jvm.internal.h.n("pb");
                throw null;
            }
            I2.b bVar2 = lVar.f6282p;
            if (bVar2 != null) {
                if (lVar == null) {
                    kotlin.jvm.internal.h.n("pb");
                    throw null;
                }
                if (bVar2 == null) {
                    if (lVar == null) {
                        kotlin.jvm.internal.h.n("pb");
                        throw null;
                    }
                    kotlin.jvm.internal.h.d(null);
                    if (this.f6257d == null) {
                        kotlin.jvm.internal.h.n("task");
                        throw null;
                    }
                    kotlin.reflect.full.a.H("android.permission.SYSTEM_ALERT_WINDOW");
                    throw null;
                }
                if (lVar == null) {
                    kotlin.jvm.internal.h.n("pb");
                    throw null;
                }
                kotlin.jvm.internal.h.d(bVar2);
                b bVar3 = this.f6257d;
                if (bVar3 != null) {
                    bVar2.c(((a) bVar3).c, kotlin.reflect.full.a.H("android.permission.SYSTEM_ALERT_WINDOW"), false);
                } else {
                    kotlin.jvm.internal.h.n("task");
                    throw null;
                }
            }
        }
    }

    public final void n(p051dc.a aVar) {
        this.f6256b.post(new RunnableC0163c(aVar, 19));
    }

    public final void o(l lVar, o oVar) {
        this.c = lVar;
        this.f6257d = oVar;
        if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
            if (l()) {
                n(new d(this, 6));
                return;
            }
            return;
        }
        Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
        intent.setData(Uri.parse("package:" + requireActivity().getPackageName()));
        if (intent.resolveActivity(requireActivity().getPackageManager()) == null) {
            intent = new Intent(PermissionUtil.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
        }
        this.f6262i.a(intent);
    }

    @Override // androidx.fragment.app.H
    public final void onDestroy() {
        super.onDestroy();
        if (l() && this.c == null) {
            kotlin.jvm.internal.h.n("pb");
            throw null;
        }
    }
}
