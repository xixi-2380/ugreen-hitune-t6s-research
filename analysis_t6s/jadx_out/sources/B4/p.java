package B4;

import android.content.Context;
import android.os.Handler;
import com.google.common.collect.C1201d1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements f, D {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ImmutableListMultimap f260n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ImmutableList f261o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ImmutableList f262p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ImmutableList f263q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ImmutableList f264r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ImmutableList f265s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ImmutableList f266t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static p f267u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableMap f268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0165e f269b = new C0165e(0);
    public final C4.y c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4.A f270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f275i;
    public long j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f276l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f277m;

    static {
        C1201d1 c1201d1Builder = ImmutableListMultimap.builder();
        c1201d1Builder.i("AD", 1, 2, 0, 0, 2, 2);
        c1201d1Builder.i("AE", 1, 4, 4, 4, 2, 2);
        c1201d1Builder.i("AF", 4, 4, 3, 4, 2, 2);
        c1201d1Builder.i("AG", 4, 2, 1, 4, 2, 2);
        c1201d1Builder.i("AI", 1, 2, 2, 2, 2, 2);
        c1201d1Builder.i("AL", 1, 1, 1, 1, 2, 2);
        c1201d1Builder.i("AM", 2, 2, 1, 3, 2, 2);
        c1201d1Builder.i("AO", 3, 4, 3, 1, 2, 2);
        c1201d1Builder.i("AR", 2, 4, 2, 1, 2, 2);
        c1201d1Builder.i("AS", 2, 2, 3, 3, 2, 2);
        c1201d1Builder.i("AT", 0, 1, 0, 0, 0, 2);
        c1201d1Builder.i("AU", 0, 2, 0, 1, 1, 2);
        c1201d1Builder.i("AW", 1, 2, 0, 4, 2, 2);
        c1201d1Builder.i("AX", 0, 2, 2, 2, 2, 2);
        c1201d1Builder.i("AZ", 3, 3, 3, 4, 4, 2);
        c1201d1Builder.i("BA", 1, 1, 0, 1, 2, 2);
        c1201d1Builder.i("BB", 0, 2, 0, 0, 2, 2);
        c1201d1Builder.i("BD", 2, 0, 3, 3, 2, 2);
        c1201d1Builder.i("BE", 0, 0, 2, 3, 2, 2);
        c1201d1Builder.i("BF", 4, 4, 4, 2, 2, 2);
        c1201d1Builder.i("BG", 0, 1, 0, 0, 2, 2);
        c1201d1Builder.i("BH", 1, 0, 2, 4, 2, 2);
        c1201d1Builder.i("BI", 4, 4, 4, 4, 2, 2);
        c1201d1Builder.i("BJ", 4, 4, 4, 4, 2, 2);
        c1201d1Builder.i("BL", 1, 2, 2, 2, 2, 2);
        c1201d1Builder.i("BM", 0, 2, 0, 0, 2, 2);
        c1201d1Builder.i("BN", 3, 2, 1, 0, 2, 2);
        c1201d1Builder.i("BO", 1, 2, 4, 2, 2, 2);
        c1201d1Builder.i("BQ", 1, 2, 1, 2, 2, 2);
        c1201d1Builder.i("BR", 2, 4, 3, 2, 2, 2);
        c1201d1Builder.i("BS", 2, 2, 1, 3, 2, 2);
        c1201d1Builder.i("BT", 3, 0, 3, 2, 2, 2);
        c1201d1Builder.i("BW", 3, 4, 1, 1, 2, 2);
        c1201d1Builder.i("BY", 1, 1, 1, 2, 2, 2);
        c1201d1Builder.i("BZ", 2, 2, 2, 2, 2, 2);
        c1201d1Builder.i("CA", 0, 3, 1, 2, 4, 2);
        c1201d1Builder.i("CD", 4, 2, 2, 1, 2, 2);
        c1201d1Builder.i("CF", 4, 2, 3, 2, 2, 2);
        c1201d1Builder.i("CG", 3, 4, 2, 2, 2, 2);
        c1201d1Builder.i("CH", 0, 0, 0, 0, 1, 2);
        c1201d1Builder.i("CI", 3, 3, 3, 3, 2, 2);
        c1201d1Builder.i("CK", 2, 2, 3, 0, 2, 2);
        c1201d1Builder.i("CL", 1, 1, 2, 2, 2, 2);
        c1201d1Builder.i("CM", 3, 4, 3, 2, 2, 2);
        c1201d1Builder.i("CN", 2, 2, 2, 1, 3, 2);
        c1201d1Builder.i("CO", 2, 3, 4, 2, 2, 2);
        c1201d1Builder.i("CR", 2, 3, 4, 4, 2, 2);
        c1201d1Builder.i("CU", 4, 4, 2, 2, 2, 2);
        c1201d1Builder.i("CV", 2, 3, 1, 0, 2, 2);
        c1201d1Builder.i("CW", 1, 2, 0, 0, 2, 2);
        c1201d1Builder.i("CY", 1, 1, 0, 0, 2, 2);
        c1201d1Builder.i("CZ", 0, 1, 0, 0, 1, 2);
        c1201d1Builder.i("DE", 0, 0, 1, 1, 0, 2);
        c1201d1Builder.i("DJ", 4, 0, 4, 4, 2, 2);
        c1201d1Builder.i("DK", 0, 0, 1, 0, 0, 2);
        c1201d1Builder.i("DM", 1, 2, 2, 2, 2, 2);
        c1201d1Builder.i("DO", 3, 4, 4, 4, 2, 2);
        c1201d1Builder.i("DZ", 3, 3, 4, 4, 2, 4);
        c1201d1Builder.i("EC", 2, 4, 3, 1, 2, 2);
        c1201d1Builder.i("EE", 0, 1, 0, 0, 2, 2);
        c1201d1Builder.i("EG", 3, 4, 3, 3, 2, 2);
        c1201d1Builder.i("EH", 2, 2, 2, 2, 2, 2);
        c1201d1Builder.i("ER", 4, 2, 2, 2, 2, 2);
        c1201d1Builder.i("ES", 0, 1, 1, 1, 2, 2);
        c1201d1Builder.i("ET", 4, 4, 4, 1, 2, 2);
        c1201d1Builder.i("FI", 0, 0, 0, 0, 0, 2);
        c1201d1Builder.i("FJ", 3, 0, 2, 3, 2, 2);
        c1201d1Builder.i("FK", 4, 2, 2, 2, 2, 2);
        c1201d1Builder.i("FM", 3, 2, 4, 4, 2, 2);
        c1201d1Builder.i("FO", 1, 2, 0, 1, 2, 2);
        c1201d1Builder.i("FR", 1, 1, 2, 0, 1, 2);
        c1201d1Builder.i("GA", 3, 4, 1, 1, 2, 2);
        c1201d1Builder.i("GB", 0, 0, 1, 1, 1, 2);
        c1201d1Builder.i("GD", 1, 2, 2, 2, 2, 2);
        c1201d1Builder.i("GE", 1, 1, 1, 2, 2, 2);
        c1201d1Builder.i("GF", 2, 2, 2, 3, 2, 2);
        c1201d1Builder.i("GG", 1, 2, 0, 0, 2, 2);
        c1201d1Builder.i("GH", 3, 1, 3, 2, 2, 2);
        c1201d1Builder.i("GI", 0, 2, 0, 0, 2, 2);
        c1201d1Builder.i("GL", 1, 2, 0, 0, 2, 2);
        c1201d1Builder.i("GM", 4, 3, 2, 4, 2, 2);
        c1201d1Builder.i("GN", 4, 3, 4, 2, 2, 2);
        c1201d1Builder.i("GP", 2, 1, 2, 3, 2, 2);
        c1201d1Builder.i("GQ", 4, 2, 2, 4, 2, 2);
        c1201d1Builder.i("GR", 1, 2, 0, 0, 2, 2);
        c1201d1Builder.i("GT", 3, 2, 3, 1, 2, 2);
        c1201d1Builder.i("GU", 1, 2, 3, 4, 2, 2);
        c1201d1Builder.i("GW", 4, 4, 4, 4, 2, 2);
        c1201d1Builder.i("GY", 3, 3, 3, 4, 2, 2);
        c1201d1Builder.i("HK", 0, 1, 2, 3, 2, 0);
        c1201d1Builder.i("HN", 3, 1, 3, 3, 2, 2);
        c1201d1Builder.i("HR", 1, 1, 0, 0, 3, 2);
        c1201d1Builder.i("HT", 4, 4, 4, 4, 2, 2);
        c1201d1Builder.i("HU", 0, 0, 0, 0, 0, 2);
        c1201d1Builder.i("ID", 3, 2, 3, 3, 2, 2);
        c1201d1Builder.i("IE", 0, 0, 1, 1, 3, 2);
        c1201d1Builder.i("IL", 1, 0, 2, 3, 4, 2);
        c1201d1Builder.i("IM", 0, 2, 0, 1, 2, 2);
        c1201d1Builder.i("IN", 2, 1, 3, 3, 2, 2);
        c1201d1Builder.i("IO", 4, 2, 2, 4, 2, 2);
        c1201d1Builder.i("IQ", 3, 3, 4, 4, 2, 2);
        c1201d1Builder.i("IR", 3, 2, 3, 2, 2, 2);
        c1201d1Builder.i("IS", 0, 2, 0, 0, 2, 2);
        c1201d1Builder.i("IT", 0, 4, 0, 1, 2, 2);
        c1201d1Builder.i("JE", 2, 2, 1, 2, 2, 2);
        c1201d1Builder.i("JM", 3, 3, 4, 4, 2, 2);
        c1201d1Builder.i("JO", 2, 2, 1, 1, 2, 2);
        c1201d1Builder.i("JP", 0, 0, 0, 0, 2, 1);
        c1201d1Builder.i("KE", 3, 4, 2, 2, 2, 2);
        c1201d1Builder.i("KG", 2, 0, 1, 1, 2, 2);
        c1201d1Builder.i("KH", 1, 0, 4, 3, 2, 2);
        c1201d1Builder.i("KI", 4, 2, 4, 3, 2, 2);
        c1201d1Builder.i("KM", 4, 3, 2, 3, 2, 2);
        c1201d1Builder.i("KN", 1, 2, 2, 2, 2, 2);
        c1201d1Builder.i("KP", 4, 2, 2, 2, 2, 2);
        c1201d1Builder.i("KR", 0, 0, 1, 3, 1, 2);
        c1201d1Builder.i("KW", 1, 3, 1, 1, 1, 2);
        c1201d1Builder.i("KY", 1, 2, 0, 2, 2, 2);
        c1201d1Builder.i("KZ", 2, 2, 2, 3, 2, 2);
        c1201d1Builder.i("LA", 1, 2, 1, 1, 2, 2);
        c1201d1Builder.i("LB", 3, 2, 0, 0, 2, 2);
        c1201d1Builder.i("LC", 1, 2, 0, 0, 2, 2);
        c1201d1Builder.i("LI", 0, 2, 2, 2, 2, 2);
        c1201d1Builder.i("LK", 2, 0, 2, 3, 2, 2);
        c1201d1Builder.i("LR", 3, 4, 4, 3, 2, 2);
        c1201d1Builder.i("LS", 3, 3, 2, 3, 2, 2);
        c1201d1Builder.i("LT", 0, 0, 0, 0, 2, 2);
        c1201d1Builder.i("LU", 1, 0, 1, 1, 2, 2);
        c1201d1Builder.i("LV", 0, 0, 0, 0, 2, 2);
        c1201d1Builder.i("LY", 4, 2, 4, 3, 2, 2);
        c1201d1Builder.i("MA", 3, 2, 2, 1, 2, 2);
        c1201d1Builder.i("MC", 0, 2, 0, 0, 2, 2);
        c1201d1Builder.i("MD", 1, 2, 0, 0, 2, 2);
        c1201d1Builder.i("ME", 1, 2, 0, 1, 2, 2);
        c1201d1Builder.i("MF", 2, 2, 1, 1, 2, 2);
        c1201d1Builder.i("MG", 3, 4, 2, 2, 2, 2);
        c1201d1Builder.i("MH", 4, 2, 2, 4, 2, 2);
        c1201d1Builder.i("MK", 1, 1, 0, 0, 2, 2);
        c1201d1Builder.i("ML", 4, 4, 2, 2, 2, 2);
        c1201d1Builder.i("MM", 2, 3, 3, 3, 2, 2);
        c1201d1Builder.i("MN", 2, 4, 2, 2, 2, 2);
        c1201d1Builder.i("MO", 0, 2, 4, 4, 2, 2);
        c1201d1Builder.i("MP", 0, 2, 2, 2, 2, 2);
        c1201d1Builder.i("MQ", 2, 2, 2, 3, 2, 2);
        c1201d1Builder.i("MR", 3, 0, 4, 3, 2, 2);
        c1201d1Builder.i("MS", 1, 2, 2, 2, 2, 2);
        c1201d1Builder.i("MT", 0, 2, 0, 0, 2, 2);
        c1201d1Builder.i("MU", 2, 1, 1, 2, 2, 2);
        c1201d1Builder.i("MV", 4, 3, 2, 4, 2, 2);
        c1201d1Builder.i("MW", 4, 2, 1, 0, 2, 2);
        c1201d1Builder.i("MX", 2, 4, 4, 4, 4, 2);
        c1201d1Builder.i("MY", 1, 0, 3, 2, 2, 2);
        c1201d1Builder.i("MZ", 3, 3, 2, 1, 2, 2);
        c1201d1Builder.i("NA", 4, 3, 3, 2, 2, 2);
        c1201d1Builder.i("NC", 3, 0, 4, 4, 2, 2);
        c1201d1Builder.i("NE", 4, 4, 4, 4, 2, 2);
        c1201d1Builder.i("NF", 2, 2, 2, 2, 2, 2);
        c1201d1Builder.i("NG", 3, 3, 2, 3, 2, 2);
        c1201d1Builder.i("NI", 2, 1, 4, 4, 2, 2);
        c1201d1Builder.i("NL", 0, 2, 3, 2, 0, 2);
        c1201d1Builder.i("NO", 0, 1, 2, 0, 0, 2);
        c1201d1Builder.i("NP", 2, 0, 4, 2, 2, 2);
        c1201d1Builder.i("NR", 3, 2, 3, 1, 2, 2);
        c1201d1Builder.i("NU", 4, 2, 2, 2, 2, 2);
        c1201d1Builder.i("NZ", 0, 2, 1, 2, 4, 2);
        c1201d1Builder.i("OM", 2, 2, 1, 3, 3, 2);
        c1201d1Builder.i("PA", 1, 3, 3, 3, 2, 2);
        c1201d1Builder.i("PE", 2, 3, 4, 4, 2, 2);
        c1201d1Builder.i("PF", 2, 2, 2, 1, 2, 2);
        c1201d1Builder.i("PG", 4, 4, 3, 2, 2, 2);
        c1201d1Builder.i("PH", 2, 1, 3, 3, 3, 2);
        c1201d1Builder.i("PK", 3, 2, 3, 3, 2, 2);
        c1201d1Builder.i("PL", 1, 0, 1, 2, 3, 2);
        c1201d1Builder.i("PM", 0, 2, 2, 2, 2, 2);
        c1201d1Builder.i("PR", 2, 1, 2, 2, 4, 3);
        c1201d1Builder.i("PS", 3, 3, 2, 2, 2, 2);
        c1201d1Builder.i("PT", 0, 1, 1, 0, 2, 2);
        c1201d1Builder.i("PW", 1, 2, 4, 1, 2, 2);
        c1201d1Builder.i("PY", 2, 0, 3, 2, 2, 2);
        c1201d1Builder.i("QA", 2, 3, 1, 2, 3, 2);
        c1201d1Builder.i("RE", 1, 0, 2, 2, 2, 2);
        c1201d1Builder.i("RO", 0, 1, 0, 1, 0, 2);
        c1201d1Builder.i("RS", 1, 2, 0, 0, 2, 2);
        c1201d1Builder.i("RU", 0, 1, 0, 1, 4, 2);
        c1201d1Builder.i("RW", 3, 3, 3, 1, 2, 2);
        c1201d1Builder.i("SA", 2, 2, 2, 1, 1, 2);
        c1201d1Builder.i("SB", 4, 2, 3, 2, 2, 2);
        c1201d1Builder.i("SC", 4, 2, 1, 3, 2, 2);
        c1201d1Builder.i("SD", 4, 4, 4, 4, 2, 2);
        c1201d1Builder.i("SE", 0, 0, 0, 0, 0, 2);
        c1201d1Builder.i("SG", 1, 0, 1, 2, 3, 2);
        c1201d1Builder.i("SH", 4, 2, 2, 2, 2, 2);
        c1201d1Builder.i("SI", 0, 0, 0, 0, 2, 2);
        c1201d1Builder.i("SJ", 2, 2, 2, 2, 2, 2);
        c1201d1Builder.i("SK", 0, 1, 0, 0, 2, 2);
        c1201d1Builder.i("SL", 4, 3, 4, 0, 2, 2);
        c1201d1Builder.i("SM", 0, 2, 2, 2, 2, 2);
        c1201d1Builder.i("SN", 4, 4, 4, 4, 2, 2);
        c1201d1Builder.i("SO", 3, 3, 3, 4, 2, 2);
        c1201d1Builder.i("SR", 3, 2, 2, 2, 2, 2);
        c1201d1Builder.i("SS", 4, 4, 3, 3, 2, 2);
        c1201d1Builder.i("ST", 2, 2, 1, 2, 2, 2);
        c1201d1Builder.i("SV", 2, 1, 4, 3, 2, 2);
        c1201d1Builder.i("SX", 2, 2, 1, 0, 2, 2);
        c1201d1Builder.i("SY", 4, 3, 3, 2, 2, 2);
        c1201d1Builder.i("SZ", 3, 3, 2, 4, 2, 2);
        c1201d1Builder.i("TC", 2, 2, 2, 0, 2, 2);
        c1201d1Builder.i("TD", 4, 3, 4, 4, 2, 2);
        c1201d1Builder.i("TG", 3, 2, 2, 4, 2, 2);
        c1201d1Builder.i("TH", 0, 3, 2, 3, 2, 2);
        c1201d1Builder.i("TJ", 4, 4, 4, 4, 2, 2);
        c1201d1Builder.i("TL", 4, 0, 4, 4, 2, 2);
        c1201d1Builder.i("TM", 4, 2, 4, 3, 2, 2);
        c1201d1Builder.i("TN", 2, 1, 1, 2, 2, 2);
        c1201d1Builder.i("TO", 3, 3, 4, 3, 2, 2);
        c1201d1Builder.i("TR", 1, 2, 1, 1, 2, 2);
        c1201d1Builder.i("TT", 1, 4, 0, 1, 2, 2);
        c1201d1Builder.i("TV", 3, 2, 2, 4, 2, 2);
        c1201d1Builder.i("TW", 0, 0, 0, 0, 1, 0);
        c1201d1Builder.i("TZ", 3, 3, 3, 2, 2, 2);
        c1201d1Builder.i("UA", 0, 3, 1, 1, 2, 2);
        c1201d1Builder.i("UG", 3, 2, 3, 3, 2, 2);
        c1201d1Builder.i("US", 1, 1, 2, 2, 4, 2);
        c1201d1Builder.i("UY", 2, 2, 1, 1, 2, 2);
        c1201d1Builder.i("UZ", 2, 1, 3, 4, 2, 2);
        c1201d1Builder.i("VC", 1, 2, 2, 2, 2, 2);
        c1201d1Builder.i("VE", 4, 4, 4, 4, 2, 2);
        c1201d1Builder.i("VG", 2, 2, 1, 1, 2, 2);
        c1201d1Builder.i("VI", 1, 2, 1, 2, 2, 2);
        c1201d1Builder.i("VN", 0, 1, 3, 4, 2, 2);
        c1201d1Builder.i("VU", 4, 0, 3, 1, 2, 2);
        c1201d1Builder.i("WF", 4, 2, 2, 4, 2, 2);
        c1201d1Builder.i("WS", 3, 1, 3, 1, 2, 2);
        c1201d1Builder.i("XK", 0, 1, 1, 0, 2, 2);
        c1201d1Builder.i("YE", 4, 4, 4, 3, 2, 2);
        c1201d1Builder.i("YT", 4, 2, 2, 3, 2, 2);
        c1201d1Builder.i("ZA", 3, 3, 2, 1, 2, 2);
        c1201d1Builder.i("ZM", 3, 2, 3, 3, 2, 2);
        c1201d1Builder.i("ZW", 3, 2, 4, 3, 2, 2);
        f260n = c1201d1Builder.g();
        f261o = ImmutableList.of(6200000L, 3900000L, 2300000L, 1300000L, 620000L);
        f262p = ImmutableList.of(248000L, 160000L, 142000L, 127000L, 113000L);
        f263q = ImmutableList.of(2200000L, 1300000L, 950000L, 760000L, 520000L);
        f264r = ImmutableList.of(4400000L, 2300000L, 1500000L, 1100000L, 640000L);
        f265s = ImmutableList.of(10000000L, 7200000L, 5000000L, 2700000L, 1600000L);
        f266t = ImmutableList.of(2600000L, 2200000L, 2000000L, 1500000L, 470000L);
    }

    public p(Context context, Map map, int i3, C4.A a2, boolean z10) {
        C4.u uVar;
        int i10;
        this.f268a = ImmutableMap.copyOf(map);
        this.c = new C4.y(i3);
        this.f270d = a2;
        this.f271e = z10;
        if (context == null) {
            this.f275i = 0;
            this.f276l = a(0);
            return;
        }
        synchronized (C4.u.class) {
            try {
                if (C4.u.f635f == null) {
                    C4.u.f635f = new C4.u(context);
                }
                uVar = C4.u.f635f;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (uVar.f639d) {
            i10 = uVar.c;
        }
        this.f275i = i10;
        this.f276l = a(i10);
        o oVar = new o(this);
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = (CopyOnWriteArrayList) uVar.f640e;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            if (weakReference.get() == null) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        copyOnWriteArrayList.add(new WeakReference(oVar));
        ((Handler) uVar.f638b).post(new A0.a(1, uVar, oVar));
    }

    public final long a(int i3) {
        Integer numValueOf = Integer.valueOf(i3);
        ImmutableMap immutableMap = this.f268a;
        Long l3 = (Long) immutableMap.get(numValueOf);
        if (l3 == null) {
            l3 = (Long) immutableMap.get(0);
        }
        if (l3 == null) {
            l3 = 1000000L;
        }
        return l3.longValue();
    }

    public final void b(int i3, long j, long j2) {
        int i10;
        long j3;
        long j9;
        if (i3 == 0 && j == 0 && j2 == this.f277m) {
            return;
        }
        this.f277m = j2;
        for (C0164d c0164d : (CopyOnWriteArrayList) this.f269b.f234b) {
            if (c0164d.c) {
                i10 = i3;
                j3 = j;
                j9 = j2;
            } else {
                i10 = i3;
                j3 = j;
                j9 = j2;
                c0164d.f231a.post(new RunnableC0163c(c0164d, i10, j3, j9));
            }
            i3 = i10;
            j = j3;
            j2 = j9;
        }
    }
}
