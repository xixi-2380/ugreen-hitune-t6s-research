package org.bouncycastle.jcajce.util;

import C4.AbstractC0166a;
import C4.w;
import N3.y;
import Nb.A;
import Ob.i;
import R1.C0245b;
import R1.D;
import R1.E;
import R1.r;
import R1.s;
import R1.x;
import R3.u;
import T5.n;
import W3.c;
import W3.e;
import W3.f;
import Z1.p;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.SparseArray;
import android.view.GestureDetector;
import androidx.appcompat.widget.InterfaceC0312a0;
import androidx.collection.k;
import androidx.compose.animation.core.AbstractC0385m;
import androidx.compose.animation.core.InterfaceC0386n;
import androidx.compose.animation.core.d0;
import androidx.compose.animation.core.f0;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.input.pointer.o;
import androidx.recyclerview.widget.J;
import coil.request.d;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener;
import com.facebook.hermes.intl.Constants;
import com.facebook.imagepipeline.cache.l;
import com.facebook.imagepipeline.cache.m;
import com.google.android.exoplayer2.AbstractC1137f;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.jieli.jl_rcsp.constant.Command;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.tencent.mars.xlog.Log;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.ugreen.data.EnvData;
import com.ugreen.download.g;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dialog.F;
import com.ugreen.iot.ui.user.EnvActivity;
import com.yalantis.ucrop.view.CropImageView;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.io.InputStream;
import java.security.Security;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.kotlin.q;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a implements b, q, i, A, s, D, InterfaceC0312a0, f0, d, l, Z4.a, OnBtInitStateListener, g, com.ugreen.iot.base.g {
    public static volatile BouncyCastleProvider c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f36565b;

    public a(int i3) {
        Cloneable provider;
        this.f36564a = i3;
        switch (i3) {
            case 19:
                this.f36565b = new SparseArray(10);
                return;
            case 20:
                this.f36565b = new k((Object) null);
                return;
            case 21:
            case 22:
            default:
                synchronized (a.class) {
                    try {
                        provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
                        if (!(provider instanceof BouncyCastleProvider)) {
                            if (c == null) {
                                c = new BouncyCastleProvider();
                            }
                            provider = c;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                this.f36565b = (BouncyCastleProvider) provider;
                return;
            case 23:
                this.f36565b = new HashMap();
                new HashMap();
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x02a1  */
    public void A(int i3, int i10, R3.k kVar) throws ParserException {
        int i11;
        int i12;
        int i13;
        long j;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        e eVar = (e) this.f36565b;
        f fVar = eVar.f5529b;
        SparseArray sparseArray = eVar.c;
        w wVar = eVar.f5535i;
        w wVar2 = eVar.f5533g;
        int i19 = 1;
        int i20 = 0;
        if (i3 != 161 && i3 != 163) {
            if (i3 == 165) {
                if (eVar.f5508G != 2) {
                    return;
                }
                c cVar = (c) sparseArray.get(eVar.f5514M);
                int i21 = eVar.f5517P;
                w wVar3 = eVar.f5538n;
                if (i21 != 4 || !"V_VP9".equals(cVar.f5471b)) {
                    kVar.m(i10);
                    return;
                } else {
                    wVar3.x(i10);
                    kVar.readFully(wVar3.f646b, 0, i10);
                    return;
                }
            }
            if (i3 == 16877) {
                eVar.d(i3);
                c cVar2 = eVar.f5545u;
                int i22 = cVar2.f5475g;
                if (i22 != 1685485123 && i22 != 1685480259) {
                    kVar.m(i10);
                    return;
                }
                byte[] bArr = new byte[i10];
                cVar2.f5459N = bArr;
                kVar.readFully(bArr, 0, i10);
                return;
            }
            if (i3 == 16981) {
                eVar.d(i3);
                byte[] bArr2 = new byte[i10];
                eVar.f5545u.f5477i = bArr2;
                kVar.readFully(bArr2, 0, i10);
                return;
            }
            if (i3 == 18402) {
                byte[] bArr3 = new byte[i10];
                kVar.readFully(bArr3, 0, i10);
                eVar.d(i3);
                eVar.f5545u.j = new u(1, 0, 0, bArr3);
                return;
            }
            if (i3 == 21419) {
                Arrays.fill(wVar.f646b, (byte) 0);
                kVar.readFully(wVar.f646b, 4 - i10, i10);
                wVar.A(0);
                eVar.w = (int) wVar.r();
                return;
            }
            if (i3 == 25506) {
                eVar.d(i3);
                byte[] bArr4 = new byte[i10];
                eVar.f5545u.k = bArr4;
                kVar.readFully(bArr4, 0, i10);
                return;
            }
            if (i3 != 30322) {
                StringBuilder sb2 = new StringBuilder(26);
                sb2.append("Unexpected id: ");
                sb2.append(i3);
                throw ParserException.createForMalformedContainer(sb2.toString(), null);
            }
            eVar.d(i3);
            byte[] bArr5 = new byte[i10];
            eVar.f5545u.f5488v = bArr5;
            kVar.readFully(bArr5, 0, i10);
            return;
        }
        if (eVar.f5508G == 0) {
            eVar.f5514M = (int) fVar.b(kVar, false, true, 8);
            eVar.f5515N = fVar.c;
            eVar.f5510I = -9223372036854775807L;
            eVar.f5508G = 1;
            wVar2.x(0);
        }
        c cVar3 = (c) sparseArray.get(eVar.f5514M);
        if (cVar3 == null) {
            kVar.m(i10 - eVar.f5515N);
            eVar.f5508G = 0;
            return;
        }
        cVar3.f5468X.getClass();
        if (eVar.f5508G == 1) {
            eVar.i(kVar, 3);
            int i23 = (wVar2.f646b[2] & 6) >> 1;
            byte b10 = 255;
            if (i23 == 0) {
                eVar.f5512K = 1;
                int[] iArr = eVar.f5513L;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                eVar.f5513L = iArr;
                iArr[0] = (i10 - eVar.f5515N) - 3;
            } else {
                eVar.i(kVar, 4);
                int i24 = (wVar2.f646b[3] & 255) + 1;
                eVar.f5512K = i24;
                int[] iArr2 = eVar.f5513L;
                if (iArr2 == null) {
                    iArr2 = new int[i24];
                } else if (iArr2.length < i24) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i24)];
                }
                eVar.f5513L = iArr2;
                if (i23 == 2) {
                    int i25 = (i10 - eVar.f5515N) - 4;
                    int i26 = eVar.f5512K;
                    Arrays.fill(iArr2, 0, i26, i25 / i26);
                } else {
                    if (i23 == 1) {
                        int i27 = 0;
                        int i28 = 0;
                        int i29 = 4;
                        while (true) {
                            i15 = eVar.f5512K - 1;
                            if (i27 >= i15) {
                                break;
                            }
                            eVar.f5513L[i27] = 0;
                            while (true) {
                                i16 = i29 + 1;
                                eVar.i(kVar, i16);
                                int i30 = wVar2.f646b[i29] & 255;
                                int[] iArr3 = eVar.f5513L;
                                i17 = iArr3[i27] + i30;
                                iArr3[i27] = i17;
                                if (i30 != 255) {
                                    break;
                                } else {
                                    i29 = i16;
                                }
                            }
                            i28 += i17;
                            i27++;
                            i29 = i16;
                        }
                        eVar.f5513L[i15] = ((i10 - eVar.f5515N) - i29) - i28;
                    } else {
                        if (i23 != 3) {
                            StringBuilder sb3 = new StringBuilder(36);
                            sb3.append("Unexpected lacing value: ");
                            sb3.append(i23);
                            throw ParserException.createForMalformedContainer(sb3.toString(), null);
                        }
                        int i31 = 0;
                        int i32 = 0;
                        int i33 = 4;
                        while (true) {
                            int i34 = eVar.f5512K - i19;
                            if (i31 >= i34) {
                                i11 = i19;
                                i12 = i20;
                                eVar.f5513L[i34] = ((i10 - eVar.f5515N) - i33) - i32;
                                break;
                            }
                            eVar.f5513L[i31] = i20;
                            int i35 = i33 + 1;
                            eVar.i(kVar, i35);
                            if (wVar2.f646b[i33] == 0) {
                                throw ParserException.createForMalformedContainer("No valid varint length mask found", null);
                            }
                            int i36 = i19;
                            int i37 = i20;
                            while (true) {
                                if (i37 >= 8) {
                                    i13 = i20;
                                    j = 0;
                                    i14 = i35;
                                    break;
                                }
                                int i38 = i36 << (7 - i37);
                                i13 = i20;
                                if ((wVar2.f646b[i33] & i38) != 0) {
                                    i14 = i35 + i37;
                                    eVar.i(kVar, i14);
                                    j = wVar2.f646b[i33] & b10 & (~i38);
                                    while (i35 < i14) {
                                        j = (j << 8) | ((long) (wVar2.f646b[i35] & b10));
                                        i35++;
                                        b10 = 255;
                                    }
                                    if (i31 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i37 * 7) + 6)) - 1;
                                    break;
                                }
                                i37++;
                                i20 = i13;
                                b10 = 255;
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                throw ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
                            }
                            int i39 = (int) j;
                            int[] iArr4 = eVar.f5513L;
                            if (i31 != 0) {
                                i39 += iArr4[i31 - 1];
                            }
                            iArr4[i31] = i39;
                            i32 += i39;
                            i31++;
                            i33 = i14;
                            i19 = i36;
                            i20 = i13;
                            b10 = 255;
                        }
                    }
                    byte[] bArr6 = wVar2.f646b;
                    eVar.f5509H = eVar.k((bArr6[i11] & 255) | (bArr6[i12] << 8)) + eVar.f5503B;
                    if (cVar3.f5472d != 2 || (i3 == 163 && (wVar2.f646b[2] & 128) == 128)) {
                        i18 = i11;
                    } else {
                        i18 = i12;
                    }
                    eVar.f5516O = i18;
                    eVar.f5508G = 2;
                    eVar.f5511J = i12;
                }
            }
            i11 = 1;
            i12 = 0;
            byte[] bArr7 = wVar2.f646b;
            eVar.f5509H = eVar.k((bArr7[i11] & 255) | (bArr7[i12] << 8)) + eVar.f5503B;
            if (cVar3.f5472d != 2) {
                i18 = i11;
            } else {
                i18 = i11;
            }
            eVar.f5516O = i18;
            eVar.f5508G = 2;
            eVar.f5511J = i12;
        }
        if (i3 == 163) {
            while (true) {
                int i40 = eVar.f5511J;
                if (i40 >= eVar.f5512K) {
                    eVar.f5508G = 0;
                    return;
                }
                eVar.e(cVar3, ((long) ((eVar.f5511J * cVar3.f5473e) / 1000)) + eVar.f5509H, eVar.f5516O, eVar.l(kVar, cVar3, eVar.f5513L[i40]), 0);
                eVar.f5511J++;
            }
        } else {
            while (true) {
                int i41 = eVar.f5511J;
                if (i41 >= eVar.f5512K) {
                    return;
                }
                int[] iArr5 = eVar.f5513L;
                iArr5[i41] = eVar.l(kVar, cVar3, iArr5[i41]);
                eVar.f5511J++;
            }
        }
    }

    @Override // com.facebook.imagepipeline.cache.l
    public void B(Object obj) {
        ((m) this.f36565b).getClass();
    }

    @Override // R1.s
    public r C(x xVar) {
        switch (this.f36564a) {
            case 11:
                return new C0245b((Resources) this.f36565b, xVar.a(Uri.class, InputStream.class));
            default:
                return new E(this);
        }
    }

    public DrmSession$DrmSessionException D() {
        return (DrmSession$DrmSessionException) this.f36565b;
    }

    public UUID E() {
        return AbstractC1137f.f20783a;
    }

    public int F() {
        return 1;
    }

    public void G(String str, double d10) {
        n nVar = (n) this.f36565b;
        if (nVar.e()) {
            return;
        }
        HashMap map = new HashMap();
        map.put(str, Double.valueOf(d10));
        if (nVar.e()) {
            return;
        }
        try {
            n.a(nVar, P(new JSONObject(map), "$add"));
        } catch (JSONException e10) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.API", "Exception incrementing properties", e10);
        }
    }

    public void H(float f10, float f11, float f12, float f13) {
        A3.a aVar = (A3.a) this.f36565b;
        InterfaceC0735s interfaceC0735sB0 = aVar.B0();
        long jA = com.bumptech.glide.d.a(F.f.d(aVar.F0()) - (f12 + f10), F.f.b(aVar.F0()) - (f13 + f11));
        if (F.f.d(jA) < CropImageView.DEFAULT_ASPECT_RATIO || F.f.b(jA) < CropImageView.DEFAULT_ASPECT_RATIO) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
        }
        aVar.Q0(jA);
        interfaceC0735sB0.g(f10, f11);
    }

    public void I(int i3, long j) throws ParserException {
        e eVar = (e) this.f36565b;
        if (i3 == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingOrder ");
            sb2.append(j);
            sb2.append(" not supported");
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        if (i3 == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb3 = new StringBuilder(55);
            sb3.append("ContentEncodingScope ");
            sb3.append(j);
            sb3.append(" not supported");
            throw ParserException.createForMalformedContainer(sb3.toString(), null);
        }
        int i10 = 3;
        switch (i3) {
            case 131:
                eVar.d(i3);
                eVar.f5545u.f5472d = (int) j;
                return;
            case OptionNumberRegistry.RESERVED_3 /* 136 */:
                eVar.d(i3);
                eVar.f5545u.V = j == 1;
                return;
            case 155:
                eVar.f5510I = eVar.k(j);
                return;
            case Opcodes.IF_ICMPEQ /* 159 */:
                eVar.d(i3);
                eVar.f5545u.f5460O = (int) j;
                return;
            case Opcodes.ARETURN /* 176 */:
                eVar.d(i3);
                eVar.f5545u.f5479m = (int) j;
                return;
            case 179:
                eVar.c(i3);
                eVar.f5504C.a(eVar.k(j));
                return;
            case 186:
                eVar.d(i3);
                eVar.f5545u.f5480n = (int) j;
                return;
            case 215:
                eVar.d(i3);
                eVar.f5545u.c = (int) j;
                return;
            case 231:
                eVar.f5503B = eVar.k(j);
                return;
            case 238:
                eVar.f5517P = (int) j;
                return;
            case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                if (eVar.f5506E) {
                    return;
                }
                eVar.c(i3);
                eVar.f5505D.a(j);
                eVar.f5506E = true;
                return;
            case 251:
                eVar.f5518Q = true;
                return;
            case 16871:
                eVar.d(i3);
                eVar.f5545u.f5475g = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder(50);
                sb4.append("ContentCompAlgo ");
                sb4.append(j);
                sb4.append(" not supported");
                throw ParserException.createForMalformedContainer(sb4.toString(), null);
            case 17029:
                if (j < 1 || j > 2) {
                    StringBuilder sb5 = new StringBuilder(53);
                    sb5.append("DocTypeReadVersion ");
                    sb5.append(j);
                    sb5.append(" not supported");
                    throw ParserException.createForMalformedContainer(sb5.toString(), null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(50);
                sb6.append("EBMLReadVersion ");
                sb6.append(j);
                sb6.append(" not supported");
                throw ParserException.createForMalformedContainer(sb6.toString(), null);
            case 18401:
                if (j == 5) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(49);
                sb7.append("ContentEncAlgo ");
                sb7.append(j);
                sb7.append(" not supported");
                throw ParserException.createForMalformedContainer(sb7.toString(), null);
            case 18408:
                if (j == 1) {
                    return;
                }
                StringBuilder sb8 = new StringBuilder(56);
                sb8.append("AESSettingsCipherMode ");
                sb8.append(j);
                sb8.append(" not supported");
                throw ParserException.createForMalformedContainer(sb8.toString(), null);
            case 21420:
                eVar.x = j + eVar.f5541q;
                return;
            case 21432:
                int i11 = (int) j;
                eVar.d(i3);
                if (i11 == 0) {
                    eVar.f5545u.w = 0;
                    return;
                }
                if (i11 == 1) {
                    eVar.f5545u.w = 2;
                    return;
                } else if (i11 == 3) {
                    eVar.f5545u.w = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    eVar.f5545u.w = 3;
                    return;
                }
            case 21680:
                eVar.d(i3);
                eVar.f5545u.f5481o = (int) j;
                return;
            case 21682:
                eVar.d(i3);
                eVar.f5545u.f5483q = (int) j;
                return;
            case 21690:
                eVar.d(i3);
                eVar.f5545u.f5482p = (int) j;
                return;
            case 21930:
                eVar.d(i3);
                eVar.f5545u.f5466U = j == 1;
                return;
            case 21998:
                eVar.d(i3);
                eVar.f5545u.f5474f = (int) j;
                return;
            case 22186:
                eVar.d(i3);
                eVar.f5545u.f5463R = j;
                return;
            case 22203:
                eVar.d(i3);
                eVar.f5545u.f5464S = j;
                return;
            case 25188:
                eVar.d(i3);
                eVar.f5545u.f5461P = (int) j;
                return;
            case 30321:
                eVar.d(i3);
                int i12 = (int) j;
                if (i12 == 0) {
                    eVar.f5545u.f5484r = 0;
                    return;
                }
                if (i12 == 1) {
                    eVar.f5545u.f5484r = 1;
                    return;
                } else if (i12 == 2) {
                    eVar.f5545u.f5484r = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    eVar.f5545u.f5484r = 3;
                    return;
                }
            case 2352003:
                eVar.d(i3);
                eVar.f5545u.f5473e = (int) j;
                return;
            case 2807729:
                eVar.f5542r = j;
                return;
            default:
                switch (i3) {
                    case 21945:
                        eVar.d(i3);
                        int i13 = (int) j;
                        if (i13 == 1) {
                            eVar.f5545u.f5446A = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            eVar.f5545u.f5446A = 1;
                            return;
                        }
                    case 21946:
                        eVar.d(i3);
                        int i14 = (int) j;
                        if (i14 != 1) {
                            if (i14 == 16) {
                                i10 = 6;
                            } else if (i14 == 18) {
                                i10 = 7;
                            } else if (i14 != 6 && i14 != 7) {
                                i10 = -1;
                            }
                        }
                        if (i10 != -1) {
                            eVar.f5545u.f5490z = i10;
                            return;
                        }
                        return;
                    case 21947:
                        eVar.d(i3);
                        eVar.f5545u.x = true;
                        int iA = D4.b.a((int) j);
                        if (iA != -1) {
                            eVar.f5545u.f5489y = iA;
                            return;
                        }
                        return;
                    case 21948:
                        eVar.d(i3);
                        eVar.f5545u.f5447B = (int) j;
                        return;
                    case 21949:
                        eVar.d(i3);
                        eVar.f5545u.f5448C = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public void J(Exception exc) {
        AbstractC0166a.l("MediaCodecAudioRenderer", "Audio sink error", exc);
        D4.u uVar = ((y) this.f36565b).f3706G1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new N3.i(uVar, exc, 1));
        }
    }

    public void K() {
        synchronized (((L8.a) this.f36565b).f3210h) {
            try {
                L8.a aVar = (L8.a) this.f36565b;
                if (aVar.f3204a) {
                    ((Handler) aVar.f3206d).obtainMessage(R.id.zxing_preview_failed).sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public p L(X1.b bVar, androidx.compose.ui.platform.r rVar) {
        long jB;
        long j;
        boolean z10;
        k kVar = (k) this.f36565b;
        List list = (List) bVar.f5600b;
        k kVar2 = new k(list.size());
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) list.get(i3);
            long j2 = qVar.f11423a;
            androidx.compose.ui.input.pointer.p pVar = (androidx.compose.ui.input.pointer.p) kVar.c(j2);
            if (pVar == null) {
                j = qVar.f11424b;
                jB = qVar.f11425d;
                z10 = false;
            } else {
                long j3 = pVar.f11421a;
                boolean z11 = pVar.c;
                jB = rVar.B(pVar.f11422b);
                j = j3;
                z10 = z11;
            }
            long j9 = qVar.f11423a;
            List list2 = list;
            int i10 = size;
            kVar2.g(j9, new o(j9, qVar.f11424b, qVar.f11425d, qVar.f11426e, qVar.f11427f, j, jB, z10, qVar.f11428g, qVar.f11430i, qVar.j, qVar.k));
            boolean z12 = qVar.f11426e;
            if (z12) {
                kVar.g(j2, new androidx.compose.ui.input.pointer.p(qVar.f11424b, qVar.c, z12));
            } else {
                kVar.h(j2);
            }
            i3++;
            list = list2;
            size = i10;
        }
        return new p(6, kVar2, bVar);
    }

    public void N(float f10, long j) {
        InterfaceC0735s interfaceC0735sB0 = ((A3.a) this.f36565b).B0();
        interfaceC0735sB0.g(F.c.d(j), F.c.e(j));
        interfaceC0735sB0.l(f10);
        interfaceC0735sB0.g(-F.c.d(j), -F.c.e(j));
    }

    public void O(float f10, float f11, long j) {
        InterfaceC0735s interfaceC0735sB0 = ((A3.a) this.f36565b).B0();
        interfaceC0735sB0.g(F.c.d(j), F.c.e(j));
        interfaceC0735sB0.a(f10, f11);
        interfaceC0735sB0.g(-F.c.d(j), -F.c.e(j));
    }

    public JSONObject P(Object obj, String str) throws JSONException {
        String str2;
        String str3;
        boolean z10;
        JSONObject jSONObject = new JSONObject();
        T5.q qVar = ((n) this.f36565b).f4884g;
        synchronized (qVar) {
            try {
                if (!qVar.f4905i) {
                    qVar.b();
                }
                str2 = qVar.f4906l;
            } catch (Throwable th) {
                throw th;
            }
        }
        n nVar = (n) this.f36565b;
        T5.q qVar2 = nVar.f4884g;
        synchronized (qVar2) {
            try {
                if (!qVar2.f4905i) {
                    qVar2.b();
                }
                str3 = qVar2.f4907m;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        jSONObject.put(str, obj);
        jSONObject.put("$token", nVar.f4882e);
        jSONObject.put("$time", System.currentTimeMillis());
        T5.q qVar3 = nVar.f4884g;
        synchronized (qVar3) {
            try {
                if (!qVar3.f4905i) {
                    qVar3.b();
                }
                z10 = qVar3.f4908n;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        jSONObject.put("$had_persisted_distinct_id", z10);
        if (str3 != null) {
            jSONObject.put("$device_id", str3);
        }
        if (str2 != null) {
            jSONObject.put("$distinct_id", str2);
            jSONObject.put("$user_id", str2);
        }
        jSONObject.put("$mp_metadata", nVar.j.a(false));
        return jSONObject;
    }

    public void Q(float f10, float f11) {
        ((A3.a) this.f36565b).B0().g(f10, f11);
    }

    @Override // androidx.compose.animation.core.f0, androidx.compose.animation.core.c0
    public boolean a() {
        ((D1.e) this.f36565b).getClass();
        return false;
    }

    @Override // androidx.compose.animation.core.c0
    public long b(AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return ((D1.e) this.f36565b).b(abstractC0385m, abstractC0385m2, abstractC0385m3);
    }

    @Override // com.ugreen.download.g
    public void c(String zipFilePath) {
        h.g(zipFilePath, "zipFilePath");
    }

    @Override // com.ugreen.download.g
    public void e(String zipFilePath, Throwable th) {
        h.g(zipFilePath, "zipFilePath");
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e("LanguagePackDownload", "Extract error: " + ((w9.b) this.f36565b).f38209b + " - " + th.getMessage());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public q f(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar) {
        return null;
    }

    @Override // com.ugreen.download.g
    public void h(String zipFilePath, String str) {
        h.g(zipFilePath, "zipFilePath");
    }

    @Override // com.facebook.imagepipeline.cache.l
    public void k(Object obj) {
        ((m) this.f36565b).getClass();
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [T, androidx.fragment.app.H, androidx.fragment.app.w, com.ugreen.iot.ui.dialog.F] */
    @Override // com.ugreen.iot.base.g
    public void l(Object obj) {
        EnvData e10 = (EnvData) obj;
        h.g(e10, "e");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        EnvActivity envActivity = (EnvActivity) this.f36565b;
        String string = envActivity.getString(R.string.country_or_region_switch);
        String string2 = envActivity.getString(R.string.country_or_region_switch_tips);
        ?? f10 = new F();
        Bundle bundle = new Bundle();
        bundle.putString("title", string);
        bundle.putString("tip", string2);
        bundle.putString(Constants.SENSITIVITY_ACCENT, null);
        bundle.putString("hint", null);
        f10.setArguments(bundle);
        ref$ObjectRef.element = f10;
        f10.j = new com.google.common.reflect.x(23, ref$ObjectRef, envActivity, e10);
        f10.show(envActivity.getSupportFragmentManager(), "TipTitileDialog");
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m m(AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return ((D1.e) this.f36565b).m(abstractC0385m, abstractC0385m2, abstractC0385m3);
    }

    @Override // Nb.A
    public void onError(Throwable it) {
        Throwable thC;
        A a2 = (A) this.f36565b;
        try {
            h.g(it, "it");
            if (it instanceof BleDisconnectedException) {
                thC = p021b8.c.c(FcDfuException.Companion, 3, null, 6);
            } else {
                thC = it instanceof FcDfuException ? it : p021b8.c.c(FcDfuException.Companion, 1, it, 2);
            }
            a2.onError(thC);
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            a2.onError(new CompositeException(it, th));
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener
    public void onFail() {
        ((com.ugreen.aiaudio.vendor.joygem.u) this.f36565b).invoke(Boolean.FALSE);
    }

    @Override // Nb.A
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        ((A) this.f36565b).onSubscribe(bVar);
    }

    @Override // Nb.A
    public void onSuccess(Object obj) {
        ((A) this.f36565b).onSuccess(obj);
    }

    @Override // R1.D
    public com.bumptech.glide.load.data.e p(Uri uri) {
        return new com.bumptech.glide.load.data.a((ContentResolver) this.f36565b, uri, 1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void q(kotlin.reflect.jvm.internal.impl.name.h hVar, Object obj) {
        Ac.g gVar = (Ac.g) this.f36565b;
        String strB = hVar.b();
        if ("version".equals(strB)) {
            if (obj instanceof int[]) {
                gVar.f164a = (int[]) obj;
            }
        } else if ("multifileClassName".equals(strB)) {
            gVar.f165b = obj instanceof String ? (String) obj : null;
        }
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m r(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return ((D1.e) this.f36565b).r(j, abstractC0385m, abstractC0385m2, abstractC0385m3);
    }

    @Override // com.ugreen.download.g
    public void s(String zipFilePath, String destDir) {
        h.g(zipFilePath, "zipFilePath");
        h.g(destDir, "destDir");
    }

    @Override // Z4.a
    public void t(Typeface typeface) {
        com.google.android.material.internal.b bVar = (com.google.android.material.internal.b) this.f36565b;
        if (bVar.o(typeface)) {
            bVar.i(false);
        }
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        p149l8.a it = (p149l8.a) obj;
        h.g(it, "it");
        return it.a((p149l8.a) this.f36565b);
    }

    @Override // com.ugreen.download.g
    public void v(String zipFilePath) {
        h.g(zipFilePath, "zipFilePath");
    }

    @Override // androidx.compose.animation.core.c0
    public AbstractC0385m w(long j, AbstractC0385m abstractC0385m, AbstractC0385m abstractC0385m2, AbstractC0385m abstractC0385m3) {
        return ((D1.e) this.f36565b).w(j, abstractC0385m, abstractC0385m2, abstractC0385m3);
    }

    @Override // com.facebook.imagepipeline.cache.l
    public void x(Object obj) {
        ((m) this.f36565b).getClass();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public kotlin.reflect.jvm.internal.impl.load.kotlin.r z(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        String strB = hVar.b();
        if ("data".equals(strB) || "filePartClassNames".equals(strB)) {
            return new Ac.f(this, 0);
        }
        if ("strings".equals(strB)) {
            return new Ac.f(this, 1);
        }
        return null;
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener
    public void onSuccess() {
        ((com.ugreen.aiaudio.vendor.joygem.u) this.f36565b).invoke(Boolean.TRUE);
    }

    public /* synthetic */ a(int i3, Object obj, Object obj2) {
        this.f36564a = i3;
        this.f36565b = obj2;
    }

    public /* synthetic */ a(Object obj, int i3) {
        this.f36564a = i3;
        this.f36565b = obj;
    }

    public a(Context context, int i3) {
        Object cVar;
        this.f36564a = 2;
        if (i3 >= 21) {
            cVar = new C6.e(context);
        } else {
            cVar = i3 >= 18 ? new C6.c(context) : null;
        }
        this.f36565b = cVar;
    }

    public a(Context context) {
        this.f36564a = 9;
        this.f36565b = new P1.d(context);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void visitEnd() {
    }

    public a(Context context, J j) {
        this.f36564a = 21;
        this.f36565b = new GestureDetector(context, j, null);
    }

    public a(float f10, float f11, AbstractC0385m abstractC0385m) {
        InterfaceC0386n eVar;
        this.f36564a = 17;
        if (abstractC0385m != null) {
            eVar = new d0(f10, f11, abstractC0385m);
        } else {
            eVar = new Ac.e(f10, f11);
        }
        this.f36565b = new D1.e(eVar);
    }

    public void M(Q3.f fVar) {
    }

    public void d(int i3) {
    }

    public void u(int i3) {
    }

    public void y(Q3.f fVar) {
    }

    public void j(int i3, float f10) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void o(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.q
    public void g(kotlin.reflect.jvm.internal.impl.name.h hVar, kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar2) {
    }
}
