package p193p4;

import C4.w;
import android.util.Log;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.lib.gif.GifError;
import com.quick.qt.analytics.pro.u;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import com.realsil.sdk.bbpro.params.Mmi;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http.HttpStatusCodesKt;
import p182o4.b;
import p182o4.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f36992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f36993i;
    public final int j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f36996n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f36997o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f36998p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f36999q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f37000r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f37001s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public byte f37002t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte f37003u;
    public boolean w;
    public long x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f36989y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f36990z = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[] f36983A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f36984B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, GifError.ERR_NO_IMAG_DSCR, GifError.ERR_D_NO_COLOR_MAP, GifError.ERR_WRONG_RECORD, GifError.ERR_D_DATA_TOO_BIG, GifError.ERR_D_NOT_ENOUGH_MEM, 110, 111, 112, 113, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 115, 116, 117, 118, 119, 120, 121, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, 231, 247, 209, Command.CMD_PHONE_NUMBER_PLAY_MODE, 9632};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f36985C = {174, Opcodes.ARETURN, 189, AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f36986D = {193, HttpStatusCodesKt.HTTP_CREATED, 211, 218, 220, 252, 8216, 161, 42, 39, u.a.f24519H, Opcodes.RET, 8480, 8226, 8220, 8221, 192, 194, Opcodes.IFNONNULL, 200, HttpStatusCodesKt.HTTP_ACCEPTED, HttpStatusCodesKt.HTTP_NOT_AUTHORITATIVE, 235, HttpStatusCodesKt.HTTP_PARTIAL_CONTENT, HttpStatusCodesKt.HTTP_MULTI_STATUS, 239, 212, Command.CMD_GET_DEVICE_CONFIG_INFO, 249, 219, 171, Opcodes.NEW};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f36987E = {195, 227, HttpStatusCodesKt.HTTP_RESET_CONTENT, 204, 236, Command.CMD_RECEIVE_SPEECH_CANCEL, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, Command.CMD_GET_LOW_LATENCY_SETTINGS, 245, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, 125, 92, 94, 95, 124, 126, 196, 228, Command.CMD_GET_EXTERNAL_FLASH_MSG, 246, 223, 165, Command.CMD_NFC_OPERATION, 9474, 197, 229, Command.CMD_SET_DEVICE_STORAGE, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final boolean[] f36988F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f36991g = new w(0, (byte) 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f36994l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f36995m = new b(0, 4);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f37004v = 0;
    public final long k = 16000000;

    public c(String str, int i3) {
        this.f36992h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i3 == 1) {
            this.j = 0;
            this.f36993i = 0;
        } else if (i3 == 2) {
            this.j = 1;
            this.f36993i = 0;
        } else if (i3 == 3) {
            this.j = 0;
            this.f36993i = 1;
        } else if (i3 != 4) {
            Log.w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.j = 0;
            this.f36993i = 0;
        } else {
            this.j = 1;
            this.f36993i = 1;
        }
        k(0);
        j();
        this.w = true;
        this.x = -9223372036854775807L;
    }

    @Override // p193p4.i
    public final j e() {
        List list = this.f36996n;
        this.f36997o = list;
        list.getClass();
        return new j(list, 0);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x019b  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:133:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:134:0x01be  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:140:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01db  */
    /* JADX WARN: Code duplicated, block: B:143:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:148:0x0208 A[LOOP:1: B:146:0x0202->B:148:0x0208, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x020c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0212 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0214  */
    /* JADX WARN: Code duplicated, block: B:153:0x0219  */
    /* JADX WARN: Code duplicated, block: B:154:0x0220  */
    /* JADX WARN: Code duplicated, block: B:155:0x022b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0236  */
    /* JADX WARN: Code duplicated, block: B:157:0x0241  */
    /* JADX WARN: Code duplicated, block: B:158:0x0246  */
    /* JADX WARN: Code duplicated, block: B:159:0x024b  */
    /* JADX WARN: Code duplicated, block: B:161:0x025c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00df  */
    /* JADX WARN: Code duplicated, block: B:83:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0103  */
    /* JADX WARN: Code duplicated, block: B:91:0x012b  */
    /* JADX WARN: Code duplicated, block: B:93:0x012f  */
    @Override // p193p4.i
    public final void f(g gVar) {
        boolean z10;
        int i3;
        int[] iArr;
        int i10;
        int i11;
        int i12;
        ArrayList arrayList;
        int iMin;
        ByteBuffer byteBuffer = gVar.f3875d;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        w wVar = this.f36991g;
        wVar.y(iLimit, bArrArray);
        boolean z11 = false;
        while (true) {
            int iB = wVar.b();
            int i13 = this.f36992h;
            if (iB < i13) {
                if (z11) {
                    int i14 = this.f36998p;
                    if (i14 == 1 || i14 == 3) {
                        this.f36996n = i();
                        this.x = this.f37046e;
                        return;
                    }
                    return;
                }
                return;
            }
            byte bQ = i13 == 2 ? (byte) -4 : (byte) wVar.q();
            int iQ = wVar.q();
            int iQ2 = wVar.q();
            if ((bQ & 2) == 0 && (bQ & 1) == this.f36993i) {
                byte b10 = (byte) (iQ & 127);
                byte b11 = (byte) (iQ2 & 127);
                if (b10 != 0 || b11 != 0) {
                    boolean z12 = this.f37000r;
                    if ((bQ & 4) == 4) {
                        boolean[] zArr = f36988F;
                        if (zArr[iQ] && zArr[iQ2]) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    this.f37000r = z10;
                    if (!z10 || (b10 & Mmi.AU_MMI_START_ROLESWAP) != 16) {
                        this.f37001s = false;
                        if (!z10) {
                            if (1 > b10 && b10 <= 15) {
                                this.w = false;
                            } else if ((b10 & 247) == 20) {
                                if (b11 == 32 && b11 != 47) {
                                    switch (b11) {
                                        default:
                                            switch (b11) {
                                                case 42:
                                                case 43:
                                                    this.w = false;
                                                    break;
                                            }
                                        case 37:
                                        case 38:
                                        case 39:
                                            this.w = true;
                                            break;
                                    }
                                } else {
                                    this.w = true;
                                }
                            }
                            if (this.w) {
                                i3 = b10 & 224;
                                if (i3 == 0) {
                                    this.f37004v = (b10 >> 3) & 1;
                                }
                                if (this.f37004v != this.j) {
                                    if (i3 == 0) {
                                        i10 = b10 & 247;
                                        if (i10 == 17 || (b11 & Mmi.AU_MMI_START_ROLESWAP) != 48) {
                                            i11 = b10 & 246;
                                            if (i11 != 18 && (b11 & 224) == 32) {
                                                this.f36995m.b();
                                                this.f36995m.a((char) ((b10 & 1) == 0 ? f36986D[b11 & 31] : f36987E[b11 & 31]));
                                            } else if (i10 != 17 && (b11 & Mmi.AU_MMI_START_ROLESWAP) == 32) {
                                                this.f36995m.a(' ');
                                                boolean z13 = (b11 & 1) == 1;
                                                b bVar = this.f36995m;
                                                bVar.f36976a.add(new a((b11 >> 1) & 7, z13, bVar.c.length()));
                                            } else if ((b10 & Mmi.AU_MMI_START_ROLESWAP) != 16 && (b11 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 64) {
                                                int i15 = f36989y[b10 & 7];
                                                if ((b11 & 32) != 0) {
                                                    i15++;
                                                }
                                                b bVar2 = this.f36995m;
                                                if (i15 != bVar2.f36978d) {
                                                    if (this.f36998p != 1 && !bVar2.e()) {
                                                        b bVar3 = new b(this.f36998p, this.f36999q);
                                                        this.f36995m = bVar3;
                                                        this.f36994l.add(bVar3);
                                                    }
                                                    this.f36995m.f36978d = i15;
                                                }
                                                boolean z14 = (b11 & 16) == 16;
                                                boolean z15 = (b11 & 1) == 1;
                                                int i16 = (b11 >> 1) & 7;
                                                b bVar4 = this.f36995m;
                                                bVar4.f36976a.add(new a(z14 ? 8 : i16, z15, bVar4.c.length()));
                                                if (z14) {
                                                    this.f36995m.f36979e = f36990z[i16];
                                                }
                                            } else if (i10 != 23 && b11 >= 33 && b11 <= 35) {
                                                this.f36995m.f36980f = b11 - 32;
                                            } else if (i11 == 20 && (b11 & Mmi.AU_MMI_START_ROLESWAP) == 32) {
                                                if (b11 == 32) {
                                                    k(2);
                                                } else if (b11 != 41) {
                                                    switch (b11) {
                                                        case 37:
                                                            k(1);
                                                            this.f36999q = 2;
                                                            this.f36995m.f36982h = 2;
                                                            break;
                                                        case 38:
                                                            k(1);
                                                            this.f36999q = 3;
                                                            this.f36995m.f36982h = 3;
                                                            break;
                                                        case 39:
                                                            k(1);
                                                            this.f36999q = 4;
                                                            this.f36995m.f36982h = 4;
                                                            break;
                                                        default:
                                                            i12 = this.f36998p;
                                                            if (i12 != 0) {
                                                                if (b11 != 33) {
                                                                    switch (b11) {
                                                                        case 44:
                                                                            this.f36996n = Collections.EMPTY_LIST;
                                                                            if (i12 != 1 || i12 == 3) {
                                                                                j();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i12 == 1 && !this.f36995m.e()) {
                                                                                b bVar5 = this.f36995m;
                                                                                arrayList = bVar5.f36977b;
                                                                                arrayList.add(bVar5.d());
                                                                                bVar5.c.setLength(0);
                                                                                bVar5.f36976a.clear();
                                                                                iMin = Math.min(bVar5.f36982h, bVar5.f36978d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            j();
                                                                            break;
                                                                        case 47:
                                                                            this.f36996n = i();
                                                                            j();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f36995m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    k(3);
                                                }
                                            }
                                        } else {
                                            this.f36995m.a((char) f36985C[b11 & 15]);
                                        }
                                    } else {
                                        b bVar6 = this.f36995m;
                                        int i17 = (b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT) - 32;
                                        iArr = f36984B;
                                        bVar6.a((char) iArr[i17]);
                                        if ((b11 & 224) != 0) {
                                            this.f36995m.a((char) iArr[(b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT) - 32]);
                                        }
                                    }
                                    z11 = true;
                                }
                            }
                        } else if (z12) {
                            j();
                            z11 = true;
                        }
                    } else if (this.f37001s && this.f37002t == b10 && this.f37003u == b11) {
                        this.f37001s = false;
                    } else {
                        this.f37001s = true;
                        this.f37002t = b10;
                        this.f37003u = b11;
                        if (!z10) {
                            if (1 > b10) {
                                if ((b10 & 247) == 20) {
                                    if (b11 == 32) {
                                        this.w = true;
                                    } else {
                                        this.w = true;
                                    }
                                }
                            } else if ((b10 & 247) == 20) {
                                if (b11 == 32) {
                                    this.w = true;
                                } else {
                                    this.w = true;
                                }
                            }
                            if (this.w) {
                                i3 = b10 & 224;
                                if (i3 == 0) {
                                    this.f37004v = (b10 >> 3) & 1;
                                }
                                if (this.f37004v != this.j) {
                                    if (i3 == 0) {
                                        i10 = b10 & 247;
                                        if (i10 == 17) {
                                            i11 = b10 & 246;
                                            if (i11 != 18) {
                                                if (i10 != 17) {
                                                    if ((b10 & Mmi.AU_MMI_START_ROLESWAP) != 16) {
                                                        if (i10 != 23) {
                                                            if (i11 == 20) {
                                                                if (b11 == 32) {
                                                                    k(2);
                                                                } else if (b11 != 41) {
                                                                    switch (b11) {
                                                                        case 37:
                                                                            k(1);
                                                                            this.f36999q = 2;
                                                                            this.f36995m.f36982h = 2;
                                                                            break;
                                                                        case 38:
                                                                            k(1);
                                                                            this.f36999q = 3;
                                                                            this.f36995m.f36982h = 3;
                                                                            break;
                                                                        case 39:
                                                                            k(1);
                                                                            this.f36999q = 4;
                                                                            this.f36995m.f36982h = 4;
                                                                            break;
                                                                        default:
                                                                            i12 = this.f36998p;
                                                                            if (i12 != 0) {
                                                                                if (b11 != 33) {
                                                                                    switch (b11) {
                                                                                        case 44:
                                                                                            this.f36996n = Collections.EMPTY_LIST;
                                                                                            if (i12 != 1) {
                                                                                                j();
                                                                                            } else {
                                                                                                j();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i12 == 1) {
                                                                                                b bVar7 = this.f36995m;
                                                                                                arrayList = bVar7.f36977b;
                                                                                                arrayList.add(bVar7.d());
                                                                                                bVar7.c.setLength(0);
                                                                                                bVar7.f36976a.clear();
                                                                                                iMin = Math.min(bVar7.f36982h, bVar7.f36978d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            j();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.f36996n = i();
                                                                                            j();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.f36995m.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    k(3);
                                                                }
                                                            }
                                                        } else if (i11 == 20) {
                                                            if (b11 == 32) {
                                                                k(2);
                                                            } else if (b11 != 41) {
                                                                switch (b11) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.f36999q = 2;
                                                                        this.f36995m.f36982h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.f36999q = 3;
                                                                        this.f36995m.f36982h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.f36999q = 4;
                                                                        this.f36995m.f36982h = 4;
                                                                        break;
                                                                    default:
                                                                        i12 = this.f36998p;
                                                                        if (i12 != 0) {
                                                                            if (b11 != 33) {
                                                                                switch (b11) {
                                                                                    case 44:
                                                                                        this.f36996n = Collections.EMPTY_LIST;
                                                                                        if (i12 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i12 == 1) {
                                                                                            b bVar8 = this.f36995m;
                                                                                            arrayList = bVar8.f36977b;
                                                                                            arrayList.add(bVar8.d());
                                                                                            bVar8.c.setLength(0);
                                                                                            bVar8.f36976a.clear();
                                                                                            iMin = Math.min(bVar8.f36982h, bVar8.f36978d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f36996n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f36995m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i10 != 23) {
                                                        if (i11 == 20) {
                                                            if (b11 == 32) {
                                                                k(2);
                                                            } else if (b11 != 41) {
                                                                switch (b11) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.f36999q = 2;
                                                                        this.f36995m.f36982h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.f36999q = 3;
                                                                        this.f36995m.f36982h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.f36999q = 4;
                                                                        this.f36995m.f36982h = 4;
                                                                        break;
                                                                    default:
                                                                        i12 = this.f36998p;
                                                                        if (i12 != 0) {
                                                                            if (b11 != 33) {
                                                                                switch (b11) {
                                                                                    case 44:
                                                                                        this.f36996n = Collections.EMPTY_LIST;
                                                                                        if (i12 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i12 == 1) {
                                                                                            b bVar9 = this.f36995m;
                                                                                            arrayList = bVar9.f36977b;
                                                                                            arrayList.add(bVar9.d());
                                                                                            bVar9.c.setLength(0);
                                                                                            bVar9.f36976a.clear();
                                                                                            iMin = Math.min(bVar9.f36982h, bVar9.f36978d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f36996n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f36995m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar10 = this.f36995m;
                                                                                        arrayList = bVar10.f36977b;
                                                                                        arrayList.add(bVar10.d());
                                                                                        bVar10.c.setLength(0);
                                                                                        bVar10.f36976a.clear();
                                                                                        iMin = Math.min(bVar10.f36982h, bVar10.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if ((b10 & Mmi.AU_MMI_START_ROLESWAP) != 16) {
                                                    if (i10 != 23) {
                                                        if (i11 == 20) {
                                                            if (b11 == 32) {
                                                                k(2);
                                                            } else if (b11 != 41) {
                                                                switch (b11) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.f36999q = 2;
                                                                        this.f36995m.f36982h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.f36999q = 3;
                                                                        this.f36995m.f36982h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.f36999q = 4;
                                                                        this.f36995m.f36982h = 4;
                                                                        break;
                                                                    default:
                                                                        i12 = this.f36998p;
                                                                        if (i12 != 0) {
                                                                            if (b11 != 33) {
                                                                                switch (b11) {
                                                                                    case 44:
                                                                                        this.f36996n = Collections.EMPTY_LIST;
                                                                                        if (i12 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i12 == 1) {
                                                                                            b bVar11 = this.f36995m;
                                                                                            arrayList = bVar11.f36977b;
                                                                                            arrayList.add(bVar11.d());
                                                                                            bVar11.c.setLength(0);
                                                                                            bVar11.f36976a.clear();
                                                                                            iMin = Math.min(bVar11.f36982h, bVar11.f36978d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f36996n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f36995m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar12 = this.f36995m;
                                                                                        arrayList = bVar12.f36977b;
                                                                                        arrayList.add(bVar12.d());
                                                                                        bVar12.c.setLength(0);
                                                                                        bVar12.f36976a.clear();
                                                                                        iMin = Math.min(bVar12.f36982h, bVar12.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i10 != 23) {
                                                    if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar13 = this.f36995m;
                                                                                        arrayList = bVar13.f36977b;
                                                                                        arrayList.add(bVar13.d());
                                                                                        bVar13.c.setLength(0);
                                                                                        bVar13.f36976a.clear();
                                                                                        iMin = Math.min(bVar13.f36982h, bVar13.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i11 == 20) {
                                                    if (b11 == 32) {
                                                        k(2);
                                                    } else if (b11 != 41) {
                                                        switch (b11) {
                                                            case 37:
                                                                k(1);
                                                                this.f36999q = 2;
                                                                this.f36995m.f36982h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.f36999q = 3;
                                                                this.f36995m.f36982h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.f36999q = 4;
                                                                this.f36995m.f36982h = 4;
                                                                break;
                                                            default:
                                                                i12 = this.f36998p;
                                                                if (i12 != 0) {
                                                                    if (b11 != 33) {
                                                                        switch (b11) {
                                                                            case 44:
                                                                                this.f36996n = Collections.EMPTY_LIST;
                                                                                if (i12 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i12 == 1) {
                                                                                    b bVar14 = this.f36995m;
                                                                                    arrayList = bVar14.f36977b;
                                                                                    arrayList.add(bVar14.d());
                                                                                    bVar14.c.setLength(0);
                                                                                    bVar14.f36976a.clear();
                                                                                    iMin = Math.min(bVar14.f36982h, bVar14.f36978d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.f36996n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f36995m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i10 != 17) {
                                                if ((b10 & Mmi.AU_MMI_START_ROLESWAP) != 16) {
                                                    if (i10 != 23) {
                                                        if (i11 == 20) {
                                                            if (b11 == 32) {
                                                                k(2);
                                                            } else if (b11 != 41) {
                                                                switch (b11) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.f36999q = 2;
                                                                        this.f36995m.f36982h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.f36999q = 3;
                                                                        this.f36995m.f36982h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.f36999q = 4;
                                                                        this.f36995m.f36982h = 4;
                                                                        break;
                                                                    default:
                                                                        i12 = this.f36998p;
                                                                        if (i12 != 0) {
                                                                            if (b11 != 33) {
                                                                                switch (b11) {
                                                                                    case 44:
                                                                                        this.f36996n = Collections.EMPTY_LIST;
                                                                                        if (i12 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i12 == 1) {
                                                                                            b bVar15 = this.f36995m;
                                                                                            arrayList = bVar15.f36977b;
                                                                                            arrayList.add(bVar15.d());
                                                                                            bVar15.c.setLength(0);
                                                                                            bVar15.f36976a.clear();
                                                                                            iMin = Math.min(bVar15.f36982h, bVar15.f36978d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f36996n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f36995m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar16 = this.f36995m;
                                                                                        arrayList = bVar16.f36977b;
                                                                                        arrayList.add(bVar16.d());
                                                                                        bVar16.c.setLength(0);
                                                                                        bVar16.f36976a.clear();
                                                                                        iMin = Math.min(bVar16.f36982h, bVar16.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i10 != 23) {
                                                    if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar17 = this.f36995m;
                                                                                        arrayList = bVar17.f36977b;
                                                                                        arrayList.add(bVar17.d());
                                                                                        bVar17.c.setLength(0);
                                                                                        bVar17.f36976a.clear();
                                                                                        iMin = Math.min(bVar17.f36982h, bVar17.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i11 == 20) {
                                                    if (b11 == 32) {
                                                        k(2);
                                                    } else if (b11 != 41) {
                                                        switch (b11) {
                                                            case 37:
                                                                k(1);
                                                                this.f36999q = 2;
                                                                this.f36995m.f36982h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.f36999q = 3;
                                                                this.f36995m.f36982h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.f36999q = 4;
                                                                this.f36995m.f36982h = 4;
                                                                break;
                                                            default:
                                                                i12 = this.f36998p;
                                                                if (i12 != 0) {
                                                                    if (b11 != 33) {
                                                                        switch (b11) {
                                                                            case 44:
                                                                                this.f36996n = Collections.EMPTY_LIST;
                                                                                if (i12 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i12 == 1) {
                                                                                    b bVar18 = this.f36995m;
                                                                                    arrayList = bVar18.f36977b;
                                                                                    arrayList.add(bVar18.d());
                                                                                    bVar18.c.setLength(0);
                                                                                    bVar18.f36976a.clear();
                                                                                    iMin = Math.min(bVar18.f36982h, bVar18.f36978d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.f36996n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f36995m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if ((b10 & Mmi.AU_MMI_START_ROLESWAP) != 16) {
                                                if (i10 != 23) {
                                                    if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar19 = this.f36995m;
                                                                                        arrayList = bVar19.f36977b;
                                                                                        arrayList.add(bVar19.d());
                                                                                        bVar19.c.setLength(0);
                                                                                        bVar19.f36976a.clear();
                                                                                        iMin = Math.min(bVar19.f36982h, bVar19.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i11 == 20) {
                                                    if (b11 == 32) {
                                                        k(2);
                                                    } else if (b11 != 41) {
                                                        switch (b11) {
                                                            case 37:
                                                                k(1);
                                                                this.f36999q = 2;
                                                                this.f36995m.f36982h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.f36999q = 3;
                                                                this.f36995m.f36982h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.f36999q = 4;
                                                                this.f36995m.f36982h = 4;
                                                                break;
                                                            default:
                                                                i12 = this.f36998p;
                                                                if (i12 != 0) {
                                                                    if (b11 != 33) {
                                                                        switch (b11) {
                                                                            case 44:
                                                                                this.f36996n = Collections.EMPTY_LIST;
                                                                                if (i12 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i12 == 1) {
                                                                                    b bVar110 = this.f36995m;
                                                                                    arrayList = bVar110.f36977b;
                                                                                    arrayList.add(bVar110.d());
                                                                                    bVar110.c.setLength(0);
                                                                                    bVar110.f36976a.clear();
                                                                                    iMin = Math.min(bVar110.f36982h, bVar110.f36978d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.f36996n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f36995m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i10 != 23) {
                                                if (i11 == 20) {
                                                    if (b11 == 32) {
                                                        k(2);
                                                    } else if (b11 != 41) {
                                                        switch (b11) {
                                                            case 37:
                                                                k(1);
                                                                this.f36999q = 2;
                                                                this.f36995m.f36982h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.f36999q = 3;
                                                                this.f36995m.f36982h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.f36999q = 4;
                                                                this.f36995m.f36982h = 4;
                                                                break;
                                                            default:
                                                                i12 = this.f36998p;
                                                                if (i12 != 0) {
                                                                    if (b11 != 33) {
                                                                        switch (b11) {
                                                                            case 44:
                                                                                this.f36996n = Collections.EMPTY_LIST;
                                                                                if (i12 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i12 == 1) {
                                                                                    b bVar111 = this.f36995m;
                                                                                    arrayList = bVar111.f36977b;
                                                                                    arrayList.add(bVar111.d());
                                                                                    bVar111.c.setLength(0);
                                                                                    bVar111.f36976a.clear();
                                                                                    iMin = Math.min(bVar111.f36982h, bVar111.f36978d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.f36996n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f36995m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i11 == 20) {
                                                if (b11 == 32) {
                                                    k(2);
                                                } else if (b11 != 41) {
                                                    switch (b11) {
                                                        case 37:
                                                            k(1);
                                                            this.f36999q = 2;
                                                            this.f36995m.f36982h = 2;
                                                            break;
                                                        case 38:
                                                            k(1);
                                                            this.f36999q = 3;
                                                            this.f36995m.f36982h = 3;
                                                            break;
                                                        case 39:
                                                            k(1);
                                                            this.f36999q = 4;
                                                            this.f36995m.f36982h = 4;
                                                            break;
                                                        default:
                                                            i12 = this.f36998p;
                                                            if (i12 != 0) {
                                                                if (b11 != 33) {
                                                                    switch (b11) {
                                                                        case 44:
                                                                            this.f36996n = Collections.EMPTY_LIST;
                                                                            if (i12 != 1) {
                                                                                j();
                                                                            } else {
                                                                                j();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i12 == 1) {
                                                                                b bVar112 = this.f36995m;
                                                                                arrayList = bVar112.f36977b;
                                                                                arrayList.add(bVar112.d());
                                                                                bVar112.c.setLength(0);
                                                                                bVar112.f36976a.clear();
                                                                                iMin = Math.min(bVar112.f36982h, bVar112.f36978d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            j();
                                                                            break;
                                                                        case 47:
                                                                            this.f36996n = i();
                                                                            j();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f36995m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    k(3);
                                                }
                                            }
                                        } else {
                                            i11 = b10 & 246;
                                            if (i11 != 18) {
                                                if (i10 != 17) {
                                                    if ((b10 & Mmi.AU_MMI_START_ROLESWAP) != 16) {
                                                        if (i10 != 23) {
                                                            if (i11 == 20) {
                                                                if (b11 == 32) {
                                                                    k(2);
                                                                } else if (b11 != 41) {
                                                                    switch (b11) {
                                                                        case 37:
                                                                            k(1);
                                                                            this.f36999q = 2;
                                                                            this.f36995m.f36982h = 2;
                                                                            break;
                                                                        case 38:
                                                                            k(1);
                                                                            this.f36999q = 3;
                                                                            this.f36995m.f36982h = 3;
                                                                            break;
                                                                        case 39:
                                                                            k(1);
                                                                            this.f36999q = 4;
                                                                            this.f36995m.f36982h = 4;
                                                                            break;
                                                                        default:
                                                                            i12 = this.f36998p;
                                                                            if (i12 != 0) {
                                                                                if (b11 != 33) {
                                                                                    switch (b11) {
                                                                                        case 44:
                                                                                            this.f36996n = Collections.EMPTY_LIST;
                                                                                            if (i12 != 1) {
                                                                                                j();
                                                                                            } else {
                                                                                                j();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i12 == 1) {
                                                                                                b bVar113 = this.f36995m;
                                                                                                arrayList = bVar113.f36977b;
                                                                                                arrayList.add(bVar113.d());
                                                                                                bVar113.c.setLength(0);
                                                                                                bVar113.f36976a.clear();
                                                                                                iMin = Math.min(bVar113.f36982h, bVar113.f36978d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            j();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.f36996n = i();
                                                                                            j();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.f36995m.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    k(3);
                                                                }
                                                            }
                                                        } else if (i11 == 20) {
                                                            if (b11 == 32) {
                                                                k(2);
                                                            } else if (b11 != 41) {
                                                                switch (b11) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.f36999q = 2;
                                                                        this.f36995m.f36982h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.f36999q = 3;
                                                                        this.f36995m.f36982h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.f36999q = 4;
                                                                        this.f36995m.f36982h = 4;
                                                                        break;
                                                                    default:
                                                                        i12 = this.f36998p;
                                                                        if (i12 != 0) {
                                                                            if (b11 != 33) {
                                                                                switch (b11) {
                                                                                    case 44:
                                                                                        this.f36996n = Collections.EMPTY_LIST;
                                                                                        if (i12 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i12 == 1) {
                                                                                            b bVar114 = this.f36995m;
                                                                                            arrayList = bVar114.f36977b;
                                                                                            arrayList.add(bVar114.d());
                                                                                            bVar114.c.setLength(0);
                                                                                            bVar114.f36976a.clear();
                                                                                            iMin = Math.min(bVar114.f36982h, bVar114.f36978d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f36996n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f36995m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i10 != 23) {
                                                        if (i11 == 20) {
                                                            if (b11 == 32) {
                                                                k(2);
                                                            } else if (b11 != 41) {
                                                                switch (b11) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.f36999q = 2;
                                                                        this.f36995m.f36982h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.f36999q = 3;
                                                                        this.f36995m.f36982h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.f36999q = 4;
                                                                        this.f36995m.f36982h = 4;
                                                                        break;
                                                                    default:
                                                                        i12 = this.f36998p;
                                                                        if (i12 != 0) {
                                                                            if (b11 != 33) {
                                                                                switch (b11) {
                                                                                    case 44:
                                                                                        this.f36996n = Collections.EMPTY_LIST;
                                                                                        if (i12 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i12 == 1) {
                                                                                            b bVar115 = this.f36995m;
                                                                                            arrayList = bVar115.f36977b;
                                                                                            arrayList.add(bVar115.d());
                                                                                            bVar115.c.setLength(0);
                                                                                            bVar115.f36976a.clear();
                                                                                            iMin = Math.min(bVar115.f36982h, bVar115.f36978d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f36996n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f36995m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar116 = this.f36995m;
                                                                                        arrayList = bVar116.f36977b;
                                                                                        arrayList.add(bVar116.d());
                                                                                        bVar116.c.setLength(0);
                                                                                        bVar116.f36976a.clear();
                                                                                        iMin = Math.min(bVar116.f36982h, bVar116.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if ((b10 & Mmi.AU_MMI_START_ROLESWAP) != 16) {
                                                    if (i10 != 23) {
                                                        if (i11 == 20) {
                                                            if (b11 == 32) {
                                                                k(2);
                                                            } else if (b11 != 41) {
                                                                switch (b11) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.f36999q = 2;
                                                                        this.f36995m.f36982h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.f36999q = 3;
                                                                        this.f36995m.f36982h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.f36999q = 4;
                                                                        this.f36995m.f36982h = 4;
                                                                        break;
                                                                    default:
                                                                        i12 = this.f36998p;
                                                                        if (i12 != 0) {
                                                                            if (b11 != 33) {
                                                                                switch (b11) {
                                                                                    case 44:
                                                                                        this.f36996n = Collections.EMPTY_LIST;
                                                                                        if (i12 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i12 == 1) {
                                                                                            b bVar117 = this.f36995m;
                                                                                            arrayList = bVar117.f36977b;
                                                                                            arrayList.add(bVar117.d());
                                                                                            bVar117.c.setLength(0);
                                                                                            bVar117.f36976a.clear();
                                                                                            iMin = Math.min(bVar117.f36982h, bVar117.f36978d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f36996n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f36995m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar118 = this.f36995m;
                                                                                        arrayList = bVar118.f36977b;
                                                                                        arrayList.add(bVar118.d());
                                                                                        bVar118.c.setLength(0);
                                                                                        bVar118.f36976a.clear();
                                                                                        iMin = Math.min(bVar118.f36982h, bVar118.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i10 != 23) {
                                                    if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar119 = this.f36995m;
                                                                                        arrayList = bVar119.f36977b;
                                                                                        arrayList.add(bVar119.d());
                                                                                        bVar119.c.setLength(0);
                                                                                        bVar119.f36976a.clear();
                                                                                        iMin = Math.min(bVar119.f36982h, bVar119.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i11 == 20) {
                                                    if (b11 == 32) {
                                                        k(2);
                                                    } else if (b11 != 41) {
                                                        switch (b11) {
                                                            case 37:
                                                                k(1);
                                                                this.f36999q = 2;
                                                                this.f36995m.f36982h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.f36999q = 3;
                                                                this.f36995m.f36982h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.f36999q = 4;
                                                                this.f36995m.f36982h = 4;
                                                                break;
                                                            default:
                                                                i12 = this.f36998p;
                                                                if (i12 != 0) {
                                                                    if (b11 != 33) {
                                                                        switch (b11) {
                                                                            case 44:
                                                                                this.f36996n = Collections.EMPTY_LIST;
                                                                                if (i12 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i12 == 1) {
                                                                                    b bVar1110 = this.f36995m;
                                                                                    arrayList = bVar1110.f36977b;
                                                                                    arrayList.add(bVar1110.d());
                                                                                    bVar1110.c.setLength(0);
                                                                                    bVar1110.f36976a.clear();
                                                                                    iMin = Math.min(bVar1110.f36982h, bVar1110.f36978d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.f36996n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f36995m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i10 != 17) {
                                                if ((b10 & Mmi.AU_MMI_START_ROLESWAP) != 16) {
                                                    if (i10 != 23) {
                                                        if (i11 == 20) {
                                                            if (b11 == 32) {
                                                                k(2);
                                                            } else if (b11 != 41) {
                                                                switch (b11) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.f36999q = 2;
                                                                        this.f36995m.f36982h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.f36999q = 3;
                                                                        this.f36995m.f36982h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.f36999q = 4;
                                                                        this.f36995m.f36982h = 4;
                                                                        break;
                                                                    default:
                                                                        i12 = this.f36998p;
                                                                        if (i12 != 0) {
                                                                            if (b11 != 33) {
                                                                                switch (b11) {
                                                                                    case 44:
                                                                                        this.f36996n = Collections.EMPTY_LIST;
                                                                                        if (i12 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i12 == 1) {
                                                                                            b bVar1111 = this.f36995m;
                                                                                            arrayList = bVar1111.f36977b;
                                                                                            arrayList.add(bVar1111.d());
                                                                                            bVar1111.c.setLength(0);
                                                                                            bVar1111.f36976a.clear();
                                                                                            iMin = Math.min(bVar1111.f36982h, bVar1111.f36978d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f36996n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f36995m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar1112 = this.f36995m;
                                                                                        arrayList = bVar1112.f36977b;
                                                                                        arrayList.add(bVar1112.d());
                                                                                        bVar1112.c.setLength(0);
                                                                                        bVar1112.f36976a.clear();
                                                                                        iMin = Math.min(bVar1112.f36982h, bVar1112.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i10 != 23) {
                                                    if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar1113 = this.f36995m;
                                                                                        arrayList = bVar1113.f36977b;
                                                                                        arrayList.add(bVar1113.d());
                                                                                        bVar1113.c.setLength(0);
                                                                                        bVar1113.f36976a.clear();
                                                                                        iMin = Math.min(bVar1113.f36982h, bVar1113.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i11 == 20) {
                                                    if (b11 == 32) {
                                                        k(2);
                                                    } else if (b11 != 41) {
                                                        switch (b11) {
                                                            case 37:
                                                                k(1);
                                                                this.f36999q = 2;
                                                                this.f36995m.f36982h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.f36999q = 3;
                                                                this.f36995m.f36982h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.f36999q = 4;
                                                                this.f36995m.f36982h = 4;
                                                                break;
                                                            default:
                                                                i12 = this.f36998p;
                                                                if (i12 != 0) {
                                                                    if (b11 != 33) {
                                                                        switch (b11) {
                                                                            case 44:
                                                                                this.f36996n = Collections.EMPTY_LIST;
                                                                                if (i12 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i12 == 1) {
                                                                                    b bVar1114 = this.f36995m;
                                                                                    arrayList = bVar1114.f36977b;
                                                                                    arrayList.add(bVar1114.d());
                                                                                    bVar1114.c.setLength(0);
                                                                                    bVar1114.f36976a.clear();
                                                                                    iMin = Math.min(bVar1114.f36982h, bVar1114.f36978d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.f36996n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f36995m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if ((b10 & Mmi.AU_MMI_START_ROLESWAP) != 16) {
                                                if (i10 != 23) {
                                                    if (i11 == 20) {
                                                        if (b11 == 32) {
                                                            k(2);
                                                        } else if (b11 != 41) {
                                                            switch (b11) {
                                                                case 37:
                                                                    k(1);
                                                                    this.f36999q = 2;
                                                                    this.f36995m.f36982h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.f36999q = 3;
                                                                    this.f36995m.f36982h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.f36999q = 4;
                                                                    this.f36995m.f36982h = 4;
                                                                    break;
                                                                default:
                                                                    i12 = this.f36998p;
                                                                    if (i12 != 0) {
                                                                        if (b11 != 33) {
                                                                            switch (b11) {
                                                                                case 44:
                                                                                    this.f36996n = Collections.EMPTY_LIST;
                                                                                    if (i12 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i12 == 1) {
                                                                                        b bVar1115 = this.f36995m;
                                                                                        arrayList = bVar1115.f36977b;
                                                                                        arrayList.add(bVar1115.d());
                                                                                        bVar1115.c.setLength(0);
                                                                                        bVar1115.f36976a.clear();
                                                                                        iMin = Math.min(bVar1115.f36982h, bVar1115.f36978d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f36996n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f36995m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i11 == 20) {
                                                    if (b11 == 32) {
                                                        k(2);
                                                    } else if (b11 != 41) {
                                                        switch (b11) {
                                                            case 37:
                                                                k(1);
                                                                this.f36999q = 2;
                                                                this.f36995m.f36982h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.f36999q = 3;
                                                                this.f36995m.f36982h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.f36999q = 4;
                                                                this.f36995m.f36982h = 4;
                                                                break;
                                                            default:
                                                                i12 = this.f36998p;
                                                                if (i12 != 0) {
                                                                    if (b11 != 33) {
                                                                        switch (b11) {
                                                                            case 44:
                                                                                this.f36996n = Collections.EMPTY_LIST;
                                                                                if (i12 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i12 == 1) {
                                                                                    b bVar1116 = this.f36995m;
                                                                                    arrayList = bVar1116.f36977b;
                                                                                    arrayList.add(bVar1116.d());
                                                                                    bVar1116.c.setLength(0);
                                                                                    bVar1116.f36976a.clear();
                                                                                    iMin = Math.min(bVar1116.f36982h, bVar1116.f36978d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.f36996n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f36995m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i10 != 23) {
                                                if (i11 == 20) {
                                                    if (b11 == 32) {
                                                        k(2);
                                                    } else if (b11 != 41) {
                                                        switch (b11) {
                                                            case 37:
                                                                k(1);
                                                                this.f36999q = 2;
                                                                this.f36995m.f36982h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.f36999q = 3;
                                                                this.f36995m.f36982h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.f36999q = 4;
                                                                this.f36995m.f36982h = 4;
                                                                break;
                                                            default:
                                                                i12 = this.f36998p;
                                                                if (i12 != 0) {
                                                                    if (b11 != 33) {
                                                                        switch (b11) {
                                                                            case 44:
                                                                                this.f36996n = Collections.EMPTY_LIST;
                                                                                if (i12 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i12 == 1) {
                                                                                    b bVar1117 = this.f36995m;
                                                                                    arrayList = bVar1117.f36977b;
                                                                                    arrayList.add(bVar1117.d());
                                                                                    bVar1117.c.setLength(0);
                                                                                    bVar1117.f36976a.clear();
                                                                                    iMin = Math.min(bVar1117.f36982h, bVar1117.f36978d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.f36996n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f36995m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i11 == 20) {
                                                if (b11 == 32) {
                                                    k(2);
                                                } else if (b11 != 41) {
                                                    switch (b11) {
                                                        case 37:
                                                            k(1);
                                                            this.f36999q = 2;
                                                            this.f36995m.f36982h = 2;
                                                            break;
                                                        case 38:
                                                            k(1);
                                                            this.f36999q = 3;
                                                            this.f36995m.f36982h = 3;
                                                            break;
                                                        case 39:
                                                            k(1);
                                                            this.f36999q = 4;
                                                            this.f36995m.f36982h = 4;
                                                            break;
                                                        default:
                                                            i12 = this.f36998p;
                                                            if (i12 != 0) {
                                                                if (b11 != 33) {
                                                                    switch (b11) {
                                                                        case 44:
                                                                            this.f36996n = Collections.EMPTY_LIST;
                                                                            if (i12 != 1) {
                                                                                j();
                                                                            } else {
                                                                                j();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i12 == 1) {
                                                                                b bVar1118 = this.f36995m;
                                                                                arrayList = bVar1118.f36977b;
                                                                                arrayList.add(bVar1118.d());
                                                                                bVar1118.c.setLength(0);
                                                                                bVar1118.f36976a.clear();
                                                                                iMin = Math.min(bVar1118.f36982h, bVar1118.f36978d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            j();
                                                                            break;
                                                                        case 47:
                                                                            this.f36996n = i();
                                                                            j();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f36995m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    k(3);
                                                }
                                            }
                                        }
                                    } else {
                                        b bVar20 = this.f36995m;
                                        int i18 = (b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT) - 32;
                                        iArr = f36984B;
                                        bVar20.a((char) iArr[i18]);
                                        if ((b11 & 224) != 0) {
                                            this.f36995m.a((char) iArr[(b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT) - 32]);
                                        }
                                    }
                                    z11 = true;
                                }
                            }
                        } else if (z12) {
                            j();
                            z11 = true;
                        }
                    }
                }
            }
        }
    }

    @Override // p193p4.i, O3.b
    public final void flush() {
        super.flush();
        this.f36996n = null;
        this.f36997o = null;
        k(0);
        this.f36999q = 4;
        this.f36995m.f36982h = 4;
        j();
        this.f37000r = false;
        this.f37001s = false;
        this.f37002t = (byte) 0;
        this.f37003u = (byte) 0;
        this.f37004v = 0;
        this.w = true;
        this.x = -9223372036854775807L;
    }

    @Override // p193p4.i, O3.b
    /* JADX INFO: renamed from: g */
    public final i c() {
        i iVar;
        i iVarC = super.c();
        if (iVarC != null) {
            return iVarC;
        }
        long j = this.k;
        if (j == -9223372036854775807L) {
            return null;
        }
        long j2 = this.x;
        if (j2 == -9223372036854775807L || this.f37046e - j2 < j || (iVar = (i) this.f37044b.pollFirst()) == null) {
            return null;
        }
        this.f36996n = Collections.EMPTY_LIST;
        this.x = -9223372036854775807L;
        j jVarE = e();
        long j3 = this.f37046e;
        iVar.c = j3;
        iVar.f36275d = jVarE;
        iVar.f36276e = j3;
        return iVar;
    }

    @Override // p193p4.i
    public final boolean h() {
        return this.f36996n != this.f36997o;
    }

    public final ArrayList i() {
        ArrayList arrayList = this.f36994l;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i3 = 0; i3 < size; i3++) {
            b bVarC = ((b) arrayList.get(i3)).c(Integer.MIN_VALUE);
            arrayList2.add(bVarC);
            if (bVarC != null) {
                iMin = Math.min(iMin, bVarC.f36256i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            b bVarC2 = (b) arrayList2.get(i10);
            if (bVarC2 != null) {
                if (bVarC2.f36256i != iMin) {
                    bVarC2 = ((b) arrayList.get(i10)).c(iMin);
                    bVarC2.getClass();
                }
                arrayList3.add(bVarC2);
            }
        }
        return arrayList3;
    }

    public final void j() {
        b bVar = this.f36995m;
        bVar.f36981g = this.f36998p;
        bVar.f36976a.clear();
        bVar.f36977b.clear();
        bVar.c.setLength(0);
        bVar.f36978d = 15;
        bVar.f36979e = 0;
        bVar.f36980f = 0;
        ArrayList arrayList = this.f36994l;
        arrayList.clear();
        arrayList.add(this.f36995m);
    }

    public final void k(int i3) {
        int i10 = this.f36998p;
        if (i10 == i3) {
            return;
        }
        this.f36998p = i3;
        if (i3 != 3) {
            j();
            if (i10 == 3 || i3 == 1 || i3 == 0) {
                this.f36996n = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f36994l;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((b) arrayList.get(i11)).f36981g = i3;
            i11++;
        }
    }

    @Override // p193p4.i, O3.b
    public final void release() {
    }
}
