package S1;

import R1.r;
import R1.s;
import R1.x;
import Y4.i;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.util.SparseIntArray;
import android.view.MenuItem;
import androidx.collection.D;
import com.google.zxing.oned.rss.expanded.decoders.m;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.h;
import p107i.y;
import p167n.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4634b;

    public c(Context context) {
        this.f4633a = context;
    }

    @Override // R1.s
    public r C(x xVar) {
        Context context = (Context) this.f4633a;
        Class cls = (Class) this.f4634b;
        return new f(context, xVar.a(File.class, cls), xVar.a(Uri.class, cls), cls);
    }

    public abstract void c();

    public void d() {
        B6.a aVar = (B6.a) this.f4633a;
        if (aVar != null) {
            try {
                ((y) this.f4634b).k.unregisterReceiver(aVar);
            } catch (IllegalArgumentException unused) {
            }
            this.f4633a = null;
        }
    }

    public abstract IntentFilter e();

    public abstract int[] f(int i3);

    public abstract int g();

    public MenuItem h(MenuItem menuItem) {
        if (!(menuItem instanceof p122j0.a)) {
            return menuItem;
        }
        p122j0.a aVar = (p122j0.a) menuItem;
        if (((D) this.f4634b) == null) {
            this.f4634b = new D(0);
        }
        MenuItem menuItem2 = (MenuItem) ((D) this.f4634b).get(aVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        q qVar = new q((Context) this.f4633a, aVar);
        ((D) this.f4634b).put(aVar, qVar);
        return qVar;
    }

    public int[] i(int i3, int i10) {
        if (i3 < 0 || i10 < 0 || i3 == i10) {
            return null;
        }
        int[] iArr = (int[]) this.f4634b;
        iArr[0] = i3;
        iArr[1] = i10;
        return iArr;
    }

    public int j(int i3, int i10) {
        int iL = l(i3);
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i3; i13++) {
            int iL2 = l(i13);
            i11 += iL2;
            if (i11 == i10) {
                i12++;
                i11 = 0;
            } else if (i11 > i10) {
                i12++;
                i11 = iL2;
            }
        }
        return i11 + iL > i10 ? i12 + 1 : i12;
    }

    public int k(int i3, int i10) {
        int iL = l(i3);
        if (iL == i10) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < i3; i12++) {
            int iL2 = l(i12);
            i11 += iL2;
            if (i11 == i10) {
                i11 = 0;
            } else if (i11 > i10) {
                i11 = iL2;
            }
        }
        if (iL + i11 <= i10) {
            return i11;
        }
        return 0;
    }

    public abstract int l(int i3);

    public String m() {
        String str = (String) this.f4633a;
        if (str != null) {
            return str;
        }
        h.n("text");
        throw null;
    }

    public void n() {
        ((SparseIntArray) this.f4633a).clear();
    }

    public abstract void o();

    public abstract void p();

    public abstract String q();

    public abstract int[] r(int i3);

    public abstract void s(Y4.c cVar);

    public abstract void t();

    public void u() {
        d();
        IntentFilter intentFilterE = e();
        if (intentFilterE.countActions() == 0) {
            return;
        }
        if (((B6.a) this.f4633a) == null) {
            this.f4633a = new B6.a(this, 17);
        }
        ((y) this.f4634b).k.registerReceiver((B6.a) this.f4633a, intentFilterE);
    }

    public abstract void v();

    public abstract void w();

    public c(int i3) {
        this.f4634b = new ArrayList();
        for (int i10 = 0; i10 < i3; i10++) {
            ((ArrayList) this.f4634b).add(new i());
        }
    }

    public c(p208q5.a aVar) {
        this.f4633a = aVar;
        this.f4634b = new m(aVar);
    }

    public c(int i3, boolean z10) {
        switch (i3) {
            case 3:
                this.f4633a = new SparseIntArray();
                this.f4634b = new SparseIntArray();
                break;
            default:
                this.f4634b = new int[2];
                break;
        }
    }

    public c(Context context, Class cls) {
        this.f4633a = context;
        this.f4634b = cls;
    }

    public c(y yVar) {
        this.f4634b = yVar;
    }
}
