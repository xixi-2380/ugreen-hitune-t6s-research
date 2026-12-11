package Bd;

import com.quick.qt.analytics.pro.az;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import org.bouncycastle.asn1.x500.X500Name;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.AbstractC1928x;
import p130jd.C1913h;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.InterfaceC1929y;
import p130jd.b0;
import p130jd.c0;
import p130jd.f0;

/* JADX INFO: loaded from: classes5.dex */
public class i extends AbstractC1919n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Hashtable f502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Boolean f503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Boolean f504i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vector f505a = new Vector();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Vector f506b = new Vector();
    public final Vector c = new Vector();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC1927w f507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f509f;

    static {
        C1922q c1922q = new C1922q("2.5.4.6");
        C1922q c1922q2 = new C1922q("2.5.4.10");
        C1922q c1922q3 = new C1922q("2.5.4.11");
        C1922q c1922q4 = new C1922q("2.5.4.12");
        C1922q c1922q5 = new C1922q("2.5.4.3");
        C1922q c1922q6 = new C1922q("2.5.4.5");
        C1922q c1922q7 = new C1922q("2.5.4.9");
        C1922q c1922q8 = new C1922q("2.5.4.7");
        C1922q c1922q9 = new C1922q("2.5.4.8");
        C1922q c1922q10 = new C1922q("2.5.4.4");
        C1922q c1922q11 = new C1922q("2.5.4.42");
        C1922q c1922q12 = new C1922q("2.5.4.43");
        C1922q c1922q13 = new C1922q("2.5.4.44");
        C1922q c1922q14 = new C1922q("2.5.4.45");
        C1922q c1922q15 = new C1922q("2.5.4.15");
        C1922q c1922q16 = new C1922q("2.5.4.17");
        C1922q c1922q17 = new C1922q("2.5.4.46");
        C1922q c1922q18 = new C1922q("2.5.4.65");
        C1922q c1922q19 = new C1922q("1.3.6.1.5.5.7.9.1");
        C1922q c1922q20 = new C1922q("1.3.6.1.5.5.7.9.2");
        C1922q c1922q21 = new C1922q("1.3.6.1.5.5.7.9.3");
        C1922q c1922q22 = new C1922q("1.3.6.1.5.5.7.9.4");
        C1922q c1922q23 = new C1922q("1.3.6.1.5.5.7.9.5");
        C1922q c1922q24 = new C1922q("1.3.36.8.3.14");
        C1922q c1922q25 = new C1922q("2.5.4.16");
        new C1922q("2.5.4.54");
        C1922q c1922q26 = j.f510a;
        C1922q c1922q27 = j.f511b;
        C1922q c1922q28 = ud.b.f37862B1;
        C1922q c1922q29 = ud.b.f37863D1;
        C1922q c1922q30 = ud.b.f37864E1;
        C1922q c1922q31 = new C1922q("0.9.2342.19200300.100.1.25");
        C1922q c1922q32 = new C1922q("0.9.2342.19200300.100.1.1");
        Hashtable hashtable = new Hashtable();
        f502g = hashtable;
        Hashtable hashtable2 = new Hashtable();
        Hashtable hashtable3 = new Hashtable();
        Hashtable hashtable4 = new Hashtable();
        f503h = new Boolean(true);
        f504i = new Boolean(false);
        hashtable.put(c1922q, "C");
        hashtable.put(c1922q2, "O");
        hashtable.put(c1922q4, "T");
        hashtable.put(c1922q3, "OU");
        hashtable.put(c1922q5, "CN");
        hashtable.put(c1922q8, "L");
        hashtable.put(c1922q9, "ST");
        hashtable.put(c1922q6, "SERIALNUMBER");
        hashtable.put(c1922q28, "E");
        hashtable.put(c1922q31, "DC");
        hashtable.put(c1922q32, "UID");
        hashtable.put(c1922q7, "STREET");
        hashtable.put(c1922q10, "SURNAME");
        hashtable.put(c1922q11, "GIVENNAME");
        hashtable.put(c1922q12, "INITIALS");
        hashtable.put(c1922q13, "GENERATION");
        hashtable.put(c1922q30, "unstructuredAddress");
        hashtable.put(c1922q29, "unstructuredName");
        hashtable.put(c1922q14, "UniqueIdentifier");
        hashtable.put(c1922q17, "DN");
        hashtable.put(c1922q18, "Pseudonym");
        hashtable.put(c1922q25, "PostalAddress");
        hashtable.put(c1922q24, "NameAtBirth");
        hashtable.put(c1922q22, "CountryOfCitizenship");
        hashtable.put(c1922q23, "CountryOfResidence");
        hashtable.put(c1922q21, "Gender");
        hashtable.put(c1922q20, "PlaceOfBirth");
        hashtable.put(c1922q19, "DateOfBirth");
        hashtable.put(c1922q16, "PostalCode");
        hashtable.put(c1922q15, "BusinessCategory");
        hashtable.put(c1922q26, "TelephoneNumber");
        hashtable.put(c1922q27, "Name");
        hashtable2.put(c1922q, "C");
        hashtable2.put(c1922q2, "O");
        hashtable2.put(c1922q3, "OU");
        hashtable2.put(c1922q5, "CN");
        hashtable2.put(c1922q8, "L");
        hashtable2.put(c1922q9, "ST");
        hashtable2.put(c1922q7, "STREET");
        hashtable2.put(c1922q31, "DC");
        hashtable2.put(c1922q32, "UID");
        hashtable3.put(c1922q, "C");
        hashtable3.put(c1922q2, "O");
        hashtable3.put(c1922q3, "OU");
        hashtable3.put(c1922q5, "CN");
        hashtable3.put(c1922q8, "L");
        hashtable3.put(c1922q9, "ST");
        hashtable3.put(c1922q7, "STREET");
        hashtable4.put(az.aF, c1922q);
        hashtable4.put("o", c1922q2);
        hashtable4.put(az.aH, c1922q4);
        hashtable4.put("ou", c1922q3);
        hashtable4.put("cn", c1922q5);
        hashtable4.put("l", c1922q8);
        hashtable4.put("st", c1922q9);
        hashtable4.put("sn", c1922q6);
        hashtable4.put("serialnumber", c1922q6);
        hashtable4.put("street", c1922q7);
        hashtable4.put("emailaddress", c1922q28);
        hashtable4.put("dc", c1922q31);
        hashtable4.put("e", c1922q28);
        hashtable4.put("uid", c1922q32);
        hashtable4.put("surname", c1922q10);
        hashtable4.put("givenname", c1922q11);
        hashtable4.put("initials", c1922q12);
        hashtable4.put("generation", c1922q13);
        hashtable4.put("unstructuredaddress", c1922q30);
        hashtable4.put("unstructuredname", c1922q29);
        hashtable4.put("uniqueidentifier", c1922q14);
        hashtable4.put("dn", c1922q17);
        hashtable4.put("pseudonym", c1922q18);
        hashtable4.put("postaladdress", c1922q25);
        hashtable4.put("nameofbirth", c1922q24);
        hashtable4.put("countryofcitizenship", c1922q22);
        hashtable4.put("countryofresidence", c1922q23);
        hashtable4.put("gender", c1922q21);
        hashtable4.put("placeofbirth", c1922q20);
        hashtable4.put("dateofbirth", c1922q19);
        hashtable4.put("postalcode", c1922q16);
        hashtable4.put("businesscategory", c1922q15);
        hashtable4.put("telephonenumber", c1922q26);
        hashtable4.put("name", c1922q27);
    }

    public i(AbstractC1927w abstractC1927w) {
        Vector vector;
        this.f507d = abstractC1927w;
        Enumeration enumerationW = abstractC1927w.w();
        while (enumerationW.hasMoreElements()) {
            AbstractC1928x abstractC1928xT = AbstractC1928x.t(((InterfaceC1912g) enumerationW.nextElement()).e());
            int i3 = 0;
            while (true) {
                InterfaceC1912g[] interfaceC1912gArr = abstractC1928xT.f33710a;
                if (i3 < interfaceC1912gArr.length) {
                    AbstractC1927w abstractC1927wU = AbstractC1927w.u(interfaceC1912gArr[i3].e());
                    if (abstractC1927wU.size() != 2) {
                        throw new IllegalArgumentException("badly sized pair");
                    }
                    this.f505a.addElement(C1922q.v(abstractC1927wU.v(0)));
                    InterfaceC1912g interfaceC1912gV = abstractC1927wU.v(1);
                    if (!(interfaceC1912gV instanceof InterfaceC1929y) || (interfaceC1912gV instanceof f0)) {
                        try {
                            Vector vector2 = this.f506b;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                            byte[] bArrG = interfaceC1912gV.e().g();
                            z zVar = se.b.f37708a;
                            byte[] bArrD = se.b.d(bArrG, 0, bArrG.length);
                            int length = bArrD.length;
                            char[] cArr = new char[length];
                            for (int i10 = 0; i10 != length; i10++) {
                                cArr[i10] = (char) (bArrD[i10] & 255);
                            }
                            sb2.append(new String(cArr));
                            vector2.addElement(sb2.toString());
                        } catch (IOException unused) {
                            throw new IllegalArgumentException("cannot encode value");
                        }
                    } else {
                        String string = ((InterfaceC1929y) interfaceC1912gV).getString();
                        if (string.length() <= 0 || string.charAt(0) != '#') {
                            vector = this.f506b;
                        } else {
                            vector = this.f506b;
                            string = "\\".concat(string);
                        }
                        vector.addElement(string);
                    }
                    this.c.addElement(i3 != 0 ? f503h : f504i);
                    i3++;
                }
            }
        }
    }

    public static void h(StringBuffer stringBuffer, Hashtable hashtable, C1922q c1922q, String str) {
        String str2 = (String) hashtable.get(c1922q);
        if (str2 != null) {
            stringBuffer.append(str2);
        } else {
            stringBuffer.append(c1922q.f33691a);
        }
        stringBuffer.append('=');
        int length = stringBuffer.length();
        stringBuffer.append(str);
        int length2 = stringBuffer.length();
        if (str.length() >= 2 && str.charAt(0) == '\\' && str.charAt(1) == '#') {
            length += 2;
        }
        while (length < length2 && stringBuffer.charAt(length) == ' ') {
            stringBuffer.insert(length, "\\");
            length += 2;
            length2++;
        }
        while (true) {
            length2--;
            if (length2 <= length || stringBuffer.charAt(length2) != ' ') {
                break;
            } else {
                stringBuffer.insert(length2, '\\');
            }
        }
        while (length <= length2) {
            char cCharAt = stringBuffer.charAt(length);
            if (cCharAt != '\"' && cCharAt != '\\' && cCharAt != '+' && cCharAt != ',') {
                switch (cCharAt) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        break;
                    default:
                        length++;
                        break;
                }
            }
            stringBuffer.insert(length, "\\");
            length += 2;
            length2++;
        }
    }

    public static String i(String str) {
        String strC = org.bouncycastle.util.h.c(str.trim());
        if (strC.length() > 0 && strC.charAt(0) == '#') {
            try {
                InterfaceC1912g interfaceC1912gP = AbstractC1924t.p(se.b.b(strC.length() - 1, strC));
                if (interfaceC1912gP instanceof InterfaceC1929y) {
                    return org.bouncycastle.util.h.c(((InterfaceC1929y) interfaceC1912gP).getString().trim());
                }
            } catch (IOException e10) {
                throw new IllegalStateException("unknown encoding in name: " + e10);
            }
        }
        return strC;
    }

    public static String j(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str.length() != 0) {
            char cCharAt = str.charAt(0);
            stringBuffer.append(cCharAt);
            int i3 = 1;
            while (i3 < str.length()) {
                char cCharAt2 = str.charAt(i3);
                if (cCharAt != ' ' || cCharAt2 != ' ') {
                    stringBuffer.append(cCharAt2);
                }
                i3++;
                cCharAt = cCharAt2;
            }
        }
        return stringBuffer.toString();
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        if (this.f507d == null) {
            C1913h c1913h = new C1913h();
            C1913h c1913h2 = new C1913h();
            Vector vector = this.f505a;
            boolean z10 = true;
            if (vector.size() != 0) {
                InterfaceC1912g[] interfaceC1912gArr = new InterfaceC1912g[2];
                C1922q c1922q = (C1922q) vector.elementAt(0);
                if (c1922q == null) {
                    throw new NullPointerException("'element' cannot be null");
                }
                int i3 = 0 + 1;
                if ((i3 > interfaceC1912gArr.length) | false) {
                    InterfaceC1912g[] interfaceC1912gArr2 = new InterfaceC1912g[Math.max(interfaceC1912gArr.length, i3 + (i3 >> 1))];
                    System.arraycopy(interfaceC1912gArr, 0, interfaceC1912gArr2, 0, 0);
                    interfaceC1912gArr = interfaceC1912gArr2;
                }
                interfaceC1912gArr[0] = c1922q;
                throw null;
            }
            int i10 = 0;
            c0 c0Var = new c0(c1913h2, z10, i10);
            c0Var.f33660e = -1;
            c1913h.a(c0Var);
            b0 b0Var = new b0(c1913h, i10);
            b0Var.f33656d = -1;
            this.f507d = b0Var;
        }
        return this.f507d;
    }

    @Override // p130jd.AbstractC1919n
    public final boolean equals(Object obj) {
        i iVar;
        i iVar2;
        int i3;
        int i10;
        int i11;
        if (obj != this) {
            if ((obj instanceof i) || (obj instanceof AbstractC1927w)) {
                if (!e().o(((InterfaceC1912g) obj).e())) {
                    try {
                        if (obj instanceof i) {
                            iVar = (i) obj;
                        } else {
                            if (obj instanceof X500Name) {
                                iVar2 = new i(AbstractC1927w.u(((X500Name) obj).f36532e));
                            } else if (obj != null) {
                                iVar2 = new i(AbstractC1927w.u(obj));
                            } else {
                                iVar = null;
                            }
                            iVar = iVar2;
                        }
                        Vector vector = this.f505a;
                        int size = vector.size();
                        Vector vector2 = iVar.f505a;
                        if (size == vector2.size()) {
                            boolean[] zArr = new boolean[size];
                            if (vector.elementAt(0).equals(vector2.elementAt(0))) {
                                i11 = 1;
                                i3 = 0;
                                i10 = size;
                            } else {
                                i3 = size - 1;
                                i10 = -1;
                                i11 = -1;
                            }
                            while (i3 != i10) {
                                C1922q c1922q = (C1922q) vector.elementAt(i3);
                                String str = (String) this.f506b.elementAt(i3);
                                for (int i12 = 0; i12 < size; i12++) {
                                    if (!zArr[i12] && c1922q.o((C1922q) vector2.elementAt(i12))) {
                                        String str2 = (String) iVar.f506b.elementAt(i12);
                                        String strI = i(str);
                                        String strI2 = i(str2);
                                        if (strI.equals(strI2) || j(strI).equals(j(strI2))) {
                                            zArr[i12] = true;
                                            i3 += i11;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p130jd.AbstractC1919n
    public final int hashCode() {
        if (this.f508e) {
            return this.f509f;
        }
        this.f508e = true;
        int i3 = 0;
        while (true) {
            Vector vector = this.f505a;
            if (i3 == vector.size()) {
                return this.f509f;
            }
            String strJ = j(i((String) this.f506b.elementAt(i3)));
            int iHashCode = vector.elementAt(i3).hashCode() ^ this.f509f;
            this.f509f = iHashCode;
            this.f509f = iHashCode ^ strJ.hashCode();
            i3++;
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        StringBuffer stringBuffer2 = null;
        int i3 = 0;
        while (true) {
            Vector vector2 = this.f505a;
            if (i3 >= vector2.size()) {
                break;
            }
            boolean zBooleanValue = ((Boolean) this.c.elementAt(i3)).booleanValue();
            Hashtable hashtable = f502g;
            Vector vector3 = this.f506b;
            if (zBooleanValue) {
                stringBuffer2.append('+');
                h(stringBuffer2, hashtable, (C1922q) vector2.elementAt(i3), (String) vector3.elementAt(i3));
            } else {
                stringBuffer2 = new StringBuffer();
                h(stringBuffer2, hashtable, (C1922q) vector2.elementAt(i3), (String) vector3.elementAt(i3));
                vector.addElement(stringBuffer2);
            }
            i3++;
        }
        boolean z10 = true;
        for (int i10 = 0; i10 < vector.size(); i10++) {
            if (z10) {
                z10 = false;
            } else {
                stringBuffer.append(StringUtil.COMMA);
            }
            stringBuffer.append(vector.elementAt(i10).toString());
        }
        return stringBuffer.toString();
    }
}
