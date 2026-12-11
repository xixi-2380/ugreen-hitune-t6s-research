package Cd;

import Td.A;
import Td.C;
import Td.C0266q;
import Td.C0267s;
import Td.C0269u;
import Td.C0271w;
import Td.C0274z;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.realsil.sdk.dfu.DfuException;
import java.math.BigInteger;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f742b;

    public /* synthetic */ e(int i3) {
        this.f742b = i3;
    }

    @Override // Cd.j
    public final i a() {
        int i3;
        switch (this.f742b) {
            case 0:
                BigInteger bigIntegerA = f.a("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
                Qd.f fVar = new Qd.f(163, 1, 2, 8, f.a("07A526C63D3E25A256A007699F5447E32AE456B50E"), f.a("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), bigIntegerA, bigIntegerValueOf);
                return new i(fVar, f.b(fVar, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), bigIntegerA, bigIntegerValueOf, null);
            case 1:
                BigInteger bigIntegerA2 = f.a("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                BigInteger bigIntegerValueOf2 = BigInteger.valueOf(65390L);
                Qd.f fVar2 = new Qd.f(Opcodes.ARETURN, 1, 2, 43, f.a("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), f.a("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), bigIntegerA2, bigIntegerValueOf2);
                return new i(fVar2, f.b(fVar2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), bigIntegerA2, bigIntegerValueOf2, null);
            case 2:
                BigInteger bigIntegerA3 = f.a("40000000000000000000000004A20E90C39067C893BBB9A5");
                BigInteger bigIntegerValueOf3 = BigInteger.valueOf(2L);
                Qd.f fVar3 = new Qd.f(AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND, 9, f.a("2866537B676752636A68F56554E12640276B649EF7526267"), f.a("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), bigIntegerA3, bigIntegerValueOf3);
                return new i(fVar3, f.b(fVar3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), bigIntegerA3, bigIntegerValueOf3, se.b.c("4E13CA542744D696E67687561517552F279A8C84"));
            case 3:
                BigInteger bigIntegerA4 = f.a("20000000000000000000000050508CB89F652824E06B8173");
                BigInteger bigIntegerValueOf4 = BigInteger.valueOf(4L);
                Qd.f fVar4 = new Qd.f(AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND, 9, f.a("401028774D7777C7B7666D1366EA432071274F89FF01E718"), f.a("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), bigIntegerA4, bigIntegerValueOf4);
                return new i(fVar4, f.b(fVar4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), bigIntegerA4, bigIntegerValueOf4, null);
            case 4:
                BigInteger bigIntegerA5 = f.a("155555555555555555555555610C0B196812BFB6288A3EA3");
                BigInteger bigIntegerValueOf5 = BigInteger.valueOf(6L);
                Qd.f fVar5 = new Qd.f(AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND, 9, f.a("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), f.a("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), bigIntegerA5, bigIntegerValueOf5);
                return new i(fVar5, f.b(fVar5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), bigIntegerA5, bigIntegerValueOf5, null);
            case 5:
                BigInteger bigIntegerA6 = f.a("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                BigInteger bigIntegerValueOf6 = BigInteger.valueOf(65096L);
                Qd.f fVar6 = new Qd.f(208, 1, 2, 83, BigInteger.valueOf(0L), f.a("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), bigIntegerA6, bigIntegerValueOf6);
                return new i(fVar6, f.b(fVar6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), bigIntegerA6, bigIntegerValueOf6, null);
            case 6:
                BigInteger bigIntegerA7 = f.a("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                BigInteger bigIntegerValueOf7 = BigInteger.valueOf(4L);
                Qd.f fVar7 = new Qd.f(239, 36, f.a("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), f.a("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), bigIntegerA7, bigIntegerValueOf7);
                return new i(fVar7, f.b(fVar7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), bigIntegerA7, bigIntegerValueOf7, null);
            case 7:
                BigInteger bigIntegerA8 = f.a("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                BigInteger bigIntegerValueOf8 = BigInteger.valueOf(6L);
                Qd.f fVar8 = new Qd.f(239, 36, f.a("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), f.a("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), bigIntegerA8, bigIntegerValueOf8);
                return new i(fVar8, f.b(fVar8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), bigIntegerA8, bigIntegerValueOf8, null);
            case 8:
                BigInteger bigIntegerA9 = f.a("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                BigInteger bigIntegerValueOf9 = BigInteger.valueOf(10L);
                Qd.f fVar9 = new Qd.f(239, 36, f.a("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), f.a("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), bigIntegerA9, bigIntegerValueOf9);
                return new i(fVar9, f.b(fVar9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), bigIntegerA9, bigIntegerValueOf9, null);
            case 9:
                BigInteger bigIntegerA10 = f.a("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                BigInteger bigIntegerValueOf10 = BigInteger.valueOf(65286L);
                Qd.f fVar10 = new Qd.f(DfuException.ERROR_READ_PATCH_INFO_ERROR, 1, 3, 56, f.a("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), f.a("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), bigIntegerA10, bigIntegerValueOf10);
                return new i(fVar10, f.b(fVar10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), bigIntegerA10, bigIntegerValueOf10, null);
            case 10:
                BigInteger bigIntegerA11 = f.a("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                BigInteger bigIntegerValueOf11 = BigInteger.valueOf(1L);
                Qd.g gVar = new Qd.g(f.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), f.a("fffffffffffffffffffffffffffffffefffffffffffffffc"), f.a("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), bigIntegerA11, bigIntegerValueOf11);
                return new i(gVar, f.b(gVar, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), bigIntegerA11, bigIntegerValueOf11, se.b.c("3045AE6FC8422f64ED579528D38120EAE12196D5"));
            case 11:
                BigInteger bigIntegerA12 = f.a("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                BigInteger bigIntegerValueOf12 = BigInteger.valueOf(65070L);
                Qd.f fVar11 = new Qd.f(304, 1, 2, 11, f.a("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), f.a("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), bigIntegerA12, bigIntegerValueOf12);
                return new i(fVar11, f.b(fVar11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), bigIntegerA12, bigIntegerValueOf12, null);
            case 12:
                BigInteger bigIntegerA13 = f.a("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                BigInteger bigIntegerValueOf13 = BigInteger.valueOf(76L);
                Qd.f fVar12 = new Qd.f(359, 68, f.a("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), f.a("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), bigIntegerA13, bigIntegerValueOf13);
                return new i(fVar12, f.b(fVar12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), bigIntegerA13, bigIntegerValueOf13, null);
            case 13:
                BigInteger bigIntegerA14 = f.a("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                BigInteger bigIntegerValueOf14 = BigInteger.valueOf(65392L);
                Qd.f fVar13 = new Qd.f(368, 1, 2, 85, f.a("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), f.a("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), bigIntegerA14, bigIntegerValueOf14);
                return new i(fVar13, f.b(fVar13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), bigIntegerA14, bigIntegerValueOf14, null);
            case 14:
                BigInteger bigIntegerA15 = f.a("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                BigInteger bigIntegerValueOf15 = BigInteger.valueOf(10080L);
                Qd.f fVar14 = new Qd.f(HttpStatusCodesKt.HTTP_REQUEST_HEADER_FIELDS_TOO_LARGE, 120, f.a("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), f.a("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), bigIntegerA15, bigIntegerValueOf15);
                return new i(fVar14, f.b(fVar14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), bigIntegerA15, bigIntegerValueOf15, null);
            case 15:
                BigInteger bigIntegerA16 = f.a("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                BigInteger bigIntegerValueOf16 = BigInteger.valueOf(1L);
                Qd.g gVar2 = new Qd.g(f.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), f.a("fffffffffffffffffffffffffffffffefffffffffffffffc"), f.a("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), bigIntegerA16, bigIntegerValueOf16);
                return new i(gVar2, f.b(gVar2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), bigIntegerA16, bigIntegerValueOf16, se.b.c("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
            case 16:
                BigInteger bigIntegerA17 = f.a("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                BigInteger bigIntegerValueOf17 = BigInteger.valueOf(1L);
                Qd.g gVar3 = new Qd.g(f.a("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), f.a("fffffffffffffffffffffffffffffffefffffffffffffffc"), f.a("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), bigIntegerA17, bigIntegerValueOf17);
                return new i(gVar3, f.b(gVar3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), bigIntegerA17, bigIntegerValueOf17, se.b.c("c469684435deb378c4b65ca9591e2a5763059a2e"));
            case 17:
                BigInteger bigIntegerA18 = f.a("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                BigInteger bigIntegerValueOf18 = BigInteger.valueOf(1L);
                Qd.g gVar4 = new Qd.g(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), f.a("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), f.a("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), bigIntegerA18, bigIntegerValueOf18);
                return new i(gVar4, f.b(gVar4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), bigIntegerA18, bigIntegerValueOf18, se.b.c("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
            case 18:
                BigInteger bigIntegerA19 = f.a("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                BigInteger bigIntegerValueOf19 = BigInteger.valueOf(1L);
                Qd.g gVar5 = new Qd.g(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), f.a("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), f.a("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), bigIntegerA19, bigIntegerValueOf19);
                return new i(gVar5, f.b(gVar5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), bigIntegerA19, bigIntegerValueOf19, se.b.c("e8b4011604095303ca3b8099982be09fcb9ae616"));
            case 19:
                BigInteger bigIntegerA20 = f.a("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                BigInteger bigIntegerValueOf20 = BigInteger.valueOf(1L);
                Qd.g gVar6 = new Qd.g(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), f.a("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), f.a("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), bigIntegerA20, bigIntegerValueOf20);
                return new i(gVar6, f.b(gVar6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), bigIntegerA20, bigIntegerValueOf20, se.b.c("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
            case 20:
                BigInteger bigIntegerA21 = f.a("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                BigInteger bigIntegerValueOf21 = BigInteger.valueOf(1L);
                Qd.g gVar7 = new Qd.g(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), f.a("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), f.a("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), bigIntegerA21, bigIntegerValueOf21);
                return new i(gVar7, f.b(gVar7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), bigIntegerA21, bigIntegerValueOf21, se.b.c("c49d360886e704936a6678e1139d26b7819f7e90"));
            case 21:
                BigInteger bigIntegerA22 = f.a("0400000000000000000001E60FC8821CC74DAEAFC1");
                BigInteger bigIntegerValueOf22 = BigInteger.valueOf(2L);
                Qd.f fVar15 = new Qd.f(163, 1, 2, 8, f.a("072546B5435234A422E0789675F432C89435DE5242"), f.a("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), bigIntegerA22, bigIntegerValueOf22);
                return new i(fVar15, f.b(fVar15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), bigIntegerA22, bigIntegerValueOf22, se.b.c("D2C0FB15760860DEF1EEF4D696E6768756151754"));
            case 22:
                BigInteger bigIntegerA23 = f.a("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                BigInteger bigIntegerValueOf23 = BigInteger.valueOf(2L);
                Qd.f fVar16 = new Qd.f(163, 1, 2, 8, f.a("0108B39E77C4B108BED981ED0E890E117C511CF072"), f.a("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), bigIntegerA23, bigIntegerValueOf23);
                return new i(fVar16, f.b(fVar16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), bigIntegerA23, bigIntegerValueOf23, null);
            case 23:
                BigInteger bigInteger = new BigInteger("7ae96a2b657c07106e64479eac3434e99cf0497512f58995c1396c28719501ee", 16);
                new BigInteger("5363ad4cc05c30e0a5261c028812645a122e22ea20816678df02967c1b23bd72", 16);
                BigInteger[] bigIntegerArr = {new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16), new BigInteger("-e4437ed6010e88286f547fa90abfe4c3", 16)};
                BigInteger[] bigIntegerArr2 = {new BigInteger("114ca50f7a8e2f3f657c1108d9d44cfd8", 16), new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16)};
                new BigInteger("3086d221a7d46bcde86c90e49284eb153dab", 16);
                new BigInteger("e4437ed6010e88286f547fa90abfe4c42212", 16);
                kotlin.reflect.full.a.i(bigIntegerArr, "v1");
                kotlin.reflect.full.a.i(bigIntegerArr2, "v2");
                Qd.h c0266q = new C0266q();
                synchronized (c0266q) {
                    i3 = c0266q.f4342f;
                }
                c0266q.h(bigInteger);
                if (!c0266q.o(i3)) {
                    throw new IllegalStateException("unsupported coordinate system");
                }
                Qd.h hVarA = c0266q.a();
                if (hVarA == c0266q) {
                    throw new IllegalStateException("implementation returned current curve");
                }
                synchronized (hVarA) {
                    hVarA.f4342f = i3;
                    break;
                }
                return new i(hVarA, Ed.b.a(hVarA, "0479BE667EF9DCBBAC55A06295CE870B07029BFCDB2DCE28D959F2815B16F81798483ADA7726A3C4655DA4FBFC0E1108A8FD17B448A68554199C47D08FFB10D4B8"), hVarA.f4340d, hVarA.f4341e, null);
            case 24:
                byte[] bArrC = se.b.c("C49D360886E704936A6678E1139D26B7819F7E90");
                C0267s c0267s = new C0267s();
                return new i(c0267s, Ed.b.a(c0267s, "046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5"), c0267s.f4340d, c0267s.f4341e, bArrC);
            case 25:
                byte[] bArrC2 = se.b.c("A335926AA319A27A1D00896A6773A4827ACDAC73");
                C0269u c0269u = new C0269u();
                return new i(c0269u, Ed.b.a(c0269u, "04AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB73617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F"), c0269u.f4340d, c0269u.f4341e, bArrC2);
            case 26:
                byte[] bArrC3 = se.b.c("D09E8800291CB85396CC6717393284AAA0DA64BA");
                C0271w c0271w = new C0271w();
                return new i(c0271w, Ed.b.a(c0271w, "0400C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650"), c0271w.f4340d, c0271w.f4341e, bArrC3);
            case 27:
                byte[] bArrC4 = se.b.c("10E723AB14D696E6768756151756FEBF8FCB49A9");
                C0274z c0274z = new C0274z();
                return new i(c0274z, Ed.b.a(c0274z, "04009D73616F35F4AB1407D73562C10F00A52830277958EE84D1315ED31886"), c0274z.f4340d, c0274z.f4341e, bArrC4);
            case 28:
                byte[] bArrC5 = se.b.c("10C0FB15760860DEF1EEF4D696E676875615175D");
                A a2 = new A();
                return new i(a2, Ed.b.a(a2, "0401A57A6A7B26CA5EF52FCDB816479700B3ADC94ED1FE674C06E695BABA1D"), a2.f4340d, a2.f4341e, bArrC5);
            default:
                byte[] bArrC6 = se.b.c("4D696E676875615175985BD3ADBADA21B43A97E2");
                C c = new C();
                return new i(c, Ed.b.a(c, "040081BAF91FDF9833C40F9C181343638399078C6E7EA38C001F73C8134B1B4EF9E150"), c.f4340d, c.f4341e, bArrC6);
        }
    }
}
