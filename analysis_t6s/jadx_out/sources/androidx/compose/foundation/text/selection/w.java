package androidx.compose.foundation.text.selection;

import androidx.compose.ui.layout.InterfaceC0759p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9479b;
    public final InterfaceC0759p c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0521n f9481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A f9482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f9483g = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f9484h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9485i = -1;
    public int j = -1;
    public int k = -1;

    public w(long j, long j2, InterfaceC0759p interfaceC0759p, boolean z10, C0521n c0521n, A a2) {
        this.f9478a = j;
        this.f9479b = j2;
        this.c = interfaceC0759p;
        this.f9480d = z10;
        this.f9481e = c0521n;
        this.f9482f = a2;
    }

    public final int a(int i3, Direction direction, Direction direction2) {
        if (i3 == -1) {
            int i10 = v.f9477a[AbstractC0508a.y(direction, direction2).ordinal()];
            if (i10 == 1) {
                return this.k - 1;
            }
            if (i10 == 2) {
                return this.k;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return i3;
    }
}
