package Nd;

import Id.C0232d;
import Id.C0235g;
import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends DHParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f3848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f3849b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0235g f3850d;

    public a(int i3, int i10, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        super(bigInteger, bigInteger3, i10);
        this.f3848a = bigInteger2;
        this.f3849b = bigInteger4;
        this.c = i3;
    }

    public final C0232d a() {
        return new C0232d(getP(), getG(), this.f3848a, this.c, getL(), this.f3849b, this.f3850d);
    }

    public a(C0232d c0232d) {
        this(c0232d.f2799e, c0232d.f2800f, c0232d.f2797b, c0232d.c, c0232d.f2796a, c0232d.f2798d);
        this.f3850d = c0232d.f2801g;
    }
}
