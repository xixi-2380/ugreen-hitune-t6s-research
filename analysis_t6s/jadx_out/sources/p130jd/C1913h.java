package p130jd;

/* JADX INFO: renamed from: jd.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1913h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final InterfaceC1912g[] f33668d = new InterfaceC1912g[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1912g[] f33669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33670b;
    public boolean c;

    public C1913h() {
        this(10);
    }

    public static InterfaceC1912g[] b(InterfaceC1912g[] interfaceC1912gArr) {
        return interfaceC1912gArr.length < 1 ? f33668d : (InterfaceC1912g[]) interfaceC1912gArr.clone();
    }

    public final void a(InterfaceC1912g interfaceC1912g) {
        if (interfaceC1912g == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        InterfaceC1912g[] interfaceC1912gArr = this.f33669a;
        int length = interfaceC1912gArr.length;
        int i3 = this.f33670b + 1;
        if (this.c | (i3 > length)) {
            InterfaceC1912g[] interfaceC1912gArr2 = new InterfaceC1912g[Math.max(interfaceC1912gArr.length, (i3 >> 1) + i3)];
            System.arraycopy(this.f33669a, 0, interfaceC1912gArr2, 0, this.f33670b);
            this.f33669a = interfaceC1912gArr2;
            this.c = false;
        }
        this.f33669a[this.f33670b] = interfaceC1912g;
        this.f33670b = i3;
    }

    public final InterfaceC1912g c(int i3) {
        if (i3 < this.f33670b) {
            return this.f33669a[i3];
        }
        throw new ArrayIndexOutOfBoundsException(i3 + " >= " + this.f33670b);
    }

    public final InterfaceC1912g[] d() {
        int i3 = this.f33670b;
        if (i3 == 0) {
            return f33668d;
        }
        InterfaceC1912g[] interfaceC1912gArr = this.f33669a;
        if (interfaceC1912gArr.length == i3) {
            this.c = true;
            return interfaceC1912gArr;
        }
        InterfaceC1912g[] interfaceC1912gArr2 = new InterfaceC1912g[i3];
        System.arraycopy(interfaceC1912gArr, 0, interfaceC1912gArr2, 0, i3);
        return interfaceC1912gArr2;
    }

    public C1913h(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("'initialCapacity' must not be negative");
        }
        this.f33669a = i3 == 0 ? f33668d : new InterfaceC1912g[i3];
        this.f33670b = 0;
        this.c = false;
    }
}
