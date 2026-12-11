package I8;

import P0.g;
import Q8.l;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.SparseBooleanArray;
import androidx.compose.foundation.text.o;
import com.bluetrum.abpartool.ParTool;
import com.bluetrum.abpartool.utils.ImageUtils;
import com.facebook.react.modules.appstate.AppStateModule;
import com.realsil.sdk.bbpro.params.Mmi;
import com.topstep.fitcloud.sdk.v2.utils.dial.DialDrawer$Position;
import com.topstep.fitcloud.sdk.v2.utils.dial.DialWriter$WriterException;
import com.topstep.fitcloud.sdk.v2.utils.dial.DialWriter$a;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    /* JADX WARN: Code duplicated, block: B:100:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:103:0x053f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0541  */
    /* JADX WARN: Code duplicated, block: B:107:0x0552  */
    /* JADX WARN: Code duplicated, block: B:110:0x056e  */
    /* JADX WARN: Code duplicated, block: B:112:0x057e  */
    /* JADX WARN: Code duplicated, block: B:116:0x058c  */
    /* JADX WARN: Code duplicated, block: B:118:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:120:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:124:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:126:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:128:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:132:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:134:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:164:0x0675  */
    /* JADX WARN: Code duplicated, block: B:168:0x0687  */
    /* JADX WARN: Code duplicated, block: B:172:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:175:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:177:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:178:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:182:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:184:0x0700  */
    /* JADX WARN: Code duplicated, block: B:186:0x0730  */
    /* JADX WARN: Code duplicated, block: B:191:0x0786 A[LOOP:9: B:190:0x0784->B:191:0x0786, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:195:0x0803  */
    /* JADX WARN: Code duplicated, block: B:198:0x080d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x0819  */
    /* JADX WARN: Code duplicated, block: B:206:0x0825  */
    /* JADX WARN: Code duplicated, block: B:208:0x0828  */
    /* JADX WARN: Code duplicated, block: B:210:0x082c  */
    /* JADX WARN: Code duplicated, block: B:212:0x082f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0832  */
    /* JADX WARN: Code duplicated, block: B:217:0x0851  */
    /* JADX WARN: Code duplicated, block: B:222:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:224:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:226:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:228:0x08b4 A[LOOP:13: B:227:0x08b2->B:228:0x08b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:230:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:232:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:234:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:236:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:238:0x0905  */
    /* JADX WARN: Code duplicated, block: B:245:0x093a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:246:0x093c  */
    /* JADX WARN: Code duplicated, block: B:248:0x0940  */
    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:250:0x0943 A[LOOP:17: B:249:0x0941->B:250:0x0943, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x098a  */
    /* JADX WARN: Code duplicated, block: B:255:0x098e  */
    /* JADX WARN: Code duplicated, block: B:257:0x0992  */
    /* JADX WARN: Code duplicated, block: B:259:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:262:0x0b13  */
    /* JADX WARN: Code duplicated, block: B:264:0x0b16  */
    /* JADX WARN: Code duplicated, block: B:266:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:270:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:274:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:276:0x0b85 A[LOOP:20: B:275:0x0b83->B:276:0x0b85, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:279:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:280:0x0ba0 A[PHI: r30
  0x0ba0: PHI (r30v4 byte) = (r30v2 byte), (r30v6 byte) binds: [B:254:0x098c, B:279:0x0b9e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:282:0x0bb5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:302:0x0c36  */
    /* JADX WARN: Code duplicated, block: B:306:0x0c5a  */
    /* JADX WARN: Code duplicated, block: B:308:0x0c84  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:310:0x0c88  */
    /* JADX WARN: Code duplicated, block: B:316:0x07fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x0580 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x068d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x05ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x05c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x0732 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x0854 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:354:0x090f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0b75 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x0b44 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:39:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:43:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:44:0x0303  */
    /* JADX WARN: Code duplicated, block: B:46:0x0308  */
    /* JADX WARN: Code duplicated, block: B:50:0x0310  */
    /* JADX WARN: Code duplicated, block: B:51:0x0319  */
    /* JADX WARN: Code duplicated, block: B:53:0x031d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0328  */
    /* JADX WARN: Code duplicated, block: B:56:0x032c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0335  */
    /* JADX WARN: Code duplicated, block: B:59:0x0339  */
    /* JADX WARN: Code duplicated, block: B:60:0x0344  */
    /* JADX WARN: Code duplicated, block: B:62:0x037c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0383  */
    /* JADX WARN: Code duplicated, block: B:66:0x0400 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x0406  */
    /* JADX WARN: Code duplicated, block: B:72:0x0411  */
    /* JADX WARN: Code duplicated, block: B:73:0x0413  */
    /* JADX WARN: Code duplicated, block: B:75:0x0416 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x0418 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x041a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x0478  */
    /* JADX WARN: Code duplicated, block: B:87:0x047b A[Catch: Exception -> 0x0c19, TryCatch #0 {Exception -> 0x0c19, blocks: (B:84:0x042b, B:88:0x0497, B:87:0x047b), top: B:312:0x042b }] */
    /* JADX WARN: Code duplicated, block: B:91:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:93:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:95:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:96:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:99:0x04fa  */
    /* JADX WARN: Instruction removed from duplicated block: B:116:0x058c, please report this as an issue */
    public static void a(RandomAccessFile randomAccessFile, Bitmap bitmap, Bitmap bitmap2, DialDrawer$Position dialDrawer$Position, int i3, int i10) throws IOException, DialWriter$WriterException {
        char c;
        byte b10;
        boolean z10;
        long j;
        long j2;
        int i11;
        short s10;
        long j3;
        e eVar;
        short s11;
        short s12;
        int i12;
        boolean z11;
        long jC;
        d dVar;
        Ne.b bVar;
        short s13;
        int i13;
        int i14;
        boolean z12;
        DialWriter$a dialWriter$a;
        String str;
        Bitmap bitmapCreateBitmap;
        int i15;
        e eVar2;
        short s14;
        short s15;
        short s16;
        int iF;
        int iF2;
        long jE;
        int width;
        int height;
        boolean z13;
        Bitmap.Config config;
        Bitmap.Config config2;
        boolean z14;
        Bitmap bitmapCreateBitmap2;
        float f10;
        Bitmap bitmap3;
        org.bouncycastle.jcajce.util.a aVar;
        byte[] bArr;
        boolean z15;
        int i16;
        int i17;
        byte[] bArrRawToPar;
        byte b11;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int pixel;
        byte b16;
        byte b17;
        byte b18;
        ArrayList arrayList;
        ArrayList arrayList2;
        int height2;
        double dSqrt;
        Bitmap bitmapCreateScaledBitmap;
        Bitmap bitmap4;
        P0.d[] dVarArr;
        SparseBooleanArray sparseBooleanArray;
        androidx.collection.f fVar;
        ArrayList arrayList3;
        int size;
        int i36;
        P0.e eVar3;
        int i37;
        int size2;
        int i38;
        ArrayList arrayList4;
        int size3;
        int[] iArr;
        int i39;
        int height3;
        int[] iArr2;
        byte[] bArr2;
        int i40;
        int length;
        byte[] bArr3;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        P0.e eVar4;
        int i46;
        g gVar;
        float[] fArr;
        float[] fArr2;
        float f11;
        int i47;
        int size4;
        int i48;
        P0.e eVar5;
        float f12;
        P0.e eVar6;
        int length2;
        int i49;
        float f13;
        P0.e eVar7;
        int i50;
        byte[] bArr4 = new byte[64];
        randomAccessFile.seek(0L);
        int i51 = 0;
        randomAccessFile.read(bArr4, 0, 32);
        byte b19 = 5;
        if (bArr4[0] == 84) {
            c = '@';
            if (bArr4[1] == 79 && bArr4[2] == 80) {
                b10 = 3;
                if (bArr4[3] == 83 && bArr4[4] == 84 && bArr4[5] == 69 && bArr4[6] == 80 && l.d(bArr4, 12, 4, false) == randomAccessFile.length()) {
                    z10 = true;
                }
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o("Fc#GUIWriter");
                bVar2.e("is568x:%b", Boolean.valueOf(z10));
                if (z10) {
                    j = 1024;
                } else {
                    j = 1536;
                }
                j2 = j;
                randomAccessFile.seek(j2 + 16);
                randomAccessFile.read(bArr4, 0, 4);
                long jE2 = b.e(0, bArr4);
                randomAccessFile.seek(j2 + 32);
                randomAccessFile.read(bArr4, 0, 4);
                int iF3 = b.f(0, bArr4);
                int iF4 = b.f(2, bArr4);
                i11 = 2;
                randomAccessFile.seek(j2 + 38);
                randomAccessFile.read(bArr4, 0, 1);
                short s17 = (short) (bArr4[0] & 255);
                if (z10) {
                    randomAccessFile.seek(j2 + 39);
                    randomAccessFile.read(bArr4, 0, 1);
                    s10 = (short) (bArr4[0] & 255);
                } else {
                    s10 = 0;
                }
                bVar2.o("Fc#GUIWriter");
                bVar2.e("addr_offset:%d  lcd_width:%d  lcd_height:%d  rotate=%d  platform=%d", Long.valueOf(jE2), Integer.valueOf(iF3), Integer.valueOf(iF4), Integer.valueOf(s10), Integer.valueOf(s17));
                j3 = j2 + jE2;
                randomAccessFile.seek(j3);
                eVar = new e();
                byte[] bArr5 = new byte[76];
                randomAccessFile.read(bArr5);
                eVar.f2749a = b.e(0, bArr5);
                eVar.f2750b = b.f(4, bArr5);
                eVar.c = b.f(6, bArr5);
                eVar.f2751d = b.e(8, bArr5);
                eVar.f2752e = b.f(12, bArr5);
                eVar.f2753f = b.f(14, bArr5);
                s11 = 14;
                eVar.f2754g = b.e(16, bArr5);
                eVar.f2755h = b.f(20, bArr5);
                eVar.f2756i = b.f(22, bArr5);
                eVar.j = b.f(24, bArr5);
                eVar.k = b.f(26, bArr5);
                eVar.f2757l = b.e(28, bArr5);
                s12 = s17;
                eVar.f2758m = b.f(32, bArr5);
                eVar.f2759n = (short) (bArr5[34] & 255);
                eVar.f2760o = (short) (bArr5[35] & 255);
                eVar.f2761p = new c[]{c.a(36, bArr5), c.a(46, bArr5), c.a(56, bArr5), c.a(66, bArr5)};
                bVar2.o("Fc#GUIWriter");
                bVar2.e(eVar.toString(), new Object[0]);
                bVar2.o("Fc#GUIWriter");
                bVar2.e(eVar.f2761p[0].toString(), new Object[0]);
                bVar2.o("Fc#GUIWriter");
                bVar2.e(eVar.f2761p[1].toString(), new Object[0]);
                bVar2.o("Fc#GUIWriter");
                bVar2.e(eVar.f2761p[i11].toString(), new Object[0]);
                bVar2.o("Fc#GUIWriter");
                bVar2.e(eVar.f2761p[b10].toString(), new Object[0]);
                i12 = 0;
                while (i12 < eVar.f2750b) {
                    jC = D0.c.c(eVar.c, i12, eVar.f2749a, j2);
                    randomAccessFile.seek(jC);
                    dVar = new d();
                    byte[] bArr6 = new byte[32];
                    randomAccessFile.read(bArr6);
                    dVar.f2736a = (short) (bArr6[i51] & 255);
                    dVar.f2737b = (short) (bArr6[1] & 255);
                    dVar.c = (short) (bArr6[i11] & 255);
                    dVar.f2738d = (short) (bArr6[b10] & 255);
                    int i52 = i51;
                    dVar.f2739e = (short) b.f(4, bArr6);
                    dVar.f2740f = (short) b.f(6, bArr6);
                    dVar.f2741g = (short) b.f(8, bArr6);
                    dVar.f2742h = (short) b.f(10, bArr6);
                    dVar.f2743i = b.f(12, bArr6);
                    dVar.j = (short) (bArr6[s11] & 255);
                    dVar.k = (short) (bArr6[15] & 255);
                    dVar.f2744l = (short) (bArr6[16] & 255);
                    dVar.f2745m = (short) (bArr6[17] & 255);
                    dVar.f2746n = (short) (bArr6[18] & 255);
                    dVar.f2747o = (short) (bArr6[19] & 255);
                    int[] iArr3 = new int[6];
                    dVar.f2748p = iArr3;
                    iArr3[i52] = b.f(20, bArr6);
                    dVar.f2748p[1] = b.f(22, bArr6);
                    dVar.f2748p[i11] = b.f(24, bArr6);
                    dVar.f2748p[b10] = b.f(26, bArr6);
                    dVar.f2748p[4] = b.f(28, bArr6);
                    dVar.f2748p[b19] = b.f(30, bArr6);
                    bVar = Ne.d.f3853a;
                    bVar.o("Fc#GUIWriter");
                    boolean z16 = z10;
                    bVar.e(dVar.toString(), new Object[i52]);
                    s13 = dVar.f2737b;
                    if (s13 != 0) {
                        if (s13 == 6) {
                            z12 = true;
                            if (dVar.f2738d == 1) {
                                dialWriter$a = DialWriter$a.PREVIEW;
                                str = "preview";
                                bitmapCreateBitmap = bitmap2;
                            }
                        } else if (s13 == 9 && eVar.f2760o == 1) {
                            if (dialDrawer$Position == DialDrawer$Position.TOP) {
                                c cVar = eVar.f2761p[1];
                                i14 = cVar.c;
                                i13 = cVar.f2733d;
                            } else if (dialDrawer$Position == DialDrawer$Position.BOTTOM) {
                                c cVar2 = eVar.f2761p[0];
                                i14 = cVar2.c;
                                i13 = cVar2.f2733d;
                            } else if (dialDrawer$Position == DialDrawer$Position.LEFT) {
                                c cVar3 = eVar.f2761p[i11];
                                i14 = cVar3.c;
                                i13 = cVar3.f2733d;
                            } else if (dialDrawer$Position == DialDrawer$Position.RIGHT) {
                                c cVar4 = eVar.f2761p[b10];
                                i14 = (short) cVar4.c;
                                i13 = (short) cVar4.f2733d;
                            } else {
                                i13 = 0;
                                i14 = 0;
                            }
                            dVar.f2739e = (short) i14;
                            dVar.f2740f = (short) i13;
                            c cVar5 = eVar.f2761p[0];
                            cVar5.c = i14;
                            cVar5.f2733d = i13;
                            bArr4[0] = (byte) i14;
                            bArr4[1] = (byte) (i14 >> 8);
                            bArr4[i11] = (byte) i13;
                            bArr4[b10] = (byte) (i13 >> 8);
                            randomAccessFile.seek(j3 + 38);
                            randomAccessFile.write(bArr4, 0, 4);
                            randomAccessFile.seek(jC + 4);
                            randomAccessFile.write(bArr4, 0, 4);
                        }
                        str = "";
                        bitmapCreateBitmap = null;
                        dialWriter$a = null;
                        z12 = false;
                    } else if (dVar.f2745m == 0) {
                        dialWriter$a = DialWriter$a.BACKGROUND;
                        str = AppStateModule.APP_STATE_BACKGROUND;
                        bitmapCreateBitmap = bitmap;
                        z12 = true;
                    } else {
                        str = "";
                        bitmapCreateBitmap = null;
                        dialWriter$a = null;
                        z12 = false;
                    }
                    if (bitmapCreateBitmap != null) {
                        short s18 = s12;
                        randomAccessFile.seek((((long) dVar.f2743i) * 12) + eVar.f2751d + 2 + j2);
                        randomAccessFile.read(bArr4, 0, 10);
                        s15 = (short) (bArr4[0] & 255);
                        s16 = (short) (bArr4[1] & 255);
                        int i53 = i11;
                        i15 = i12;
                        iF = b.f(i53, bArr4);
                        s12 = s18;
                        iF2 = b.f(4, bArr4);
                        jE = b.e(6, bArr4);
                        bVar.o("Fc#GUIWriter");
                        eVar2 = eVar;
                        boolean z17 = z12;
                        bVar.e("bitmap_bpp=%d bitmap_width=%d bitmap_height=%d bitmap_address=%d", Short.valueOf(s15), Integer.valueOf(iF), Integer.valueOf(iF2), Long.valueOf(jE));
                        width = bitmapCreateBitmap.getWidth();
                        height = bitmapCreateBitmap.getHeight();
                        bVar.o("Fc#GUIWriter");
                        bVar.e("modifyBitmap[%s] bitmap size[%d,%d]", str, Integer.valueOf(width), Integer.valueOf(height));
                        if (iF != width && iF2 == height && s10 == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        config = bitmapCreateBitmap.getConfig();
                        String str2 = str;
                        config2 = Bitmap.Config.ARGB_8888;
                        if (config == config2) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z13 || !z14) {
                            if (!z14 && !z17) {
                                throw new DialWriter$WriterException(dialWriter$a == DialWriter$a.BACKGROUND ? b10 : b19);
                            }
                            try {
                                bitmapCreateBitmap2 = Bitmap.createBitmap(iF, iF2, config2);
                                Canvas canvas = new Canvas(bitmapCreateBitmap2);
                                float f14 = iF;
                                float f15 = width;
                                float f16 = iF2;
                                float f17 = height;
                                float fMax = Math.max(f14 / f15, f16 / f17);
                                canvas.scale(fMax, fMax);
                                canvas.translate(o.a(fMax, f15, f14, 2.0f), o.a(fMax, f17, f16, 2.0f));
                                Paint paint = new Paint();
                                paint.setFilterBitmap(true);
                                canvas.drawBitmap(bitmapCreateBitmap, new Matrix(), paint);
                                f10 = s10 * 90.0f;
                                if (Math.abs(f10 % 360.0f) < 1.0E-4f) {
                                    bitmapCreateBitmap = bitmapCreateBitmap2;
                                } else {
                                    Matrix matrix = new Matrix();
                                    matrix.postRotate(f10);
                                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap2, 0, 0, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight(), matrix, true);
                                }
                                iF = bitmapCreateBitmap.getWidth();
                                iF2 = bitmapCreateBitmap.getHeight();
                            } catch (Exception e10) {
                                Ne.b bVar3 = Ne.d.f3853a;
                                bVar3.o("Fc#GUIWriter");
                                bVar3.n(e10, "Scale Bitmap[%s] failed", str2);
                                throw new DialWriter$WriterException(dialWriter$a == DialWriter$a.BACKGROUND ? 2 : 4);
                            }
                        }
                        if (s15 == 8) {
                            arrayList = new ArrayList();
                            arrayList2 = new ArrayList();
                            if (bitmapCreateBitmap.isRecycled()) {
                                throw new IllegalArgumentException("Bitmap is not valid");
                            }
                            arrayList2.add(P0.f.f3982a);
                            arrayList.add(g.f3983d);
                            arrayList.add(g.f3984e);
                            arrayList.add(g.f3985f);
                            arrayList.add(g.f3986g);
                            arrayList.add(g.f3987h);
                            arrayList.add(g.f3988i);
                            arrayList2.clear();
                            height2 = bitmapCreateBitmap.getHeight() * bitmapCreateBitmap.getWidth();
                            if (height2 > 12544) {
                                dSqrt = Math.sqrt(((double) 12544) / ((double) height2));
                            } else {
                                dSqrt = -1.0d;
                            }
                            if (dSqrt <= 0.0d) {
                                bitmapCreateScaledBitmap = bitmapCreateBitmap;
                            } else {
                                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) Math.ceil(((double) bitmapCreateBitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmapCreateBitmap.getHeight()) * dSqrt), false);
                            }
                            int width2 = bitmapCreateScaledBitmap.getWidth();
                            int height4 = bitmapCreateScaledBitmap.getHeight();
                            int[] iArr4 = new int[width2 * height4];
                            bitmapCreateScaledBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height4);
                            bitmap4 = bitmapCreateScaledBitmap;
                            if (arrayList2.isEmpty()) {
                                dVarArr = null;
                            } else {
                                dVarArr = (P0.d[]) arrayList2.toArray(new P0.d[arrayList2.size()]);
                            }
                            P0.c cVar6 = new P0.c(iArr4, dVarArr);
                            if (bitmap4 != bitmapCreateBitmap) {
                                bitmap4.recycle();
                            }
                            sparseBooleanArray = new SparseBooleanArray();
                            fVar = new androidx.collection.f(0);
                            arrayList3 = cVar6.c;
                            size = arrayList3.size();
                            i36 = Integer.MIN_VALUE;
                            Bitmap bitmap5 = bitmapCreateBitmap;
                            eVar3 = null;
                            i37 = 0;
                            while (i37 < size) {
                                int i54 = size;
                                eVar7 = (P0.e) arrayList3.get(i37);
                                int i55 = i37;
                                i50 = eVar7.f3977e;
                                if (i50 > i36) {
                                    eVar3 = eVar7;
                                    i36 = i50;
                                }
                                i37 = i55 + 1;
                                size = i54;
                            }
                            size2 = arrayList.size();
                            i38 = 0;
                            while (i38 < size2) {
                                gVar = (g) arrayList.get(i38);
                                ArrayList arrayList5 = arrayList;
                                fArr = gVar.c;
                                int i56 = size2;
                                fArr2 = gVar.f3989a;
                                int i57 = i38;
                                f11 = 0.0f;
                                for (float f18 : fArr) {
                                    if (f18 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                        f11 += f18;
                                    }
                                }
                                if (f11 != CropImageView.DEFAULT_ASPECT_RATIO) {
                                    length2 = fArr.length;
                                    for (i49 = 0; i49 < length2; i49++) {
                                        f13 = fArr[i49];
                                        if (f13 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                            fArr[i49] = f13 / f11;
                                        }
                                    }
                                }
                                size4 = arrayList3.size();
                                float f19 = 0.0f;
                                i48 = 0;
                                eVar5 = null;
                                while (i48 < size4) {
                                    int i58 = size4;
                                    P0.e eVar8 = (P0.e) arrayList3.get(i48);
                                    float[] fArrB = eVar8.b();
                                    f12 = fArrB[1];
                                    ArrayList arrayList6 = arrayList3;
                                    float[] fArr3 = gVar.f3990b;
                                    if (f12 >= fArr2[0] || f12 > fArr2[2]) {
                                        eVar6 = eVar3;
                                    } else {
                                        float f20 = fArrB[2];
                                        if (f20 < fArr3[0] || f20 > fArr3[2] || sparseBooleanArray.get(eVar8.f3976d)) {
                                            eVar6 = eVar3;
                                        } else {
                                            float[] fArrB2 = eVar8.b();
                                            int i59 = eVar3 != null ? eVar3.f3977e : 1;
                                            eVar6 = eVar3;
                                            float[] fArr4 = gVar.c;
                                            float f21 = fArr4[0];
                                            float fAbs = f21 > CropImageView.DEFAULT_ASPECT_RATIO ? (1.0f - Math.abs(fArrB2[1] - fArr2[1])) * f21 : 0.0f;
                                            float f22 = fArr4[1];
                                            float fAbs2 = f22 > CropImageView.DEFAULT_ASPECT_RATIO ? (1.0f - Math.abs(fArrB2[2] - fArr3[1])) * f22 : 0.0f;
                                            float f23 = fArr4[2];
                                            float f24 = fAbs + fAbs2 + (f23 > CropImageView.DEFAULT_ASPECT_RATIO ? (eVar8.f3977e / i59) * f23 : 0.0f);
                                            if (eVar5 == null || f24 > f19) {
                                                eVar5 = eVar8;
                                                f19 = f24;
                                            }
                                        }
                                    }
                                    i48++;
                                    size4 = i58;
                                    arrayList3 = arrayList6;
                                    eVar3 = eVar6;
                                }
                                P0.e eVar9 = eVar3;
                                ArrayList arrayList7 = arrayList3;
                                if (eVar5 != null) {
                                    sparseBooleanArray.append(eVar5.f3976d, true);
                                }
                                fVar.put(gVar, eVar5);
                                i38 = i57 + 1;
                                arrayList = arrayList5;
                                size2 = i56;
                                arrayList3 = arrayList7;
                                eVar3 = eVar9;
                            }
                            arrayList4 = arrayList3;
                            sparseBooleanArray.clear();
                            size3 = Collections.unmodifiableList(arrayList4).size();
                            if (size3 < 16) {
                                size3 = 16;
                            }
                            iArr = new int[size3];
                            for (i39 = 0; i39 < size3; i39++) {
                                List listUnmodifiableList = Collections.unmodifiableList(arrayList4);
                                h.f(listUnmodifiableList, "paletteGenerator.swatches");
                                eVar4 = (P0.e) s.F0(i39, listUnmodifiableList);
                                if (eVar4 != null) {
                                    i46 = eVar4.f3976d;
                                } else {
                                    i46 = 0;
                                }
                                iArr[i39] = i46;
                            }
                            height3 = bitmap5.getHeight() * bitmap5.getWidth();
                            iArr2 = new int[height3];
                            bitmap5.getPixels(iArr2, 0, bitmap5.getWidth(), 0, 0, bitmap5.getWidth(), bitmap5.getHeight());
                            bitmap3 = bitmap5;
                            bArr2 = new byte[height3];
                            i40 = 0;
                            while (i40 < height3) {
                                i42 = Integer.MAX_VALUE;
                                int i60 = height3;
                                i43 = 0;
                                i44 = 0;
                                while (i44 < size3) {
                                    int i61 = iArr2[i40];
                                    int i62 = iArr[i44];
                                    int iRed = Color.red(i61);
                                    int iGreen = Color.green(i61);
                                    int iBlue = Color.blue(i61);
                                    int iRed2 = iRed - Color.red(i62);
                                    int iGreen2 = iGreen - Color.green(i62);
                                    int iBlue2 = iBlue - Color.blue(i62);
                                    int i63 = size3;
                                    i45 = (iBlue2 * iBlue2) + (iGreen2 * iGreen2) + (iRed2 * iRed2);
                                    if (i45 < i42) {
                                        i42 = i45;
                                        i43 = i44;
                                    }
                                    i44++;
                                    size3 = i63;
                                }
                                bArr2[i40] = (byte) i43;
                                i40++;
                                height3 = i60;
                                size3 = size3;
                            }
                            aVar = new org.bouncycastle.jcajce.util.a(6, iArr, bArr2);
                            length = iArr.length;
                            bVar.o("Fc#GUIWriter");
                            bVar.e("color_number=%d", Integer.valueOf(length));
                            randomAccessFile.seek(D0.c.c(iF2 + 1, 4L, jE, j2));
                            bArr4[0] = (byte) (length & 255);
                            bArr4[1] = (byte) ((length >> 8) & 255);
                            bArr4[2] = 0;
                            bArr4[b10] = 0;
                            randomAccessFile.write(bArr4, 0, 4);
                            int i64 = length * 2;
                            bArr3 = new byte[i64];
                            i41 = 0;
                            while (i41 < length) {
                                int i65 = iArr[i41];
                                int i66 = length;
                                byte b20 = (byte) ((i65 >> 8) & 255);
                                int i67 = i41 * 2;
                                bArr3[i67] = (byte) (((b20 & 255) >> 5) | (((byte) ((i65 >> 16) & 255)) & Mmi.AU_MMI_AV_PAUSE));
                                bArr3[i67 + 1] = (byte) (((b20 << 3) & 224) | ((((byte) (i65 & 255)) & 255) >> 3));
                                i41++;
                                length = i66;
                                iArr = iArr;
                            }
                            int i68 = length;
                            randomAccessFile.write(bArr3, 0, i64);
                            Ne.b bVar4 = Ne.d.f3853a;
                            bVar4.o("Fc#GUIWriter");
                            bVar4.e("buff={%d,%d,%d,%d,%d}", Integer.valueOf(i68), Integer.valueOf(bArr4[0] & 255), Integer.valueOf(bArr4[1] & 255), Integer.valueOf(bArr4[2] & 255), Integer.valueOf(bArr4[b10] & 255));
                        } else {
                            bitmap3 = bitmapCreateBitmap;
                            s10 = s10;
                            aVar = null;
                        }
                        if (s15 != 12 || s15 == 13 || s15 == s11) {
                            bArr = new byte[2097152];
                        } else {
                            bArr = new byte[2048];
                        }
                        if (bitmap3.getConfig() == Bitmap.Config.ARGB_8888) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (s15 == 1) {
                            for (i34 = 0; i34 < iF2; i34++) {
                                for (i35 = 0; i35 < iF; i35++) {
                                    pixel = bitmap3.getPixel(i35, i34);
                                    b16 = (byte) (pixel & 255);
                                    b17 = (byte) ((pixel >> 8) & 255);
                                    b18 = (byte) ((pixel >> 16) & 255);
                                    if ((((byte) ((pixel >> 24) & 255)) & 255) <= 90) {
                                        b16 = 0;
                                        b17 = 0;
                                        b18 = 0;
                                    }
                                    int i69 = i35 * 2;
                                    bArr[i69] = (byte) ((b18 & Mmi.AU_MMI_AV_PAUSE) | ((b17 & 255) >> 5));
                                    bArr[i69 + 1] = (byte) (((b16 & 255) >> 3) | ((b17 << 3) & 224));
                                }
                                randomAccessFile.seek(D0.c.c(i34, 4L, jE, j2));
                                randomAccessFile.read(bArr4, 0, 4);
                                randomAccessFile.seek(b.e(0, bArr4) + j2);
                                randomAccessFile.write(bArr, 0, iF * 2);
                            }
                        } else if (s15 == 8) {
                            for (i32 = 0; i32 < iF2; i32++) {
                                for (i33 = 0; i33 < iF; i33++) {
                                    bArr[i33] = ((byte[]) aVar.f36565b)[(i32 * iF) + i33];
                                }
                                randomAccessFile.seek(D0.c.c(i32, 4L, jE, j2));
                                randomAccessFile.read(bArr4, 0, 4);
                                randomAccessFile.seek(b.e(0, bArr4) + j2);
                                randomAccessFile.write(bArr, 0, iF);
                            }
                        } else if (s15 == 12) {
                            i30 = 0;
                            for (i29 = 0; i29 < iF2; i29++) {
                                for (i31 = 0; i31 < iF; i31++) {
                                    int pixel2 = bitmap3.getPixel(i31, i29);
                                    byte b21 = (byte) (pixel2 & 255);
                                    byte b22 = (byte) ((pixel2 >> 8) & 255);
                                    byte b23 = (byte) ((pixel2 >> 16) & 255);
                                    byte b24 = (byte) ((pixel2 >> 24) & 255);
                                    if (!z15 && (b24 & 255) <= 90) {
                                        b21 = 0;
                                        b22 = 0;
                                        b23 = 0;
                                    }
                                    int i70 = i30 + 1;
                                    bArr[i30] = (byte) (((b21 & 255) >> 3) | ((b22 << 3) & 224));
                                    i30 += 2;
                                    bArr[i70] = (byte) ((b23 & Mmi.AU_MMI_AV_PAUSE) | ((b22 & 255) >> 5));
                                }
                            }
                            randomAccessFile.seek(j2 + jE);
                            randomAccessFile.write(bArr, 0, i30);
                        } else {
                            if (s15 == 13) {
                                i27 = 0;
                                for (i26 = 0; i26 < iF2; i26++) {
                                    for (i28 = 0; i28 < iF; i28++) {
                                        int pixel3 = bitmap3.getPixel(i28, i26);
                                        byte b25 = (byte) ((pixel3 >> 8) & 255);
                                        bArr[i27] = (byte) (((((byte) (pixel3 & 255)) & 255) >> 3) | ((b25 << 3) & 224));
                                        int i71 = i27 + 2;
                                        bArr[i27 + 1] = (byte) (((b25 & 255) >> 5) | (((byte) ((pixel3 >> 16) & 255)) & Mmi.AU_MMI_AV_PAUSE));
                                        i27 += 3;
                                        bArr[i71] = (byte) ((pixel3 >> 24) & 255);
                                    }
                                }
                                randomAccessFile.seek(j2 + jE);
                                randomAccessFile.write(bArr, 0, i27);
                            } else if (s15 != 14) {
                                s14 = 14;
                                if (s15 != 14 && s16 == 1) {
                                    byte[] rawImageData = ImageUtils.getRawImageData(bitmap3);
                                    s12 = s12;
                                    if (s12 == 4) {
                                        bArrRawToPar = ParTool.rawToParv3(rawImageData, iF, iF2, false, false);
                                        i16 = iF;
                                        i17 = iF2;
                                    } else {
                                        i16 = iF;
                                        i17 = iF2;
                                        bArrRawToPar = ParTool.rawToPar(rawImageData, i16, i17, false, false, false);
                                    }
                                    if (bArrRawToPar != null) {
                                        int i72 = i16 * i17 * 2;
                                        int i73 = i72 % 4;
                                        if (i73 != 0) {
                                            i72 += 4 - i73;
                                        }
                                        Ne.b bVar5 = Ne.d.f3853a;
                                        bVar5.e(o.h(bArrRawToPar.length, i72, "\n maxLen=", androidx.media3.common.d.m(bVar5, "Fc#GUIWriter", "Convert image to PAR successfully.\nPAR info: size=")), new Object[0]);
                                        randomAccessFile.seek(j2 + jE);
                                        randomAccessFile.write(bArrRawToPar, 0, bArrRawToPar.length);
                                    } else {
                                        Ne.b bVar6 = Ne.d.f3853a;
                                        bVar6.o("Fc#GUIWriter");
                                        bVar6.e("Failed to convert image to PAR.", new Object[0]);
                                    }
                                }
                            } else {
                                b11 = b19;
                                if (s16 == b11) {
                                    int i74 = ((iF + 1) / 2) * 4 * iF2;
                                    i18 = i74 + 70;
                                    i19 = i18 % 4;
                                    if (i19 != 0) {
                                        i18 += 4 - i19;
                                    }
                                    bArr[0] = 66;
                                    bArr[1] = 77;
                                    bArr[2] = (byte) (i18 & 255);
                                    bArr[b10] = (byte) ((i18 >> 8) & 255);
                                    bArr[4] = (byte) ((i18 >> 16) & 255);
                                    bArr[5] = (byte) ((i18 >> 24) & 255);
                                    bArr[6] = 0;
                                    bArr[7] = 0;
                                    bArr[8] = 0;
                                    bArr[9] = 0;
                                    bArr[10] = 70;
                                    bArr[11] = 0;
                                    bArr[12] = 0;
                                    bArr[13] = 0;
                                    bArr[14] = Mmi.AU_MMI_AV_EQ_MODE_UP;
                                    bArr[15] = 0;
                                    bArr[16] = 0;
                                    bArr[17] = 0;
                                    bArr[18] = (byte) (iF & 255);
                                    bArr[19] = (byte) ((iF >> 8) & 255);
                                    bArr[20] = (byte) ((iF >> 16) & 255);
                                    bArr[21] = (byte) ((iF >> 24) & 255);
                                    bArr[22] = (byte) (iF2 & 255);
                                    bArr[23] = (byte) ((iF2 >> 8) & 255);
                                    bArr[24] = (byte) ((iF2 >> 16) & 255);
                                    bArr[25] = (byte) ((iF2 >> 24) & 255);
                                    bArr[26] = 1;
                                    bArr[27] = 0;
                                    bArr[28] = 16;
                                    bArr[29] = 0;
                                    bArr[30] = b10;
                                    bArr[31] = 0;
                                    bArr[32] = 0;
                                    bArr[33] = 0;
                                    bArr[34] = (byte) (i74 & 255);
                                    bArr[35] = (byte) ((i74 >> 8) & 255);
                                    bArr[36] = (byte) ((i74 >> 16) & 255);
                                    bArr[37] = (byte) ((i74 >> 24) & 255);
                                    bArr[38] = 0;
                                    bArr[39] = 0;
                                    bArr[40] = 0;
                                    bArr[41] = 0;
                                    bArr[42] = 0;
                                    bArr[43] = 0;
                                    bArr[44] = 0;
                                    bArr[45] = 0;
                                    bArr[46] = 0;
                                    bArr[47] = 0;
                                    bArr[48] = 0;
                                    bArr[49] = 0;
                                    bArr[50] = 0;
                                    bArr[51] = 0;
                                    bArr[52] = 0;
                                    bArr[53] = 0;
                                    bArr[54] = 0;
                                    bArr[55] = -8;
                                    bArr[56] = 0;
                                    bArr[57] = 0;
                                    bArr[58] = -32;
                                    bArr[59] = 7;
                                    bArr[60] = 0;
                                    bArr[61] = 0;
                                    bArr[62] = 31;
                                    bArr[63] = 0;
                                    bArr[c] = 0;
                                    bArr[65] = 0;
                                    bArr[66] = 0;
                                    bArr[67] = 0;
                                    bArr[68] = 0;
                                    bArr[69] = 0;
                                    i21 = 70;
                                    for (i20 = iF2 - 1; i20 >= 0; i20--) {
                                        for (i25 = 0; i25 < iF; i25++) {
                                            int pixel4 = bitmap3.getPixel(i25, i20);
                                            b12 = (byte) (pixel4 & 255);
                                            b13 = (byte) ((pixel4 >> 8) & 255);
                                            b14 = (byte) ((pixel4 >> 16) & 255);
                                            b15 = (byte) ((pixel4 >> 24) & 255);
                                            if (z15) {
                                                int i75 = b15 & 255;
                                                b12 = (byte) (((b12 & 255) * i75) / 255);
                                                b13 = (byte) (((b13 & 255) * i75) / 255);
                                                b14 = (byte) (((b14 & 255) * i75) / 255);
                                            }
                                            int i76 = i21 + 1;
                                            bArr[i21] = (byte) (((b13 << 3) & 224) | ((b12 & 255) >> 3));
                                            i21 += 2;
                                            bArr[i76] = (byte) ((b14 & Mmi.AU_MMI_AV_PAUSE) | ((b13 & 255) >> 5));
                                        }
                                        if (iF % 2 != 0) {
                                            int i77 = i21 + 1;
                                            bArr[i21] = 0;
                                            i21 += 2;
                                            bArr[i77] = 0;
                                        }
                                    }
                                    b19 = 5;
                                    i22 = i21 % 4;
                                    if (i22 != 0) {
                                        i23 = 4 - i22;
                                        i24 = 0;
                                        while (i24 < i23) {
                                            bArr[i21] = 0;
                                            i24++;
                                            i21++;
                                        }
                                    }
                                    randomAccessFile.seek(j2 + jE);
                                    randomAccessFile.write(bArr, 0, i21);
                                    s14 = 14;
                                } else {
                                    b19 = b11;
                                    s14 = 14;
                                    if (s15 != 14) {
                                    }
                                }
                            }
                            i12 = i15 + 1;
                            s11 = s14;
                            z10 = z16;
                            eVar = eVar2;
                            s10 = s10;
                            i51 = 0;
                            i11 = 2;
                        }
                        s12 = s12;
                        s14 = 14;
                    } else {
                        i15 = i12;
                        s10 = s10;
                        eVar2 = eVar;
                        s14 = s11;
                    }
                    i12 = i15 + 1;
                    s11 = s14;
                    z10 = z16;
                    eVar = eVar2;
                    s10 = s10;
                    i51 = 0;
                    i11 = 2;
                }
                z11 = z10;
                if (i3 > 0) {
                    randomAccessFile.seek(j2 + 8);
                    bArr4[0] = (byte) (i3 & 255);
                    bArr4[1] = (byte) ((i3 >> 8) & 255);
                    bArr4[2] = (byte) ((i3 >> 16) & 255);
                    randomAccessFile.write(bArr4, 0, b10);
                }
                if (z11) {
                    b(randomAccessFile);
                } else {
                    b.c(randomAccessFile);
                }
            }
            z10 = false;
            Ne.b bVar7 = Ne.d.f3853a;
            bVar7.o("Fc#GUIWriter");
            bVar7.e("is568x:%b", Boolean.valueOf(z10));
            if (z10) {
                j = 1024;
            } else {
                j = 1536;
            }
            j2 = j;
            randomAccessFile.seek(j2 + 16);
            randomAccessFile.read(bArr4, 0, 4);
            long jE3 = b.e(0, bArr4);
            randomAccessFile.seek(j2 + 32);
            randomAccessFile.read(bArr4, 0, 4);
            int iF5 = b.f(0, bArr4);
            int iF6 = b.f(2, bArr4);
            i11 = 2;
            randomAccessFile.seek(j2 + 38);
            randomAccessFile.read(bArr4, 0, 1);
            short s19 = (short) (bArr4[0] & 255);
            if (z10) {
                randomAccessFile.seek(j2 + 39);
                randomAccessFile.read(bArr4, 0, 1);
                s10 = (short) (bArr4[0] & 255);
            } else {
                s10 = 0;
            }
            bVar7.o("Fc#GUIWriter");
            bVar7.e("addr_offset:%d  lcd_width:%d  lcd_height:%d  rotate=%d  platform=%d", Long.valueOf(jE3), Integer.valueOf(iF5), Integer.valueOf(iF6), Integer.valueOf(s10), Integer.valueOf(s19));
            j3 = j2 + jE3;
            randomAccessFile.seek(j3);
            eVar = new e();
            byte[] bArr7 = new byte[76];
            randomAccessFile.read(bArr7);
            eVar.f2749a = b.e(0, bArr7);
            eVar.f2750b = b.f(4, bArr7);
            eVar.c = b.f(6, bArr7);
            eVar.f2751d = b.e(8, bArr7);
            eVar.f2752e = b.f(12, bArr7);
            eVar.f2753f = b.f(14, bArr7);
            s11 = 14;
            eVar.f2754g = b.e(16, bArr7);
            eVar.f2755h = b.f(20, bArr7);
            eVar.f2756i = b.f(22, bArr7);
            eVar.j = b.f(24, bArr7);
            eVar.k = b.f(26, bArr7);
            eVar.f2757l = b.e(28, bArr7);
            s12 = s19;
            eVar.f2758m = b.f(32, bArr7);
            eVar.f2759n = (short) (bArr7[34] & 255);
            eVar.f2760o = (short) (bArr7[35] & 255);
            eVar.f2761p = new c[]{c.a(36, bArr7), c.a(46, bArr7), c.a(56, bArr7), c.a(66, bArr7)};
            bVar7.o("Fc#GUIWriter");
            bVar7.e(eVar.toString(), new Object[0]);
            bVar7.o("Fc#GUIWriter");
            bVar7.e(eVar.f2761p[0].toString(), new Object[0]);
            bVar7.o("Fc#GUIWriter");
            bVar7.e(eVar.f2761p[1].toString(), new Object[0]);
            bVar7.o("Fc#GUIWriter");
            bVar7.e(eVar.f2761p[i11].toString(), new Object[0]);
            bVar7.o("Fc#GUIWriter");
            bVar7.e(eVar.f2761p[b10].toString(), new Object[0]);
            i12 = 0;
            while (i12 < eVar.f2750b) {
                jC = D0.c.c(eVar.c, i12, eVar.f2749a, j2);
                randomAccessFile.seek(jC);
                dVar = new d();
                byte[] bArr8 = new byte[32];
                randomAccessFile.read(bArr8);
                dVar.f2736a = (short) (bArr8[i51] & 255);
                dVar.f2737b = (short) (bArr8[1] & 255);
                dVar.c = (short) (bArr8[i11] & 255);
                dVar.f2738d = (short) (bArr8[b10] & 255);
                int i510 = i51;
                dVar.f2739e = (short) b.f(4, bArr8);
                dVar.f2740f = (short) b.f(6, bArr8);
                dVar.f2741g = (short) b.f(8, bArr8);
                dVar.f2742h = (short) b.f(10, bArr8);
                dVar.f2743i = b.f(12, bArr8);
                dVar.j = (short) (bArr8[s11] & 255);
                dVar.k = (short) (bArr8[15] & 255);
                dVar.f2744l = (short) (bArr8[16] & 255);
                dVar.f2745m = (short) (bArr8[17] & 255);
                dVar.f2746n = (short) (bArr8[18] & 255);
                dVar.f2747o = (short) (bArr8[19] & 255);
                int[] iArr5 = new int[6];
                dVar.f2748p = iArr5;
                iArr5[i510] = b.f(20, bArr8);
                dVar.f2748p[1] = b.f(22, bArr8);
                dVar.f2748p[i11] = b.f(24, bArr8);
                dVar.f2748p[b10] = b.f(26, bArr8);
                dVar.f2748p[4] = b.f(28, bArr8);
                dVar.f2748p[b19] = b.f(30, bArr8);
                bVar = Ne.d.f3853a;
                bVar.o("Fc#GUIWriter");
                boolean z18 = z10;
                bVar.e(dVar.toString(), new Object[i510]);
                s13 = dVar.f2737b;
                if (s13 != 0) {
                    if (s13 == 6) {
                        z12 = true;
                        if (dVar.f2738d == 1) {
                            dialWriter$a = DialWriter$a.PREVIEW;
                            str = "preview";
                            bitmapCreateBitmap = bitmap2;
                        }
                    } else if (s13 == 9) {
                        if (dialDrawer$Position == DialDrawer$Position.TOP) {
                            c cVar7 = eVar.f2761p[1];
                            i14 = cVar7.c;
                            i13 = cVar7.f2733d;
                        } else if (dialDrawer$Position == DialDrawer$Position.BOTTOM) {
                            c cVar8 = eVar.f2761p[0];
                            i14 = cVar8.c;
                            i13 = cVar8.f2733d;
                        } else if (dialDrawer$Position == DialDrawer$Position.LEFT) {
                            c cVar9 = eVar.f2761p[i11];
                            i14 = cVar9.c;
                            i13 = cVar9.f2733d;
                        } else if (dialDrawer$Position == DialDrawer$Position.RIGHT) {
                            c cVar10 = eVar.f2761p[b10];
                            i14 = (short) cVar10.c;
                            i13 = (short) cVar10.f2733d;
                        } else {
                            i13 = 0;
                            i14 = 0;
                        }
                        dVar.f2739e = (short) i14;
                        dVar.f2740f = (short) i13;
                        c cVar11 = eVar.f2761p[0];
                        cVar11.c = i14;
                        cVar11.f2733d = i13;
                        bArr4[0] = (byte) i14;
                        bArr4[1] = (byte) (i14 >> 8);
                        bArr4[i11] = (byte) i13;
                        bArr4[b10] = (byte) (i13 >> 8);
                        randomAccessFile.seek(j3 + 38);
                        randomAccessFile.write(bArr4, 0, 4);
                        randomAccessFile.seek(jC + 4);
                        randomAccessFile.write(bArr4, 0, 4);
                    }
                    str = "";
                    bitmapCreateBitmap = null;
                    dialWriter$a = null;
                    z12 = false;
                } else if (dVar.f2745m == 0) {
                    dialWriter$a = DialWriter$a.BACKGROUND;
                    str = AppStateModule.APP_STATE_BACKGROUND;
                    bitmapCreateBitmap = bitmap;
                    z12 = true;
                } else {
                    str = "";
                    bitmapCreateBitmap = null;
                    dialWriter$a = null;
                    z12 = false;
                }
                if (bitmapCreateBitmap != null) {
                    short s110 = s12;
                    randomAccessFile.seek((((long) dVar.f2743i) * 12) + eVar.f2751d + 2 + j2);
                    randomAccessFile.read(bArr4, 0, 10);
                    s15 = (short) (bArr4[0] & 255);
                    s16 = (short) (bArr4[1] & 255);
                    int i511 = i11;
                    i15 = i12;
                    iF = b.f(i511, bArr4);
                    s12 = s110;
                    iF2 = b.f(4, bArr4);
                    jE = b.e(6, bArr4);
                    bVar.o("Fc#GUIWriter");
                    eVar2 = eVar;
                    boolean z19 = z12;
                    bVar.e("bitmap_bpp=%d bitmap_width=%d bitmap_height=%d bitmap_address=%d", Short.valueOf(s15), Integer.valueOf(iF), Integer.valueOf(iF2), Long.valueOf(jE));
                    width = bitmapCreateBitmap.getWidth();
                    height = bitmapCreateBitmap.getHeight();
                    bVar.o("Fc#GUIWriter");
                    bVar.e("modifyBitmap[%s] bitmap size[%d,%d]", str, Integer.valueOf(width), Integer.valueOf(height));
                    if (iF != width) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    config = bitmapCreateBitmap.getConfig();
                    String str3 = str;
                    config2 = Bitmap.Config.ARGB_8888;
                    if (config == config2) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z13) {
                        if (!z14) {
                        }
                        bitmapCreateBitmap2 = Bitmap.createBitmap(iF, iF2, config2);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                        float f110 = iF;
                        float f111 = width;
                        float f112 = iF2;
                        float f113 = height;
                        float fMax2 = Math.max(f110 / f111, f112 / f113);
                        canvas2.scale(fMax2, fMax2);
                        canvas2.translate(o.a(fMax2, f111, f110, 2.0f), o.a(fMax2, f113, f112, 2.0f));
                        Paint paint2 = new Paint();
                        paint2.setFilterBitmap(true);
                        canvas2.drawBitmap(bitmapCreateBitmap, new Matrix(), paint2);
                        f10 = s10 * 90.0f;
                        if (Math.abs(f10 % 360.0f) < 1.0E-4f) {
                            bitmapCreateBitmap = bitmapCreateBitmap2;
                        } else {
                            Matrix matrix2 = new Matrix();
                            matrix2.postRotate(f10);
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap2, 0, 0, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight(), matrix2, true);
                        }
                        iF = bitmapCreateBitmap.getWidth();
                        iF2 = bitmapCreateBitmap.getHeight();
                    } else {
                        if (!z14) {
                        }
                        bitmapCreateBitmap2 = Bitmap.createBitmap(iF, iF2, config2);
                        Canvas canvas3 = new Canvas(bitmapCreateBitmap2);
                        float f114 = iF;
                        float f115 = width;
                        float f116 = iF2;
                        float f117 = height;
                        float fMax3 = Math.max(f114 / f115, f116 / f117);
                        canvas3.scale(fMax3, fMax3);
                        canvas3.translate(o.a(fMax3, f115, f114, 2.0f), o.a(fMax3, f117, f116, 2.0f));
                        Paint paint3 = new Paint();
                        paint3.setFilterBitmap(true);
                        canvas3.drawBitmap(bitmapCreateBitmap, new Matrix(), paint3);
                        f10 = s10 * 90.0f;
                        if (Math.abs(f10 % 360.0f) < 1.0E-4f) {
                            bitmapCreateBitmap = bitmapCreateBitmap2;
                        } else {
                            Matrix matrix3 = new Matrix();
                            matrix3.postRotate(f10);
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap2, 0, 0, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight(), matrix3, true);
                        }
                        iF = bitmapCreateBitmap.getWidth();
                        iF2 = bitmapCreateBitmap.getHeight();
                    }
                    if (s15 == 8) {
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        if (bitmapCreateBitmap.isRecycled()) {
                            throw new IllegalArgumentException("Bitmap is not valid");
                        }
                        arrayList2.add(P0.f.f3982a);
                        arrayList.add(g.f3983d);
                        arrayList.add(g.f3984e);
                        arrayList.add(g.f3985f);
                        arrayList.add(g.f3986g);
                        arrayList.add(g.f3987h);
                        arrayList.add(g.f3988i);
                        arrayList2.clear();
                        height2 = bitmapCreateBitmap.getHeight() * bitmapCreateBitmap.getWidth();
                        if (height2 > 12544) {
                            dSqrt = Math.sqrt(((double) 12544) / ((double) height2));
                        } else {
                            dSqrt = -1.0d;
                        }
                        if (dSqrt <= 0.0d) {
                            bitmapCreateScaledBitmap = bitmapCreateBitmap;
                        } else {
                            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) Math.ceil(((double) bitmapCreateBitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmapCreateBitmap.getHeight()) * dSqrt), false);
                        }
                        int width3 = bitmapCreateScaledBitmap.getWidth();
                        int height5 = bitmapCreateScaledBitmap.getHeight();
                        int[] iArr6 = new int[width3 * height5];
                        bitmapCreateScaledBitmap.getPixels(iArr6, 0, width3, 0, 0, width3, height5);
                        bitmap4 = bitmapCreateScaledBitmap;
                        if (arrayList2.isEmpty()) {
                            dVarArr = null;
                        } else {
                            dVarArr = (P0.d[]) arrayList2.toArray(new P0.d[arrayList2.size()]);
                        }
                        P0.c cVar12 = new P0.c(iArr6, dVarArr);
                        if (bitmap4 != bitmapCreateBitmap) {
                            bitmap4.recycle();
                        }
                        sparseBooleanArray = new SparseBooleanArray();
                        fVar = new androidx.collection.f(0);
                        arrayList3 = cVar12.c;
                        size = arrayList3.size();
                        i36 = Integer.MIN_VALUE;
                        Bitmap bitmap6 = bitmapCreateBitmap;
                        eVar3 = null;
                        i37 = 0;
                        while (i37 < size) {
                            int i512 = size;
                            eVar7 = (P0.e) arrayList3.get(i37);
                            int i513 = i37;
                            i50 = eVar7.f3977e;
                            if (i50 > i36) {
                                eVar3 = eVar7;
                                i36 = i50;
                            }
                            i37 = i513 + 1;
                            size = i512;
                        }
                        size2 = arrayList.size();
                        i38 = 0;
                        while (i38 < size2) {
                            gVar = (g) arrayList.get(i38);
                            ArrayList arrayList8 = arrayList;
                            fArr = gVar.c;
                            int i514 = size2;
                            fArr2 = gVar.f3989a;
                            int i515 = i38;
                            f11 = 0.0f;
                            while (i47 < r12) {
                                if (f18 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                    f11 += f18;
                                }
                            }
                            if (f11 != CropImageView.DEFAULT_ASPECT_RATIO) {
                                length2 = fArr.length;
                                while (i49 < length2) {
                                    f13 = fArr[i49];
                                    if (f13 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                        fArr[i49] = f13 / f11;
                                    }
                                }
                            }
                            size4 = arrayList3.size();
                            float f118 = 0.0f;
                            i48 = 0;
                            eVar5 = null;
                            while (i48 < size4) {
                                int i516 = size4;
                                P0.e eVar10 = (P0.e) arrayList3.get(i48);
                                float[] fArrB3 = eVar10.b();
                                f12 = fArrB3[1];
                                ArrayList arrayList9 = arrayList3;
                                float[] fArr5 = gVar.f3990b;
                                if (f12 >= fArr2[0]) {
                                    eVar6 = eVar3;
                                } else {
                                    eVar6 = eVar3;
                                }
                                i48++;
                                size4 = i516;
                                arrayList3 = arrayList9;
                                eVar3 = eVar6;
                            }
                            P0.e eVar11 = eVar3;
                            ArrayList arrayList10 = arrayList3;
                            if (eVar5 != null) {
                                sparseBooleanArray.append(eVar5.f3976d, true);
                            }
                            fVar.put(gVar, eVar5);
                            i38 = i515 + 1;
                            arrayList = arrayList8;
                            size2 = i514;
                            arrayList3 = arrayList10;
                            eVar3 = eVar11;
                        }
                        arrayList4 = arrayList3;
                        sparseBooleanArray.clear();
                        size3 = Collections.unmodifiableList(arrayList4).size();
                        if (size3 < 16) {
                            size3 = 16;
                        }
                        iArr = new int[size3];
                        while (i39 < size3) {
                            List listUnmodifiableList2 = Collections.unmodifiableList(arrayList4);
                            h.f(listUnmodifiableList2, "paletteGenerator.swatches");
                            eVar4 = (P0.e) s.F0(i39, listUnmodifiableList2);
                            if (eVar4 != null) {
                                i46 = eVar4.f3976d;
                            } else {
                                i46 = 0;
                            }
                            iArr[i39] = i46;
                        }
                        height3 = bitmap6.getHeight() * bitmap6.getWidth();
                        iArr2 = new int[height3];
                        bitmap6.getPixels(iArr2, 0, bitmap6.getWidth(), 0, 0, bitmap6.getWidth(), bitmap6.getHeight());
                        bitmap3 = bitmap6;
                        bArr2 = new byte[height3];
                        i40 = 0;
                        while (i40 < height3) {
                            i42 = Integer.MAX_VALUE;
                            int i610 = height3;
                            i43 = 0;
                            i44 = 0;
                            while (i44 < size3) {
                                int i611 = iArr2[i40];
                                int i612 = iArr[i44];
                                int iRed3 = Color.red(i611);
                                int iGreen3 = Color.green(i611);
                                int iBlue3 = Color.blue(i611);
                                int iRed4 = iRed3 - Color.red(i612);
                                int iGreen4 = iGreen3 - Color.green(i612);
                                int iBlue4 = iBlue3 - Color.blue(i612);
                                int i613 = size3;
                                i45 = (iBlue4 * iBlue4) + (iGreen4 * iGreen4) + (iRed4 * iRed4);
                                if (i45 < i42) {
                                    i42 = i45;
                                    i43 = i44;
                                }
                                i44++;
                                size3 = i613;
                            }
                            bArr2[i40] = (byte) i43;
                            i40++;
                            height3 = i610;
                            size3 = size3;
                        }
                        aVar = new org.bouncycastle.jcajce.util.a(6, iArr, bArr2);
                        length = iArr.length;
                        bVar.o("Fc#GUIWriter");
                        bVar.e("color_number=%d", Integer.valueOf(length));
                        randomAccessFile.seek(D0.c.c(iF2 + 1, 4L, jE, j2));
                        bArr4[0] = (byte) (length & 255);
                        bArr4[1] = (byte) ((length >> 8) & 255);
                        bArr4[2] = 0;
                        bArr4[b10] = 0;
                        randomAccessFile.write(bArr4, 0, 4);
                        int i614 = length * 2;
                        bArr3 = new byte[i614];
                        i41 = 0;
                        while (i41 < length) {
                            int i615 = iArr[i41];
                            int i616 = length;
                            byte b26 = (byte) ((i615 >> 8) & 255);
                            int i617 = i41 * 2;
                            bArr3[i617] = (byte) (((b26 & 255) >> 5) | (((byte) ((i615 >> 16) & 255)) & Mmi.AU_MMI_AV_PAUSE));
                            bArr3[i617 + 1] = (byte) (((b26 << 3) & 224) | ((((byte) (i615 & 255)) & 255) >> 3));
                            i41++;
                            length = i616;
                            iArr = iArr;
                        }
                        int i618 = length;
                        randomAccessFile.write(bArr3, 0, i614);
                        Ne.b bVar8 = Ne.d.f3853a;
                        bVar8.o("Fc#GUIWriter");
                        bVar8.e("buff={%d,%d,%d,%d,%d}", Integer.valueOf(i618), Integer.valueOf(bArr4[0] & 255), Integer.valueOf(bArr4[1] & 255), Integer.valueOf(bArr4[2] & 255), Integer.valueOf(bArr4[b10] & 255));
                    } else {
                        bitmap3 = bitmapCreateBitmap;
                        s10 = s10;
                        aVar = null;
                    }
                    if (s15 != 12) {
                        bArr = new byte[2097152];
                    } else {
                        bArr = new byte[2097152];
                    }
                    if (bitmap3.getConfig() == Bitmap.Config.ARGB_8888) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (s15 == 1) {
                        while (i34 < iF2) {
                            while (i35 < iF) {
                                pixel = bitmap3.getPixel(i35, i34);
                                b16 = (byte) (pixel & 255);
                                b17 = (byte) ((pixel >> 8) & 255);
                                b18 = (byte) ((pixel >> 16) & 255);
                                if ((((byte) ((pixel >> 24) & 255)) & 255) <= 90) {
                                    b16 = 0;
                                    b17 = 0;
                                    b18 = 0;
                                }
                                int i619 = i35 * 2;
                                bArr[i619] = (byte) ((b18 & Mmi.AU_MMI_AV_PAUSE) | ((b17 & 255) >> 5));
                                bArr[i619 + 1] = (byte) (((b16 & 255) >> 3) | ((b17 << 3) & 224));
                            }
                            randomAccessFile.seek(D0.c.c(i34, 4L, jE, j2));
                            randomAccessFile.read(bArr4, 0, 4);
                            randomAccessFile.seek(b.e(0, bArr4) + j2);
                            randomAccessFile.write(bArr, 0, iF * 2);
                        }
                    } else if (s15 == 8) {
                        while (i32 < iF2) {
                            while (i33 < iF) {
                                bArr[i33] = ((byte[]) aVar.f36565b)[(i32 * iF) + i33];
                            }
                            randomAccessFile.seek(D0.c.c(i32, 4L, jE, j2));
                            randomAccessFile.read(bArr4, 0, 4);
                            randomAccessFile.seek(b.e(0, bArr4) + j2);
                            randomAccessFile.write(bArr, 0, iF);
                        }
                    } else if (s15 == 12) {
                        i30 = 0;
                        while (i29 < iF2) {
                            while (i31 < iF) {
                                int pixel5 = bitmap3.getPixel(i31, i29);
                                byte b27 = (byte) (pixel5 & 255);
                                byte b28 = (byte) ((pixel5 >> 8) & 255);
                                byte b29 = (byte) ((pixel5 >> 16) & 255);
                                byte b210 = (byte) ((pixel5 >> 24) & 255);
                                if (!z15) {
                                }
                                int i78 = i30 + 1;
                                bArr[i30] = (byte) (((b27 & 255) >> 3) | ((b28 << 3) & 224));
                                i30 += 2;
                                bArr[i78] = (byte) ((b29 & Mmi.AU_MMI_AV_PAUSE) | ((b28 & 255) >> 5));
                            }
                        }
                        randomAccessFile.seek(j2 + jE);
                        randomAccessFile.write(bArr, 0, i30);
                    } else {
                        if (s15 == 13) {
                            i27 = 0;
                            while (i26 < iF2) {
                                while (i28 < iF) {
                                    int pixel6 = bitmap3.getPixel(i28, i26);
                                    byte b211 = (byte) ((pixel6 >> 8) & 255);
                                    bArr[i27] = (byte) (((((byte) (pixel6 & 255)) & 255) >> 3) | ((b211 << 3) & 224));
                                    int i79 = i27 + 2;
                                    bArr[i27 + 1] = (byte) (((b211 & 255) >> 5) | (((byte) ((pixel6 >> 16) & 255)) & Mmi.AU_MMI_AV_PAUSE));
                                    i27 += 3;
                                    bArr[i79] = (byte) ((pixel6 >> 24) & 255);
                                }
                            }
                            randomAccessFile.seek(j2 + jE);
                            randomAccessFile.write(bArr, 0, i27);
                        } else if (s15 != 14) {
                            s14 = 14;
                            if (s15 != 14) {
                            }
                        } else {
                            b11 = b19;
                            if (s16 == b11) {
                                int i710 = ((iF + 1) / 2) * 4 * iF2;
                                i18 = i710 + 70;
                                i19 = i18 % 4;
                                if (i19 != 0) {
                                    i18 += 4 - i19;
                                }
                                bArr[0] = 66;
                                bArr[1] = 77;
                                bArr[2] = (byte) (i18 & 255);
                                bArr[b10] = (byte) ((i18 >> 8) & 255);
                                bArr[4] = (byte) ((i18 >> 16) & 255);
                                bArr[5] = (byte) ((i18 >> 24) & 255);
                                bArr[6] = 0;
                                bArr[7] = 0;
                                bArr[8] = 0;
                                bArr[9] = 0;
                                bArr[10] = 70;
                                bArr[11] = 0;
                                bArr[12] = 0;
                                bArr[13] = 0;
                                bArr[14] = Mmi.AU_MMI_AV_EQ_MODE_UP;
                                bArr[15] = 0;
                                bArr[16] = 0;
                                bArr[17] = 0;
                                bArr[18] = (byte) (iF & 255);
                                bArr[19] = (byte) ((iF >> 8) & 255);
                                bArr[20] = (byte) ((iF >> 16) & 255);
                                bArr[21] = (byte) ((iF >> 24) & 255);
                                bArr[22] = (byte) (iF2 & 255);
                                bArr[23] = (byte) ((iF2 >> 8) & 255);
                                bArr[24] = (byte) ((iF2 >> 16) & 255);
                                bArr[25] = (byte) ((iF2 >> 24) & 255);
                                bArr[26] = 1;
                                bArr[27] = 0;
                                bArr[28] = 16;
                                bArr[29] = 0;
                                bArr[30] = b10;
                                bArr[31] = 0;
                                bArr[32] = 0;
                                bArr[33] = 0;
                                bArr[34] = (byte) (i710 & 255);
                                bArr[35] = (byte) ((i710 >> 8) & 255);
                                bArr[36] = (byte) ((i710 >> 16) & 255);
                                bArr[37] = (byte) ((i710 >> 24) & 255);
                                bArr[38] = 0;
                                bArr[39] = 0;
                                bArr[40] = 0;
                                bArr[41] = 0;
                                bArr[42] = 0;
                                bArr[43] = 0;
                                bArr[44] = 0;
                                bArr[45] = 0;
                                bArr[46] = 0;
                                bArr[47] = 0;
                                bArr[48] = 0;
                                bArr[49] = 0;
                                bArr[50] = 0;
                                bArr[51] = 0;
                                bArr[52] = 0;
                                bArr[53] = 0;
                                bArr[54] = 0;
                                bArr[55] = -8;
                                bArr[56] = 0;
                                bArr[57] = 0;
                                bArr[58] = -32;
                                bArr[59] = 7;
                                bArr[60] = 0;
                                bArr[61] = 0;
                                bArr[62] = 31;
                                bArr[63] = 0;
                                bArr[c] = 0;
                                bArr[65] = 0;
                                bArr[66] = 0;
                                bArr[67] = 0;
                                bArr[68] = 0;
                                bArr[69] = 0;
                                i21 = 70;
                                while (i20 >= 0) {
                                    while (i25 < iF) {
                                        int pixel7 = bitmap3.getPixel(i25, i20);
                                        b12 = (byte) (pixel7 & 255);
                                        b13 = (byte) ((pixel7 >> 8) & 255);
                                        b14 = (byte) ((pixel7 >> 16) & 255);
                                        b15 = (byte) ((pixel7 >> 24) & 255);
                                        if (z15) {
                                            int i711 = b15 & 255;
                                            b12 = (byte) (((b12 & 255) * i711) / 255);
                                            b13 = (byte) (((b13 & 255) * i711) / 255);
                                            b14 = (byte) (((b14 & 255) * i711) / 255);
                                        }
                                        int i712 = i21 + 1;
                                        bArr[i21] = (byte) (((b13 << 3) & 224) | ((b12 & 255) >> 3));
                                        i21 += 2;
                                        bArr[i712] = (byte) ((b14 & Mmi.AU_MMI_AV_PAUSE) | ((b13 & 255) >> 5));
                                    }
                                    if (iF % 2 != 0) {
                                        int i713 = i21 + 1;
                                        bArr[i21] = 0;
                                        i21 += 2;
                                        bArr[i713] = 0;
                                    }
                                }
                                b19 = 5;
                                i22 = i21 % 4;
                                if (i22 != 0) {
                                    i23 = 4 - i22;
                                    i24 = 0;
                                    while (i24 < i23) {
                                        bArr[i21] = 0;
                                        i24++;
                                        i21++;
                                    }
                                }
                                randomAccessFile.seek(j2 + jE);
                                randomAccessFile.write(bArr, 0, i21);
                                s14 = 14;
                            } else {
                                b19 = b11;
                                s14 = 14;
                                if (s15 != 14) {
                                }
                            }
                        }
                        i12 = i15 + 1;
                        s11 = s14;
                        z10 = z18;
                        eVar = eVar2;
                        s10 = s10;
                        i51 = 0;
                        i11 = 2;
                    }
                    s12 = s12;
                    s14 = 14;
                } else {
                    i15 = i12;
                    s10 = s10;
                    eVar2 = eVar;
                    s14 = s11;
                }
                i12 = i15 + 1;
                s11 = s14;
                z10 = z18;
                eVar = eVar2;
                s10 = s10;
                i51 = 0;
                i11 = 2;
            }
            z11 = z10;
            if (i3 > 0) {
                randomAccessFile.seek(j2 + 8);
                bArr4[0] = (byte) (i3 & 255);
                bArr4[1] = (byte) ((i3 >> 8) & 255);
                bArr4[2] = (byte) ((i3 >> 16) & 255);
                randomAccessFile.write(bArr4, 0, b10);
            }
            if (z11) {
                b(randomAccessFile);
            } else {
                b.c(randomAccessFile);
            }
        }
        c = '@';
        b10 = 3;
        z10 = false;
        Ne.b bVar9 = Ne.d.f3853a;
        bVar9.o("Fc#GUIWriter");
        bVar9.e("is568x:%b", Boolean.valueOf(z10));
        if (z10) {
            j = 1024;
        } else {
            j = 1536;
        }
        j2 = j;
        randomAccessFile.seek(j2 + 16);
        randomAccessFile.read(bArr4, 0, 4);
        long jE4 = b.e(0, bArr4);
        randomAccessFile.seek(j2 + 32);
        randomAccessFile.read(bArr4, 0, 4);
        int iF7 = b.f(0, bArr4);
        int iF8 = b.f(2, bArr4);
        i11 = 2;
        randomAccessFile.seek(j2 + 38);
        randomAccessFile.read(bArr4, 0, 1);
        short s111 = (short) (bArr4[0] & 255);
        if (z10) {
            randomAccessFile.seek(j2 + 39);
            randomAccessFile.read(bArr4, 0, 1);
            s10 = (short) (bArr4[0] & 255);
        } else {
            s10 = 0;
        }
        bVar9.o("Fc#GUIWriter");
        bVar9.e("addr_offset:%d  lcd_width:%d  lcd_height:%d  rotate=%d  platform=%d", Long.valueOf(jE4), Integer.valueOf(iF7), Integer.valueOf(iF8), Integer.valueOf(s10), Integer.valueOf(s111));
        j3 = j2 + jE4;
        randomAccessFile.seek(j3);
        eVar = new e();
        byte[] bArr9 = new byte[76];
        randomAccessFile.read(bArr9);
        eVar.f2749a = b.e(0, bArr9);
        eVar.f2750b = b.f(4, bArr9);
        eVar.c = b.f(6, bArr9);
        eVar.f2751d = b.e(8, bArr9);
        eVar.f2752e = b.f(12, bArr9);
        eVar.f2753f = b.f(14, bArr9);
        s11 = 14;
        eVar.f2754g = b.e(16, bArr9);
        eVar.f2755h = b.f(20, bArr9);
        eVar.f2756i = b.f(22, bArr9);
        eVar.j = b.f(24, bArr9);
        eVar.k = b.f(26, bArr9);
        eVar.f2757l = b.e(28, bArr9);
        s12 = s111;
        eVar.f2758m = b.f(32, bArr9);
        eVar.f2759n = (short) (bArr9[34] & 255);
        eVar.f2760o = (short) (bArr9[35] & 255);
        eVar.f2761p = new c[]{c.a(36, bArr9), c.a(46, bArr9), c.a(56, bArr9), c.a(66, bArr9)};
        bVar9.o("Fc#GUIWriter");
        bVar9.e(eVar.toString(), new Object[0]);
        bVar9.o("Fc#GUIWriter");
        bVar9.e(eVar.f2761p[0].toString(), new Object[0]);
        bVar9.o("Fc#GUIWriter");
        bVar9.e(eVar.f2761p[1].toString(), new Object[0]);
        bVar9.o("Fc#GUIWriter");
        bVar9.e(eVar.f2761p[i11].toString(), new Object[0]);
        bVar9.o("Fc#GUIWriter");
        bVar9.e(eVar.f2761p[b10].toString(), new Object[0]);
        i12 = 0;
        while (i12 < eVar.f2750b) {
            jC = D0.c.c(eVar.c, i12, eVar.f2749a, j2);
            randomAccessFile.seek(jC);
            dVar = new d();
            byte[] bArr10 = new byte[32];
            randomAccessFile.read(bArr10);
            dVar.f2736a = (short) (bArr10[i51] & 255);
            dVar.f2737b = (short) (bArr10[1] & 255);
            dVar.c = (short) (bArr10[i11] & 255);
            dVar.f2738d = (short) (bArr10[b10] & 255);
            int i517 = i51;
            dVar.f2739e = (short) b.f(4, bArr10);
            dVar.f2740f = (short) b.f(6, bArr10);
            dVar.f2741g = (short) b.f(8, bArr10);
            dVar.f2742h = (short) b.f(10, bArr10);
            dVar.f2743i = b.f(12, bArr10);
            dVar.j = (short) (bArr10[s11] & 255);
            dVar.k = (short) (bArr10[15] & 255);
            dVar.f2744l = (short) (bArr10[16] & 255);
            dVar.f2745m = (short) (bArr10[17] & 255);
            dVar.f2746n = (short) (bArr10[18] & 255);
            dVar.f2747o = (short) (bArr10[19] & 255);
            int[] iArr7 = new int[6];
            dVar.f2748p = iArr7;
            iArr7[i517] = b.f(20, bArr10);
            dVar.f2748p[1] = b.f(22, bArr10);
            dVar.f2748p[i11] = b.f(24, bArr10);
            dVar.f2748p[b10] = b.f(26, bArr10);
            dVar.f2748p[4] = b.f(28, bArr10);
            dVar.f2748p[b19] = b.f(30, bArr10);
            bVar = Ne.d.f3853a;
            bVar.o("Fc#GUIWriter");
            boolean z110 = z10;
            bVar.e(dVar.toString(), new Object[i517]);
            s13 = dVar.f2737b;
            if (s13 != 0) {
                if (s13 == 6) {
                    z12 = true;
                    if (dVar.f2738d == 1) {
                        dialWriter$a = DialWriter$a.PREVIEW;
                        str = "preview";
                        bitmapCreateBitmap = bitmap2;
                    }
                } else if (s13 == 9) {
                    if (dialDrawer$Position == DialDrawer$Position.TOP) {
                        c cVar13 = eVar.f2761p[1];
                        i14 = cVar13.c;
                        i13 = cVar13.f2733d;
                    } else if (dialDrawer$Position == DialDrawer$Position.BOTTOM) {
                        c cVar14 = eVar.f2761p[0];
                        i14 = cVar14.c;
                        i13 = cVar14.f2733d;
                    } else if (dialDrawer$Position == DialDrawer$Position.LEFT) {
                        c cVar15 = eVar.f2761p[i11];
                        i14 = cVar15.c;
                        i13 = cVar15.f2733d;
                    } else if (dialDrawer$Position == DialDrawer$Position.RIGHT) {
                        c cVar16 = eVar.f2761p[b10];
                        i14 = (short) cVar16.c;
                        i13 = (short) cVar16.f2733d;
                    } else {
                        i13 = 0;
                        i14 = 0;
                    }
                    dVar.f2739e = (short) i14;
                    dVar.f2740f = (short) i13;
                    c cVar17 = eVar.f2761p[0];
                    cVar17.c = i14;
                    cVar17.f2733d = i13;
                    bArr4[0] = (byte) i14;
                    bArr4[1] = (byte) (i14 >> 8);
                    bArr4[i11] = (byte) i13;
                    bArr4[b10] = (byte) (i13 >> 8);
                    randomAccessFile.seek(j3 + 38);
                    randomAccessFile.write(bArr4, 0, 4);
                    randomAccessFile.seek(jC + 4);
                    randomAccessFile.write(bArr4, 0, 4);
                }
                str = "";
                bitmapCreateBitmap = null;
                dialWriter$a = null;
                z12 = false;
            } else if (dVar.f2745m == 0) {
                dialWriter$a = DialWriter$a.BACKGROUND;
                str = AppStateModule.APP_STATE_BACKGROUND;
                bitmapCreateBitmap = bitmap;
                z12 = true;
            } else {
                str = "";
                bitmapCreateBitmap = null;
                dialWriter$a = null;
                z12 = false;
            }
            if (bitmapCreateBitmap != null) {
                short s112 = s12;
                randomAccessFile.seek((((long) dVar.f2743i) * 12) + eVar.f2751d + 2 + j2);
                randomAccessFile.read(bArr4, 0, 10);
                s15 = (short) (bArr4[0] & 255);
                s16 = (short) (bArr4[1] & 255);
                int i518 = i11;
                i15 = i12;
                iF = b.f(i518, bArr4);
                s12 = s112;
                iF2 = b.f(4, bArr4);
                jE = b.e(6, bArr4);
                bVar.o("Fc#GUIWriter");
                eVar2 = eVar;
                boolean z111 = z12;
                bVar.e("bitmap_bpp=%d bitmap_width=%d bitmap_height=%d bitmap_address=%d", Short.valueOf(s15), Integer.valueOf(iF), Integer.valueOf(iF2), Long.valueOf(jE));
                width = bitmapCreateBitmap.getWidth();
                height = bitmapCreateBitmap.getHeight();
                bVar.o("Fc#GUIWriter");
                bVar.e("modifyBitmap[%s] bitmap size[%d,%d]", str, Integer.valueOf(width), Integer.valueOf(height));
                if (iF != width) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                config = bitmapCreateBitmap.getConfig();
                String str4 = str;
                config2 = Bitmap.Config.ARGB_8888;
                if (config == config2) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z13) {
                    if (!z14) {
                    }
                    bitmapCreateBitmap2 = Bitmap.createBitmap(iF, iF2, config2);
                    Canvas canvas4 = new Canvas(bitmapCreateBitmap2);
                    float f119 = iF;
                    float f1110 = width;
                    float f1111 = iF2;
                    float f1112 = height;
                    float fMax4 = Math.max(f119 / f1110, f1111 / f1112);
                    canvas4.scale(fMax4, fMax4);
                    canvas4.translate(o.a(fMax4, f1110, f119, 2.0f), o.a(fMax4, f1112, f1111, 2.0f));
                    Paint paint4 = new Paint();
                    paint4.setFilterBitmap(true);
                    canvas4.drawBitmap(bitmapCreateBitmap, new Matrix(), paint4);
                    f10 = s10 * 90.0f;
                    if (Math.abs(f10 % 360.0f) < 1.0E-4f) {
                        bitmapCreateBitmap = bitmapCreateBitmap2;
                    } else {
                        Matrix matrix4 = new Matrix();
                        matrix4.postRotate(f10);
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap2, 0, 0, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight(), matrix4, true);
                    }
                    iF = bitmapCreateBitmap.getWidth();
                    iF2 = bitmapCreateBitmap.getHeight();
                } else {
                    if (!z14) {
                    }
                    bitmapCreateBitmap2 = Bitmap.createBitmap(iF, iF2, config2);
                    Canvas canvas5 = new Canvas(bitmapCreateBitmap2);
                    float f1113 = iF;
                    float f1114 = width;
                    float f1115 = iF2;
                    float f1116 = height;
                    float fMax5 = Math.max(f1113 / f1114, f1115 / f1116);
                    canvas5.scale(fMax5, fMax5);
                    canvas5.translate(o.a(fMax5, f1114, f1113, 2.0f), o.a(fMax5, f1116, f1115, 2.0f));
                    Paint paint5 = new Paint();
                    paint5.setFilterBitmap(true);
                    canvas5.drawBitmap(bitmapCreateBitmap, new Matrix(), paint5);
                    f10 = s10 * 90.0f;
                    if (Math.abs(f10 % 360.0f) < 1.0E-4f) {
                        bitmapCreateBitmap = bitmapCreateBitmap2;
                    } else {
                        Matrix matrix5 = new Matrix();
                        matrix5.postRotate(f10);
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap2, 0, 0, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight(), matrix5, true);
                    }
                    iF = bitmapCreateBitmap.getWidth();
                    iF2 = bitmapCreateBitmap.getHeight();
                }
                if (s15 == 8) {
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    if (bitmapCreateBitmap.isRecycled()) {
                        throw new IllegalArgumentException("Bitmap is not valid");
                    }
                    arrayList2.add(P0.f.f3982a);
                    arrayList.add(g.f3983d);
                    arrayList.add(g.f3984e);
                    arrayList.add(g.f3985f);
                    arrayList.add(g.f3986g);
                    arrayList.add(g.f3987h);
                    arrayList.add(g.f3988i);
                    arrayList2.clear();
                    height2 = bitmapCreateBitmap.getHeight() * bitmapCreateBitmap.getWidth();
                    if (height2 > 12544) {
                        dSqrt = Math.sqrt(((double) 12544) / ((double) height2));
                    } else {
                        dSqrt = -1.0d;
                    }
                    if (dSqrt <= 0.0d) {
                        bitmapCreateScaledBitmap = bitmapCreateBitmap;
                    } else {
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) Math.ceil(((double) bitmapCreateBitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmapCreateBitmap.getHeight()) * dSqrt), false);
                    }
                    int width4 = bitmapCreateScaledBitmap.getWidth();
                    int height6 = bitmapCreateScaledBitmap.getHeight();
                    int[] iArr8 = new int[width4 * height6];
                    bitmapCreateScaledBitmap.getPixels(iArr8, 0, width4, 0, 0, width4, height6);
                    bitmap4 = bitmapCreateScaledBitmap;
                    if (arrayList2.isEmpty()) {
                        dVarArr = null;
                    } else {
                        dVarArr = (P0.d[]) arrayList2.toArray(new P0.d[arrayList2.size()]);
                    }
                    P0.c cVar18 = new P0.c(iArr8, dVarArr);
                    if (bitmap4 != bitmapCreateBitmap) {
                        bitmap4.recycle();
                    }
                    sparseBooleanArray = new SparseBooleanArray();
                    fVar = new androidx.collection.f(0);
                    arrayList3 = cVar18.c;
                    size = arrayList3.size();
                    i36 = Integer.MIN_VALUE;
                    Bitmap bitmap7 = bitmapCreateBitmap;
                    eVar3 = null;
                    i37 = 0;
                    while (i37 < size) {
                        int i519 = size;
                        eVar7 = (P0.e) arrayList3.get(i37);
                        int i5110 = i37;
                        i50 = eVar7.f3977e;
                        if (i50 > i36) {
                            eVar3 = eVar7;
                            i36 = i50;
                        }
                        i37 = i5110 + 1;
                        size = i519;
                    }
                    size2 = arrayList.size();
                    i38 = 0;
                    while (i38 < size2) {
                        gVar = (g) arrayList.get(i38);
                        ArrayList arrayList11 = arrayList;
                        fArr = gVar.c;
                        int i5111 = size2;
                        fArr2 = gVar.f3989a;
                        int i5112 = i38;
                        f11 = 0.0f;
                        while (i47 < r12) {
                            if (f18 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                f11 += f18;
                            }
                        }
                        if (f11 != CropImageView.DEFAULT_ASPECT_RATIO) {
                            length2 = fArr.length;
                            while (i49 < length2) {
                                f13 = fArr[i49];
                                if (f13 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                    fArr[i49] = f13 / f11;
                                }
                            }
                        }
                        size4 = arrayList3.size();
                        float f1117 = 0.0f;
                        i48 = 0;
                        eVar5 = null;
                        while (i48 < size4) {
                            int i5113 = size4;
                            P0.e eVar12 = (P0.e) arrayList3.get(i48);
                            float[] fArrB4 = eVar12.b();
                            f12 = fArrB4[1];
                            ArrayList arrayList12 = arrayList3;
                            float[] fArr6 = gVar.f3990b;
                            if (f12 >= fArr2[0]) {
                                eVar6 = eVar3;
                            } else {
                                eVar6 = eVar3;
                            }
                            i48++;
                            size4 = i5113;
                            arrayList3 = arrayList12;
                            eVar3 = eVar6;
                        }
                        P0.e eVar13 = eVar3;
                        ArrayList arrayList13 = arrayList3;
                        if (eVar5 != null) {
                            sparseBooleanArray.append(eVar5.f3976d, true);
                        }
                        fVar.put(gVar, eVar5);
                        i38 = i5112 + 1;
                        arrayList = arrayList11;
                        size2 = i5111;
                        arrayList3 = arrayList13;
                        eVar3 = eVar13;
                    }
                    arrayList4 = arrayList3;
                    sparseBooleanArray.clear();
                    size3 = Collections.unmodifiableList(arrayList4).size();
                    if (size3 < 16) {
                        size3 = 16;
                    }
                    iArr = new int[size3];
                    while (i39 < size3) {
                        List listUnmodifiableList3 = Collections.unmodifiableList(arrayList4);
                        h.f(listUnmodifiableList3, "paletteGenerator.swatches");
                        eVar4 = (P0.e) s.F0(i39, listUnmodifiableList3);
                        if (eVar4 != null) {
                            i46 = eVar4.f3976d;
                        } else {
                            i46 = 0;
                        }
                        iArr[i39] = i46;
                    }
                    height3 = bitmap7.getHeight() * bitmap7.getWidth();
                    iArr2 = new int[height3];
                    bitmap7.getPixels(iArr2, 0, bitmap7.getWidth(), 0, 0, bitmap7.getWidth(), bitmap7.getHeight());
                    bitmap3 = bitmap7;
                    bArr2 = new byte[height3];
                    i40 = 0;
                    while (i40 < height3) {
                        i42 = Integer.MAX_VALUE;
                        int i6110 = height3;
                        i43 = 0;
                        i44 = 0;
                        while (i44 < size3) {
                            int i6111 = iArr2[i40];
                            int i6112 = iArr[i44];
                            int iRed5 = Color.red(i6111);
                            int iGreen5 = Color.green(i6111);
                            int iBlue5 = Color.blue(i6111);
                            int iRed6 = iRed5 - Color.red(i6112);
                            int iGreen6 = iGreen5 - Color.green(i6112);
                            int iBlue6 = iBlue5 - Color.blue(i6112);
                            int i6113 = size3;
                            i45 = (iBlue6 * iBlue6) + (iGreen6 * iGreen6) + (iRed6 * iRed6);
                            if (i45 < i42) {
                                i42 = i45;
                                i43 = i44;
                            }
                            i44++;
                            size3 = i6113;
                        }
                        bArr2[i40] = (byte) i43;
                        i40++;
                        height3 = i6110;
                        size3 = size3;
                    }
                    aVar = new org.bouncycastle.jcajce.util.a(6, iArr, bArr2);
                    length = iArr.length;
                    bVar.o("Fc#GUIWriter");
                    bVar.e("color_number=%d", Integer.valueOf(length));
                    randomAccessFile.seek(D0.c.c(iF2 + 1, 4L, jE, j2));
                    bArr4[0] = (byte) (length & 255);
                    bArr4[1] = (byte) ((length >> 8) & 255);
                    bArr4[2] = 0;
                    bArr4[b10] = 0;
                    randomAccessFile.write(bArr4, 0, 4);
                    int i6114 = length * 2;
                    bArr3 = new byte[i6114];
                    i41 = 0;
                    while (i41 < length) {
                        int i6115 = iArr[i41];
                        int i6116 = length;
                        byte b212 = (byte) ((i6115 >> 8) & 255);
                        int i6117 = i41 * 2;
                        bArr3[i6117] = (byte) (((b212 & 255) >> 5) | (((byte) ((i6115 >> 16) & 255)) & Mmi.AU_MMI_AV_PAUSE));
                        bArr3[i6117 + 1] = (byte) (((b212 << 3) & 224) | ((((byte) (i6115 & 255)) & 255) >> 3));
                        i41++;
                        length = i6116;
                        iArr = iArr;
                    }
                    int i6118 = length;
                    randomAccessFile.write(bArr3, 0, i6114);
                    Ne.b bVar10 = Ne.d.f3853a;
                    bVar10.o("Fc#GUIWriter");
                    bVar10.e("buff={%d,%d,%d,%d,%d}", Integer.valueOf(i6118), Integer.valueOf(bArr4[0] & 255), Integer.valueOf(bArr4[1] & 255), Integer.valueOf(bArr4[2] & 255), Integer.valueOf(bArr4[b10] & 255));
                } else {
                    bitmap3 = bitmapCreateBitmap;
                    s10 = s10;
                    aVar = null;
                }
                if (s15 != 12) {
                    bArr = new byte[2097152];
                } else {
                    bArr = new byte[2097152];
                }
                if (bitmap3.getConfig() == Bitmap.Config.ARGB_8888) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (s15 == 1) {
                    while (i34 < iF2) {
                        while (i35 < iF) {
                            pixel = bitmap3.getPixel(i35, i34);
                            b16 = (byte) (pixel & 255);
                            b17 = (byte) ((pixel >> 8) & 255);
                            b18 = (byte) ((pixel >> 16) & 255);
                            if ((((byte) ((pixel >> 24) & 255)) & 255) <= 90) {
                                b16 = 0;
                                b17 = 0;
                                b18 = 0;
                            }
                            int i6119 = i35 * 2;
                            bArr[i6119] = (byte) ((b18 & Mmi.AU_MMI_AV_PAUSE) | ((b17 & 255) >> 5));
                            bArr[i6119 + 1] = (byte) (((b16 & 255) >> 3) | ((b17 << 3) & 224));
                        }
                        randomAccessFile.seek(D0.c.c(i34, 4L, jE, j2));
                        randomAccessFile.read(bArr4, 0, 4);
                        randomAccessFile.seek(b.e(0, bArr4) + j2);
                        randomAccessFile.write(bArr, 0, iF * 2);
                    }
                } else if (s15 == 8) {
                    while (i32 < iF2) {
                        while (i33 < iF) {
                            bArr[i33] = ((byte[]) aVar.f36565b)[(i32 * iF) + i33];
                        }
                        randomAccessFile.seek(D0.c.c(i32, 4L, jE, j2));
                        randomAccessFile.read(bArr4, 0, 4);
                        randomAccessFile.seek(b.e(0, bArr4) + j2);
                        randomAccessFile.write(bArr, 0, iF);
                    }
                } else if (s15 == 12) {
                    i30 = 0;
                    while (i29 < iF2) {
                        while (i31 < iF) {
                            int pixel8 = bitmap3.getPixel(i31, i29);
                            byte b213 = (byte) (pixel8 & 255);
                            byte b214 = (byte) ((pixel8 >> 8) & 255);
                            byte b215 = (byte) ((pixel8 >> 16) & 255);
                            byte b216 = (byte) ((pixel8 >> 24) & 255);
                            if (!z15) {
                            }
                            int i714 = i30 + 1;
                            bArr[i30] = (byte) (((b213 & 255) >> 3) | ((b214 << 3) & 224));
                            i30 += 2;
                            bArr[i714] = (byte) ((b215 & Mmi.AU_MMI_AV_PAUSE) | ((b214 & 255) >> 5));
                        }
                    }
                    randomAccessFile.seek(j2 + jE);
                    randomAccessFile.write(bArr, 0, i30);
                } else {
                    if (s15 == 13) {
                        i27 = 0;
                        while (i26 < iF2) {
                            while (i28 < iF) {
                                int pixel9 = bitmap3.getPixel(i28, i26);
                                byte b217 = (byte) ((pixel9 >> 8) & 255);
                                bArr[i27] = (byte) (((((byte) (pixel9 & 255)) & 255) >> 3) | ((b217 << 3) & 224));
                                int i715 = i27 + 2;
                                bArr[i27 + 1] = (byte) (((b217 & 255) >> 5) | (((byte) ((pixel9 >> 16) & 255)) & Mmi.AU_MMI_AV_PAUSE));
                                i27 += 3;
                                bArr[i715] = (byte) ((pixel9 >> 24) & 255);
                            }
                        }
                        randomAccessFile.seek(j2 + jE);
                        randomAccessFile.write(bArr, 0, i27);
                    } else if (s15 != 14) {
                        s14 = 14;
                        if (s15 != 14) {
                        }
                    } else {
                        b11 = b19;
                        if (s16 == b11) {
                            int i716 = ((iF + 1) / 2) * 4 * iF2;
                            i18 = i716 + 70;
                            i19 = i18 % 4;
                            if (i19 != 0) {
                                i18 += 4 - i19;
                            }
                            bArr[0] = 66;
                            bArr[1] = 77;
                            bArr[2] = (byte) (i18 & 255);
                            bArr[b10] = (byte) ((i18 >> 8) & 255);
                            bArr[4] = (byte) ((i18 >> 16) & 255);
                            bArr[5] = (byte) ((i18 >> 24) & 255);
                            bArr[6] = 0;
                            bArr[7] = 0;
                            bArr[8] = 0;
                            bArr[9] = 0;
                            bArr[10] = 70;
                            bArr[11] = 0;
                            bArr[12] = 0;
                            bArr[13] = 0;
                            bArr[14] = Mmi.AU_MMI_AV_EQ_MODE_UP;
                            bArr[15] = 0;
                            bArr[16] = 0;
                            bArr[17] = 0;
                            bArr[18] = (byte) (iF & 255);
                            bArr[19] = (byte) ((iF >> 8) & 255);
                            bArr[20] = (byte) ((iF >> 16) & 255);
                            bArr[21] = (byte) ((iF >> 24) & 255);
                            bArr[22] = (byte) (iF2 & 255);
                            bArr[23] = (byte) ((iF2 >> 8) & 255);
                            bArr[24] = (byte) ((iF2 >> 16) & 255);
                            bArr[25] = (byte) ((iF2 >> 24) & 255);
                            bArr[26] = 1;
                            bArr[27] = 0;
                            bArr[28] = 16;
                            bArr[29] = 0;
                            bArr[30] = b10;
                            bArr[31] = 0;
                            bArr[32] = 0;
                            bArr[33] = 0;
                            bArr[34] = (byte) (i716 & 255);
                            bArr[35] = (byte) ((i716 >> 8) & 255);
                            bArr[36] = (byte) ((i716 >> 16) & 255);
                            bArr[37] = (byte) ((i716 >> 24) & 255);
                            bArr[38] = 0;
                            bArr[39] = 0;
                            bArr[40] = 0;
                            bArr[41] = 0;
                            bArr[42] = 0;
                            bArr[43] = 0;
                            bArr[44] = 0;
                            bArr[45] = 0;
                            bArr[46] = 0;
                            bArr[47] = 0;
                            bArr[48] = 0;
                            bArr[49] = 0;
                            bArr[50] = 0;
                            bArr[51] = 0;
                            bArr[52] = 0;
                            bArr[53] = 0;
                            bArr[54] = 0;
                            bArr[55] = -8;
                            bArr[56] = 0;
                            bArr[57] = 0;
                            bArr[58] = -32;
                            bArr[59] = 7;
                            bArr[60] = 0;
                            bArr[61] = 0;
                            bArr[62] = 31;
                            bArr[63] = 0;
                            bArr[c] = 0;
                            bArr[65] = 0;
                            bArr[66] = 0;
                            bArr[67] = 0;
                            bArr[68] = 0;
                            bArr[69] = 0;
                            i21 = 70;
                            while (i20 >= 0) {
                                while (i25 < iF) {
                                    int pixel10 = bitmap3.getPixel(i25, i20);
                                    b12 = (byte) (pixel10 & 255);
                                    b13 = (byte) ((pixel10 >> 8) & 255);
                                    b14 = (byte) ((pixel10 >> 16) & 255);
                                    b15 = (byte) ((pixel10 >> 24) & 255);
                                    if (z15) {
                                        int i717 = b15 & 255;
                                        b12 = (byte) (((b12 & 255) * i717) / 255);
                                        b13 = (byte) (((b13 & 255) * i717) / 255);
                                        b14 = (byte) (((b14 & 255) * i717) / 255);
                                    }
                                    int i718 = i21 + 1;
                                    bArr[i21] = (byte) (((b13 << 3) & 224) | ((b12 & 255) >> 3));
                                    i21 += 2;
                                    bArr[i718] = (byte) ((b14 & Mmi.AU_MMI_AV_PAUSE) | ((b13 & 255) >> 5));
                                }
                                if (iF % 2 != 0) {
                                    int i719 = i21 + 1;
                                    bArr[i21] = 0;
                                    i21 += 2;
                                    bArr[i719] = 0;
                                }
                            }
                            b19 = 5;
                            i22 = i21 % 4;
                            if (i22 != 0) {
                                i23 = 4 - i22;
                                i24 = 0;
                                while (i24 < i23) {
                                    bArr[i21] = 0;
                                    i24++;
                                    i21++;
                                }
                            }
                            randomAccessFile.seek(j2 + jE);
                            randomAccessFile.write(bArr, 0, i21);
                            s14 = 14;
                        } else {
                            b19 = b11;
                            s14 = 14;
                            if (s15 != 14) {
                            }
                        }
                    }
                    i12 = i15 + 1;
                    s11 = s14;
                    z10 = z110;
                    eVar = eVar2;
                    s10 = s10;
                    i51 = 0;
                    i11 = 2;
                }
                s12 = s12;
                s14 = 14;
            } else {
                i15 = i12;
                s10 = s10;
                eVar2 = eVar;
                s14 = s11;
            }
            i12 = i15 + 1;
            s11 = s14;
            z10 = z110;
            eVar = eVar2;
            s10 = s10;
            i51 = 0;
            i11 = 2;
        }
        z11 = z10;
        if (i3 > 0) {
            randomAccessFile.seek(j2 + 8);
            bArr4[0] = (byte) (i3 & 255);
            bArr4[1] = (byte) ((i3 >> 8) & 255);
            bArr4[2] = (byte) ((i3 >> 16) & 255);
            randomAccessFile.write(bArr4, 0, b10);
        }
        if (z11) {
            b(randomAccessFile);
        } else {
            b.c(randomAccessFile);
        }
    }

    public static void b(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length();
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#GUIWriter");
        bVar.l("check_crc16 fileSize:%d", Long.valueOf(length));
        int i3 = (int) (length - 1024);
        byte[] bArr = new byte[i3];
        randomAccessFile.seek(1024L);
        randomAccessFile.readFully(bArr, 0, i3);
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            i10 ^= (bArr[i11] & 255) << 8;
            int i12 = 0;
            do {
                int i13 = i10 & 32768;
                i10 <<= 1;
                if (i13 == 32768) {
                    i10 ^= com.quick.qt.commonsdk.internal.a.j;
                }
                i12++;
            } while (i12 < 8);
        }
        Ne.b bVar2 = Ne.d.f3853a;
        bVar2.o("Fc#GUIWriter");
        bVar2.l("get checksum16 = 0x%04X", Integer.valueOf(i10));
        randomAccessFile.seek(16L);
        randomAccessFile.write(new byte[]{(byte) (i10 & 255), (byte) ((i10 >> 8) & 255)});
    }
}
