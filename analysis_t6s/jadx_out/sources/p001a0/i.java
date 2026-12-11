package p001a0;

import android.view.ViewGroup;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f6998b;
    public final k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f6999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f7000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f7001f;

    public i() {
        l lVar = new l();
        lVar.f7071a = 0;
        lVar.f7072b = 0;
        lVar.c = 1.0f;
        lVar.f7073d = Float.NaN;
        this.f6998b = lVar;
        k kVar = new k();
        kVar.f7063a = -1;
        kVar.f7064b = 0;
        kVar.c = -1;
        kVar.f7065d = Float.NaN;
        kVar.f7066e = Float.NaN;
        kVar.f7067f = Float.NaN;
        kVar.f7068g = -1;
        kVar.f7069h = null;
        kVar.f7070i = -1;
        this.c = kVar;
        j jVar = new j();
        jVar.f7028a = false;
        jVar.f7033d = -1;
        jVar.f7035e = -1;
        jVar.f7037f = -1.0f;
        jVar.f7039g = true;
        jVar.f7041h = -1;
        jVar.f7043i = -1;
        jVar.j = -1;
        jVar.k = -1;
        jVar.f7046l = -1;
        jVar.f7048m = -1;
        jVar.f7050n = -1;
        jVar.f7052o = -1;
        jVar.f7054p = -1;
        jVar.f7055q = -1;
        jVar.f7056r = -1;
        jVar.f7057s = -1;
        jVar.f7058t = -1;
        jVar.f7059u = -1;
        jVar.f7060v = -1;
        jVar.w = 0.5f;
        jVar.x = 0.5f;
        jVar.f7061y = null;
        jVar.f7062z = -1;
        jVar.f7003A = 0;
        jVar.f7004B = CropImageView.DEFAULT_ASPECT_RATIO;
        jVar.f7005C = -1;
        jVar.f7006D = -1;
        jVar.f7007E = -1;
        jVar.f7008F = 0;
        jVar.f7009G = 0;
        jVar.f7010H = 0;
        jVar.f7011I = 0;
        jVar.f7012J = 0;
        jVar.f7013K = 0;
        jVar.f7014L = 0;
        jVar.f7015M = Integer.MIN_VALUE;
        jVar.f7016N = Integer.MIN_VALUE;
        jVar.f7017O = Integer.MIN_VALUE;
        jVar.f7018P = Integer.MIN_VALUE;
        jVar.f7019Q = Integer.MIN_VALUE;
        jVar.f7020R = Integer.MIN_VALUE;
        jVar.f7021S = Integer.MIN_VALUE;
        jVar.f7022T = -1.0f;
        jVar.f7023U = -1.0f;
        jVar.V = 0;
        jVar.f7024W = 0;
        jVar.f7025X = 0;
        jVar.f7026Y = 0;
        jVar.f7027Z = 0;
        jVar.f7029a0 = 0;
        jVar.f7031b0 = 0;
        jVar.f7032c0 = 0;
        jVar.f7034d0 = 1.0f;
        jVar.f7036e0 = 1.0f;
        jVar.f7038f0 = -1;
        jVar.f7040g0 = 0;
        jVar.f7042h0 = -1;
        jVar.f7047l0 = false;
        jVar.f7049m0 = false;
        jVar.f7051n0 = true;
        jVar.f7053o0 = 0;
        this.f6999d = jVar;
        m mVar = new m();
        mVar.f7075a = CropImageView.DEFAULT_ASPECT_RATIO;
        mVar.f7076b = CropImageView.DEFAULT_ASPECT_RATIO;
        mVar.c = CropImageView.DEFAULT_ASPECT_RATIO;
        mVar.f7077d = 1.0f;
        mVar.f7078e = 1.0f;
        mVar.f7079f = Float.NaN;
        mVar.f7080g = Float.NaN;
        mVar.f7081h = -1;
        mVar.f7082i = CropImageView.DEFAULT_ASPECT_RATIO;
        mVar.j = CropImageView.DEFAULT_ASPECT_RATIO;
        mVar.k = CropImageView.DEFAULT_ASPECT_RATIO;
        mVar.f7083l = false;
        mVar.f7084m = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f7000e = mVar;
        this.f7001f = new HashMap();
    }

    public final void a(e eVar) {
        j jVar = this.f6999d;
        eVar.f6948e = jVar.f7041h;
        eVar.f6950f = jVar.f7043i;
        eVar.f6952g = jVar.j;
        eVar.f6954h = jVar.k;
        eVar.f6956i = jVar.f7046l;
        eVar.j = jVar.f7048m;
        eVar.k = jVar.f7050n;
        eVar.f6959l = jVar.f7052o;
        eVar.f6961m = jVar.f7054p;
        eVar.f6963n = jVar.f7055q;
        eVar.f6965o = jVar.f7056r;
        eVar.f6971s = jVar.f7057s;
        eVar.f6972t = jVar.f7058t;
        eVar.f6973u = jVar.f7059u;
        eVar.f6974v = jVar.f7060v;
        ((ViewGroup.MarginLayoutParams) eVar).leftMargin = jVar.f7008F;
        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = jVar.f7009G;
        ((ViewGroup.MarginLayoutParams) eVar).topMargin = jVar.f7010H;
        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = jVar.f7011I;
        eVar.f6916A = jVar.f7020R;
        eVar.f6917B = jVar.f7019Q;
        eVar.x = jVar.f7016N;
        eVar.f6976z = jVar.f7018P;
        eVar.f6920E = jVar.w;
        eVar.f6921F = jVar.x;
        eVar.f6967p = jVar.f7062z;
        eVar.f6969q = jVar.f7003A;
        eVar.f6970r = jVar.f7004B;
        eVar.f6922G = jVar.f7061y;
        eVar.f6935T = jVar.f7005C;
        eVar.f6936U = jVar.f7006D;
        eVar.f6924I = jVar.f7022T;
        eVar.f6923H = jVar.f7023U;
        eVar.f6926K = jVar.f7024W;
        eVar.f6925J = jVar.V;
        eVar.f6937W = jVar.f7047l0;
        eVar.f6938X = jVar.f7049m0;
        eVar.f6927L = jVar.f7025X;
        eVar.f6928M = jVar.f7026Y;
        eVar.f6931P = jVar.f7027Z;
        eVar.f6932Q = jVar.f7029a0;
        eVar.f6929N = jVar.f7031b0;
        eVar.f6930O = jVar.f7032c0;
        eVar.f6933R = jVar.f7034d0;
        eVar.f6934S = jVar.f7036e0;
        eVar.V = jVar.f7007E;
        eVar.c = jVar.f7037f;
        eVar.f6941a = jVar.f7033d;
        eVar.f6943b = jVar.f7035e;
        ((ViewGroup.MarginLayoutParams) eVar).width = jVar.f7030b;
        ((ViewGroup.MarginLayoutParams) eVar).height = jVar.c;
        String str = jVar.k0;
        if (str != null) {
            eVar.f6939Y = str;
        }
        eVar.f6940Z = jVar.f7053o0;
        eVar.setMarginStart(jVar.f7013K);
        eVar.setMarginEnd(jVar.f7012J);
        eVar.a();
    }

    public final Object clone() {
        i iVar = new i();
        j jVar = iVar.f6999d;
        jVar.getClass();
        j jVar2 = this.f6999d;
        jVar.f7028a = jVar2.f7028a;
        jVar.f7030b = jVar2.f7030b;
        jVar.c = jVar2.c;
        jVar.f7033d = jVar2.f7033d;
        jVar.f7035e = jVar2.f7035e;
        jVar.f7037f = jVar2.f7037f;
        jVar.f7039g = jVar2.f7039g;
        jVar.f7041h = jVar2.f7041h;
        jVar.f7043i = jVar2.f7043i;
        jVar.j = jVar2.j;
        jVar.k = jVar2.k;
        jVar.f7046l = jVar2.f7046l;
        jVar.f7048m = jVar2.f7048m;
        jVar.f7050n = jVar2.f7050n;
        jVar.f7052o = jVar2.f7052o;
        jVar.f7054p = jVar2.f7054p;
        jVar.f7055q = jVar2.f7055q;
        jVar.f7056r = jVar2.f7056r;
        jVar.f7057s = jVar2.f7057s;
        jVar.f7058t = jVar2.f7058t;
        jVar.f7059u = jVar2.f7059u;
        jVar.f7060v = jVar2.f7060v;
        jVar.w = jVar2.w;
        jVar.x = jVar2.x;
        jVar.f7061y = jVar2.f7061y;
        jVar.f7062z = jVar2.f7062z;
        jVar.f7003A = jVar2.f7003A;
        jVar.f7004B = jVar2.f7004B;
        jVar.f7005C = jVar2.f7005C;
        jVar.f7006D = jVar2.f7006D;
        jVar.f7007E = jVar2.f7007E;
        jVar.f7008F = jVar2.f7008F;
        jVar.f7009G = jVar2.f7009G;
        jVar.f7010H = jVar2.f7010H;
        jVar.f7011I = jVar2.f7011I;
        jVar.f7012J = jVar2.f7012J;
        jVar.f7013K = jVar2.f7013K;
        jVar.f7014L = jVar2.f7014L;
        jVar.f7015M = jVar2.f7015M;
        jVar.f7016N = jVar2.f7016N;
        jVar.f7017O = jVar2.f7017O;
        jVar.f7018P = jVar2.f7018P;
        jVar.f7019Q = jVar2.f7019Q;
        jVar.f7020R = jVar2.f7020R;
        jVar.f7021S = jVar2.f7021S;
        jVar.f7022T = jVar2.f7022T;
        jVar.f7023U = jVar2.f7023U;
        jVar.V = jVar2.V;
        jVar.f7024W = jVar2.f7024W;
        jVar.f7025X = jVar2.f7025X;
        jVar.f7026Y = jVar2.f7026Y;
        jVar.f7027Z = jVar2.f7027Z;
        jVar.f7029a0 = jVar2.f7029a0;
        jVar.f7031b0 = jVar2.f7031b0;
        jVar.f7032c0 = jVar2.f7032c0;
        jVar.f7034d0 = jVar2.f7034d0;
        jVar.f7036e0 = jVar2.f7036e0;
        jVar.f7038f0 = jVar2.f7038f0;
        jVar.f7040g0 = jVar2.f7040g0;
        jVar.f7042h0 = jVar2.f7042h0;
        jVar.k0 = jVar2.k0;
        int[] iArr = jVar2.f7044i0;
        if (iArr == null || jVar2.f7045j0 != null) {
            jVar.f7044i0 = null;
        } else {
            jVar.f7044i0 = Arrays.copyOf(iArr, iArr.length);
        }
        jVar.f7045j0 = jVar2.f7045j0;
        jVar.f7047l0 = jVar2.f7047l0;
        jVar.f7049m0 = jVar2.f7049m0;
        jVar.f7051n0 = jVar2.f7051n0;
        jVar.f7053o0 = jVar2.f7053o0;
        k kVar = iVar.c;
        kVar.getClass();
        k kVar2 = this.c;
        kVar2.getClass();
        kVar.f7063a = kVar2.f7063a;
        kVar.c = kVar2.c;
        kVar.f7066e = kVar2.f7066e;
        kVar.f7065d = kVar2.f7065d;
        l lVar = this.f6998b;
        int i3 = lVar.f7071a;
        l lVar2 = iVar.f6998b;
        lVar2.f7071a = i3;
        lVar2.c = lVar.c;
        lVar2.f7073d = lVar.f7073d;
        lVar2.f7072b = lVar.f7072b;
        m mVar = iVar.f7000e;
        mVar.getClass();
        m mVar2 = this.f7000e;
        mVar2.getClass();
        mVar.f7075a = mVar2.f7075a;
        mVar.f7076b = mVar2.f7076b;
        mVar.c = mVar2.c;
        mVar.f7077d = mVar2.f7077d;
        mVar.f7078e = mVar2.f7078e;
        mVar.f7079f = mVar2.f7079f;
        mVar.f7080g = mVar2.f7080g;
        mVar.f7081h = mVar2.f7081h;
        mVar.f7082i = mVar2.f7082i;
        mVar.j = mVar2.j;
        mVar.k = mVar2.k;
        mVar.f7083l = mVar2.f7083l;
        mVar.f7084m = mVar2.f7084m;
        iVar.f6997a = this.f6997a;
        return iVar;
    }
}
