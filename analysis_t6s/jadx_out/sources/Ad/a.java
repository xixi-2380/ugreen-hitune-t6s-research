package Ad;

import Bd.j;
import androidx.compose.foundation.text.o;
import com.facebook.react.uimanager.ViewProps;
import com.quick.qt.analytics.pro.az;
import io.netty.util.internal.StringUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Hashtable;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.util.h;
import p130jd.C1915j;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.V;
import p130jd.a0;
import p130jd.e0;
import p167n.B;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends p000a.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1922q f171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1922q f172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1922q f173i;
    public static final C1922q j;
    public static final C1922q k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C1922q f174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C1922q f175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Hashtable f176n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Hashtable f177o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f178p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Hashtable f180f = p000a.a.x(f176n);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Hashtable f179e = p000a.a.x(f177o);

    static {
        C1922q c1922qG = B.g("2.5.4.6");
        f171g = c1922qG;
        C1922q c1922qG2 = B.g("2.5.4.10");
        C1922q c1922qG3 = B.g("2.5.4.11");
        C1922q c1922qG4 = B.g("2.5.4.12");
        C1922q c1922qG5 = B.g("2.5.4.3");
        f172h = B.g("2.5.4.5");
        C1922q c1922qG6 = B.g("2.5.4.9");
        C1922q c1922qG7 = B.g("2.5.4.5");
        C1922q c1922qG8 = B.g("2.5.4.7");
        C1922q c1922qG9 = B.g("2.5.4.8");
        C1922q c1922qG10 = B.g("2.5.4.4");
        C1922q c1922qG11 = B.g("2.5.4.42");
        C1922q c1922qG12 = B.g("2.5.4.43");
        C1922q c1922qG13 = B.g("2.5.4.44");
        C1922q c1922qG14 = B.g("2.5.4.45");
        C1922q c1922qG15 = B.g("2.5.4.13");
        C1922q c1922qG16 = B.g("2.5.4.15");
        C1922q c1922qG17 = B.g("2.5.4.17");
        C1922q c1922qG18 = B.g("2.5.4.46");
        f173i = c1922qG18;
        C1922q c1922qG19 = B.g("2.5.4.65");
        C1922q c1922qG20 = B.g("2.5.4.72");
        C1922q c1922qG21 = B.g("1.3.6.1.5.5.7.9.1");
        j = c1922qG21;
        C1922q c1922qG22 = B.g("1.3.6.1.5.5.7.9.2");
        C1922q c1922qG23 = B.g("1.3.6.1.5.5.7.9.3");
        C1922q c1922qG24 = B.g("1.3.6.1.5.5.7.9.4");
        C1922q c1922qG25 = B.g("1.3.6.1.5.5.7.9.5");
        C1922q c1922qG26 = B.g("1.3.36.8.3.14");
        C1922q c1922qG27 = B.g("2.5.4.16");
        new C1922q("2.5.4.54").w();
        C1922q c1922q = j.f510a;
        k = c1922q;
        C1922q c1922q2 = j.f511b;
        C1922q c1922q3 = j.c;
        C1922q c1922q4 = ud.b.f37862B1;
        f174l = c1922q4;
        C1922q c1922q5 = ud.b.f37863D1;
        C1922q c1922q6 = ud.b.f37864E1;
        C1922q c1922q7 = new C1922q("0.9.2342.19200300.100.1.25");
        f175m = c1922q7;
        C1922q c1922q8 = new C1922q("0.9.2342.19200300.100.1.1");
        Hashtable hashtable = new Hashtable();
        f176n = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f177o = hashtable2;
        hashtable.put(c1922qG, "C");
        hashtable.put(c1922qG2, "O");
        hashtable.put(c1922qG4, "T");
        hashtable.put(c1922qG3, "OU");
        hashtable.put(c1922qG5, "CN");
        hashtable.put(c1922qG8, "L");
        hashtable.put(c1922qG9, "ST");
        hashtable.put(c1922qG7, "SERIALNUMBER");
        hashtable.put(c1922q4, "E");
        hashtable.put(c1922q7, "DC");
        hashtable.put(c1922q8, "UID");
        hashtable.put(c1922qG6, "STREET");
        hashtable.put(c1922qG10, "SURNAME");
        hashtable.put(c1922qG11, "GIVENNAME");
        hashtable.put(c1922qG12, "INITIALS");
        hashtable.put(c1922qG13, "GENERATION");
        hashtable.put(c1922qG15, "DESCRIPTION");
        hashtable.put(c1922qG20, "ROLE");
        hashtable.put(c1922q6, "unstructuredAddress");
        hashtable.put(c1922q5, "unstructuredName");
        hashtable.put(c1922qG14, "UniqueIdentifier");
        hashtable.put(c1922qG18, "DN");
        hashtable.put(c1922qG19, "Pseudonym");
        hashtable.put(c1922qG27, "PostalAddress");
        hashtable.put(c1922qG26, "NameAtBirth");
        hashtable.put(c1922qG24, "CountryOfCitizenship");
        hashtable.put(c1922qG25, "CountryOfResidence");
        hashtable.put(c1922qG23, "Gender");
        hashtable.put(c1922qG22, "PlaceOfBirth");
        hashtable.put(c1922qG21, "DateOfBirth");
        hashtable.put(c1922qG17, "PostalCode");
        hashtable.put(c1922qG16, "BusinessCategory");
        hashtable.put(c1922q, "TelephoneNumber");
        hashtable.put(c1922q2, "Name");
        hashtable.put(c1922q3, "organizationIdentifier");
        hashtable2.put(az.aF, c1922qG);
        hashtable2.put("o", c1922qG2);
        hashtable2.put(az.aH, c1922qG4);
        hashtable2.put("ou", c1922qG3);
        hashtable2.put("cn", c1922qG5);
        hashtable2.put("l", c1922qG8);
        hashtable2.put("st", c1922qG9);
        hashtable2.put("sn", c1922qG10);
        hashtable2.put("serialnumber", c1922qG7);
        hashtable2.put("street", c1922qG6);
        hashtable2.put("emailaddress", c1922q4);
        hashtable2.put("dc", c1922q7);
        hashtable2.put("e", c1922q4);
        hashtable2.put("uid", c1922q8);
        hashtable2.put("surname", c1922qG10);
        hashtable2.put("givenname", c1922qG11);
        hashtable2.put("initials", c1922qG12);
        hashtable2.put("generation", c1922qG13);
        hashtable2.put("description", c1922qG15);
        hashtable2.put(ViewProps.ROLE, c1922qG20);
        hashtable2.put("unstructuredaddress", c1922q6);
        hashtable2.put("unstructuredname", c1922q5);
        hashtable2.put("uniqueidentifier", c1922qG14);
        hashtable2.put("dn", c1922qG18);
        hashtable2.put("pseudonym", c1922qG19);
        hashtable2.put("postaladdress", c1922qG27);
        hashtable2.put("nameatbirth", c1922qG26);
        hashtable2.put("countryofcitizenship", c1922qG24);
        hashtable2.put("countryofresidence", c1922qG25);
        hashtable2.put("gender", c1922qG23);
        hashtable2.put("placeofbirth", c1922qG22);
        hashtable2.put("dateofbirth", c1922qG21);
        hashtable2.put("postalcode", c1922qG17);
        hashtable2.put("businesscategory", c1922qG16);
        hashtable2.put("telephonenumber", c1922q);
        hashtable2.put("name", c1922q2);
        hashtable2.put("organizationidentifier", c1922q3);
        f178p = new a();
    }

    @Override // p000a.a
    public final InterfaceC1912g A(String str, C1922q c1922q) {
        if (c1922q.o(f174l) || c1922q.o(f175m)) {
            return new V(str);
        }
        if (c1922q.o(j)) {
            return new C1915j(str);
        }
        if (c1922q.o(f171g) || c1922q.o(f172h) || c1922q.o(f173i) || c1922q.o(k)) {
            return new a0(str);
        }
        String str2 = h.f36694a;
        char[] charArray = str.toCharArray();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            h.d(charArray, byteArrayOutputStream);
            return new e0(byteArrayOutputStream.toByteArray());
        } catch (IOException unused) {
            throw new IllegalStateException("cannot encode string to byte array!");
        }
    }

    @Override // p000a.a
    public final String C0(X500Name x500Name) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = true;
        for (p308zd.b bVar : x500Name.i()) {
            if (z10) {
                z10 = false;
            } else {
                stringBuffer.append(StringUtil.COMMA);
            }
            p000a.b.j(stringBuffer, bVar, this.f180f);
        }
        return stringBuffer.toString();
    }

    public final C1922q F0(String str) {
        if (h.e(str).startsWith("OID.")) {
            return new C1922q(str.substring(4));
        }
        if (str.charAt(0) >= '0' && str.charAt(0) <= '9') {
            return new C1922q(str);
        }
        C1922q c1922q = (C1922q) this.f179e.get(h.c(str));
        if (c1922q != null) {
            return c1922q;
        }
        throw new IllegalArgumentException(o.C("Unknown object id - ", str, " - passed to distinguished name"));
    }
}
