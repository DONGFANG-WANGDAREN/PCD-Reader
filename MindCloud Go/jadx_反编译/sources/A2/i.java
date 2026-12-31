package A2;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes.dex */
public final class i extends BluetoothGattCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f43a;

    public i(l lVar) {
        this.f43a = lVar;
    }

    public final boolean a(BluetoothGatt bluetoothGatt, int i4, String str) {
        l lVar = this.f43a;
        ConcurrentHashMap concurrentHashMap = lVar.f64v;
        ConcurrentHashMap concurrentHashMap2 = lVar.u;
        ConcurrentHashMap concurrentHashMap3 = lVar.f62s;
        ConcurrentHashMap concurrentHashMap4 = lVar.x;
        ConcurrentHashMap concurrentHashMap5 = lVar.f63t;
        if (i4 == 2) {
            if (concurrentHashMap5.get(str) != null || concurrentHashMap4.get(str) != null) {
                return false;
            }
            lVar.v(5, "[unexpected connection] disconnecting now");
            concurrentHashMap3.remove(str);
            concurrentHashMap2.remove(str);
            concurrentHashMap.remove(str);
            bluetoothGatt.disconnect();
            bluetoothGatt.close();
            return true;
        }
        if (i4 != 0 || concurrentHashMap5.get(str) != null || concurrentHashMap3.get(str) != null || concurrentHashMap4.get(str) != null) {
            return false;
        }
        lVar.v(5, "[unexpected connection] disconnect complete");
        concurrentHashMap2.remove(str);
        concurrentHashMap.remove(str);
        bluetoothGatt.close();
        return true;
    }

    public final void b(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i4) {
        boolean zEquals = l.x(bluetoothGattCharacteristic.getService().getUuid()).equals("1801");
        l lVar = this.f43a;
        if (zEquals && l.x(bluetoothGattCharacteristic.getUuid()).toUpperCase().equals("2A05")) {
            lVar.s("OnServicesReset", l.h(bluetoothGatt.getDevice()));
        }
        BluetoothGattService bluetoothGattServiceP = l.p(bluetoothGatt, bluetoothGattCharacteristic);
        HashMap map = new HashMap();
        map.put("remote_id", bluetoothGatt.getDevice().getAddress());
        if (bluetoothGattServiceP != null) {
            map.put("primary_service_uuid", l.x(bluetoothGattServiceP.getUuid()));
        }
        map.put("service_uuid", l.x(bluetoothGattCharacteristic.getService().getUuid()));
        map.put("characteristic_uuid", l.x(bluetoothGattCharacteristic.getUuid()));
        map.put("instance_id", Integer.valueOf(l.n(bluetoothGattCharacteristic)));
        map.put("value", bArr);
        j.o(i4 == 0 ? 1 : 0, map, "success", i4, "error_code");
        map.put("error_string", l.d(i4));
        lVar.s("OnCharacteristicReceived", map);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        l lVar = this.f43a;
        lVar.v(5, "onCharacteristicChanged:");
        lVar.v(5, "  chr: " + l.x(bluetoothGattCharacteristic.getUuid()));
        b(bluetoothGatt, bluetoothGattCharacteristic, bArr, 0);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i4) {
        int i5 = i4 == 0 ? 5 : 2;
        l lVar = this.f43a;
        lVar.v(i5, "onCharacteristicRead:");
        lVar.v(i5, "  chr: " + l.x(bluetoothGattCharacteristic.getUuid()));
        lVar.v(i5, "  status: " + l.d(i4) + " (" + i4 + ")");
        StringBuilder sb = new StringBuilder("  instanceId: ");
        sb.append(l.n(bluetoothGattCharacteristic));
        lVar.v(i5, sb.toString());
        b(bluetoothGatt, bluetoothGattCharacteristic, bArr, i4);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i4) {
        int i5 = i4 == 0 ? 5 : 2;
        l lVar = this.f43a;
        lVar.v(i5, "onCharacteristicWrite:");
        lVar.v(i5, "  chr: " + l.x(bluetoothGattCharacteristic.getUuid()));
        lVar.v(i5, "  status: " + l.d(i4) + " (" + i4 + ")");
        BluetoothGattService bluetoothGattServiceP = l.p(bluetoothGatt, bluetoothGattCharacteristic);
        String address = bluetoothGatt.getDevice().getAddress();
        String strX = bluetoothGattServiceP != null ? l.x(bluetoothGattServiceP.getUuid()) : "";
        String strX2 = l.x(bluetoothGattCharacteristic.getService().getUuid());
        String strX3 = l.x(bluetoothGattCharacteristic.getUuid());
        Integer numValueOf = Integer.valueOf(l.n(bluetoothGattCharacteristic));
        byte[] bArr = (byte[]) lVar.y.remove(address + ":" + strX + ":" + strX2 + ":" + strX3 + ":" + numValueOf);
        if (bArr == null) {
            bArr = new byte[0];
        }
        HashMap map = new HashMap();
        map.put("remote_id", address);
        if (bluetoothGattServiceP != null) {
            map.put("primary_service_uuid", l.x(bluetoothGattServiceP.getUuid()));
        }
        map.put("service_uuid", strX2);
        map.put("characteristic_uuid", strX3);
        map.put("instance_id", numValueOf);
        map.put("value", bArr);
        j.o(i4 == 0 ? 1 : 0, map, "success", i4, "error_code");
        map.put("error_string", l.d(i4));
        lVar.s("OnCharacteristicWritten", map);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i4, int i5) {
        String str;
        l lVar = this.f43a;
        ConcurrentHashMap concurrentHashMap = lVar.f63t;
        ConcurrentHashMap concurrentHashMap2 = lVar.f62s;
        Semaphore semaphore = lVar.f61r;
        int i6 = 0;
        boolean z4 = false;
        while (!z4) {
            try {
                try {
                    semaphore.acquire();
                    z4 = true;
                } catch (InterruptedException unused) {
                    lVar.v(2, "failed to acquire mutex, retrying");
                }
            } catch (Throwable th) {
                semaphore.release();
                throw th;
            }
        }
        StringBuilder sb = new StringBuilder("onConnectionStateChange:");
        if (i5 == 0) {
            str = "disconnected";
        } else if (i5 == 1) {
            str = "connecting";
        } else if (i5 == 2) {
            str = "connected";
        } else if (i5 != 3) {
            str = "UNKNOWN_CONNECTION_STATE (" + i5 + ")";
        } else {
            str = "disconnecting";
        }
        sb.append(str);
        lVar.v(5, sb.toString());
        lVar.v(5, "  status: " + l.e(i4));
        if (i5 != 2 && i5 != 0) {
            semaphore.release();
            return;
        }
        String address = bluetoothGatt.getDevice().getAddress();
        if (a(bluetoothGatt, i5, address)) {
            semaphore.release();
            return;
        }
        if (i5 == 2) {
            concurrentHashMap2.put(address, bluetoothGatt);
            concurrentHashMap.remove(address);
            lVar.f65w.put(address, 23);
        }
        if (i5 == 0) {
            concurrentHashMap2.remove(address);
            concurrentHashMap.remove(address);
            lVar.u.remove(address);
            lVar.f64v.remove(address);
            if (lVar.x.containsKey(address)) {
                lVar.v(5, "autoconnect is true. skipping gatt.close()");
            } else {
                bluetoothGatt.close();
            }
        }
        HashMap map = new HashMap();
        map.put("remote_id", address);
        if (i5 == 2) {
            i6 = 1;
        }
        map.put("connection_state", Integer.valueOf(i6));
        map.put("disconnect_reason_code", Integer.valueOf(i4));
        map.put("disconnect_reason_string", l.e(i4));
        lVar.s("OnConnectionStateChanged", map);
        semaphore.release();
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i4, byte[] bArr) {
        int i5 = i4 == 0 ? 5 : 2;
        l lVar = this.f43a;
        lVar.v(i5, "onDescriptorRead:");
        lVar.v(i5, "  chr: " + l.x(bluetoothGattDescriptor.getCharacteristic().getUuid()));
        lVar.v(i5, "  desc: " + l.x(bluetoothGattDescriptor.getUuid()));
        lVar.v(i5, "  status: " + l.d(i4) + " (" + i4 + ")");
        BluetoothGattService bluetoothGattServiceP = l.p(bluetoothGatt, bluetoothGattDescriptor.getCharacteristic());
        HashMap map = new HashMap();
        map.put("remote_id", bluetoothGatt.getDevice().getAddress());
        if (bluetoothGattServiceP != null) {
            map.put("primary_service_uuid", l.x(bluetoothGattServiceP.getUuid()));
        }
        map.put("service_uuid", l.x(bluetoothGattDescriptor.getCharacteristic().getService().getUuid()));
        map.put("characteristic_uuid", l.x(bluetoothGattDescriptor.getCharacteristic().getUuid()));
        map.put("descriptor_uuid", l.x(bluetoothGattDescriptor.getUuid()));
        map.put("instance_id", Integer.valueOf(l.n(bluetoothGattDescriptor.getCharacteristic())));
        map.put("value", bArr);
        j.o(i4 == 0 ? 1 : 0, map, "success", i4, "error_code");
        map.put("error_string", l.d(i4));
        lVar.s("OnDescriptorRead", map);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i4) {
        int i5 = i4 == 0 ? 5 : 2;
        l lVar = this.f43a;
        lVar.v(i5, "onDescriptorWrite:");
        lVar.v(i5, "  chr: " + l.x(bluetoothGattDescriptor.getCharacteristic().getUuid()));
        lVar.v(i5, "  desc: " + l.x(bluetoothGattDescriptor.getUuid()));
        lVar.v(i5, "  status: " + l.d(i4) + " (" + i4 + ")");
        BluetoothGattService bluetoothGattServiceP = l.p(bluetoothGatt, bluetoothGattDescriptor.getCharacteristic());
        String address = bluetoothGatt.getDevice().getAddress();
        String strX = bluetoothGattServiceP != null ? l.x(bluetoothGattServiceP.getUuid()) : "";
        String strX2 = l.x(bluetoothGattDescriptor.getCharacteristic().getService().getUuid());
        String strX3 = l.x(bluetoothGattDescriptor.getCharacteristic().getUuid());
        Integer numValueOf = Integer.valueOf(l.n(bluetoothGattDescriptor.getCharacteristic()));
        String strX4 = l.x(bluetoothGattDescriptor.getUuid());
        StringBuilder sb = new StringBuilder();
        sb.append(address);
        sb.append(":");
        sb.append(strX);
        sb.append(":");
        sb.append(strX2);
        sb.append(":");
        sb.append(strX3);
        sb.append(":");
        sb.append(numValueOf);
        byte[] bArr = (byte[]) lVar.f66z.remove(p066q.a.f(sb, ":", strX4));
        if (bArr == null) {
            bArr = new byte[0];
        }
        HashMap map = new HashMap();
        map.put("remote_id", address);
        if (bluetoothGattServiceP != null) {
            map.put("primary_service_uuid", l.x(bluetoothGattServiceP.getUuid()));
        }
        map.put("service_uuid", strX2);
        map.put("characteristic_uuid", strX3);
        map.put("descriptor_uuid", strX4);
        map.put("instance_id", Integer.valueOf(l.n(bluetoothGattDescriptor.getCharacteristic())));
        map.put("value", bArr);
        j.o(i4 == 0 ? 1 : 0, map, "success", i4, "error_code");
        map.put("error_string", l.d(i4));
        lVar.s("OnDescriptorWritten", map);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onMtuChanged(BluetoothGatt bluetoothGatt, int i4, int i5) {
        int i6 = i5 == 0 ? 5 : 2;
        l lVar = this.f43a;
        lVar.v(i6, "onMtuChanged:");
        lVar.v(i6, "  mtu: " + i4);
        lVar.v(i6, "  status: " + l.d(i5) + " (" + i5 + ")");
        String address = bluetoothGatt.getDevice().getAddress();
        lVar.f65w.put(address, Integer.valueOf(i4));
        HashMap map = new HashMap();
        map.put("remote_id", address);
        map.put("mtu", Integer.valueOf(i4));
        j.o(i5 == 0 ? 1 : 0, map, "success", i5, "error_code");
        map.put("error_string", l.d(i5));
        lVar.s("OnMtuChanged", map);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i4, int i5) {
        int i6 = i5 == 0 ? 5 : 2;
        l lVar = this.f43a;
        lVar.v(i6, "onReadRemoteRssi:");
        lVar.v(i6, "  rssi: " + i4);
        lVar.v(i6, "  status: " + l.d(i5) + " (" + i5 + ")");
        HashMap map = new HashMap();
        map.put("remote_id", bluetoothGatt.getDevice().getAddress());
        map.put("rssi", Integer.valueOf(i4));
        j.o(i5 == 0 ? 1 : 0, map, "success", i5, "error_code");
        map.put("error_string", l.d(i5));
        lVar.s("OnReadRssi", map);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i4) {
        int i5 = i4 == 0 ? 5 : 2;
        l lVar = this.f43a;
        lVar.v(i5, "onReliableWriteCompleted:");
        lVar.v(i5, "  status: " + l.d(i4) + " (" + i4 + ")");
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i4) {
        int i5 = i4 == 0 ? 5 : 2;
        l lVar = this.f43a;
        lVar.v(i5, "onServicesDiscovered:");
        lVar.v(i5, "  count: " + bluetoothGatt.getServices().size());
        lVar.v(i5, "  status: " + i4 + l.d(i4));
        ArrayList arrayList = new ArrayList();
        for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
            arrayList.add(l.i(bluetoothGatt.getDevice(), bluetoothGattService, null, bluetoothGatt));
            Iterator<BluetoothGattService> it = bluetoothGattService.getIncludedServices().iterator();
            while (it.hasNext()) {
                arrayList.add(l.i(bluetoothGatt.getDevice(), it.next(), bluetoothGattService, bluetoothGatt));
            }
        }
        HashMap map = new HashMap();
        map.put("remote_id", bluetoothGatt.getDevice().getAddress());
        map.put("services", arrayList);
        j.o(i4 == 0 ? 1 : 0, map, "success", i4, "error_code");
        map.put("error_string", l.d(i4));
        lVar.s("OnDiscoveredServices", map);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, bluetoothGattCharacteristic.getValue());
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i4) {
        onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, bluetoothGattCharacteristic.getValue(), i4);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i4) {
        onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i4, bluetoothGattDescriptor.getValue());
    }
}
