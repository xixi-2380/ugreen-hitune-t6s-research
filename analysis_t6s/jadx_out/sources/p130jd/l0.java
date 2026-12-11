package p130jd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f33681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f33682b;

    static {
        b0 b0Var = new b0();
        b0Var.f33656d = -1;
        f33681a = b0Var;
        c0 c0Var = new c0(1);
        c0Var.f33660e = -1;
        f33682b = c0Var;
    }

    public static b0 a(C1913h c1913h) {
        if (c1913h.f33670b < 1) {
            return f33681a;
        }
        b0 b0Var = new b0(c1913h, 1);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
