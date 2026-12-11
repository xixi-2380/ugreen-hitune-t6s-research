package org.ugreenresearch.t6sreadonly;

import android.Manifest;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothSocket;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

public class MainActivity extends Activity {
    private static final String TAG = "T6sReadOnly";
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private volatile BluetoothSocket socket;
    private volatile boolean baselineVerified;
    private volatile boolean eqSent;
    private TextView output;
    private String pendingRequest;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 24, 24, 24);
        TextView title = new TextView(this);
        title.setText("T6s 只读测试\n仅查询版本、状态、连接设备和自定义 EQ。\n请先退出官方 APP，释放蓝牙控制连接。");
        layout.addView(title);
        Button base = new Button(this);
        base.setText("连接并读取基础状态");
        base.setOnClickListener(v -> request("baseline"));
        layout.addView(base);
        Button eq = new Button(this);
        eq.setText("只读查询自定义 EQ（一次）");
        eq.setOnClickListener(v -> request("eq"));
        layout.addView(eq);
        Button close = new Button(this);
        close.setText("断开测试连接");
        close.setOnClickListener(v -> closeSocket());
        layout.addView(close);
        output = new TextView(this);
        output.setTextSize(12);
        ScrollView scroll = new ScrollView(this);
        scroll.addView(output);
        layout.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(layout);
        record("event", "probe-start");
        String action = getIntent().getStringExtra("request");
        if (action != null) request(action);
    }

    @Override protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String action = intent.getStringExtra("request");
        if (action != null) request(action);
    }

    private void request(String action) {
        if (!action.equals("baseline") && !action.equals("eq")) return;
        if (Build.VERSION.SDK_INT >= 31 && checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT)
                != PackageManager.PERMISSION_GRANTED) {
            pendingRequest = action;
            requestPermissions(new String[]{Manifest.permission.BLUETOOTH_CONNECT}, 1);
            return;
        }
        worker.execute(() -> {
            try {
                if (action.equals("baseline")) readBaseline();
                else {
                    if (!baselineVerified) throw new IllegalStateException("尚未收到 CRC 有效的基础状态响应，请先读取基础状态");
                    if (eqSent) throw new IllegalStateException("本次连接已查询 EQ，不重复发送");
                    eqSent = true;
                    sendRead(32);
                }
            } catch (Exception e) { record("error", e.getClass().getSimpleName()+": "+e.getMessage()); }
        });
    }

    @Override public void onRequestPermissionsResult(int code, String[] names, int[] results) {
        super.onRequestPermissionsResult(code, names, results);
        if (code == 1 && results.length > 0 && results[0] == PackageManager.PERMISSION_GRANTED) {
            String action = pendingRequest;
            pendingRequest = null;
            if (action != null) request(action);
        } else record("error", "需要附近设备权限才能读取已配对耳机");
    }

    private void readBaseline() throws Exception {
        closeSocket();
        BluetoothAdapter adapter = getSystemService(BluetoothManager.class).getAdapter();
        if (adapter == null || !adapter.isEnabled()) throw new IllegalStateException("请先开启蓝牙");
        BluetoothDevice selected = null;
        for (BluetoothDevice device : adapter.getBondedDevices()) {
            if ("UGREEN HiTune T6s".equals(device.getName())) {
                if (selected != null) throw new IllegalStateException("找到多个同名 T6s，请先确认目标设备");
                selected = device;
            }
        }
        if (selected == null) throw new IllegalStateException("没有找到已配对的 UGREEN HiTune T6s");
        BluetoothSocket current = selected.createRfcommSocketToServiceRecord(
                UUID.fromString("00001101-0000-1000-8000-00805F9B34FB"));
        socket = current;
        record("event", "connecting-rfcomm");
        current.connect();
        record("event", "rfcomm-connected");
        baselineVerified = false;
        eqSent = false;
        new Thread(() -> readLoop(current), "T6sReadOnlyRx").start();
        for (int cmd : new int[]{1, 4, 13}) {
            sendRead(cmd);
            Thread.sleep(700);
        }
    }

    private void sendRead(int cmd) throws Exception {
        byte[] packet = Protocol.readPacket(cmd);
        BluetoothSocket current = socket;
        if (current == null || !current.isConnected()) throw new IllegalStateException("测试连接已断开");
        record("tx", Protocol.hex(packet));
        current.getOutputStream().write(packet);
        current.getOutputStream().flush();
    }

    private void readLoop(BluetoothSocket current) {
        ByteArrayOutputStream received = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        try {
            while (current == socket) {
                int count = current.getInputStream().read(buffer);
                if (count < 0) break;
                byte[] chunk = Arrays.copyOf(buffer, count);
                record("rx", Protocol.hex(chunk));
                received.write(chunk);
                if (!baselineVerified && Protocol.hasValidDeviceState(received.toByteArray())) {
                    baselineVerified = true;
                    record("event", "baseline-verified-crc");
                }
                if (received.size() > 65536) received.reset();
            }
        } catch (Exception e) {
            if (current == socket) record("error", "receive: "+e.getMessage());
        } finally {
            if (current == socket) {
                socket = null;
                baselineVerified = false;
                record("event", "rfcomm-ended");
            }
            try { current.close(); } catch (Exception ignored) {}
        }
    }

    private void closeSocket() {
        BluetoothSocket current = socket;
        socket = null;
        baselineVerified = false;
        if (current != null) {
            try { current.close(); } catch (Exception ignored) {}
            record("event", "rfcomm-closed");
        }
    }

    private synchronized void record(String kind, String value) {
        try {
            JSONObject entry = new JSONObject();
            entry.put("time", System.currentTimeMillis());
            entry.put("kind", kind);
            entry.put("value", value);
            String line = entry.toString();
            try (FileOutputStream file = new FileOutputStream(new File(getFilesDir(), "capture.jsonl"), true)) {
                file.write((line+"\n").getBytes(StandardCharsets.UTF_8));
            }
            Log.i(TAG, line);
            runOnUiThread(() -> output.append(kind+": "+value+"\n"));
        } catch (Exception e) { Log.e(TAG, "capture failed", e); }
    }

    @Override protected void onDestroy() {
        closeSocket();
        worker.shutdownNow();
        super.onDestroy();
    }
}
