package androidx.compose.foundation.text2.input;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g, a, l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f9541b = new b(0);
    public static final b c = new b(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b f9542d = new b(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f9543e = new k();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f9544f = new b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9545a;

    public /* synthetic */ b(int i3) {
        this.f9545a = i3;
    }

    @Override // androidx.compose.foundation.text2.input.g
    public long a() {
        throw new IndexOutOfBoundsException();
    }

    @Override // androidx.compose.foundation.text2.input.a
    public int b(int i3, int i10) {
        if (i10 == 10) {
            return 32;
        }
        if (i10 == 13) {
            return 65279;
        }
        return i10;
    }

    @Override // androidx.compose.foundation.text2.input.g
    public int g() {
        return 0;
    }

    @Override // androidx.compose.foundation.text2.input.g
    public long h() {
        throw new IndexOutOfBoundsException();
    }

    public String toString() {
        switch (this.f9545a) {
            case 1:
                return "SingleLineCodepointTransformation";
            default:
                return super.toString();
        }
    }
}
