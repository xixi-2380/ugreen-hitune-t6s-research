package Ad;

import com.quick.qt.analytics.pro.az;
import io.netty.util.internal.StringUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Hashtable;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.util.h;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.V;
import p130jd.a0;
import p130jd.e0;
import p167n.B;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends p000a.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1922q f181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1922q f182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1922q f183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1922q f184i;
    public static final C1922q j;
    public static final Hashtable k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Hashtable f185l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f186m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Hashtable f187e = p000a.a.x(k);

    static {
        C1922q c1922qG = B.g("2.5.4.15");
        C1922q c1922qG2 = B.g("2.5.4.6");
        f181f = c1922qG2;
        C1922q c1922qG3 = B.g("2.5.4.3");
        C1922q c1922qG4 = B.g("0.9.2342.19200300.100.1.25");
        f182g = c1922qG4;
        C1922q c1922qG5 = B.g("2.5.4.13");
        C1922q c1922qG6 = B.g("2.5.4.27");
        C1922q c1922qG7 = B.g("2.5.4.49");
        C1922q c1922qG8 = B.g("2.5.4.46");
        f183h = c1922qG8;
        C1922q c1922qG9 = B.g("2.5.4.47");
        C1922q c1922qG10 = B.g("2.5.4.23");
        C1922q c1922qG11 = B.g("2.5.4.44");
        C1922q c1922qG12 = B.g("2.5.4.42");
        C1922q c1922qG13 = B.g("2.5.4.51");
        C1922q c1922qG14 = B.g("2.5.4.43");
        C1922q c1922qG15 = B.g("2.5.4.25");
        C1922q c1922qG16 = B.g("2.5.4.7");
        C1922q c1922qG17 = B.g("2.5.4.31");
        C1922q c1922qG18 = B.g("2.5.4.41");
        C1922q c1922qG19 = B.g("2.5.4.10");
        C1922q c1922qG20 = B.g("2.5.4.11");
        C1922q c1922qG21 = B.g("2.5.4.32");
        C1922q c1922qG22 = B.g("2.5.4.19");
        C1922q c1922qG23 = B.g("2.5.4.16");
        C1922q c1922qG24 = B.g("2.5.4.17");
        C1922q c1922qG25 = B.g("2.5.4.18");
        C1922q c1922qG26 = B.g("2.5.4.28");
        C1922q c1922qG27 = B.g("2.5.4.26");
        C1922q c1922qG28 = B.g("2.5.4.33");
        C1922q c1922qG29 = B.g("2.5.4.14");
        C1922q c1922qG30 = B.g("2.5.4.34");
        C1922q c1922qG31 = B.g("2.5.4.5");
        f184i = c1922qG31;
        C1922q c1922qG32 = B.g("2.5.4.4");
        C1922q c1922qG33 = B.g("2.5.4.8");
        C1922q c1922qG34 = B.g("2.5.4.9");
        C1922q c1922qG35 = B.g("2.5.4.20");
        j = c1922qG35;
        C1922q c1922qG36 = B.g("2.5.4.22");
        C1922q c1922qG37 = B.g("2.5.4.21");
        C1922q c1922qG38 = B.g("2.5.4.12");
        C1922q c1922qG39 = B.g("0.9.2342.19200300.100.1.1");
        C1922q c1922qG40 = B.g("2.5.4.50");
        C1922q c1922qG41 = B.g("2.5.4.35");
        C1922q c1922qG42 = B.g("2.5.4.24");
        C1922q c1922qG43 = B.g("2.5.4.45");
        Hashtable hashtable = new Hashtable();
        k = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f185l = hashtable2;
        hashtable.put(c1922qG, "businessCategory");
        hashtable.put(c1922qG2, az.aF);
        hashtable.put(c1922qG3, "cn");
        hashtable.put(c1922qG4, "dc");
        hashtable.put(c1922qG5, "description");
        hashtable.put(c1922qG6, "destinationIndicator");
        hashtable.put(c1922qG7, "distinguishedName");
        hashtable.put(c1922qG8, "dnQualifier");
        hashtable.put(c1922qG9, "enhancedSearchGuide");
        hashtable.put(c1922qG10, "facsimileTelephoneNumber");
        hashtable.put(c1922qG11, "generationQualifier");
        hashtable.put(c1922qG12, "givenName");
        hashtable.put(c1922qG13, "houseIdentifier");
        hashtable.put(c1922qG14, "initials");
        hashtable.put(c1922qG15, "internationalISDNNumber");
        hashtable.put(c1922qG16, "l");
        hashtable.put(c1922qG17, "member");
        hashtable.put(c1922qG18, "name");
        hashtable.put(c1922qG19, "o");
        hashtable.put(c1922qG20, "ou");
        hashtable.put(c1922qG21, "owner");
        hashtable.put(c1922qG22, "physicalDeliveryOfficeName");
        hashtable.put(c1922qG23, "postalAddress");
        hashtable.put(c1922qG24, "postalCode");
        hashtable.put(c1922qG25, "postOfficeBox");
        hashtable.put(c1922qG26, "preferredDeliveryMethod");
        hashtable.put(c1922qG27, "registeredAddress");
        hashtable.put(c1922qG28, "roleOccupant");
        hashtable.put(c1922qG29, "searchGuide");
        hashtable.put(c1922qG30, "seeAlso");
        hashtable.put(c1922qG31, "serialNumber");
        hashtable.put(c1922qG32, "sn");
        hashtable.put(c1922qG33, "st");
        hashtable.put(c1922qG34, "street");
        hashtable.put(c1922qG35, "telephoneNumber");
        hashtable.put(c1922qG36, "teletexTerminalIdentifier");
        hashtable.put(c1922qG37, "telexNumber");
        hashtable.put(c1922qG38, "title");
        hashtable.put(c1922qG39, "uid");
        hashtable.put(c1922qG40, "uniqueMember");
        hashtable.put(c1922qG41, "userPassword");
        hashtable.put(c1922qG42, "x121Address");
        hashtable.put(c1922qG43, "x500UniqueIdentifier");
        hashtable2.put("businesscategory", c1922qG);
        hashtable2.put(az.aF, c1922qG2);
        hashtable2.put("cn", c1922qG3);
        hashtable2.put("dc", c1922qG4);
        hashtable2.put("description", c1922qG5);
        hashtable2.put("destinationindicator", c1922qG6);
        hashtable2.put("distinguishedname", c1922qG7);
        hashtable2.put("dnqualifier", c1922qG8);
        hashtable2.put("enhancedsearchguide", c1922qG9);
        hashtable2.put("facsimiletelephonenumber", c1922qG10);
        hashtable2.put("generationqualifier", c1922qG11);
        hashtable2.put("givenname", c1922qG12);
        hashtable2.put("houseidentifier", c1922qG13);
        hashtable2.put("initials", c1922qG14);
        hashtable2.put("internationalisdnnumber", c1922qG15);
        hashtable2.put("l", c1922qG16);
        hashtable2.put("member", c1922qG17);
        hashtable2.put("name", c1922qG18);
        hashtable2.put("o", c1922qG19);
        hashtable2.put("ou", c1922qG20);
        hashtable2.put("owner", c1922qG21);
        hashtable2.put("physicaldeliveryofficename", c1922qG22);
        hashtable2.put("postaladdress", c1922qG23);
        hashtable2.put("postalcode", c1922qG24);
        hashtable2.put("postofficebox", c1922qG25);
        hashtable2.put("preferreddeliverymethod", c1922qG26);
        hashtable2.put("registeredaddress", c1922qG27);
        hashtable2.put("roleoccupant", c1922qG28);
        hashtable2.put("searchguide", c1922qG29);
        hashtable2.put("seealso", c1922qG30);
        hashtable2.put("serialnumber", c1922qG31);
        hashtable2.put("sn", c1922qG32);
        hashtable2.put("st", c1922qG33);
        hashtable2.put("street", c1922qG34);
        hashtable2.put("telephonenumber", c1922qG35);
        hashtable2.put("teletexterminalidentifier", c1922qG36);
        hashtable2.put("telexnumber", c1922qG37);
        hashtable2.put("title", c1922qG38);
        hashtable2.put("uid", c1922qG39);
        hashtable2.put("uniquemember", c1922qG40);
        hashtable2.put("userpassword", c1922qG41);
        hashtable2.put("x121address", c1922qG42);
        hashtable2.put("x500uniqueidentifier", c1922qG43);
        f186m = new b();
    }

    public b() {
        p000a.a.x(f185l);
    }

    @Override // p000a.a
    public final InterfaceC1912g A(String str, C1922q c1922q) {
        if (c1922q.o(f182g)) {
            return new V(str);
        }
        if (c1922q.o(f181f) || c1922q.o(f184i) || c1922q.o(f183h) || c1922q.o(j)) {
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
        p308zd.b[] bVarArrI = x500Name.i();
        boolean z10 = true;
        for (int length = bVarArrI.length - 1; length >= 0; length--) {
            if (z10) {
                z10 = false;
            } else {
                stringBuffer.append(StringUtil.COMMA);
            }
            p000a.b.j(stringBuffer, bVarArrI[length], this.f187e);
        }
        return stringBuffer.toString();
    }
}
