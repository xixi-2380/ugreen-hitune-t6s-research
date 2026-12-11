package p193p4;

import C4.AbstractC0166a;
import C4.v;
import C4.w;
import D0.c;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Log;
import androidx.media3.common.d;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.jieli.bluetooth_connect.constant.GattError;
import com.jieli.lib.gif.GifError;
import com.realsil.sdk.bbpro.params.Mmi;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f37034g = new w(0, (byte) 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f37035h = new v();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37036i = -1;
    public final int j;
    public final e[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f37037l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f37038m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f37039n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public v f37040o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f37041p;

    public f(int i3, List list) {
        this.j = i3 == -1 ? 1 : i3;
        if (list != null && list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
            byte b10 = ((byte[]) list.get(0))[0];
        }
        this.k = new e[8];
        for (int i10 = 0; i10 < 8; i10++) {
            this.k[i10] = new e();
        }
        this.f37037l = this.k[0];
    }

    @Override // p193p4.i
    public final j e() {
        List list = this.f37038m;
        this.f37039n = list;
        list.getClass();
        return new j(list, 0);
    }

    @Override // p193p4.i
    public final void f(g gVar) {
        ByteBuffer byteBuffer = gVar.f3875d;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        w wVar = this.f37034g;
        wVar.y(iLimit, bArrArray);
        while (wVar.b() >= 3) {
            int iQ = wVar.q();
            int i3 = iQ & 3;
            boolean z10 = (iQ & 4) == 4;
            byte bQ = (byte) wVar.q();
            byte bQ2 = (byte) wVar.q();
            if (i3 == 2 || i3 == 3) {
                if (z10) {
                    if (i3 == 3) {
                        i();
                        int i10 = (bQ & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) >> 6;
                        int i11 = this.f37036i;
                        if (i11 != -1 && i10 != (i11 + 1) % 4) {
                            k();
                            int i12 = this.f37036i;
                            StringBuilder sb2 = new StringBuilder(71);
                            sb2.append("Sequence number discontinuity. previous=");
                            sb2.append(i12);
                            sb2.append(" current=");
                            sb2.append(i10);
                            Log.w("Cea708Decoder", sb2.toString());
                        }
                        this.f37036i = i10;
                        int i13 = bQ & Utf8.REPLACEMENT_BYTE;
                        if (i13 == 0) {
                            i13 = 64;
                        }
                        v vVar = new v(i10, i13);
                        this.f37040o = vVar;
                        byte[] bArr = vVar.f642b;
                        vVar.f644e = 1;
                        bArr[0] = bQ2;
                    } else {
                        AbstractC0166a.e(i3 == 2);
                        v vVar2 = this.f37040o;
                        if (vVar2 == null) {
                            Log.e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = vVar2.f642b;
                            int i14 = vVar2.f644e;
                            int i15 = i14 + 1;
                            vVar2.f644e = i15;
                            bArr2[i14] = bQ;
                            vVar2.f644e = i14 + 2;
                            bArr2[i15] = bQ2;
                        }
                    }
                    v vVar3 = this.f37040o;
                    if (vVar3.f644e == (vVar3.f643d * 2) - 1) {
                        i();
                    }
                }
            }
        }
    }

    @Override // p193p4.i, O3.b
    public final void flush() {
        super.flush();
        this.f37038m = null;
        this.f37039n = null;
        this.f37041p = 0;
        this.f37037l = this.k[0];
        k();
        this.f37040o = null;
    }

    @Override // p193p4.i
    public final boolean h() {
        return this.f37038m != this.f37039n;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void i() {
        int i3;
        boolean z10;
        char c;
        v vVar = this.f37040o;
        if (vVar == null) {
            return;
        }
        int i10 = vVar.f644e;
        int i11 = 2;
        int i12 = (vVar.f643d * 2) - 1;
        if (i10 != i12) {
            int i13 = vVar.c;
            StringBuilder sb2 = new StringBuilder(115);
            sb2.append("DtvCcPacket ended prematurely; size is ");
            sb2.append(i12);
            sb2.append(", but current index is ");
            sb2.append(i10);
            sb2.append(" (sequence number ");
            sb2.append(i13);
            sb2.append(");");
            Log.d("Cea708Decoder", sb2.toString());
        }
        v vVar2 = this.f37040o;
        byte[] bArr = vVar2.f642b;
        int i14 = vVar2.f644e;
        v vVar3 = this.f37035h;
        vVar3.m(i14, bArr);
        int i15 = 3;
        int iH = vVar3.h(3);
        int iH2 = vVar3.h(5);
        int i16 = 7;
        if (iH == 7) {
            vVar3.q(2);
            iH = vVar3.h(6);
            if (iH < 7) {
                d.t(44, iH, "Invalid extended service number: ", "Cea708Decoder");
            }
        }
        if (iH2 == 0) {
            if (iH != 0) {
                StringBuilder sb3 = new StringBuilder(59);
                sb3.append("serviceNumber is non-zero (");
                sb3.append(iH);
                sb3.append(") when blockSize is 0");
                Log.w("Cea708Decoder", sb3.toString());
            }
        } else if (iH == this.j) {
            boolean z11 = false;
            while (vVar3.b() > 0) {
                int iH3 = vVar3.h(8);
                if (iH3 != 16) {
                    if (iH3 <= 31) {
                        if (iH3 != 0) {
                            if (iH3 == i15) {
                                this.f37038m = j();
                            } else if (iH3 != 8) {
                                switch (iH3) {
                                    case 12:
                                        k();
                                        break;
                                    case 13:
                                        this.f37037l.a('\n');
                                        break;
                                    case 14:
                                        break;
                                    default:
                                        if (iH3 >= 17 && iH3 <= 23) {
                                            d.t(55, iH3, "Currently unsupported COMMAND_EXT1 Command: ", "Cea708Decoder");
                                            vVar3.q(8);
                                        } else if (iH3 < 24 || iH3 > 31) {
                                            d.t(31, iH3, "Invalid C0 command: ", "Cea708Decoder");
                                        } else {
                                            d.t(54, iH3, "Currently unsupported COMMAND_P16 Command: ", "Cea708Decoder");
                                            vVar3.q(16);
                                        }
                                        break;
                                }
                            } else {
                                SpannableStringBuilder spannableStringBuilder = this.f37037l.f37016b;
                                int length = spannableStringBuilder.length();
                                if (length > 0) {
                                    spannableStringBuilder.delete(length - 1, length);
                                }
                            }
                        }
                    } else if (iH3 <= 127) {
                        if (iH3 == 127) {
                            this.f37037l.a((char) 9835);
                        } else {
                            this.f37037l.a((char) (iH3 & 255));
                        }
                        z11 = true;
                    } else {
                        if (iH3 <= 159) {
                            e[] eVarArr = this.k;
                            switch (iH3) {
                                case 128:
                                case 129:
                                case 130:
                                case 131:
                                case OptionNumberRegistry.RESERVED_2 /* 132 */:
                                case GattError.GATT_ERROR /* 133 */:
                                case 134:
                                case 135:
                                    i3 = i15;
                                    z10 = true;
                                    int i17 = iH3 + GifError.ERR_UNKNOWN_MODE;
                                    if (this.f37041p != i17) {
                                        this.f37041p = i17;
                                        this.f37037l = eVarArr[i17];
                                    }
                                    break;
                                case OptionNumberRegistry.RESERVED_3 /* 136 */:
                                    i3 = i15;
                                    z10 = true;
                                    for (int i18 = 1; i18 <= 8; i18++) {
                                        if (vVar3.g()) {
                                            e eVar = eVarArr[8 - i18];
                                            eVar.f37015a.clear();
                                            eVar.f37016b.clear();
                                            eVar.f37027p = -1;
                                            eVar.f37028q = -1;
                                            eVar.f37029r = -1;
                                            eVar.f37031t = -1;
                                            eVar.f37033v = 0;
                                        }
                                    }
                                    break;
                                case 137:
                                    i3 = i15;
                                    for (int i19 = 1; i19 <= 8; i19++) {
                                        if (vVar3.g()) {
                                            eVarArr[8 - i19].f37017d = true;
                                        }
                                    }
                                    z10 = true;
                                    break;
                                case 138:
                                    i3 = i15;
                                    for (int i20 = 1; i20 <= 8; i20++) {
                                        if (vVar3.g()) {
                                            eVarArr[8 - i20].f37017d = false;
                                        }
                                    }
                                    z10 = true;
                                    break;
                                case 139:
                                    i3 = i15;
                                    for (int i21 = 1; i21 <= 8; i21++) {
                                        if (vVar3.g()) {
                                            e eVar2 = eVarArr[8 - i21];
                                            eVar2.f37017d = !eVar2.f37017d;
                                        }
                                    }
                                    z10 = true;
                                    break;
                                case OptionNumberRegistry.RESERVED_4 /* 140 */:
                                    i3 = i15;
                                    for (int i22 = 1; i22 <= 8; i22++) {
                                        if (vVar3.g()) {
                                            eVarArr[8 - i22].d();
                                        }
                                    }
                                    z10 = true;
                                    break;
                                case 141:
                                    i3 = i15;
                                    vVar3.q(8);
                                    z10 = true;
                                    break;
                                case 142:
                                    i3 = i15;
                                    z10 = true;
                                    break;
                                case 143:
                                    i3 = i15;
                                    k();
                                    z10 = true;
                                    break;
                                case 144:
                                    int i23 = i11;
                                    if (this.f37037l.c) {
                                        vVar3.h(4);
                                        vVar3.h(i23);
                                        vVar3.h(i23);
                                        boolean zG = vVar3.g();
                                        boolean zG2 = vVar3.g();
                                        i3 = 3;
                                        vVar3.h(3);
                                        vVar3.h(3);
                                        this.f37037l.e(zG, zG2);
                                    } else {
                                        vVar3.q(16);
                                        i3 = 3;
                                    }
                                    z10 = true;
                                    break;
                                case 145:
                                    if (this.f37037l.c) {
                                        int iC = e.c(vVar3.h(2), vVar3.h(2), vVar3.h(2), vVar3.h(2));
                                        int iC2 = e.c(vVar3.h(2), vVar3.h(2), vVar3.h(2), vVar3.h(2));
                                        vVar3.q(2);
                                        e.c(vVar3.h(2), vVar3.h(2), vVar3.h(2), 0);
                                        this.f37037l.f(iC, iC2);
                                    } else {
                                        vVar3.q(24);
                                    }
                                    i3 = 3;
                                    z10 = true;
                                    break;
                                case 146:
                                    if (this.f37037l.c) {
                                        vVar3.q(4);
                                        int iH4 = vVar3.h(4);
                                        vVar3.q(2);
                                        vVar3.h(6);
                                        e eVar3 = this.f37037l;
                                        if (eVar3.f37033v != iH4) {
                                            eVar3.a('\n');
                                        }
                                        eVar3.f37033v = iH4;
                                    } else {
                                        vVar3.q(16);
                                    }
                                    i3 = 3;
                                    z10 = true;
                                    break;
                                case 147:
                                case Opcodes.LCMP /* 148 */:
                                case Opcodes.FCMPL /* 149 */:
                                case 150:
                                default:
                                    d.t(31, iH3, "Invalid C1 command: ", "Cea708Decoder");
                                    i3 = i15;
                                    z10 = true;
                                    break;
                                case Opcodes.DCMPL /* 151 */:
                                    if (this.f37037l.c) {
                                        int iC3 = e.c(vVar3.h(2), vVar3.h(2), vVar3.h(2), vVar3.h(2));
                                        vVar3.h(2);
                                        e.c(vVar3.h(2), vVar3.h(2), vVar3.h(2), 0);
                                        vVar3.g();
                                        vVar3.g();
                                        vVar3.h(2);
                                        vVar3.h(2);
                                        int iH5 = vVar3.h(2);
                                        vVar3.q(8);
                                        e eVar4 = this.f37037l;
                                        eVar4.f37026o = iC3;
                                        eVar4.f37023l = iH5;
                                    } else {
                                        vVar3.q(32);
                                    }
                                    i3 = 3;
                                    z10 = true;
                                    break;
                                case 152:
                                case Opcodes.IFEQ /* 153 */:
                                case Opcodes.IFNE /* 154 */:
                                case 155:
                                case 156:
                                case 157:
                                case Opcodes.IFLE /* 158 */:
                                case Opcodes.IF_ICMPEQ /* 159 */:
                                    int i24 = iH3 - 152;
                                    e eVar5 = eVarArr[i24];
                                    vVar3.q(i11);
                                    boolean zG3 = vVar3.g();
                                    boolean zG4 = vVar3.g();
                                    vVar3.g();
                                    int iH6 = vVar3.h(i15);
                                    boolean zG5 = vVar3.g();
                                    int iH7 = vVar3.h(i16);
                                    int iH8 = vVar3.h(8);
                                    int iH9 = vVar3.h(4);
                                    int iH10 = vVar3.h(4);
                                    vVar3.q(i11);
                                    vVar3.h(6);
                                    vVar3.q(i11);
                                    int iH11 = vVar3.h(3);
                                    int iH12 = vVar3.h(3);
                                    ArrayList arrayList = eVar5.f37015a;
                                    eVar5.c = true;
                                    eVar5.f37017d = zG3;
                                    eVar5.k = zG4;
                                    eVar5.f37018e = iH6;
                                    eVar5.f37019f = zG5;
                                    eVar5.f37020g = iH7;
                                    eVar5.f37021h = iH8;
                                    eVar5.f37022i = iH9;
                                    int i25 = iH10 + 1;
                                    if (eVar5.j != i25) {
                                        eVar5.j = i25;
                                        while (true) {
                                            if ((zG4 && arrayList.size() >= eVar5.j) || arrayList.size() >= 15) {
                                                arrayList.remove(0);
                                            }
                                        }
                                    }
                                    if (iH11 != 0 && eVar5.f37024m != iH11) {
                                        eVar5.f37024m = iH11;
                                        int i26 = iH11 - 1;
                                        int i27 = e.f37009C[i26];
                                        boolean z12 = e.f37008B[i26];
                                        int i28 = e.f37014z[i26];
                                        int i29 = e.f37007A[i26];
                                        int i30 = e.f37013y[i26];
                                        eVar5.f37026o = i27;
                                        eVar5.f37023l = i30;
                                    }
                                    if (iH12 != 0 && eVar5.f37025n != iH12) {
                                        eVar5.f37025n = iH12;
                                        int i31 = iH12 - 1;
                                        int i32 = e.f37011E[i31];
                                        int i33 = e.f37010D[i31];
                                        eVar5.e(false, false);
                                        eVar5.f(e.w, e.f37012F[i31]);
                                    }
                                    if (this.f37041p != i24) {
                                        this.f37041p = i24;
                                        this.f37037l = eVarArr[i24];
                                    }
                                    i3 = 3;
                                    z10 = true;
                                    break;
                            }
                        } else {
                            i3 = i15;
                            z10 = true;
                            if (iH3 <= 255) {
                                this.f37037l.a((char) (iH3 & 255));
                            } else {
                                d.t(33, iH3, "Invalid base command: ", "Cea708Decoder");
                            }
                            i16 = 7;
                            i11 = 2;
                            c = 6;
                        }
                        z11 = z10;
                        i16 = 7;
                        i11 = 2;
                        c = 6;
                    }
                    z10 = true;
                    c = 6;
                    i3 = i15;
                } else {
                    i3 = i15;
                    z10 = true;
                    int iH13 = vVar3.h(8);
                    if (iH13 <= 31) {
                        i16 = 7;
                        if (iH13 > 7) {
                            if (iH13 <= 15) {
                                vVar3.q(8);
                            } else if (iH13 <= 23) {
                                vVar3.q(16);
                            } else if (iH13 <= 31) {
                                vVar3.q(24);
                            }
                        }
                    } else {
                        i16 = 7;
                        if (iH13 <= 127) {
                            if (iH13 == 32) {
                                this.f37037l.a(' ');
                            } else if (iH13 == 33) {
                                this.f37037l.a((char) 160);
                            } else if (iH13 == 37) {
                                this.f37037l.a((char) 8230);
                            } else if (iH13 == 42) {
                                this.f37037l.a((char) 352);
                            } else if (iH13 == 44) {
                                this.f37037l.a((char) 338);
                            } else if (iH13 == 63) {
                                this.f37037l.a((char) 376);
                            } else if (iH13 == 57) {
                                this.f37037l.a((char) 8482);
                            } else if (iH13 == 58) {
                                this.f37037l.a((char) 353);
                            } else if (iH13 == 60) {
                                this.f37037l.a((char) 339);
                            } else if (iH13 != 61) {
                                switch (iH13) {
                                    case 48:
                                        this.f37037l.a((char) 9608);
                                        break;
                                    case 49:
                                        this.f37037l.a((char) 8216);
                                        break;
                                    case 50:
                                        this.f37037l.a((char) 8217);
                                        break;
                                    case 51:
                                        this.f37037l.a((char) 8220);
                                        break;
                                    case 52:
                                        this.f37037l.a((char) 8221);
                                        break;
                                    case 53:
                                        this.f37037l.a((char) 8226);
                                        break;
                                    default:
                                        switch (iH13) {
                                            case 118:
                                                this.f37037l.a((char) 8539);
                                                break;
                                            case 119:
                                                this.f37037l.a((char) 8540);
                                                break;
                                            case 120:
                                                this.f37037l.a((char) 8541);
                                                break;
                                            case 121:
                                                this.f37037l.a((char) 8542);
                                                break;
                                            case LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL /* 122 */:
                                                this.f37037l.a((char) 9474);
                                                break;
                                            case LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING /* 123 */:
                                                this.f37037l.a((char) 9488);
                                                break;
                                            case 124:
                                                this.f37037l.a((char) 9492);
                                                break;
                                            case 125:
                                                this.f37037l.a((char) 9472);
                                                break;
                                            case 126:
                                                this.f37037l.a((char) 9496);
                                                break;
                                            case 127:
                                                this.f37037l.a((char) 9484);
                                                break;
                                            default:
                                                d.t(33, iH13, "Invalid G2 character: ", "Cea708Decoder");
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                this.f37037l.a((char) 8480);
                            }
                            z11 = true;
                        } else if (iH13 > 159) {
                            i11 = 2;
                            c = 6;
                            if (iH13 <= 255) {
                                if (iH13 == 160) {
                                    this.f37037l.a((char) 13252);
                                } else {
                                    d.t(33, iH13, "Invalid G3 character: ", "Cea708Decoder");
                                    this.f37037l.a('_');
                                }
                                z11 = true;
                            } else {
                                d.t(37, iH13, "Invalid extended command: ", "Cea708Decoder");
                            }
                        } else if (iH13 <= 135) {
                            vVar3.q(32);
                        } else if (iH13 <= 143) {
                            vVar3.q(40);
                        } else if (iH13 <= 159) {
                            i11 = 2;
                            vVar3.q(2);
                            c = 6;
                            vVar3.q(vVar3.h(6) * 8);
                        }
                    }
                    i11 = 2;
                    c = 6;
                }
                i15 = i3;
                i16 = i16;
                i11 = i11;
            }
            if (z11) {
                this.f37038m = j();
            }
        }
        this.f37040o = null;
    }

    public final List j() {
        d dVar;
        Layout.Alignment alignment;
        float f10;
        float f11;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 8; i3++) {
            e[] eVarArr = this.k;
            e eVar = eVarArr[i3];
            if (eVar.c && (!eVar.f37015a.isEmpty() || eVar.f37016b.length() != 0)) {
                e eVar2 = eVarArr[i3];
                if (eVar2.f37017d) {
                    ArrayList arrayList2 = eVar2.f37015a;
                    if (!eVar2.c || (arrayList2.isEmpty() && eVar2.f37016b.length() == 0)) {
                        dVar = null;
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i10));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) eVar2.b());
                        int i11 = eVar2.f37023l;
                        if (i11 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else if (i11 == 1) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else if (i11 != 2) {
                            if (i11 != 3) {
                                throw new IllegalArgumentException(c.i(43, eVar2.f37023l, "Unexpected justification value: "));
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        Layout.Alignment alignment2 = alignment;
                        if (eVar2.f37019f) {
                            f10 = eVar2.f37021h / 99.0f;
                            f11 = eVar2.f37020g / 99.0f;
                        } else {
                            f10 = eVar2.f37021h / 209.0f;
                            f11 = eVar2.f37020g / 74.0f;
                        }
                        float f12 = (f10 * 0.9f) + 0.05f;
                        float f13 = (f11 * 0.9f) + 0.05f;
                        int i12 = eVar2.f37022i;
                        int i13 = i12 / 3;
                        int i14 = i13 == 0 ? 0 : i13 == 1 ? 1 : 2;
                        int i15 = i12 % 3;
                        int i16 = i15 == 0 ? 0 : i15 == 1 ? 1 : 2;
                        int i17 = eVar2.f37026o;
                        dVar = new d(spannableStringBuilder, alignment2, f13, i14, f12, i16, i17 != e.x, i17, eVar2.f37018e);
                    }
                    if (dVar != null) {
                        arrayList.add(dVar);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, d.c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            arrayList3.add(((d) arrayList.get(i18)).f37005a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void k() {
        for (int i3 = 0; i3 < 8; i3++) {
            this.k[i3].d();
        }
    }
}
