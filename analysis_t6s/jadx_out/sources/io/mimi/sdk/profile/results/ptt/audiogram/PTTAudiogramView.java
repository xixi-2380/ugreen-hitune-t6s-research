package io.mimi.sdk.profile.results.ptt.audiogram;

import android.content.Context;
import android.util.AttributeSet;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import com.ugreen.iot.R;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.t;
import kotlin.jvm.internal.h;
import p272wb.a;
import p272wb.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\r\u0010\u0005\u001a\u0004\b\u000e\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\u00108\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00108\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R6\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00028\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0005\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\u001eR6\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00028\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010\u0005\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\u001e¨\u0006$"}, d2 = {"Lio/mimi/sdk/profile/results/ptt/audiogram/PTTAudiogramView;", "Lwb/a;", "", "Lwb/f;", "q", "Ljava/util/List;", "getYTicks", "()Ljava/util/List;", "yTicks", "r", "getXTicks", "xTicks", "", "s", "getFieldLabels", "fieldLabels", "", az.aH, "Ljava/lang/String;", "getXAxisLabel", "()Ljava/lang/String;", "xAxisLabel", az.aG, "getYAxisLabel", "yAxisLabel", "Lio/mimi/sdk/core/model/tests/MimiTestResults$PTTDataPoint;", TmpConstant.PROPERTY_VALUE, az.aE, "getLeftEarData$libprofile_release", "setLeftEarData$libprofile_release", "(Ljava/util/List;)V", "leftEarData", "w", "getRightEarData$libprofile_release", "setRightEarData$libprofile_release", "rightEarData", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PTTAudiogramView extends a {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final List yTicks;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public final List xTicks;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final EmptyList f31996s;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public final String xAxisLabel;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public final String yAxisLabel;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public List leftEarData;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public List rightEarData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PTTAudiogramView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h.g(context, "context");
        this.yTicks = t.b0(new f(38, 80), new f(62, 60), new f(62, 40), new f(62, 20), new f(62, 0), new f(46, -20));
        String string = context.getString(R.string.mimi_flow_results_ptt_chart_Xaxis_label_1);
        h.f(string, "context.getString(R.stri…_ptt_chart_Xaxis_label_1)");
        f fVar = new f(250.0f, string, false, true);
        String string2 = context.getString(R.string.mimi_flow_results_ptt_chart_Xaxis_label_2);
        h.f(string2, "context.getString(R.stri…_ptt_chart_Xaxis_label_2)");
        f fVar2 = new f(1500.0f, string2, false, true);
        String string3 = context.getString(R.string.mimi_flow_results_ptt_chart_Xaxis_label_3);
        h.f(string3, "context.getString(R.stri…_ptt_chart_Xaxis_label_3)");
        this.xTicks = t.b0(fVar, fVar2, new f(8000.0f, string3, false, true));
        EmptyList emptyList = EmptyList.INSTANCE;
        this.f31996s = emptyList;
        String string4 = context.getString(R.string.mimi_flow_results_ptt_chart_Xaxis_key);
        h.f(string4, "context.getString(R.stri…ults_ptt_chart_Xaxis_key)");
        this.xAxisLabel = string4;
        String string5 = context.getString(R.string.mimi_flow_results_ptt_chart_Yaxis_key);
        h.f(string5, "context.getString(R.stri…ults_ptt_chart_Yaxis_key)");
        this.yAxisLabel = string5;
        this.leftEarData = emptyList;
        this.rightEarData = emptyList;
    }

    @Override // p272wb.a
    public List<Object> getFieldLabels() {
        return this.f31996s;
    }

    public final List<MimiTestResults.PTTDataPoint> getLeftEarData$libprofile_release() {
        return this.leftEarData;
    }

    public final List<MimiTestResults.PTTDataPoint> getRightEarData$libprofile_release() {
        return this.rightEarData;
    }

    @Override // p272wb.a
    public String getXAxisLabel() {
        return this.xAxisLabel;
    }

    @Override // p272wb.a
    public List<f> getXTicks() {
        return this.xTicks;
    }

    @Override // p272wb.a
    public String getYAxisLabel() {
        return this.yAxisLabel;
    }

    @Override // p272wb.a
    public List<f> getYTicks() {
        return this.yTicks;
    }

    public final void setLeftEarData$libprofile_release(List<MimiTestResults.PTTDataPoint> value) {
        h.g(value, "value");
        this.leftEarData = value;
        a();
    }

    public final void setRightEarData$libprofile_release(List<MimiTestResults.PTTDataPoint> value) {
        h.g(value, "value");
        this.rightEarData = value;
        b();
    }
}
