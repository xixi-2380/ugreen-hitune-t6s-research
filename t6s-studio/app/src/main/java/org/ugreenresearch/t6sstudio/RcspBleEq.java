package org.ugreenresearch.t6sstudio;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/** One RCSP GetSysInfo request on the WS205 firmware's AE00 GATT service. */
final class RcspBleEq extends BluetoothGattCallback {
    private static final UUID SERVICE = UUID.fromString("0000ae00-0000-1000-8000-00805f9b34fb");
    private static final UUID WRITE = UUID.fromString("0000ae01-0000-1000-8000-00805f9b34fb");
    private static final UUID NOTIFY = UUID.fromString("0000ae02-0000-1000-8000-00805f9b34fb");
    private static final UUID CCC = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");

    private final Handler worker;
    private final int sequence;
    private final BiConsumer<String,String> log;
    private final Consumer<RcspProbe.Result> result;
    private final StreamDecoder decoder;
    private String stage;
    private final Runnable timeout = () -> fail("BLE 超时，停在" + stage);
    private final Runnable subscribeAfterMtu = this::subscribe;
    private BluetoothGatt connection;
    private BluetoothGattCharacteristic write;
    private BluetoothGattCharacteristic notify;
    private BluetoothGattDescriptor subscription;
    private boolean discovering;
    private boolean sent;

    RcspBleEq(Handler worker, int sequence, BiConsumer<String,String> log,
              Consumer<RcspProbe.Result> result) {
        this.worker = worker;
        this.sequence = sequence;
        this.log = log;
        this.result = result;
        decoder = new StreamDecoder(new StreamDecoder.Sink() {
            @Override public void frame(String kind, byte[] bytes) {
                if (connection != null && sent && "jieli".equals(kind) && RcspProbe.EQ.matches(bytes, sequence)) {
                    finish(RcspProbe.EQ.parse(bytes));
                }
            }
            @Override public void discarded(int count) {}
        });
    }

    void start(Context context, BluetoothDevice device) {
        progress("建立连接");
        connection = device.connectGatt(context, false, this, BluetoothDevice.TRANSPORT_LE,
                BluetoothDevice.PHY_LE_1M_MASK, worker);
        if (connection == null) {
            fail("无法启动 BLE 连接");
            return;
        }
        worker.postDelayed(timeout, 15000);
    }

    void close() {
        worker.removeCallbacks(timeout);
        worker.removeCallbacks(subscribeAfterMtu);
        BluetoothGatt old = connection;
        connection = null;
        if (old != null) old.close();
    }

    @Override public void onConnectionStateChange(BluetoothGatt gatt, int status, int newState) {
        if (connection != gatt) return;
        log.accept("ble_link", "status=" + status + " state=" + newState);
        if (status != BluetoothGatt.GATT_SUCCESS || newState == BluetoothProfile.STATE_DISCONNECTED) {
            fail("BLE 连接结束，状态 " + status);
        } else if (newState == BluetoothProfile.STATE_CONNECTED && !discovering) {
            discovering = true;
            progress("发现 GATT 服务");
            if (!gatt.discoverServices()) fail("无法读取 BLE 服务");
        }
    }

    @Override public void onServicesDiscovered(BluetoothGatt gatt, int status) {
        if (connection != gatt || notify != null) return;
        if (status != BluetoothGatt.GATT_SUCCESS) {
            fail("BLE 服务发现失败，状态 " + status);
            return;
        }
        for (BluetoothGattService discovered : gatt.getServices()) {
            StringBuilder summary = new StringBuilder(discovered.getUuid().toString());
            for (BluetoothGattCharacteristic characteristic : discovered.getCharacteristics()) {
                summary.append(' ').append(characteristic.getUuid())
                        .append("/0x").append(Integer.toHexString(characteristic.getProperties()));
            }
            log.accept("ble_gatt", summary.toString());
        }
        BluetoothGattService service = gatt.getService(SERVICE);
        if (service == null) {
            fail("已读取 BLE 服务，未发现杰理服务 AE00");
            return;
        }
        write = service.getCharacteristic(WRITE);
        notify = service.getCharacteristic(NOTIFY);
        if (write == null || (write.getProperties() & BluetoothGattCharacteristic.PROPERTY_WRITE_NO_RESPONSE) == 0
                || notify == null || (notify.getProperties() & BluetoothGattCharacteristic.PROPERTY_NOTIFY) == 0) {
            fail("BLE 服务缺少所需的 AE01 / AE02 特征");
            return;
        }
        // The request fits the default ATT MTU. A larger MTU can carry a full EQ reply.
        progress("协商回复传输大小");
        if (gatt.requestMtu(247)) worker.postDelayed(subscribeAfterMtu, 1200);
        else subscribe();
    }

    @Override public void onMtuChanged(BluetoothGatt gatt, int mtu, int status) {
        if (connection != gatt) return;
        log.accept("ble_mtu", "status=" + status + " mtu=" + mtu);
        if (notify != null) subscribe();
    }

    private void subscribe() {
        worker.removeCallbacks(subscribeAfterMtu);
        BluetoothGatt gatt = connection;
        if (gatt == null || subscription != null) return;
        subscription = notify.getDescriptor(CCC);
        progress("订阅 AE02 通知");
        if (subscription == null || !gatt.setCharacteristicNotification(notify, true) || !enableNotify(gatt)) {
            fail("无法订阅 BLE 回复");
        }
    }

    private boolean enableNotify(BluetoothGatt gatt) {
        byte[] value = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
        if (Build.VERSION.SDK_INT >= 33) return gatt.writeDescriptor(subscription, value) == BluetoothGatt.GATT_SUCCESS;
        return subscription.setValue(value) && gatt.writeDescriptor(subscription);
    }

    @Override public void onDescriptorWrite(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
        if (connection != gatt || descriptor != subscription || sent) return;
        if (status != BluetoothGatt.GATT_SUCCESS) {
            fail("耳机未接受 BLE 通知订阅，状态 " + status);
            return;
        }
        byte[] packet = RcspProbe.EQ.request(sequence);
        int type = BluetoothGattCharacteristic.WRITE_TYPE_NO_RESPONSE;
        boolean queued;
        if (Build.VERSION.SDK_INT >= 33) {
            queued = gatt.writeCharacteristic(write, packet, type) == BluetoothGatt.GATT_SUCCESS;
        } else {
            write.setWriteType(type);
            queued = write.setValue(packet) && gatt.writeCharacteristic(write);
        }
        if (!queued) {
            fail("BLE EQ 查询发送失败");
            return;
        }
        sent = true;
        log.accept("ble_tx", Protocol.hex(packet));
        progress("等待 EQ 回复");
    }

    @Override public void onCharacteristicWrite(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
        if (connection != gatt || characteristic != write) return;
        log.accept("ble_write", "status=" + status);
        if (status != BluetoothGatt.GATT_SUCCESS) {
            fail("BLE EQ 查询发送失败，状态 " + status);
        }
    }

    @Override public void onCharacteristicChanged(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic) {
        if (Build.VERSION.SDK_INT < 33) onCharacteristicChanged(gatt, characteristic, characteristic.getValue());
    }

    @Override public void onCharacteristicChanged(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, byte[] value) {
        if (connection != gatt || !sent || !NOTIFY.equals(characteristic.getUuid()) || value == null) return;
        log.accept("ble_rx", Protocol.hex(value));
        decoder.feed(value);
    }

    private void fail(String message) {
        finish(new RcspProbe.Result(message));
    }

    private void progress(String value) {
        stage = value;
        log.accept("ble_stage", value);
    }

    private void finish(RcspProbe.Result value) {
        close();
        result.accept(value);
    }
}
