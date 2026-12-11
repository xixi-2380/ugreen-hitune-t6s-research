package androidx.room;

import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ac.c f13617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f13618b;
    public final String[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f13619d;

    public o(Ac.c observer, int[] iArr, String[] strArr) {
        kotlin.jvm.internal.h.g(observer, "observer");
        this.f13617a = observer;
        this.f13618b = iArr;
        this.c = strArr;
        this.f13619d = strArr.length == 0 ? EmptySet.INSTANCE : ve.a.S(strArr[0]);
        if (iArr.length != strArr.length) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final void a(Set invalidatedTablesIds) {
        Set setBuild;
        kotlin.jvm.internal.h.g(invalidatedTablesIds, "invalidatedTablesIds");
        int[] iArr = this.f13618b;
        int length = iArr.length;
        if (length != 0) {
            int i3 = 0;
            if (length != 1) {
                SetBuilder setBuilder = new SetBuilder();
                int length2 = iArr.length;
                int i10 = 0;
                while (i3 < length2) {
                    int i11 = i10 + 1;
                    if (invalidatedTablesIds.contains(Integer.valueOf(iArr[i3]))) {
                        setBuilder.add(this.c[i10]);
                    }
                    i3++;
                    i10 = i11;
                }
                setBuild = setBuilder.build();
            } else {
                setBuild = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.f13619d : EmptySet.INSTANCE;
            }
        } else {
            setBuild = EmptySet.INSTANCE;
        }
        if (setBuild.isEmpty()) {
            return;
        }
        this.f13617a.w1(setBuild);
    }
}
