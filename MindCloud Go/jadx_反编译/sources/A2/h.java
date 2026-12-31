package A2;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.Build;
import android.os.ParcelUuid;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h extends ScanCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f42a;

    public h(l lVar) {
        this.f42a = lVar;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i4) {
        String str = "onScanFailed: " + l.f(i4);
        l lVar = this.f42a;
        lVar.v(2, str);
        super.onScanFailed(i4);
        HashMap map = new HashMap();
        map.put("advertisements", new ArrayList());
        map.put("success", 0);
        map.put("error_code", Integer.valueOf(i4));
        map.put("error_string", l.f(i4));
        lVar.s("OnScanResponse", map);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e3 A[LOOP:2: B:108:0x01dd->B:110:0x01e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x0208  */
    /* JADX WARN: Code duplicated, block: B:116:0x0212 A[LOOP:3: B:114:0x020c->B:116:0x0212, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x022f  */
    /* JADX WARN: Code duplicated, block: B:122:0x023e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0249  */
    /* JADX WARN: Code duplicated, block: B:126:0x0254  */
    /* JADX WARN: Code duplicated, block: B:129:0x025d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0268  */
    /* JADX WARN: Code duplicated, block: B:134:0x0277  */
    /* JADX WARN: Code duplicated, block: B:136:0x027e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0285  */
    /* JADX WARN: Code duplicated, block: B:141:0x0290  */
    /* JADX WARN: Code duplicated, block: B:56:0x0120  */
    /* JADX WARN: Code duplicated, block: B:77:0x0164  */
    /* JADX WARN: Code duplicated, block: B:93:0x0199  */
    /* JADX WARN: Code duplicated, block: B:95:0x019c  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a9  */
    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i4, ScanResult scanResult) {
        int i5;
        int i6;
        int i7;
        byte[] byteArray;
        List<ParcelUuid> serviceUuids;
        Map<ParcelUuid, byte[]> serviceData;
        HashMap map;
        HashMap map2;
        ArrayList arrayList;
        HashMap map3;
        Iterator<ParcelUuid> it;
        byte[] bytes;
        int i8;
        int i9;
        int i10;
        int i11;
        l lVar = this.f42a;
        ConcurrentHashMap concurrentHashMap = lVar.f44A;
        lVar.v(6, "onScanResult");
        super.onScanResult(i4, scanResult);
        BluetoothDevice device = scanResult.getDevice();
        String address = device.getAddress();
        ScanRecord scanRecord = scanResult.getScanRecord();
        String strC = scanRecord != null ? l.c(scanRecord.getBytes()) : "";
        int i12 = 0;
        if (!((Boolean) lVar.f46C.get("continuous_updates")).booleanValue()) {
            boolean z4 = concurrentHashMap.containsKey(address) && ((String) concurrentHashMap.get(address)).equals(strC);
            concurrentHashMap.put(address, strC);
            if (z4) {
                return;
            }
        }
        String deviceName = scanRecord != null ? scanRecord.getDeviceName() : "";
        List list = (List) lVar.f46C.get("with_keywords");
        if (!list.isEmpty()) {
            if (deviceName == null) {
                return;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (deviceName.contains((String) it2.next())) {
                }
            }
            return;
        }
        if (((Boolean) lVar.f46C.get("continuous_updates")).booleanValue()) {
            ConcurrentHashMap concurrentHashMap2 = lVar.f45B;
            if (concurrentHashMap2.get(address) == null) {
                concurrentHashMap2.put(address, 0);
            }
            int iIntValue = ((Integer) concurrentHashMap2.get(address)).intValue();
            concurrentHashMap2.put(address, Integer.valueOf(iIntValue + 1));
            if (iIntValue % ((Integer) lVar.f46C.get("continuous_divisor")).intValue() != 0) {
                return;
            }
        }
        HashMap map4 = new HashMap();
        ScanRecord scanRecord2 = scanResult.getScanRecord();
        int i13 = Build.VERSION.SDK_INT;
        boolean zIsConnectable = i13 >= 26 ? scanResult.isConnectable() : true;
        String deviceName2 = scanRecord2 != null ? scanRecord2.getDeviceName() : null;
        int txPowerLevel = scanRecord2 != null ? scanRecord2.getTxPowerLevel() : Integer.MIN_VALUE;
        if (scanRecord2 != null) {
            i6 = 1;
            if (i13 >= 33) {
                Map advertisingDataMap = scanRecord2.getAdvertisingDataMap();
                if (advertisingDataMap.containsKey(25)) {
                    byte[] bArr = (byte[]) advertisingDataMap.get(25);
                    if (bArr.length == 2) {
                        i7 = ((bArr[1] & 255) * 256) + (bArr[0] & 255);
                        i5 = 0;
                    } else {
                        i7 = 0;
                        i5 = 0;
                    }
                } else {
                    i7 = 0;
                    i5 = 0;
                }
            } else {
                byte[] bytes2 = scanRecord2.getBytes();
                int i14 = 0;
                while (true) {
                    if (i14 >= bytes2.length || (i10 = bytes2[i14] & 255) <= 0) {
                        i5 = i12;
                    } else {
                        i5 = i12;
                        if (i14 + i10 < bytes2.length && (i11 = bytes2[i14 + 1] & 255) != 0) {
                            if (i11 == 25 && i10 == 3) {
                                i7 = (bytes2[i14 + 2] & 255) | ((bytes2[i14 + 3] & 255) << 8);
                                break;
                            } else {
                                i14 += i10 + 1;
                                i12 = i5;
                            }
                        }
                    }
                }
            }
            if (scanRecord2 != null) {
                bytes = scanRecord2.getBytes();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                i8 = i5;
                while (i8 < bytes.length && (i9 = bytes[i8] & 255) > 0 && i8 + i9 < bytes.length) {
                    if ((bytes[i8 + 1] & 255) != 255 && i9 >= 2) {
                        byteArrayOutputStream.write(bytes, i8 + 2, i9 - 1);
                    }
                    i8 += i9 + 1;
                }
                byteArray = byteArrayOutputStream.toByteArray();
            } else {
                byteArray = null;
            }
            if (scanRecord2 != null) {
                serviceUuids = scanRecord2.getServiceUuids();
            } else {
                serviceUuids = null;
            }
            if (scanRecord2 != null) {
                serviceData = scanRecord2.getServiceData();
            } else {
                serviceData = null;
            }
            map = new HashMap();
            if (byteArray != null && byteArray.length >= 2) {
                int i15 = (byteArray[i5] & 255) | ((255 & byteArray[i6]) << 8);
                int length = byteArray.length - 2;
                byte[] bArr2 = new byte[length];
                System.arraycopy(byteArray, 2, bArr2, i5, length);
                map.put(Integer.valueOf(i15), bArr2);
            }
            map2 = new HashMap();
            if (serviceData != null) {
                for (Map.Entry<ParcelUuid, byte[]> entry : serviceData.entrySet()) {
                    map2.put(l.x(entry.getKey().getUuid()), entry.getValue());
                }
            }
            arrayList = new ArrayList();
            if (serviceUuids != null) {
                it = serviceUuids.iterator();
                while (it.hasNext()) {
                    arrayList.add(l.x(it.next().getUuid()));
                }
            }
            map3 = new HashMap();
            if (device.getAddress() != null) {
                map3.put("remote_id", device.getAddress());
            }
            if (device.getName() != null) {
                map3.put("platform_name", device.getName());
            }
            if (zIsConnectable) {
                map3.put("connectable", Integer.valueOf(i6));
            }
            if (deviceName2 != null) {
                map3.put("adv_name", deviceName2);
            }
            if (txPowerLevel != Integer.MIN_VALUE) {
                map3.put("tx_power_level", Integer.valueOf(txPowerLevel));
            }
            if (i7 != 0) {
                map3.put("appearance", Integer.valueOf(i7));
            }
            if (map.size() != 0) {
                map3.put("manufacturer_data", map);
            }
            if (serviceData != null) {
                map3.put("service_data", map2);
            }
            if (serviceUuids != null) {
                map3.put("service_uuids", arrayList);
            }
            if (scanResult.getRssi() != 0) {
                map3.put("rssi", Integer.valueOf(scanResult.getRssi()));
            }
            map4.put("advertisements", Arrays.asList(map3));
            lVar.s("OnScanResponse", map4);
        }
        i5 = 0;
        i6 = 1;
        i7 = i5;
        if (scanRecord2 != null) {
            bytes = scanRecord2.getBytes();
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            i8 = i5;
            while (i8 < bytes.length) {
                if ((bytes[i8 + 1] & 255) != 255) {
                }
                i8 += i9 + 1;
            }
            byteArray = byteArrayOutputStream2.toByteArray();
        } else {
            byteArray = null;
        }
        if (scanRecord2 != null) {
            serviceUuids = scanRecord2.getServiceUuids();
        } else {
            serviceUuids = null;
        }
        if (scanRecord2 != null) {
            serviceData = scanRecord2.getServiceData();
        } else {
            serviceData = null;
        }
        map = new HashMap();
        if (byteArray != null) {
            int i16 = (byteArray[i5] & 255) | ((255 & byteArray[i6]) << 8);
            int length2 = byteArray.length - 2;
            byte[] bArr3 = new byte[length2];
            System.arraycopy(byteArray, 2, bArr3, i5, length2);
            map.put(Integer.valueOf(i16), bArr3);
        }
        map2 = new HashMap();
        if (serviceData != null) {
            while (r7.hasNext()) {
                map2.put(l.x(entry.getKey().getUuid()), entry.getValue());
            }
        }
        arrayList = new ArrayList();
        if (serviceUuids != null) {
            it = serviceUuids.iterator();
            while (it.hasNext()) {
                arrayList.add(l.x(it.next().getUuid()));
            }
        }
        map3 = new HashMap();
        if (device.getAddress() != null) {
            map3.put("remote_id", device.getAddress());
        }
        if (device.getName() != null) {
            map3.put("platform_name", device.getName());
        }
        if (zIsConnectable) {
            map3.put("connectable", Integer.valueOf(i6));
        }
        if (deviceName2 != null) {
            map3.put("adv_name", deviceName2);
        }
        if (txPowerLevel != Integer.MIN_VALUE) {
            map3.put("tx_power_level", Integer.valueOf(txPowerLevel));
        }
        if (i7 != 0) {
            map3.put("appearance", Integer.valueOf(i7));
        }
        if (map.size() != 0) {
            map3.put("manufacturer_data", map);
        }
        if (serviceData != null) {
            map3.put("service_data", map2);
        }
        if (serviceUuids != null) {
            map3.put("service_uuids", arrayList);
        }
        if (scanResult.getRssi() != 0) {
            map3.put("rssi", Integer.valueOf(scanResult.getRssi()));
        }
        map4.put("advertisements", Arrays.asList(map3));
        lVar.s("OnScanResponse", map4);
    }
}
