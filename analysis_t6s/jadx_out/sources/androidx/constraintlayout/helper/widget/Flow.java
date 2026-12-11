package androidx.constraintlayout.helper.widget;

import Y.c;
import Y.e;
import Y.g;
import Y.h;
import Y.j;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.b;
import java.util.ArrayList;
import java.util.Arrays;
import p001a0.f;
import p001a0.q;
import p001a0.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Flow extends s {
    public h j;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // p001a0.s, p001a0.b
    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        h hVar = new h();
        hVar.f5926s0 = 0;
        hVar.f5927t0 = 0;
        hVar.f5928u0 = 0;
        hVar.f5929v0 = 0;
        hVar.f5930w0 = 0;
        hVar.f5931x0 = 0;
        hVar.f5932y0 = false;
        hVar.f5933z0 = 0;
        hVar.f5900A0 = 0;
        hVar.f5901B0 = new b();
        hVar.f5902C0 = null;
        hVar.f5903D0 = -1;
        hVar.f5904E0 = -1;
        hVar.f5905F0 = -1;
        hVar.f5906G0 = -1;
        hVar.f5907H0 = -1;
        hVar.f5908I0 = -1;
        hVar.f5909J0 = 0.5f;
        hVar.f5910K0 = 0.5f;
        hVar.f5911L0 = 0.5f;
        hVar.f5912M0 = 0.5f;
        hVar.N0 = 0.5f;
        hVar.O0 = 0.5f;
        hVar.f5913P0 = 0;
        hVar.f5914Q0 = 0;
        hVar.f5915R0 = 2;
        hVar.f5916S0 = 2;
        hVar.f5917T0 = 0;
        hVar.f5918U0 = -1;
        hVar.f5919V0 = 0;
        hVar.f5920W0 = new ArrayList();
        hVar.f5921X0 = null;
        hVar.f5922Y0 = null;
        hVar.f5923Z0 = null;
        hVar.f5925b1 = 0;
        this.j = hVar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f7091b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 0) {
                    this.j.f5919V0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    h hVar2 = this.j;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    hVar2.f5926s0 = dimensionPixelSize;
                    hVar2.f5927t0 = dimensionPixelSize;
                    hVar2.f5928u0 = dimensionPixelSize;
                    hVar2.f5929v0 = dimensionPixelSize;
                } else if (index == 18) {
                    h hVar3 = this.j;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    hVar3.f5928u0 = dimensionPixelSize2;
                    hVar3.f5930w0 = dimensionPixelSize2;
                    hVar3.f5931x0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.j.f5929v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.j.f5930w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.j.f5926s0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.j.f5931x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.j.f5927t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.j.f5917T0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.j.f5903D0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.j.f5904E0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.j.f5905F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.j.f5907H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.j.f5906G0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.j.f5908I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.j.f5909J0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.j.f5911L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.j.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.j.f5912M0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.j.O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.j.f5910K0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.j.f5915R0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.j.f5916S0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.j.f5913P0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.j.f5914Q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.j.f5918U0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f6910d = this.j;
        k();
    }

    @Override // p001a0.b
    public final void i(e eVar, boolean z10) {
        h hVar = this.j;
        int i3 = hVar.f5928u0;
        if (i3 > 0 || hVar.f5929v0 > 0) {
            if (z10) {
                hVar.f5930w0 = hVar.f5929v0;
                hVar.f5931x0 = i3;
            } else {
                hVar.f5930w0 = i3;
                hVar.f5931x0 = hVar.f5929v0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01db  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:109:0x0200  */
    /* JADX WARN: Code duplicated, block: B:112:0x0214  */
    /* JADX WARN: Code duplicated, block: B:114:0x021c  */
    /* JADX WARN: Code duplicated, block: B:116:0x022e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0251  */
    /* JADX WARN: Code duplicated, block: B:134:0x026a  */
    /* JADX WARN: Code duplicated, block: B:136:0x026e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0298  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:152:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:157:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:159:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:165:0x0313  */
    /* JADX WARN: Code duplicated, block: B:167:0x031c  */
    /* JADX WARN: Code duplicated, block: B:169:0x0320  */
    /* JADX WARN: Code duplicated, block: B:170:0x0331  */
    /* JADX WARN: Code duplicated, block: B:173:0x0353  */
    /* JADX WARN: Code duplicated, block: B:179:0x036c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0382  */
    /* JADX WARN: Code duplicated, block: B:183:0x0386  */
    /* JADX WARN: Code duplicated, block: B:185:0x038b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x038d  */
    /* JADX WARN: Code duplicated, block: B:190:0x0395  */
    /* JADX WARN: Code duplicated, block: B:193:0x039d  */
    /* JADX WARN: Code duplicated, block: B:196:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:197:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:199:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:201:0x03b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:206:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:209:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:215:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:224:0x03e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:226:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:231:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:240:0x0415  */
    /* JADX WARN: Code duplicated, block: B:243:0x041c  */
    /* JADX WARN: Code duplicated, block: B:245:0x041f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0425  */
    /* JADX WARN: Code duplicated, block: B:258:0x0441  */
    /* JADX WARN: Code duplicated, block: B:263:0x0455  */
    /* JADX WARN: Code duplicated, block: B:268:0x0463  */
    /* JADX WARN: Code duplicated, block: B:270:0x0469 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:271:0x046b  */
    /* JADX WARN: Code duplicated, block: B:276:0x047b  */
    /* JADX WARN: Code duplicated, block: B:278:0x0481 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x0483  */
    /* JADX WARN: Code duplicated, block: B:292:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:295:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:297:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:299:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:301:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:318:0x0521  */
    /* JADX WARN: Code duplicated, block: B:320:0x0536 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:321:0x0538  */
    /* JADX WARN: Code duplicated, block: B:323:0x0546  */
    /* JADX WARN: Code duplicated, block: B:325:0x054b  */
    /* JADX WARN: Code duplicated, block: B:327:0x055a  */
    /* JADX WARN: Code duplicated, block: B:344:0x057d  */
    /* JADX WARN: Code duplicated, block: B:346:0x0592 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:347:0x0594  */
    /* JADX WARN: Code duplicated, block: B:355:0x05be  */
    /* JADX WARN: Code duplicated, block: B:360:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:362:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:363:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:367:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:369:0x0601  */
    /* JADX WARN: Code duplicated, block: B:371:0x0605  */
    /* JADX WARN: Code duplicated, block: B:372:0x0616  */
    /* JADX WARN: Code duplicated, block: B:375:0x0638  */
    /* JADX WARN: Code duplicated, block: B:377:0x0641  */
    /* JADX WARN: Code duplicated, block: B:379:0x0645  */
    /* JADX WARN: Code duplicated, block: B:380:0x0656  */
    /* JADX WARN: Code duplicated, block: B:383:0x0678  */
    /* JADX WARN: Code duplicated, block: B:387:0x068c A[PHI: r20 r33 r34 r35 r36 r37
  0x068c: PHI (r20v2 int) = (r20v1 int), (r20v5 int), (r20v5 int) binds: [B:389:0x06a4, B:293:0x04d0, B:386:0x0685] A[DONT_GENERATE, DONT_INLINE]
  0x068c: PHI (r33v1 int) = (r33v0 int), (r33v4 int), (r33v4 int) binds: [B:389:0x06a4, B:293:0x04d0, B:386:0x0685] A[DONT_GENERATE, DONT_INLINE]
  0x068c: PHI (r34v1 int) = (r34v0 int), (r34v4 int), (r34v4 int) binds: [B:389:0x06a4, B:293:0x04d0, B:386:0x0685] A[DONT_GENERATE, DONT_INLINE]
  0x068c: PHI (r35v1 int) = (r35v0 int), (r35v4 int), (r35v4 int) binds: [B:389:0x06a4, B:293:0x04d0, B:386:0x0685] A[DONT_GENERATE, DONT_INLINE]
  0x068c: PHI (r36v1 int[]) = (r36v0 int[]), (r36v4 int[]), (r36v4 int[]) binds: [B:389:0x06a4, B:293:0x04d0, B:386:0x0685] A[DONT_GENERATE, DONT_INLINE]
  0x068c: PHI (r37v1 int) = (r37v0 int), (r37v4 int), (r37v4 int) binds: [B:389:0x06a4, B:293:0x04d0, B:386:0x0685] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:388:0x068f  */
    /* JADX WARN: Code duplicated, block: B:391:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:393:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:394:0x06be  */
    /* JADX WARN: Code duplicated, block: B:397:0x0702 A[LOOP:18: B:396:0x0700->B:397:0x0702, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:402:0x072c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:403:0x072e  */
    /* JADX WARN: Code duplicated, block: B:404:0x0733 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:405:0x0735  */
    /* JADX WARN: Code duplicated, block: B:406:0x0737  */
    /* JADX WARN: Code duplicated, block: B:408:0x073a  */
    /* JADX WARN: Code duplicated, block: B:409:0x073d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:410:0x073f  */
    /* JADX WARN: Code duplicated, block: B:411:0x0746 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:412:0x0748  */
    /* JADX WARN: Code duplicated, block: B:413:0x074a  */
    /* JADX WARN: Code duplicated, block: B:416:0x0759  */
    /* JADX WARN: Code duplicated, block: B:417:0x075b  */
    /* JADX WARN: Code duplicated, block: B:427:0x010f A[EDGE_INSN: B:427:0x010f->B:62:0x010f BREAK  A[LOOP:1: B:56:0x00f8->B:61:0x010a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:432:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x03a3 A[EDGE_INSN: B:446:0x03a3->B:195:0x03a3 BREAK  A[LOOP:7: B:184:0x0389->B:194:0x03a0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x03a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x04a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:455:0x0498 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:471:0x0474 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x048c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x03c8 A[EDGE_INSN: B:476:0x03c8->B:211:0x03c8 BREAK  A[LOOP:13: B:200:0x03ae->B:210:0x03c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:0x03c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x0100  */
    /* JADX WARN: Code duplicated, block: B:60:0x0108  */
    /* JADX WARN: Code duplicated, block: B:63:0x0111  */
    /* JADX WARN: Code duplicated, block: B:66:0x011a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0124  */
    /* JADX WARN: Code duplicated, block: B:73:0x0135  */
    /* JADX WARN: Code duplicated, block: B:75:0x0138  */
    /* JADX WARN: Code duplicated, block: B:77:0x013b  */
    /* JADX WARN: Code duplicated, block: B:79:0x013e  */
    /* JADX WARN: Code duplicated, block: B:80:0x014f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0154  */
    /* JADX WARN: Code duplicated, block: B:83:0x0164  */
    /* JADX WARN: Code duplicated, block: B:85:0x019c  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b8  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p001a0.s
    public final void l(h hVar, int i3, int i10) {
        c cVar;
        c cVar2;
        c cVar3;
        ArrayList arrayList;
        int i11;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        int i16;
        e[] eVarArr;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        e[] eVarArr2;
        int i22;
        int i23;
        int i24;
        int[] iArr2;
        int i25;
        int i26;
        g gVar;
        int i27;
        char c;
        char c10;
        int i28;
        int i29;
        int iMin;
        boolean z10;
        int i30;
        int i31;
        g gVar2;
        int i32;
        int i33;
        int i34;
        e eVar;
        int iT;
        boolean z11;
        int i35;
        int size;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        boolean z12;
        int i36;
        int i37;
        int i38;
        int i39;
        c cVar4;
        c cVar5;
        c cVar6;
        c cVar7;
        int i40;
        int iMax;
        int i41;
        g gVar3;
        int iD;
        int iC;
        int i42;
        g gVar4;
        int i43;
        int i44;
        e eVar2;
        int iU;
        boolean z13;
        int i45;
        int i46;
        int i47;
        int iCeil;
        int iCeil2;
        int i48;
        int i49;
        int i50;
        e eVar3;
        int iT2;
        boolean z14;
        e[] eVarArr3;
        Object obj;
        e[] eVarArr4;
        int i51;
        int i52;
        int iU2;
        int i53;
        int iT3;
        e eVar4;
        e eVar5;
        int i54;
        int i55;
        e eVar6;
        e eVar7;
        e eVar8;
        int i56;
        int i57;
        int i58;
        e eVar9;
        int iU3;
        int i59;
        int i60;
        g gVar5;
        char c11;
        int i61;
        int i62;
        int i63;
        int i64;
        int i65;
        e eVar10;
        int iT4;
        int i66;
        boolean z15;
        int i67;
        int size2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        boolean z16;
        int i68;
        int i69;
        int i70;
        int i71;
        c cVar8;
        c cVar9;
        c cVar10;
        c cVar11;
        int i72;
        int iMax2;
        int i73;
        g gVar6;
        int iD2;
        int iC2;
        int i74;
        g gVar7;
        int i75;
        int i76;
        int i77;
        e eVar11;
        int iU4;
        int i78;
        int i79;
        boolean z17;
        int i80;
        int i81;
        int i82;
        int i83;
        int i84;
        e eVar12;
        int i85;
        c cVar12;
        c cVar13;
        c cVar14;
        ArrayList arrayList2;
        int i86;
        int mode = View.MeasureSpec.getMode(i3);
        int size3 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size4 = View.MeasureSpec.getSize(i10);
        if (hVar == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = hVar.f5821T;
        c cVar15 = hVar.f5811J;
        c cVar16 = hVar.f5810I;
        c cVar17 = hVar.f5812K;
        c cVar18 = hVar.f5813L;
        ArrayList arrayList3 = hVar.f5920W0;
        if (hVar.f5942r0 > 0) {
            b bVar = hVar.f5901B0;
            e eVar13 = hVar.f5822U;
            f fVar = eVar13 != null ? ((Y.f) eVar13).f5879u0 : null;
            if (fVar == null) {
                hVar.f5933z0 = 0;
                hVar.f5900A0 = 0;
                hVar.f5932y0 = false;
            } else {
                int i87 = 0;
                while (i87 < hVar.f5942r0) {
                    e eVar14 = hVar.f5941q0[i87];
                    if (eVar14 == null) {
                        cVar12 = cVar16;
                    } else {
                        cVar12 = cVar16;
                        if (!(eVar14 instanceof j)) {
                            cVar13 = cVar17;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourJ = eVar14.j(0);
                            cVar14 = cVar18;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourJ2 = eVar14.j(1);
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                            arrayList2 = arrayList3;
                            if (constraintWidget$DimensionBehaviourJ == constraintWidget$DimensionBehaviour5) {
                                i86 = i87;
                                if (eVar14.f5856r == 1 || constraintWidget$DimensionBehaviourJ2 != constraintWidget$DimensionBehaviour5 || eVar14.f5857s == 1) {
                                }
                            } else {
                                i86 = i87;
                            }
                            if (constraintWidget$DimensionBehaviourJ == constraintWidget$DimensionBehaviour5) {
                                constraintWidget$DimensionBehaviourJ = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            }
                            if (constraintWidget$DimensionBehaviourJ2 == constraintWidget$DimensionBehaviour5) {
                                constraintWidget$DimensionBehaviourJ2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            }
                            bVar.f12567a = constraintWidget$DimensionBehaviourJ;
                            bVar.f12568b = constraintWidget$DimensionBehaviourJ2;
                            bVar.c = eVar14.q();
                            bVar.f12569d = eVar14.k();
                            fVar.b(eVar14, bVar);
                            eVar14.O(bVar.f12570e);
                            eVar14.L(bVar.f12571f);
                            eVar14.I(bVar.f12572g);
                        }
                        i87 = i86 + 1;
                        cVar16 = cVar12;
                        cVar17 = cVar13;
                        cVar18 = cVar14;
                        arrayList3 = arrayList2;
                    }
                    cVar13 = cVar17;
                    cVar14 = cVar18;
                    arrayList2 = arrayList3;
                    i86 = i87;
                    i87 = i86 + 1;
                    cVar16 = cVar12;
                    cVar17 = cVar13;
                    cVar18 = cVar14;
                    arrayList3 = arrayList2;
                }
                cVar = cVar16;
                cVar2 = cVar17;
                cVar3 = cVar18;
                arrayList = arrayList3;
                i11 = hVar.f5930w0;
                int i88 = hVar.f5931x0;
                i12 = hVar.f5926s0;
                i13 = hVar.f5927t0;
                iArr = new int[2];
                i14 = (size3 - i11) - i88;
                i15 = hVar.f5919V0;
                if (i15 == 1) {
                    i14 = (size4 - i12) - i13;
                }
                i16 = i14;
                if (i15 == 0) {
                    if (hVar.f5903D0 == -1) {
                        i85 = 0;
                        hVar.f5903D0 = 0;
                    } else {
                        i85 = 0;
                    }
                    if (hVar.f5904E0 == -1) {
                        hVar.f5904E0 = i85;
                    }
                } else {
                    if (hVar.f5903D0 == -1) {
                        hVar.f5903D0 = 0;
                    }
                    if (hVar.f5904E0 == -1) {
                        hVar.f5904E0 = 0;
                    }
                }
                eVarArr = hVar.f5941q0;
                i17 = i88;
                i18 = 0;
                i19 = 0;
                while (true) {
                    i20 = hVar.f5942r0;
                    i21 = i12;
                    if (i18 < i20) {
                        break;
                    }
                    if (hVar.f5941q0[i18].f5841h0 == 8) {
                        i19++;
                    }
                    i18++;
                    i12 = i21;
                }
                if (i19 > 0) {
                    eVarArr = new e[i20 - i19];
                    i83 = 0;
                    i84 = 0;
                    while (i83 < hVar.f5942r0) {
                        eVar12 = hVar.f5941q0[i83];
                        int i89 = i83;
                        if (eVar12.f5841h0 != 8) {
                            eVarArr[i84] = eVar12;
                            i84++;
                        }
                        i83 = i89 + 1;
                    }
                    i20 = i84;
                }
                eVarArr2 = eVarArr;
                hVar.f5924a1 = eVarArr2;
                hVar.f5925b1 = i20;
                i22 = hVar.f5917T0;
                if (i22 != 0) {
                    i11 = i11;
                    i23 = i20;
                    i24 = i13;
                    iArr2 = iArr;
                    i25 = size4;
                    i17 = i17;
                    i21 = i21;
                    i26 = hVar.f5919V0;
                    if (i23 == 0) {
                        c10 = 1;
                        c = 0;
                    } else {
                        if (arrayList.size() == 0) {
                            gVar = new g(hVar, i26, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                            arrayList.add(gVar);
                        } else {
                            g gVar8 = (g) arrayList.get(0);
                            gVar8.c = 0;
                            gVar8.f5886b = null;
                            gVar8.f5893l = 0;
                            gVar8.f5894m = 0;
                            gVar8.f5895n = 0;
                            gVar8.f5896o = 0;
                            gVar8.f5897p = 0;
                            gVar8.f(i26, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, hVar.f5930w0, hVar.f5926s0, hVar.f5931x0, hVar.f5927t0, i16);
                            gVar = gVar8;
                        }
                        for (i27 = 0; i27 < i23; i27++) {
                            gVar.a(eVarArr2[i27]);
                        }
                        c = 0;
                        iArr2[0] = gVar.d();
                        c10 = 1;
                        iArr2[1] = gVar.c();
                    }
                } else if (i22 != 1) {
                    if (i22 != 2) {
                        i46 = i20;
                        i24 = i13;
                        iArr2 = iArr;
                        i25 = size4;
                        i11 = i11;
                        i17 = i17;
                        i21 = i21;
                        i47 = hVar.f5919V0;
                        if (i47 == 0) {
                            i56 = hVar.f5918U0;
                            if (i56 <= 0) {
                                i58 = 0;
                                iCeil2 = 0;
                                for (i57 = 0; i57 < i46; i57++) {
                                    if (i57 > 0) {
                                        i58 += hVar.f5913P0;
                                    }
                                    eVar9 = eVarArr2[i57];
                                    if (eVar9 != null) {
                                        iU3 = hVar.U(eVar9, i16) + i58;
                                        if (iU3 > i16) {
                                            break;
                                        }
                                        iCeil2++;
                                        i58 = iU3;
                                    }
                                }
                            } else {
                                iCeil2 = i56;
                            }
                            iCeil = 0;
                        } else {
                            iCeil = hVar.f5918U0;
                            if (iCeil <= 0) {
                                i49 = 0;
                                i50 = 0;
                                for (i48 = 0; i48 < i46; i48++) {
                                    if (i48 > 0) {
                                        i49 += hVar.f5914Q0;
                                    }
                                    eVar3 = eVarArr2[i48];
                                    if (eVar3 != null) {
                                        iT2 = hVar.T(eVar3, i16) + i49;
                                        if (iT2 > i16) {
                                            break;
                                        }
                                        i50++;
                                        i49 = iT2;
                                    }
                                }
                                iCeil = i50;
                            }
                            iCeil2 = 0;
                        }
                        if (hVar.f5923Z0 == null) {
                            hVar.f5923Z0 = new int[2];
                        }
                        z14 = (iCeil != 0 && i47 == 1) || (iCeil2 == 0 && i47 == 0);
                        while (!z14) {
                            if (i47 == 0) {
                                iCeil = (int) Math.ceil(i46 / iCeil2);
                            } else {
                                iCeil2 = (int) Math.ceil(i46 / iCeil);
                            }
                            eVarArr3 = hVar.f5922Y0;
                            if (eVarArr3 != null || eVarArr3.length < iCeil2) {
                                obj = null;
                                hVar.f5922Y0 = new e[iCeil2];
                            } else {
                                obj = null;
                                Arrays.fill(eVarArr3, (Object) null);
                            }
                            eVarArr4 = hVar.f5921X0;
                            if (eVarArr4 != null || eVarArr4.length < iCeil) {
                                hVar.f5921X0 = new e[iCeil];
                            } else {
                                Arrays.fill(eVarArr4, obj);
                            }
                            for (i51 = 0; i51 < iCeil2; i51++) {
                                for (i54 = 0; i54 < iCeil; i54++) {
                                    i55 = (i54 * iCeil2) + i51;
                                    if (i47 == 1) {
                                        i55 = (i51 * iCeil) + i54;
                                    }
                                    if (i55 < eVarArr2.length && (eVar6 = eVarArr2[i55]) != null) {
                                        int iU5 = hVar.U(eVar6, i16);
                                        eVar7 = hVar.f5922Y0[i51];
                                        if (eVar7 != null || eVar7.q() < iU5) {
                                            hVar.f5922Y0[i51] = eVar6;
                                        }
                                        int iT5 = hVar.T(eVar6, i16);
                                        eVar8 = hVar.f5921X0[i54];
                                        if (eVar8 != null || eVar8.k() < iT5) {
                                            hVar.f5921X0[i54] = eVar6;
                                        }
                                    }
                                }
                            }
                            iU2 = 0;
                            for (i52 = 0; i52 < iCeil2; i52++) {
                                eVar5 = hVar.f5922Y0[i52];
                                if (eVar5 == null) {
                                    if (i52 > 0) {
                                        iU2 += hVar.f5913P0;
                                    }
                                    iU2 = hVar.U(eVar5, i16) + iU2;
                                }
                            }
                            iT3 = 0;
                            for (i53 = 0; i53 < iCeil; i53++) {
                                eVar4 = hVar.f5921X0[i53];
                                if (eVar4 == null) {
                                    if (i53 > 0) {
                                        iT3 += hVar.f5914Q0;
                                    }
                                    iT3 = hVar.T(eVar4, i16) + iT3;
                                }
                            }
                            iArr2[0] = iU2;
                            iArr2[1] = iT3;
                            if (i47 == 0) {
                                if (iU2 > i16 || iCeil2 <= 1) {
                                    z14 = true;
                                } else {
                                    iCeil2--;
                                }
                            } else if (iT3 > i16 || iCeil <= 1) {
                                z14 = true;
                            } else {
                                iCeil--;
                            }
                        }
                        int[] iArr3 = hVar.f5923Z0;
                        iArr3[0] = iCeil2;
                        iArr3[1] = iCeil;
                        c10 = 1;
                    } else if (i22 != 3) {
                        i24 = i13;
                        iArr2 = iArr;
                        i25 = size4;
                        i11 = i11;
                        i17 = i17;
                        i21 = i21;
                        c = 0;
                        c10 = 1;
                    } else {
                        i59 = hVar.f5919V0;
                        if (i20 == 0) {
                            i24 = i13;
                            iArr2 = iArr;
                            c11 = 1;
                            i25 = size4;
                        } else {
                            arrayList.clear();
                            i60 = i20;
                            c11 = 1;
                            i24 = i13;
                            iArr2 = iArr;
                            gVar5 = new g(hVar, i59, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                            arrayList.add(gVar5);
                            if (i59 == 0) {
                                i75 = 0;
                                i76 = 0;
                                i65 = 0;
                                i77 = 0;
                                while (i75 < i60) {
                                    i76++;
                                    eVar11 = eVarArr2[i75];
                                    iU4 = hVar.U(eVar11, i16);
                                    i78 = i59;
                                    i79 = i75;
                                    if (eVar11.f5821T[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                        i65++;
                                    }
                                    int i90 = i65;
                                    z17 = (i77 != i16 || (hVar.f5913P0 + i77) + iU4 > i16) && gVar5.f5886b != null;
                                    if (!z17 && i79 > 0 && (i82 = hVar.f5918U0) > 0 && i76 > i82) {
                                        z17 = true;
                                    }
                                    if (z17) {
                                        i59 = i78;
                                        i80 = size4;
                                        i81 = i79;
                                        gVar5 = new g(hVar, i59, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                                        gVar5.f5895n = i81;
                                        arrayList.add(gVar5);
                                        i76 = 1;
                                    } else {
                                        i59 = i78;
                                        i80 = size4;
                                        i81 = i79;
                                        if (i81 > 0) {
                                            i77 = hVar.f5913P0 + iU4 + i77;
                                        }
                                        gVar5.a(eVar11);
                                        i75 = i81 + 1;
                                        i65 = i90;
                                        size4 = i80;
                                    }
                                    i77 = iU4;
                                    gVar5.a(eVar11);
                                    i75 = i81 + 1;
                                    i65 = i90;
                                    size4 = i80;
                                }
                                i25 = size4;
                            } else {
                                i25 = size4;
                                i61 = 0;
                                i62 = 0;
                                i63 = 0;
                                i64 = 0;
                                while (i61 < i60) {
                                    i62++;
                                    eVar10 = eVarArr2[i61];
                                    iT4 = hVar.T(eVar10, i16);
                                    i66 = i59;
                                    if (eVar10.f5821T[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                        i63++;
                                    }
                                    int i91 = i63;
                                    z15 = (i64 != i16 || (hVar.f5914Q0 + i64) + iT4 > i16) && gVar5.f5886b != null;
                                    if (!z15 && i61 > 0 && (i67 = hVar.f5918U0) > 0 && i62 > i67) {
                                        z15 = true;
                                    }
                                    if (z15) {
                                        i59 = i66;
                                        gVar5 = new g(hVar, i59, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                                        gVar5.f5895n = i61;
                                        arrayList.add(gVar5);
                                        i62 = 1;
                                    } else {
                                        i59 = i66;
                                        if (i61 > 0) {
                                            i64 = hVar.f5914Q0 + iT4 + i64;
                                        }
                                        gVar5.a(eVar10);
                                        i61++;
                                        i63 = i91;
                                    }
                                    i64 = iT4;
                                    gVar5.a(eVar10);
                                    i61++;
                                    i63 = i91;
                                }
                                i65 = i63;
                            }
                            size2 = arrayList.size();
                            int i92 = hVar.f5930w0;
                            int i93 = hVar.f5926s0;
                            int i94 = hVar.f5931x0;
                            int i95 = hVar.f5927t0;
                            constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
                            constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour4) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (i65 > 0 && z16) {
                                for (i74 = 0; i74 < size2; i74++) {
                                    gVar7 = (g) arrayList.get(i74);
                                    if (i59 == 0) {
                                        gVar7.e(i16 - gVar7.d());
                                    } else {
                                        gVar7.e(i16 - gVar7.c());
                                    }
                                }
                            }
                            i68 = i92;
                            i69 = i93;
                            i70 = i94;
                            i71 = i95;
                            cVar8 = cVar;
                            cVar9 = cVar2;
                            cVar10 = cVar3;
                            cVar11 = cVar15;
                            iMax2 = 0;
                            i73 = 0;
                            for (i72 = 0; i72 < size2; i72++) {
                                gVar6 = (g) arrayList.get(i72);
                                if (i59 == 0) {
                                    if (i72 < size2 - 1) {
                                        cVar10 = ((g) arrayList.get(i72 + 1)).f5886b.f5811J;
                                        i71 = 0;
                                    } else {
                                        i71 = hVar.f5927t0;
                                        cVar10 = cVar3;
                                    }
                                    c cVar19 = gVar6.f5886b.f5813L;
                                    gVar6.f(i59, cVar8, cVar11, cVar9, cVar10, i68, i69, i70, i71, i16);
                                    iMax2 = Math.max(iMax2, gVar6.d());
                                    iC2 = gVar6.c() + i73;
                                    if (i72 > 0) {
                                        iC2 += hVar.f5914Q0;
                                    }
                                    i73 = iC2;
                                    cVar11 = cVar19;
                                    i69 = 0;
                                } else {
                                    if (i72 < size2 - 1) {
                                        cVar9 = ((g) arrayList.get(i72 + 1)).f5886b.f5810I;
                                        i70 = 0;
                                    } else {
                                        i70 = hVar.f5931x0;
                                        cVar9 = cVar2;
                                    }
                                    c cVar20 = gVar6.f5886b.f5812K;
                                    gVar6.f(i59, cVar8, cVar11, cVar9, cVar10, i68, i69, i70, i71, i16);
                                    iD2 = gVar6.d() + iMax2;
                                    int iMax3 = Math.max(i73, gVar6.c());
                                    if (i72 > 0) {
                                        iD2 += hVar.f5913P0;
                                    }
                                    i73 = iMax3;
                                    iMax2 = iD2;
                                    cVar8 = cVar20;
                                    i68 = 0;
                                }
                            }
                            iArr2[0] = iMax2;
                            iArr2[1] = i73;
                        }
                        c10 = c11;
                    }
                    c = 0;
                } else {
                    i11 = i11;
                    i24 = i13;
                    iArr2 = iArr;
                    i25 = size4;
                    i17 = i17;
                    i21 = i21;
                    i30 = i20;
                    i31 = hVar.f5919V0;
                    if (i30 != 0) {
                        arrayList.clear();
                        gVar2 = new g(hVar, i31, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                        arrayList.add(gVar2);
                        if (i31 == 0) {
                            i43 = 0;
                            i33 = 0;
                            i44 = 0;
                            while (i43 < i30) {
                                eVar2 = eVarArr2[i43];
                                iU = hVar.U(eVar2, i16);
                                if (eVar2.f5821T[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                    i33++;
                                }
                                int i96 = i33;
                                z13 = (i44 != i16 || (hVar.f5913P0 + i44) + iU > i16) && gVar2.f5886b != null;
                                if (!z13 && i43 > 0 && (i45 = hVar.f5918U0) > 0 && i43 % i45 == 0) {
                                    z13 = true;
                                }
                                if (z13) {
                                    gVar2 = new g(hVar, i31, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                                    gVar2.f5895n = i43;
                                    arrayList.add(gVar2);
                                } else {
                                    if (i43 > 0) {
                                        i44 = hVar.f5913P0 + iU + i44;
                                    }
                                    gVar2.a(eVar2);
                                    i43++;
                                    i33 = i96;
                                }
                                i44 = iU;
                                gVar2.a(eVar2);
                                i43++;
                                i33 = i96;
                            }
                        } else {
                            i32 = 0;
                            i33 = 0;
                            i34 = 0;
                            while (i32 < i30) {
                                eVar = eVarArr2[i32];
                                iT = hVar.T(eVar, i16);
                                if (eVar.f5821T[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                    i33++;
                                }
                                int i97 = i33;
                                z11 = (i34 != i16 || (hVar.f5914Q0 + i34) + iT > i16) && gVar2.f5886b != null;
                                if (!z11 && i32 > 0 && (i35 = hVar.f5918U0) > 0 && i32 % i35 == 0) {
                                    z11 = true;
                                }
                                if (z11) {
                                    gVar2 = new g(hVar, i31, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                                    gVar2.f5895n = i32;
                                    arrayList.add(gVar2);
                                } else {
                                    if (i32 > 0) {
                                        i34 = hVar.f5914Q0 + iT + i34;
                                    }
                                    gVar2.a(eVar);
                                    i32++;
                                    i33 = i97;
                                }
                                i34 = iT;
                                gVar2.a(eVar);
                                i32++;
                                i33 = i97;
                            }
                        }
                        size = arrayList.size();
                        int i98 = hVar.f5930w0;
                        int i99 = hVar.f5926s0;
                        int i100 = hVar.f5931x0;
                        int i101 = hVar.f5927t0;
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (i33 > 0 && z12) {
                            for (i42 = 0; i42 < size; i42++) {
                                gVar4 = (g) arrayList.get(i42);
                                if (i31 == 0) {
                                    gVar4.e(i16 - gVar4.d());
                                } else {
                                    gVar4.e(i16 - gVar4.c());
                                }
                            }
                        }
                        i36 = i98;
                        i37 = i99;
                        i38 = i100;
                        i39 = i101;
                        cVar4 = cVar;
                        cVar5 = cVar2;
                        cVar6 = cVar3;
                        cVar7 = cVar15;
                        iMax = 0;
                        i41 = 0;
                        for (i40 = 0; i40 < size; i40++) {
                            gVar3 = (g) arrayList.get(i40);
                            if (i31 == 0) {
                                if (i40 < size - 1) {
                                    cVar6 = ((g) arrayList.get(i40 + 1)).f5886b.f5811J;
                                    i39 = 0;
                                } else {
                                    i39 = hVar.f5927t0;
                                    cVar6 = cVar3;
                                }
                                c cVar21 = gVar3.f5886b.f5813L;
                                gVar3.f(i31, cVar4, cVar7, cVar5, cVar6, i36, i37, i38, i39, i16);
                                iMax = Math.max(iMax, gVar3.d());
                                iC = gVar3.c() + i41;
                                if (i40 > 0) {
                                    iC += hVar.f5914Q0;
                                }
                                i41 = iC;
                                cVar7 = cVar21;
                                i37 = 0;
                            } else {
                                if (i40 < size - 1) {
                                    cVar5 = ((g) arrayList.get(i40 + 1)).f5886b.f5810I;
                                    i38 = 0;
                                } else {
                                    i38 = hVar.f5931x0;
                                    cVar5 = cVar2;
                                }
                                c cVar22 = gVar3.f5886b.f5812K;
                                gVar3.f(i31, cVar4, cVar7, cVar5, cVar6, i36, i37, i38, i39, i16);
                                iD = gVar3.d() + iMax;
                                int iMax4 = Math.max(i41, gVar3.c());
                                if (i40 > 0) {
                                    iD += hVar.f5913P0;
                                }
                                i41 = iMax4;
                                iMax = iD;
                                cVar4 = cVar22;
                                i36 = 0;
                            }
                        }
                        iArr2[0] = iMax;
                        iArr2[1] = i41;
                    }
                    c10 = 1;
                    c = 0;
                }
                i28 = iArr2[c] + i11 + i17;
                i29 = iArr2[c10] + i21 + i24;
                if (mode != 1073741824) {
                    if (mode == Integer.MIN_VALUE) {
                        size3 = Math.min(i28, size3);
                    } else if (mode == 0) {
                        size3 = i28;
                    } else {
                        size3 = 0;
                    }
                }
                if (mode2 == 1073741824) {
                    iMin = i25;
                } else if (mode2 == Integer.MIN_VALUE) {
                    iMin = Math.min(i29, i25);
                } else if (mode2 == 0) {
                    iMin = i29;
                } else {
                    iMin = 0;
                }
                hVar.f5933z0 = size3;
                hVar.f5900A0 = iMin;
                hVar.O(size3);
                hVar.L(iMin);
                if (hVar.f5942r0 > 0) {
                    z10 = c10;
                } else {
                    z10 = 0;
                }
                hVar.f5932y0 = z10;
            }
        } else {
            cVar = cVar16;
            cVar2 = cVar17;
            cVar3 = cVar18;
            arrayList = arrayList3;
            i11 = hVar.f5930w0;
            int i810 = hVar.f5931x0;
            i12 = hVar.f5926s0;
            i13 = hVar.f5927t0;
            iArr = new int[2];
            i14 = (size3 - i11) - i810;
            i15 = hVar.f5919V0;
            if (i15 == 1) {
                i14 = (size4 - i12) - i13;
            }
            i16 = i14;
            if (i15 == 0) {
                if (hVar.f5903D0 == -1) {
                    i85 = 0;
                    hVar.f5903D0 = 0;
                } else {
                    i85 = 0;
                }
                if (hVar.f5904E0 == -1) {
                    hVar.f5904E0 = i85;
                }
            } else {
                if (hVar.f5903D0 == -1) {
                    hVar.f5903D0 = 0;
                }
                if (hVar.f5904E0 == -1) {
                    hVar.f5904E0 = 0;
                }
            }
            eVarArr = hVar.f5941q0;
            i17 = i810;
            i18 = 0;
            i19 = 0;
            while (true) {
                i20 = hVar.f5942r0;
                i21 = i12;
                if (i18 < i20) {
                    break;
                    break;
                }
                if (hVar.f5941q0[i18].f5841h0 == 8) {
                    i19++;
                }
                i18++;
                i12 = i21;
            }
            if (i19 > 0) {
                eVarArr = new e[i20 - i19];
                i83 = 0;
                i84 = 0;
                while (i83 < hVar.f5942r0) {
                    eVar12 = hVar.f5941q0[i83];
                    int i811 = i83;
                    if (eVar12.f5841h0 != 8) {
                        eVarArr[i84] = eVar12;
                        i84++;
                    }
                    i83 = i811 + 1;
                }
                i20 = i84;
            }
            eVarArr2 = eVarArr;
            hVar.f5924a1 = eVarArr2;
            hVar.f5925b1 = i20;
            i22 = hVar.f5917T0;
            if (i22 != 0) {
                i11 = i11;
                i23 = i20;
                i24 = i13;
                iArr2 = iArr;
                i25 = size4;
                i17 = i17;
                i21 = i21;
                i26 = hVar.f5919V0;
                if (i23 == 0) {
                    c10 = 1;
                    c = 0;
                } else {
                    if (arrayList.size() == 0) {
                        gVar = new g(hVar, i26, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                        arrayList.add(gVar);
                    } else {
                        g gVar9 = (g) arrayList.get(0);
                        gVar9.c = 0;
                        gVar9.f5886b = null;
                        gVar9.f5893l = 0;
                        gVar9.f5894m = 0;
                        gVar9.f5895n = 0;
                        gVar9.f5896o = 0;
                        gVar9.f5897p = 0;
                        gVar9.f(i26, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, hVar.f5930w0, hVar.f5926s0, hVar.f5931x0, hVar.f5927t0, i16);
                        gVar = gVar9;
                    }
                    while (i27 < i23) {
                        gVar.a(eVarArr2[i27]);
                    }
                    c = 0;
                    iArr2[0] = gVar.d();
                    c10 = 1;
                    iArr2[1] = gVar.c();
                }
            } else if (i22 != 1) {
                if (i22 != 2) {
                    i46 = i20;
                    i24 = i13;
                    iArr2 = iArr;
                    i25 = size4;
                    i11 = i11;
                    i17 = i17;
                    i21 = i21;
                    i47 = hVar.f5919V0;
                    if (i47 == 0) {
                        i56 = hVar.f5918U0;
                        if (i56 <= 0) {
                            i58 = 0;
                            iCeil2 = 0;
                            while (i57 < i46) {
                                if (i57 > 0) {
                                    i58 += hVar.f5913P0;
                                }
                                eVar9 = eVarArr2[i57];
                                if (eVar9 != null) {
                                    iU3 = hVar.U(eVar9, i16) + i58;
                                    if (iU3 > i16) {
                                        break;
                                        break;
                                    } else {
                                        iCeil2++;
                                        i58 = iU3;
                                    }
                                }
                            }
                        } else {
                            iCeil2 = i56;
                        }
                        iCeil = 0;
                    } else {
                        iCeil = hVar.f5918U0;
                        if (iCeil <= 0) {
                            i49 = 0;
                            i50 = 0;
                            while (i48 < i46) {
                                if (i48 > 0) {
                                    i49 += hVar.f5914Q0;
                                }
                                eVar3 = eVarArr2[i48];
                                if (eVar3 != null) {
                                    iT2 = hVar.T(eVar3, i16) + i49;
                                    if (iT2 > i16) {
                                        break;
                                        break;
                                    } else {
                                        i50++;
                                        i49 = iT2;
                                    }
                                }
                            }
                            iCeil = i50;
                        }
                        iCeil2 = 0;
                    }
                    if (hVar.f5923Z0 == null) {
                        hVar.f5923Z0 = new int[2];
                    }
                    if (iCeil != 0) {
                    }
                    while (!z14) {
                        if (i47 == 0) {
                            iCeil = (int) Math.ceil(i46 / iCeil2);
                        } else {
                            iCeil2 = (int) Math.ceil(i46 / iCeil);
                        }
                        eVarArr3 = hVar.f5922Y0;
                        if (eVarArr3 != null) {
                            obj = null;
                            hVar.f5922Y0 = new e[iCeil2];
                        } else {
                            obj = null;
                            hVar.f5922Y0 = new e[iCeil2];
                        }
                        eVarArr4 = hVar.f5921X0;
                        if (eVarArr4 != null) {
                            hVar.f5921X0 = new e[iCeil];
                        } else {
                            hVar.f5921X0 = new e[iCeil];
                        }
                        while (i51 < iCeil2) {
                            while (i54 < iCeil) {
                                i55 = (i54 * iCeil2) + i51;
                                if (i47 == 1) {
                                    i55 = (i51 * iCeil) + i54;
                                }
                                if (i55 < eVarArr2.length) {
                                    int iU6 = hVar.U(eVar6, i16);
                                    eVar7 = hVar.f5922Y0[i51];
                                    if (eVar7 != null) {
                                        hVar.f5922Y0[i51] = eVar6;
                                    } else {
                                        hVar.f5922Y0[i51] = eVar6;
                                    }
                                    int iT6 = hVar.T(eVar6, i16);
                                    eVar8 = hVar.f5921X0[i54];
                                    if (eVar8 != null) {
                                        hVar.f5921X0[i54] = eVar6;
                                    } else {
                                        hVar.f5921X0[i54] = eVar6;
                                    }
                                }
                            }
                        }
                        iU2 = 0;
                        while (i52 < iCeil2) {
                            eVar5 = hVar.f5922Y0[i52];
                            if (eVar5 == null) {
                                if (i52 > 0) {
                                    iU2 += hVar.f5913P0;
                                }
                                iU2 = hVar.U(eVar5, i16) + iU2;
                            }
                        }
                        iT3 = 0;
                        while (i53 < iCeil) {
                            eVar4 = hVar.f5921X0[i53];
                            if (eVar4 == null) {
                                if (i53 > 0) {
                                    iT3 += hVar.f5914Q0;
                                }
                                iT3 = hVar.T(eVar4, i16) + iT3;
                            }
                        }
                        iArr2[0] = iU2;
                        iArr2[1] = iT3;
                        if (i47 == 0) {
                            if (iU2 > i16) {
                            }
                            z14 = true;
                        } else {
                            if (iT3 > i16) {
                            }
                            z14 = true;
                        }
                    }
                    int[] iArr4 = hVar.f5923Z0;
                    iArr4[0] = iCeil2;
                    iArr4[1] = iCeil;
                    c10 = 1;
                } else if (i22 != 3) {
                    i24 = i13;
                    iArr2 = iArr;
                    i25 = size4;
                    i11 = i11;
                    i17 = i17;
                    i21 = i21;
                    c = 0;
                    c10 = 1;
                } else {
                    i59 = hVar.f5919V0;
                    if (i20 == 0) {
                        i24 = i13;
                        iArr2 = iArr;
                        c11 = 1;
                        i25 = size4;
                    } else {
                        arrayList.clear();
                        i60 = i20;
                        c11 = 1;
                        i24 = i13;
                        iArr2 = iArr;
                        gVar5 = new g(hVar, i59, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                        arrayList.add(gVar5);
                        if (i59 == 0) {
                            i75 = 0;
                            i76 = 0;
                            i65 = 0;
                            i77 = 0;
                            while (i75 < i60) {
                                i76++;
                                eVar11 = eVarArr2[i75];
                                iU4 = hVar.U(eVar11, i16);
                                i78 = i59;
                                i79 = i75;
                                if (eVar11.f5821T[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                    i65++;
                                }
                                int i910 = i65;
                                if (i77 != i16) {
                                }
                                if (!z17) {
                                    z17 = true;
                                }
                                if (z17) {
                                    i59 = i78;
                                    i80 = size4;
                                    i81 = i79;
                                    gVar5 = new g(hVar, i59, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                                    gVar5.f5895n = i81;
                                    arrayList.add(gVar5);
                                    i76 = 1;
                                } else {
                                    i59 = i78;
                                    i80 = size4;
                                    i81 = i79;
                                    if (i81 > 0) {
                                        i77 = hVar.f5913P0 + iU4 + i77;
                                    }
                                    gVar5.a(eVar11);
                                    i75 = i81 + 1;
                                    i65 = i910;
                                    size4 = i80;
                                }
                                i77 = iU4;
                                gVar5.a(eVar11);
                                i75 = i81 + 1;
                                i65 = i910;
                                size4 = i80;
                            }
                            i25 = size4;
                        } else {
                            i25 = size4;
                            i61 = 0;
                            i62 = 0;
                            i63 = 0;
                            i64 = 0;
                            while (i61 < i60) {
                                i62++;
                                eVar10 = eVarArr2[i61];
                                iT4 = hVar.T(eVar10, i16);
                                i66 = i59;
                                if (eVar10.f5821T[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                    i63++;
                                }
                                int i911 = i63;
                                if (i64 != i16) {
                                }
                                if (!z15) {
                                    z15 = true;
                                }
                                if (z15) {
                                    i59 = i66;
                                    gVar5 = new g(hVar, i59, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                                    gVar5.f5895n = i61;
                                    arrayList.add(gVar5);
                                    i62 = 1;
                                } else {
                                    i59 = i66;
                                    if (i61 > 0) {
                                        i64 = hVar.f5914Q0 + iT4 + i64;
                                    }
                                    gVar5.a(eVar10);
                                    i61++;
                                    i63 = i911;
                                }
                                i64 = iT4;
                                gVar5.a(eVar10);
                                i61++;
                                i63 = i911;
                            }
                            i65 = i63;
                        }
                        size2 = arrayList.size();
                        int i912 = hVar.f5930w0;
                        int i913 = hVar.f5926s0;
                        int i914 = hVar.f5931x0;
                        int i915 = hVar.f5927t0;
                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
                        constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4) {
                            z16 = true;
                        } else {
                            z16 = true;
                        }
                        if (i65 > 0) {
                            while (i74 < size2) {
                                gVar7 = (g) arrayList.get(i74);
                                if (i59 == 0) {
                                    gVar7.e(i16 - gVar7.d());
                                } else {
                                    gVar7.e(i16 - gVar7.c());
                                }
                            }
                        }
                        i68 = i912;
                        i69 = i913;
                        i70 = i914;
                        i71 = i915;
                        cVar8 = cVar;
                        cVar9 = cVar2;
                        cVar10 = cVar3;
                        cVar11 = cVar15;
                        iMax2 = 0;
                        i73 = 0;
                        while (i72 < size2) {
                            gVar6 = (g) arrayList.get(i72);
                            if (i59 == 0) {
                                if (i72 < size2 - 1) {
                                    cVar10 = ((g) arrayList.get(i72 + 1)).f5886b.f5811J;
                                    i71 = 0;
                                } else {
                                    i71 = hVar.f5927t0;
                                    cVar10 = cVar3;
                                }
                                c cVar110 = gVar6.f5886b.f5813L;
                                gVar6.f(i59, cVar8, cVar11, cVar9, cVar10, i68, i69, i70, i71, i16);
                                iMax2 = Math.max(iMax2, gVar6.d());
                                iC2 = gVar6.c() + i73;
                                if (i72 > 0) {
                                    iC2 += hVar.f5914Q0;
                                }
                                i73 = iC2;
                                cVar11 = cVar110;
                                i69 = 0;
                            } else {
                                if (i72 < size2 - 1) {
                                    cVar9 = ((g) arrayList.get(i72 + 1)).f5886b.f5810I;
                                    i70 = 0;
                                } else {
                                    i70 = hVar.f5931x0;
                                    cVar9 = cVar2;
                                }
                                c cVar23 = gVar6.f5886b.f5812K;
                                gVar6.f(i59, cVar8, cVar11, cVar9, cVar10, i68, i69, i70, i71, i16);
                                iD2 = gVar6.d() + iMax2;
                                int iMax5 = Math.max(i73, gVar6.c());
                                if (i72 > 0) {
                                    iD2 += hVar.f5913P0;
                                }
                                i73 = iMax5;
                                iMax2 = iD2;
                                cVar8 = cVar23;
                                i68 = 0;
                            }
                        }
                        iArr2[0] = iMax2;
                        iArr2[1] = i73;
                    }
                    c10 = c11;
                }
                c = 0;
            } else {
                i11 = i11;
                i24 = i13;
                iArr2 = iArr;
                i25 = size4;
                i17 = i17;
                i21 = i21;
                i30 = i20;
                i31 = hVar.f5919V0;
                if (i30 != 0) {
                    arrayList.clear();
                    gVar2 = new g(hVar, i31, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                    arrayList.add(gVar2);
                    if (i31 == 0) {
                        i43 = 0;
                        i33 = 0;
                        i44 = 0;
                        while (i43 < i30) {
                            eVar2 = eVarArr2[i43];
                            iU = hVar.U(eVar2, i16);
                            if (eVar2.f5821T[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i33++;
                            }
                            int i916 = i33;
                            if (i44 != i16) {
                            }
                            if (!z13) {
                                z13 = true;
                            }
                            if (z13) {
                                gVar2 = new g(hVar, i31, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                                gVar2.f5895n = i43;
                                arrayList.add(gVar2);
                            } else {
                                if (i43 > 0) {
                                    i44 = hVar.f5913P0 + iU + i44;
                                }
                                gVar2.a(eVar2);
                                i43++;
                                i33 = i916;
                            }
                            i44 = iU;
                            gVar2.a(eVar2);
                            i43++;
                            i33 = i916;
                        }
                    } else {
                        i32 = 0;
                        i33 = 0;
                        i34 = 0;
                        while (i32 < i30) {
                            eVar = eVarArr2[i32];
                            iT = hVar.T(eVar, i16);
                            if (eVar.f5821T[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i33++;
                            }
                            int i917 = i33;
                            if (i34 != i16) {
                            }
                            if (!z11) {
                                z11 = true;
                            }
                            if (z11) {
                                gVar2 = new g(hVar, i31, hVar.f5810I, hVar.f5811J, hVar.f5812K, hVar.f5813L, i16);
                                gVar2.f5895n = i32;
                                arrayList.add(gVar2);
                            } else {
                                if (i32 > 0) {
                                    i34 = hVar.f5914Q0 + iT + i34;
                                }
                                gVar2.a(eVar);
                                i32++;
                                i33 = i917;
                            }
                            i34 = iT;
                            gVar2.a(eVar);
                            i32++;
                            i33 = i917;
                        }
                    }
                    size = arrayList.size();
                    int i918 = hVar.f5930w0;
                    int i919 = hVar.f5926s0;
                    int i102 = hVar.f5931x0;
                    int i103 = hVar.f5927t0;
                    constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                    constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (i33 > 0) {
                        while (i42 < size) {
                            gVar4 = (g) arrayList.get(i42);
                            if (i31 == 0) {
                                gVar4.e(i16 - gVar4.d());
                            } else {
                                gVar4.e(i16 - gVar4.c());
                            }
                        }
                    }
                    i36 = i918;
                    i37 = i919;
                    i38 = i102;
                    i39 = i103;
                    cVar4 = cVar;
                    cVar5 = cVar2;
                    cVar6 = cVar3;
                    cVar7 = cVar15;
                    iMax = 0;
                    i41 = 0;
                    while (i40 < size) {
                        gVar3 = (g) arrayList.get(i40);
                        if (i31 == 0) {
                            if (i40 < size - 1) {
                                cVar6 = ((g) arrayList.get(i40 + 1)).f5886b.f5811J;
                                i39 = 0;
                            } else {
                                i39 = hVar.f5927t0;
                                cVar6 = cVar3;
                            }
                            c cVar24 = gVar3.f5886b.f5813L;
                            gVar3.f(i31, cVar4, cVar7, cVar5, cVar6, i36, i37, i38, i39, i16);
                            iMax = Math.max(iMax, gVar3.d());
                            iC = gVar3.c() + i41;
                            if (i40 > 0) {
                                iC += hVar.f5914Q0;
                            }
                            i41 = iC;
                            cVar7 = cVar24;
                            i37 = 0;
                        } else {
                            if (i40 < size - 1) {
                                cVar5 = ((g) arrayList.get(i40 + 1)).f5886b.f5810I;
                                i38 = 0;
                            } else {
                                i38 = hVar.f5931x0;
                                cVar5 = cVar2;
                            }
                            c cVar25 = gVar3.f5886b.f5812K;
                            gVar3.f(i31, cVar4, cVar7, cVar5, cVar6, i36, i37, i38, i39, i16);
                            iD = gVar3.d() + iMax;
                            int iMax6 = Math.max(i41, gVar3.c());
                            if (i40 > 0) {
                                iD += hVar.f5913P0;
                            }
                            i41 = iMax6;
                            iMax = iD;
                            cVar4 = cVar25;
                            i36 = 0;
                        }
                    }
                    iArr2[0] = iMax;
                    iArr2[1] = i41;
                }
                c10 = 1;
                c = 0;
            }
            i28 = iArr2[c] + i11 + i17;
            i29 = iArr2[c10] + i21 + i24;
            if (mode != 1073741824) {
                if (mode == Integer.MIN_VALUE) {
                    size3 = Math.min(i28, size3);
                } else if (mode == 0) {
                    size3 = i28;
                } else {
                    size3 = 0;
                }
            }
            if (mode2 == 1073741824) {
                iMin = i25;
            } else if (mode2 == Integer.MIN_VALUE) {
                iMin = Math.min(i29, i25);
            } else if (mode2 == 0) {
                iMin = i29;
            } else {
                iMin = 0;
            }
            hVar.f5933z0 = size3;
            hVar.f5900A0 = iMin;
            hVar.O(size3);
            hVar.L(iMin);
            if (hVar.f5942r0 > 0) {
                z10 = c10;
            } else {
                z10 = 0;
            }
            hVar.f5932y0 = z10;
        }
        setMeasuredDimension(hVar.f5933z0, hVar.f5900A0);
    }

    @Override // p001a0.b, android.view.View
    public final void onMeasure(int i3, int i10) {
        l(this.j, i3, i10);
    }

    public void setFirstHorizontalBias(float f10) {
        this.j.f5911L0 = f10;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i3) {
        this.j.f5905F0 = i3;
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.j.f5912M0 = f10;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i3) {
        this.j.f5906G0 = i3;
        requestLayout();
    }

    public void setHorizontalAlign(int i3) {
        this.j.f5915R0 = i3;
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.j.f5909J0 = f10;
        requestLayout();
    }

    public void setHorizontalGap(int i3) {
        this.j.f5913P0 = i3;
        requestLayout();
    }

    public void setHorizontalStyle(int i3) {
        this.j.f5903D0 = i3;
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.j.N0 = f10;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i3) {
        this.j.f5907H0 = i3;
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.j.O0 = f10;
        requestLayout();
    }

    public void setLastVerticalStyle(int i3) {
        this.j.f5908I0 = i3;
        requestLayout();
    }

    public void setMaxElementsWrap(int i3) {
        this.j.f5918U0 = i3;
        requestLayout();
    }

    public void setOrientation(int i3) {
        this.j.f5919V0 = i3;
        requestLayout();
    }

    public void setPadding(int i3) {
        h hVar = this.j;
        hVar.f5926s0 = i3;
        hVar.f5927t0 = i3;
        hVar.f5928u0 = i3;
        hVar.f5929v0 = i3;
        requestLayout();
    }

    public void setPaddingBottom(int i3) {
        this.j.f5927t0 = i3;
        requestLayout();
    }

    public void setPaddingLeft(int i3) {
        this.j.f5930w0 = i3;
        requestLayout();
    }

    public void setPaddingRight(int i3) {
        this.j.f5931x0 = i3;
        requestLayout();
    }

    public void setPaddingTop(int i3) {
        this.j.f5926s0 = i3;
        requestLayout();
    }

    public void setVerticalAlign(int i3) {
        this.j.f5916S0 = i3;
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.j.f5910K0 = f10;
        requestLayout();
    }

    public void setVerticalGap(int i3) {
        this.j.f5914Q0 = i3;
        requestLayout();
    }

    public void setVerticalStyle(int i3) {
        this.j.f5904E0 = i3;
        requestLayout();
    }

    public void setWrapMode(int i3) {
        this.j.f5917T0 = i3;
        requestLayout();
    }
}
