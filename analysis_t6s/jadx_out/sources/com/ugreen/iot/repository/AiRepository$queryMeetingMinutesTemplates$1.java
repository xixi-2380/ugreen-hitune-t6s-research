package com.ugreen.iot.repository;

import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.J;
import com.ugreen.aiaudio.contract.K;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.MeetingMinutesTemplateData;
import com.ugreen.data.MeetingMinutesTemplateGroupData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.repository.AiRepository", f = "AiRepository.kt", l = {81}, m = "queryMeetingMinutesTemplates")
final class AiRepository$queryMeetingMinutesTemplates$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiRepository$queryMeetingMinutesTemplates$1(m mVar, Continuation<? super AiRepository$queryMeetingMinutesTemplates$1> continuation) {
        super(continuation);
        this.this$0 = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AiRepository$queryMeetingMinutesTemplates$1 aiRepository$queryMeetingMinutesTemplates$1;
        Object f10;
        String strB;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m mVar = this.this$0;
        mVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            aiRepository$queryMeetingMinutesTemplates$1 = this;
        } else {
            aiRepository$queryMeetingMinutesTemplates$1 = new AiRepository$queryMeetingMinutesTemplates$1(mVar, this);
        }
        Object objX = aiRepository$queryMeetingMinutesTemplates$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = aiRepository$queryMeetingMinutesTemplates$1.label;
        if (i10 == 0) {
            kotlin.f.b(objX);
            aiRepository$queryMeetingMinutesTemplates$1.label = 1;
            objX = com.ugreen.net.b.x(null, aiRepository$queryMeetingMinutesTemplates$1);
            if (objX == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objX);
        }
        HttpResult httpResult = (HttpResult) objX;
        if (httpResult instanceof HttpResult.Error) {
            m.m("queryMeetingMinutesTemplates failed: stage=network,errorType=".concat(((HttpResult.Error) httpResult).getException().getClass().getSimpleName()));
            return new E(new C1471u("NETWORK", "Summary template request failed"));
        }
        if (!(httpResult instanceof HttpResult.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        HttpResult.Success success = (HttpResult.Success) httpResult;
        if (!((BaseResponse) success.getData()).getSuccess()) {
            m.m("queryMeetingMinutesTemplates failed: stage=business,vendorCode=" + ((BaseResponse) success.getData()).getCode());
            String strValueOf = String.valueOf(((BaseResponse) success.getData()).getCode());
            String msg = ((BaseResponse) success.getData()).getMsg();
            if (kotlin.text.q.N0(msg)) {
                msg = "Summary template query failed";
            }
            return new E(new C1471u(strValueOf, msg));
        }
        List list = (List) ((BaseResponse) success.getData()).getData();
        kotlin.jvm.internal.h.g(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i11 = 0;
        loop0: while (true) {
            if (!it.hasNext()) {
                f10 = new F(arrayList);
                break;
            }
            Object next = it.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                t.g0();
                throw null;
            }
            MeetingMinutesTemplateGroupData meetingMinutesTemplateGroupData = (MeetingMinutesTemplateGroupData) next;
            Integer type = meetingMinutesTemplateGroupData.getType();
            if (type == null) {
                f10 = com.bumptech.glide.d.N("group_type_missing");
                break;
            }
            int iIntValue = type.intValue();
            if (iIntValue != 1) {
                f10 = com.bumptech.glide.d.N("non_general_group");
                break;
            }
            String name = meetingMinutesTemplateGroupData.getName();
            if (name == null) {
                name = "";
            }
            String string = kotlin.text.q.l1(name).toString();
            if (string.length() == 0) {
                f10 = com.bumptech.glide.d.N("group_name_missing");
                break;
            }
            ArrayList arrayList2 = new ArrayList();
            List<MeetingMinutesTemplateData> templates = meetingMinutesTemplateGroupData.getTemplates();
            if (templates == null) {
                templates = EmptyList.INSTANCE;
            }
            Iterator<T> it2 = templates.iterator();
            while (true) {
                if (it2.hasNext()) {
                    MeetingMinutesTemplateData meetingMinutesTemplateData = (MeetingMinutesTemplateData) it2.next();
                    Long id2 = meetingMinutesTemplateData.getId();
                    if (id2 != null) {
                        if (id2.longValue() <= 0) {
                            id2 = null;
                        }
                        if (id2 != null) {
                            long jLongValue = id2.longValue();
                            String title = meetingMinutesTemplateData.getTitle();
                            if (title == null) {
                                title = "";
                            }
                            String string2 = kotlin.text.q.l1(title).toString();
                            String content = meetingMinutesTemplateData.getContent();
                            String str = content == null ? "" : content;
                            Integer categoryId = meetingMinutesTemplateData.getCategoryId();
                            if (categoryId == null) {
                                f10 = com.bumptech.glide.d.N("category_id_missing");
                                break loop0;
                            }
                            Integer sort = meetingMinutesTemplateData.getSort();
                            if (sort == null) {
                                f10 = com.bumptech.glide.d.N("template_sort_missing");
                                break loop0;
                            }
                            int iIntValue2 = sort.intValue();
                            Integer type2 = meetingMinutesTemplateData.getType();
                            if (type2 == null) {
                                f10 = com.bumptech.glide.d.N("template_type_missing");
                                break loop0;
                            }
                            int iIntValue3 = type2.intValue();
                            if (string2.length() == 0 || kotlin.text.q.N0(str)) {
                                f10 = com.bumptech.glide.d.N("template_content_missing");
                                break loop0;
                            }
                            if (iIntValue3 != 1) {
                                f10 = com.bumptech.glide.d.N("non_general_template");
                                break loop0;
                            }
                            String strValueOf2 = String.valueOf(jLongValue);
                            String strValueOf3 = String.valueOf(jLongValue);
                            List<String> keywords = meetingMinutesTemplateData.getKeywords();
                            if (keywords == null) {
                                keywords = EmptyList.INSTANCE;
                            }
                            arrayList2.add(new K(strValueOf2, strValueOf3, string2, iIntValue2, str, iIntValue3, keywords, categoryId));
                        }
                    }
                    f10 = com.bumptech.glide.d.N("template_id_invalid");
                    break loop0;
                }
                K k = (K) s.E0(arrayList2);
                if (k == null || (strB = B.b(k.f27005h.intValue(), "edge-category-")) == null) {
                    strB = B.b(i11, "edge-group-");
                }
                arrayList.add(new J(strB, string, s.Y0(arrayList2, new P0.a(23)), iIntValue));
                i11 = i12;
            }
        }
        m.m("queryMeetingMinutesTemplates success=" + (f10 instanceof F));
        return f10;
    }
}
