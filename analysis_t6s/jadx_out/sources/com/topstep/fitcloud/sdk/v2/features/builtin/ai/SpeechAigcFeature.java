package com.topstep.fitcloud.sdk.v2.features.builtin.ai;

import C4.C0171f;
import Nb.AbstractC0241a;
import Nb.y;
import Q3.l;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.net.Uri;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.exoplayer2.P;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.j;
import com.realsil.sdk.bbpro.params.Mmi;
import com.swmansion.rnscreens.Y;
import com.topstep.fitcloud.sdk.apis.ability.spec.FcAiErrorCode;
import com.topstep.fitcloud.sdk.apis.ability.spec.FcAiErrorType;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuType;
import com.topstep.fitcloud.sdk.v2.utils.dial.DialDrawer$Position;
import com.topstep.fitcloud.sdk.v2.utils.dial.DialDrawer$ScaleType;
import com.topstep.opus.tool.OpusDecoder;
import com.ugreen.iot.R;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.StringUtil;
import io.reactivex.rxjava3.internal.observers.CallbackCompletableObserver;
import io.reactivex.rxjava3.internal.operators.observable.C;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.text.q;
import p045d6.x;
import p080g.a;
import p210q8.i;
import p235s8.g;
import p256u8.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u0092\u00012\u00020\u0001:\u0002\u0093\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ=\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\r2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\r2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b!\u0010 J\u0015\u0010$\u001a\u00020\r2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b(\u0010'J\u001d\u0010+\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0019¢\u0006\u0004\b.\u0010'J!\u00102\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u00192\n\b\u0002\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\r¢\u0006\u0004\b4\u0010\u0018JC\u00108\u001a\u00020\r2\u0006\u00105\u001a\u00020\u00192\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\f2\u0018\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r06¢\u0006\u0004\b8\u00109JC\u0010;\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\f2\u0018\u0010:\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r06¢\u0006\u0004\b;\u00109J%\u0010@\u001a\u00020\r2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020)2\u0006\u0010?\u001a\u00020\u0019¢\u0006\u0004\b@\u0010AJ\u001b\u0010D\u001a\u00020\n*\u0002002\b\b\u0002\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\rH\u0003¢\u0006\u0004\bF\u0010\u0018J\u000f\u0010G\u001a\u00020\rH\u0002¢\u0006\u0004\bG\u0010\u0018J!\u0010J\u001a\u00020\r2\u0006\u0010H\u001a\u0002002\b\b\u0002\u0010I\u001a\u00020\nH\u0003¢\u0006\u0004\bJ\u0010KJ?\u0010J\u001a\u00020\r2\u0006\u0010H\u001a\u0002002\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\bJ\u0010OJ+\u0010Q\u001a\u00020\r2\u0006\u0010H\u001a\u0002002\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\rH\u0002¢\u0006\u0004\bS\u0010\u0018J\u000f\u0010T\u001a\u00020\rH\u0002¢\u0006\u0004\bT\u0010\u0018J\u0017\u0010V\u001a\u00020U2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bV\u0010WJ\u001f\u0010X\u001a\u00020U2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020U2\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b\\\u0010]J=\u0010_\u001a\u00020\r2\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\f2\u0018\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r06H\u0002¢\u0006\u0004\b_\u0010`J!\u0010b\u001a\u0004\u0018\u0001002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bb\u0010cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u001c\u0010l\u001a\b\u0012\u0004\u0012\u00020k0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010o\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u001c\u0010q\u001a\b\u0012\u0004\u0012\u00020k0j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010mR\u0018\u0010r\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010u\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010x\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010z\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010}R\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0018\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010\u0085\u0001\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010yR\u0016\u0010\u0086\u0001\u001a\u00020w8\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010yR\u0019\u0010\u0087\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0018\u0010\u008e\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010}R'\u0010\u008f\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R'\u0010\u0091\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0090\u0001¨\u0006\u0094\u0001"}, d2 = {"Lcom/topstep/fitcloud/sdk/v2/features/builtin/ai/SpeechAigcFeature;", "", "Landroid/content/Context;", j.al, "Lc8/e;", "connector", "Ls8/c;", "configFeature", "<init>", "(Landroid/content/Context;Lc8/e;Ls8/c;)V", "", "isAutoSendDevice", "Lkotlin/Function1;", "Lkotlin/m;", "initResult", "", "errorCodeCallback", "initAi", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/topstep/fitcloud/sdk/v2/features/builtin/ai/SpeechAigcFeature;", "LC8/e;", "shape", "setShape", "(LC8/e;)V", "release", "()V", "", "text", "chatResult", "chatTTS", "getAnswer", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "setChatResult", "(Lkotlin/jvm/functions/Function1;)V", "setChatTTs", "Lg8/a;", "callback", "setAiCallback", "(Lg8/a;)V", "sendChatQuestionToDevice", "(Ljava/lang/String;)V", "sendChatAnswerToDevice", "Lcom/topstep/fitcloud/sdk/apis/ability/spec/FcAiErrorCode;", AUserTrack.UTKEY_ERROR_CODE, "sendTextUseGenerateAigc", "(Ljava/lang/String;Lcom/topstep/fitcloud/sdk/apis/ability/spec/FcAiErrorCode;)V", "path", "sendAiImageToDevice", "imagePath", "Ljava/io/File;", "baseDialFile", "startOtaAiDial", "(Ljava/lang/String;Ljava/io/File;)V", "removeAiCallback", "pcmPath", "Lkotlin/Function2;", "fail", "asrByPcmFilePath", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "failCallback", "generateAiImageByText", "Lcom/topstep/fitcloud/sdk/apis/ability/spec/FcAiErrorType;", "type", "fcAiErrorCode", "msg", "sendErrorMsgToDevice", "(Lcom/topstep/fitcloud/sdk/apis/ability/spec/FcAiErrorType;Lcom/topstep/fitcloud/sdk/apis/ability/spec/FcAiErrorCode;Ljava/lang/String;)V", "", "minSizeBytes", "isValidBin", "(Ljava/io/File;J)Z", "startRecordAudio", "startConsumeQueue", "binFile", "otaImage", "startOta", "(Ljava/io/File;Z)V", ReactProgressBarViewManager.PROP_PROGRESS, "", az.aH, "(Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "otaExecute", "generateDial", "(Ljava/io/File;Lkotlin/jvm/functions/Function1;)V", "setOpusFile", "stopTransfer", "LNb/a;", "sendAsrResultText", "(Ljava/lang/String;)LNb/a;", "sendAsrResultTextTitan", "(Ljava/lang/String;Lcom/topstep/fitcloud/sdk/apis/ability/spec/FcAiErrorCode;)LNb/a;", "", "byte", "sendGenerateImageResult", "(B)LNb/a;", "execute", "setPcmFile", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "assetFileName", "copyAssetToInternalStorage", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "Landroid/content/Context;", "Lc8/e;", "Ls8/c;", "Ls8/g;", "fcOpusFeature", "Ls8/g;", "", "", "opusDatas", "Ljava/util/List;", "Lcom/topstep/opus/tool/OpusDecoder;", "opusDecoder", "Lcom/topstep/opus/tool/OpusDecoder;", "pcmDatas", "targetBitmapFile", "Ljava/io/File;", "Landroid/graphics/Bitmap;", "targetBitmap", "Landroid/graphics/Bitmap;", "Lio/reactivex/rxjava3/disposables/b;", "progressDisposable", "Lio/reactivex/rxjava3/disposables/b;", "aiCallback", "Lg8/a;", "aigcWidth", "I", "aigcHeight", "Ljava/lang/Thread;", "consumeThread", "Ljava/lang/Thread;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isConsuming", "Ljava/util/concurrent/atomic/AtomicBoolean;", "opusObserverDisposable", "messageDisposable", "autoSendDevice", "Z", "currentShape", "LC8/e;", "LC8/b;", "pushInfo", "LC8/b;", "connectionId", "chatResultExecutor", "Lkotlin/jvm/functions/Function1;", "chatTTSExecutor", "Companion", "u8/d", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public final class SpeechAigcFeature {
    public static final p256u8.d Companion = new p256u8.d();
    private static final String TAG = "SpeechAigcFeature";
    private g8.a aiCallback;
    private int aigcHeight;
    private int aigcWidth;
    private boolean autoSendDevice;
    private Function1 chatResultExecutor;
    private Function1 chatTTSExecutor;
    private final p235s8.c configFeature;
    private int connectionId;
    private final p034c8.e connector;
    private Thread consumeThread;
    private final Context context;
    private C8.e currentShape;
    private g fcOpusFeature;
    private final AtomicBoolean isConsuming;

    @SuppressLint({"CheckResult"})
    private final io.reactivex.rxjava3.disposables.b messageDisposable;
    private List<byte[]> opusDatas;
    private OpusDecoder opusDecoder;
    private io.reactivex.rxjava3.disposables.b opusObserverDisposable;
    private List<byte[]> pcmDatas;
    private io.reactivex.rxjava3.disposables.b progressDisposable;
    private C8.b pushInfo;
    private Bitmap targetBitmap;
    private File targetBitmapFile;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class c extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f26879a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1 function1) {
            super(1);
            this.f26879a = function1;
        }

        public final void a(List<Pair<String, String>> list) {
            h.g(list, "list");
            this.f26879a.invoke(list.get(0).getSecond());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return m.f33901a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class d extends Lambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f26880a = new d();

        public d() {
            super(2);
        }

        public final void a(int i3, String str) {
            h.g(str, "<anonymous parameter 1>");
        }

        @Override // kotlin.jvm.functions.Function2
        public Object invoke(Object obj, Object obj2) {
            ((Number) obj).intValue();
            h.g((String) obj2, "<anonymous parameter 1>");
            return m.f33901a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class n extends Lambda implements Function1 {
        public n() {
            super(1);
        }

        public final void a(File it) {
            h.g(it, "it");
            Ne.b bVar = Ne.d.f3853a;
            StringBuilder sbM = androidx.media3.common.d.m(bVar, SpeechAigcFeature.TAG, "generateDial binFile == ");
            sbM.append(it.getName());
            bVar.e(sbM.toString(), new Object[0]);
            SpeechAigcFeature.this.startOta(it, false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((File) obj);
            return m.f33901a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class s extends Lambda implements Function1 {
        public s() {
            super(1);
        }

        public static final void a() {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return m.f33901a;
        }

        public final void a(String it) {
            h.g(it, "it");
            SpeechAigcFeature.this.pcmDatas.clear();
            SpeechAigcFeature.this.opusDatas.clear();
            Ne.b bVar = Ne.d.f3853a;
            StringBuilder sbM = androidx.media3.common.d.m(bVar, SpeechAigcFeature.TAG, "setPcmFile result text.length=");
            sbM.append(it.length());
            bVar.e(sbM.toString(), new Object[0]);
            if (!SpeechAigcFeature.this.autoSendDevice) {
                SpeechAigcFeature.access$getAiCallback$p(SpeechAigcFeature.this);
                bVar.o(SpeechAigcFeature.TAG);
                bVar.l("asrAigcResult callback is null, result: ".concat(it), new Object[0]);
                return;
            }
            try {
                AbstractC0241a abstractC0241aSendAsrResultText = SpeechAigcFeature.this.sendAsrResultText(it);
                p161m8.a aVar = new p161m8.a(8);
                f fVar = f.k;
                abstractC0241aSendAsrResultText.getClass();
                CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(fVar, aVar);
                abstractC0241aSendAsrResultText.g(callbackCompletableObserver);
                Result.m708constructorimpl(callbackCompletableObserver);
            } catch (Throwable th) {
                Result.m708constructorimpl(kotlin.f.a(th));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class t extends Lambda implements Function2 {
        public t() {
            super(2);
        }

        public final void a(int i3, String msg) {
            FcAICommonErrorCode fcAICommonErrorCode;
            h.g(msg, "msg");
            if (i3 == 9999) {
                fcAICommonErrorCode = FcAICommonErrorCode.INTERNET_CONNECTION_OFFLINE;
            } else if (i3 == 1) {
                fcAICommonErrorCode = FcAICommonErrorCode.SDK_NOT_INITIALIZED;
            } else if (i3 == 2) {
                fcAICommonErrorCode = FcAICommonErrorCode.INVALID_PARAMETER;
            } else if (i3 != 3) {
                fcAICommonErrorCode = i3 != 4 ? FcAICommonErrorCode.UNKNOWN : FcAICommonErrorCode.RECOGNIZE_FAILED;
            } else {
                fcAICommonErrorCode = FcAICommonErrorCode.BAD_SERVER_RESPONSE;
            }
            Ne.b bVar = Ne.d.f3853a;
            bVar.o(SpeechAigcFeature.TAG);
            bVar.l("asrAigcResult fail code=" + i3 + " error=" + fcAICommonErrorCode + " msg=" + msg, new Object[0]);
            SpeechAigcFeature.access$getAiCallback$p(SpeechAigcFeature.this);
            bVar.o(SpeechAigcFeature.TAG);
            StringBuilder sb2 = new StringBuilder("onError callback is null, errorCode=");
            sb2.append(fcAICommonErrorCode);
            bVar.l(d1.p(" msg=", msg, sb2), new Object[0]);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) obj).intValue(), (String) obj2);
            return m.f33901a;
        }
    }

    public SpeechAigcFeature(Context context, p034c8.e connector, p235s8.c configFeature) {
        h.g(context, "context");
        h.g(connector, "connector");
        h.g(configFeature, "configFeature");
        this.context = context;
        this.connector = connector;
        this.configFeature = configFeature;
        this.fcOpusFeature = new g(connector.f14163f);
        this.opusDatas = new ArrayList();
        this.opusDecoder = new OpusDecoder();
        this.pcmDatas = new ArrayList();
        this.isConsuming = new AtomicBoolean(false);
        io.reactivex.rxjava3.subjects.f fVar = connector.e().f37675a.c;
        p235s8.d dVar = p235s8.d.f37643h;
        fVar.getClass();
        this.messageDisposable = new C1891z(fVar, dVar, 0).n(new com.ugreen.unisdk.h6magic.utlis.g(this, 18), io.reactivex.rxjava3.internal.functions.c.f32734e, io.reactivex.rxjava3.internal.functions.c.c);
        this.autoSendDevice = true;
    }

    public static final /* synthetic */ g8.a access$getAiCallback$p(SpeechAigcFeature speechAigcFeature) {
        speechAigcFeature.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File copyAssetToInternalStorage(Context context, String assetFileName) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(assetFileName);
            h.f(inputStreamOpen, "context.assets.open(assetFileName)");
            File file = new File(context.getFilesDir(), assetFileName);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                l.o(inputStreamOpen, fileOutputStream);
                fileOutputStream.close();
                return file;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e10) {
            Ne.b bVar = Ne.d.f3853a;
            bVar.o(TAG);
            bVar.n(e10, "copyAsset failed: " + assetFileName, new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x0186  */
    @SuppressLint({"CheckResult"})
    public final void generateDial(File binFile, Function1 otaExecute) throws IOException {
        Bitmap bitmap;
        Bitmap bitmap2;
        File file;
        ArrayList arrayList = ChatApiHelper.f26861a;
        ChatApiHelper.b("binFile === " + binFile);
        C8.e eVar = this.currentShape;
        if (eVar == null) {
            h.n("currentShape");
            throw null;
        }
        Bitmap bitmap3 = this.targetBitmap;
        if (bitmap3 != null) {
            int i3 = eVar.f707b;
            DialDrawer$ScaleType dialDrawer$ScaleType = DialDrawer$ScaleType.CENTER_CROP;
            if (bitmap3.isRecycled()) {
                bitmap = null;
            } else {
                int i10 = eVar.c;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i10, Bitmap.Config.RGB_565);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Matrix matrix = new Matrix();
                Paint paint = new Paint(7);
                paint.setColor(-16777216);
                p078fc.b.b(bitmap3, i3, i10, dialDrawer$ScaleType, matrix);
                p078fc.b.c(canvas, eVar, paint, matrix, bitmap3);
                bitmap = bitmapCreateBitmap;
            }
            C8.e eVar2 = this.currentShape;
            if (eVar2 == null) {
                h.n("currentShape");
                throw null;
            }
            int i11 = eVar2.c;
            int i12 = eVar2.f707b;
            Bitmap bitmap4 = this.targetBitmap;
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.fc_dial_custom_style_black);
            DialDrawer$Position dialDrawer$Position = DialDrawer$Position.BOTTOM;
            int iW = p078fc.b.W(((double) i12) / 1.5d);
            int iW2 = p078fc.b.W(((double) i11) / 1.5d);
            if (bitmap4 == null || bitmap4.isRecycled() || bitmapDecodeResource == null || bitmapDecodeResource.isRecycled()) {
                bitmap = bitmap;
                dialDrawer$Position = dialDrawer$Position;
                bitmap2 = null;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iW, iW2, Bitmap.Config.RGB_565);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                float f10 = iW;
                float f11 = i12;
                float f12 = f10 / f11;
                float f13 = iW2;
                float f14 = i11;
                float f15 = f13 / f14;
                if (f12 != f15) {
                    Ne.d.f3853a.l("createDialPreview:Shape and Output size not match", new Object[0]);
                }
                float fMax = Math.max(f12, f15);
                canvas2.scale(fMax, fMax);
                canvas2.translate((f10 - (fMax * f11)) / 2.0f, o.a(fMax, f14, f13, 2.0f));
                Matrix matrix2 = new Matrix();
                Paint paint2 = new Paint(7);
                paint2.setColor(-16777216);
                p078fc.b.b(bitmap4, f11, f14, dialDrawer$ScaleType, matrix2);
                p078fc.b.c(canvas2, eVar2, paint2, matrix2, bitmap4);
                if (!bitmapDecodeResource.isRecycled()) {
                    matrix2.reset();
                    float f16 = f11 / f11;
                    float f17 = f11 * 0.1f;
                    float f18 = 0.1f * f14;
                    matrix2.setScale(f16, f16);
                    int i13 = I8.a.f2723a[dialDrawer$Position.ordinal()];
                    if (i13 == 1) {
                        matrix2.postTranslate((f11 / 2.0f) - ((f16 * bitmapDecodeResource.getWidth()) / 2.0f), f18);
                    } else if (i13 == 2) {
                        matrix2.postTranslate(f17, (f14 / 2.0f) - ((f16 * bitmapDecodeResource.getHeight()) / 2.0f));
                    } else if (i13 != 3) {
                        matrix2.postTranslate((f11 / 2.0f) - ((bitmapDecodeResource.getWidth() * f16) / 2.0f), (f14 - f18) - (f16 * bitmapDecodeResource.getHeight()));
                    } else {
                        matrix2.postTranslate((f11 - f17) - (bitmapDecodeResource.getWidth() * f16), (f14 / 2.0f) - ((f16 * bitmapDecodeResource.getHeight()) / 2.0f));
                    }
                }
                canvas2.drawBitmap(bitmapDecodeResource, matrix2, paint2);
                bitmap2 = bitmapCreateBitmap2;
            }
            if (bitmap2 != null) {
                p000a.a.r0(this.context, bitmap2, 100);
            }
            if (bitmap == null) {
                Ne.b bVar = Ne.d.f3853a;
                bVar.o(TAG);
                bVar.l("generateDial background is null", new Object[0]);
                return;
            }
            I8.b bVar2 = new I8.b(binFile, bitmap, bitmap2, dialDrawer$Position, 0);
            Context context = this.context;
            h.g(context, "context");
            File[] externalFilesDirs = context.getExternalFilesDirs(null);
            h.f(externalFilesDirs, "getExternalFilesDirs(context, null)");
            File file2 = (File) p.v0(externalFilesDirs);
            if (file2 == null) {
                file = null;
            } else {
                File file3 = new File(file2, "dial");
                if (file3.exists() || file3.mkdirs()) {
                    file = file3;
                } else {
                    file = null;
                }
            }
            File file4 = new File(file, "temp_" + binFile.getName());
            bVar2.f2726d = file4;
            bVar2.d();
            otaExecute.invoke(file4);
        }
    }

    public static /* synthetic */ boolean isValidBin$default(SpeechAigcFeature speechAigcFeature, File file, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = 1;
        }
        return speechAigcFeature.isValidBin(file, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC0241a sendAsrResultText(String text) {
        byte[] bytes = text.getBytes(kotlin.text.c.f35000a);
        h.f(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        if (length > 1200) {
            length = 1200;
        }
        byte[] bArr = new byte[length + 2];
        bArr[0] = (byte) ((length >> 8) & 255);
        bArr[1] = (byte) (length & 255);
        System.arraycopy(bytes, 0, bArr, 2, length);
        return p058e3.a.b((byte) 8, HttpConstants.COMMA, bArr, this.connector);
    }

    private final AbstractC0241a sendAsrResultTextTitan(String text, FcAiErrorCode errorCode) {
        byte[] bytes = text.getBytes(kotlin.text.c.f35000a);
        h.f(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        if (length > 1200) {
            length = 1200;
        }
        byte[] bArr = new byte[length + 3];
        byte b10 = 0;
        bArr[0] = (byte) ((length >> 8) & 255);
        bArr[1] = (byte) (length & 255);
        System.arraycopy(bytes, 0, bArr, 2, length);
        int i3 = length + 2;
        int i10 = p256u8.e.f37827a[errorCode.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                b10 = 3;
                if (i10 != 3) {
                    b10 = 1;
                }
            } else {
                b10 = 2;
            }
        }
        bArr[i3] = b10;
        return p058e3.a.b((byte) 8, HttpConstants.COMMA, bArr, this.connector);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC0241a sendGenerateImageResult(byte b10) {
        return p058e3.a.b((byte) 8, (byte) 47, new byte[]{b10}, this.connector);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOpusFile() {
        try {
            StringBuilder sb2 = new StringBuilder();
            Context context = this.context;
            h.g(context, "context");
            File file = null;
            File[] externalFilesDirs = context.getExternalFilesDirs(null);
            h.f(externalFilesDirs, "getExternalFilesDirs(context, null)");
            File file2 = (File) p.v0(externalFilesDirs);
            if (file2 != null) {
                File file3 = new File(file2, "log");
                if (file3.exists() || file3.mkdirs()) {
                    file = file3;
                }
            }
            sb2.append(file);
            sb2.append("/output.opus");
            String string = sb2.toString();
            FileOutputStream fileOutputStream = new FileOutputStream(string);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
            Iterator<byte[]> it = this.opusDatas.iterator();
            while (it.hasNext()) {
                bufferedOutputStream.write(it.next());
            }
            bufferedOutputStream.close();
            fileOutputStream.close();
            Ne.b bVar = Ne.d.f3853a;
            bVar.o(TAG);
            bVar.e("OPUS文件已成功写入：" + string + " opusDatas=" + this.opusDatas.size() + StringUtil.DOUBLE_QUOTE, new Object[0]);
        } catch (IOException e10) {
            Ne.b bVar2 = Ne.d.f3853a;
            bVar2.o(TAG);
            bVar2.n(e10, "写OPUS失败", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPcmFile(Function1 execute, Function2 fail) {
        try {
            StringBuilder sb2 = new StringBuilder();
            Context context = this.context;
            h.g(context, "context");
            File file = null;
            File[] externalFilesDirs = context.getExternalFilesDirs(null);
            h.f(externalFilesDirs, "getExternalFilesDirs(context, null)");
            File file2 = (File) p.v0(externalFilesDirs);
            if (file2 != null) {
                File file3 = new File(file2, "log");
                if (file3.exists() || file3.mkdirs()) {
                    file = file3;
                }
            }
            sb2.append(file);
            sb2.append("/output.pcm");
            String string = sb2.toString();
            FileOutputStream fileOutputStream = new FileOutputStream(string);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
            Iterator it = kotlin.collections.s.e1(this.pcmDatas).iterator();
            while (it.hasNext()) {
                bufferedOutputStream.write((byte[]) it.next());
            }
            bufferedOutputStream.close();
            fileOutputStream.close();
            Ne.b bVar = Ne.d.f3853a;
            bVar.o("ChatApiHelper");
            bVar.e("PCM文件已成功写入：" + string + " pcmDatas=" + this.pcmDatas.size() + StringUtil.DOUBLE_QUOTE, new Object[0]);
            ChatApiHelper.d(string, execute, fail);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startConsumeQueue() {
        if (this.isConsuming.getAndSet(true)) {
            Ne.b bVar = Ne.d.f3853a;
            bVar.o(TAG);
            bVar.l("consume already running, ignore", new Object[0]);
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue = this.fcOpusFeature.f37660e;
        Thread thread = this.consumeThread;
        if (thread != null) {
            thread.interrupt();
        }
        Thread thread2 = new Thread(new com.jieli.jl_bt_ota.impl.e(16, this, linkedBlockingQueue));
        thread2.setName("OpusConsumeThread");
        thread2.start();
        this.consumeThread = thread2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startConsumeQueue$lambda$1(SpeechAigcFeature this$0, LinkedBlockingQueue queue) {
        h.g(this$0, "this$0");
        h.g(queue, "$queue");
        Ne.b bVar = Ne.d.f3853a;
        StringBuilder sbM = androidx.media3.common.d.m(bVar, TAG, "consumeThread started, isInterrupted=");
        sbM.append(Thread.currentThread().isInterrupted());
        bVar.e(sbM.toString(), new Object[0]);
        while (!Thread.currentThread().isInterrupted() && this$0.isConsuming.get()) {
            try {
                try {
                    byte[] opusData = (byte[]) queue.take();
                    List<byte[]> list = this$0.opusDatas;
                    h.f(opusData, "opusData");
                    list.add(opusData);
                    List listDecode = this$0.opusDecoder.decode(opusData);
                    if (listDecode != null && !listDecode.isEmpty()) {
                        this$0.pcmDatas.addAll(listDecode);
                    }
                } catch (InterruptedException unused) {
                    Ne.b bVar2 = Ne.d.f3853a;
                    bVar2.o(TAG);
                    bVar2.e("consumeThread interrupted", new Object[0]);
                    Thread.currentThread().interrupt();
                    Ne.b bVar3 = Ne.d.f3853a;
                    bVar3.o(TAG);
                    bVar3.e("consumeThread finished", new Object[0]);
                }
            } catch (Throwable th) {
                try {
                    Ne.b bVar4 = Ne.d.f3853a;
                    bVar4.o(TAG);
                    bVar4.c(th, "consumeThread crashed", new Object[0]);
                    bVar4.o(TAG);
                    bVar4.e("consumeThread finished", new Object[0]);
                    return;
                } catch (Throwable th2) {
                    Ne.b bVar5 = Ne.d.f3853a;
                    bVar5.o(TAG);
                    bVar5.e("consumeThread finished", new Object[0]);
                    throw th2;
                }
            }
        }
        Ne.b bVar6 = Ne.d.f3853a;
        bVar6.o(TAG);
        bVar6.e("consumeThread finished", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final void startOta(File binFile, boolean otaImage) {
        i iVarG = com.th3rdwave.safeareacontext.g.G(this.connector);
        FcDfuManager$DfuType fcDfuManager$DfuType = FcDfuManager$DfuType.DIAL;
        Uri uriFromFile = Uri.fromFile(binFile);
        h.f(uriFromFile, "fromFile(binFile)");
        i.b(iVarG, fcDfuManager$DfuType, uriFromFile, (byte) 0).g(new CallbackCompletableObserver(new Y(this, 27), new p161m8.a(5)));
        io.reactivex.rxjava3.disposables.b bVar = this.progressDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.progressDisposable = new C1875i(iVarG.f37451f.p(io.reactivex.rxjava3.schedulers.e.c), 3).n(new C0171f(otaImage, this, 16), new P(this, 29), io.reactivex.rxjava3.internal.functions.c.c);
    }

    public static /* synthetic */ void startOta$default(SpeechAigcFeature speechAigcFeature, File file, boolean z10, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z10 = true;
        }
        speechAigcFeature.startOta(file, z10);
    }

    public static /* synthetic */ void startOtaAiDial$default(SpeechAigcFeature speechAigcFeature, String str, File file, int i3, Object obj) throws IOException {
        if ((i3 & 2) != 0) {
            file = null;
        }
        speechAigcFeature.startOtaAiDial(str, file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final void startRecordAudio() {
        io.reactivex.rxjava3.internal.operators.completable.a aVar;
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(TAG);
        bVar.e("startRecordAudio() enter", new Object[0]);
        this.pcmDatas.clear();
        this.opusDatas.clear();
        io.reactivex.rxjava3.disposables.b bVar2 = this.opusObserverDisposable;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        io.reactivex.rxjava3.subjects.j jVar = this.fcOpusFeature.f37659d;
        io.reactivex.rxjava3.internal.schedulers.n nVar = io.reactivex.rxjava3.schedulers.e.c;
        jVar.getClass();
        int i3 = Nb.g.f3826a;
        Objects.requireNonNull(nVar, "scheduler is null");
        io.reactivex.rxjava3.internal.functions.c.a(i3, "bufferSize");
        this.opusObserverDisposable = new io.reactivex.rxjava3.internal.operators.observable.P(jVar, nVar, false, i3).n(new com.ugreen.unisdk.h6magic.utlis.f(this, 23), f.f37834h, io.reactivex.rxjava3.internal.functions.c.c);
        bVar.o(TAG);
        bVar.e("call startOpusTransfer()", new Object[0]);
        g gVar = this.fcOpusFeature;
        p206q2.a aVar2 = io.reactivex.rxjava3.internal.functions.c.f32735f;
        p115i8.b bVar3 = ((M8.j) gVar.f37657a).f3454v;
        if (bVar3 == null) {
            aVar = new io.reactivex.rxjava3.internal.operators.completable.a(new io.reactivex.rxjava3.internal.operators.completable.c(new BleDisconnectedException(), 2), aVar2, 3);
        } else {
            x xVar = bVar3.f31127a;
            gVar.f37658b = xVar;
            h.d(xVar);
            y yVarA = xVar.a();
            p235s8.e eVar = p235s8.e.f37646b;
            yVarA.getClass();
            aVar = new io.reactivex.rxjava3.internal.operators.completable.a(new C(new io.reactivex.rxjava3.internal.operators.mixed.a(3, new io.reactivex.rxjava3.internal.operators.single.d(yVarA, eVar, 0).d(p235s8.e.c), new p235s8.f(bVar3, gVar)), new F8.m(gVar, 15)).d(p235s8.d.c), aVar2, 3);
        }
        aVar.d(f.f37835i).g(new CallbackCompletableObserver(f.j, new p161m8.a(2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopTransfer() {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(TAG);
        bVar.e("stopTransfer() enter", new Object[0]);
        this.isConsuming.set(false);
        Thread thread = this.consumeThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.consumeThread = null;
        this.fcOpusFeature.b();
        setOpusFile();
        setPcmFile(new s(), new t());
    }

    public final void asrByPcmFilePath(String pcmPath, Function1 callback, Function2 fail) {
        h.g(pcmPath, "pcmPath");
        h.g(callback, "callback");
        h.g(fail, "fail");
        ChatApiHelper.d(pcmPath, callback, fail);
    }

    public final void generateAiImageByText(String text, Function1 callback, Function2 failCallback) {
        h.g(text, "text");
        h.g(callback, "callback");
        h.g(failCallback, "failCallback");
        ArrayList arrayList = ChatApiHelper.f26861a;
        ChatApiHelper.e(text, new c(callback), failCallback);
    }

    public final void getAnswer(String text, Function1 chatResult, Function1 chatTTS) {
        h.g(text, "text");
        h.g(chatResult, "chatResult");
        h.g(chatTTS, "chatTTS");
        ArrayList arrayList = ChatApiHelper.f26861a;
        ChatApiHelper.b("getAnswer text == ".concat(text));
        ChatApiHelper.c(text, chatResult, chatTTS, d.f26880a);
    }

    public final SpeechAigcFeature initAi(boolean isAutoSendDevice, Function1 initResult, Function1 errorCodeCallback) {
        h.g(initResult, "initResult");
        h.g(errorCodeCallback, "errorCodeCallback");
        this.autoSendDevice = isAutoSendDevice;
        ArrayList arrayList = ChatApiHelper.f26861a;
        Context context = this.context;
        BluetoothDevice bluetoothDeviceG = this.connector.f14163f.g();
        String address = bluetoothDeviceG != null ? bluetoothDeviceG.getAddress() : null;
        if (address == null) {
            address = "";
        }
        ChatApiHelper.a(context, address, initResult, errorCodeCallback, e.f26881a);
        return this;
    }

    public final boolean isValidBin(File file, long j) {
        h.g(file, "<this>");
        if (!file.exists()) {
            Ne.b bVar = Ne.d.f3853a;
            bVar.o(TAG);
            bVar.l("bin 校验失败：文件不存在 -> %s", file.getAbsolutePath());
            return false;
        }
        if (!file.isFile()) {
            Ne.b bVar2 = Ne.d.f3853a;
            bVar2.o(TAG);
            bVar2.l("bin 校验失败：不是普通文件 -> %s", file.getAbsolutePath());
            return false;
        }
        if (!file.canRead()) {
            Ne.b bVar3 = Ne.d.f3853a;
            bVar3.o(TAG);
            bVar3.l("bin 校验失败：不可读 -> %s", file.getAbsolutePath());
            return false;
        }
        if (file.length() < j) {
            Ne.b bVar4 = Ne.d.f3853a;
            bVar4.o(TAG);
            bVar4.l("bin 校验失败：文件大小为 %d 字节", Long.valueOf(file.length()));
            return false;
        }
        String name = file.getName();
        h.f(name, "name");
        Locale US = Locale.US;
        h.f(US, "US");
        String lowerCase = name.toLowerCase(US);
        h.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (kotlin.text.x.m0(lowerCase, ".bin", false)) {
            String name2 = file.getName();
            h.f(name2, "name");
            if (q.e1('.', name2, "").equalsIgnoreCase("bin")) {
                return true;
            }
        }
        Ne.b bVar5 = Ne.d.f3853a;
        bVar5.o(TAG);
        bVar5.l("bin 校验失败：扩展名不是 .bin -> %s", file.getName());
        return false;
    }

    public void release() {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(TAG);
        bVar.e("release()", new Object[0]);
        this.fcOpusFeature.b();
        io.reactivex.rxjava3.disposables.b bVar2 = this.progressDisposable;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        io.reactivex.rxjava3.disposables.b bVar3 = this.opusObserverDisposable;
        if (bVar3 != null) {
            bVar3.dispose();
        }
        this.messageDisposable.dispose();
        this.isConsuming.set(false);
        Thread thread = this.consumeThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.consumeThread = null;
    }

    public final void sendAiImageToDevice(String path) {
        h.g(path, "path");
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(TAG);
        bVar.e("sendAiImageToDevice path:".concat(path), new Object[0]);
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path);
        this.targetBitmap = bitmapDecodeFile;
        if (this.aigcWidth == 0 || this.aigcHeight == 0) {
            return;
        }
        h.d(bitmapDecodeFile);
        startOta(com.bumptech.glide.c.l(this.context, new File(p000a.a.r0(this.context, p000a.a.s0(bitmapDecodeFile, this.aigcWidth, this.aigcHeight), 30)), this.connector.f14165h.f37667d.c(534)), true);
    }

    public final void sendChatAnswerToDevice(String text) {
        h.g(text, "text");
        Integer num = (Integer) this.connector.k.f37681b.f37670g.c;
        int iIntValue = num != null ? num.intValue() : -1;
        if (iIntValue == -1) {
            iIntValue = 1200;
        }
        p235s8.q qVar = this.connector.k;
        qVar.getClass();
        new io.reactivex.rxjava3.internal.operators.completable.a(qVar.a(text, (byte) 1, iIntValue), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).f();
    }

    public final void sendChatQuestionToDevice(String text) {
        h.g(text, "text");
        Integer num = (Integer) this.connector.k.f37681b.f37670g.c;
        int iIntValue = num != null ? num.intValue() : -1;
        if (iIntValue == -1) {
            iIntValue = 1200;
        }
        p235s8.q qVar = this.connector.k;
        qVar.getClass();
        new io.reactivex.rxjava3.internal.operators.completable.a(qVar.a(text, (byte) 0, iIntValue), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).f();
    }

    public final void sendErrorMsgToDevice(FcAiErrorType type, FcAiErrorCode fcAiErrorCode, String msg) {
        p206q2.a aVar = io.reactivex.rxjava3.internal.functions.c.f32735f;
        h.g(type, "type");
        h.g(fcAiErrorCode, "fcAiErrorCode");
        h.g(msg, "msg");
        io.reactivex.rxjava3.disposables.b bVar = this.progressDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        Ne.b bVar2 = Ne.d.f3853a;
        bVar2.o(TAG);
        byte b10 = 0;
        bVar2.e("sendErrorMsgToDevice type == " + type + ", fcAiErrorCode == " + fcAiErrorCode + ", msg == " + msg, new Object[0]);
        int code = fcAiErrorCode.getCode();
        int i3 = p256u8.e.f37828b[type.ordinal()];
        if (i3 == 1) {
            byte[] bytes = msg.getBytes(kotlin.text.c.f35000a);
            h.f(bytes, "this as java.lang.String).getBytes(charset)");
            int length = bytes.length;
            if (length > 128) {
                length = 128;
            }
            byte[] bArr = new byte[length + 5];
            bArr[0] = fcAiErrorCode == FcAiErrorCode.AI_ERROR_CODE_NO_NETWORK ? (byte) 2 : (byte) 3;
            bArr[1] = (byte) ((length >> 8) & 255);
            bArr[2] = (byte) (length & 255);
            System.arraycopy(bytes, 0, bArr, 3, length);
            bArr[length + 3] = -52;
            bArr[length + 4] = -52;
            new io.reactivex.rxjava3.internal.operators.completable.a(R5.a.b(this.connector, new p149l8.a((byte) 2, Mmi.AU_MMI_ANC_CYCLE, bArr)), aVar, 3).f();
            return;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                return;
            }
            AbstractC0241a abstractC0241aSendGenerateImageResult = sendGenerateImageResult(code != 2 ? (byte) -1 : (byte) 1);
            abstractC0241aSendGenerateImageResult.getClass();
            new io.reactivex.rxjava3.internal.operators.completable.a(abstractC0241aSendGenerateImageResult, aVar, 3).f();
            return;
        }
        byte[] bytes2 = msg.getBytes(kotlin.text.c.f35000a);
        h.f(bytes2, "this as java.lang.String).getBytes(charset)");
        int length2 = bytes2.length;
        if (length2 > 1200) {
            length2 = 1200;
        }
        int i10 = length2 + 2;
        byte[] bArr2 = new byte[length2 + 3];
        bArr2[0] = (byte) ((length2 >> 8) & 255);
        bArr2[1] = (byte) (length2 & 255);
        System.arraycopy(bytes2, 0, bArr2, 2, length2);
        int i11 = p256u8.e.f37827a[fcAiErrorCode.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                b10 = i11 != 3 ? (byte) 1 : (byte) 3;
            } else {
                b10 = 2;
            }
        }
        bArr2[i10] = b10;
        new io.reactivex.rxjava3.internal.operators.completable.a(R5.a.b(this.connector, new p149l8.a((byte) 8, HttpConstants.COMMA, bArr2)), aVar, 3).f();
    }

    public final void sendTextUseGenerateAigc(String text, FcAiErrorCode errorCode) {
        h.g(text, "text");
        h.g(errorCode, "errorCode");
        try {
            AbstractC0241a abstractC0241aSendAsrResultTextTitan = sendAsrResultTextTitan(text, errorCode);
            p161m8.a aVar = new p161m8.a(3);
            f fVar = f.f37832f;
            abstractC0241aSendAsrResultTextTitan.getClass();
            CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(fVar, aVar);
            abstractC0241aSendAsrResultTextTitan.g(callbackCompletableObserver);
            Result.m708constructorimpl(callbackCompletableObserver);
        } catch (Throwable th) {
            Result.m708constructorimpl(kotlin.f.a(th));
        }
    }

    public final void setAiCallback(g8.a callback) {
        h.g(callback, "callback");
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(TAG);
        bVar.e("setAiCallback called", new Object[0]);
    }

    public final void setChatResult(Function1 chatResult) {
        h.g(chatResult, "chatResult");
        this.chatResultExecutor = chatResult;
    }

    public final void setChatTTs(Function1 chatTTS) {
        h.g(chatTTS, "chatTTS");
        this.chatTTSExecutor = chatTTS;
    }

    public final void setShape(C8.e shape) {
        h.g(shape, "shape");
        this.currentShape = shape;
    }

    public final void startOtaAiDial(String imagePath, File baseDialFile) throws IOException {
        h.g(imagePath, "imagePath");
        this.targetBitmap = BitmapFactory.decodeFile(imagePath);
        if (baseDialFile == null) {
            C8.e eVar = this.currentShape;
            if (eVar == null) {
                h.n("currentShape");
                throw null;
            }
            baseDialFile = copyAssetToInternalStorage(this.context, (eVar.f707b == 368 && eVar.c == 448) ? "gui_dial_368_448.bin" : "gui_dial.bin");
        }
        File file = baseDialFile;
        Ne.b bVar = Ne.d.f3853a;
        StringBuilder sbM = androidx.media3.common.d.m(bVar, TAG, "startOtaAiDial binFile == ");
        sbM.append(file != null ? file.getName() : null);
        bVar.e(sbM.toString(), new Object[0]);
        if (file == null || !isValidBin$default(this, file, 0L, 1, null)) {
            return;
        }
        generateDial(file, new n());
    }

    private final void startOta(File binFile, Function1 progress, Function1 t3) {
        i iVarG = com.th3rdwave.safeareacontext.g.G(this.connector);
        FcDfuManager$DfuType fcDfuManager$DfuType = FcDfuManager$DfuType.DIAL;
        Uri uriFromFile = Uri.fromFile(binFile);
        h.f(uriFromFile, "fromFile(binFile)");
        i.b(iVarG, fcDfuManager$DfuType, uriFromFile, (byte) 0).g(new CallbackCompletableObserver(f.f37833g, new p161m8.a(4)));
        io.reactivex.rxjava3.disposables.b bVar = this.progressDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.progressDisposable = iVarG.f37451f.p(io.reactivex.rxjava3.schedulers.e.c).n(new p082g1.a(progress, 18), new com.ugreen.unisdk.h6magic.utlis.e(t3), io.reactivex.rxjava3.internal.functions.c.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendTextUseGenerateAigc$lambda$8$lambda$7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startOta$lambda$3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startOta$lambda$4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startRecordAudio$lambda$0() {
    }

    public final void removeAiCallback() {
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class e extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f26881a = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Object invoke(Object obj) {
            ((Boolean) obj).getClass();
            return m.f33901a;
        }

        public final void a(boolean z10) {
        }
    }
}
