package p030c4;

import A3.e;
import C4.AbstractC0166a;
import C4.D;
import C4.G;
import I2.b;
import N3.AbstractC0236a;
import O3.c;
import Q3.k;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.android.exoplayer2.AbstractC1135d;
import com.google.android.exoplayer2.AbstractC1137f;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer$InsufficientCapacityException;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.google.common.reflect.x;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bouncycastle.jcajce.util.a;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import p146l4.H;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d extends AbstractC1135d {

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final byte[] f13991y1 = {0, 0, 1, Mmi.AU_MMI_OUTPUT_INDICATION_1, 66, Mmi.AU_MMI_SD_PLAYBACK_SWITCH, 11, -38, 37, -112, 0, 0, 1, Mmi.AU_MMI_OUTPUT_INDICATION_2, -50, 15, 19, 32, 0, 0, 1, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_AUDIO_VAD_CLOSE, Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH, 13, -50, Mmi.AU_MMI_RWS_LINKBACK, BinaryMemcacheOpcodes.FLUSHQ, -96, 0, 47, -65, BinaryMemcacheOpcodes.TOUCH, 49, Mmi.AU_MMI_SD_PLAYBACK_BWD, 39, Mmi.BBLiteCCut.AU_MMI_FORCE_ROLE_SWAP, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public a f13992A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public a f13993B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public MediaCrypto f13994C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f13995D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final long f13996E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f13997F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public float f13998G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public x f13999H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public C1155y f14000I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public MediaFormat f14001J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f14002K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f14003L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ArrayDeque f14004M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public MediaCodecRenderer$DecoderInitializationException f14005N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public c f14006O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f14007P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f14008Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f14009R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f14010S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f14011T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f14012U;
    public boolean V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f14013W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f14014X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f14015Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f14016Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public b f14017a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f14018b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f14019b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f14020c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f14021d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ByteBuffer f14022e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f14023f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f14024g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f14025h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f14026i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ExoPlaybackException f14027i1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f14028j0;
    public boolean k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public e f14029k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f14030l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f14031l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f14032m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f14033m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f14034n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f14035n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c f14036o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f14037o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c f14038p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f14039p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public long f14040p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f14041q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f14042q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f14043r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f14044r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final D f14045s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f14046s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f14047t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f14048t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final MediaCodec.BufferInfo f14049u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f14050u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long[] f14051v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f14052v0;
    public long v1;
    public final long[] w;
    public final long[] x;
    public int x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C1155y f14053y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C1155y f14054z;

    public d(int i3, float f10) {
        super(i3);
        this.f14030l = l.f14062a;
        this.f14032m = e.f14055b;
        this.f14034n = f10;
        this.f14036o = new c(0);
        this.f14038p = new c(0);
        this.f14041q = new c(2);
        a aVar = new a(2);
        aVar.k = 32;
        this.f14043r = aVar;
        this.f14045s = new D(0);
        this.f14047t = new ArrayList();
        this.f14049u = new MediaCodec.BufferInfo();
        this.f13997F = 1.0f;
        this.f13998G = 1.0f;
        this.f13996E = -9223372036854775807L;
        this.f14051v = new long[10];
        this.w = new long[10];
        this.x = new long[10];
        this.f14040p1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        aVar.n(0);
        aVar.f3875d.order(ByteOrder.nativeOrder());
        this.f14003L = -1.0f;
        this.f14007P = 0;
        this.f14031l0 = 0;
        this.f14020c0 = -1;
        this.f14021d0 = -1;
        this.f14018b0 = -9223372036854775807L;
        this.f14044r0 = -9223372036854775807L;
        this.f14046s0 = -9223372036854775807L;
        this.f14033m0 = 0;
        this.f14035n0 = 0;
    }

    public MediaCodecDecoderException A(IllegalStateException illegalStateException, c cVar) {
        return new MediaCodecDecoderException(illegalStateException, cVar);
    }

    public final void B() {
        this.f14028j0 = false;
        this.f14043r.k();
        this.f14041q.k();
        this.f14026i0 = false;
        this.f14025h0 = false;
    }

    public final boolean C() throws ExoPlaybackException {
        if (!this.f14037o0) {
            l0();
            return true;
        }
        this.f14033m0 = 1;
        if (this.f14009R || this.f14011T) {
            this.f14035n0 = 3;
            return false;
        }
        this.f14035n0 = 2;
        return true;
    }

    public final boolean D(long j, long j2) throws ExoPlaybackException {
        boolean z10;
        MediaCodec.BufferInfo bufferInfo;
        boolean zA0;
        int iP;
        boolean z11;
        int i3 = this.f14021d0;
        MediaCodec.BufferInfo bufferInfo2 = this.f14049u;
        if (i3 < 0) {
            if (this.f14012U && this.f14039p0) {
                try {
                    iP = this.f13999H.p(bufferInfo2);
                } catch (IllegalStateException unused) {
                    Z();
                    if (this.f14050u0) {
                        c0();
                    }
                }
            } else {
                iP = this.f13999H.p(bufferInfo2);
            }
            if (iP < 0) {
                if (iP != -2) {
                    if (this.f14016Z && (this.f14048t0 || this.f14033m0 == 2)) {
                        Z();
                        return false;
                    }
                    return false;
                }
                this.f14042q0 = true;
                MediaFormat outputFormat = ((MediaCodec) this.f13999H.f22065b).getOutputFormat();
                if (this.f14007P != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.f14015Y = true;
                    return true;
                }
                if (this.f14013W) {
                    outputFormat.setInteger("channel-count", 1);
                }
                this.f14001J = outputFormat;
                this.f14002K = true;
                return true;
            }
            if (this.f14015Y) {
                this.f14015Y = false;
                this.f13999H.C(iP, false);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                Z();
                return false;
            }
            this.f14021d0 = iP;
            x xVar = this.f13999H;
            xVar.getClass();
            ByteBuffer outputBuffer = G.f575a >= 21 ? ((MediaCodec) xVar.f22065b).getOutputBuffer(iP) : ((ByteBuffer[]) xVar.f22066d)[iP];
            this.f14022e0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo2.offset);
                this.f14022e0.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.V && bufferInfo2.presentationTimeUs == 0 && (bufferInfo2.flags & 4) != 0) {
                long j3 = this.f14044r0;
                if (j3 != -9223372036854775807L) {
                    bufferInfo2.presentationTimeUs = j3;
                }
            }
            long j9 = bufferInfo2.presentationTimeUs;
            ArrayList arrayList = this.f14047t;
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    z11 = false;
                    break;
                }
                if (((Long) arrayList.get(i10)).longValue() == j9) {
                    arrayList.remove(i10);
                    z11 = true;
                    break;
                }
                i10++;
            }
            this.f14023f0 = z11;
            long j10 = this.f14046s0;
            long j11 = bufferInfo2.presentationTimeUs;
            this.f14024g0 = j10 == j11;
            m0(j11);
        }
        if (this.f14012U && this.f14039p0) {
            try {
                z10 = false;
                bufferInfo = bufferInfo2;
                try {
                    zA0 = a0(j, j2, this.f13999H, this.f14022e0, this.f14021d0, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.f14023f0, this.f14024g0, this.f14054z);
                } catch (IllegalStateException unused2) {
                    Z();
                    if (!this.f14050u0) {
                        return z10;
                    }
                    c0();
                    return z10;
                }
            } catch (IllegalStateException unused3) {
                z10 = false;
            }
        } else {
            z10 = false;
            bufferInfo = bufferInfo2;
            zA0 = a0(j, j2, this.f13999H, this.f14022e0, this.f14021d0, bufferInfo.flags, 1, bufferInfo.presentationTimeUs, this.f14023f0, this.f14024g0, this.f14054z);
        }
        if (!zA0) {
            return z10;
        }
        W(bufferInfo.presentationTimeUs);
        boolean z12 = (bufferInfo.flags & 4) != 0 ? true : z10;
        this.f14021d0 = -1;
        this.f14022e0 = null;
        if (!z12) {
            return r15;
        }
        Z();
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0198  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c0 A[LOOP:2: B:114:0x01be->B:115:0x01c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01de  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:125:0x0209  */
    /* JADX WARN: Code duplicated, block: B:128:0x0216  */
    /* JADX WARN: Code duplicated, block: B:131:0x0223  */
    /* JADX WARN: Code duplicated, block: B:132:0x022e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0241  */
    /* JADX WARN: Code duplicated, block: B:138:0x0249 A[Catch: CryptoException -> 0x0265, TRY_ENTER, TryCatch #2 {CryptoException -> 0x0265, blocks: (B:138:0x0249, B:141:0x0267), top: B:154:0x0247 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0267 A[Catch: CryptoException -> 0x0265, TRY_LEAVE, TryCatch #2 {CryptoException -> 0x0265, blocks: (B:138:0x0249, B:141:0x0267), top: B:154:0x0247 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0096 A[LOOP:0: B:34:0x008c->B:36:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa A[Catch: CryptoException -> 0x010c, TRY_LEAVE, TryCatch #0 {CryptoException -> 0x010c, blocks: (B:62:0x00f4, B:65:0x00fa), top: B:150:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x011c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0130  */
    /* JADX WARN: Code duplicated, block: B:80:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x013a  */
    /* JADX WARN: Code duplicated, block: B:82:0x013e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0144  */
    /* JADX WARN: Code duplicated, block: B:88:0x015b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0169  */
    /* JADX WARN: Code duplicated, block: B:94:0x0172  */
    /* JADX WARN: Code duplicated, block: B:95:0x0174  */
    /* JADX WARN: Code duplicated, block: B:98:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0194  */
    public final boolean E() throws ExoPlaybackException {
        b bVar;
        int iPosition;
        y yVar;
        int iR;
        boolean zB;
        long j;
        b bVar2;
        C1155y c1155y;
        ByteBuffer byteBuffer;
        int i3;
        int i10;
        int iH;
        long j2;
        ByteBuffer byteBuffer2;
        int iPosition2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        x xVar = this.f13999H;
        if (xVar != null && this.f14033m0 != 2 && !this.f14048t0) {
            int i16 = this.f14020c0;
            c cVar = this.f14038p;
            if (i16 < 0) {
                int iDequeueInputBuffer = ((MediaCodec) xVar.f22065b).dequeueInputBuffer(0L);
                this.f14020c0 = iDequeueInputBuffer;
                if (iDequeueInputBuffer >= 0) {
                    x xVar2 = this.f13999H;
                    xVar2.getClass();
                    cVar.f3875d = G.f575a >= 21 ? ((MediaCodec) xVar2.f22065b).getInputBuffer(iDequeueInputBuffer) : ((ByteBuffer[]) xVar2.c)[iDequeueInputBuffer];
                    cVar.k();
                    if (this.f14033m0 == 1) {
                        if (!this.f14016Z) {
                            this.f14039p0 = true;
                            this.f13999H.z(this.f14020c0, 0, 4, 0L);
                            this.f14020c0 = -1;
                            cVar.f3875d = null;
                        }
                        this.f14033m0 = 2;
                        return false;
                    }
                    if (this.f14014X) {
                        this.f14014X = false;
                        cVar.f3875d.put(f13991y1);
                        this.f13999H.z(this.f14020c0, 38, 0, 0L);
                        this.f14020c0 = -1;
                        cVar.f3875d = null;
                        this.f14037o0 = true;
                        return true;
                    }
                    if (this.f14031l0 == 1) {
                        for (i15 = 0; i15 < this.f14000I.f20971n.size(); i15++) {
                            cVar.f3875d.put((byte[]) this.f14000I.f20971n.get(i15));
                        }
                        this.f14031l0 = 2;
                    }
                    ByteBuffer byteBuffer3 = cVar.f3875d;
                    bVar = cVar.c;
                    iPosition = byteBuffer3.position();
                    yVar = this.f20747b;
                    yVar.q();
                    try {
                        iR = r(yVar, cVar, 0);
                        if (h()) {
                            this.f14046s0 = this.f14044r0;
                        }
                        if (iR != -3) {
                            if (iR == -5) {
                                if (this.f14031l0 == 2) {
                                    cVar.k();
                                    this.f14031l0 = 1;
                                }
                                U(yVar);
                                return true;
                            }
                            if (cVar.b(4)) {
                                if (!this.f14037o0 || cVar.b(1)) {
                                    zB = cVar.b(Pow2.MAX_POW2);
                                    if (zB) {
                                        if (iPosition == 0) {
                                            bVar.getClass();
                                        } else {
                                            if (((int[]) bVar.f2614b) == null) {
                                                int[] iArr = new int[1];
                                                bVar.f2614b = iArr;
                                                ((MediaCodec.CryptoInfo) bVar.f2615d).numBytesOfClearData = iArr;
                                            }
                                            int[] iArr2 = (int[]) bVar.f2614b;
                                            iArr2[0] = iArr2[0] + iPosition;
                                        }
                                    }
                                    if (this.f14008Q && !zB) {
                                        byteBuffer2 = cVar.f3875d;
                                        iPosition2 = byteBuffer2.position();
                                        i11 = 0;
                                        i12 = 0;
                                        while (true) {
                                            i13 = i11 + 1;
                                            if (i13 >= iPosition2) {
                                                byteBuffer2.clear();
                                                break;
                                            }
                                            i14 = byteBuffer2.get(i11) & 255;
                                            if (i12 == 3) {
                                                if (i14 == 1 && (byteBuffer2.get(i13) & 31) == 7) {
                                                    ByteBuffer byteBufferDuplicate = byteBuffer2.duplicate();
                                                    byteBufferDuplicate.position(i11 - 3);
                                                    byteBufferDuplicate.limit(iPosition2);
                                                    byteBuffer2.position(0);
                                                    byteBuffer2.put(byteBufferDuplicate);
                                                    break;
                                                }
                                            } else if (i14 == 0) {
                                                i12++;
                                            }
                                            if (i14 != 0) {
                                                i12 = 0;
                                            }
                                            i11 = i13;
                                        }
                                        if (cVar.f3875d.position() != 0) {
                                            this.f14008Q = false;
                                        }
                                    }
                                    j = cVar.f3877f;
                                    bVar2 = this.f14017a0;
                                    if (bVar2 != null) {
                                        c1155y = this.f14053y;
                                        if (!bVar2.f13983a) {
                                            byteBuffer = cVar.f3875d;
                                            byteBuffer.getClass();
                                            i10 = 0;
                                            for (i3 = 0; i3 < 4; i3++) {
                                                i10 = (i10 << 8) | (byteBuffer.get(i3) & 255);
                                            }
                                            iH = AbstractC0236a.h(i10);
                                            if (iH == -1) {
                                                bVar2.f13983a = true;
                                                Log.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
                                                j = cVar.f3877f;
                                            } else {
                                                j2 = bVar2.f13984b;
                                                if (j2 == 0) {
                                                    j = cVar.f3877f;
                                                    bVar2.c = j;
                                                    bVar2.f13984b = ((long) iH) - 529;
                                                } else {
                                                    long j3 = (1000000 * j2) / ((long) c1155y.f20981z);
                                                    bVar2.f13984b = j2 + ((long) iH);
                                                    j = bVar2.c + j3;
                                                }
                                            }
                                        }
                                    }
                                    if (cVar.b(Integer.MIN_VALUE)) {
                                        this.f14047t.add(Long.valueOf(j));
                                    }
                                    if (this.f14052v0) {
                                        this.f14045s.a(j, this.f14053y);
                                        this.f14052v0 = false;
                                    }
                                    if (this.f14017a0 != null) {
                                        this.f14044r0 = Math.max(this.f14044r0, cVar.f3877f);
                                    } else {
                                        this.f14044r0 = Math.max(this.f14044r0, j);
                                    }
                                    cVar.o();
                                    if (cVar.b(ClientDefaults.MAX_MSG_SIZE)) {
                                        N(cVar);
                                    }
                                    Y(cVar);
                                    try {
                                        if (zB) {
                                            ((MediaCodec) this.f13999H.f22065b).queueSecureInputBuffer(this.f14020c0, 0, (MediaCodec.CryptoInfo) bVar.f2615d, j, 0);
                                        } else {
                                            this.f13999H.z(this.f14020c0, cVar.f3875d.limit(), 0, j);
                                        }
                                        this.f14020c0 = -1;
                                        cVar.f3875d = null;
                                        this.f14037o0 = true;
                                        this.f14031l0 = 0;
                                        this.f14029k1.getClass();
                                        return true;
                                    } catch (MediaCodec.CryptoException e10) {
                                        throw e(e10, this.f14053y, false, AbstractC1137f.a(e10.getErrorCode()));
                                    }
                                }
                                cVar.k();
                                if (this.f14031l0 == 2) {
                                    this.f14031l0 = 1;
                                    return true;
                                }
                                return true;
                            }
                            if (this.f14031l0 == 2) {
                                cVar.k();
                                this.f14031l0 = 1;
                            }
                            this.f14048t0 = true;
                            if (!this.f14037o0) {
                                Z();
                                return false;
                            }
                            try {
                                if (this.f14016Z) {
                                    this.f14039p0 = true;
                                    this.f13999H.z(this.f14020c0, 0, 4, 0L);
                                    this.f14020c0 = -1;
                                    cVar.f3875d = null;
                                    return false;
                                }
                            } catch (MediaCodec.CryptoException e11) {
                                throw e(e11, this.f14053y, false, AbstractC1137f.a(e11.getErrorCode()));
                            }
                        }
                    } catch (DecoderInputBuffer$InsufficientCapacityException e12) {
                        R(e12);
                        b0(0);
                        F();
                        return true;
                    }
                }
            } else {
                if (this.f14033m0 == 1) {
                    if (!this.f14016Z) {
                        this.f14039p0 = true;
                        this.f13999H.z(this.f14020c0, 0, 4, 0L);
                        this.f14020c0 = -1;
                        cVar.f3875d = null;
                    }
                    this.f14033m0 = 2;
                    return false;
                }
                if (this.f14014X) {
                    this.f14014X = false;
                    cVar.f3875d.put(f13991y1);
                    this.f13999H.z(this.f14020c0, 38, 0, 0L);
                    this.f14020c0 = -1;
                    cVar.f3875d = null;
                    this.f14037o0 = true;
                    return true;
                }
                if (this.f14031l0 == 1) {
                    while (i15 < this.f14000I.f20971n.size()) {
                        cVar.f3875d.put((byte[]) this.f14000I.f20971n.get(i15));
                    }
                    this.f14031l0 = 2;
                }
                ByteBuffer byteBuffer4 = cVar.f3875d;
                bVar = cVar.c;
                iPosition = byteBuffer4.position();
                yVar = this.f20747b;
                yVar.q();
                iR = r(yVar, cVar, 0);
                if (h()) {
                    this.f14046s0 = this.f14044r0;
                }
                if (iR != -3) {
                    if (iR == -5) {
                        if (this.f14031l0 == 2) {
                            cVar.k();
                            this.f14031l0 = 1;
                        }
                        U(yVar);
                        return true;
                    }
                    if (cVar.b(4)) {
                        if (this.f14037o0) {
                            zB = cVar.b(Pow2.MAX_POW2);
                            if (zB) {
                                if (iPosition == 0) {
                                    bVar.getClass();
                                } else {
                                    if (((int[]) bVar.f2614b) == null) {
                                        int[] iArr3 = new int[1];
                                        bVar.f2614b = iArr3;
                                        ((MediaCodec.CryptoInfo) bVar.f2615d).numBytesOfClearData = iArr3;
                                    }
                                    int[] iArr4 = (int[]) bVar.f2614b;
                                    iArr4[0] = iArr4[0] + iPosition;
                                }
                            }
                            if (this.f14008Q) {
                                byteBuffer2 = cVar.f3875d;
                                iPosition2 = byteBuffer2.position();
                                i11 = 0;
                                i12 = 0;
                                while (true) {
                                    i13 = i11 + 1;
                                    if (i13 >= iPosition2) {
                                        byteBuffer2.clear();
                                        break;
                                    }
                                    i14 = byteBuffer2.get(i11) & 255;
                                    if (i12 == 3) {
                                        if (i14 == 1) {
                                            ByteBuffer byteBufferDuplicate2 = byteBuffer2.duplicate();
                                            byteBufferDuplicate2.position(i11 - 3);
                                            byteBufferDuplicate2.limit(iPosition2);
                                            byteBuffer2.position(0);
                                            byteBuffer2.put(byteBufferDuplicate2);
                                            break;
                                        }
                                    } else if (i14 == 0) {
                                        i12++;
                                    }
                                    if (i14 != 0) {
                                        i12 = 0;
                                    }
                                    i11 = i13;
                                }
                                if (cVar.f3875d.position() != 0) {
                                    this.f14008Q = false;
                                }
                            }
                            j = cVar.f3877f;
                            bVar2 = this.f14017a0;
                            if (bVar2 != null) {
                                c1155y = this.f14053y;
                                if (!bVar2.f13983a) {
                                    byteBuffer = cVar.f3875d;
                                    byteBuffer.getClass();
                                    i10 = 0;
                                    while (i3 < 4) {
                                        i10 = (i10 << 8) | (byteBuffer.get(i3) & 255);
                                    }
                                    iH = AbstractC0236a.h(i10);
                                    if (iH == -1) {
                                        bVar2.f13983a = true;
                                        Log.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
                                        j = cVar.f3877f;
                                    } else {
                                        j2 = bVar2.f13984b;
                                        if (j2 == 0) {
                                            j = cVar.f3877f;
                                            bVar2.c = j;
                                            bVar2.f13984b = ((long) iH) - 529;
                                        } else {
                                            long j9 = (1000000 * j2) / ((long) c1155y.f20981z);
                                            bVar2.f13984b = j2 + ((long) iH);
                                            j = bVar2.c + j9;
                                        }
                                    }
                                }
                            }
                            if (cVar.b(Integer.MIN_VALUE)) {
                                this.f14047t.add(Long.valueOf(j));
                            }
                            if (this.f14052v0) {
                                this.f14045s.a(j, this.f14053y);
                                this.f14052v0 = false;
                            }
                            if (this.f14017a0 != null) {
                                this.f14044r0 = Math.max(this.f14044r0, cVar.f3877f);
                            } else {
                                this.f14044r0 = Math.max(this.f14044r0, j);
                            }
                            cVar.o();
                            if (cVar.b(ClientDefaults.MAX_MSG_SIZE)) {
                                N(cVar);
                            }
                            Y(cVar);
                            if (zB) {
                                ((MediaCodec) this.f13999H.f22065b).queueSecureInputBuffer(this.f14020c0, 0, (MediaCodec.CryptoInfo) bVar.f2615d, j, 0);
                            } else {
                                this.f13999H.z(this.f14020c0, cVar.f3875d.limit(), 0, j);
                            }
                            this.f14020c0 = -1;
                            cVar.f3875d = null;
                            this.f14037o0 = true;
                            this.f14031l0 = 0;
                            this.f14029k1.getClass();
                            return true;
                        }
                        zB = cVar.b(Pow2.MAX_POW2);
                        if (zB) {
                            if (iPosition == 0) {
                                bVar.getClass();
                            } else {
                                if (((int[]) bVar.f2614b) == null) {
                                    int[] iArr5 = new int[1];
                                    bVar.f2614b = iArr5;
                                    ((MediaCodec.CryptoInfo) bVar.f2615d).numBytesOfClearData = iArr5;
                                }
                                int[] iArr6 = (int[]) bVar.f2614b;
                                iArr6[0] = iArr6[0] + iPosition;
                            }
                        }
                        if (this.f14008Q) {
                            byteBuffer2 = cVar.f3875d;
                            iPosition2 = byteBuffer2.position();
                            i11 = 0;
                            i12 = 0;
                            while (true) {
                                i13 = i11 + 1;
                                if (i13 >= iPosition2) {
                                    byteBuffer2.clear();
                                    break;
                                }
                                i14 = byteBuffer2.get(i11) & 255;
                                if (i12 == 3) {
                                    if (i14 == 1) {
                                        ByteBuffer byteBufferDuplicate3 = byteBuffer2.duplicate();
                                        byteBufferDuplicate3.position(i11 - 3);
                                        byteBufferDuplicate3.limit(iPosition2);
                                        byteBuffer2.position(0);
                                        byteBuffer2.put(byteBufferDuplicate3);
                                        break;
                                    }
                                } else if (i14 == 0) {
                                    i12++;
                                }
                                if (i14 != 0) {
                                    i12 = 0;
                                }
                                i11 = i13;
                            }
                            if (cVar.f3875d.position() != 0) {
                                this.f14008Q = false;
                            }
                        }
                        j = cVar.f3877f;
                        bVar2 = this.f14017a0;
                        if (bVar2 != null) {
                            c1155y = this.f14053y;
                            if (!bVar2.f13983a) {
                                byteBuffer = cVar.f3875d;
                                byteBuffer.getClass();
                                i10 = 0;
                                while (i3 < 4) {
                                    i10 = (i10 << 8) | (byteBuffer.get(i3) & 255);
                                }
                                iH = AbstractC0236a.h(i10);
                                if (iH == -1) {
                                    bVar2.f13983a = true;
                                    Log.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
                                    j = cVar.f3877f;
                                } else {
                                    j2 = bVar2.f13984b;
                                    if (j2 == 0) {
                                        j = cVar.f3877f;
                                        bVar2.c = j;
                                        bVar2.f13984b = ((long) iH) - 529;
                                    } else {
                                        long j10 = (1000000 * j2) / ((long) c1155y.f20981z);
                                        bVar2.f13984b = j2 + ((long) iH);
                                        j = bVar2.c + j10;
                                    }
                                }
                            }
                        }
                        if (cVar.b(Integer.MIN_VALUE)) {
                            this.f14047t.add(Long.valueOf(j));
                        }
                        if (this.f14052v0) {
                            this.f14045s.a(j, this.f14053y);
                            this.f14052v0 = false;
                        }
                        if (this.f14017a0 != null) {
                            this.f14044r0 = Math.max(this.f14044r0, cVar.f3877f);
                        } else {
                            this.f14044r0 = Math.max(this.f14044r0, j);
                        }
                        cVar.o();
                        if (cVar.b(ClientDefaults.MAX_MSG_SIZE)) {
                            N(cVar);
                        }
                        Y(cVar);
                        if (zB) {
                            ((MediaCodec) this.f13999H.f22065b).queueSecureInputBuffer(this.f14020c0, 0, (MediaCodec.CryptoInfo) bVar.f2615d, j, 0);
                        } else {
                            this.f13999H.z(this.f14020c0, cVar.f3875d.limit(), 0, j);
                        }
                        this.f14020c0 = -1;
                        cVar.f3875d = null;
                        this.f14037o0 = true;
                        this.f14031l0 = 0;
                        this.f14029k1.getClass();
                        return true;
                        return true;
                    }
                    if (this.f14031l0 == 2) {
                        cVar.k();
                        this.f14031l0 = 1;
                    }
                    this.f14048t0 = true;
                    if (!this.f14037o0) {
                        Z();
                        return false;
                    }
                    if (this.f14016Z) {
                        this.f14039p0 = true;
                        this.f13999H.z(this.f14020c0, 0, 4, 0L);
                        this.f14020c0 = -1;
                        cVar.f3875d = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void F() {
        try {
            ((MediaCodec) this.f13999H.f22065b).flush();
        } finally {
            e0();
        }
    }

    public final boolean G() {
        if (this.f13999H == null) {
            return false;
        }
        if (this.f14035n0 == 3 || this.f14009R || ((this.f14010S && !this.f14042q0) || (this.f14011T && this.f14039p0))) {
            c0();
            return true;
        }
        F();
        return false;
    }

    public final List H(boolean z10) {
        C1155y c1155y = this.f14053y;
        e eVar = this.f14032m;
        List listK = K(eVar, c1155y, z10);
        if (!listK.isEmpty() || !z10) {
            return listK;
        }
        List listK2 = K(eVar, this.f14053y, false);
        if (!listK2.isEmpty()) {
            String str = this.f14053y.f20969l;
            String strValueOf = String.valueOf(listK2);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + AbstractC1141j.b(99, str));
            sb2.append("Drm session requires secure decoder for ");
            sb2.append(str);
            sb2.append(", but no secure decoder available. Trying to proceed with ");
            sb2.append(strValueOf);
            sb2.append(".");
            Log.w("MediaCodecRenderer", sb2.toString());
        }
        return listK2;
    }

    public boolean I() {
        return false;
    }

    public abstract float J(float f10, C1155y[] c1155yArr);

    public abstract List K(e eVar, C1155y c1155y, boolean z10);

    public final k L(a aVar) {
        aVar.getClass();
        return null;
    }

    public abstract D1.e M(c cVar, C1155y c1155y, MediaCrypto mediaCrypto, float f10);

    /* JADX WARN: Code duplicated, block: B:116:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x0186  */
    public final void O(c cVar, MediaCrypto mediaCrypto) {
        float fJ;
        int i3;
        boolean z10;
        boolean z11;
        String str = cVar.f13985a;
        int i10 = G.f575a;
        if (i10 < 23) {
            fJ = -1.0f;
        } else {
            float f10 = this.f13998G;
            C1155y[] c1155yArr = this.f20751g;
            c1155yArr.getClass();
            fJ = J(f10, c1155yArr);
        }
        float f11 = fJ > this.f14034n ? fJ : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strValueOf = String.valueOf(str);
        AbstractC0166a.c(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
        D1.e eVarM = M(cVar, this.f14053y, mediaCrypto, f11);
        this.f14030l.getClass();
        MediaCodec mediaCodecA = null;
        try {
            mediaCodecA = l.a(eVarM);
            AbstractC0166a.c("configureCodec");
            mediaCodecA.configure((MediaFormat) eVarM.c, (Surface) eVarM.f802d, (MediaCrypto) eVarM.f803e, 0);
            AbstractC0166a.m();
            AbstractC0166a.c("startCodec");
            mediaCodecA.start();
            AbstractC0166a.m();
            x xVar = new x(mediaCodecA);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f13999H = xVar;
            this.f14006O = cVar;
            this.f14003L = f11;
            this.f14000I = this.f14053y;
            if (i10 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = G.f577d;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i3 = 2;
                } else if (i10 < 24) {
                    i3 = 0;
                } else {
                    i3 = 0;
                }
            } else if (i10 < 24 || !("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                i3 = 0;
            } else {
                String str3 = G.f576b;
                if ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
            }
            this.f14007P = i3;
            this.f14008Q = i10 < 21 && this.f14000I.f20971n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
            this.f14009R = i10 < 18 || (i10 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i10 == 19 && G.f577d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
            this.f14010S = i10 == 29 && "c2.android.aac.decoder".equals(str);
            if (i10 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
                if (i10 <= 19) {
                    String str4 = G.f576b;
                    z10 = ("hb2000".equals(str4) || "stvm8".equals(str4)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str));
                }
            }
            this.f14011T = z10;
            this.f14012U = i10 == 21 && "OMX.google.aac.decoder".equals(str);
            if (i10 < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(G.c)) {
                String str5 = G.f576b;
                if (str5.startsWith("baffin") || str5.startsWith("grand") || str5.startsWith("fortuna") || str5.startsWith("gprimelte") || str5.startsWith("j2y18lte") || str5.startsWith("ms01")) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            this.V = z11;
            this.f14013W = i10 <= 18 && this.f14000I.f20980y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
            this.f14016Z = (i10 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i10 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i10 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || (("Amazon".equals(G.c) && "AFTS".equals(G.f577d) && cVar.f13989f) || I()));
            if ("c2.android.mp3.decoder".equals(str)) {
                this.f14017a0 = new b();
            }
            if (this.f20749e == 2) {
                this.f14018b0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f14029k1.getClass();
            S(jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime, str);
        } catch (IOException | RuntimeException e10) {
            if (mediaCodecA != null) {
                mediaCodecA.release();
            }
            throw e10;
        }
    }

    public final void P() {
        C1155y c1155y;
        if (this.f13999H != null || this.f14025h0 || (c1155y = this.f14053y) == null) {
            return;
        }
        if (this.f13993B == null && i0(c1155y)) {
            C1155y c1155y2 = this.f14053y;
            B();
            String str = c1155y2.f20969l;
            boolean zEquals = "audio/mp4a-latm".equals(str);
            a aVar = this.f14043r;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                aVar.getClass();
                aVar.k = 32;
            } else {
                aVar.getClass();
                aVar.k = 1;
            }
            this.f14025h0 = true;
            return;
        }
        g0(this.f13993B);
        String str2 = this.f14053y.f20969l;
        a aVar2 = this.f13992A;
        if (aVar2 != null) {
            if (this.f13994C == null) {
                L(aVar2);
                if (this.f13992A.D() == null) {
                    return;
                }
            }
            if (k.f4204a) {
                int iF = this.f13992A.F();
                if (iF == 1) {
                    DrmSession$DrmSessionException drmSession$DrmSessionExceptionD = this.f13992A.D();
                    drmSession$DrmSessionExceptionD.getClass();
                    throw e(drmSession$DrmSessionExceptionD, this.f14053y, false, drmSession$DrmSessionExceptionD.errorCode);
                }
                if (iF != 4) {
                    return;
                }
            }
        }
        try {
            Q(this.f13994C, this.f13995D);
        } catch (MediaCodecRenderer$DecoderInitializationException e10) {
            throw e(e10, this.f14053y, false, 4001);
        }
    }

    public final void Q(MediaCrypto mediaCrypto, boolean z10) throws MediaCodecRenderer$DecoderInitializationException {
        if (this.f14004M == null) {
            try {
                List listH = H(z10);
                this.f14004M = new ArrayDeque();
                if (!listH.isEmpty()) {
                    this.f14004M.add((c) listH.get(0));
                }
                this.f14005N = null;
            } catch (MediaCodecUtil$DecoderQueryException e10) {
                throw new MediaCodecRenderer$DecoderInitializationException(this.f14053y, e10, z10, -49998);
            }
        }
        if (this.f14004M.isEmpty()) {
            throw new MediaCodecRenderer$DecoderInitializationException(this.f14053y, (Throwable) null, z10, -49999);
        }
        while (this.f13999H == null) {
            c cVar = (c) this.f14004M.peekFirst();
            if (!h0(cVar)) {
                return;
            }
            try {
                O(cVar, mediaCrypto);
            } catch (Exception e11) {
                String strValueOf = String.valueOf(cVar);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 30);
                sb2.append("Failed to initialize decoder: ");
                sb2.append(strValueOf);
                AbstractC0166a.w("MediaCodecRenderer", sb2.toString(), e11);
                this.f14004M.removeFirst();
                MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException(this.f14053y, e11, z10, cVar);
                R(mediaCodecRenderer$DecoderInitializationException);
                if (this.f14005N == null) {
                    this.f14005N = mediaCodecRenderer$DecoderInitializationException;
                } else {
                    this.f14005N = this.f14005N.copyWithFallbackException(mediaCodecRenderer$DecoderInitializationException);
                }
                if (this.f14004M.isEmpty()) {
                    throw this.f14005N;
                }
            }
        }
        this.f14004M = null;
    }

    public abstract void R(Exception exc);

    public abstract void S(long j, long j2, String str);

    public abstract void T(String str);

    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    public O3.d U(y yVar) {
        boolean z10;
        boolean z11 = true;
        this.f14052v0 = true;
        C1155y c1155y = (C1155y) yVar.c;
        c1155y.getClass();
        int i3 = 0;
        if (c1155y.f20969l == null) {
            throw e(new IllegalArgumentException(), c1155y, false, 4005);
        }
        a aVar = (a) yVar.f19568b;
        a aVar2 = this.f13993B;
        if (aVar2 != aVar) {
            if (aVar != null) {
                aVar.y(null);
            }
            if (aVar2 != null) {
                aVar2.M(null);
            }
        }
        this.f13993B = aVar;
        this.f14053y = c1155y;
        if (this.f14025h0) {
            this.f14028j0 = true;
            return null;
        }
        x xVar = this.f13999H;
        if (xVar == null) {
            this.f14004M = null;
            P();
            return null;
        }
        c cVar = this.f14006O;
        C1155y c1155y2 = this.f14000I;
        a aVar3 = this.f13992A;
        if (aVar3 == aVar) {
            z10 = false;
        } else {
            if (aVar != null && aVar3 != null && G.f575a >= 23) {
                UUID uuid = AbstractC1137f.f20784b;
                if (!uuid.equals(aVar3.E()) && !uuid.equals(aVar.E())) {
                    L(aVar);
                }
            }
            z10 = true;
        }
        if (z10) {
            if (this.f14037o0) {
                this.f14033m0 = 1;
                this.f14035n0 = 3;
            } else {
                c0();
                P();
            }
            return new O3.d(cVar.f13985a, c1155y2, c1155y, 0, 128);
        }
        boolean z12 = this.f13993B != this.f13992A;
        AbstractC0166a.i(!z12 || G.f575a >= 23);
        O3.d dVarZ = z(cVar, c1155y2, c1155y);
        int i10 = dVarZ.f3882d;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException();
                    }
                    if (k0(c1155y)) {
                        this.f14000I = c1155y;
                        if (z12 && !C()) {
                            i3 = 2;
                        }
                    } else {
                        i3 = 16;
                    }
                } else if (k0(c1155y)) {
                    this.k0 = true;
                    this.f14031l0 = 1;
                    int i11 = this.f14007P;
                    if (i11 != 2 && (i11 != 1 || c1155y.f20974q != c1155y2.f20974q || c1155y.f20975r != c1155y2.f20975r)) {
                        z11 = false;
                    }
                    this.f14014X = z11;
                    this.f14000I = c1155y;
                    if (z12 && !C()) {
                        i3 = 2;
                    }
                } else {
                    i3 = 16;
                }
            } else if (k0(c1155y)) {
                this.f14000I = c1155y;
                if (!z12) {
                    if (this.f14037o0) {
                        this.f14033m0 = 1;
                        if (this.f14009R || this.f14011T) {
                            this.f14035n0 = 3;
                            z11 = false;
                        } else {
                            this.f14035n0 = 1;
                        }
                    }
                    if (!z11) {
                        i3 = 2;
                    }
                } else if (!C()) {
                    i3 = 2;
                }
            } else {
                i3 = 16;
            }
        } else if (this.f14037o0) {
            this.f14033m0 = 1;
            this.f14035n0 = 3;
        } else {
            c0();
            P();
        }
        if (i10 == 0 || (this.f13999H == xVar && this.f14035n0 != 3)) {
            return dVarZ;
        }
        return new O3.d(cVar.f13985a, c1155y2, c1155y, 0, i3);
    }

    public abstract void V(C1155y c1155y, MediaFormat mediaFormat);

    public void W(long j) {
        while (true) {
            int i3 = this.x1;
            if (i3 == 0) {
                return;
            }
            long[] jArr = this.x;
            if (j < jArr[0]) {
                return;
            }
            long[] jArr2 = this.f14051v;
            this.f14040p1 = jArr2[0];
            long[] jArr3 = this.w;
            this.v1 = jArr3[0];
            int i10 = i3 - 1;
            this.x1 = i10;
            System.arraycopy(jArr2, 1, jArr2, 0, i10);
            System.arraycopy(jArr3, 1, jArr3, 0, this.x1);
            System.arraycopy(jArr, 1, jArr, 0, this.x1);
            X();
        }
    }

    public abstract void X();

    public abstract void Y(c cVar);

    public final void Z() throws ExoPlaybackException {
        int i3 = this.f14035n0;
        if (i3 == 1) {
            F();
            return;
        }
        if (i3 == 2) {
            F();
            l0();
        } else if (i3 != 3) {
            this.f14050u0 = true;
            d0();
        } else {
            c0();
            P();
        }
    }

    public abstract boolean a0(long j, long j2, x xVar, ByteBuffer byteBuffer, int i3, int i10, int i11, long j3, boolean z10, boolean z11, C1155y c1155y);

    public final boolean b0(int i3) throws ExoPlaybackException {
        y yVar = this.f20747b;
        yVar.q();
        c cVar = this.f14036o;
        cVar.k();
        int iR = r(yVar, cVar, i3 | 4);
        if (iR == -5) {
            U(yVar);
            return true;
        }
        if (iR != -4 || !cVar.b(4)) {
            return false;
        }
        this.f14048t0 = true;
        Z();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c0() {
        try {
            x xVar = this.f13999H;
            if (xVar != null) {
                xVar.c = null;
                xVar.f22066d = null;
                ((MediaCodec) xVar.f22065b).release();
                this.f14029k1.getClass();
                T(this.f14006O.f13985a);
            }
            this.f13999H = null;
            try {
                MediaCrypto mediaCrypto = this.f13994C;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f13994C = null;
                g0(null);
                f0();
            }
        } catch (Throwable th) {
            this.f13999H = null;
            try {
                MediaCrypto mediaCrypto2 = this.f13994C;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f13994C = null;
                g0(null);
                f0();
            }
        }
    }

    public void e0() {
        this.f14020c0 = -1;
        this.f14038p.f3875d = null;
        this.f14021d0 = -1;
        this.f14022e0 = null;
        this.f14018b0 = -9223372036854775807L;
        this.f14039p0 = false;
        this.f14037o0 = false;
        this.f14014X = false;
        this.f14015Y = false;
        this.f14023f0 = false;
        this.f14024g0 = false;
        this.f14047t.clear();
        this.f14044r0 = -9223372036854775807L;
        this.f14046s0 = -9223372036854775807L;
        b bVar = this.f14017a0;
        if (bVar != null) {
            bVar.f13984b = 0L;
            bVar.c = 0L;
            bVar.f13983a = false;
        }
        this.f14033m0 = 0;
        this.f14035n0 = 0;
        this.f14031l0 = this.k0 ? 1 : 0;
    }

    public final void f0() {
        e0();
        this.f14027i1 = null;
        this.f14017a0 = null;
        this.f14004M = null;
        this.f14006O = null;
        this.f14000I = null;
        this.f14001J = null;
        this.f14002K = false;
        this.f14042q0 = false;
        this.f14003L = -1.0f;
        this.f14007P = 0;
        this.f14008Q = false;
        this.f14009R = false;
        this.f14010S = false;
        this.f14011T = false;
        this.f14012U = false;
        this.V = false;
        this.f14013W = false;
        this.f14016Z = false;
        this.k0 = false;
        this.f14031l0 = 0;
        this.f13995D = false;
    }

    public final void g0(a aVar) {
        a aVar2 = this.f13992A;
        if (aVar2 != aVar) {
            if (aVar != null) {
                aVar.y(null);
            }
            if (aVar2 != null) {
                aVar2.M(null);
            }
        }
        this.f13992A = aVar;
    }

    public boolean h0(c cVar) {
        return true;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public boolean i() {
        return this.f14050u0;
    }

    public boolean i0(C1155y c1155y) {
        return false;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public boolean j() {
        boolean zIsReady;
        if (this.f14053y != null) {
            if (h()) {
                zIsReady = this.j;
            } else {
                H h10 = this.f20750f;
                h10.getClass();
                zIsReady = h10.isReady();
            }
            if (!zIsReady) {
                if ((this.f14021d0 >= 0) || (this.f14018b0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f14018b0)) {
                }
            }
            return true;
        }
        return false;
    }

    public abstract int j0(e eVar, C1155y c1155y);

    public final boolean k0(C1155y c1155y) {
        if (G.f575a >= 23 && this.f13999H != null && this.f14035n0 != 3 && this.f20749e != 0) {
            float f10 = this.f13998G;
            C1155y[] c1155yArr = this.f20751g;
            c1155yArr.getClass();
            float fJ = J(f10, c1155yArr);
            float f11 = this.f14003L;
            if (f11 != fJ) {
                if (fJ == -1.0f) {
                    if (this.f14037o0) {
                        this.f14033m0 = 1;
                        this.f14035n0 = 3;
                        return false;
                    }
                    c0();
                    P();
                    return false;
                }
                if (f11 != -1.0f || fJ > this.f14034n) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fJ);
                    this.f13999H.D(bundle);
                    this.f14003L = fJ;
                }
            }
        }
        return true;
    }

    public final void l0() throws ExoPlaybackException {
        try {
            MediaCrypto mediaCrypto = this.f13994C;
            L(this.f13993B).getClass();
            mediaCrypto.setMediaDrmSession(null);
            g0(this.f13993B);
            this.f14033m0 = 0;
            this.f14035n0 = 0;
        } catch (MediaCryptoException e10) {
            throw e(e10, this.f14053y, false, 6006);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public void m(long j, boolean z10) {
        int i3;
        this.f14048t0 = false;
        this.f14050u0 = false;
        this.f14019b1 = false;
        if (this.f14025h0) {
            this.f14043r.k();
            this.f14041q.k();
            this.f14026i0 = false;
        } else if (G()) {
            P();
        }
        D d10 = this.f14045s;
        synchronized (d10) {
            i3 = d10.c;
        }
        if (i3 > 0) {
            this.f14052v0 = true;
        }
        this.f14045s.c();
        int i10 = this.x1;
        if (i10 != 0) {
            int i11 = i10 - 1;
            this.v1 = this.w[i11];
            this.f14040p1 = this.f14051v[i11];
            this.x1 = 0;
        }
    }

    public final void m0(long j) {
        Object objK;
        Object objL;
        D d10 = this.f14045s;
        synchronized (d10) {
            objK = d10.k(j, true);
        }
        C1155y c1155y = (C1155y) objK;
        if (c1155y == null && this.f14002K) {
            D d11 = this.f14045s;
            synchronized (d11) {
                objL = d11.c == 0 ? null : d11.l();
            }
            c1155y = (C1155y) objL;
        }
        if (c1155y != null) {
            this.f14054z = c1155y;
        } else if (!this.f14002K || this.f14054z == null) {
            return;
        }
        V(this.f14054z, this.f14001J);
        this.f14002K = false;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void q(C1155y[] c1155yArr, long j, long j2) {
        if (this.v1 == -9223372036854775807L) {
            AbstractC0166a.i(this.f14040p1 == -9223372036854775807L);
            this.f14040p1 = j;
            this.v1 = j2;
            return;
        }
        int i3 = this.x1;
        long[] jArr = this.w;
        if (i3 == jArr.length) {
            long j3 = jArr[i3 - 1];
            StringBuilder sb2 = new StringBuilder(65);
            sb2.append("Too many stream changes, so dropping offset: ");
            sb2.append(j3);
            Log.w("MediaCodecRenderer", sb2.toString());
        } else {
            this.x1 = i3 + 1;
        }
        int i10 = this.x1 - 1;
        this.f14051v[i10] = j;
        jArr[i10] = j2;
        this.x[i10] = this.f14044r0;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void s(long j, long j2) throws ExoPlaybackException {
        boolean z10 = false;
        if (this.f14019b1) {
            this.f14019b1 = false;
            Z();
        }
        ExoPlaybackException exoPlaybackException = this.f14027i1;
        if (exoPlaybackException != null) {
            this.f14027i1 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.f14050u0) {
                d0();
                return;
            }
            if (this.f14053y != null || b0(2)) {
                P();
                if (this.f14025h0) {
                    AbstractC0166a.c("bypassRender");
                    while (y(j, j2)) {
                    }
                    AbstractC0166a.m();
                } else if (this.f13999H != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    AbstractC0166a.c("drainAndFeed");
                    while (D(j, j2)) {
                        long j3 = this.f13996E;
                        if (!(j3 == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < j3)) {
                            break;
                        }
                    }
                    while (E()) {
                        long j9 = this.f13996E;
                        if (!(j9 == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < j9)) {
                            break;
                        }
                    }
                    AbstractC0166a.m();
                } else {
                    this.f14029k1.getClass();
                    H h10 = this.f20750f;
                    h10.getClass();
                    h10.n(j - this.f20752h);
                    b0(1);
                }
                synchronized (this.f14029k1) {
                }
            }
        } catch (IllegalStateException e10) {
            int i3 = G.f575a;
            if (i3 < 21 || !(e10 instanceof MediaCodec.CodecException)) {
                StackTraceElement[] stackTrace = e10.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e10;
                }
            }
            R(e10);
            if (i3 >= 21) {
                if (e10 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e10).isRecoverable() : false) {
                    z10 = true;
                }
            }
            if (z10) {
                c0();
            }
            throw e(A(e10, this.f14006O), this.f14053y, z10, 4003);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public void v(float f10, float f11) {
        this.f13997F = f10;
        this.f13998G = f11;
        k0(this.f14000I);
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final int w(C1155y c1155y) throws ExoPlaybackException {
        try {
            return j0(this.f14032m, c1155y);
        } catch (MediaCodecUtil$DecoderQueryException e10) {
            throw e(e10, c1155y, false, 4002);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final int x() {
        return 8;
    }

    public final boolean y(long j, long j2) {
        a aVar;
        AbstractC0166a.i(!this.f14050u0);
        a aVar2 = this.f14043r;
        int i3 = aVar2.j;
        if (i3 > 0) {
            aVar = aVar2;
            if (!a0(j, j2, null, aVar2.f3875d, this.f14021d0, 0, i3, aVar2.f3877f, aVar2.b(Integer.MIN_VALUE), aVar2.b(4), this.f14054z)) {
                return false;
            }
            W(aVar.f13982i);
            aVar.k();
        } else {
            aVar = aVar2;
        }
        if (this.f14048t0) {
            this.f14050u0 = true;
            return false;
        }
        boolean z10 = this.f14026i0;
        c cVar = this.f14041q;
        if (z10) {
            AbstractC0166a.i(aVar.q(cVar));
            this.f14026i0 = false;
        }
        if (this.f14028j0) {
            if (aVar.j > 0) {
                return true;
            }
            B();
            this.f14028j0 = false;
            P();
            if (!this.f14025h0) {
                return false;
            }
        }
        AbstractC0166a.i(!this.f14048t0);
        y yVar = this.f20747b;
        yVar.q();
        cVar.k();
        while (true) {
            cVar.k();
            int iR = r(yVar, cVar, 0);
            if (iR == -5) {
                U(yVar);
                break;
            }
            if (iR != -4) {
                if (iR == -3) {
                    break;
                }
                throw new IllegalStateException();
            }
            if (cVar.b(4)) {
                this.f14048t0 = true;
                break;
            }
            if (this.f14052v0) {
                C1155y c1155y = this.f14053y;
                c1155y.getClass();
                this.f14054z = c1155y;
                V(c1155y, null);
                this.f14052v0 = false;
            }
            cVar.o();
            if (!aVar.q(cVar)) {
                this.f14026i0 = true;
                break;
            }
        }
        if (aVar.j > 0) {
            aVar.o();
        }
        return aVar.j > 0 || this.f14048t0 || this.f14028j0;
    }

    public abstract O3.d z(c cVar, C1155y c1155y, C1155y c1155y2);

    public void d0() {
    }

    public void N(c cVar) {
    }
}
