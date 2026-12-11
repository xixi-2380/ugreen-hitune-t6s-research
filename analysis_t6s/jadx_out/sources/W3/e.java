package W3;

import B4.r;
import C4.AbstractC0166a;
import C4.G;
import C4.n;
import C4.q;
import C4.w;
import N3.AbstractC0236a;
import R3.g;
import R3.j;
import R3.k;
import R3.l;
import R3.m;
import R3.s;
import R3.u;
import R3.v;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.google.android.exoplayer2.AbstractC1137f;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import com.google.common.base.h;
import com.google.common.collect.ImmutableList;
import com.jieli.jl_rcsp.constant.Command;
import com.luck.picture.lib.config.PictureMimeType;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.dfu.DfuException;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements j {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final byte[] f5497b0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, HttpConstants.COMMA, 48, 48, 48, 32, 45, 45, Mmi.AU_MMI_DEV_SPK_UNMUTE, 32, 48, 48, 58, 48, 48, 58, 48, 48, HttpConstants.COMMA, 48, 48, 48, 10};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final byte[] f5498c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final byte[] f5499d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final UUID f5500e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Map f5501f0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f5502A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f5503B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public n f5504C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public n f5505D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f5506E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f5507F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f5508G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f5509H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f5510I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f5511J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f5512K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int[] f5513L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f5514M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f5515N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f5516O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f5517P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f5518Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f5519R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f5520S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f5521T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f5522U;
    public boolean V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f5523W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f5524X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public byte f5525Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f5526Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f5527a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public l f5528a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f5529b;
    public final SparseArray c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f5531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f5532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f5533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f5534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f5535i;
    public final w j;
    public final w k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final w f5536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f5537m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final w f5538n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ByteBuffer f5539o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f5540p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f5541q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f5542r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f5543s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f5544t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f5545u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5546v;
    public int w;
    public long x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5547y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f5548z;

    static {
        int i3 = G.f575a;
        f5498c0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(h.c);
        f5499d0 = new byte[]{68, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, Mmi.AU_MMI_OUTPUT_INDICATION_1, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, Mmi.AU_MMI_AUDIO_PASS_THROUGH, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, HttpConstants.COMMA, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, HttpConstants.COMMA};
        f5500e0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        D0.c.x(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        D0.c.x(Opcodes.GETFIELD, map, "htc_video_rotA-180", DfuException.ERROR_READ_DEVICE_INFO_ERROR, "htc_video_rotA-270");
        f5501f0 = Collections.unmodifiableMap(map);
    }

    public e() {
        b bVar = new b();
        this.f5541q = -1L;
        this.f5542r = -9223372036854775807L;
        this.f5543s = -9223372036854775807L;
        this.f5544t = -9223372036854775807L;
        this.f5548z = -1L;
        this.f5502A = -1L;
        this.f5503B = -9223372036854775807L;
        this.f5527a = bVar;
        bVar.f5442d = new org.bouncycastle.jcajce.util.a(this, 15);
        this.f5530d = true;
        this.f5529b = new f();
        this.c = new SparseArray();
        this.f5533g = new w(4);
        this.f5534h = new w(ByteBuffer.allocate(4).putInt(-1).array(), 0, (byte) 0);
        this.f5535i = new w(4);
        this.f5531e = new w(AbstractC0166a.c, 0, (byte) 0);
        this.f5532f = new w(4);
        this.j = new w(0, (byte) 0);
        this.k = new w(0, (byte) 0);
        this.f5536l = new w(8);
        this.f5537m = new w(0, (byte) 0);
        this.f5538n = new w(0, (byte) 0);
        this.f5513L = new int[1];
    }

    public static byte[] f(long j, long j2, String str) {
        AbstractC0166a.e(j != -9223372036854775807L);
        int i3 = (int) (j / 3600000000L);
        long j3 = j - (((long) (i3 * 3600)) * 1000000);
        int i10 = (int) (j3 / 60000000);
        long j9 = j3 - (((long) (i10 * 60)) * 1000000);
        int i11 = (int) (j9 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf((int) ((j9 - (((long) i11) * 1000000)) / j2)));
        int i12 = G.f575a;
        return str2.getBytes(h.c);
    }

    @Override // R3.j
    public final void a(l lVar) {
        this.f5528a0 = lVar;
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        this.f5503B = -9223372036854775807L;
        this.f5508G = 0;
        b bVar = this.f5527a;
        bVar.f5443e = 0;
        bVar.f5441b.clear();
        f fVar = bVar.c;
        fVar.f5551b = 0;
        fVar.c = 0;
        f fVar2 = this.f5529b;
        fVar2.f5551b = 0;
        fVar2.c = 0;
        j();
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i3 >= sparseArray.size()) {
                return;
            }
            d dVar = ((c) sparseArray.valueAt(i3)).f5465T;
            if (dVar != null) {
                dVar.f5492b = false;
                dVar.c = 0;
            }
            i3++;
        }
    }

    public final void c(int i3) {
        if (this.f5504C == null || this.f5505D == null) {
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Element ");
            sb2.append(i3);
            sb2.append(" must be in a Cues");
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
    }

    public final void d(int i3) {
        if (this.f5545u != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(43);
        sb2.append("Element ");
        sb2.append(i3);
        sb2.append(" must be in a TrackEntry");
        throw ParserException.createForMalformedContainer(sb2.toString(), null);
    }

    public final void e(c cVar, long j, int i3, int i10, int i11) {
        byte[] bArrF;
        int i12;
        int i13;
        int i14 = i3;
        d dVar = cVar.f5465T;
        if (dVar == null) {
            if ("S_TEXT/UTF8".equals(cVar.f5471b) || "S_TEXT/ASS".equals(cVar.f5471b)) {
                if (this.f5512K > 1) {
                    Log.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.f5510I;
                    if (j2 == -9223372036854775807L) {
                        Log.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = cVar.f5471b;
                        w wVar = this.k;
                        byte[] bArr = wVar.f646b;
                        str.getClass();
                        if (str.equals("S_TEXT/ASS")) {
                            bArrF = f(j2, OkHttpUtils.DEFAULT_MILLISECONDS, "%01d:%02d:%02d:%02d");
                            i12 = 21;
                        } else {
                            if (!str.equals("S_TEXT/UTF8")) {
                                throw new IllegalArgumentException();
                            }
                            bArrF = f(j2, 1000L, "%02d:%02d:%02d,%03d");
                            i12 = 19;
                        }
                        System.arraycopy(bArrF, 0, bArr, i12, bArrF.length);
                        for (int i15 = wVar.c; i15 < wVar.f647d; i15++) {
                            if (wVar.f646b[i15] == 0) {
                                wVar.z(i15);
                                break;
                            }
                        }
                        cVar.f5468X.c(wVar.f647d, wVar);
                        i13 = i10 + wVar.f647d;
                    }
                }
                i13 = i10;
            } else {
                i13 = i10;
            }
            if ((268435456 & i14) != 0) {
                if (this.f5512K > 1) {
                    i14 &= -268435457;
                } else {
                    w wVar2 = this.f5538n;
                    int i16 = wVar2.f647d;
                    cVar.f5468X.c(i16, wVar2);
                    i13 += i16;
                }
            }
            cVar.f5468X.d(j, i14, i13, i11, cVar.j);
        } else if (dVar.f5492b) {
            int i17 = dVar.c;
            int i18 = i17 + 1;
            dVar.c = i18;
            if (i17 == 0) {
                dVar.f5493d = j;
                dVar.f5494e = i14;
                dVar.f5495f = 0;
            }
            int i19 = dVar.f5495f + i10;
            dVar.f5495f = i19;
            dVar.f5496g = i11;
            if (i18 >= 16 && i18 > 0) {
                cVar.f5468X.d(dVar.f5493d, dVar.f5494e, i19, i11, cVar.j);
                dVar.c = 0;
            }
        }
        this.f5507F = true;
    }

    @Override // R3.j
    public final boolean g(k kVar) throws EOFException, InterruptedIOException {
        A.n nVar = new A.n(8);
        w wVar = (w) nVar.c;
        g gVar = (g) kVar;
        long j = gVar.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i3 = (int) j2;
        gVar.d(wVar.f646b, 0, 4, false);
        nVar.f32b = 4;
        for (long jR = wVar.r(); jR != 440786851; jR = ((jR << 8) & (-256)) | ((long) (wVar.f646b[0] & 255))) {
            int i10 = nVar.f32b + 1;
            nVar.f32b = i10;
            if (i10 == i3) {
                return false;
            }
            gVar.d(wVar.f646b, 0, 1, false);
        }
        long jU = nVar.u(gVar);
        long j3 = nVar.f32b;
        if (jU != Long.MIN_VALUE && (j == -1 || j3 + jU < j)) {
            while (true) {
                long j9 = nVar.f32b;
                long j10 = j3 + jU;
                if (j9 < j10) {
                    if (nVar.u(gVar) == Long.MIN_VALUE) {
                        break;
                    }
                    long jU2 = nVar.u(gVar);
                    if (jU2 < 0 || jU2 > 2147483647L) {
                        break;
                    }
                    if (jU2 != 0) {
                        int i11 = (int) jU2;
                        gVar.k(i11, false);
                        nVar.f32b += i11;
                    }
                } else if (j9 == j10) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:226:0x0387  */
    /* JADX WARN: Code duplicated, block: B:503:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:508:0x090d  */
    /* JADX WARN: Code duplicated, block: B:509:0x090f  */
    /* JADX WARN: Code duplicated, block: B:512:0x0926  */
    /* JADX WARN: Code duplicated, block: B:513:0x0934  */
    /* JADX WARN: Code duplicated, block: B:515:0x0940  */
    /* JADX WARN: Code duplicated, block: B:517:0x0944  */
    /* JADX WARN: Code duplicated, block: B:519:0x0949  */
    /* JADX WARN: Code duplicated, block: B:522:0x0951  */
    /* JADX WARN: Code duplicated, block: B:524:0x0956  */
    /* JADX WARN: Code duplicated, block: B:527:0x095b  */
    /* JADX WARN: Code duplicated, block: B:530:0x0969  */
    /* JADX WARN: Code duplicated, block: B:533:0x096f  */
    /* JADX WARN: Code duplicated, block: B:535:0x0975  */
    /* JADX WARN: Code duplicated, block: B:555:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:557:0x0a36  */
    /* JADX WARN: Code duplicated, block: B:560:0x0a3b  */
    /* JADX WARN: Code duplicated, block: B:563:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:566:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:585:0x0aa3  */
    /* JADX WARN: Code duplicated, block: B:587:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:589:0x0ac4  */
    /* JADX WARN: Code duplicated, block: B:603:0x0aeb  */
    /* JADX WARN: Code duplicated, block: B:92:0x01db  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v85, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r0v95, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r6v17, types: [R3.g] */
    @Override // R3.j
    public final int h(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        boolean z10;
        k kVar2;
        int i3;
        boolean z11;
        String str;
        long j;
        ?? r8;
        int i10;
        int iA;
        e eVar;
        boolean z12;
        byte b10;
        byte b11;
        int i11;
        List list;
        int i12;
        List list2;
        Throwable th;
        Pair pair;
        String str2;
        List list3;
        String str3;
        List listOf;
        List list4;
        List listOf2;
        List list5;
        byte[] bArr;
        int i13;
        C1154x c1154x;
        boolean zEquals;
        int i14;
        int i15;
        int i16;
        float f10;
        D4.b bVar;
        String str4;
        int iIntValue;
        int i17;
        byte[] bArr2;
        int i18;
        int i19;
        int i20;
        String str5;
        e eVar2;
        G1.b bVarK;
        List list6;
        s nVar;
        int i21;
        e eVar3 = this;
        eVar3.f5507F = false;
        boolean z13 = true;
        while (z13 && !eVar3.f5507F) {
            b bVar2 = eVar3.f5527a;
            ArrayDeque arrayDeque = bVar2.f5441b;
            f fVar = bVar2.c;
            AbstractC0166a.j(bVar2.f5442d);
            while (true) {
                a aVar = (a) arrayDeque.peek();
                if (aVar == null || ((g) kVar).f4461d < aVar.f5439b) {
                    ?? r3 = 0;
                    if (bVar2.f5443e == 0) {
                        k kVar3 = kVar;
                        int i22 = 4;
                        long jB = fVar.b(kVar3, true, false, 4);
                        if (jB == -2) {
                            byte[] bArr3 = bVar2.f5440a;
                            ((g) kVar3).f4463f = 0;
                            while (true) {
                                r8 = (g) kVar3;
                                r8.d(bArr3, r3, i22, r3);
                                byte b12 = bArr3[r3];
                                int i23 = 0;
                                while (true) {
                                    if (i23 >= 8) {
                                        i10 = -1;
                                    } else if ((f.f5549d[i23] & ((long) b12)) != 0) {
                                        i10 = i23 + 1;
                                    } else {
                                        i23++;
                                    }
                                }
                                if (i10 != -1 && i10 <= 4) {
                                    iA = (int) f.a(i10, bArr3, false);
                                    Object obj = bVar2.f5442d.f36565b;
                                    if (iA == 357149030 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                                    }
                                }
                                r8.m(1);
                                kVar3 = kVar;
                                r3 = 0;
                                i22 = 4;
                            }
                            r8.m(i10);
                            j = iA;
                        } else {
                            j = jB;
                        }
                        z10 = true;
                        if (j == -1) {
                            kVar2 = kVar;
                            z13 = false;
                            z11 = false;
                        } else {
                            bVar2.f5444f = (int) j;
                            bVar2.f5443e = 1;
                        }
                    } else {
                        z10 = true;
                    }
                    kVar2 = kVar;
                    if (bVar2.f5443e == z10) {
                        bVar2.f5445g = fVar.b(kVar2, false, z10, 8);
                        bVar2.f5443e = 2;
                    }
                    org.bouncycastle.jcajce.util.a aVar2 = bVar2.f5442d;
                    int i24 = bVar2.f5444f;
                    Object obj2 = aVar2.f36565b;
                    switch (i24) {
                        case 131:
                        case OptionNumberRegistry.RESERVED_3 /* 136 */:
                        case 155:
                        case Opcodes.IF_ICMPEQ /* 159 */:
                        case Opcodes.ARETURN /* 176 */:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            i3 = 2;
                            break;
                        case 134:
                        case 17026:
                        case 21358:
                        case 2274716:
                            i3 = 3;
                            break;
                        case 160:
                        case 166:
                        case 174:
                        case Opcodes.INVOKESPECIAL /* 183 */:
                        case Opcodes.NEW /* 187 */:
                        case 224:
                        case 225:
                        case 16868:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            i3 = 1;
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            i3 = 4;
                            break;
                        case Opcodes.PUTFIELD /* 181 */:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            i3 = 5;
                            break;
                        default:
                            i3 = 0;
                            break;
                    }
                    if (i3 != 0) {
                        if (i3 == 1) {
                            long j2 = ((g) kVar2).f4461d;
                            arrayDeque.push(new a(i24, bVar2.f5445g + j2));
                            org.bouncycastle.jcajce.util.a aVar3 = bVar2.f5442d;
                            int i25 = bVar2.f5444f;
                            long j3 = bVar2.f5445g;
                            e eVar4 = (e) aVar3.f36565b;
                            AbstractC0166a.j(eVar4.f5528a0);
                            if (i25 != 160) {
                                if (i25 == 174) {
                                    c cVar = new c();
                                    cVar.f5479m = -1;
                                    cVar.f5480n = -1;
                                    cVar.f5481o = -1;
                                    cVar.f5482p = -1;
                                    cVar.f5483q = 0;
                                    cVar.f5484r = -1;
                                    cVar.f5485s = CropImageView.DEFAULT_ASPECT_RATIO;
                                    cVar.f5486t = CropImageView.DEFAULT_ASPECT_RATIO;
                                    cVar.f5487u = CropImageView.DEFAULT_ASPECT_RATIO;
                                    cVar.f5488v = null;
                                    cVar.w = -1;
                                    cVar.x = false;
                                    cVar.f5489y = -1;
                                    cVar.f5490z = -1;
                                    cVar.f5446A = -1;
                                    cVar.f5447B = 1000;
                                    cVar.f5448C = 200;
                                    cVar.f5449D = -1.0f;
                                    cVar.f5450E = -1.0f;
                                    cVar.f5451F = -1.0f;
                                    cVar.f5452G = -1.0f;
                                    cVar.f5453H = -1.0f;
                                    cVar.f5454I = -1.0f;
                                    cVar.f5455J = -1.0f;
                                    cVar.f5456K = -1.0f;
                                    cVar.f5457L = -1.0f;
                                    cVar.f5458M = -1.0f;
                                    cVar.f5460O = 1;
                                    cVar.f5461P = -1;
                                    cVar.f5462Q = 8000;
                                    cVar.f5463R = 0L;
                                    cVar.f5464S = 0L;
                                    cVar.V = true;
                                    cVar.f5467W = "eng";
                                    eVar4.f5545u = cVar;
                                } else if (i25 == 187) {
                                    z11 = false;
                                    eVar4.f5506E = false;
                                } else if (i25 == 19899) {
                                    eVar4.w = -1;
                                    eVar4.x = -1L;
                                } else if (i25 == 20533) {
                                    eVar4.d(i25);
                                    eVar4.f5545u.f5476h = true;
                                } else if (i25 == 21968) {
                                    eVar4.d(i25);
                                    eVar4.f5545u.x = true;
                                } else if (i25 == 408125543) {
                                    long j9 = eVar4.f5541q;
                                    if (j9 != -1 && j9 != j2) {
                                        throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", null);
                                    }
                                    eVar4.f5541q = j2;
                                    eVar4.f5540p = j3;
                                } else if (i25 == 475249515) {
                                    eVar4.f5504C = new n();
                                    eVar4.f5505D = new n();
                                } else if (i25 == 524531317 && !eVar4.f5546v) {
                                    if (!eVar4.f5530d || eVar4.f5548z == -1) {
                                        eVar4.f5528a0.l(new R3.n(eVar4.f5544t));
                                        eVar4.f5546v = true;
                                    } else {
                                        eVar4.f5547y = true;
                                    }
                                }
                                z11 = false;
                            } else {
                                z11 = false;
                                eVar4.f5518Q = false;
                            }
                            bVar2.f5443e = z11 ? 1 : 0;
                        } else if (i3 == 2) {
                            long j10 = bVar2.f5445g;
                            if (j10 > 8) {
                                StringBuilder sb2 = new StringBuilder(42);
                                sb2.append("Invalid integer size: ");
                                sb2.append(j10);
                                throw ParserException.createForMalformedContainer(sb2.toString(), null);
                            }
                            aVar2.I(i24, bVar2.a(kVar2, (int) j10));
                            z11 = false;
                            bVar2.f5443e = 0;
                        } else if (i3 == 3) {
                            long j11 = bVar2.f5445g;
                            if (j11 > 2147483647L) {
                                StringBuilder sb3 = new StringBuilder(41);
                                sb3.append("String element size: ");
                                sb3.append(j11);
                                throw ParserException.createForMalformedContainer(sb3.toString(), null);
                            }
                            int i26 = (int) j11;
                            if (i26 == 0) {
                                str = "";
                            } else {
                                byte[] bArr4 = new byte[i26];
                                ((g) kVar2).g(bArr4, 0, i26, false);
                                while (i26 > 0 && bArr4[i26 - 1] == 0) {
                                    i26--;
                                }
                                str = new String(bArr4, 0, i26);
                            }
                            e eVar5 = (e) aVar2.f36565b;
                            if (i24 == 134) {
                                eVar5.d(i24);
                                eVar5.f5545u.f5471b = str;
                            } else if (i24 != 17026) {
                                if (i24 == 21358) {
                                    eVar5.d(i24);
                                    eVar5.f5545u.f5470a = str;
                                } else if (i24 == 2274716) {
                                    eVar5.d(i24);
                                    eVar5.f5545u.f5467W = str;
                                }
                            } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                                StringBuilder sb4 = new StringBuilder(str.length() + 22);
                                sb4.append("DocType ");
                                sb4.append(str);
                                sb4.append(" not supported");
                                throw ParserException.createForMalformedContainer(sb4.toString(), null);
                            }
                            z11 = false;
                            bVar2.f5443e = 0;
                        } else if (i3 == 4) {
                            aVar2.A(i24, (int) bVar2.f5445g, kVar2);
                            z11 = false;
                            bVar2.f5443e = 0;
                        } else {
                            if (i3 != 5) {
                                StringBuilder sb5 = new StringBuilder(32);
                                sb5.append("Invalid element type ");
                                sb5.append(i3);
                                throw ParserException.createForMalformedContainer(sb5.toString(), null);
                            }
                            long j12 = bVar2.f5445g;
                            if (j12 != 4 && j12 != 8) {
                                StringBuilder sb6 = new StringBuilder(40);
                                sb6.append("Invalid float size: ");
                                sb6.append(j12);
                                throw ParserException.createForMalformedContainer(sb6.toString(), null);
                            }
                            int i27 = (int) j12;
                            long jA = bVar2.a(kVar2, i27);
                            double dIntBitsToFloat = i27 == 4 ? Float.intBitsToFloat((int) jA) : Double.longBitsToDouble(jA);
                            e eVar6 = (e) aVar2.f36565b;
                            if (i24 == 181) {
                                eVar6.d(i24);
                                eVar6.f5545u.f5462Q = (int) dIntBitsToFloat;
                            } else if (i24 != 17545) {
                                switch (i24) {
                                    case 21969:
                                        eVar6.d(i24);
                                        eVar6.f5545u.f5449D = (float) dIntBitsToFloat;
                                        break;
                                    case 21970:
                                        eVar6.d(i24);
                                        eVar6.f5545u.f5450E = (float) dIntBitsToFloat;
                                        break;
                                    case 21971:
                                        eVar6.d(i24);
                                        eVar6.f5545u.f5451F = (float) dIntBitsToFloat;
                                        break;
                                    case 21972:
                                        eVar6.d(i24);
                                        eVar6.f5545u.f5452G = (float) dIntBitsToFloat;
                                        break;
                                    case 21973:
                                        eVar6.d(i24);
                                        eVar6.f5545u.f5453H = (float) dIntBitsToFloat;
                                        break;
                                    case 21974:
                                        eVar6.d(i24);
                                        eVar6.f5545u.f5454I = (float) dIntBitsToFloat;
                                        break;
                                    case 21975:
                                        eVar6.d(i24);
                                        eVar6.f5545u.f5455J = (float) dIntBitsToFloat;
                                        break;
                                    case 21976:
                                        eVar6.d(i24);
                                        eVar6.f5545u.f5456K = (float) dIntBitsToFloat;
                                        break;
                                    case 21977:
                                        eVar6.d(i24);
                                        eVar6.f5545u.f5457L = (float) dIntBitsToFloat;
                                        break;
                                    case 21978:
                                        eVar6.d(i24);
                                        eVar6.f5545u.f5458M = (float) dIntBitsToFloat;
                                        break;
                                    default:
                                        switch (i24) {
                                            case 30323:
                                                eVar6.d(i24);
                                                eVar6.f5545u.f5485s = (float) dIntBitsToFloat;
                                                break;
                                            case 30324:
                                                eVar6.d(i24);
                                                eVar6.f5545u.f5486t = (float) dIntBitsToFloat;
                                                break;
                                            case 30325:
                                                eVar6.d(i24);
                                                eVar6.f5545u.f5487u = (float) dIntBitsToFloat;
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                eVar6.f5543s = (long) dIntBitsToFloat;
                            }
                            z11 = false;
                            bVar2.f5443e = 0;
                        }
                        z13 = true;
                    } else {
                        ((g) kVar2).m((int) bVar2.f5445g);
                        bVar2.f5443e = 0;
                    }
                } else {
                    org.bouncycastle.jcajce.util.a aVar4 = bVar2.f5442d;
                    int i28 = ((a) arrayDeque.pop()).f5438a;
                    e eVar7 = (e) aVar4.f36565b;
                    SparseArray sparseArray = eVar7.c;
                    AbstractC0166a.j(eVar7.f5528a0);
                    if (i28 == 160) {
                        if (eVar7.f5508G == 2) {
                            int i29 = 0;
                            for (int i30 = 0; i30 < eVar7.f5512K; i30++) {
                                i29 += eVar7.f5513L[i30];
                            }
                            c cVar2 = (c) sparseArray.get(eVar7.f5514M);
                            cVar2.f5468X.getClass();
                            int i31 = 0;
                            while (i31 < eVar7.f5512K) {
                                long j13 = eVar7.f5509H + ((long) ((cVar2.f5473e * i31) / 1000));
                                int i32 = eVar7.f5516O;
                                if (i31 == 0 && !eVar7.f5518Q) {
                                    i32 |= 1;
                                }
                                int i33 = eVar7.f5513L[i31];
                                int i34 = i29 - i33;
                                eVar7.e(cVar2, j13, i32, i33, i34);
                                i31++;
                                i29 = i34;
                            }
                            z12 = false;
                            eVar7.f5508G = 0;
                        }
                        z11 = z12;
                        z13 = true;
                        kVar2 = kVar;
                    } else if (i28 == 174) {
                        c cVar3 = eVar7.f5545u;
                        AbstractC0166a.j(cVar3);
                        String str6 = cVar3.f5471b;
                        if (str6 == null) {
                            throw ParserException.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
                        }
                        switch (str6.hashCode()) {
                            case -2095576542:
                                if (str6.equals("V_MPEG4/ISO/AP")) {
                                    b10 = 0;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -2095575984:
                                if (str6.equals("V_MPEG4/ISO/SP")) {
                                    b10 = 1;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -1985379776:
                                if (str6.equals("A_MS/ACM")) {
                                    b10 = 2;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -1784763192:
                                if (str6.equals("A_TRUEHD")) {
                                    b10 = 3;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -1730367663:
                                if (str6.equals("A_VORBIS")) {
                                    b10 = 4;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -1482641358:
                                if (str6.equals("A_MPEG/L2")) {
                                    b10 = 5;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -1482641357:
                                if (str6.equals("A_MPEG/L3")) {
                                    b10 = 6;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -1373388978:
                                if (str6.equals("V_MS/VFW/FOURCC")) {
                                    b10 = 7;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -933872740:
                                if (str6.equals("S_DVBSUB")) {
                                    b10 = 8;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -538363189:
                                if (str6.equals("V_MPEG4/ISO/ASP")) {
                                    b10 = 9;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -538363109:
                                if (str6.equals("V_MPEG4/ISO/AVC")) {
                                    b10 = 10;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -425012669:
                                if (str6.equals("S_VOBSUB")) {
                                    b10 = 11;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case -356037306:
                                if (str6.equals("A_DTS/LOSSLESS")) {
                                    b10 = 12;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 62923557:
                                if (str6.equals("A_AAC")) {
                                    b10 = 13;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 62923603:
                                if (str6.equals("A_AC3")) {
                                    b10 = 14;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 62927045:
                                if (str6.equals("A_DTS")) {
                                    b10 = 15;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 82318131:
                                if (str6.equals("V_AV1")) {
                                    b10 = 16;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 82338133:
                                if (str6.equals("V_VP8")) {
                                    b10 = 17;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 82338134:
                                if (str6.equals("V_VP9")) {
                                    b10 = 18;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 99146302:
                                if (str6.equals("S_HDMV/PGS")) {
                                    b10 = 19;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 444813526:
                                if (str6.equals("V_THEORA")) {
                                    b10 = 20;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 542569478:
                                if (str6.equals("A_DTS/EXPRESS")) {
                                    b10 = 21;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 635596514:
                                if (str6.equals("A_PCM/FLOAT/IEEE")) {
                                    b10 = 22;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 725948237:
                                if (str6.equals("A_PCM/INT/BIG")) {
                                    b10 = BinaryMemcacheOpcodes.QUITQ;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 725957860:
                                if (str6.equals("A_PCM/INT/LIT")) {
                                    b10 = BinaryMemcacheOpcodes.FLUSHQ;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 738597099:
                                if (str6.equals("S_TEXT/ASS")) {
                                    b10 = BinaryMemcacheOpcodes.APPENDQ;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 855502857:
                                if (str6.equals("V_MPEGH/ISO/HEVC")) {
                                    b10 = BinaryMemcacheOpcodes.PREPENDQ;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 1422270023:
                                if (str6.equals("S_TEXT/UTF8")) {
                                    b10 = 27;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 1809237540:
                                if (str6.equals("V_MPEG2")) {
                                    b10 = BinaryMemcacheOpcodes.TOUCH;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 1950749482:
                                if (str6.equals("A_EAC3")) {
                                    b10 = BinaryMemcacheOpcodes.GAT;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 1950789798:
                                if (str6.equals("A_FLAC")) {
                                    b10 = BinaryMemcacheOpcodes.GATQ;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            case 1951062397:
                                if (str6.equals("A_OPUS")) {
                                    b10 = 31;
                                } else {
                                    b10 = -1;
                                }
                                break;
                            default:
                                b10 = -1;
                                break;
                        }
                        switch (b10) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                                l lVar = eVar7.f5528a0;
                                int i35 = cVar3.c;
                                switch (str6) {
                                    case "V_MPEG4/ISO/AP":
                                        b11 = 0;
                                        break;
                                    case "V_MPEG4/ISO/SP":
                                        b11 = 1;
                                        break;
                                    case "A_MS/ACM":
                                        b11 = 2;
                                        break;
                                    case "A_TRUEHD":
                                        b11 = 3;
                                        break;
                                    case "A_VORBIS":
                                        b11 = 4;
                                        break;
                                    case "A_MPEG/L2":
                                        b11 = 5;
                                        break;
                                    case "A_MPEG/L3":
                                        b11 = 6;
                                        break;
                                    case "V_MS/VFW/FOURCC":
                                        b11 = 7;
                                        break;
                                    case "S_DVBSUB":
                                        b11 = 8;
                                        break;
                                    case "V_MPEG4/ISO/ASP":
                                        b11 = 9;
                                        break;
                                    case "V_MPEG4/ISO/AVC":
                                        b11 = 10;
                                        break;
                                    case "S_VOBSUB":
                                        b11 = 11;
                                        break;
                                    case "A_DTS/LOSSLESS":
                                        b11 = 12;
                                        break;
                                    case "A_AAC":
                                        b11 = 13;
                                        break;
                                    case "A_AC3":
                                        b11 = 14;
                                        break;
                                    case "A_DTS":
                                        b11 = 15;
                                        break;
                                    case "V_AV1":
                                        b11 = 16;
                                        break;
                                    case "V_VP8":
                                        b11 = 17;
                                        break;
                                    case "V_VP9":
                                        b11 = 18;
                                        break;
                                    case "S_HDMV/PGS":
                                        b11 = 19;
                                        break;
                                    case "V_THEORA":
                                        b11 = 20;
                                        break;
                                    case "A_DTS/EXPRESS":
                                        b11 = 21;
                                        break;
                                    case "A_PCM/FLOAT/IEEE":
                                        b11 = 22;
                                        break;
                                    case "A_PCM/INT/BIG":
                                        b11 = BinaryMemcacheOpcodes.QUITQ;
                                        break;
                                    case "A_PCM/INT/LIT":
                                        b11 = BinaryMemcacheOpcodes.FLUSHQ;
                                        break;
                                    case "S_TEXT/ASS":
                                        b11 = BinaryMemcacheOpcodes.APPENDQ;
                                        break;
                                    case "V_MPEGH/ISO/HEVC":
                                        b11 = BinaryMemcacheOpcodes.PREPENDQ;
                                        break;
                                    case "S_TEXT/UTF8":
                                        b11 = 27;
                                        break;
                                    case "V_MPEG2":
                                        b11 = BinaryMemcacheOpcodes.TOUCH;
                                        break;
                                    case "A_EAC3":
                                        b11 = BinaryMemcacheOpcodes.GAT;
                                        break;
                                    case "A_FLAC":
                                        b11 = BinaryMemcacheOpcodes.GATQ;
                                        break;
                                    case "A_OPUS":
                                        b11 = 31;
                                        break;
                                    default:
                                        b11 = -1;
                                        break;
                                }
                                String str7 = "video/x-unknown";
                                ?? r5 = ". Setting mimeType to audio/x-unknown";
                                switch (b11) {
                                    case 0:
                                    case 1:
                                    case 9:
                                        eVar7 = eVar7;
                                        byte[] bArr5 = cVar3.k;
                                        str7 = "video/mp4v-es";
                                        listOf = bArr5 == null ? null : Collections.singletonList(bArr5);
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null && (bVarK = G1.b.k(new w(bArr, 0, (byte) 0))) != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str8 = str3;
                                        boolean z14 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i36 = i13 | (z14 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15 || (i18 = cVar3.f5482p) == i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = (cVar3.f5480n * i16) / (cVar3.f5479m * i18);
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f || cVar3.f5450E == -1.0f || cVar3.f5451F == -1.0f || cVar3.f5452G == -1.0f || cVar3.f5453H == -1.0f || cVar3.f5454I == -1.0f || cVar3.f5455J == -1.0f || cVar3.f5456K == -1.0f || cVar3.f5457L == -1.0f || cVar3.f5458M == -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = new byte[25];
                                                    ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                                                    byteBufferOrder.put((byte) 0);
                                                    byteBufferOrder.putShort((short) ((cVar3.f5449D * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.f5450E * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.f5451F * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.f5452G * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.f5453H * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.f5454I * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.f5455J * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.f5456K * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) (cVar3.f5457L + 0.5f));
                                                    byteBufferOrder.putShort((short) (cVar3.f5458M + 0.5f));
                                                    byteBufferOrder.putShort((short) cVar3.f5447B);
                                                    byteBufferOrder.putShort((short) cVar3.f5448C);
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null && map.containsKey(str4)) {
                                                iIntValue = ((Integer) map.get(cVar3.f5470a)).intValue();
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0 || Float.compare(cVar3.f5485s, CropImageView.DEFAULT_ASPECT_RATIO) != 0 || Float.compare(cVar3.f5486t, CropImageView.DEFAULT_ASPECT_RATIO) != 0) {
                                                i17 = iIntValue;
                                            } else if (Float.compare(cVar3.f5487u, CropImageView.DEFAULT_ASPECT_RATIO) == 0) {
                                                i17 = 0;
                                            } else if (Float.compare(cVar3.f5486t, 90.0f) == 0) {
                                                i17 = 90;
                                            } else if (Float.compare(cVar3.f5486t, -180.0f) == 0 || Float.compare(cVar3.f5486t, 180.0f) == 0) {
                                                i17 = Opcodes.GETFIELD;
                                            } else if (Float.compare(cVar3.f5486t, -90.0f) == 0) {
                                                i17 = DfuException.ERROR_READ_DEVICE_INFO_ERROR;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7) && !"text/x-ssa".equals(str7) && !"application/vobsub".equals(str7) && !"application/pgs".equals(str7) && !"application/dvbsubs".equals(str7)) {
                                                throw ParserException.createForMalformedContainer("Unexpected MIME type.", null);
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null && !map.containsKey(str5)) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i36;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str8;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y = new C1155y(c1154x);
                                        v vVarN = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN;
                                        vVarN.a(c1155y);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 2:
                                        eVar7 = eVar7;
                                        w wVar = new w(cVar3.a(str6), 0, (byte) 0);
                                        try {
                                            int iK = wVar.k();
                                            if (iK != 1) {
                                                if (iK == 65534) {
                                                    wVar.A(24);
                                                    long jL = wVar.l();
                                                    UUID uuid = f5500e0;
                                                    if (jL != uuid.getMostSignificantBits() || wVar.l() != uuid.getLeastSignificantBits()) {
                                                    }
                                                    str7 = "audio/x-unknown";
                                                    listOf = null;
                                                    i11 = -1;
                                                    list = listOf;
                                                    i12 = -1;
                                                    list2 = list;
                                                    str3 = null;
                                                    list5 = list2;
                                                    bArr = cVar3.f5459N;
                                                    if (bArr != null) {
                                                        str3 = (String) bVarK.f2102b;
                                                        str7 = "video/dolby-vision";
                                                    }
                                                    String str9 = str3;
                                                    boolean z15 = cVar3.V;
                                                    if (cVar3.f5466U) {
                                                        i13 = 2;
                                                    } else {
                                                        i13 = 0;
                                                    }
                                                    int i37 = i13 | (z15 ? 1 : 0);
                                                    c1154x = new C1154x();
                                                    zEquals = "audio".equals(q.d(str7));
                                                    Map map2 = f5501f0;
                                                    if (zEquals) {
                                                        c1154x.x = cVar3.f5460O;
                                                        c1154x.f20953y = cVar3.f5462Q;
                                                        c1154x.f20954z = i11;
                                                        i14 = 1;
                                                    } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                                        if (cVar3.f5483q == 0) {
                                                            i19 = cVar3.f5481o;
                                                            i15 = -1;
                                                            if (i19 == -1) {
                                                                i19 = cVar3.f5479m;
                                                            }
                                                            cVar3.f5481o = i19;
                                                            i20 = cVar3.f5482p;
                                                            if (i20 == -1) {
                                                                i20 = cVar3.f5480n;
                                                            }
                                                            cVar3.f5482p = i20;
                                                        } else {
                                                            i15 = -1;
                                                        }
                                                        i16 = cVar3.f5481o;
                                                        if (i16 != i15) {
                                                            f10 = -1.0f;
                                                        } else {
                                                            f10 = -1.0f;
                                                        }
                                                        if (cVar3.x) {
                                                            if (cVar3.f5449D != -1.0f) {
                                                                bArr2 = null;
                                                            } else {
                                                                bArr2 = null;
                                                            }
                                                            bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                                        } else {
                                                            bVar = null;
                                                        }
                                                        str4 = cVar3.f5470a;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (cVar3.f5484r == 0) {
                                                            i17 = iIntValue;
                                                        } else {
                                                            i17 = iIntValue;
                                                        }
                                                        c1154x.f20946p = cVar3.f5479m;
                                                        c1154x.f20947q = cVar3.f5480n;
                                                        c1154x.f20950t = f10;
                                                        c1154x.f20949s = i17;
                                                        c1154x.f20951u = cVar3.f5488v;
                                                        c1154x.f20952v = cVar3.w;
                                                        c1154x.w = bVar;
                                                        i14 = 2;
                                                    } else {
                                                        if ("application/x-subrip".equals(str7)) {
                                                        }
                                                        i14 = 3;
                                                    }
                                                    str5 = cVar3.f5470a;
                                                    if (str5 != null) {
                                                        c1154x.f20935b = cVar3.f5470a;
                                                    }
                                                    c1154x.f20934a = Integer.toString(i35);
                                                    c1154x.k = str7;
                                                    c1154x.f20942l = i12;
                                                    c1154x.c = cVar3.f5467W;
                                                    c1154x.f20936d = i37;
                                                    c1154x.f20943m = list5;
                                                    c1154x.f20940h = str9;
                                                    c1154x.f20944n = cVar3.f5478l;
                                                    C1155y c1155y2 = new C1155y(c1154x);
                                                    v vVarN2 = lVar.n(cVar3.c, i14);
                                                    cVar3.f5468X = vVarN2;
                                                    vVarN2.a(c1155y2);
                                                    sparseArray.put(cVar3.c, cVar3);
                                                    eVar2 = eVar7;
                                                }
                                                Log.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat("audio/x-unknown"));
                                                str7 = "audio/x-unknown";
                                                listOf = null;
                                                i11 = -1;
                                                list = listOf;
                                                i12 = -1;
                                                list2 = list;
                                                str3 = null;
                                                list5 = list2;
                                                bArr = cVar3.f5459N;
                                                if (bArr != null) {
                                                    str3 = (String) bVarK.f2102b;
                                                    str7 = "video/dolby-vision";
                                                }
                                                String str10 = str3;
                                                boolean z16 = cVar3.V;
                                                if (cVar3.f5466U) {
                                                    i13 = 2;
                                                } else {
                                                    i13 = 0;
                                                }
                                                int i38 = i13 | (z16 ? 1 : 0);
                                                c1154x = new C1154x();
                                                zEquals = "audio".equals(q.d(str7));
                                                Map map3 = f5501f0;
                                                if (zEquals) {
                                                    c1154x.x = cVar3.f5460O;
                                                    c1154x.f20953y = cVar3.f5462Q;
                                                    c1154x.f20954z = i11;
                                                    i14 = 1;
                                                } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                                    if (cVar3.f5483q == 0) {
                                                        i19 = cVar3.f5481o;
                                                        i15 = -1;
                                                        if (i19 == -1) {
                                                            i19 = cVar3.f5479m;
                                                        }
                                                        cVar3.f5481o = i19;
                                                        i20 = cVar3.f5482p;
                                                        if (i20 == -1) {
                                                            i20 = cVar3.f5480n;
                                                        }
                                                        cVar3.f5482p = i20;
                                                    } else {
                                                        i15 = -1;
                                                    }
                                                    i16 = cVar3.f5481o;
                                                    if (i16 != i15) {
                                                        f10 = -1.0f;
                                                    } else {
                                                        f10 = -1.0f;
                                                    }
                                                    if (cVar3.x) {
                                                        if (cVar3.f5449D != -1.0f) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = null;
                                                        }
                                                        bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                                    } else {
                                                        bVar = null;
                                                    }
                                                    str4 = cVar3.f5470a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (cVar3.f5484r == 0) {
                                                        i17 = iIntValue;
                                                    } else {
                                                        i17 = iIntValue;
                                                    }
                                                    c1154x.f20946p = cVar3.f5479m;
                                                    c1154x.f20947q = cVar3.f5480n;
                                                    c1154x.f20950t = f10;
                                                    c1154x.f20949s = i17;
                                                    c1154x.f20951u = cVar3.f5488v;
                                                    c1154x.f20952v = cVar3.w;
                                                    c1154x.w = bVar;
                                                    i14 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i14 = 3;
                                                }
                                                str5 = cVar3.f5470a;
                                                if (str5 != null) {
                                                    c1154x.f20935b = cVar3.f5470a;
                                                }
                                                c1154x.f20934a = Integer.toString(i35);
                                                c1154x.k = str7;
                                                c1154x.f20942l = i12;
                                                c1154x.c = cVar3.f5467W;
                                                c1154x.f20936d = i38;
                                                c1154x.f20943m = list5;
                                                c1154x.f20940h = str10;
                                                c1154x.f20944n = cVar3.f5478l;
                                                C1155y c1155y3 = new C1155y(c1154x);
                                                v vVarN3 = lVar.n(cVar3.c, i14);
                                                cVar3.f5468X = vVarN3;
                                                vVarN3.a(c1155y3);
                                                sparseArray.put(cVar3.c, cVar3);
                                                eVar2 = eVar7;
                                                break;
                                            }
                                            int iL = G.l(cVar3.f5461P);
                                            if (iL == 0) {
                                                int i39 = cVar3.f5461P;
                                                StringBuilder sb7 = new StringBuilder(75);
                                                sb7.append("Unsupported PCM bit depth: ");
                                                sb7.append(i39);
                                                sb7.append(". Setting mimeType to audio/x-unknown");
                                                Log.w("MatroskaExtractor", sb7.toString());
                                                str7 = "audio/x-unknown";
                                                listOf = null;
                                                i11 = -1;
                                                list = listOf;
                                            } else {
                                                i11 = iL;
                                                str7 = "audio/raw";
                                                list = null;
                                            }
                                            i12 = -1;
                                            list2 = list;
                                            str3 = null;
                                            list5 = list2;
                                            bArr = cVar3.f5459N;
                                            if (bArr != null) {
                                                str3 = (String) bVarK.f2102b;
                                                str7 = "video/dolby-vision";
                                            }
                                            String str11 = str3;
                                            boolean z17 = cVar3.V;
                                            if (cVar3.f5466U) {
                                                i13 = 2;
                                            } else {
                                                i13 = 0;
                                            }
                                            int i310 = i13 | (z17 ? 1 : 0);
                                            c1154x = new C1154x();
                                            zEquals = "audio".equals(q.d(str7));
                                            Map map4 = f5501f0;
                                            if (zEquals) {
                                                c1154x.x = cVar3.f5460O;
                                                c1154x.f20953y = cVar3.f5462Q;
                                                c1154x.f20954z = i11;
                                                i14 = 1;
                                            } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                                if (cVar3.f5483q == 0) {
                                                    i19 = cVar3.f5481o;
                                                    i15 = -1;
                                                    if (i19 == -1) {
                                                        i19 = cVar3.f5479m;
                                                    }
                                                    cVar3.f5481o = i19;
                                                    i20 = cVar3.f5482p;
                                                    if (i20 == -1) {
                                                        i20 = cVar3.f5480n;
                                                    }
                                                    cVar3.f5482p = i20;
                                                } else {
                                                    i15 = -1;
                                                }
                                                i16 = cVar3.f5481o;
                                                if (i16 != i15) {
                                                    f10 = -1.0f;
                                                } else {
                                                    f10 = -1.0f;
                                                }
                                                if (cVar3.x) {
                                                    if (cVar3.f5449D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                                } else {
                                                    bVar = null;
                                                }
                                                str4 = cVar3.f5470a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (cVar3.f5484r == 0) {
                                                    i17 = iIntValue;
                                                } else {
                                                    i17 = iIntValue;
                                                }
                                                c1154x.f20946p = cVar3.f5479m;
                                                c1154x.f20947q = cVar3.f5480n;
                                                c1154x.f20950t = f10;
                                                c1154x.f20949s = i17;
                                                c1154x.f20951u = cVar3.f5488v;
                                                c1154x.f20952v = cVar3.w;
                                                c1154x.w = bVar;
                                                i14 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i14 = 3;
                                            }
                                            str5 = cVar3.f5470a;
                                            if (str5 != null) {
                                                c1154x.f20935b = cVar3.f5470a;
                                            }
                                            c1154x.f20934a = Integer.toString(i35);
                                            c1154x.k = str7;
                                            c1154x.f20942l = i12;
                                            c1154x.c = cVar3.f5467W;
                                            c1154x.f20936d = i310;
                                            c1154x.f20943m = list5;
                                            c1154x.f20940h = str11;
                                            c1154x.f20944n = cVar3.f5478l;
                                            C1155y c1155y4 = new C1155y(c1154x);
                                            v vVarN4 = lVar.n(cVar3.c, i14);
                                            cVar3.f5468X = vVarN4;
                                            vVarN4.a(c1155y4);
                                            sparseArray.put(cVar3.c, cVar3);
                                            eVar2 = eVar7;
                                        } catch (ArrayIndexOutOfBoundsException unused) {
                                            throw ParserException.createForMalformedContainer("Error parsing MS/ACM codec private", null);
                                        }
                                        break;
                                    case 3:
                                        eVar7 = eVar7;
                                        cVar3.f5465T = new d();
                                        str7 = "audio/true-hd";
                                        listOf = null;
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str12 = str3;
                                        boolean z18 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i311 = i13 | (z18 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map5 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i311;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str12;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y5 = new C1155y(c1154x);
                                        v vVarN5 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN5;
                                        vVarN5.a(c1155y5);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 4:
                                        eVar7 = eVar7;
                                        byte[] bArrA = cVar3.a(str6);
                                        try {
                                            try {
                                                if (bArrA[0] != 2) {
                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                }
                                                int i40 = 0;
                                                int i41 = 1;
                                                while (true) {
                                                    int i42 = bArrA[i41] & 255;
                                                    if (i42 != 255) {
                                                        int i43 = i41 + 1;
                                                        int i44 = i40 + i42;
                                                        int i45 = 0;
                                                        while (true) {
                                                            int i46 = bArrA[i43] & 255;
                                                            if (i46 != 255) {
                                                                int i47 = i43 + 1;
                                                                int i48 = i45 + i46;
                                                                if (bArrA[i47] != 1) {
                                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                                }
                                                                byte[] bArr6 = new byte[i44];
                                                                System.arraycopy(bArrA, i47, bArr6, 0, i44);
                                                                int i49 = i47 + i44;
                                                                if (bArrA[i49] != 3) {
                                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                                }
                                                                int i50 = i49 + i48;
                                                                if (bArrA[i50] != 5) {
                                                                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                                                                }
                                                                byte[] bArr7 = new byte[bArrA.length - i50];
                                                                System.arraycopy(bArrA, i50, bArr7, 0, bArrA.length - i50);
                                                                ArrayList arrayList = new ArrayList(2);
                                                                arrayList.add(bArr6);
                                                                arrayList.add(bArr7);
                                                                str7 = "audio/vorbis";
                                                                i12 = 8192;
                                                                i11 = -1;
                                                                list2 = arrayList;
                                                                str3 = null;
                                                                list5 = list2;
                                                                bArr = cVar3.f5459N;
                                                                if (bArr != null) {
                                                                    str3 = (String) bVarK.f2102b;
                                                                    str7 = "video/dolby-vision";
                                                                }
                                                                String str13 = str3;
                                                                boolean z19 = cVar3.V;
                                                                if (cVar3.f5466U) {
                                                                    i13 = 2;
                                                                } else {
                                                                    i13 = 0;
                                                                }
                                                                int i312 = i13 | (z19 ? 1 : 0);
                                                                c1154x = new C1154x();
                                                                zEquals = "audio".equals(q.d(str7));
                                                                Map map6 = f5501f0;
                                                                if (zEquals) {
                                                                    c1154x.x = cVar3.f5460O;
                                                                    c1154x.f20953y = cVar3.f5462Q;
                                                                    c1154x.f20954z = i11;
                                                                    i14 = 1;
                                                                } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                                                    if (cVar3.f5483q == 0) {
                                                                        i19 = cVar3.f5481o;
                                                                        i15 = -1;
                                                                        if (i19 == -1) {
                                                                            i19 = cVar3.f5479m;
                                                                        }
                                                                        cVar3.f5481o = i19;
                                                                        i20 = cVar3.f5482p;
                                                                        if (i20 == -1) {
                                                                            i20 = cVar3.f5480n;
                                                                        }
                                                                        cVar3.f5482p = i20;
                                                                    } else {
                                                                        i15 = -1;
                                                                    }
                                                                    i16 = cVar3.f5481o;
                                                                    if (i16 != i15) {
                                                                        f10 = -1.0f;
                                                                    } else {
                                                                        f10 = -1.0f;
                                                                    }
                                                                    if (cVar3.x) {
                                                                        if (cVar3.f5449D != -1.0f) {
                                                                            bArr2 = null;
                                                                        } else {
                                                                            bArr2 = null;
                                                                        }
                                                                        bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                                                    } else {
                                                                        bVar = null;
                                                                    }
                                                                    str4 = cVar3.f5470a;
                                                                    if (str4 == null) {
                                                                        iIntValue = -1;
                                                                    } else {
                                                                        iIntValue = -1;
                                                                    }
                                                                    if (cVar3.f5484r == 0) {
                                                                        i17 = iIntValue;
                                                                    } else {
                                                                        i17 = iIntValue;
                                                                    }
                                                                    c1154x.f20946p = cVar3.f5479m;
                                                                    c1154x.f20947q = cVar3.f5480n;
                                                                    c1154x.f20950t = f10;
                                                                    c1154x.f20949s = i17;
                                                                    c1154x.f20951u = cVar3.f5488v;
                                                                    c1154x.f20952v = cVar3.w;
                                                                    c1154x.w = bVar;
                                                                    i14 = 2;
                                                                } else {
                                                                    if ("application/x-subrip".equals(str7)) {
                                                                    }
                                                                    i14 = 3;
                                                                }
                                                                str5 = cVar3.f5470a;
                                                                if (str5 != null) {
                                                                    c1154x.f20935b = cVar3.f5470a;
                                                                }
                                                                c1154x.f20934a = Integer.toString(i35);
                                                                c1154x.k = str7;
                                                                c1154x.f20942l = i12;
                                                                c1154x.c = cVar3.f5467W;
                                                                c1154x.f20936d = i312;
                                                                c1154x.f20943m = list5;
                                                                c1154x.f20940h = str13;
                                                                c1154x.f20944n = cVar3.f5478l;
                                                                C1155y c1155y6 = new C1155y(c1154x);
                                                                v vVarN6 = lVar.n(cVar3.c, i14);
                                                                cVar3.f5468X = vVarN6;
                                                                vVarN6.a(c1155y6);
                                                                sparseArray.put(cVar3.c, cVar3);
                                                                eVar2 = eVar7;
                                                            } else {
                                                                i45 += 255;
                                                                i43++;
                                                            }
                                                        }
                                                    } else {
                                                        i40 += 255;
                                                        i41++;
                                                    }
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", r5);
                                            }
                                        } catch (ArrayIndexOutOfBoundsException unused3) {
                                            r5 = 0;
                                        }
                                        break;
                                    case 5:
                                        str7 = "audio/mpeg-L2";
                                        list2 = null;
                                        i11 = -1;
                                        i12 = 4096;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str14 = str3;
                                        boolean z110 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i313 = i13 | (z110 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map7 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i313;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str14;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y7 = new C1155y(c1154x);
                                        v vVarN7 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN7;
                                        vVarN7.a(c1155y7);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 6:
                                        str7 = "audio/mpeg";
                                        list2 = null;
                                        i11 = -1;
                                        i12 = 4096;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str15 = str3;
                                        boolean z111 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i314 = i13 | (z111 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map8 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i314;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str15;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y8 = new C1155y(c1154x);
                                        v vVarN8 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN8;
                                        vVarN8.a(c1155y8);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 7:
                                        w wVar2 = new w(cVar3.a(str6), 0, (byte) 0);
                                        try {
                                            wVar2.B(16);
                                            long jI = wVar2.i();
                                            if (jI != 1482049860) {
                                                if (jI != 859189832) {
                                                    if (jI == 826496599) {
                                                        int i51 = wVar2.c + 20;
                                                        byte[] bArr8 = wVar2.f646b;
                                                        while (true) {
                                                            if (i51 >= bArr8.length - 4) {
                                                                th = null;
                                                                throw ParserException.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
                                                            }
                                                            if (bArr8[i51] == 0 && bArr8[i51 + 1] == 0 && bArr8[i51 + 2] == 1) {
                                                                if (bArr8[i51 + 3] == 15) {
                                                                    pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr8, i51, bArr8.length)));
                                                                }
                                                            }
                                                            i51++;
                                                            throw ParserException.createForMalformedContainer("Error parsing FourCC private data", th);
                                                        }
                                                    }
                                                    Log.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                    str2 = null;
                                                    pair = new Pair("video/x-unknown", null);
                                                    str7 = (String) pair.first;
                                                    list3 = (List) pair.second;
                                                    str3 = str2;
                                                    i11 = -1;
                                                    i12 = -1;
                                                    list5 = list3;
                                                    bArr = cVar3.f5459N;
                                                    if (bArr != null) {
                                                        str3 = (String) bVarK.f2102b;
                                                        str7 = "video/dolby-vision";
                                                    }
                                                    String str16 = str3;
                                                    boolean z112 = cVar3.V;
                                                    if (cVar3.f5466U) {
                                                        i13 = 2;
                                                    } else {
                                                        i13 = 0;
                                                    }
                                                    int i315 = i13 | (z112 ? 1 : 0);
                                                    c1154x = new C1154x();
                                                    zEquals = "audio".equals(q.d(str7));
                                                    Map map9 = f5501f0;
                                                    if (zEquals) {
                                                        c1154x.x = cVar3.f5460O;
                                                        c1154x.f20953y = cVar3.f5462Q;
                                                        c1154x.f20954z = i11;
                                                        i14 = 1;
                                                    } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                                        if (cVar3.f5483q == 0) {
                                                            i19 = cVar3.f5481o;
                                                            i15 = -1;
                                                            if (i19 == -1) {
                                                                i19 = cVar3.f5479m;
                                                            }
                                                            cVar3.f5481o = i19;
                                                            i20 = cVar3.f5482p;
                                                            if (i20 == -1) {
                                                                i20 = cVar3.f5480n;
                                                            }
                                                            cVar3.f5482p = i20;
                                                        } else {
                                                            i15 = -1;
                                                        }
                                                        i16 = cVar3.f5481o;
                                                        if (i16 != i15) {
                                                            f10 = -1.0f;
                                                        } else {
                                                            f10 = -1.0f;
                                                        }
                                                        if (cVar3.x) {
                                                            if (cVar3.f5449D != -1.0f) {
                                                                bArr2 = null;
                                                            } else {
                                                                bArr2 = null;
                                                            }
                                                            bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                                        } else {
                                                            bVar = null;
                                                        }
                                                        str4 = cVar3.f5470a;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (cVar3.f5484r == 0) {
                                                            i17 = iIntValue;
                                                        } else {
                                                            i17 = iIntValue;
                                                        }
                                                        c1154x.f20946p = cVar3.f5479m;
                                                        c1154x.f20947q = cVar3.f5480n;
                                                        c1154x.f20950t = f10;
                                                        c1154x.f20949s = i17;
                                                        c1154x.f20951u = cVar3.f5488v;
                                                        c1154x.f20952v = cVar3.w;
                                                        c1154x.w = bVar;
                                                        i14 = 2;
                                                    } else {
                                                        if ("application/x-subrip".equals(str7)) {
                                                        }
                                                        i14 = 3;
                                                    }
                                                    str5 = cVar3.f5470a;
                                                    if (str5 != null) {
                                                        c1154x.f20935b = cVar3.f5470a;
                                                    }
                                                    c1154x.f20934a = Integer.toString(i35);
                                                    c1154x.k = str7;
                                                    c1154x.f20942l = i12;
                                                    c1154x.c = cVar3.f5467W;
                                                    c1154x.f20936d = i315;
                                                    c1154x.f20943m = list5;
                                                    c1154x.f20940h = str16;
                                                    c1154x.f20944n = cVar3.f5478l;
                                                    C1155y c1155y9 = new C1155y(c1154x);
                                                    v vVarN9 = lVar.n(cVar3.c, i14);
                                                    cVar3.f5468X = vVarN9;
                                                    vVarN9.a(c1155y9);
                                                    sparseArray.put(cVar3.c, cVar3);
                                                    eVar2 = eVar7;
                                                } else {
                                                    pair = new Pair("video/3gpp", null);
                                                }
                                                break;
                                            } else {
                                                th = null;
                                                try {
                                                    pair = new Pair("video/divx", null);
                                                } catch (ArrayIndexOutOfBoundsException unused4) {
                                                }
                                            }
                                            str2 = null;
                                            str7 = (String) pair.first;
                                            list3 = (List) pair.second;
                                            str3 = str2;
                                            i11 = -1;
                                            i12 = -1;
                                            list5 = list3;
                                            bArr = cVar3.f5459N;
                                            if (bArr != null) {
                                                str3 = (String) bVarK.f2102b;
                                                str7 = "video/dolby-vision";
                                            }
                                            String str17 = str3;
                                            boolean z113 = cVar3.V;
                                            if (cVar3.f5466U) {
                                                i13 = 2;
                                            } else {
                                                i13 = 0;
                                            }
                                            int i316 = i13 | (z113 ? 1 : 0);
                                            c1154x = new C1154x();
                                            zEquals = "audio".equals(q.d(str7));
                                            Map map10 = f5501f0;
                                            if (zEquals) {
                                                c1154x.x = cVar3.f5460O;
                                                c1154x.f20953y = cVar3.f5462Q;
                                                c1154x.f20954z = i11;
                                                i14 = 1;
                                            } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                                if (cVar3.f5483q == 0) {
                                                    i19 = cVar3.f5481o;
                                                    i15 = -1;
                                                    if (i19 == -1) {
                                                        i19 = cVar3.f5479m;
                                                    }
                                                    cVar3.f5481o = i19;
                                                    i20 = cVar3.f5482p;
                                                    if (i20 == -1) {
                                                        i20 = cVar3.f5480n;
                                                    }
                                                    cVar3.f5482p = i20;
                                                } else {
                                                    i15 = -1;
                                                }
                                                i16 = cVar3.f5481o;
                                                if (i16 != i15) {
                                                    f10 = -1.0f;
                                                } else {
                                                    f10 = -1.0f;
                                                }
                                                if (cVar3.x) {
                                                    if (cVar3.f5449D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                                } else {
                                                    bVar = null;
                                                }
                                                str4 = cVar3.f5470a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (cVar3.f5484r == 0) {
                                                    i17 = iIntValue;
                                                } else {
                                                    i17 = iIntValue;
                                                }
                                                c1154x.f20946p = cVar3.f5479m;
                                                c1154x.f20947q = cVar3.f5480n;
                                                c1154x.f20950t = f10;
                                                c1154x.f20949s = i17;
                                                c1154x.f20951u = cVar3.f5488v;
                                                c1154x.f20952v = cVar3.w;
                                                c1154x.w = bVar;
                                                i14 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i14 = 3;
                                            }
                                            str5 = cVar3.f5470a;
                                            if (str5 != null) {
                                                c1154x.f20935b = cVar3.f5470a;
                                            }
                                            c1154x.f20934a = Integer.toString(i35);
                                            c1154x.k = str7;
                                            c1154x.f20942l = i12;
                                            c1154x.c = cVar3.f5467W;
                                            c1154x.f20936d = i316;
                                            c1154x.f20943m = list5;
                                            c1154x.f20940h = str17;
                                            c1154x.f20944n = cVar3.f5478l;
                                            C1155y c1155y10 = new C1155y(c1154x);
                                            v vVarN10 = lVar.n(cVar3.c, i14);
                                            cVar3.f5468X = vVarN10;
                                            vVarN10.a(c1155y10);
                                            sparseArray.put(cVar3.c, cVar3);
                                            eVar2 = eVar7;
                                        } catch (ArrayIndexOutOfBoundsException unused5) {
                                            th = null;
                                        }
                                        break;
                                    case 8:
                                        eVar7 = eVar7;
                                        byte[] bArr9 = new byte[4];
                                        System.arraycopy(cVar3.a(str6), 0, bArr9, 0, 4);
                                        listOf = ImmutableList.of(bArr9);
                                        str7 = "application/dvbsubs";
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str18 = str3;
                                        boolean z114 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i317 = i13 | (z114 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map11 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i317;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str18;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y11 = new C1155y(c1154x);
                                        v vVarN11 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN11;
                                        vVarN11.a(c1155y11);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 10:
                                        D4.a aVarA = D4.a.a(new w(cVar3.a(str6), 0, (byte) 0));
                                        ArrayList arrayList2 = aVarA.f814a;
                                        cVar3.f5469Y = aVarA.f815b;
                                        str7 = "video/avc";
                                        str3 = aVarA.f818f;
                                        list3 = arrayList2;
                                        i11 = -1;
                                        i12 = -1;
                                        list5 = list3;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str19 = str3;
                                        boolean z115 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i318 = i13 | (z115 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map12 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i318;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str19;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y12 = new C1155y(c1154x);
                                        v vVarN12 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN12;
                                        vVarN12.a(c1155y12);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 11:
                                        eVar7 = eVar7;
                                        listOf = ImmutableList.of(cVar3.a(str6));
                                        str7 = "application/vobsub";
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str110 = str3;
                                        boolean z116 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i319 = i13 | (z116 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map13 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i319;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str110;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y13 = new C1155y(c1154x);
                                        v vVarN13 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN13;
                                        vVarN13.a(c1155y13);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 12:
                                        eVar7 = eVar7;
                                        str7 = "audio/vnd.dts.hd";
                                        listOf = null;
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str111 = str3;
                                        boolean z117 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i3110 = i13 | (z117 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map14 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i3110;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str111;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y14 = new C1155y(c1154x);
                                        v vVarN14 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN14;
                                        vVarN14.a(c1155y14);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 13:
                                        List listSingletonList = Collections.singletonList(cVar3.a(str6));
                                        byte[] bArr10 = cVar3.k;
                                        r rVarG = AbstractC0236a.g(new C4.v(bArr10, bArr10.length), false);
                                        cVar3.f5462Q = rVarG.f286a;
                                        cVar3.f5460O = rVarG.f287b;
                                        str7 = "audio/mp4a-latm";
                                        str3 = (String) rVarG.c;
                                        i11 = -1;
                                        i12 = -1;
                                        list6 = listSingletonList;
                                        list5 = list6;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str112 = str3;
                                        boolean z118 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i3111 = i13 | (z118 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map15 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i3111;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str112;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y15 = new C1155y(c1154x);
                                        v vVarN15 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN15;
                                        vVarN15.a(c1155y15);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 14:
                                        eVar7 = eVar7;
                                        str7 = "audio/ac3";
                                        listOf = null;
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str113 = str3;
                                        boolean z119 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i3112 = i13 | (z119 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map16 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i3112;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str113;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y16 = new C1155y(c1154x);
                                        v vVarN16 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN16;
                                        vVarN16.a(c1155y16);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 15:
                                    case 21:
                                        eVar7 = eVar7;
                                        str7 = "audio/vnd.dts";
                                        listOf = null;
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str114 = str3;
                                        boolean z1110 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i3113 = i13 | (z1110 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map17 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i3113;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str114;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y17 = new C1155y(c1154x);
                                        v vVarN17 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN17;
                                        vVarN17.a(c1155y17);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 16:
                                        eVar7 = eVar7;
                                        str7 = "video/av01";
                                        listOf = null;
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str115 = str3;
                                        boolean z1111 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i3114 = i13 | (z1111 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map18 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i3114;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str115;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y18 = new C1155y(c1154x);
                                        v vVarN18 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN18;
                                        vVarN18.a(c1155y18);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 17:
                                        eVar7 = eVar7;
                                        str7 = "video/x-vnd.on2.vp8";
                                        listOf = null;
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str116 = str3;
                                        boolean z1112 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i3115 = i13 | (z1112 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map19 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i3115;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str116;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y19 = new C1155y(c1154x);
                                        v vVarN19 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN19;
                                        vVarN19.a(c1155y19);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 18:
                                        eVar7 = eVar7;
                                        str7 = "video/x-vnd.on2.vp9";
                                        listOf = null;
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str117 = str3;
                                        boolean z1113 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i3116 = i13 | (z1113 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map110 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i3116;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str117;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y110 = new C1155y(c1154x);
                                        v vVarN110 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN110;
                                        vVarN110.a(c1155y110);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 19:
                                        eVar7 = eVar7;
                                        str7 = "application/pgs";
                                        listOf = null;
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str118 = str3;
                                        boolean z1114 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i3117 = i13 | (z1114 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map111 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i3117;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str118;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y111 = new C1155y(c1154x);
                                        v vVarN111 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN111;
                                        vVarN111.a(c1155y111);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 20:
                                        eVar7 = eVar7;
                                        listOf = null;
                                        i11 = -1;
                                        list = listOf;
                                        i12 = -1;
                                        list2 = list;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str119 = str3;
                                        boolean z1115 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i3118 = i13 | (z1115 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map112 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i3118;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str119;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y112 = new C1155y(c1154x);
                                        v vVarN112 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN112;
                                        vVarN112.a(c1155y112);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 22:
                                        eVar7 = eVar7;
                                        int i52 = cVar3.f5461P;
                                        if (i52 == 32) {
                                            str7 = "audio/raw";
                                            list4 = null;
                                            i11 = 4;
                                            i12 = -1;
                                            list2 = list4;
                                            str3 = null;
                                            list5 = list2;
                                            bArr = cVar3.f5459N;
                                            if (bArr != null) {
                                                str3 = (String) bVarK.f2102b;
                                                str7 = "video/dolby-vision";
                                            }
                                            String str1110 = str3;
                                            boolean z1116 = cVar3.V;
                                            if (cVar3.f5466U) {
                                                i13 = 2;
                                            } else {
                                                i13 = 0;
                                            }
                                            int i3119 = i13 | (z1116 ? 1 : 0);
                                            c1154x = new C1154x();
                                            zEquals = "audio".equals(q.d(str7));
                                            Map map113 = f5501f0;
                                            if (zEquals) {
                                                c1154x.x = cVar3.f5460O;
                                                c1154x.f20953y = cVar3.f5462Q;
                                                c1154x.f20954z = i11;
                                                i14 = 1;
                                            } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                                if (cVar3.f5483q == 0) {
                                                    i19 = cVar3.f5481o;
                                                    i15 = -1;
                                                    if (i19 == -1) {
                                                        i19 = cVar3.f5479m;
                                                    }
                                                    cVar3.f5481o = i19;
                                                    i20 = cVar3.f5482p;
                                                    if (i20 == -1) {
                                                        i20 = cVar3.f5480n;
                                                    }
                                                    cVar3.f5482p = i20;
                                                } else {
                                                    i15 = -1;
                                                }
                                                i16 = cVar3.f5481o;
                                                if (i16 != i15) {
                                                    f10 = -1.0f;
                                                } else {
                                                    f10 = -1.0f;
                                                }
                                                if (cVar3.x) {
                                                    if (cVar3.f5449D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                                } else {
                                                    bVar = null;
                                                }
                                                str4 = cVar3.f5470a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (cVar3.f5484r == 0) {
                                                    i17 = iIntValue;
                                                } else {
                                                    i17 = iIntValue;
                                                }
                                                c1154x.f20946p = cVar3.f5479m;
                                                c1154x.f20947q = cVar3.f5480n;
                                                c1154x.f20950t = f10;
                                                c1154x.f20949s = i17;
                                                c1154x.f20951u = cVar3.f5488v;
                                                c1154x.f20952v = cVar3.w;
                                                c1154x.w = bVar;
                                                i14 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i14 = 3;
                                            }
                                            str5 = cVar3.f5470a;
                                            if (str5 != null) {
                                                c1154x.f20935b = cVar3.f5470a;
                                            }
                                            c1154x.f20934a = Integer.toString(i35);
                                            c1154x.k = str7;
                                            c1154x.f20942l = i12;
                                            c1154x.c = cVar3.f5467W;
                                            c1154x.f20936d = i3119;
                                            c1154x.f20943m = list5;
                                            c1154x.f20940h = str1110;
                                            c1154x.f20944n = cVar3.f5478l;
                                            C1155y c1155y113 = new C1155y(c1154x);
                                            v vVarN113 = lVar.n(cVar3.c, i14);
                                            cVar3.f5468X = vVarN113;
                                            vVarN113.a(c1155y113);
                                            sparseArray.put(cVar3.c, cVar3);
                                            eVar2 = eVar7;
                                        } else {
                                            StringBuilder sb8 = new StringBuilder(90);
                                            sb8.append("Unsupported floating point PCM bit depth: ");
                                            sb8.append(i52);
                                            sb8.append(". Setting mimeType to audio/x-unknown");
                                            Log.w("MatroskaExtractor", sb8.toString());
                                            str7 = "audio/x-unknown";
                                            listOf = null;
                                            i11 = -1;
                                            list = listOf;
                                            i12 = -1;
                                            list2 = list;
                                            str3 = null;
                                            list5 = list2;
                                            bArr = cVar3.f5459N;
                                            if (bArr != null) {
                                                str3 = (String) bVarK.f2102b;
                                                str7 = "video/dolby-vision";
                                            }
                                            String str1111 = str3;
                                            boolean z1117 = cVar3.V;
                                            if (cVar3.f5466U) {
                                                i13 = 2;
                                            } else {
                                                i13 = 0;
                                            }
                                            int i31110 = i13 | (z1117 ? 1 : 0);
                                            c1154x = new C1154x();
                                            zEquals = "audio".equals(q.d(str7));
                                            Map map114 = f5501f0;
                                            if (zEquals) {
                                                c1154x.x = cVar3.f5460O;
                                                c1154x.f20953y = cVar3.f5462Q;
                                                c1154x.f20954z = i11;
                                                i14 = 1;
                                            } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                                if (cVar3.f5483q == 0) {
                                                    i19 = cVar3.f5481o;
                                                    i15 = -1;
                                                    if (i19 == -1) {
                                                        i19 = cVar3.f5479m;
                                                    }
                                                    cVar3.f5481o = i19;
                                                    i20 = cVar3.f5482p;
                                                    if (i20 == -1) {
                                                        i20 = cVar3.f5480n;
                                                    }
                                                    cVar3.f5482p = i20;
                                                } else {
                                                    i15 = -1;
                                                }
                                                i16 = cVar3.f5481o;
                                                if (i16 != i15) {
                                                    f10 = -1.0f;
                                                } else {
                                                    f10 = -1.0f;
                                                }
                                                if (cVar3.x) {
                                                    if (cVar3.f5449D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                                } else {
                                                    bVar = null;
                                                }
                                                str4 = cVar3.f5470a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (cVar3.f5484r == 0) {
                                                    i17 = iIntValue;
                                                } else {
                                                    i17 = iIntValue;
                                                }
                                                c1154x.f20946p = cVar3.f5479m;
                                                c1154x.f20947q = cVar3.f5480n;
                                                c1154x.f20950t = f10;
                                                c1154x.f20949s = i17;
                                                c1154x.f20951u = cVar3.f5488v;
                                                c1154x.f20952v = cVar3.w;
                                                c1154x.w = bVar;
                                                i14 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i14 = 3;
                                            }
                                            str5 = cVar3.f5470a;
                                            if (str5 != null) {
                                                c1154x.f20935b = cVar3.f5470a;
                                            }
                                            c1154x.f20934a = Integer.toString(i35);
                                            c1154x.k = str7;
                                            c1154x.f20942l = i12;
                                            c1154x.c = cVar3.f5467W;
                                            c1154x.f20936d = i31110;
                                            c1154x.f20943m = list5;
                                            c1154x.f20940h = str1111;
                                            c1154x.f20944n = cVar3.f5478l;
                                            C1155y c1155y114 = new C1155y(c1154x);
                                            v vVarN114 = lVar.n(cVar3.c, i14);
                                            cVar3.f5468X = vVarN114;
                                            vVarN114.a(c1155y114);
                                            sparseArray.put(cVar3.c, cVar3);
                                            eVar2 = eVar7;
                                        }
                                        break;
                                    case 23:
                                        eVar7 = eVar7;
                                        int i53 = cVar3.f5461P;
                                        if (i53 == 8) {
                                            str7 = "audio/raw";
                                            list4 = null;
                                            i11 = 3;
                                        } else if (i53 == 16) {
                                            i11 = 268435456;
                                            str7 = "audio/raw";
                                            list4 = null;
                                        } else {
                                            StringBuilder sb9 = new StringBuilder(86);
                                            sb9.append("Unsupported big endian PCM bit depth: ");
                                            sb9.append(i53);
                                            sb9.append(". Setting mimeType to audio/x-unknown");
                                            Log.w("MatroskaExtractor", sb9.toString());
                                            str7 = "audio/x-unknown";
                                            listOf2 = null;
                                            i11 = -1;
                                            list4 = listOf2;
                                        }
                                        i12 = -1;
                                        list2 = list4;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str1112 = str3;
                                        boolean z1118 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i31111 = i13 | (z1118 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map115 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i31111;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str1112;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y115 = new C1155y(c1154x);
                                        v vVarN115 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN115;
                                        vVarN115.a(c1155y115);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 24:
                                        eVar7 = eVar7;
                                        int iL2 = G.l(cVar3.f5461P);
                                        if (iL2 == 0) {
                                            int i54 = cVar3.f5461P;
                                            StringBuilder sb10 = new StringBuilder(89);
                                            sb10.append("Unsupported little endian PCM bit depth: ");
                                            sb10.append(i54);
                                            sb10.append(". Setting mimeType to audio/x-unknown");
                                            Log.w("MatroskaExtractor", sb10.toString());
                                            str7 = "audio/x-unknown";
                                            listOf2 = null;
                                            i11 = -1;
                                            list4 = listOf2;
                                            i12 = -1;
                                            list2 = list4;
                                            str3 = null;
                                            list5 = list2;
                                            bArr = cVar3.f5459N;
                                            if (bArr != null) {
                                                str3 = (String) bVarK.f2102b;
                                                str7 = "video/dolby-vision";
                                            }
                                            String str1113 = str3;
                                            boolean z1119 = cVar3.V;
                                            if (cVar3.f5466U) {
                                                i13 = 2;
                                            } else {
                                                i13 = 0;
                                            }
                                            int i31112 = i13 | (z1119 ? 1 : 0);
                                            c1154x = new C1154x();
                                            zEquals = "audio".equals(q.d(str7));
                                            Map map116 = f5501f0;
                                            if (zEquals) {
                                                c1154x.x = cVar3.f5460O;
                                                c1154x.f20953y = cVar3.f5462Q;
                                                c1154x.f20954z = i11;
                                                i14 = 1;
                                            } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                                if (cVar3.f5483q == 0) {
                                                    i19 = cVar3.f5481o;
                                                    i15 = -1;
                                                    if (i19 == -1) {
                                                        i19 = cVar3.f5479m;
                                                    }
                                                    cVar3.f5481o = i19;
                                                    i20 = cVar3.f5482p;
                                                    if (i20 == -1) {
                                                        i20 = cVar3.f5480n;
                                                    }
                                                    cVar3.f5482p = i20;
                                                } else {
                                                    i15 = -1;
                                                }
                                                i16 = cVar3.f5481o;
                                                if (i16 != i15) {
                                                    f10 = -1.0f;
                                                } else {
                                                    f10 = -1.0f;
                                                }
                                                if (cVar3.x) {
                                                    if (cVar3.f5449D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                                } else {
                                                    bVar = null;
                                                }
                                                str4 = cVar3.f5470a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (cVar3.f5484r == 0) {
                                                    i17 = iIntValue;
                                                } else {
                                                    i17 = iIntValue;
                                                }
                                                c1154x.f20946p = cVar3.f5479m;
                                                c1154x.f20947q = cVar3.f5480n;
                                                c1154x.f20950t = f10;
                                                c1154x.f20949s = i17;
                                                c1154x.f20951u = cVar3.f5488v;
                                                c1154x.f20952v = cVar3.w;
                                                c1154x.w = bVar;
                                                i14 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i14 = 3;
                                            }
                                            str5 = cVar3.f5470a;
                                            if (str5 != null) {
                                                c1154x.f20935b = cVar3.f5470a;
                                            }
                                            c1154x.f20934a = Integer.toString(i35);
                                            c1154x.k = str7;
                                            c1154x.f20942l = i12;
                                            c1154x.c = cVar3.f5467W;
                                            c1154x.f20936d = i31112;
                                            c1154x.f20943m = list5;
                                            c1154x.f20940h = str1113;
                                            c1154x.f20944n = cVar3.f5478l;
                                            C1155y c1155y116 = new C1155y(c1154x);
                                            v vVarN116 = lVar.n(cVar3.c, i14);
                                            cVar3.f5468X = vVarN116;
                                            vVarN116.a(c1155y116);
                                            sparseArray.put(cVar3.c, cVar3);
                                            eVar2 = eVar7;
                                        } else {
                                            i11 = iL2;
                                            str7 = "audio/raw";
                                            list4 = null;
                                            i12 = -1;
                                            list2 = list4;
                                            str3 = null;
                                            list5 = list2;
                                            bArr = cVar3.f5459N;
                                            if (bArr != null) {
                                                str3 = (String) bVarK.f2102b;
                                                str7 = "video/dolby-vision";
                                            }
                                            String str1114 = str3;
                                            boolean z11110 = cVar3.V;
                                            if (cVar3.f5466U) {
                                                i13 = 2;
                                            } else {
                                                i13 = 0;
                                            }
                                            int i31113 = i13 | (z11110 ? 1 : 0);
                                            c1154x = new C1154x();
                                            zEquals = "audio".equals(q.d(str7));
                                            Map map117 = f5501f0;
                                            if (zEquals) {
                                                c1154x.x = cVar3.f5460O;
                                                c1154x.f20953y = cVar3.f5462Q;
                                                c1154x.f20954z = i11;
                                                i14 = 1;
                                            } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                                if (cVar3.f5483q == 0) {
                                                    i19 = cVar3.f5481o;
                                                    i15 = -1;
                                                    if (i19 == -1) {
                                                        i19 = cVar3.f5479m;
                                                    }
                                                    cVar3.f5481o = i19;
                                                    i20 = cVar3.f5482p;
                                                    if (i20 == -1) {
                                                        i20 = cVar3.f5480n;
                                                    }
                                                    cVar3.f5482p = i20;
                                                } else {
                                                    i15 = -1;
                                                }
                                                i16 = cVar3.f5481o;
                                                if (i16 != i15) {
                                                    f10 = -1.0f;
                                                } else {
                                                    f10 = -1.0f;
                                                }
                                                if (cVar3.x) {
                                                    if (cVar3.f5449D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                                } else {
                                                    bVar = null;
                                                }
                                                str4 = cVar3.f5470a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (cVar3.f5484r == 0) {
                                                    i17 = iIntValue;
                                                } else {
                                                    i17 = iIntValue;
                                                }
                                                c1154x.f20946p = cVar3.f5479m;
                                                c1154x.f20947q = cVar3.f5480n;
                                                c1154x.f20950t = f10;
                                                c1154x.f20949s = i17;
                                                c1154x.f20951u = cVar3.f5488v;
                                                c1154x.f20952v = cVar3.w;
                                                c1154x.w = bVar;
                                                i14 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i14 = 3;
                                            }
                                            str5 = cVar3.f5470a;
                                            if (str5 != null) {
                                                c1154x.f20935b = cVar3.f5470a;
                                            }
                                            c1154x.f20934a = Integer.toString(i35);
                                            c1154x.k = str7;
                                            c1154x.f20942l = i12;
                                            c1154x.c = cVar3.f5467W;
                                            c1154x.f20936d = i31113;
                                            c1154x.f20943m = list5;
                                            c1154x.f20940h = str1114;
                                            c1154x.f20944n = cVar3.f5478l;
                                            C1155y c1155y117 = new C1155y(c1154x);
                                            v vVarN117 = lVar.n(cVar3.c, i14);
                                            cVar3.f5468X = vVarN117;
                                            vVarN117.a(c1155y117);
                                            sparseArray.put(cVar3.c, cVar3);
                                            eVar2 = eVar7;
                                        }
                                        break;
                                    case 25:
                                        eVar7 = eVar7;
                                        listOf2 = ImmutableList.of(f5498c0, cVar3.a(str6));
                                        str7 = "text/x-ssa";
                                        i11 = -1;
                                        list4 = listOf2;
                                        i12 = -1;
                                        list2 = list4;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str1115 = str3;
                                        boolean z11111 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i31114 = i13 | (z11111 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map118 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i31114;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str1115;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y118 = new C1155y(c1154x);
                                        v vVarN118 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN118;
                                        vVarN118.a(c1155y118);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 26:
                                        eVar7 = eVar7;
                                        B5.b bVarV = B5.b.v(new w(cVar3.a(str6), 0, (byte) 0));
                                        List list7 = (List) bVarV.f320b;
                                        cVar3.f5469Y = bVarV.f319a;
                                        str7 = "video/hevc";
                                        str3 = (String) bVarV.c;
                                        i11 = -1;
                                        i12 = -1;
                                        list5 = list7;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str1116 = str3;
                                        boolean z11112 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i31115 = i13 | (z11112 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map119 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i31115;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str1116;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y119 = new C1155y(c1154x);
                                        v vVarN119 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN119;
                                        vVarN119.a(c1155y119);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 27:
                                        eVar7 = eVar7;
                                        str7 = "application/x-subrip";
                                        listOf2 = null;
                                        i11 = -1;
                                        list4 = listOf2;
                                        i12 = -1;
                                        list2 = list4;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str1117 = str3;
                                        boolean z11113 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i31116 = i13 | (z11113 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map1110 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i31116;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str1117;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y1110 = new C1155y(c1154x);
                                        v vVarN1110 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN1110;
                                        vVarN1110.a(c1155y1110);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 28:
                                        eVar7 = eVar7;
                                        str7 = "video/mpeg2";
                                        listOf2 = null;
                                        i11 = -1;
                                        list4 = listOf2;
                                        i12 = -1;
                                        list2 = list4;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str1118 = str3;
                                        boolean z11114 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i31117 = i13 | (z11114 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map1111 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i31117;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str1118;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y1111 = new C1155y(c1154x);
                                        v vVarN1111 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN1111;
                                        vVarN1111.a(c1155y1111);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 29:
                                        eVar7 = eVar7;
                                        str7 = "audio/eac3";
                                        listOf2 = null;
                                        i11 = -1;
                                        list4 = listOf2;
                                        i12 = -1;
                                        list2 = list4;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str1119 = str3;
                                        boolean z11115 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i31118 = i13 | (z11115 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map1112 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i31118;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str1119;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y1112 = new C1155y(c1154x);
                                        v vVarN1112 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN1112;
                                        vVarN1112.a(c1155y1112);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 30:
                                        eVar7 = eVar7;
                                        str7 = "audio/flac";
                                        listOf2 = Collections.singletonList(cVar3.a(str6));
                                        i11 = -1;
                                        list4 = listOf2;
                                        i12 = -1;
                                        list2 = list4;
                                        str3 = null;
                                        list5 = list2;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str11110 = str3;
                                        boolean z11116 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i31119 = i13 | (z11116 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map1113 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i31119;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str11110;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y1113 = new C1155y(c1154x);
                                        v vVarN1113 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN1113;
                                        vVarN1113.a(c1155y1113);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    case 31:
                                        ArrayList arrayList3 = new ArrayList(3);
                                        arrayList3.add(cVar3.a(cVar3.f5471b));
                                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                        arrayList3.add(byteBufferAllocate.order(byteOrder).putLong(cVar3.f5463R).array());
                                        arrayList3.add(ByteBuffer.allocate(8).order(byteOrder).putLong(cVar3.f5464S).array());
                                        str7 = "audio/opus";
                                        i12 = 5760;
                                        i11 = -1;
                                        str3 = null;
                                        list6 = arrayList3;
                                        list5 = list6;
                                        bArr = cVar3.f5459N;
                                        if (bArr != null) {
                                            str3 = (String) bVarK.f2102b;
                                            str7 = "video/dolby-vision";
                                        }
                                        String str11111 = str3;
                                        boolean z11117 = cVar3.V;
                                        if (cVar3.f5466U) {
                                            i13 = 2;
                                        } else {
                                            i13 = 0;
                                        }
                                        int i311110 = i13 | (z11117 ? 1 : 0);
                                        c1154x = new C1154x();
                                        zEquals = "audio".equals(q.d(str7));
                                        Map map1114 = f5501f0;
                                        if (zEquals) {
                                            c1154x.x = cVar3.f5460O;
                                            c1154x.f20953y = cVar3.f5462Q;
                                            c1154x.f20954z = i11;
                                            i14 = 1;
                                        } else if (PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(q.d(str7))) {
                                            if (cVar3.f5483q == 0) {
                                                i19 = cVar3.f5481o;
                                                i15 = -1;
                                                if (i19 == -1) {
                                                    i19 = cVar3.f5479m;
                                                }
                                                cVar3.f5481o = i19;
                                                i20 = cVar3.f5482p;
                                                if (i20 == -1) {
                                                    i20 = cVar3.f5480n;
                                                }
                                                cVar3.f5482p = i20;
                                            } else {
                                                i15 = -1;
                                            }
                                            i16 = cVar3.f5481o;
                                            if (i16 != i15) {
                                                f10 = -1.0f;
                                            } else {
                                                f10 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.f5449D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new D4.b(cVar3.f5489y, cVar3.f5446A, cVar3.f5490z, bArr2);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f5470a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.f5484r == 0) {
                                                i17 = iIntValue;
                                            } else {
                                                i17 = iIntValue;
                                            }
                                            c1154x.f20946p = cVar3.f5479m;
                                            c1154x.f20947q = cVar3.f5480n;
                                            c1154x.f20950t = f10;
                                            c1154x.f20949s = i17;
                                            c1154x.f20951u = cVar3.f5488v;
                                            c1154x.f20952v = cVar3.w;
                                            c1154x.w = bVar;
                                            i14 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i14 = 3;
                                        }
                                        str5 = cVar3.f5470a;
                                        if (str5 != null) {
                                            c1154x.f20935b = cVar3.f5470a;
                                        }
                                        c1154x.f20934a = Integer.toString(i35);
                                        c1154x.k = str7;
                                        c1154x.f20942l = i12;
                                        c1154x.c = cVar3.f5467W;
                                        c1154x.f20936d = i311110;
                                        c1154x.f20943m = list5;
                                        c1154x.f20940h = str11111;
                                        c1154x.f20944n = cVar3.f5478l;
                                        C1155y c1155y1114 = new C1155y(c1154x);
                                        v vVarN1114 = lVar.n(cVar3.c, i14);
                                        cVar3.f5468X = vVarN1114;
                                        vVarN1114.a(c1155y1114);
                                        sparseArray.put(cVar3.c, cVar3);
                                        eVar2 = eVar7;
                                        break;
                                    default:
                                        throw ParserException.createForMalformedContainer("Unrecognized codec identifier.", null);
                                }
                                break;
                            default:
                                eVar2 = eVar7;
                                break;
                        }
                        eVar2.f5545u = null;
                    } else {
                        if (i28 == 19899) {
                            int i55 = eVar7.w;
                            if (i55 != -1) {
                                long j14 = eVar7.x;
                                if (j14 != -1) {
                                    if (i55 == 475249515) {
                                        eVar7.f5548z = j14;
                                    }
                                }
                            }
                            throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
                        }
                        if (i28 == 25152) {
                            eVar7.d(i28);
                            c cVar4 = eVar7.f5545u;
                            if (cVar4.f5476h) {
                                u uVar = cVar4.j;
                                if (uVar == null) {
                                    throw ParserException.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                                }
                                cVar4.f5478l = new Q3.d(null, true, new Q3.c(AbstractC1137f.f20783a, null, "video/webm", uVar.f4491b));
                            }
                        } else if (i28 == 28032) {
                            eVar7.d(i28);
                            c cVar5 = eVar7.f5545u;
                            if (cVar5.f5476h && cVar5.f5477i != null) {
                                throw ParserException.createForMalformedContainer("Combining encryption and compression is not supported", null);
                            }
                        } else if (i28 == 357149030) {
                            if (eVar7.f5542r == -9223372036854775807L) {
                                eVar7.f5542r = 1000000L;
                            }
                            long j15 = eVar7.f5543s;
                            if (j15 != -9223372036854775807L) {
                                eVar7.f5544t = eVar7.k(j15);
                            }
                        } else if (i28 == 374648427) {
                            if (sparseArray.size() == 0) {
                                throw ParserException.createForMalformedContainer("No valid tracks were found", null);
                            }
                            eVar7.f5528a0.k();
                        } else if (i28 == 475249515) {
                            if (!eVar7.f5546v) {
                                l lVar2 = eVar7.f5528a0;
                                n nVar2 = eVar7.f5504C;
                                n nVar3 = eVar7.f5505D;
                                if (eVar7.f5541q == -1 || eVar7.f5544t == -9223372036854775807L || nVar2 == null || (i21 = nVar2.f616a) == 0 || nVar3 == null || nVar3.f616a != i21) {
                                    nVar = new R3.n(eVar7.f5544t);
                                } else {
                                    int[] iArrCopyOf = new int[i21];
                                    long[] jArrCopyOf = new long[i21];
                                    long[] jArrCopyOf2 = new long[i21];
                                    long[] jArrCopyOf3 = new long[i21];
                                    for (int i56 = 0; i56 < i21; i56++) {
                                        jArrCopyOf3[i56] = nVar2.c(i56);
                                        jArrCopyOf[i56] = nVar3.c(i56) + eVar7.f5541q;
                                    }
                                    int i57 = 0;
                                    while (true) {
                                        int i58 = i21 - 1;
                                        if (i57 < i58) {
                                            int i59 = i57 + 1;
                                            iArrCopyOf[i57] = (int) (jArrCopyOf[i59] - jArrCopyOf[i57]);
                                            jArrCopyOf2[i57] = jArrCopyOf3[i59] - jArrCopyOf3[i57];
                                            i57 = i59;
                                        } else {
                                            iArrCopyOf[i58] = (int) ((eVar7.f5541q + eVar7.f5540p) - jArrCopyOf[i58]);
                                            long j16 = eVar7.f5544t - jArrCopyOf3[i58];
                                            jArrCopyOf2[i58] = j16;
                                            if (j16 <= 0) {
                                                StringBuilder sb11 = new StringBuilder(72);
                                                sb11.append("Discarding last cue point with unexpected duration: ");
                                                sb11.append(j16);
                                                Log.w("MatroskaExtractor", sb11.toString());
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i58);
                                                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i58);
                                                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i58);
                                                jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i58);
                                            }
                                            nVar = new R3.f(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                                        }
                                    }
                                }
                                lVar2.l(nVar);
                                eVar7.f5546v = true;
                            }
                            eVar7.f5504C = null;
                            eVar7.f5505D = null;
                        }
                    }
                    z12 = false;
                    z11 = z12;
                    z13 = true;
                    kVar2 = kVar;
                }
            }
            if (z13) {
                long j17 = ((g) kVar2).f4461d;
                eVar = this;
                if (eVar.f5547y) {
                    eVar.f5502A = j17;
                    mVar.f4469a = eVar.f5548z;
                    eVar.f5547y = z11;
                    return 1;
                }
                if (eVar.f5546v) {
                    long j18 = eVar.f5502A;
                    if (j18 != -1) {
                        mVar.f4469a = j18;
                        eVar.f5502A = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            } else {
                eVar = this;
            }
            eVar3 = eVar;
        }
        e eVar8 = eVar3;
        if (z13) {
            return 0;
        }
        int i60 = 0;
        while (true) {
            SparseArray sparseArray2 = eVar8.c;
            if (i60 >= sparseArray2.size()) {
                return -1;
            }
            c cVar6 = (c) sparseArray2.valueAt(i60);
            cVar6.f5468X.getClass();
            d dVar = cVar6.f5465T;
            if (dVar != null && dVar.c > 0) {
                cVar6.f5468X.d(dVar.f5493d, dVar.f5494e, dVar.f5495f, dVar.f5496g, cVar6.j);
                dVar.c = 0;
            }
            i60++;
        }
    }

    public final void i(k kVar, int i3) {
        w wVar = this.f5533g;
        if (wVar.f647d >= i3) {
            return;
        }
        byte[] bArr = wVar.f646b;
        if (bArr.length < i3) {
            wVar.c(Math.max(bArr.length * 2, i3));
        }
        byte[] bArr2 = wVar.f646b;
        int i10 = wVar.f647d;
        kVar.readFully(bArr2, i10, i3 - i10);
        wVar.z(i3);
    }

    public final void j() {
        this.f5519R = 0;
        this.f5520S = 0;
        this.f5521T = 0;
        this.f5522U = false;
        this.V = false;
        this.f5523W = false;
        this.f5524X = 0;
        this.f5525Y = (byte) 0;
        this.f5526Z = false;
        this.j.x(0);
    }

    public final long k(long j) throws ParserException {
        long j2 = this.f5542r;
        if (j2 != -9223372036854775807L) {
            return G.u(j, j2, 1000L);
        }
        throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0206  */
    public final int l(k kVar, c cVar, int i3) {
        int iB;
        int iB2;
        int i10;
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f5471b)) {
            m(kVar, f5497b0, i3);
            int i12 = this.f5520S;
            j();
            return i12;
        }
        if ("S_TEXT/ASS".equals(cVar.f5471b)) {
            m(kVar, f5499d0, i3);
            int i13 = this.f5520S;
            j();
            return i13;
        }
        v vVar = cVar.f5468X;
        boolean z10 = this.f5522U;
        w wVar = this.j;
        if (!z10) {
            boolean z11 = cVar.f5476h;
            w wVar2 = this.f5533g;
            if (z11) {
                this.f5516O &= -1073741825;
                if (!this.V) {
                    kVar.readFully(wVar2.f646b, 0, 1);
                    this.f5519R++;
                    byte b10 = wVar2.f646b[0];
                    if ((b10 & 128) == 128) {
                        throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.f5525Y = b10;
                    this.V = true;
                }
                byte b11 = this.f5525Y;
                if ((b11 & 1) == 1) {
                    boolean z12 = (b11 & 2) == 2;
                    this.f5516O |= Pow2.MAX_POW2;
                    if (!this.f5526Z) {
                        w wVar3 = this.f5536l;
                        kVar.readFully(wVar3.f646b, 0, 8);
                        this.f5519R += 8;
                        this.f5526Z = true;
                        wVar2.f646b[0] = (byte) ((z12 ? 128 : 0) | 8);
                        wVar2.A(0);
                        vVar.c(1, wVar2);
                        this.f5520S++;
                        wVar3.A(0);
                        vVar.c(8, wVar3);
                        this.f5520S += 8;
                    }
                    if (z12) {
                        if (!this.f5523W) {
                            kVar.readFully(wVar2.f646b, 0, 1);
                            this.f5519R++;
                            wVar2.A(0);
                            this.f5524X = wVar2.q();
                            this.f5523W = true;
                        }
                        int i14 = this.f5524X * 4;
                        wVar2.x(i14);
                        kVar.readFully(wVar2.f646b, 0, i14);
                        this.f5519R += i14;
                        short s10 = (short) ((this.f5524X / 2) + 1);
                        int i15 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f5539o;
                        if (byteBuffer == null || byteBuffer.capacity() < i15) {
                            this.f5539o = ByteBuffer.allocate(i15);
                        }
                        this.f5539o.position(0);
                        this.f5539o.putShort(s10);
                        int i16 = 0;
                        int i17 = 0;
                        while (true) {
                            i11 = this.f5524X;
                            if (i16 >= i11) {
                                break;
                            }
                            int iT = wVar2.t();
                            if (i16 % 2 == 0) {
                                this.f5539o.putShort((short) (iT - i17));
                            } else {
                                this.f5539o.putInt(iT - i17);
                            }
                            i16++;
                            i17 = iT;
                        }
                        int i18 = (i3 - this.f5519R) - i17;
                        if (i11 % 2 == 1) {
                            this.f5539o.putInt(i18);
                        } else {
                            this.f5539o.putShort((short) i18);
                            this.f5539o.putInt(0);
                        }
                        byte[] bArrArray = this.f5539o.array();
                        w wVar4 = this.f5537m;
                        wVar4.y(i15, bArrArray);
                        vVar.c(i15, wVar4);
                        this.f5520S += i15;
                    }
                }
            } else {
                byte[] bArr = cVar.f5477i;
                if (bArr != null) {
                    wVar.y(bArr.length, bArr);
                }
            }
            if (cVar.f5474f > 0) {
                this.f5516O |= ClientDefaults.MAX_MSG_SIZE;
                this.f5538n.x(0);
                wVar2.x(4);
                byte[] bArr2 = wVar2.f646b;
                bArr2[0] = (byte) ((i3 >> 24) & 255);
                bArr2[1] = (byte) ((i3 >> 16) & 255);
                bArr2[2] = (byte) ((i3 >> 8) & 255);
                bArr2[3] = (byte) (i3 & 255);
                vVar.c(4, wVar2);
                this.f5520S += 4;
            }
            this.f5522U = true;
        }
        int i19 = i3 + wVar.f647d;
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f5471b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f5471b)) {
            if (cVar.f5465T != null) {
                AbstractC0166a.i(wVar.f647d == 0);
                d dVar = cVar.f5465T;
                byte[] bArr3 = dVar.f5491a;
                if (!dVar.f5492b) {
                    kVar.a(0, 10, bArr3);
                    kVar.f();
                    if (bArr3[4] == -8 && bArr3[5] == 114 && bArr3[6] == 111) {
                        byte b12 = bArr3[7];
                        if ((b12 & 254) != 186) {
                            i10 = 0;
                        } else {
                            i10 = 40 << ((bArr3[(b12 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
                        }
                    } else {
                        i10 = 0;
                    }
                    if (i10 != 0) {
                        dVar.f5492b = true;
                    }
                }
            }
            while (true) {
                int i20 = this.f5519R;
                if (i20 >= i19) {
                    break;
                }
                int i21 = i19 - i20;
                int iB3 = wVar.b();
                if (iB3 > 0) {
                    iB2 = Math.min(i21, iB3);
                    vVar.c(iB2, wVar);
                } else {
                    iB2 = vVar.b(kVar, i21, false);
                }
                this.f5519R += iB2;
                this.f5520S += iB2;
            }
        } else {
            w wVar5 = this.f5532f;
            byte[] bArr4 = wVar5.f646b;
            bArr4[0] = 0;
            bArr4[1] = 0;
            bArr4[2] = 0;
            int i22 = cVar.f5469Y;
            int i23 = 4 - i22;
            while (this.f5519R < i19) {
                int i24 = this.f5521T;
                if (i24 == 0) {
                    int iMin = Math.min(i22, wVar.b());
                    kVar.readFully(bArr4, i23 + iMin, i22 - iMin);
                    if (iMin > 0) {
                        wVar.e(i23, iMin, bArr4);
                    }
                    this.f5519R += i22;
                    wVar5.A(0);
                    this.f5521T = wVar5.t();
                    w wVar6 = this.f5531e;
                    wVar6.A(0);
                    vVar.c(4, wVar6);
                    this.f5520S += 4;
                } else {
                    int iB4 = wVar.b();
                    if (iB4 > 0) {
                        iB = Math.min(i24, iB4);
                        vVar.c(iB, wVar);
                    } else {
                        iB = vVar.b(kVar, i24, false);
                    }
                    this.f5519R += iB;
                    this.f5520S += iB;
                    this.f5521T -= iB;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f5471b)) {
            w wVar7 = this.f5534h;
            wVar7.A(0);
            vVar.c(4, wVar7);
            this.f5520S += 4;
        }
        int i25 = this.f5520S;
        j();
        return i25;
    }

    public final void m(k kVar, byte[] bArr, int i3) {
        int length = bArr.length + i3;
        w wVar = this.k;
        byte[] bArr2 = wVar.f646b;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i3);
            wVar.getClass();
            wVar.y(bArrCopyOf.length, bArrCopyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        kVar.readFully(wVar.f646b, bArr.length, i3);
        wVar.A(0);
        wVar.z(length);
    }

    @Override // R3.j
    public final void release() {
    }
}
