package p013b;

import Ee.h;
import Ee.i;
import com.startburst.sdk.api.BaseOpusDecoder;
import com.startburst.sdk.api.IAsrCallback;
import com.startburst.sdk.req.WsAsrReq;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.FileOutputStream;
import p058e3.a;
import p078fc.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements BaseOpusDecoder.PcmDataListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f13728a;

    public d(f fVar) {
        this.f13728a = fVar;
    }

    @Override // com.startburst.sdk.api.BaseOpusDecoder.PcmDataListener
    public final void onIntensityData(int i3, float[][] fArr) {
        f fVar = this.f13728a;
        IAsrCallback iAsrCallback = fVar.f13732B;
        if (iAsrCallback == null || !fVar.f13743e) {
            return;
        }
        iAsrCallback.onIntensityData(i3, fArr);
    }

    @Override // com.startburst.sdk.api.BaseOpusDecoder.PcmDataListener
    public final void onStereoData(int i3, int i10, byte[] bArr) {
        char c;
        int i11;
        byte[][] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        f fVar = this.f13728a;
        fVar.f13745g = b.j(fVar.f13745g, bArr);
        a.c(new StringBuilder("onStereoData-cachePcm-"), fVar.f13745g.length, "AsrBtDataManager");
        byte[] bArr5 = fVar.f13745g;
        if (bArr5.length < ((fVar.f13758v * 16000) / 1000) * 4) {
            return;
        }
        if (bArr5.length == 0 || bArr5.length % 4 != 0) {
            c = 1;
            i11 = 0;
            p169n2.a.a("无效的PCM数据: 长度必须是4的倍数(16位双声道)");
            bArr2 = null;
        } else {
            int i12 = 2;
            int length = bArr5.length / 2;
            byte[] bArr6 = new byte[length];
            byte[] bArr7 = new byte[length];
            int length2 = bArr5.length / 4;
            int i13 = 1280;
            short[] sArr = new short[1280];
            short[] sArr2 = new short[1280];
            int i14 = 0;
            while (i14 < length2) {
                int iMin = Math.min(i13, length2 - i14);
                for (int i15 = 0; i15 < iMin; i15++) {
                    int i16 = (i14 + i15) * 4;
                    short s10 = (short) (((bArr5[i16 + 1] & 255) << 8) | (bArr5[i16] & 255));
                    short s11 = (short) ((bArr5[i16 + 2] & 255) | ((bArr5[i16 + 3] & 255) << 8));
                    sArr[i15] = s10;
                    sArr2[i15] = s11;
                }
                int i17 = 0;
                while (i17 < iMin) {
                    int i18 = (i14 + i17) * i12;
                    short s12 = sArr[i17];
                    bArr6[i18] = (byte) (s12 & Http2CodecUtil.MAX_UNSIGNED_BYTE);
                    int i19 = i18 + 1;
                    bArr6[i19] = (byte) ((s12 >> 8) & 255);
                    short s13 = sArr2[i17];
                    bArr7[i18] = (byte) (s13 & Http2CodecUtil.MAX_UNSIGNED_BYTE);
                    bArr7[i19] = (byte) ((s13 >> 8) & 255);
                    i17++;
                    i12 = 2;
                }
                i14 += 1280;
                i12 = 2;
                i13 = 1280;
            }
            c = 1;
            i11 = 0;
            bArr2 = new byte[i12][];
            bArr2[0] = bArr6;
            bArr2[1] = bArr7;
        }
        byte[][] bArr8 = bArr2;
        if (bArr8 == null) {
            return;
        }
        if (bArr8[i11].length > 0) {
            if (h.f1460q == null) {
                h.f1460q = new h();
            }
            h hVar = h.f1460q;
            byte[] bArr9 = bArr8[i11];
            hVar.getClass();
            WsAsrReq wsAsrReq = new WsAsrReq();
            wsAsrReq.setType("data");
            wsAsrReq.setData(A6.a.a(bArr9));
            hVar.a(hVar.j.toJson(wsAsrReq));
            a.c(new StringBuilder("send--data--"), bArr9.length, "AsrWsRequestLeft");
            try {
                FileOutputStream fileOutputStream = fVar.f13747i;
                if (fileOutputStream != null && (bArr4 = bArr8[i11]) != null) {
                    fileOutputStream.write(bArr4);
                }
            } catch (Exception e10) {
                p169n2.a.b("AsrBtDataManager", "write record stream failed" + e10.getMessage());
            }
        }
        if (bArr8[c].length > 0) {
            if (i.f1474q == null) {
                i.f1474q = new i();
            }
            i iVar = i.f1474q;
            byte[] bArr10 = bArr8[c];
            iVar.getClass();
            WsAsrReq wsAsrReq2 = new WsAsrReq();
            wsAsrReq2.setType("data");
            wsAsrReq2.setData(A6.a.a(bArr10));
            iVar.a(iVar.j.toJson(wsAsrReq2));
            a.c(new StringBuilder("send--data--"), bArr10.length, "AsrWsRequestRight");
            try {
                FileOutputStream fileOutputStream2 = fVar.j;
                if (fileOutputStream2 != null && (bArr3 = bArr8[c]) != null) {
                    fileOutputStream2.write(bArr3);
                }
            } catch (Exception e11) {
                p169n2.a.b("AsrBtDataManager", "write record stream failed" + e11.getMessage());
            }
        }
        fVar.f13745g = new byte[i11];
    }
}
