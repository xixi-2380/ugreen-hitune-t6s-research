package io.mimi.sdk.core.model.tests.response;

import D0.c;
import androidx.compose.foundation.text.o;
import com.facebook.react.modules.dialog.AlertFragment;
import io.mimi.sdk.core.model.MimiPagedItems;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lio/mimi/sdk/core/model/tests/response/PagedMimiTestResultResponses;", "Lio/mimi/sdk/core/model/MimiPagedItems;", "Lio/mimi/sdk/core/model/tests/response/MimiTestResultResponse;", "page", "", "total", AlertFragment.ARG_ITEMS, "", "(IILjava/util/List;)V", "getItems", "()Ljava/util/List;", "getPage", "()I", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PagedMimiTestResultResponses implements MimiPagedItems<MimiTestResultResponse> {
    private final List<MimiTestResultResponse> items;
    private final int page;
    private final int total;

    /* JADX WARN: Multi-variable type inference failed */
    public PagedMimiTestResultResponses(int i3, int i10, List<? extends MimiTestResultResponse> items) {
        h.g(items, "items");
        this.page = i3;
        this.total = i10;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PagedMimiTestResultResponses copy$default(PagedMimiTestResultResponses pagedMimiTestResultResponses, int i3, int i10, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = pagedMimiTestResultResponses.page;
        }
        if ((i11 & 2) != 0) {
            i10 = pagedMimiTestResultResponses.total;
        }
        if ((i11 & 4) != 0) {
            list = pagedMimiTestResultResponses.items;
        }
        return pagedMimiTestResultResponses.copy(i3, i10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    public final List<MimiTestResultResponse> component3() {
        return this.items;
    }

    public final PagedMimiTestResultResponses copy(int page, int total, List<? extends MimiTestResultResponse> items) {
        h.g(items, "items");
        return new PagedMimiTestResultResponses(page, total, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PagedMimiTestResultResponses)) {
            return false;
        }
        PagedMimiTestResultResponses pagedMimiTestResultResponses = (PagedMimiTestResultResponses) other;
        return this.page == pagedMimiTestResultResponses.page && this.total == pagedMimiTestResultResponses.total && h.b(this.items, pagedMimiTestResultResponses.items);
    }

    @Override // io.mimi.sdk.core.model.MimiPagedItems
    public List<MimiTestResultResponse> getItems() {
        return this.items;
    }

    @Override // io.mimi.sdk.core.model.MimiPagedItems
    public int getPage() {
        return this.page;
    }

    @Override // io.mimi.sdk.core.model.MimiPagedItems
    public int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return this.items.hashCode() + o.c(this.total, Integer.hashCode(this.page) * 31, 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PagedMimiTestResultResponses(page=");
        sb2.append(this.page);
        sb2.append(", total=");
        sb2.append(this.total);
        sb2.append(", items=");
        return c.o(sb2, this.items, ')');
    }
}
