package androidx.compose.runtime;

import com.caverock.androidsvg.C1061j;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f10663b;

    public P0(int i3) {
        this.f10662a = i3;
        switch (i3) {
            case 1:
                this.f10663b = null;
                break;
            default:
                this.f10663b = new ArrayList();
                break;
        }
    }

    public void a(C1061j c1061j) {
        if (this.f10663b == null) {
            this.f10663b = new ArrayList();
        }
        for (int i3 = 0; i3 < this.f10663b.size(); i3++) {
            if (((C1061j) this.f10663b.get(i3)).f19770a.f19773b > c1061j.f19770a.f19773b) {
                this.f10663b.add(i3, c1061j);
                return;
            }
        }
        this.f10663b.add(c1061j);
    }

    public void b(P0 p3) {
        if (p3.f10663b == null) {
            return;
        }
        if (this.f10663b == null) {
            this.f10663b = new ArrayList(p3.f10663b.size());
        }
        Iterator it = p3.f10663b.iterator();
        while (it.hasNext()) {
            a((C1061j) it.next());
        }
    }

    public String toString() {
        switch (this.f10662a) {
            case 1:
                if (this.f10663b == null) {
                    return "";
                }
                StringBuilder sb2 = new StringBuilder();
                Iterator it = this.f10663b.iterator();
                while (it.hasNext()) {
                    sb2.append(((C1061j) it.next()).toString());
                    sb2.append('\n');
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
