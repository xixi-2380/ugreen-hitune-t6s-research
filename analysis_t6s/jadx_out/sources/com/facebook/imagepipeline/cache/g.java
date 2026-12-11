package com.facebook.imagepipeline.cache;

import Nb.r;
import Nb.s;
import android.graphics.drawable.Drawable;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import b3.q;
import com.bumptech.glide.load.resource.bitmap.B;
import com.bumptech.glide.load.resource.bitmap.C;
import com.facebook.soloader.SoLoaderDSONotFoundError;
import com.facebook.soloader.SoLoaderULError;
import com.facebook.soloader.u;
import com.facebook.soloader.z;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import okio.Utf8;
import p045d6.AbstractC1746b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements A3.d, L7.c, R3.c, Z1.f, bleshadow.dagger.internal.b, C0.b, C, o, Ob.g, Y2.a, s, p276x2.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static g f20047b;
    public static final byte[] c = {13, 10};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f20048d = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 81, 82, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_OUTPUT_INDICATION_1, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_LED2_SWITCH, 110, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, 112, Mmi.AU_MMI_RWS_LINKBACK, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_RWS_DISCONNECT, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, Mmi.AU_MMI_RWS_RESET_TO_DEFAULT, Mmi.AU_MMI_RWS_POWER_OFF, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, 48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 43, 47};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f20049e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, Mmi.AU_MMI_DEV_SPK_UNMUTE, -1, Mmi.AU_MMI_DEV_SPK_UNMUTE, -1, Utf8.REPLACEMENT_BYTE, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 58, 59, Mmi.AU_MMI_AV_REWIND_RELEASE, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31, 32, 33, 34, BinaryMemcacheOpcodes.GATK, BinaryMemcacheOpcodes.GATKQ, 37, 38, 39, 40, 41, 42, 43, HttpConstants.COMMA, 45, 46, 47, 48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20050a;

    public /* synthetic */ g(int i3) {
        this.f20050a = i3;
    }

    public static byte[] d(int i3, p009ad.a aVar) {
        byte[] bArr = aVar.f7379b;
        if (bArr != null && bArr.length >= aVar.c + i3) {
            return bArr;
        }
        if (bArr == null) {
            aVar.f7379b = new byte[8192];
            aVar.c = 0;
            aVar.f7380d = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            aVar.f7379b = bArr2;
        }
        return aVar.f7379b;
    }

    public void a(byte[] bArr, int i3, p009ad.a aVar) {
        byte b10;
        if (aVar.f7381e) {
            return;
        }
        if (i3 < 0) {
            aVar.f7381e = true;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < i3) {
            byte[] bArrD = d(3, aVar);
            int i12 = i11 + 1;
            byte b11 = bArr[i11];
            if (b11 == 61) {
                aVar.f7381e = true;
                break;
            }
            if (b11 >= 0 && b11 < 123 && (b10 = f20049e[b11]) >= 0) {
                int i13 = (aVar.f7383g + 1) % 4;
                aVar.f7383g = i13;
                int i14 = (aVar.f7378a << 6) + b10;
                aVar.f7378a = i14;
                if (i13 == 0) {
                    int i15 = aVar.c;
                    bArrD[i15] = (byte) ((i14 >> 16) & 255);
                    bArrD[i15 + 1] = (byte) ((i14 >> 8) & 255);
                    aVar.c = i15 + 3;
                    bArrD[i15 + 2] = (byte) (i14 & 255);
                }
            }
            i10++;
            i11 = i12;
        }
        if (!aVar.f7381e || aVar.f7383g == 0) {
            return;
        }
        byte[] bArrD2 = d(3, aVar);
        int i16 = aVar.f7383g;
        if (i16 != 1) {
            if (i16 == 2) {
                int i17 = aVar.f7378a >> 4;
                aVar.f7378a = i17;
                int i18 = aVar.c;
                aVar.c = i18 + 1;
                bArrD2[i18] = (byte) (i17 & 255);
                return;
            }
            if (i16 != 3) {
                throw new IllegalStateException("Impossible modulus " + aVar.f7383g);
            }
            int i19 = aVar.f7378a;
            int i20 = i19 >> 2;
            aVar.f7378a = i20;
            int i21 = aVar.c;
            bArrD2[i21] = (byte) ((i19 >> 10) & 255);
            aVar.c = i21 + 2;
            bArrD2[i21 + 1] = (byte) (i20 & 255);
        }
    }

    @Override // Ob.g
    public void accept(Object obj) {
        p019b6.g.f("An exception received, indicating that the adapter has became unusable.", new Object[0]);
    }

    @Override // com.facebook.imagepipeline.cache.o
    public int b(Object obj) {
        return ((q) obj).l();
    }

    @Override // Z1.f
    public void f(Z1.h hVar) {
        hVar.onStart();
    }

    public void g(byte[] bArr, int i3, p009ad.a aVar) {
        if (aVar.f7381e) {
            return;
        }
        byte[] bArr2 = f20048d;
        if (i3 >= 0) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < i3) {
                byte[] bArrD = d(4, aVar);
                int i12 = (aVar.f7383g + 1) % 3;
                aVar.f7383g = i12;
                int i13 = i11 + 1;
                int i14 = bArr[i11];
                if (i14 < 0) {
                    i14 += 256;
                }
                int i15 = (aVar.f7378a << 8) + i14;
                aVar.f7378a = i15;
                if (i12 == 0) {
                    int i16 = aVar.c;
                    bArrD[i16] = bArr2[(i15 >> 18) & 63];
                    bArrD[i16 + 1] = bArr2[(i15 >> 12) & 63];
                    bArrD[i16 + 2] = bArr2[(i15 >> 6) & 63];
                    aVar.c = i16 + 4;
                    bArrD[i16 + 3] = bArr2[i15 & 63];
                    aVar.f7382f += 4;
                }
                i10++;
                i11 = i13;
            }
            return;
        }
        aVar.f7381e = true;
        if (aVar.f7383g == 0) {
            return;
        }
        byte[] bArrD2 = d(4, aVar);
        int i17 = aVar.c;
        int i18 = aVar.f7383g;
        if (i18 != 0) {
            if (i18 == 1) {
                int i19 = aVar.f7378a;
                bArrD2[i17] = bArr2[(i19 >> 2) & 63];
                int i20 = i17 + 2;
                aVar.c = i20;
                bArrD2[i17 + 1] = bArr2[(i19 << 4) & 63];
                bArrD2[i20] = 61;
                aVar.c = i17 + 4;
                bArrD2[i17 + 3] = 61;
            } else {
                if (i18 != 2) {
                    throw new IllegalStateException("Impossible modulus " + aVar.f7383g);
                }
                int i21 = aVar.f7378a;
                bArrD2[i17] = bArr2[(i21 >> 10) & 63];
                bArrD2[i17 + 1] = bArr2[(i21 >> 4) & 63];
                int i22 = i17 + 3;
                aVar.c = i22;
                bArrD2[i17 + 2] = bArr2[(i21 << 2) & 63];
                aVar.c = i17 + 4;
                bArrD2[i22] = 61;
            }
        }
        aVar.f7382f = (aVar.c - i17) + aVar.f7382f;
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f20050a) {
            case 8:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                p289y3.a.n(executorServiceNewSingleThreadExecutor);
                return executorServiceNewSingleThreadExecutor;
            default:
                return new e6.c((com.ugreen.unisdk.h6magic.utlis.f) AbstractC1746b.f30041b.get());
        }
    }

    @Override // L7.c
    public String getEventName() {
        return "topWillAppear";
    }

    public a h(com.facebook.imagepipeline.request.b bVar, Object obj) {
        a aVar = new a(bVar.getSourceUri().toString(), bVar.getResizeOptions(), bVar.getRotationOptions(), bVar.getImageDecodeOptions(), null, null);
        aVar.f20029g = obj;
        return aVar;
    }

    public p192p2.e i(com.facebook.imagepipeline.request.b bVar, Object obj) {
        return new p192p2.e(bVar.getSourceUri().toString());
    }

    @Override // Y2.a
    public Drawable j(Z2.b bVar) {
        Drawable drawable;
        Drawable.ConstantState constantState;
        Z2.d dVar = bVar instanceof Z2.d ? (Z2.d) bVar : null;
        if (dVar == null || (drawable = ((Z2.f) dVar).f6485d) == null || (constantState = drawable.getConstantState()) == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    public a k(com.facebook.imagepipeline.request.b bVar, Object obj) {
        p192p2.a aVar;
        String name;
        com.facebook.imagepipeline.request.d postprocessor = bVar.getPostprocessor();
        if (postprocessor != null) {
            p192p2.a postprocessorCacheKey = postprocessor.getPostprocessorCacheKey();
            name = postprocessor.getClass().getName();
            aVar = postprocessorCacheKey;
        } else {
            aVar = null;
            name = null;
        }
        a aVar2 = new a(bVar.getSourceUri().toString(), bVar.getResizeOptions(), bVar.getRotationOptions(), bVar.getImageDecodeOptions(), aVar, name);
        aVar2.f20029g = obj;
        return aVar2;
    }

    @Override // Y2.a
    public boolean l0(Z2.b bVar) {
        return bVar instanceof Z2.d;
    }

    @Override // L7.c
    public String m() {
        return "onWillAppear";
    }

    @Override // A3.d
    public boolean o(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        if (!(unsatisfiedLinkError instanceof SoLoaderULError) || (unsatisfiedLinkError instanceof SoLoaderDSONotFoundError)) {
            return false;
        }
        String soName = ((SoLoaderULError) unsatisfiedLinkError).getSoName();
        StringBuilder sb2 = new StringBuilder("Reunpacking NonApk UnpackingSoSources due to ");
        sb2.append(unsatisfiedLinkError);
        sb2.append(soName == null ? "" : ", retrying for specific library ".concat(soName));
        Log.e("SoLoader", sb2.toString());
        for (u uVar : uVarArr) {
            if (uVar instanceof z) {
                z zVar = (z) uVar;
                if (zVar instanceof com.facebook.soloader.b) {
                    continue;
                } else {
                    try {
                        Log.e("SoLoader", "Runpacking " + zVar.b());
                        zVar.d(2);
                    } catch (Exception e10) {
                        Log.e("SoLoader", "Encountered an exception while reunpacking " + zVar.b() + " for library " + soName + ": ", e10);
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.C
    public void p(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(new B((ByteBuffer) obj));
    }

    @Override // com.bumptech.glide.load.resource.bitmap.C
    public void q(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new B((ByteBuffer) obj));
    }

    @Override // p276x2.d
    public void release(Object obj) {
        try {
            p242t2.a.a((Closeable) obj);
        } catch (IOException unused) {
        }
    }

    public g(byte[] bArr) {
        this.f20050a = 9;
        for (byte b10 : bArr) {
            if (61 == b10 || (b10 >= 0 && b10 < 123 && f20049e[b10] != -1)) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.o.C("lineSeparator must not contain base64 characters: [", new String(bArr, p040d.a.f29991a), "]"));
            }
        }
    }

    @Override // R3.c
    public long c(long j) {
        return j;
    }

    @Override // Z1.f
    public void e(Z1.h hVar) {
    }

    @Override // Nb.s
    public r l(Nb.o oVar) {
        return oVar;
    }
}
