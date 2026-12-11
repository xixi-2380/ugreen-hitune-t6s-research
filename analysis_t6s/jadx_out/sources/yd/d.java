package yd;

import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.params.StatusIndex;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.math.BigInteger;
import java.util.Arrays;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.K;
import p130jd.Y;
import p130jd.b0;
import p130jd.r;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends AbstractC1919n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f39421d = {-87, -42, -21, 69, Mmi.AU_MMI_ENTER_SINGLE_MODE, Mmi.AU_MMI_AV_REWIND_RELEASE, 112, -126, -128, Mmi.AU_MMI_SD_PLAYBACK_FWD_PLAYLIST, -106, Mmi.AU_MMI_RWS_SAVE_CFG, BinaryMemcacheOpcodes.GATK, 31, 94, -83, -10, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, -21, StatusIndex.AVP_RWS_VER, Mmi.AU_MMI_SD_PLAYBACK_SWITCH, Mmi.AU_MMI_AV_REWIND, 41, BinaryMemcacheOpcodes.GAT, Mmi.AU_MMI_AV_EQ_MODE_UP, -39, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_START_ROLESWAP, 37, -54, 78, BinaryMemcacheOpcodes.QUITQ, -8, -23, Mmi.AU_MMI_RWS_CANCEL_PAIRING, 13, -58, 21, -76, 58, 40, -105, 95, 11, Mmi.AU_MMI_SD_PLAYPACK_PAUSE, -34, StatusIndex.STATUS_INDEX_LIGHT_SENSOR, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AV_EQ_MODE_UP, -75, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, -22, HttpConstants.COMMA, BinaryMemcacheOpcodes.QUITQ, -97, Mmi.AU_MMI_ANC_ON_OFF, 18, Mmi.AU_MMI_DEV_SPK_UNMUTE, Mmi.AU_MMI_LED2_SWITCH, -72, -6, Mmi.AU_MMI_SD_PLAYBACK_BWD_PLAYLIST, Mmi.AU_MMI_RWS_SYNC_RINGTONE, 4};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1922q f39422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f39423b;
    public byte[] c = f39421d;

    public d(C1922q c1922q) {
        this.f39422a = c1922q;
    }

    public static d h(AbstractC1927w abstractC1927w) {
        d dVar;
        b bVar;
        int i3;
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1927w);
        if (abstractC1927wU.v(0) instanceof C1922q) {
            dVar = new d(C1922q.v(abstractC1927wU.v(0)));
        } else {
            InterfaceC1912g interfaceC1912gV = abstractC1927wU.v(0);
            if (interfaceC1912gV instanceof b) {
                bVar = (b) interfaceC1912gV;
            } else {
                a aVar = null;
                if (interfaceC1912gV != null) {
                    AbstractC1927w abstractC1927wU2 = AbstractC1927w.u(interfaceC1912gV);
                    b bVar2 = new b();
                    bVar2.f39414a = BigInteger.valueOf(0L);
                    if (abstractC1927wU2.v(0) instanceof K) {
                        K k = (K) abstractC1927wU2.v(0);
                        if (!k.w() || k.c != 0) {
                            throw new IllegalArgumentException("object parse error");
                        }
                        bVar2.f39414a = C1917l.s(k).u();
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    InterfaceC1912g interfaceC1912gV2 = abstractC1927wU2.v(i3);
                    if (interfaceC1912gV2 instanceof a) {
                        aVar = (a) interfaceC1912gV2;
                    } else if (interfaceC1912gV2 != null) {
                        AbstractC1927w abstractC1927wU3 = AbstractC1927w.u(interfaceC1912gV2);
                        aVar = new a();
                        aVar.f39411a = C1917l.s(abstractC1927wU3.v(0)).w();
                        if (abstractC1927wU3.v(1) instanceof C1917l) {
                            aVar.f39412b = ((C1917l) abstractC1927wU3.v(1)).w();
                        } else {
                            if (!(abstractC1927wU3.v(1) instanceof AbstractC1927w)) {
                                throw new IllegalArgumentException("object parse error");
                            }
                            AbstractC1927w abstractC1927wU4 = AbstractC1927w.u(abstractC1927wU3.v(1));
                            aVar.f39412b = C1917l.s(abstractC1927wU4.v(0)).w();
                            aVar.c = C1917l.s(abstractC1927wU4.v(1)).w();
                            aVar.f39413d = C1917l.s(abstractC1927wU4.v(2)).w();
                        }
                    }
                    bVar2.f39415b = aVar;
                    bVar2.c = C1917l.s(abstractC1927wU2.v(i3 + 1));
                    bVar2.f39416d = r.s(abstractC1927wU2.v(i3 + 2));
                    bVar2.f39417e = C1917l.s(abstractC1927wU2.v(i3 + 3));
                    bVar2.f39418f = r.s(abstractC1927wU2.v(i3 + 4));
                    bVar = bVar2;
                } else {
                    bVar = null;
                }
            }
            dVar = new d();
            dVar.c = f39421d;
            dVar.f39423b = bVar;
        }
        if (abstractC1927wU.size() == 2) {
            byte[] bArr = r.s(abstractC1927wU.v(1)).f33694a;
            dVar.c = bArr;
            if (bArr.length != 64) {
                throw new IllegalArgumentException("object parse error");
            }
        }
        return dVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(2);
        InterfaceC1912g interfaceC1912g = this.f39422a;
        if (interfaceC1912g == null) {
            interfaceC1912g = this.f39423b;
        }
        c1913h.a(interfaceC1912g);
        if (!Arrays.equals(this.c, f39421d)) {
            c1913h.a(new Y(this.c));
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
