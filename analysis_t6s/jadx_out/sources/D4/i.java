package D4;

import C4.AbstractC0166a;
import C4.G;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import androidx.compose.foundation.text.selection.F;
import com.baidu.platform.comapi.UIMsg;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.Y;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.google.android.exoplayer2.video.MediaCodecVideoDecoderException;
import com.google.common.reflect.x;
import com.luck.picture.lib.config.PictureMimeType;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends p030c4.d {

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    public static final int[] f846o2 = {1920, 1600, 1440, 1280, 960, 854, 640, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, 480};

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static boolean f847p2;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public static boolean f848q2;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public final Context f849C1;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public final o f850G1;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public final u f851H1;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final long f852I1;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public final int f853J1;

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public final boolean f854K1;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public g f855L1;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public boolean f856M1;

    /* JADX INFO: renamed from: N1, reason: collision with root package name */
    public boolean f857N1;

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    public Surface f858O1;

    /* JADX INFO: renamed from: P1, reason: collision with root package name */
    public d f859P1;

    /* JADX INFO: renamed from: Q1, reason: collision with root package name */
    public boolean f860Q1;

    /* JADX INFO: renamed from: R1, reason: collision with root package name */
    public int f861R1;

    /* JADX INFO: renamed from: S1, reason: collision with root package name */
    public boolean f862S1;

    /* JADX INFO: renamed from: T1, reason: collision with root package name */
    public boolean f863T1;

    /* JADX INFO: renamed from: U1, reason: collision with root package name */
    public boolean f864U1;

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    public long f865V1;
    public long W1;

    /* JADX INFO: renamed from: X1, reason: collision with root package name */
    public long f866X1;

    /* JADX INFO: renamed from: Y1, reason: collision with root package name */
    public int f867Y1;

    /* JADX INFO: renamed from: Z1, reason: collision with root package name */
    public int f868Z1;
    public int a2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public long f869b2;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public long f870c2;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public long f871d2;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public int f872e2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public int f873f2;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    public int f874g2;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public int f875h2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public float f876i2;
    public v j2;
    public boolean k2;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public int f877l2;
    public h m2;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public j f878n2;

    public i(Context context, Handler handler, b0 b0Var) {
        super(2, 30.0f);
        this.f852I1 = 5000L;
        this.f853J1 = 50;
        Context applicationContext = context.getApplicationContext();
        this.f849C1 = applicationContext;
        this.f850G1 = new o(applicationContext);
        this.f851H1 = new u(handler, b0Var);
        this.f854K1 = "NVIDIA".equals(G.c);
        this.W1 = -9223372036854775807L;
        this.f873f2 = -1;
        this.f874g2 = -1;
        this.f876i2 = -1.0f;
        this.f861R1 = 1;
        this.f877l2 = 0;
        this.j2 = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0132  */
    /* JADX WARN: Code duplicated, block: B:104:0x013c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0140  */
    /* JADX WARN: Code duplicated, block: B:108:0x014a  */
    /* JADX WARN: Code duplicated, block: B:109:0x014e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0158  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0166  */
    /* JADX WARN: Code duplicated, block: B:117:0x016a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0174  */
    /* JADX WARN: Code duplicated, block: B:121:0x0178  */
    /* JADX WARN: Code duplicated, block: B:124:0x0182  */
    /* JADX WARN: Code duplicated, block: B:125:0x0186  */
    /* JADX WARN: Code duplicated, block: B:128:0x0190  */
    /* JADX WARN: Code duplicated, block: B:129:0x0194  */
    /* JADX WARN: Code duplicated, block: B:132:0x019e  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:141:0x01be  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:145:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:149:0x01da  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:160:0x0200  */
    /* JADX WARN: Code duplicated, block: B:161:0x0204  */
    /* JADX WARN: Code duplicated, block: B:164:0x020e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0212  */
    /* JADX WARN: Code duplicated, block: B:168:0x021c  */
    /* JADX WARN: Code duplicated, block: B:169:0x0220  */
    /* JADX WARN: Code duplicated, block: B:172:0x022a  */
    /* JADX WARN: Code duplicated, block: B:173:0x022e  */
    /* JADX WARN: Code duplicated, block: B:176:0x0238  */
    /* JADX WARN: Code duplicated, block: B:177:0x023c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0246  */
    /* JADX WARN: Code duplicated, block: B:181:0x024a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0254  */
    /* JADX WARN: Code duplicated, block: B:185:0x0258  */
    /* JADX WARN: Code duplicated, block: B:188:0x0262  */
    /* JADX WARN: Code duplicated, block: B:189:0x0266  */
    /* JADX WARN: Code duplicated, block: B:192:0x0270  */
    /* JADX WARN: Code duplicated, block: B:193:0x0274  */
    /* JADX WARN: Code duplicated, block: B:196:0x027e  */
    /* JADX WARN: Code duplicated, block: B:197:0x0282  */
    /* JADX WARN: Code duplicated, block: B:200:0x028c  */
    /* JADX WARN: Code duplicated, block: B:201:0x0290  */
    /* JADX WARN: Code duplicated, block: B:204:0x029a  */
    /* JADX WARN: Code duplicated, block: B:205:0x029e  */
    /* JADX WARN: Code duplicated, block: B:208:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:209:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:212:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:213:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:216:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:217:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:220:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:221:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:224:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:225:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:228:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:229:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:232:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:233:0x0300  */
    /* JADX WARN: Code duplicated, block: B:236:0x030a  */
    /* JADX WARN: Code duplicated, block: B:237:0x030e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0318  */
    /* JADX WARN: Code duplicated, block: B:241:0x031c  */
    /* JADX WARN: Code duplicated, block: B:244:0x0326  */
    /* JADX WARN: Code duplicated, block: B:245:0x032a  */
    /* JADX WARN: Code duplicated, block: B:248:0x0334  */
    /* JADX WARN: Code duplicated, block: B:249:0x0338  */
    /* JADX WARN: Code duplicated, block: B:252:0x0342  */
    /* JADX WARN: Code duplicated, block: B:253:0x0346  */
    /* JADX WARN: Code duplicated, block: B:256:0x0350  */
    /* JADX WARN: Code duplicated, block: B:257:0x0354  */
    /* JADX WARN: Code duplicated, block: B:260:0x035e  */
    /* JADX WARN: Code duplicated, block: B:261:0x0362  */
    /* JADX WARN: Code duplicated, block: B:264:0x036c  */
    /* JADX WARN: Code duplicated, block: B:265:0x0370  */
    /* JADX WARN: Code duplicated, block: B:268:0x037a  */
    /* JADX WARN: Code duplicated, block: B:269:0x037e  */
    /* JADX WARN: Code duplicated, block: B:272:0x0388  */
    /* JADX WARN: Code duplicated, block: B:273:0x038c  */
    /* JADX WARN: Code duplicated, block: B:276:0x0396  */
    /* JADX WARN: Code duplicated, block: B:277:0x039a  */
    /* JADX WARN: Code duplicated, block: B:280:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:281:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:284:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:285:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:288:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:289:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:292:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:293:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:296:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:297:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:300:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:301:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:304:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:305:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:308:0x0406  */
    /* JADX WARN: Code duplicated, block: B:309:0x040a  */
    /* JADX WARN: Code duplicated, block: B:312:0x0414  */
    /* JADX WARN: Code duplicated, block: B:313:0x0418  */
    /* JADX WARN: Code duplicated, block: B:316:0x0422  */
    /* JADX WARN: Code duplicated, block: B:317:0x0426  */
    /* JADX WARN: Code duplicated, block: B:320:0x0430  */
    /* JADX WARN: Code duplicated, block: B:321:0x0434  */
    /* JADX WARN: Code duplicated, block: B:324:0x043e  */
    /* JADX WARN: Code duplicated, block: B:325:0x0442  */
    /* JADX WARN: Code duplicated, block: B:328:0x044c  */
    /* JADX WARN: Code duplicated, block: B:329:0x0450  */
    /* JADX WARN: Code duplicated, block: B:332:0x045a  */
    /* JADX WARN: Code duplicated, block: B:333:0x045e  */
    /* JADX WARN: Code duplicated, block: B:336:0x0468  */
    /* JADX WARN: Code duplicated, block: B:337:0x046c  */
    /* JADX WARN: Code duplicated, block: B:340:0x0476  */
    /* JADX WARN: Code duplicated, block: B:341:0x047a  */
    /* JADX WARN: Code duplicated, block: B:344:0x0484  */
    /* JADX WARN: Code duplicated, block: B:345:0x0488  */
    /* JADX WARN: Code duplicated, block: B:348:0x0492  */
    /* JADX WARN: Code duplicated, block: B:349:0x0496  */
    /* JADX WARN: Code duplicated, block: B:352:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:353:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:356:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:357:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:360:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:361:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:364:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:365:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:368:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:369:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:372:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:373:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:376:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:377:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:380:0x0502  */
    /* JADX WARN: Code duplicated, block: B:381:0x0506  */
    /* JADX WARN: Code duplicated, block: B:384:0x0510  */
    /* JADX WARN: Code duplicated, block: B:385:0x0514  */
    /* JADX WARN: Code duplicated, block: B:388:0x051e  */
    /* JADX WARN: Code duplicated, block: B:389:0x0522  */
    /* JADX WARN: Code duplicated, block: B:392:0x052c  */
    /* JADX WARN: Code duplicated, block: B:393:0x0530  */
    /* JADX WARN: Code duplicated, block: B:396:0x053a  */
    /* JADX WARN: Code duplicated, block: B:397:0x053e  */
    /* JADX WARN: Code duplicated, block: B:400:0x0548  */
    /* JADX WARN: Code duplicated, block: B:401:0x054c  */
    /* JADX WARN: Code duplicated, block: B:404:0x0556  */
    /* JADX WARN: Code duplicated, block: B:405:0x055a  */
    /* JADX WARN: Code duplicated, block: B:408:0x0564  */
    /* JADX WARN: Code duplicated, block: B:409:0x0568  */
    /* JADX WARN: Code duplicated, block: B:412:0x0572  */
    /* JADX WARN: Code duplicated, block: B:413:0x0576  */
    /* JADX WARN: Code duplicated, block: B:416:0x0580  */
    /* JADX WARN: Code duplicated, block: B:417:0x0584  */
    /* JADX WARN: Code duplicated, block: B:420:0x058e  */
    /* JADX WARN: Code duplicated, block: B:421:0x0592  */
    /* JADX WARN: Code duplicated, block: B:424:0x059c  */
    /* JADX WARN: Code duplicated, block: B:425:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:428:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:429:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:432:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:433:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:436:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:437:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:440:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:441:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:444:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:445:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:448:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:449:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:452:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:453:0x0602  */
    /* JADX WARN: Code duplicated, block: B:456:0x060c  */
    /* JADX WARN: Code duplicated, block: B:457:0x0610  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:460:0x061a  */
    /* JADX WARN: Code duplicated, block: B:461:0x061e  */
    /* JADX WARN: Code duplicated, block: B:464:0x0628  */
    /* JADX WARN: Code duplicated, block: B:465:0x062c  */
    /* JADX WARN: Code duplicated, block: B:468:0x0636  */
    /* JADX WARN: Code duplicated, block: B:469:0x063a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:472:0x0644  */
    /* JADX WARN: Code duplicated, block: B:473:0x0648  */
    /* JADX WARN: Code duplicated, block: B:476:0x0652  */
    /* JADX WARN: Code duplicated, block: B:477:0x0656  */
    /* JADX WARN: Code duplicated, block: B:480:0x0660  */
    /* JADX WARN: Code duplicated, block: B:481:0x0664  */
    /* JADX WARN: Code duplicated, block: B:484:0x066e  */
    /* JADX WARN: Code duplicated, block: B:485:0x0672  */
    /* JADX WARN: Code duplicated, block: B:488:0x067c  */
    /* JADX WARN: Code duplicated, block: B:489:0x0680  */
    /* JADX WARN: Code duplicated, block: B:492:0x068a  */
    /* JADX WARN: Code duplicated, block: B:493:0x068e  */
    /* JADX WARN: Code duplicated, block: B:496:0x0698  */
    /* JADX WARN: Code duplicated, block: B:497:0x069c  */
    /* JADX WARN: Code duplicated, block: B:500:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:501:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:504:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:505:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:508:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:509:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:512:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:513:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:516:0x06db  */
    /* JADX WARN: Code duplicated, block: B:517:0x06df  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:520:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:521:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:524:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:525:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:528:0x0705  */
    /* JADX WARN: Code duplicated, block: B:529:0x0709  */
    /* JADX WARN: Code duplicated, block: B:532:0x0713  */
    /* JADX WARN: Code duplicated, block: B:533:0x0717  */
    /* JADX WARN: Code duplicated, block: B:536:0x0721  */
    /* JADX WARN: Code duplicated, block: B:537:0x0725  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092 A[Catch: all -> 0x0861, TRY_LEAVE, TryCatch #0 {all -> 0x0861, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x001e, B:633:0x085c, B:48:0x0083, B:53:0x0092, B:617:0x082d, B:636:0x0863), top: B:641:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:540:0x072f  */
    /* JADX WARN: Code duplicated, block: B:541:0x0733  */
    /* JADX WARN: Code duplicated, block: B:544:0x073d  */
    /* JADX WARN: Code duplicated, block: B:545:0x0741  */
    /* JADX WARN: Code duplicated, block: B:548:0x074b  */
    /* JADX WARN: Code duplicated, block: B:549:0x074f  */
    /* JADX WARN: Code duplicated, block: B:552:0x0759  */
    /* JADX WARN: Code duplicated, block: B:553:0x075d  */
    /* JADX WARN: Code duplicated, block: B:556:0x0767  */
    /* JADX WARN: Code duplicated, block: B:557:0x076b  */
    /* JADX WARN: Code duplicated, block: B:560:0x0775  */
    /* JADX WARN: Code duplicated, block: B:561:0x0779  */
    /* JADX WARN: Code duplicated, block: B:564:0x0783  */
    /* JADX WARN: Code duplicated, block: B:565:0x0787  */
    /* JADX WARN: Code duplicated, block: B:568:0x0791  */
    /* JADX WARN: Code duplicated, block: B:569:0x0795  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:572:0x079f  */
    /* JADX WARN: Code duplicated, block: B:573:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:576:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:577:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:580:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:581:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:584:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:585:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:588:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:589:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:592:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:595:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:596:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:599:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:600:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:603:0x0805  */
    /* JADX WARN: Code duplicated, block: B:604:0x0807  */
    /* JADX WARN: Code duplicated, block: B:607:0x0811  */
    /* JADX WARN: Code duplicated, block: B:608:0x0813  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:611:0x081d  */
    /* JADX WARN: Code duplicated, block: B:612:0x081f  */
    /* JADX WARN: Code duplicated, block: B:615:0x0829  */
    /* JADX WARN: Code duplicated, block: B:617:0x082d A[Catch: all -> 0x0861, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0861, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x001e, B:633:0x085c, B:48:0x0083, B:53:0x0092, B:617:0x082d, B:636:0x0863), top: B:641:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:620:0x0839  */
    /* JADX WARN: Code duplicated, block: B:621:0x083b  */
    /* JADX WARN: Code duplicated, block: B:624:0x0844  */
    /* JADX WARN: Code duplicated, block: B:627:0x084d  */
    /* JADX WARN: Code duplicated, block: B:628:0x084f  */
    /* JADX WARN: Code duplicated, block: B:631:0x0858  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:650:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:660:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:685:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:690:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:700:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:705:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:708:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:710:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:714:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:716:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:717:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:718:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:720:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:721:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:722:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:723:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:724:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:725:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:726:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:730:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:733:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:734:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:735:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:736:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:737:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:738:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:739:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:740:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:741:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:744:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:745:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:746:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:747:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:748:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:749:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:750:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:751:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:752:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:753:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:754:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:755:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:756:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:757:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:758:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:759:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:760:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:761:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:762:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:763:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:764:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:765:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:766:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:767:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:768:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:769:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00de  */
    /* JADX WARN: Code duplicated, block: B:770:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:771:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:772:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:773:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:774:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:775:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:776:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:777:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:778:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:779:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:780:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:781:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:782:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:783:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:784:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:785:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:786:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:787:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:788:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:789:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:790:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:791:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:792:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0105  */
    /* JADX WARN: Code duplicated, block: B:89:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x0112  */
    /* JADX WARN: Code duplicated, block: B:93:0x0116  */
    /* JADX WARN: Code duplicated, block: B:96:0x0120  */
    /* JADX WARN: Code duplicated, block: B:97:0x0124  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1067)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public static boolean o0(java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 3072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D4.i.o0(java.lang.String):boolean");
    }

    public static int p0(p030c4.c cVar, String str, int i3, int i10) {
        int iE;
        if (i3 != -1 && i10 != -1) {
            str.getClass();
            int i11 = 4;
            switch (str) {
                case "video/dolby-vision":
                case "video/avc":
                    String str2 = G.f577d;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(G.c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !cVar.f13989f)))) {
                        iE = G.e(i10, 16) * G.e(i3, 16) * 256;
                        i11 = 2;
                        return (iE * 3) / (i11 * 2);
                    }
                    break;
                case "video/3gpp":
                case "video/mp4v-es":
                case "video/x-vnd.on2.vp8":
                    iE = i3 * i10;
                    i11 = 2;
                    return (iE * 3) / (i11 * 2);
                case "video/hevc":
                case "video/x-vnd.on2.vp9":
                    iE = i3 * i10;
                    return (iE * 3) / (i11 * 2);
                default:
                    return -1;
            }
        }
        return -1;
    }

    public static List q0(p030c4.e eVar, C1155y c1155y, boolean z10, boolean z11) {
        Pair pairC;
        String str = c1155y.f20969l;
        if (str == null) {
            return Collections.EMPTY_LIST;
        }
        eVar.getClass();
        ArrayList arrayList = new ArrayList(p030c4.j.d(str, z10, z11));
        Collections.sort(arrayList, new F(new k(c1155y, 10), 1));
        if ("video/dolby-vision".equals(str) && (pairC = p030c4.j.c(c1155y)) != null) {
            int iIntValue = ((Integer) pairC.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                arrayList.addAll(p030c4.j.d("video/hevc", z10, z11));
            } else if (iIntValue == 512) {
                arrayList.addAll(p030c4.j.d("video/avc", z10, z11));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static int r0(p030c4.c cVar, C1155y c1155y) {
        int i3 = c1155y.f20970m;
        List list = c1155y.f20971n;
        if (i3 == -1) {
            return p0(cVar, c1155y.f20969l, c1155y.f20974q, c1155y.f20975r);
        }
        int size = list.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += ((byte[]) list.get(i10)).length;
        }
        return c1155y.f20970m + length;
    }

    @Override // p030c4.d
    public final MediaCodecDecoderException A(IllegalStateException illegalStateException, p030c4.c cVar) {
        return new MediaCodecVideoDecoderException(illegalStateException, cVar, this.f858O1);
    }

    public final void A0(long j) {
        this.f14029k1.getClass();
        this.f871d2 += j;
        this.f872e2++;
    }

    @Override // p030c4.d
    public final boolean I() {
        return this.k2 && G.f575a < 23;
    }

    @Override // p030c4.d
    public final float J(float f10, C1155y[] c1155yArr) {
        float fMax = -1.0f;
        for (C1155y c1155y : c1155yArr) {
            float f11 = c1155y.f20976s;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f10;
    }

    @Override // p030c4.d
    public final List K(p030c4.e eVar, C1155y c1155y, boolean z10) {
        return q0(eVar, c1155y, z10, this.k2);
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0181  */
    @Override // p030c4.d
    public final D1.e M(p030c4.c cVar, C1155y c1155y, MediaCrypto mediaCrypto, float f10) {
        b bVar;
        int iMax;
        g gVar;
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Point point2;
        byte b10;
        boolean z10;
        Pair pairC;
        int iP0;
        i iVar = this;
        d dVar = iVar.f859P1;
        if (dVar != null && dVar.f829a != cVar.f13989f) {
            dVar.release();
            iVar.f859P1 = null;
        }
        String str = cVar.c;
        C1155y[] c1155yArr = iVar.f20751g;
        c1155yArr.getClass();
        int i3 = c1155y.f20974q;
        float f11 = c1155y.f20976s;
        int i10 = c1155y.f20975r;
        String str2 = c1155y.f20969l;
        b bVar2 = c1155y.x;
        int iR0 = r0(cVar, c1155y);
        if (c1155yArr.length == 1) {
            if (iR0 != -1 && (iP0 = p0(cVar, str2, i3, i10)) != -1) {
                iR0 = Math.min((int) (iR0 * 1.5f), iP0);
            }
            gVar = new g(i3, i10, iR0);
            i10 = i10;
            bVar = bVar2;
        } else {
            int length = c1155yArr.length;
            int iMax2 = i3;
            int iMax3 = i10;
            int i11 = 0;
            boolean z11 = false;
            while (i11 < length) {
                C1155y c1155y2 = c1155yArr[i11];
                C1155y[] c1155yArr2 = c1155yArr;
                if (bVar2 != null && c1155y2.x == null) {
                    C1154x c1154xA = c1155y2.a();
                    c1154xA.w = bVar2;
                    c1155y2 = new C1155y(c1154xA);
                }
                O3.d dVarB = cVar.b(c1155y, c1155y2);
                int i12 = length;
                int i13 = c1155y2.f20975r;
                if (dVarB.f3882d != 0) {
                    int i14 = c1155y2.f20974q;
                    b10 = -1;
                    z11 |= i14 == -1 || i13 == -1;
                    iMax2 = Math.max(iMax2, i14);
                    iMax3 = Math.max(iMax3, i13);
                    iR0 = Math.max(iR0, r0(cVar, c1155y2));
                } else {
                    b10 = -1;
                }
                i11++;
                c1155yArr = c1155yArr2;
                length = i12;
            }
            int i15 = iMax3;
            if (z11) {
                StringBuilder sb2 = new StringBuilder(66);
                sb2.append("Resolutions unknown. Codec max resolution: ");
                sb2.append(iMax2);
                sb2.append("x");
                sb2.append(i15);
                Log.w("MediaCodecVideoRenderer", sb2.toString());
                boolean z12 = i10 > i3;
                boolean z13 = z12;
                int i16 = z12 ? i10 : i3;
                if (!z13) {
                    i3 = i10;
                }
                float f12 = i3 / i16;
                bVar = bVar2;
                int i17 = 0;
                while (true) {
                    if (i17 < 9) {
                        int i18 = f846o2[i17];
                        int i19 = i17;
                        int i20 = (int) (i18 * f12);
                        if (i18 > i16 && i20 > i3) {
                            int i21 = i16;
                            int i22 = i3;
                            if (G.f575a >= 21) {
                                int i23 = z13 ? i20 : i18;
                                if (!z13) {
                                    i18 = i20;
                                }
                                MediaCodecInfo.CodecCapabilities codecCapabilities = cVar.f13987d;
                                if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                                    point2 = null;
                                } else {
                                    int widthAlignment = videoCapabilities.getWidthAlignment();
                                    int heightAlignment = videoCapabilities.getHeightAlignment();
                                    point2 = new Point(G.e(i23, widthAlignment) * widthAlignment, G.e(i18, heightAlignment) * heightAlignment);
                                }
                                if (cVar.e(point2.x, point2.y, f11)) {
                                    point = point2;
                                } else {
                                    i17 = i19 + 1;
                                    i16 = i21;
                                    i3 = i22;
                                    i10 = i10;
                                }
                            } else {
                                i10 = i10;
                                try {
                                    int iE = G.e(i18, 16) * 16;
                                    int iE2 = G.e(i20, 16) * 16;
                                    if (iE * iE2 <= p030c4.j.h()) {
                                        int i24 = z13 ? iE2 : iE;
                                        if (!z13) {
                                            iE = iE2;
                                        }
                                        point = new Point(i24, iE);
                                    } else {
                                        i17 = i19 + 1;
                                        i16 = i21;
                                        i3 = i22;
                                        i10 = i10;
                                    }
                                } catch (MediaCodecUtil$DecoderQueryException unused) {
                                    point = null;
                                }
                            }
                        }
                        if (point != null) {
                            iMax2 = Math.max(iMax2, point.x);
                            iMax = Math.max(i15, point.y);
                            iR0 = Math.max(iR0, p0(cVar, str2, iMax2, iMax));
                            StringBuilder sb3 = new StringBuilder(57);
                            sb3.append("Codec max resolution adjusted to: ");
                            sb3.append(iMax2);
                            sb3.append("x");
                            sb3.append(iMax);
                            Log.w("MediaCodecVideoRenderer", sb3.toString());
                        }
                        gVar = new g(iMax2, iMax, iR0);
                        iVar = this;
                    }
                    i10 = i10;
                    point = null;
                    if (point != null) {
                        iMax2 = Math.max(iMax2, point.x);
                        iMax = Math.max(i15, point.y);
                        iR0 = Math.max(iR0, p0(cVar, str2, iMax2, iMax));
                        StringBuilder sb4 = new StringBuilder(57);
                        sb4.append("Codec max resolution adjusted to: ");
                        sb4.append(iMax2);
                        sb4.append("x");
                        sb4.append(iMax);
                        Log.w("MediaCodecVideoRenderer", sb4.toString());
                    }
                    gVar = new g(iMax2, iMax, iR0);
                    iVar = this;
                }
            } else {
                i10 = i10;
                bVar = bVar2;
            }
            iMax = i15;
            gVar = new g(iMax2, iMax, iR0);
            iVar = this;
        }
        iVar.f855L1 = gVar;
        int i25 = iVar.k2 ? iVar.f877l2 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", c1155y.f20974q);
        mediaFormat.setInteger("height", i10);
        AbstractC0166a.u(mediaFormat, c1155y.f20971n);
        if (f11 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f11);
        }
        AbstractC0166a.s(mediaFormat, "rotation-degrees", c1155y.f20977t);
        if (bVar != null) {
            b bVar3 = bVar;
            AbstractC0166a.s(mediaFormat, "color-transfer", bVar3.c);
            AbstractC0166a.s(mediaFormat, "color-standard", bVar3.f819a);
            AbstractC0166a.s(mediaFormat, "color-range", bVar3.f820b);
            byte[] bArr = bVar3.f821d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(str2) && (pairC = p030c4.j.c(c1155y)) != null) {
            AbstractC0166a.s(mediaFormat, "profile", ((Integer) pairC.first).intValue());
        }
        mediaFormat.setInteger("max-width", gVar.f842a);
        mediaFormat.setInteger("max-height", gVar.f843b);
        AbstractC0166a.s(mediaFormat, "max-input-size", gVar.c);
        if (G.f575a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (iVar.f854K1) {
            z10 = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z10 = true;
        }
        if (i25 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z10);
            mediaFormat.setInteger("audio-session-id", i25);
        }
        if (iVar.f858O1 == null) {
            if (!x0(cVar)) {
                throw new IllegalStateException();
            }
            if (iVar.f859P1 == null) {
                iVar.f859P1 = d.c(iVar.f849C1, cVar.f13989f);
            }
            iVar.f858O1 = iVar.f859P1;
        }
        return new D1.e(cVar, mediaFormat, iVar.f858O1, mediaCrypto, 10);
    }

    @Override // p030c4.d
    public final void N(O3.c cVar) {
        if (this.f857N1) {
            ByteBuffer byteBuffer = cVar.f3878g;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4 && b12 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    x xVar = this.f13999H;
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    xVar.D(bundle);
                }
            }
        }
    }

    @Override // p030c4.d
    public final void R(Exception exc) {
        AbstractC0166a.l("MediaCodecVideoRenderer", "Video codec error", exc);
        u uVar = this.f851H1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new A0.a(4, uVar, exc));
        }
    }

    @Override // p030c4.d
    public final void S(long j, long j2, String str) {
        String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        u uVar = this.f851H1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            str2 = str;
            handler.post(new s(uVar, str2, j, j2, 0));
        } else {
            str2 = str;
        }
        this.f856M1 = o0(str2);
        p030c4.c cVar = this.f14006O;
        cVar.getClass();
        boolean z10 = false;
        if (G.f575a >= 29 && "video/x-vnd.on2.vp9".equals(cVar.f13986b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = cVar.f13987d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    z10 = true;
                    break;
                }
            }
        }
        this.f857N1 = z10;
        if (G.f575a < 23 || !this.k2) {
            return;
        }
        x xVar = this.f13999H;
        xVar.getClass();
        this.m2 = new h(this, xVar);
    }

    @Override // p030c4.d
    public final void T(String str) {
        u uVar = this.f851H1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new A0.a(uVar, str, 3));
        }
    }

    @Override // p030c4.d
    public final O3.d U(y yVar) {
        O3.d dVarU = super.U(yVar);
        C1155y c1155y = (C1155y) yVar.c;
        u uVar = this.f851H1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new t(0, uVar, c1155y, dVarU));
        }
        return dVarU;
    }

    @Override // p030c4.d
    public final void V(C1155y c1155y, MediaFormat mediaFormat) {
        x xVar = this.f13999H;
        if (xVar != null) {
            xVar.E(this.f861R1);
        }
        if (this.k2) {
            this.f873f2 = c1155y.f20974q;
            this.f874g2 = c1155y.f20975r;
        } else {
            mediaFormat.getClass();
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f873f2 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f874g2 = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f10 = c1155y.f20978u;
        int i3 = c1155y.f20977t;
        this.f876i2 = f10;
        if (G.f575a < 21) {
            this.f875h2 = i3;
        } else if (i3 == 90 || i3 == 270) {
            int i10 = this.f873f2;
            this.f873f2 = this.f874g2;
            this.f874g2 = i10;
            this.f876i2 = 1.0f / f10;
        }
        float f11 = c1155y.f20976s;
        o oVar = this.f850G1;
        oVar.f891f = f11;
        f fVar = oVar.f887a;
        fVar.f838a.c();
        fVar.f839b.c();
        fVar.c = false;
        fVar.f840d = -9223372036854775807L;
        fVar.f841e = 0;
        oVar.b();
    }

    @Override // p030c4.d
    public final void W(long j) {
        super.W(j);
        if (this.k2) {
            return;
        }
        this.a2--;
    }

    @Override // p030c4.d
    public final void X() {
        n0();
    }

    @Override // p030c4.d
    public final void Y(O3.c cVar) {
        boolean z10 = this.k2;
        if (!z10) {
            this.a2++;
        }
        if (G.f575a >= 23 || !z10) {
            return;
        }
        long j = cVar.f3877f;
        m0(j);
        u0();
        this.f14029k1.getClass();
        t0();
        W(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.media.MediaCodec] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r7v9, types: [D4.d] */
    @Override // com.google.android.exoplayer2.AbstractC1135d, com.google.android.exoplayer2.V
    public final void a(int i3, Object obj) {
        ?? C9;
        Handler handler;
        Handler handler2;
        Surface surface;
        int iIntValue;
        if (i3 != 1) {
            if (i3 == 4) {
                int iIntValue2 = ((Integer) obj).intValue();
                this.f861R1 = iIntValue2;
                x xVar = this.f13999H;
                if (xVar != null) {
                    xVar.E(iIntValue2);
                    return;
                }
                return;
            }
            if (i3 == 6) {
                this.f878n2 = (j) obj;
                return;
            }
            if (i3 == 102 && this.f877l2 != (iIntValue = ((Integer) obj).intValue())) {
                this.f877l2 = iIntValue;
                if (this.k2) {
                    c0();
                    return;
                }
                return;
            }
            return;
        }
        if (obj instanceof Surface) {
            surface = (Surface) obj;
        } else {
            C9 = 0;
        }
        if (C9 == 0) {
            d dVar = this.f859P1;
            if (dVar != null) {
                C9 = surface;
                C9 = dVar;
            } else {
                p030c4.c cVar = this.f14006O;
                if (cVar != null && x0(cVar)) {
                    C9 = surface;
                    C9 = d.c(this.f849C1, cVar.f13989f);
                    this.f859P1 = C9;
                }
            }
        }
        C9 = surface;
        C9 = surface;
        C9 = surface;
        Surface surface2 = this.f858O1;
        u uVar = this.f851H1;
        if (surface2 == C9) {
            if (C9 == 0 || C9 == this.f859P1) {
                return;
            }
            v vVar = this.j2;
            if (vVar != null && (handler = uVar.f914a) != null) {
                handler.post(new A0.a(2, uVar, vVar));
            }
            if (this.f860Q1) {
                Surface surface3 = this.f858O1;
                Handler handler3 = uVar.f914a;
                if (handler3 != null) {
                    handler3.post(new q(uVar, surface3, SystemClock.elapsedRealtime()));
                    return;
                }
                return;
            }
            return;
        }
        this.f858O1 = C9;
        o oVar = this.f850G1;
        oVar.getClass();
        ?? r3 = C9 instanceof d ? 0 : C9;
        if (oVar.f890e != r3) {
            oVar.a();
            oVar.f890e = r3;
            oVar.c(true);
        }
        this.f860Q1 = false;
        int i10 = this.f20749e;
        x xVar2 = this.f13999H;
        if (xVar2 != null) {
            if (G.f575a < 23 || C9 == 0 || this.f856M1) {
                c0();
                P();
            } else {
                ((MediaCodec) xVar2.f22065b).setOutputSurface(C9);
            }
        }
        if (C9 == 0 || C9 == this.f859P1) {
            this.j2 = null;
            n0();
            return;
        }
        v vVar2 = this.j2;
        if (vVar2 != null && (handler2 = uVar.f914a) != null) {
            handler2.post(new A0.a(2, uVar, vVar2));
        }
        n0();
        if (i10 == 2) {
            long j = this.f852I1;
            this.W1 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r10v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v3 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v7 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v8 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v9 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v10 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v11 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v15 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v16 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v3 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v6 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v8 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v9 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r30v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 'this'  ??, new type: D4.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r33v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r40v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v3 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r40v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r40v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v5 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v18 ??, new type: D4.j
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v22 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v24 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v25 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v26 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v5 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v6 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v7 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v8 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v13 ??, new type: D4.j
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v15 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v16 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v12 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v13 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v14 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v15 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v16 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v10 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v13 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r30v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 'this'  ??, new type: D4.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r33v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // p030c4.d
    public final boolean a0(long r31, long r33, com.google.common.reflect.x r35, java.nio.ByteBuffer r36, int r37, int r38, int r39, long r40, boolean r42, boolean r43, com.google.android.exoplayer2.C1155y r44) {
        /*
            Method dump skipped, instruction units count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D4.i.a0(long, long, com.google.common.reflect.x, java.nio.ByteBuffer, int, int, int, long, boolean, boolean, com.google.android.exoplayer2.y):boolean");
    }

    @Override // p030c4.d
    public final void e0() {
        super.e0();
        this.a2 = 0;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final String g() {
        return "MediaCodecVideoRenderer";
    }

    @Override // p030c4.d
    public final boolean h0(p030c4.c cVar) {
        return this.f858O1 != null || x0(cVar);
    }

    @Override // p030c4.d, com.google.android.exoplayer2.AbstractC1135d
    public final boolean j() {
        d dVar;
        if (super.j() && (this.f862S1 || (((dVar = this.f859P1) != null && this.f858O1 == dVar) || this.f13999H == null || this.k2))) {
            this.W1 = -9223372036854775807L;
            return true;
        }
        if (this.W1 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.W1) {
            return true;
        }
        this.W1 = -9223372036854775807L;
        return false;
    }

    @Override // p030c4.d
    public final int j0(p030c4.e eVar, C1155y c1155y) {
        int i3 = 0;
        if (!PictureMimeType.MIME_TYPE_PREFIX_VIDEO.equals(C4.q.d(c1155y.f20969l))) {
            return 0;
        }
        boolean z10 = c1155y.f20972o != null;
        List listQ0 = q0(eVar, c1155y, z10, false);
        if (z10 && listQ0.isEmpty()) {
            listQ0 = q0(eVar, c1155y, false, false);
        }
        if (listQ0.isEmpty()) {
            return 1;
        }
        Class cls = c1155y.f20959E;
        if (cls != null && !Q3.k.class.equals(cls)) {
            return 2;
        }
        p030c4.c cVar = (p030c4.c) listQ0.get(0);
        boolean zC = cVar.c(c1155y);
        int i10 = cVar.d(c1155y) ? 16 : 8;
        if (zC) {
            List listQ1 = q0(eVar, c1155y, z10, true);
            if (!listQ1.isEmpty()) {
                p030c4.c cVar2 = (p030c4.c) listQ1.get(0);
                if (cVar2.c(c1155y) && cVar2.d(c1155y)) {
                    i3 = 32;
                }
            }
        }
        return (zC ? 4 : 3) | i10 | i3;
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void k() {
        A3.e eVar;
        u uVar = this.f851H1;
        this.j2 = null;
        n0();
        this.f860Q1 = false;
        o oVar = this.f850G1;
        l lVar = oVar.f888b;
        if (lVar != null) {
            lVar.b();
            n nVar = oVar.c;
            nVar.getClass();
            nVar.f885b.sendEmptyMessage(2);
        }
        this.m2 = null;
        try {
            this.f14053y = null;
            this.f14040p1 = -9223372036854775807L;
            this.v1 = -9223372036854775807L;
            this.x1 = 0;
            G();
            eVar = this.f14029k1;
            uVar.getClass();
            synchronized (eVar) {
            }
        } finally {
            eVar = this.f14029k1;
            uVar.getClass();
            synchronized (eVar) {
                Handler handler = uVar.f914a;
                if (handler != null) {
                    handler.post(new r(uVar, eVar, 0));
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void l(boolean z10, boolean z11) {
        this.f14029k1 = new A3.e(3);
        Y y6 = this.c;
        y6.getClass();
        boolean z12 = y6.f20718a;
        AbstractC0166a.i((z12 && this.f877l2 == 0) ? false : true);
        if (this.k2 != z12) {
            this.k2 = z12;
            c0();
        }
        A3.e eVar = this.f14029k1;
        u uVar = this.f851H1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new r(uVar, eVar, 1));
        }
        o oVar = this.f850G1;
        l lVar = oVar.f888b;
        if (lVar != null) {
            n nVar = oVar.c;
            nVar.getClass();
            nVar.f885b.sendEmptyMessage(1);
            lVar.a(new k(oVar, 0));
        }
        this.f863T1 = z11;
        this.f864U1 = false;
    }

    @Override // p030c4.d, com.google.android.exoplayer2.AbstractC1135d
    public final void m(long j, boolean z10) {
        super.m(j, z10);
        n0();
        o oVar = this.f850G1;
        oVar.f895l = 0L;
        oVar.f898o = -1L;
        oVar.f896m = -1L;
        this.f869b2 = -9223372036854775807L;
        this.f865V1 = -9223372036854775807L;
        this.f868Z1 = 0;
        if (!z10) {
            this.W1 = -9223372036854775807L;
        } else {
            long j2 = this.f852I1;
            this.W1 = j2 > 0 ? SystemClock.elapsedRealtime() + j2 : -9223372036854775807L;
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void n() {
        try {
            try {
                B();
                c0();
                org.bouncycastle.jcajce.util.a aVar = this.f13993B;
                if (aVar != null) {
                    aVar.M(null);
                }
                this.f13993B = null;
                d dVar = this.f859P1;
                if (dVar != null) {
                    if (this.f858O1 == dVar) {
                        this.f858O1 = null;
                    }
                    dVar.release();
                    this.f859P1 = null;
                }
            } catch (Throwable th) {
                org.bouncycastle.jcajce.util.a aVar2 = this.f13993B;
                if (aVar2 != null) {
                    aVar2.M(null);
                }
                this.f13993B = null;
                throw th;
            }
        } catch (Throwable th2) {
            d dVar2 = this.f859P1;
            if (dVar2 != null) {
                if (this.f858O1 == dVar2) {
                    this.f858O1 = null;
                }
                dVar2.release();
                this.f859P1 = null;
            }
            throw th2;
        }
    }

    public final void n0() {
        x xVar;
        this.f862S1 = false;
        if (G.f575a < 23 || !this.k2 || (xVar = this.f13999H) == null) {
            return;
        }
        this.m2 = new h(this, xVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void o() {
        this.f867Y1 = 0;
        this.f866X1 = SystemClock.elapsedRealtime();
        this.f870c2 = SystemClock.elapsedRealtime() * 1000;
        this.f871d2 = 0L;
        this.f872e2 = 0;
        o oVar = this.f850G1;
        oVar.f889d = true;
        oVar.f895l = 0L;
        oVar.f898o = -1L;
        oVar.f896m = -1L;
        oVar.c(false);
    }

    @Override // com.google.android.exoplayer2.AbstractC1135d
    public final void p() {
        this.W1 = -9223372036854775807L;
        s0();
        int i3 = this.f872e2;
        if (i3 != 0) {
            long j = this.f871d2;
            u uVar = this.f851H1;
            Handler handler = uVar.f914a;
            if (handler != null) {
                handler.post(new p(uVar, j, i3));
            }
            this.f871d2 = 0L;
            this.f872e2 = 0;
        }
        o oVar = this.f850G1;
        oVar.f889d = false;
        oVar.a();
    }

    public final void s0() {
        if (this.f867Y1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.f866X1;
            int i3 = this.f867Y1;
            u uVar = this.f851H1;
            Handler handler = uVar.f914a;
            if (handler != null) {
                handler.post(new p(uVar, i3, j));
            }
            this.f867Y1 = 0;
            this.f866X1 = jElapsedRealtime;
        }
    }

    public final void t0() {
        this.f864U1 = true;
        if (this.f862S1) {
            return;
        }
        this.f862S1 = true;
        Surface surface = this.f858O1;
        u uVar = this.f851H1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new q(uVar, surface, SystemClock.elapsedRealtime()));
        }
        this.f860Q1 = true;
    }

    public final void u0() {
        int i3 = this.f873f2;
        if (i3 == -1 && this.f874g2 == -1) {
            return;
        }
        v vVar = this.j2;
        if (vVar != null && vVar.f916a == i3 && vVar.f917b == this.f874g2 && vVar.c == this.f875h2 && vVar.f918d == this.f876i2) {
            return;
        }
        v vVar2 = new v(i3, this.f874g2, this.f875h2, this.f876i2);
        this.j2 = vVar2;
        u uVar = this.f851H1;
        Handler handler = uVar.f914a;
        if (handler != null) {
            handler.post(new A0.a(2, uVar, vVar2));
        }
    }

    @Override // p030c4.d, com.google.android.exoplayer2.AbstractC1135d
    public final void v(float f10, float f11) {
        super.v(f10, f11);
        o oVar = this.f850G1;
        oVar.f894i = f10;
        oVar.f895l = 0L;
        oVar.f898o = -1L;
        oVar.f896m = -1L;
        oVar.c(false);
    }

    public final void v0(x xVar, int i3) {
        u0();
        AbstractC0166a.c("releaseOutputBuffer");
        xVar.C(i3, true);
        AbstractC0166a.m();
        this.f870c2 = SystemClock.elapsedRealtime() * 1000;
        this.f14029k1.getClass();
        this.f868Z1 = 0;
        t0();
    }

    public final void w0(x xVar, int i3, long j) {
        u0();
        AbstractC0166a.c("releaseOutputBuffer");
        ((MediaCodec) xVar.f22065b).releaseOutputBuffer(i3, j);
        AbstractC0166a.m();
        this.f870c2 = SystemClock.elapsedRealtime() * 1000;
        this.f14029k1.getClass();
        this.f868Z1 = 0;
        t0();
    }

    public final boolean x0(p030c4.c cVar) {
        if (G.f575a < 23 || this.k2 || o0(cVar.f13985a)) {
            return false;
        }
        return !cVar.f13989f || d.b(this.f849C1);
    }

    public final void y0(x xVar, int i3) {
        AbstractC0166a.c("skipVideoBuffer");
        xVar.C(i3, false);
        AbstractC0166a.m();
        this.f14029k1.getClass();
    }

    @Override // p030c4.d
    public final O3.d z(p030c4.c cVar, C1155y c1155y, C1155y c1155y2) {
        O3.d dVarB = cVar.b(c1155y, c1155y2);
        int i3 = dVarB.f3883e;
        int i10 = c1155y2.f20974q;
        g gVar = this.f855L1;
        if (i10 > gVar.f842a || c1155y2.f20975r > gVar.f843b) {
            i3 |= 256;
        }
        if (r0(cVar, c1155y2) > this.f855L1.c) {
            i3 |= 64;
        }
        int i11 = i3;
        return new O3.d(cVar.f13985a, c1155y, c1155y2, i11 != 0 ? 0 : dVarB.f3882d, i11);
    }

    public final void z0(int i3) {
        A3.e eVar = this.f14029k1;
        eVar.getClass();
        this.f867Y1 += i3;
        int i10 = this.f868Z1 + i3;
        this.f868Z1 = i10;
        eVar.f55b = Math.max(i10, eVar.f55b);
        int i11 = this.f853J1;
        if (i11 <= 0 || this.f867Y1 < i11) {
            return;
        }
        s0();
    }
}
