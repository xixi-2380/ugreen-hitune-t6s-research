package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.Y;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayList;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11289b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f11292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f11294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f11295i;
    public final c j;
    public boolean k;

    public d(String str, boolean z10) {
        long j = C0737u.f11263f;
        this.f11288a = str;
        this.f11289b = 24.0f;
        this.c = 24.0f;
        this.f11290d = 24.0f;
        this.f11291e = 24.0f;
        this.f11292f = j;
        this.f11293g = 5;
        this.f11294h = z10;
        ArrayList arrayList = new ArrayList();
        this.f11295i = arrayList;
        EmptyList emptyList = v.f11349a;
        ArrayList arrayList2 = new ArrayList();
        c cVar = new c();
        cVar.f11286a = emptyList;
        cVar.f11287b = arrayList2;
        this.j = cVar;
        arrayList.add(cVar);
    }

    public static void a(d dVar, ArrayList arrayList, Y y6) {
        if (dVar.k) {
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((c) AbstractC1141j.k(1, dVar.f11295i)).f11287b.add(new y(arrayList, y6));
    }

    public final e b() {
        if (this.k) {
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (true) {
            ArrayList arrayList = this.f11295i;
            if (arrayList.size() <= 1) {
                c cVar = this.j;
                cVar.getClass();
                e eVar = new e(this.f11288a, this.f11289b, this.c, this.f11290d, this.f11291e, new u(cVar.f11287b, cVar.f11286a), this.f11292f, this.f11293g, this.f11294h);
                this.k = true;
                return eVar;
            }
            if (this.k) {
                throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            c cVar2 = (c) arrayList.remove(arrayList.size() - 1);
            ArrayList arrayList2 = ((c) AbstractC1141j.k(1, arrayList)).f11287b;
            cVar2.getClass();
            arrayList2.add(new u(cVar2.f11287b, cVar2.f11286a));
        }
    }
}
