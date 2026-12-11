package P0;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3975b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3979g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f3981i;

    public e(int i3, int i10) {
        this.f3974a = Color.red(i3);
        this.f3975b = Color.green(i3);
        this.c = Color.blue(i3);
        this.f3976d = i3;
        this.f3977e = i10;
    }

    public final void a() {
        if (this.f3978f) {
            return;
        }
        int i3 = this.f3976d;
        int iF = p093h0.b.f(-1, 4.5f, i3);
        int iF2 = p093h0.b.f(-1, 3.0f, i3);
        if (iF != -1 && iF2 != -1) {
            this.f3980h = p093h0.b.i(-1, iF);
            this.f3979g = p093h0.b.i(-1, iF2);
            this.f3978f = true;
            return;
        }
        int iF3 = p093h0.b.f(-16777216, 4.5f, i3);
        int iF4 = p093h0.b.f(-16777216, 3.0f, i3);
        if (iF3 == -1 || iF4 == -1) {
            this.f3980h = iF != -1 ? p093h0.b.i(-1, iF) : p093h0.b.i(-16777216, iF3);
            this.f3979g = iF2 != -1 ? p093h0.b.i(-1, iF2) : p093h0.b.i(-16777216, iF4);
            this.f3978f = true;
        } else {
            this.f3980h = p093h0.b.i(-16777216, iF3);
            this.f3979g = p093h0.b.i(-16777216, iF4);
            this.f3978f = true;
        }
    }

    public final float[] b() {
        if (this.f3981i == null) {
            this.f3981i = new float[3];
        }
        p093h0.b.a(this.f3974a, this.f3975b, this.c, this.f3981i);
        return this.f3981i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f3977e == eVar.f3977e && this.f3976d == eVar.f3976d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f3976d * 31) + this.f3977e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(e.class.getSimpleName());
        sb2.append(" [RGB: #");
        sb2.append(Integer.toHexString(this.f3976d));
        sb2.append("] [HSL: ");
        sb2.append(Arrays.toString(b()));
        sb2.append("] [Population: ");
        sb2.append(this.f3977e);
        sb2.append("] [Title Text: #");
        a();
        sb2.append(Integer.toHexString(this.f3979g));
        sb2.append("] [Body Text: #");
        a();
        sb2.append(Integer.toHexString(this.f3980h));
        sb2.append(']');
        return sb2.toString();
    }
}
