package Ed;

import Cd.i;
import Cd.j;
import Cd.k;
import Qd.g;
import Qd.h;
import Qd.x;
import Td.C0250a;
import Td.C0253d;
import Td.C0254e;
import Td.C0256g;
import Td.C0258i;
import Td.C0260k;
import Td.C0262m;
import Td.C0264o;
import Td.D;
import Td.F;
import Td.G;
import Td.H;
import Td.J;
import Td.K;
import Td.M;
import Td.N;
import Td.P;
import Td.S;
import Td.T;
import Td.V;
import Td.W;
import Td.Z;
import Td.a0;
import java.math.BigInteger;
import p274wd.e;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1423b;

    public /* synthetic */ a(int i3) {
        this.f1423b = i3;
    }

    private final i c() {
        int i3;
        BigInteger bigInteger = new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16);
        new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16);
        BigInteger[] bigIntegerArr = {new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)};
        BigInteger[] bigIntegerArr2 = {new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)};
        new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16);
        new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16);
        kotlin.reflect.full.a.i(bigIntegerArr, "v1");
        kotlin.reflect.full.a.i(bigIntegerArr2, "v2");
        h c0262m = new C0262m();
        synchronized (c0262m) {
            i3 = c0262m.f4342f;
        }
        c0262m.h(bigInteger);
        if (!c0262m.o(i3)) {
            throw new IllegalStateException("unsupported coordinate system");
        }
        h hVarA = c0262m.a();
        if (hVarA == c0262m) {
            throw new IllegalStateException("implementation returned current curve");
        }
        synchronized (hVarA) {
            hVarA.f4342f = i3;
        }
        return new i(hVarA, b.a(hVarA, "04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5"), hVarA.f4340d, hVarA.f4341e, null);
    }

    private final i d() {
        int i3;
        BigInteger bigIntegerA = e.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D");
        BigInteger bigInteger = Qd.a.f4323a;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(5L);
        BigInteger bigIntegerA2 = e.a("010000000000000000000000000001DCE8D2EC6184CAF0A971769FB1F7");
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(1L);
        BigInteger bigInteger2 = new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16);
        new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16);
        BigInteger[] bigIntegerArr = {new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)};
        BigInteger[] bigIntegerArr2 = {new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)};
        new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16);
        new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16);
        kotlin.reflect.full.a.i(bigIntegerArr, "v1");
        kotlin.reflect.full.a.i(bigIntegerArr2, "v2");
        h gVar = new g(bigIntegerA, bigInteger, bigIntegerValueOf, bigIntegerA2, bigIntegerValueOf2);
        synchronized (gVar) {
            i3 = gVar.f4342f;
        }
        gVar.h(bigInteger2);
        if (!gVar.o(i3)) {
            throw new IllegalStateException("unsupported coordinate system");
        }
        h hVarA = gVar.a();
        if (hVarA == gVar) {
            throw new IllegalStateException("implementation returned current curve");
        }
        synchronized (hVarA) {
            hVarA.f4342f = i3;
        }
        return new i(hVarA, e.b(hVarA, "04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5"), bigIntegerA2, bigIntegerValueOf2, null);
    }

    @Override // Cd.j
    public final i a() {
        int i3;
        int i10;
        switch (this.f1423b) {
            case 0:
                byte[] bArrC = se.b.c("985BD3ADBAD4D696E676875615175A21B43A97E3");
                D d10 = new D();
                return new i(d10, b.a(d10, "040356DCD8F2F95031AD652D23951BB366A80648F06D867940A5366D9E265DE9EB240F"), d10.f4340d, d10.f4341e, bArrC);
            case 1:
                F f10 = new F();
                return new i(f10, b.a(f10, "0402FE13C0537BBC11ACAA07D793DE4E6D5E5C94EEE80289070FB05D38FF58321F2E800536D538CCDAA3D9"), f10.f4340d, f10.f4341e, null);
            case 2:
                byte[] bArrC2 = se.b.c("24B7B137C8A14D696E6768756151756FD0DA2E5C");
                G g3 = new G();
                return new i(g3, b.a(g3, "040369979697AB43897789566789567F787A7876A65400435EDB42EFAFB2989D51FEFCE3C80988F41FF883"), g3.f4340d, g3.f4341e, bArrC2);
            case 3:
                Rd.b bVar = new Rd.b();
                return new i(bVar, b.a(bVar, "042AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD245A20AE19A1B8A086B4E01EDD2C7748D14C923D4D7E6D7C61B229E9C5A27ECED3D9"), bVar.f4340d, bVar.f4341e, null);
            case 4:
                byte[] bArrC3 = se.b.c("85E25BFE5C86226CDB12016F7553F9D0E693A268");
                H h10 = new H();
                return new i(h10, b.a(h10, "0403F0EBA16286A2D57EA0991168D4994637E8343E3600D51FBC6C71A0094FA2CDD545B11C5C0C797324F1"), h10.f4340d, h10.f4341e, bArrC3);
            case 5:
                byte[] bArrC4 = se.b.c("103FAEC74D696E676875615175777FC5B191EF30");
                J j = new J();
                return new i(j, b.a(j, "0401F481BC5F0FF84A74AD6CDF6FDEF4BF6179625372D8C0C5E10025E399F2903712CCF3EA9E3A1AD17FB0B3201B6AF7CE1B05"), j.f4340d, j.f4341e, bArrC4);
            case 6:
                byte[] bArrC5 = se.b.c("10B7B4D696E676875615175137C8A16FD0DA2211");
                K k = new K();
                return new i(k, b.a(k, "0400D9B67D192E0367C803F39E1A7E82CA14A651350AAE617E8F01CE94335607C304AC29E7DEFBD9CA01F596F927224CDECF6C"), k.f4340d, k.f4341e, bArrC5);
            case 7:
                M m2 = new M();
                return new i(m2, b.a(m2, "04017232BA853A7E731AF129F22FF4149563A419C26BF50A4C9D6EEFAD612601DB537DECE819B7F70F555A67C427A8CD9BF18AEB9B56E0C11056FAE6A3"), m2.f4340d, m2.f4341e, null);
            case 8:
                byte[] bArrC6 = se.b.c("74D59FF07F6B413D0EA14B344B20A2DB049B50C3");
                N n6 = new N();
                return new i(n6, b.a(n6, "0400FAC9DFCBAC8313BB2139F1BB755FEF65BC391F8B36F8F8EB7371FD558B01006A08A41903350678E58528BEBF8A0BEFF867A7CA36716F7E01F81052"), n6.f4340d, n6.f4341e, bArrC6);
            case 9:
                P p3 = new P();
                return new i(p3, b.a(p3, "0429A0B6A887A983E9730988A68727A8B2D126C44CC2CC7B2A6555193035DC76310804F12E549BDB011C103089E73510ACB275FC312A5DC6B76553F0CA"), p3.f4340d, p3.f4341e, null);
            case 10:
                S s10 = new S();
                return new i(s10, b.a(s10, "040503213F78CA44883F1A3B8162F188E553CD265F23C1567A16876913B0C2AC245849283601CCDA380F1C9E318D90F95D07E5426FE87E45C0E8184698E45962364E34116177DD2259"), s10.f4340d, s10.f4341e, null);
            case 11:
                byte[] bArrC7 = se.b.c("77E2B07370EB0F832A6DD5B62DFC88CD06BB84BE");
                T t3 = new T();
                return new i(t3, b.a(t3, "0405F939258DB7DD90E1934F8C70B0DFEC2EED25B8557EAC9C80E2E198F8CDBECD86B1205303676854FE24141CB98FE6D4B20D02B4516FF702350EDDB0826779C813F0DF45BE8112F4"), t3.f4340d, t3.f4341e, bArrC7);
            case 12:
                V v3 = new V();
                return new i(v3, b.a(v3, "040060F05F658F49C1AD3AB1890F7184210EFD0987E307C84C27ACCFB8F9F67CC2C460189EB5AAAA62EE222EB1B35540CFE902374601E369050B7C4E42ACBA1DACBF04299C3460782F918EA427E6325165E9EA10E3DA5F6C42E9C55215AA9CA27A5863EC48D8E0286B"), v3.f4340d, v3.f4341e, null);
            case 13:
                byte[] bArrC8 = se.b.c("4099B5A457F9D69F79213D094C4BCD4D4262210B");
                W w = new W();
                return new i(w, b.a(w, "04015D4860D088DDB3496B0C6064756260441CDE4AF1771D4DB01FFE5B34E59703DC255A868A1180515603AEAB60794E54BB7996A70061B1CFAB6BE5F32BBFA78324ED106A7636B9C5A7BD198D0158AA4F5488D08F38514F1FDF4B4F40D2181B3681C364BA0273C706"), w.f4340d, w.f4341e, bArrC8);
            case 14:
                byte[] bArrC9 = se.b.c("000E0D4D696E6768756151750CC03A4473D03679");
                C0250a c0250a = new C0250a();
                return new i(c0250a, b.a(c0250a, "04161FF7528B899B2D0C28607CA52C5B86CF5AC8395BAFEB13C02DA292DDED7A83"), c0250a.f4340d, c0250a.f4341e, bArrC9);
            case 15:
                Z z10 = new Z();
                return new i(z10, b.a(z10, "04026EB7A859923FBC82189631F8103FE4AC9CA2970012D5D46024804801841CA44370958493B205E647DA304DB4CEB08CBBD1BA39494776FB988B47174DCA88C7E2945283A01C89720349DC807F4FBF374F4AEADE3BCA95314DD58CEC9F307A54FFC61EFC006D8A2C9D4979C0AC44AEA74FBEBBB9F772AEDCB620B01A7BA7AF1B320430C8591984F601CD4C143EF1C7A3"), z10.f4340d, z10.f4341e, null);
            case 16:
                byte[] bArrC10 = se.b.c("2AA058F73A0E33AB486B0F610410C53A7F132310");
                a0 a0Var = new a0();
                return new i(a0Var, b.a(a0Var, "040303001D34B856296C16C0D40D3CD7750A93D1D2955FA80AA5F40FC8DB7B2ABDBDE53950F4C0D293CDD711A35B67FB1499AE60038614F1394ABFA3B4C850D927E1E7769C8EEC2D19037BF27342DA639B6DCCFFFEB73D69D78C6C27A6009CBBCA1980F8533921E8A684423E43BAB08A576291AF8F461BB2A8B3531D2F0485C19B16E2F1516E23DD3C1A4827AF1B8AC15B"), a0Var.f4340d, a0Var.f4341e, bArrC10);
            case 17:
                Sd.a aVar = new Sd.a();
                return new i(aVar, b.a(aVar, "0432C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0"), aVar.f4340d, aVar.f4341e, null);
            case 18:
                BigInteger bigInteger = new BigInteger("9ba48cba5ebcb9b6bd33b92830b2a2e0e192f10a", 16);
                new BigInteger("c39c6c3b3a36d7701b9c71a1f5804ae5d0003f4", 16);
                BigInteger[] bigIntegerArr = {new BigInteger("9162fbe73984472a0a9e", 16), new BigInteger("-96341f1138933bc2f505", 16)};
                BigInteger[] bigIntegerArr2 = {new BigInteger("127971af8721782ecffa3", 16), new BigInteger("9162fbe73984472a0a9e", 16)};
                new BigInteger("9162fbe73984472a0a9d0590", 16);
                new BigInteger("96341f1138933bc2f503fd44", 16);
                kotlin.reflect.full.a.i(bigIntegerArr, "v1");
                kotlin.reflect.full.a.i(bigIntegerArr2, "v2");
                h c0253d = new C0253d();
                synchronized (c0253d) {
                    i3 = c0253d.f4342f;
                }
                c0253d.h(bigInteger);
                if (!c0253d.o(i3)) {
                    throw new IllegalStateException("unsupported coordinate system");
                }
                h hVarA = c0253d.a();
                if (hVarA == c0253d) {
                    throw new IllegalStateException("implementation returned current curve");
                }
                synchronized (hVarA) {
                    hVarA.f4342f = i3;
                    break;
                }
                return new i(hVarA, b.a(hVarA, "043B4C382CE37AA192A4019E763036F4F5DD4D7EBB938CF935318FDCED6BC28286531733C3F03C4FEE"), hVarA.f4340d, hVarA.f4341e, null);
            case 19:
                byte[] bArrC11 = se.b.c("1053CDE42C14D696E67687561517533BF3F83345");
                C0254e c0254e = new C0254e();
                return new i(c0254e, b.a(c0254e, "044A96B5688EF573284664698968C38BB913CBFC8223A628553168947D59DCC912042351377AC5FB32"), c0254e.f4340d, c0254e.f4341e, bArrC11);
            case 20:
                byte[] bArrC12 = se.b.c("B99B99B099B323E02709A4D696E6768756151751");
                C0256g c0256g = new C0256g();
                return new i(c0256g, b.a(c0256g, "0452DCB034293A117E1F4FF11B30F7199D3144CE6DFEAFFEF2E331F296E071FA0DF9982CFEA7D43F2E"), c0256g.f4340d, c0256g.f4341e, bArrC12);
            case 21:
                BigInteger bigInteger2 = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                BigInteger[] bigIntegerArr3 = {new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)};
                BigInteger[] bigIntegerArr4 = {new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)};
                new BigInteger("71169be7330b3038edb025f1d0f9", 16);
                new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16);
                kotlin.reflect.full.a.i(bigIntegerArr3, "v1");
                kotlin.reflect.full.a.i(bigIntegerArr4, "v2");
                h c0258i = new C0258i();
                synchronized (c0258i) {
                    i10 = c0258i.f4342f;
                }
                c0258i.h(bigInteger2);
                if (!c0258i.o(i10)) {
                    throw new IllegalStateException("unsupported coordinate system");
                }
                h hVarA2 = c0258i.a();
                if (hVarA2 == c0258i) {
                    throw new IllegalStateException("implementation returned current curve");
                }
                synchronized (hVarA2) {
                    hVarA2.f4342f = i10;
                    break;
                }
                return new i(hVarA2, b.a(hVarA2, "04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D"), hVarA2.f4340d, hVarA2.f4341e, null);
            case 22:
                byte[] bArrC13 = se.b.c("3045AE6FC8422F64ED579528D38120EAE12196D5");
                C0260k c0260k = new C0260k();
                return new i(c0260k, b.a(c0260k, "04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811"), c0260k.f4340d, c0260k.f4341e, bArrC13);
            case 23:
                return c();
            case 24:
                byte[] bArrC14 = se.b.c("BD71344799D5C7FCDC45B59FA3B9AB8F6A948BC5");
                C0264o c0264o = new C0264o();
                return new i(c0264o, b.a(c0264o, "04B70E0CBD6BB4BF7F321390B94A03C1D356C21122343280D6115C1D21BD376388B5F723FB4C22DFE6CD4375A05A07476444D5819985007E34"), c0264o.f4340d, c0264o.f4341e, bArrC14);
            case 25:
                BigInteger bigInteger3 = new BigInteger(1, se.b.c("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C03"));
                BigInteger bigInteger4 = new BigInteger(1, se.b.c("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C00"));
                BigInteger bigInteger5 = new BigInteger(1, se.b.c("EE353FCA5428A9300D4ABA754A44C00FDFEC0C9AE4B1A1803075ED967B7BB73F"));
                BigInteger bigInteger6 = new BigInteger(1, se.b.c("F1FD178C0B3AD58F10126DE8CE42435B53DC67E140D2BF941FFDD459C6D655E1"));
                BigInteger bigIntegerValueOf = BigInteger.valueOf(1L);
                g gVar = new g(bigInteger3, bigInteger4, bigInteger5, bigInteger6, bigIntegerValueOf);
                k kVar = new k(gVar, se.b.c("04B6B3D4C356C139EB31183D4749D423958C27D2DCAF98B70164C97A2DD98F5CFF6142E0F7C8B204911F9271F0F3ECEF8C2701C307E8E4C9E183115A1554062CFB"));
                x.d(kVar.h());
                return new i(gVar, kVar, bigInteger6, bigIntegerValueOf, null);
            case 26:
                BigInteger bigIntegerA = p202pd.a.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF");
                BigInteger bigIntegerA2 = p202pd.a.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC");
                BigInteger bigIntegerA3 = p202pd.a.a("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93");
                BigInteger bigIntegerA4 = p202pd.a.a("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123");
                BigInteger bigIntegerValueOf2 = BigInteger.valueOf(1L);
                g gVar2 = new g(bigIntegerA, bigIntegerA2, bigIntegerA3, bigIntegerA4, bigIntegerValueOf2);
                k kVar2 = new k(gVar2, se.b.c("0432C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0"));
                x.d(kVar2.h());
                return new i(gVar2, kVar2, bigIntegerA4, bigIntegerValueOf2, null);
            case 27:
                BigInteger bigIntegerA5 = p202pd.a.a("BDB6F4FE3E8B1D9E0DA8C0D46F4C318CEFE4AFE3B6B8551F");
                BigInteger bigIntegerA6 = p202pd.a.a("BB8E5E8FBC115E139FE6A814FE48AAA6F0ADA1AA5DF91985");
                BigInteger bigIntegerA7 = p202pd.a.a("1854BEBDC31B21B7AEFC80AB0ECD10D5B1B3308E6DBF11C1");
                BigInteger bigIntegerA8 = p202pd.a.a("BDB6F4FE3E8B1D9E0DA8C0D40FC962195DFAE76F56564677");
                BigInteger bigIntegerValueOf3 = BigInteger.valueOf(1L);
                g gVar3 = new g(bigIntegerA5, bigIntegerA6, bigIntegerA7, bigIntegerA8, bigIntegerValueOf3);
                k kVar3 = new k(gVar3, se.b.c("044AD5F7048DE709AD51236DE65E4D4B482C836DC6E410664002BB3A02D4AAADACAE24817A4CA3A1B014B5270432DB27D2"));
                x.d(kVar3.h());
                return new i(gVar3, kVar3, bigIntegerA8, bigIntegerValueOf3, null);
            case 28:
                return d();
            default:
                BigInteger bigIntegerA9 = e.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF000000000000000000000001");
                BigInteger bigIntegerA10 = e.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFE");
                BigInteger bigIntegerA11 = e.a("B4050A850C04B3ABF54132565044B0B7D7BFD8BA270B39432355FFB4");
                byte[] bArrC15 = se.b.c("BD71344799D5C7FCDC45B59FA3B9AB8F6A948BC5");
                BigInteger bigIntegerA12 = e.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFF16A2E0B8F03E13DD29455C5C2A3D");
                BigInteger bigIntegerValueOf4 = BigInteger.valueOf(1L);
                g gVar4 = new g(bigIntegerA9, bigIntegerA10, bigIntegerA11, bigIntegerA12, bigIntegerValueOf4);
                return new i(gVar4, e.b(gVar4, "04B70E0CBD6BB4BF7F321390B94A03C1D356C21122343280D6115C1D21BD376388B5F723FB4C22DFE6CD4375A05A07476444D5819985007E34"), bigIntegerA12, bigIntegerValueOf4, bArrC15);
        }
    }
}
