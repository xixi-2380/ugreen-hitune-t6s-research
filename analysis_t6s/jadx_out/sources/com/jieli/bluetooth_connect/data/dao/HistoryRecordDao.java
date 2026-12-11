package com.jieli.bluetooth_connect.data.dao;

import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface HistoryRecordDao {
    void addHistoryRecord(HistoryRecord historyRecord);

    HistoryRecord getHistoryRecord(String str);

    List<HistoryRecord> getHistoryRecordList();

    void removeHistoryRecord(HistoryRecord historyRecord);

    void removeHistoryRecords(List<HistoryRecord> list);

    void updateHistoryRecord(HistoryRecord historyRecord);

    void updateHistoryRecords(List<HistoryRecord> list);
}
