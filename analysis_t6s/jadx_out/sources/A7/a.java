package A7;

import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader$Token;
import com.squareup.moshi.h;
import com.squareup.moshi.k;
import com.squareup.moshi.n;
import com.squareup.moshi.r;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f122b;
    public final Enum[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.parser.moshi.a f123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f124e;

    public a(Class cls, boolean z10) {
        this.f121a = cls;
        this.f124e = z10;
        try {
            Enum[] enumArr = (Enum[]) cls.getEnumConstants();
            this.c = enumArr;
            this.f122b = new String[enumArr.length];
            int i3 = 0;
            while (true) {
                Enum[] enumArr2 = this.c;
                if (i3 >= enumArr2.length) {
                    this.f123d = com.airbnb.lottie.parser.moshi.a.b(this.f122b);
                    return;
                }
                String strName = enumArr2[i3].name();
                h hVar = (h) cls.getField(strName).getAnnotation(h.class);
                if (hVar != null) {
                    strName = hVar.name();
                }
                this.f122b[i3] = strName;
                i3++;
            }
        } catch (NoSuchFieldException e10) {
            throw new AssertionError("Missing field in ".concat(cls.getName()), e10);
        }
    }

    @Override // com.squareup.moshi.k
    public final Object a(n nVar) {
        int iJ = nVar.J(this.f123d);
        if (iJ != -1) {
            return this.c[iJ];
        }
        String path = nVar.getPath();
        if (this.f124e) {
            if (nVar.B() == JsonReader$Token.STRING) {
                nVar.c0();
                return null;
            }
            throw new JsonDataException("Expected a string but was " + nVar.B() + " at path " + path);
        }
        throw new JsonDataException("Expected one of " + Arrays.asList(this.f122b) + " but was " + nVar.w() + " at path " + path);
    }

    @Override // com.squareup.moshi.k
    public final void f(r rVar, Object obj) {
        Enum r3 = (Enum) obj;
        if (r3 == null) {
            throw new NullPointerException("value was null! Wrap in .nullSafe() to write nullable values.");
        }
        rVar.v(this.f122b[r3.ordinal()]);
    }

    public final String toString() {
        return "EnumJsonAdapter(" + this.f121a.getName() + ")";
    }
}
