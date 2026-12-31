package A2;

import android.app.Activity;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelUuid;
import android.provider.Settings;
import android.util.Log;
import h3.m;
import h3.n;
import h3.o;
import h3.p;
import h3.r;
import h3.s;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public class l implements p018d3.b, n, s, r, p022e3.a {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public h f52I;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Application f55k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f56l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public BluetoothManager f57m;
    public BluetoothAdapter n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p018d3.a f59p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p022e3.b f60q;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f54K = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f58o = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Semaphore f61r = new Semaphore(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ConcurrentHashMap f62s = new ConcurrentHashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ConcurrentHashMap f63t = new ConcurrentHashMap();
    public final ConcurrentHashMap u = new ConcurrentHashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ConcurrentHashMap f64v = new ConcurrentHashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConcurrentHashMap f65w = new ConcurrentHashMap();
    public final ConcurrentHashMap x = new ConcurrentHashMap();
    public final ConcurrentHashMap y = new ConcurrentHashMap();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ConcurrentHashMap f66z = new ConcurrentHashMap();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ConcurrentHashMap f44A = new ConcurrentHashMap();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ConcurrentHashMap f45B = new ConcurrentHashMap();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public HashMap f46C = new HashMap();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final HashMap f47D = new HashMap();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f48E = 1452;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final g f49F = new g(this, 0);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final g f50G = new g(this, 1);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final g f51H = new g(this, 2);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final i f53J = new i(this);

    public static String c(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b5 : bArr) {
            sb.append(Character.forDigit((b5 >> 4) & 15, 16));
            sb.append(Character.forDigit(b5 & 15, 16));
        }
        return sb.toString();
    }

    public static String d(int i4) {
        if (i4 == 257) {
            return "GATT_FAILURE";
        }
        switch (i4) {
            case 0:
                return "GATT_SUCCESS";
            case 1:
                return "GATT_INVALID_HANDLE";
            case 2:
                return "GATT_READ_NOT_PERMITTED";
            case 3:
                return "GATT_WRITE_NOT_PERMITTED";
            case 4:
                return "GATT_INVALID_PDU";
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return "GATT_INSUFFICIENT_AUTHENTICATION";
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return "GATT_REQUEST_NOT_SUPPORTED";
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return "GATT_INVALID_OFFSET";
            case 8:
                return "GATT_INSUFFICIENT_AUTHORIZATION";
            case 9:
                return "GATT_PREPARE_QUEUE_FULL";
            case 10:
                return "GATT_ATTR_NOT_FOUND";
            case 11:
                return "GATT_ATTR_NOT_LONG";
            case 12:
                return "GATT_INSUFFICIENT_KEY_SIZE";
            case 13:
                return "GATT_INVALID_ATTRIBUTE_LENGTH";
            case 14:
                return "GATT_UNLIKELY";
            case SentryLockReason.ANY /* 15 */:
                return "GATT_INSUFFICIENT_ENCRYPTION";
            case 16:
                return "GATT_UNSUPPORTED_GROUP";
            case 17:
                return "GATT_INSUFFICIENT_RESOURCES";
            default:
                switch (i4) {
                    case 128:
                        return "GATT_NO_RESOURCES";
                    case 129:
                        return "GATT_INTERNAL_ERROR";
                    case 130:
                        return "GATT_WRONG_STATE";
                    case 131:
                        return "GATT_DB_FULL";
                    case 132:
                        return "GATT_BUSY";
                    case 133:
                        return "GATT_ERROR";
                    case 134:
                        return "GATT_CMD_STARTED";
                    case 135:
                        return "GATT_ILLEGAL_PARAMETER";
                    case 136:
                        return "GATT_PENDING";
                    case 137:
                        return "GATT_AUTH_FAIL";
                    case 138:
                        return "GATT_MORE";
                    case 139:
                        return "GATT_INVALID_CFG";
                    case 140:
                        return "GATT_SERVICE_STARTED";
                    case 141:
                        return "GATT_ENCRYPTED_NO_MITM";
                    case 142:
                        return "GATT_NOT_ENCRYPTED";
                    case 143:
                        return "GATT_CONNECTION_CONGESTED";
                    default:
                        return j.j("UNKNOWN_GATT_ERROR (", i4, ")");
                }
        }
    }

    public static String e(int i4) {
        if (i4 == 133) {
            return "ANDROID_SPECIFIC_ERROR";
        }
        if (i4 == 143) {
            return "GATT_CONNECTION_CONGESTED";
        }
        if (i4 == 147) {
            return "GATT_CONNECTION_TIMEOUT";
        }
        if (i4 == 257) {
            return "FAILURE_REGISTERING_CLIENT";
        }
        switch (i4) {
            case 0:
                return "SUCCESS";
            case 1:
                return "UNKNOWN_COMMAND";
            case 2:
                return "UNKNOWN_CONNECTION_IDENTIFIER";
            case 3:
                return "HARDWARE_FAILURE";
            case 4:
                return "PAGE_TIMEOUT";
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return "AUTHENTICATION_FAILURE";
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return "PIN_OR_KEY_MISSING";
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return "MEMORY_FULL";
            case 8:
                return "LINK_SUPERVISION_TIMEOUT";
            case 9:
                return "CONNECTION_LIMIT_EXCEEDED";
            case 10:
                return "MAX_NUM_OF_CONNECTIONS_EXCEEDED";
            case 11:
                return "CONNECTION_ALREADY_EXISTS";
            case 12:
                return "COMMAND_DISALLOWED";
            case 13:
                return "CONNECTION_REJECTED_LIMITED_RESOURCES";
            case 14:
                return "CONNECTION_REJECTED_SECURITY_REASONS";
            case SentryLockReason.ANY /* 15 */:
                return "CONNECTION_REJECTED_UNACCEPTABLE_MAC_ADDRESS";
            case 16:
                return "CONNECTION_ACCEPT_TIMEOUT_EXCEEDED";
            case 17:
                return "UNSUPPORTED_PARAMETER_VALUE";
            case 18:
                return "INVALID_COMMAND_PARAMETERS";
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "REMOTE_USER_TERMINATED_CONNECTION";
            case 20:
                return "REMOTE_DEVICE_TERMINATED_CONNECTION_LOW_RESOURCES";
            case 21:
                return "REMOTE_DEVICE_TERMINATED_CONNECTION_POWER_OFF";
            case 22:
                return "CONNECTION_TERMINATED_BY_LOCAL_HOST";
            case 23:
                return "REPEATED_ATTEMPTS";
            case 24:
                return "PAIRING_NOT_ALLOWED";
            case 25:
                return "UNKNOWN_LMP_PDU";
            case 26:
                return "UNSUPPORTED_REMOTE_FEATURE";
            case 27:
                return "SCO_OFFSET_REJECTED";
            case 28:
                return "SCO_INTERVAL_REJECTED";
            case 29:
                return "SCO_AIR_MODE_REJECTED";
            case 30:
                return "INVALID_LMP_OR_LL_PARAMETERS";
            case 31:
                return "UNSPECIFIED";
            case 32:
                return "UNSUPPORTED_LMP_OR_LL_PARAMETER_VALUE";
            case 33:
                return "ROLE_CHANGE_NOT_ALLOWED";
            case 34:
                return "LMP_OR_LL_RESPONSE_TIMEOUT";
            case 35:
                return "LMP_OR_LL_ERROR_TRANS_COLLISION";
            case 36:
                return "LMP_PDU_NOT_ALLOWED";
            case 37:
                return "ENCRYPTION_MODE_NOT_ACCEPTABLE";
            case 38:
                return "LINK_KEY_CANNOT_BE_EXCHANGED";
            case 39:
                return "REQUESTED_QOS_NOT_SUPPORTED";
            case 40:
                return "INSTANT_PASSED";
            case 41:
                return "PAIRING_WITH_UNIT_KEY_NOT_SUPPORTED";
            case 42:
                return "DIFFERENT_TRANSACTION_COLLISION";
            case 43:
                return "UNDEFINED_0x2B";
            case 44:
                return "QOS_UNACCEPTABLE_PARAMETER";
            case 45:
                return "QOS_REJECTED";
            case 46:
                return "CHANNEL_CLASSIFICATION_NOT_SUPPORTED";
            case 47:
                return "INSUFFICIENT_SECURITY";
            case 48:
                return "PARAMETER_OUT_OF_RANGE";
            case 49:
                return "UNDEFINED_0x31";
            case 50:
                return "ROLE_SWITCH_PENDING";
            case 51:
                return "UNDEFINED_0x33";
            case 52:
                return "RESERVED_SLOT_VIOLATION";
            case 53:
                return "ROLE_SWITCH_FAILED";
            case 54:
                return "INQUIRY_RESPONSE_TOO_LARGE";
            case 55:
                return "SECURE_SIMPLE_PAIRING_NOT_SUPPORTED";
            case 56:
                return "HOST_BUSY_PAIRING";
            case 57:
                return "CONNECTION_REJECTED_NO_SUITABLE_CHANNEL";
            case 58:
                return "CONTROLLER_BUSY";
            case 59:
                return "UNACCEPTABLE_CONNECTION_PARAMETERS";
            case 60:
                return "ADVERTISING_TIMEOUT";
            case 61:
                return "CONNECTION_TERMINATED_MIC_FAILURE";
            case 62:
                return "CONNECTION_FAILED_ESTABLISHMENT";
            case 63:
                return "MAC_CONNECTION_FAILED";
            case 64:
                return "COARSE_CLOCK_ADJUSTMENT_REJECTED";
            case 65:
                return "TYPE0_SUBMAP_NOT_DEFINED";
            case 66:
                return "UNKNOWN_ADVERTISING_IDENTIFIER";
            case 67:
                return "LIMIT_REACHED";
            case 68:
                return "OPERATION_CANCELLED_BY_HOST";
            case 69:
                return "PACKET_TOO_LONG";
            default:
                return j.j("UNKNOWN_HCI_ERROR (", i4, ")");
        }
    }

    public static String f(int i4) {
        switch (i4) {
            case 1:
                return "SCAN_FAILED_ALREADY_STARTED";
            case 2:
                return "SCAN_FAILED_APPLICATION_REGISTRATION_FAILED";
            case 3:
                return "SCAN_FAILED_INTERNAL_ERROR";
            case 4:
                return "SCAN_FAILED_FEATURE_UNSUPPORTED";
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return "SCAN_FAILED_OUT_OF_HARDWARE_RESOURCES";
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return "SCAN_FAILED_SCANNING_TOO_FREQUENTLY";
            default:
                return j.j("UNKNOWN_SCAN_ERROR (", i4, ")");
        }
    }

    public static String g(int i4) {
        if (i4 == 0) {
            return "SUCCESS";
        }
        if (i4 == 1) {
            return "ERROR_BLUETOOTH_NOT_ENABLED";
        }
        if (i4 == 2) {
            return "ERROR_BLUETOOTH_NOT_ALLOWED";
        }
        if (i4 == 3) {
            return "ERROR_DEVICE_NOT_BONDED";
        }
        if (i4 == 6) {
            return "ERROR_MISSING_BLUETOOTH_CONNECT_PERMISSION";
        }
        if (i4 == Integer.MAX_VALUE) {
            return "ERROR_UNKNOWN";
        }
        if (i4 == 200) {
            return "ERROR_GATT_WRITE_NOT_ALLOWED";
        }
        if (i4 == 201) {
            return "ERROR_GATT_WRITE_REQUEST_BUSY";
        }
        switch (i4) {
            case 9:
                return "ERROR_PROFILE_SERVICE_NOT_BOUND";
            case 10:
                return "FEATURE_SUPPORTED";
            case 11:
                return "FEATURE_NOT_SUPPORTED";
            default:
                return j.j("UNKNOWN_BLE_ERROR (", i4, ")");
        }
    }

    public static HashMap h(BluetoothDevice bluetoothDevice) {
        HashMap map = new HashMap();
        map.put("remote_id", bluetoothDevice.getAddress());
        map.put("platform_name", bluetoothDevice.getName());
        return map;
    }

    public static HashMap i(BluetoothDevice bluetoothDevice, BluetoothGattService bluetoothGattService, BluetoothGattService bluetoothGattService2, BluetoothGatt bluetoothGatt) {
        ArrayList arrayList = new ArrayList();
        for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
            ArrayList arrayList2 = new ArrayList();
            for (BluetoothGattDescriptor bluetoothGattDescriptor : bluetoothGattCharacteristic.getDescriptors()) {
                BluetoothGattService bluetoothGattServiceP = p(bluetoothGatt, bluetoothGattDescriptor.getCharacteristic());
                HashMap map = new HashMap();
                map.put("remote_id", bluetoothDevice.getAddress());
                if (bluetoothGattServiceP != null) {
                    map.put("primary_service_uuid", x(bluetoothGattServiceP.getUuid()));
                }
                map.put("service_uuid", x(bluetoothGattDescriptor.getCharacteristic().getService().getUuid()));
                map.put("descriptor_uuid", x(bluetoothGattDescriptor.getUuid()));
                map.put("characteristic_uuid", x(bluetoothGattDescriptor.getCharacteristic().getUuid()));
                map.put("instance_id", Integer.valueOf(n(bluetoothGattDescriptor.getCharacteristic())));
                arrayList2.add(map);
            }
            BluetoothGattService bluetoothGattServiceP2 = p(bluetoothGatt, bluetoothGattCharacteristic);
            HashMap map2 = new HashMap();
            map2.put("remote_id", bluetoothDevice.getAddress());
            if (bluetoothGattServiceP2 != null) {
                map2.put("primary_service_uuid", x(bluetoothGattServiceP2.getUuid()));
            }
            map2.put("service_uuid", x(bluetoothGattCharacteristic.getService().getUuid()));
            map2.put("characteristic_uuid", x(bluetoothGattCharacteristic.getUuid()));
            map2.put("instance_id", Integer.valueOf(n(bluetoothGattCharacteristic)));
            map2.put("descriptors", arrayList2);
            int properties = bluetoothGattCharacteristic.getProperties();
            HashMap map3 = new HashMap();
            int i4 = 0;
            map3.put("broadcast", Integer.valueOf((properties & 1) != 0 ? 1 : 0));
            map3.put("read", Integer.valueOf((properties & 2) != 0 ? 1 : 0));
            map3.put("write_without_response", Integer.valueOf((properties & 4) != 0 ? 1 : 0));
            map3.put("write", Integer.valueOf((properties & 8) != 0 ? 1 : 0));
            map3.put("notify", Integer.valueOf((properties & 16) != 0 ? 1 : 0));
            map3.put("indicate", Integer.valueOf((properties & 32) != 0 ? 1 : 0));
            map3.put("authenticated_signed_writes", Integer.valueOf((properties & 64) != 0 ? 1 : 0));
            map3.put("extended_properties", Integer.valueOf((properties & 128) != 0 ? 1 : 0));
            map3.put("notify_encryption_required", Integer.valueOf((properties & 256) != 0 ? 1 : 0));
            if ((properties & 512) != 0) {
                i4 = 1;
            }
            map3.put("indicate_encryption_required", Integer.valueOf(i4));
            map2.put("properties", map3);
            arrayList.add(map2);
        }
        HashMap map4 = new HashMap();
        map4.put("remote_id", bluetoothDevice.getAddress());
        if (bluetoothGattService2 != null) {
            map4.put("primary_service_uuid", x(bluetoothGattService2.getUuid()));
        }
        map4.put("service_uuid", x(bluetoothGattService.getUuid()));
        map4.put("characteristics", arrayList);
        return map4;
    }

    public static int j(int i4) {
        if (i4 != 0) {
            return i4 != 1 ? 2 : 1;
        }
        return 0;
    }

    public static BluetoothGattDescriptor m(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BluetoothGattDescriptor bluetoothGattDescriptor = (BluetoothGattDescriptor) it.next();
            if (w(bluetoothGattDescriptor.getUuid()).equals(w(str))) {
                return bluetoothGattDescriptor;
            }
        }
        return null;
    }

    public static int n(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        BluetoothGattService service = bluetoothGattCharacteristic.getService();
        if (service == null) {
            return 0;
        }
        UUID uuid = bluetoothGattCharacteristic.getUuid();
        Integer numValueOf = null;
        int i4 = 0;
        for (BluetoothGattCharacteristic bluetoothGattCharacteristic2 : service.getCharacteristics()) {
            if (uuid.equals(bluetoothGattCharacteristic2.getUuid())) {
                i4++;
                if (bluetoothGattCharacteristic2 == bluetoothGattCharacteristic) {
                    numValueOf = Integer.valueOf(bluetoothGattCharacteristic2.getInstanceId());
                }
            }
        }
        if (i4 <= 1 || numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    public static BluetoothGattService p(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        BluetoothGattService service = bluetoothGattCharacteristic.getService();
        if (service.getType() == 0) {
            return null;
        }
        for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
            Iterator<BluetoothGattService> it = bluetoothGattService.getIncludedServices().iterator();
            while (it.hasNext()) {
                if (it.next().getUuid().equals(service.getUuid())) {
                    return bluetoothGattService;
                }
            }
        }
        return null;
    }

    public static BluetoothGattService r(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BluetoothGattService bluetoothGattService = (BluetoothGattService) it.next();
            if (w(bluetoothGattService.getUuid()).equals(w(str))) {
                return bluetoothGattService;
            }
        }
        return null;
    }

    public static T2.d u(BluetoothGatt bluetoothGatt, String str, String str2, String str3, Integer num) {
        BluetoothGattService bluetoothGattServiceR;
        BluetoothGattCharacteristic next;
        boolean z4 = str != null;
        if (str == null) {
            str = str2;
        }
        BluetoothGattService bluetoothGattServiceR2 = r(str, bluetoothGatt.getServices());
        Object obj = null;
        if (bluetoothGattServiceR2 == null) {
            return new T2.d(1, obj, p066q.a.d("primary service not found '", str, "'"));
        }
        if (z4) {
            bluetoothGattServiceR = r(str2, bluetoothGattServiceR2.getIncludedServices());
            if (bluetoothGattServiceR == null) {
                return new T2.d(1, obj, "secondary service not found '" + str2 + "' (primary service '" + str + "')");
            }
        } else {
            bluetoothGattServiceR = null;
        }
        if (bluetoothGattServiceR != null) {
            bluetoothGattServiceR2 = bluetoothGattServiceR;
        }
        Iterator<BluetoothGattCharacteristic> it = bluetoothGattServiceR2.getCharacteristics().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (w(next.getUuid()).equals(w(str3)) && n(next) == num.intValue()) {
                break;
            }
        }
        if (next != null) {
            return new T2.d(1, next, obj);
        }
        return new T2.d(1, obj, "characteristic not found in service (chr: '" + str3 + "' svc: '" + str2 + "')");
    }

    public static String w(Object obj) {
        if (!(obj instanceof UUID) && !(obj instanceof String)) {
            throw new IllegalArgumentException("input must be UUID or String");
        }
        String string = obj.toString();
        if (string.length() != 4) {
            return string.length() == 8 ? string.concat("-0000-1000-8000-00805f9b34fb").toLowerCase() : string.toLowerCase();
        }
        return ("0000" + string + "-0000-1000-8000-00805f9b34fb").toLowerCase();
    }

    public static String x(UUID uuid) {
        String strW = w(uuid);
        boolean zStartsWith = strW.startsWith("0000");
        boolean zEndsWith = strW.endsWith("-0000-1000-8000-00805f9b34fb");
        if (zStartsWith && zEndsWith) {
            return strW.substring(4, 8);
        }
        return zEndsWith ? strW.substring(0, 8) : strW;
    }

    @Override // h3.r
    public final boolean a(int i4, int i5, Intent intent) {
        if (i4 != 13106) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("user_accepted", Boolean.valueOf(i5 == -1));
        s("OnTurnOnResponse", map);
        return true;
    }

    @Override // h3.s
    public final boolean b(int i4, String[] strArr, int[] iArr) {
        Integer numValueOf = Integer.valueOf(i4);
        HashMap map = this.f47D;
        k kVar = (k) map.get(numValueOf);
        map.remove(Integer.valueOf(i4));
        if (kVar == null || iArr.length <= 0) {
            return false;
        }
        for (int i5 = 0; i5 < iArr.length; i5++) {
            if (iArr[i5] != 0) {
                kVar.a(strArr[i5], false);
                return true;
            }
        }
        kVar.a(null, true);
        return true;
    }

    public final void k(String str) {
        v(5, "disconnectAllDevices(" + str + ")");
        HashMap map = new HashMap();
        ConcurrentHashMap concurrentHashMap = this.f62s;
        map.putAll(concurrentHashMap);
        ConcurrentHashMap concurrentHashMap2 = this.x;
        map.putAll(concurrentHashMap2);
        for (BluetoothGatt bluetoothGatt : map.values()) {
            if (str == "adapterTurnOff") {
                this.f53J.onConnectionStateChange(bluetoothGatt, 0, 0);
            } else {
                String address = bluetoothGatt.getDevice().getAddress();
                v(5, "calling disconnect: " + address);
                bluetoothGatt.disconnect();
                v(5, "calling close: " + address);
                bluetoothGatt.close();
            }
        }
        concurrentHashMap.clear();
        this.f63t.clear();
        this.u.clear();
        this.f64v.clear();
        this.f65w.clear();
        this.y.clear();
        this.f66z.clear();
        concurrentHashMap2.clear();
    }

    public final void l(ArrayList arrayList, k kVar) {
        if (this.f55k == null) {
            kVar.a("Application Context is null", false);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null && k2.a.h(this.f55k, str) != 0) {
                arrayList2.add(str);
            }
        }
        if (arrayList2.isEmpty()) {
            kVar.a(null, true);
            return;
        }
        if (arrayList2.isEmpty()) {
            kVar.a(null, true);
            return;
        }
        this.f47D.put(Integer.valueOf(this.f48E), kVar);
        k2.a.E((Activity) ((W0) this.f60q).f7003k, (String[]) arrayList2.toArray(new String[0]), this.f48E);
        this.f48E++;
    }

    public final int o(int i4, String str, boolean z4) {
        if (i4 != 1 && z4) {
            return 512;
        }
        Integer num = (Integer) this.f65w.get(str);
        if (num == null) {
            num = 23;
        }
        return Math.min(num.intValue() - 3, 512);
    }

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        v(5, "onAttachedToActivity");
        this.f60q = bVar;
        ((W0) bVar).b(this);
        ((W0) this.f60q).a(this);
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        v(5, "onAttachedToEngine");
        this.f59p = aVar;
        this.f55k = (Application) aVar.f5010a;
        p pVar = new p(aVar.f5011b, "flutter_blue_plus/methods");
        this.f56l = pVar;
        pVar.b(this);
        this.f55k.registerReceiver(this.f49F, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        this.f55k.registerReceiver(this.f50G, new IntentFilter("android.bluetooth.device.action.PAIRING_REQUEST"));
        this.f55k.registerReceiver(this.f51H, new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED"));
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        v(5, "onDetachedFromActivity");
        ((HashSet) ((W0) this.f60q).f7005m).remove(this);
        this.f60q = null;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        v(5, "onDetachedFromActivityForConfigChanges");
        onDetachedFromActivity();
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        BluetoothLeScanner bluetoothLeScanner;
        v(5, "onDetachedFromEngine");
        s("OnDetachedFromEngine", new HashMap());
        this.f59p = null;
        BluetoothAdapter bluetoothAdapter = this.n;
        if (bluetoothAdapter != null && this.f58o && (bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner()) != null) {
            v(5, "calling stopScan (OnDetachedFromEngine)");
            bluetoothLeScanner.stopScan(q());
            this.f58o = false;
        }
        k("onDetachedFromEngine");
        this.f55k.unregisterReceiver(this.f51H);
        this.f55k.unregisterReceiver(this.f50G);
        this.f55k.unregisterReceiver(this.f49F);
        this.f55k = null;
        this.f56l.b(null);
        this.f56l = null;
        this.n = null;
        this.f57m = null;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0296 A[PHI: r24
      0x0296: PHI (r24v32 java.lang.String) = 
      (r24v1 java.lang.String)
      (r24v2 java.lang.String)
      (r24v3 java.lang.String)
      (r24v4 java.lang.String)
      (r24v5 java.lang.String)
      (r24v6 java.lang.String)
      (r24v7 java.lang.String)
      (r24v8 java.lang.String)
      (r24v9 java.lang.String)
      (r24v10 java.lang.String)
      (r24v11 java.lang.String)
      (r24v12 java.lang.String)
      (r24v13 java.lang.String)
      (r24v14 java.lang.String)
      (r24v15 java.lang.String)
      (r24v16 java.lang.String)
      (r24v17 java.lang.String)
      (r24v18 java.lang.String)
      (r24v19 java.lang.String)
      (r24v20 java.lang.String)
      (r24v21 java.lang.String)
      (r24v22 java.lang.String)
      (r24v23 java.lang.String)
      (r24v24 java.lang.String)
      (r24v25 java.lang.String)
      (r24v26 java.lang.String)
      (r24v27 java.lang.String)
      (r24v28 java.lang.String)
      (r24v29 java.lang.String)
      (r24v33 java.lang.String)
     binds: [B:138:0x0291, B:135:0x0284, B:132:0x0278, B:129:0x026b, B:126:0x025f, B:123:0x0254, B:120:0x0249, B:117:0x023e, B:114:0x0230, B:111:0x0224, B:108:0x0219, B:105:0x020c, B:102:0x01fe, B:99:0x01f3, B:96:0x01e5, B:93:0x01d9, B:90:0x01cd, B:87:0x01c1, B:84:0x01b5, B:81:0x01a7, B:78:0x0199, B:75:0x018b, B:72:0x017d, B:69:0x0171, B:66:0x0163, B:63:0x0157, B:60:0x014c, B:57:0x013e, B:54:0x0131, B:45:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:276:0x076e A[Catch: all -> 0x0306, Exception -> 0x0308, TryCatch #9 {Exception -> 0x0308, all -> 0x0306, blocks: (B:143:0x02c6, B:147:0x02d6, B:149:0x02e2, B:150:0x02ed, B:152:0x02fc, B:157:0x030a, B:158:0x0317, B:160:0x0329, B:161:0x0339, B:163:0x034e, B:164:0x0359, B:165:0x0364, B:167:0x0378, B:168:0x0385, B:170:0x038d, B:171:0x0397, B:173:0x03a5, B:174:0x03b6, B:176:0x03be, B:177:0x03cf, B:179:0x03d5, B:180:0x03e1, B:181:0x03ec, B:188:0x0414, B:189:0x042a, B:190:0x0439, B:192:0x043f, B:193:0x044d, B:194:0x0460, B:196:0x0466, B:197:0x047e, B:199:0x04b6, B:200:0x04c0, B:201:0x04ce, B:203:0x04d4, B:204:0x04ee, B:205:0x051a, B:207:0x053a, B:208:0x0544, B:210:0x054e, B:211:0x055a, B:212:0x0565, B:214:0x0571, B:215:0x057b, B:217:0x0581, B:218:0x058d, B:219:0x0598, B:221:0x05b8, B:222:0x05c2, B:224:0x05c8, B:225:0x05d4, B:226:0x05df, B:228:0x0623, B:229:0x062d, B:231:0x0637, B:232:0x0641, B:234:0x064b, B:235:0x0668, B:237:0x0674, B:241:0x069d, B:245:0x06a8, B:251:0x06b9, B:254:0x06c9, B:256:0x06d7, B:259:0x06dd, B:261:0x06e1, B:265:0x06ea, B:267:0x0720, B:269:0x0726, B:276:0x076e, B:270:0x074a, B:272:0x0750, B:273:0x075c, B:275:0x0762, B:262:0x06e4, B:277:0x0779, B:279:0x07b9, B:280:0x07c5, B:282:0x07d1, B:283:0x07db, B:285:0x07e9, B:286:0x080e, B:288:0x0821, B:291:0x0846, B:293:0x087b, B:295:0x0881, B:304:0x08c9, B:298:0x08a5, B:300:0x08ab, B:301:0x08b7, B:303:0x08bd, B:305:0x08d4, B:307:0x090a, B:308:0x0916, B:310:0x0922, B:311:0x092c, B:313:0x093a, B:314:0x095f, B:316:0x0965, B:317:0x0971, B:318:0x097c, B:325:0x09ce, B:327:0x09d6, B:328:0x09e2, B:330:0x09ee, B:331:0x09f8, B:333:0x09ff, B:335:0x0a07, B:339:0x0a27, B:349:0x0a43, B:353:0x0a7a, B:355:0x0aa9, B:357:0x0aaf, B:366:0x0afa, B:360:0x0ad3, B:362:0x0ad9, B:363:0x0ae5, B:365:0x0aee, B:336:0x0a13, B:338:0x0a1b, B:367:0x0b05, B:369:0x0b31, B:370:0x0b3d, B:372:0x0b49, B:373:0x0b53, B:375:0x0b61, B:376:0x0b6d, B:378:0x0b73, B:379:0x0b7f, B:380:0x0b8a, B:382:0x0b96, B:383:0x0ba2, B:385:0x0baa, B:386:0x0bb6, B:387:0x0bc1, B:389:0x0bcf, B:391:0x0bd7, B:393:0x0bdf, B:395:0x0be9, B:399:0x0c09, B:402:0x0c1c, B:404:0x0c2c, B:405:0x0c5b, B:406:0x0c66, B:410:0x0c84, B:412:0x0c8f, B:413:0x0c94, B:414:0x0ca2, B:416:0x0caf, B:417:0x0cb2, B:418:0x0cc1, B:420:0x0cc9, B:421:0x0cd3, B:422:0x0cde, B:424:0x0d5a, B:426:0x0d60, B:429:0x0d70, B:431:0x0d7b, B:433:0x0d82, B:434:0x0d87, B:437:0x0d8e, B:438:0x0d93), top: B:505:0x02c3 }] */
    /* JADX WARN: Code duplicated, block: B:339:0x0a27 A[Catch: all -> 0x0306, Exception -> 0x0308, TryCatch #9 {Exception -> 0x0308, all -> 0x0306, blocks: (B:143:0x02c6, B:147:0x02d6, B:149:0x02e2, B:150:0x02ed, B:152:0x02fc, B:157:0x030a, B:158:0x0317, B:160:0x0329, B:161:0x0339, B:163:0x034e, B:164:0x0359, B:165:0x0364, B:167:0x0378, B:168:0x0385, B:170:0x038d, B:171:0x0397, B:173:0x03a5, B:174:0x03b6, B:176:0x03be, B:177:0x03cf, B:179:0x03d5, B:180:0x03e1, B:181:0x03ec, B:188:0x0414, B:189:0x042a, B:190:0x0439, B:192:0x043f, B:193:0x044d, B:194:0x0460, B:196:0x0466, B:197:0x047e, B:199:0x04b6, B:200:0x04c0, B:201:0x04ce, B:203:0x04d4, B:204:0x04ee, B:205:0x051a, B:207:0x053a, B:208:0x0544, B:210:0x054e, B:211:0x055a, B:212:0x0565, B:214:0x0571, B:215:0x057b, B:217:0x0581, B:218:0x058d, B:219:0x0598, B:221:0x05b8, B:222:0x05c2, B:224:0x05c8, B:225:0x05d4, B:226:0x05df, B:228:0x0623, B:229:0x062d, B:231:0x0637, B:232:0x0641, B:234:0x064b, B:235:0x0668, B:237:0x0674, B:241:0x069d, B:245:0x06a8, B:251:0x06b9, B:254:0x06c9, B:256:0x06d7, B:259:0x06dd, B:261:0x06e1, B:265:0x06ea, B:267:0x0720, B:269:0x0726, B:276:0x076e, B:270:0x074a, B:272:0x0750, B:273:0x075c, B:275:0x0762, B:262:0x06e4, B:277:0x0779, B:279:0x07b9, B:280:0x07c5, B:282:0x07d1, B:283:0x07db, B:285:0x07e9, B:286:0x080e, B:288:0x0821, B:291:0x0846, B:293:0x087b, B:295:0x0881, B:304:0x08c9, B:298:0x08a5, B:300:0x08ab, B:301:0x08b7, B:303:0x08bd, B:305:0x08d4, B:307:0x090a, B:308:0x0916, B:310:0x0922, B:311:0x092c, B:313:0x093a, B:314:0x095f, B:316:0x0965, B:317:0x0971, B:318:0x097c, B:325:0x09ce, B:327:0x09d6, B:328:0x09e2, B:330:0x09ee, B:331:0x09f8, B:333:0x09ff, B:335:0x0a07, B:339:0x0a27, B:349:0x0a43, B:353:0x0a7a, B:355:0x0aa9, B:357:0x0aaf, B:366:0x0afa, B:360:0x0ad3, B:362:0x0ad9, B:363:0x0ae5, B:365:0x0aee, B:336:0x0a13, B:338:0x0a1b, B:367:0x0b05, B:369:0x0b31, B:370:0x0b3d, B:372:0x0b49, B:373:0x0b53, B:375:0x0b61, B:376:0x0b6d, B:378:0x0b73, B:379:0x0b7f, B:380:0x0b8a, B:382:0x0b96, B:383:0x0ba2, B:385:0x0baa, B:386:0x0bb6, B:387:0x0bc1, B:389:0x0bcf, B:391:0x0bd7, B:393:0x0bdf, B:395:0x0be9, B:399:0x0c09, B:402:0x0c1c, B:404:0x0c2c, B:405:0x0c5b, B:406:0x0c66, B:410:0x0c84, B:412:0x0c8f, B:413:0x0c94, B:414:0x0ca2, B:416:0x0caf, B:417:0x0cb2, B:418:0x0cc1, B:420:0x0cc9, B:421:0x0cd3, B:422:0x0cde, B:424:0x0d5a, B:426:0x0d60, B:429:0x0d70, B:431:0x0d7b, B:433:0x0d82, B:434:0x0d87, B:437:0x0d8e, B:438:0x0d93), top: B:505:0x02c3 }] */
    /* JADX WARN: Code duplicated, block: B:341:0x0a30 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:342:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:343:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:345:0x0a39 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:346:0x0a3b  */
    /* JADX WARN: Code duplicated, block: B:348:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:350:0x0a73 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:351:0x0a75  */
    /* JADX WARN: Code duplicated, block: B:352:0x0a78  */
    /* JADX WARN: Code duplicated, block: B:355:0x0aa9 A[Catch: all -> 0x0306, Exception -> 0x0308, TryCatch #9 {Exception -> 0x0308, all -> 0x0306, blocks: (B:143:0x02c6, B:147:0x02d6, B:149:0x02e2, B:150:0x02ed, B:152:0x02fc, B:157:0x030a, B:158:0x0317, B:160:0x0329, B:161:0x0339, B:163:0x034e, B:164:0x0359, B:165:0x0364, B:167:0x0378, B:168:0x0385, B:170:0x038d, B:171:0x0397, B:173:0x03a5, B:174:0x03b6, B:176:0x03be, B:177:0x03cf, B:179:0x03d5, B:180:0x03e1, B:181:0x03ec, B:188:0x0414, B:189:0x042a, B:190:0x0439, B:192:0x043f, B:193:0x044d, B:194:0x0460, B:196:0x0466, B:197:0x047e, B:199:0x04b6, B:200:0x04c0, B:201:0x04ce, B:203:0x04d4, B:204:0x04ee, B:205:0x051a, B:207:0x053a, B:208:0x0544, B:210:0x054e, B:211:0x055a, B:212:0x0565, B:214:0x0571, B:215:0x057b, B:217:0x0581, B:218:0x058d, B:219:0x0598, B:221:0x05b8, B:222:0x05c2, B:224:0x05c8, B:225:0x05d4, B:226:0x05df, B:228:0x0623, B:229:0x062d, B:231:0x0637, B:232:0x0641, B:234:0x064b, B:235:0x0668, B:237:0x0674, B:241:0x069d, B:245:0x06a8, B:251:0x06b9, B:254:0x06c9, B:256:0x06d7, B:259:0x06dd, B:261:0x06e1, B:265:0x06ea, B:267:0x0720, B:269:0x0726, B:276:0x076e, B:270:0x074a, B:272:0x0750, B:273:0x075c, B:275:0x0762, B:262:0x06e4, B:277:0x0779, B:279:0x07b9, B:280:0x07c5, B:282:0x07d1, B:283:0x07db, B:285:0x07e9, B:286:0x080e, B:288:0x0821, B:291:0x0846, B:293:0x087b, B:295:0x0881, B:304:0x08c9, B:298:0x08a5, B:300:0x08ab, B:301:0x08b7, B:303:0x08bd, B:305:0x08d4, B:307:0x090a, B:308:0x0916, B:310:0x0922, B:311:0x092c, B:313:0x093a, B:314:0x095f, B:316:0x0965, B:317:0x0971, B:318:0x097c, B:325:0x09ce, B:327:0x09d6, B:328:0x09e2, B:330:0x09ee, B:331:0x09f8, B:333:0x09ff, B:335:0x0a07, B:339:0x0a27, B:349:0x0a43, B:353:0x0a7a, B:355:0x0aa9, B:357:0x0aaf, B:366:0x0afa, B:360:0x0ad3, B:362:0x0ad9, B:363:0x0ae5, B:365:0x0aee, B:336:0x0a13, B:338:0x0a1b, B:367:0x0b05, B:369:0x0b31, B:370:0x0b3d, B:372:0x0b49, B:373:0x0b53, B:375:0x0b61, B:376:0x0b6d, B:378:0x0b73, B:379:0x0b7f, B:380:0x0b8a, B:382:0x0b96, B:383:0x0ba2, B:385:0x0baa, B:386:0x0bb6, B:387:0x0bc1, B:389:0x0bcf, B:391:0x0bd7, B:393:0x0bdf, B:395:0x0be9, B:399:0x0c09, B:402:0x0c1c, B:404:0x0c2c, B:405:0x0c5b, B:406:0x0c66, B:410:0x0c84, B:412:0x0c8f, B:413:0x0c94, B:414:0x0ca2, B:416:0x0caf, B:417:0x0cb2, B:418:0x0cc1, B:420:0x0cc9, B:421:0x0cd3, B:422:0x0cde, B:424:0x0d5a, B:426:0x0d60, B:429:0x0d70, B:431:0x0d7b, B:433:0x0d82, B:434:0x0d87, B:437:0x0d8e, B:438:0x0d93), top: B:505:0x02c3 }] */
    /* JADX WARN: Code duplicated, block: B:357:0x0aaf A[Catch: all -> 0x0306, Exception -> 0x0308, TRY_LEAVE, TryCatch #9 {Exception -> 0x0308, all -> 0x0306, blocks: (B:143:0x02c6, B:147:0x02d6, B:149:0x02e2, B:150:0x02ed, B:152:0x02fc, B:157:0x030a, B:158:0x0317, B:160:0x0329, B:161:0x0339, B:163:0x034e, B:164:0x0359, B:165:0x0364, B:167:0x0378, B:168:0x0385, B:170:0x038d, B:171:0x0397, B:173:0x03a5, B:174:0x03b6, B:176:0x03be, B:177:0x03cf, B:179:0x03d5, B:180:0x03e1, B:181:0x03ec, B:188:0x0414, B:189:0x042a, B:190:0x0439, B:192:0x043f, B:193:0x044d, B:194:0x0460, B:196:0x0466, B:197:0x047e, B:199:0x04b6, B:200:0x04c0, B:201:0x04ce, B:203:0x04d4, B:204:0x04ee, B:205:0x051a, B:207:0x053a, B:208:0x0544, B:210:0x054e, B:211:0x055a, B:212:0x0565, B:214:0x0571, B:215:0x057b, B:217:0x0581, B:218:0x058d, B:219:0x0598, B:221:0x05b8, B:222:0x05c2, B:224:0x05c8, B:225:0x05d4, B:226:0x05df, B:228:0x0623, B:229:0x062d, B:231:0x0637, B:232:0x0641, B:234:0x064b, B:235:0x0668, B:237:0x0674, B:241:0x069d, B:245:0x06a8, B:251:0x06b9, B:254:0x06c9, B:256:0x06d7, B:259:0x06dd, B:261:0x06e1, B:265:0x06ea, B:267:0x0720, B:269:0x0726, B:276:0x076e, B:270:0x074a, B:272:0x0750, B:273:0x075c, B:275:0x0762, B:262:0x06e4, B:277:0x0779, B:279:0x07b9, B:280:0x07c5, B:282:0x07d1, B:283:0x07db, B:285:0x07e9, B:286:0x080e, B:288:0x0821, B:291:0x0846, B:293:0x087b, B:295:0x0881, B:304:0x08c9, B:298:0x08a5, B:300:0x08ab, B:301:0x08b7, B:303:0x08bd, B:305:0x08d4, B:307:0x090a, B:308:0x0916, B:310:0x0922, B:311:0x092c, B:313:0x093a, B:314:0x095f, B:316:0x0965, B:317:0x0971, B:318:0x097c, B:325:0x09ce, B:327:0x09d6, B:328:0x09e2, B:330:0x09ee, B:331:0x09f8, B:333:0x09ff, B:335:0x0a07, B:339:0x0a27, B:349:0x0a43, B:353:0x0a7a, B:355:0x0aa9, B:357:0x0aaf, B:366:0x0afa, B:360:0x0ad3, B:362:0x0ad9, B:363:0x0ae5, B:365:0x0aee, B:336:0x0a13, B:338:0x0a1b, B:367:0x0b05, B:369:0x0b31, B:370:0x0b3d, B:372:0x0b49, B:373:0x0b53, B:375:0x0b61, B:376:0x0b6d, B:378:0x0b73, B:379:0x0b7f, B:380:0x0b8a, B:382:0x0b96, B:383:0x0ba2, B:385:0x0baa, B:386:0x0bb6, B:387:0x0bc1, B:389:0x0bcf, B:391:0x0bd7, B:393:0x0bdf, B:395:0x0be9, B:399:0x0c09, B:402:0x0c1c, B:404:0x0c2c, B:405:0x0c5b, B:406:0x0c66, B:410:0x0c84, B:412:0x0c8f, B:413:0x0c94, B:414:0x0ca2, B:416:0x0caf, B:417:0x0cb2, B:418:0x0cc1, B:420:0x0cc9, B:421:0x0cd3, B:422:0x0cde, B:424:0x0d5a, B:426:0x0d60, B:429:0x0d70, B:431:0x0d7b, B:433:0x0d82, B:434:0x0d87, B:437:0x0d8e, B:438:0x0d93), top: B:505:0x02c3 }] */
    /* JADX WARN: Code duplicated, block: B:360:0x0ad3 A[Catch: all -> 0x0306, Exception -> 0x0308, TRY_ENTER, TryCatch #9 {Exception -> 0x0308, all -> 0x0306, blocks: (B:143:0x02c6, B:147:0x02d6, B:149:0x02e2, B:150:0x02ed, B:152:0x02fc, B:157:0x030a, B:158:0x0317, B:160:0x0329, B:161:0x0339, B:163:0x034e, B:164:0x0359, B:165:0x0364, B:167:0x0378, B:168:0x0385, B:170:0x038d, B:171:0x0397, B:173:0x03a5, B:174:0x03b6, B:176:0x03be, B:177:0x03cf, B:179:0x03d5, B:180:0x03e1, B:181:0x03ec, B:188:0x0414, B:189:0x042a, B:190:0x0439, B:192:0x043f, B:193:0x044d, B:194:0x0460, B:196:0x0466, B:197:0x047e, B:199:0x04b6, B:200:0x04c0, B:201:0x04ce, B:203:0x04d4, B:204:0x04ee, B:205:0x051a, B:207:0x053a, B:208:0x0544, B:210:0x054e, B:211:0x055a, B:212:0x0565, B:214:0x0571, B:215:0x057b, B:217:0x0581, B:218:0x058d, B:219:0x0598, B:221:0x05b8, B:222:0x05c2, B:224:0x05c8, B:225:0x05d4, B:226:0x05df, B:228:0x0623, B:229:0x062d, B:231:0x0637, B:232:0x0641, B:234:0x064b, B:235:0x0668, B:237:0x0674, B:241:0x069d, B:245:0x06a8, B:251:0x06b9, B:254:0x06c9, B:256:0x06d7, B:259:0x06dd, B:261:0x06e1, B:265:0x06ea, B:267:0x0720, B:269:0x0726, B:276:0x076e, B:270:0x074a, B:272:0x0750, B:273:0x075c, B:275:0x0762, B:262:0x06e4, B:277:0x0779, B:279:0x07b9, B:280:0x07c5, B:282:0x07d1, B:283:0x07db, B:285:0x07e9, B:286:0x080e, B:288:0x0821, B:291:0x0846, B:293:0x087b, B:295:0x0881, B:304:0x08c9, B:298:0x08a5, B:300:0x08ab, B:301:0x08b7, B:303:0x08bd, B:305:0x08d4, B:307:0x090a, B:308:0x0916, B:310:0x0922, B:311:0x092c, B:313:0x093a, B:314:0x095f, B:316:0x0965, B:317:0x0971, B:318:0x097c, B:325:0x09ce, B:327:0x09d6, B:328:0x09e2, B:330:0x09ee, B:331:0x09f8, B:333:0x09ff, B:335:0x0a07, B:339:0x0a27, B:349:0x0a43, B:353:0x0a7a, B:355:0x0aa9, B:357:0x0aaf, B:366:0x0afa, B:360:0x0ad3, B:362:0x0ad9, B:363:0x0ae5, B:365:0x0aee, B:336:0x0a13, B:338:0x0a1b, B:367:0x0b05, B:369:0x0b31, B:370:0x0b3d, B:372:0x0b49, B:373:0x0b53, B:375:0x0b61, B:376:0x0b6d, B:378:0x0b73, B:379:0x0b7f, B:380:0x0b8a, B:382:0x0b96, B:383:0x0ba2, B:385:0x0baa, B:386:0x0bb6, B:387:0x0bc1, B:389:0x0bcf, B:391:0x0bd7, B:393:0x0bdf, B:395:0x0be9, B:399:0x0c09, B:402:0x0c1c, B:404:0x0c2c, B:405:0x0c5b, B:406:0x0c66, B:410:0x0c84, B:412:0x0c8f, B:413:0x0c94, B:414:0x0ca2, B:416:0x0caf, B:417:0x0cb2, B:418:0x0cc1, B:420:0x0cc9, B:421:0x0cd3, B:422:0x0cde, B:424:0x0d5a, B:426:0x0d60, B:429:0x0d70, B:431:0x0d7b, B:433:0x0d82, B:434:0x0d87, B:437:0x0d8e, B:438:0x0d93), top: B:505:0x02c3 }] */
    /* JADX WARN: Code duplicated, block: B:362:0x0ad9 A[Catch: all -> 0x0306, Exception -> 0x0308, TryCatch #9 {Exception -> 0x0308, all -> 0x0306, blocks: (B:143:0x02c6, B:147:0x02d6, B:149:0x02e2, B:150:0x02ed, B:152:0x02fc, B:157:0x030a, B:158:0x0317, B:160:0x0329, B:161:0x0339, B:163:0x034e, B:164:0x0359, B:165:0x0364, B:167:0x0378, B:168:0x0385, B:170:0x038d, B:171:0x0397, B:173:0x03a5, B:174:0x03b6, B:176:0x03be, B:177:0x03cf, B:179:0x03d5, B:180:0x03e1, B:181:0x03ec, B:188:0x0414, B:189:0x042a, B:190:0x0439, B:192:0x043f, B:193:0x044d, B:194:0x0460, B:196:0x0466, B:197:0x047e, B:199:0x04b6, B:200:0x04c0, B:201:0x04ce, B:203:0x04d4, B:204:0x04ee, B:205:0x051a, B:207:0x053a, B:208:0x0544, B:210:0x054e, B:211:0x055a, B:212:0x0565, B:214:0x0571, B:215:0x057b, B:217:0x0581, B:218:0x058d, B:219:0x0598, B:221:0x05b8, B:222:0x05c2, B:224:0x05c8, B:225:0x05d4, B:226:0x05df, B:228:0x0623, B:229:0x062d, B:231:0x0637, B:232:0x0641, B:234:0x064b, B:235:0x0668, B:237:0x0674, B:241:0x069d, B:245:0x06a8, B:251:0x06b9, B:254:0x06c9, B:256:0x06d7, B:259:0x06dd, B:261:0x06e1, B:265:0x06ea, B:267:0x0720, B:269:0x0726, B:276:0x076e, B:270:0x074a, B:272:0x0750, B:273:0x075c, B:275:0x0762, B:262:0x06e4, B:277:0x0779, B:279:0x07b9, B:280:0x07c5, B:282:0x07d1, B:283:0x07db, B:285:0x07e9, B:286:0x080e, B:288:0x0821, B:291:0x0846, B:293:0x087b, B:295:0x0881, B:304:0x08c9, B:298:0x08a5, B:300:0x08ab, B:301:0x08b7, B:303:0x08bd, B:305:0x08d4, B:307:0x090a, B:308:0x0916, B:310:0x0922, B:311:0x092c, B:313:0x093a, B:314:0x095f, B:316:0x0965, B:317:0x0971, B:318:0x097c, B:325:0x09ce, B:327:0x09d6, B:328:0x09e2, B:330:0x09ee, B:331:0x09f8, B:333:0x09ff, B:335:0x0a07, B:339:0x0a27, B:349:0x0a43, B:353:0x0a7a, B:355:0x0aa9, B:357:0x0aaf, B:366:0x0afa, B:360:0x0ad3, B:362:0x0ad9, B:363:0x0ae5, B:365:0x0aee, B:336:0x0a13, B:338:0x0a1b, B:367:0x0b05, B:369:0x0b31, B:370:0x0b3d, B:372:0x0b49, B:373:0x0b53, B:375:0x0b61, B:376:0x0b6d, B:378:0x0b73, B:379:0x0b7f, B:380:0x0b8a, B:382:0x0b96, B:383:0x0ba2, B:385:0x0baa, B:386:0x0bb6, B:387:0x0bc1, B:389:0x0bcf, B:391:0x0bd7, B:393:0x0bdf, B:395:0x0be9, B:399:0x0c09, B:402:0x0c1c, B:404:0x0c2c, B:405:0x0c5b, B:406:0x0c66, B:410:0x0c84, B:412:0x0c8f, B:413:0x0c94, B:414:0x0ca2, B:416:0x0caf, B:417:0x0cb2, B:418:0x0cc1, B:420:0x0cc9, B:421:0x0cd3, B:422:0x0cde, B:424:0x0d5a, B:426:0x0d60, B:429:0x0d70, B:431:0x0d7b, B:433:0x0d82, B:434:0x0d87, B:437:0x0d8e, B:438:0x0d93), top: B:505:0x02c3 }] */
    /* JADX WARN: Code duplicated, block: B:363:0x0ae5 A[Catch: all -> 0x0306, Exception -> 0x0308, TryCatch #9 {Exception -> 0x0308, all -> 0x0306, blocks: (B:143:0x02c6, B:147:0x02d6, B:149:0x02e2, B:150:0x02ed, B:152:0x02fc, B:157:0x030a, B:158:0x0317, B:160:0x0329, B:161:0x0339, B:163:0x034e, B:164:0x0359, B:165:0x0364, B:167:0x0378, B:168:0x0385, B:170:0x038d, B:171:0x0397, B:173:0x03a5, B:174:0x03b6, B:176:0x03be, B:177:0x03cf, B:179:0x03d5, B:180:0x03e1, B:181:0x03ec, B:188:0x0414, B:189:0x042a, B:190:0x0439, B:192:0x043f, B:193:0x044d, B:194:0x0460, B:196:0x0466, B:197:0x047e, B:199:0x04b6, B:200:0x04c0, B:201:0x04ce, B:203:0x04d4, B:204:0x04ee, B:205:0x051a, B:207:0x053a, B:208:0x0544, B:210:0x054e, B:211:0x055a, B:212:0x0565, B:214:0x0571, B:215:0x057b, B:217:0x0581, B:218:0x058d, B:219:0x0598, B:221:0x05b8, B:222:0x05c2, B:224:0x05c8, B:225:0x05d4, B:226:0x05df, B:228:0x0623, B:229:0x062d, B:231:0x0637, B:232:0x0641, B:234:0x064b, B:235:0x0668, B:237:0x0674, B:241:0x069d, B:245:0x06a8, B:251:0x06b9, B:254:0x06c9, B:256:0x06d7, B:259:0x06dd, B:261:0x06e1, B:265:0x06ea, B:267:0x0720, B:269:0x0726, B:276:0x076e, B:270:0x074a, B:272:0x0750, B:273:0x075c, B:275:0x0762, B:262:0x06e4, B:277:0x0779, B:279:0x07b9, B:280:0x07c5, B:282:0x07d1, B:283:0x07db, B:285:0x07e9, B:286:0x080e, B:288:0x0821, B:291:0x0846, B:293:0x087b, B:295:0x0881, B:304:0x08c9, B:298:0x08a5, B:300:0x08ab, B:301:0x08b7, B:303:0x08bd, B:305:0x08d4, B:307:0x090a, B:308:0x0916, B:310:0x0922, B:311:0x092c, B:313:0x093a, B:314:0x095f, B:316:0x0965, B:317:0x0971, B:318:0x097c, B:325:0x09ce, B:327:0x09d6, B:328:0x09e2, B:330:0x09ee, B:331:0x09f8, B:333:0x09ff, B:335:0x0a07, B:339:0x0a27, B:349:0x0a43, B:353:0x0a7a, B:355:0x0aa9, B:357:0x0aaf, B:366:0x0afa, B:360:0x0ad3, B:362:0x0ad9, B:363:0x0ae5, B:365:0x0aee, B:336:0x0a13, B:338:0x0a1b, B:367:0x0b05, B:369:0x0b31, B:370:0x0b3d, B:372:0x0b49, B:373:0x0b53, B:375:0x0b61, B:376:0x0b6d, B:378:0x0b73, B:379:0x0b7f, B:380:0x0b8a, B:382:0x0b96, B:383:0x0ba2, B:385:0x0baa, B:386:0x0bb6, B:387:0x0bc1, B:389:0x0bcf, B:391:0x0bd7, B:393:0x0bdf, B:395:0x0be9, B:399:0x0c09, B:402:0x0c1c, B:404:0x0c2c, B:405:0x0c5b, B:406:0x0c66, B:410:0x0c84, B:412:0x0c8f, B:413:0x0c94, B:414:0x0ca2, B:416:0x0caf, B:417:0x0cb2, B:418:0x0cc1, B:420:0x0cc9, B:421:0x0cd3, B:422:0x0cde, B:424:0x0d5a, B:426:0x0d60, B:429:0x0d70, B:431:0x0d7b, B:433:0x0d82, B:434:0x0d87, B:437:0x0d8e, B:438:0x0d93), top: B:505:0x02c3 }] */
    /* JADX WARN: Code duplicated, block: B:365:0x0aee A[Catch: all -> 0x0306, Exception -> 0x0308, TryCatch #9 {Exception -> 0x0308, all -> 0x0306, blocks: (B:143:0x02c6, B:147:0x02d6, B:149:0x02e2, B:150:0x02ed, B:152:0x02fc, B:157:0x030a, B:158:0x0317, B:160:0x0329, B:161:0x0339, B:163:0x034e, B:164:0x0359, B:165:0x0364, B:167:0x0378, B:168:0x0385, B:170:0x038d, B:171:0x0397, B:173:0x03a5, B:174:0x03b6, B:176:0x03be, B:177:0x03cf, B:179:0x03d5, B:180:0x03e1, B:181:0x03ec, B:188:0x0414, B:189:0x042a, B:190:0x0439, B:192:0x043f, B:193:0x044d, B:194:0x0460, B:196:0x0466, B:197:0x047e, B:199:0x04b6, B:200:0x04c0, B:201:0x04ce, B:203:0x04d4, B:204:0x04ee, B:205:0x051a, B:207:0x053a, B:208:0x0544, B:210:0x054e, B:211:0x055a, B:212:0x0565, B:214:0x0571, B:215:0x057b, B:217:0x0581, B:218:0x058d, B:219:0x0598, B:221:0x05b8, B:222:0x05c2, B:224:0x05c8, B:225:0x05d4, B:226:0x05df, B:228:0x0623, B:229:0x062d, B:231:0x0637, B:232:0x0641, B:234:0x064b, B:235:0x0668, B:237:0x0674, B:241:0x069d, B:245:0x06a8, B:251:0x06b9, B:254:0x06c9, B:256:0x06d7, B:259:0x06dd, B:261:0x06e1, B:265:0x06ea, B:267:0x0720, B:269:0x0726, B:276:0x076e, B:270:0x074a, B:272:0x0750, B:273:0x075c, B:275:0x0762, B:262:0x06e4, B:277:0x0779, B:279:0x07b9, B:280:0x07c5, B:282:0x07d1, B:283:0x07db, B:285:0x07e9, B:286:0x080e, B:288:0x0821, B:291:0x0846, B:293:0x087b, B:295:0x0881, B:304:0x08c9, B:298:0x08a5, B:300:0x08ab, B:301:0x08b7, B:303:0x08bd, B:305:0x08d4, B:307:0x090a, B:308:0x0916, B:310:0x0922, B:311:0x092c, B:313:0x093a, B:314:0x095f, B:316:0x0965, B:317:0x0971, B:318:0x097c, B:325:0x09ce, B:327:0x09d6, B:328:0x09e2, B:330:0x09ee, B:331:0x09f8, B:333:0x09ff, B:335:0x0a07, B:339:0x0a27, B:349:0x0a43, B:353:0x0a7a, B:355:0x0aa9, B:357:0x0aaf, B:366:0x0afa, B:360:0x0ad3, B:362:0x0ad9, B:363:0x0ae5, B:365:0x0aee, B:336:0x0a13, B:338:0x0a1b, B:367:0x0b05, B:369:0x0b31, B:370:0x0b3d, B:372:0x0b49, B:373:0x0b53, B:375:0x0b61, B:376:0x0b6d, B:378:0x0b73, B:379:0x0b7f, B:380:0x0b8a, B:382:0x0b96, B:383:0x0ba2, B:385:0x0baa, B:386:0x0bb6, B:387:0x0bc1, B:389:0x0bcf, B:391:0x0bd7, B:393:0x0bdf, B:395:0x0be9, B:399:0x0c09, B:402:0x0c1c, B:404:0x0c2c, B:405:0x0c5b, B:406:0x0c66, B:410:0x0c84, B:412:0x0c8f, B:413:0x0c94, B:414:0x0ca2, B:416:0x0caf, B:417:0x0cb2, B:418:0x0cc1, B:420:0x0cc9, B:421:0x0cd3, B:422:0x0cde, B:424:0x0d5a, B:426:0x0d60, B:429:0x0d70, B:431:0x0d7b, B:433:0x0d82, B:434:0x0d87, B:437:0x0d8e, B:438:0x0d93), top: B:505:0x02c3 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:357:0x0aaf, please report this as an issue */
    @Override // h3.n
    public final void onMethodCall(m mVar, o oVar) throws Throwable {
        Semaphore semaphore;
        Semaphore semaphore2;
        String str;
        byte b5;
        int state;
        int i4;
        int iO;
        int length;
        String str2;
        int iWriteCharacteristic;
        String str3;
        byte[] bArr;
        String str4 = "gatt.writeCharacteristic() returned ";
        boolean z4 = false;
        while (true) {
            semaphore = this.f61r;
            if (z4) {
                break;
            }
            try {
                semaphore.acquire();
                z4 = true;
            } catch (InterruptedException unused) {
                semaphore2 = semaphore;
                try {
                    try {
                        v(2, "failed to acquire mutex, retrying");
                        str4 = str4;
                    } catch (Exception e5) {
                        e = e5;
                        StringWriter stringWriter = new StringWriter();
                        e.printStackTrace(new PrintWriter(stringWriter));
                        ((M2.f) oVar).b("androidException", e.toString(), stringWriter.toString());
                        semaphore2.release();
                    }
                } catch (Throwable th) {
                    th = th;
                    semaphore2.release();
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                semaphore2 = semaphore;
                StringWriter stringWriter2 = new StringWriter();
                e.printStackTrace(new PrintWriter(stringWriter2));
                ((M2.f) oVar).b("androidException", e.toString(), stringWriter2.toString());
                semaphore2.release();
            } catch (Throwable th2) {
                th = th2;
                semaphore2 = semaphore;
                semaphore2.release();
                throw th;
            }
        }
        semaphore2 = semaphore;
        String str5 = str4;
        StringBuilder sb = new StringBuilder("onMethodCall: ");
        String str6 = mVar.f5976a;
        Object obj = mVar.f5977b;
        sb.append(str6);
        v(5, sb.toString());
        if (this.n == null) {
            v(5, "initializing BluetoothAdapter");
            BluetoothManager bluetoothManager = (BluetoothManager) this.f55k.getSystemService("bluetooth");
            this.f57m = bluetoothManager;
            this.n = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        }
        if (this.n == null && !"flutterRestart".equals(str6) && !"connectedCount".equals(str6) && !"setLogLevel".equals(str6) && !"isSupported".equals(str6) && !"getAdapterName".equals(str6) && !"getAdapterState".equals(str6)) {
            ((M2.f) oVar).b("bluetoothUnavailable", "the device does not support bluetooth", null);
            semaphore2.release();
            return;
        }
        try {
            switch (str6.hashCode()) {
                case -2129330689:
                    str = "clearGattCache";
                    if (!str6.equals("startScan")) {
                        b5 = -1;
                    } else {
                        b5 = 9;
                    }
                    break;
                case -1824027656:
                    str = "clearGattCache";
                    if (!str6.equals("getSystemDevices")) {
                        b5 = -1;
                    } else {
                        b5 = 11;
                    }
                    break;
                case -1702200072:
                    str = "clearGattCache";
                    if (!str6.equals("getAdapterState")) {
                        b5 = -1;
                    } else {
                        b5 = 6;
                    }
                    break;
                case -1683323867:
                    str = "clearGattCache";
                    if (!str6.equals("getBondedDevices")) {
                        b5 = -1;
                    } else {
                        b5 = 25;
                    }
                    break;
                case -1331239341:
                    str = "clearGattCache";
                    if (!str6.equals("flutterRestart")) {
                        b5 = -1;
                    } else {
                        b5 = 0;
                    }
                    break;
                case -1301283666:
                    str = "clearGattCache";
                    if (!str6.equals("writeDescriptor")) {
                        b5 = -1;
                    } else {
                        b5 = 18;
                    }
                    break;
                case -1130630310:
                    str = "clearGattCache";
                    if (!str6.equals("writeCharacteristic")) {
                        b5 = -1;
                    } else {
                        b5 = 16;
                    }
                    break;
                case -965507150:
                    str = "clearGattCache";
                    if (!str6.equals("turnOff")) {
                        b5 = -1;
                    } else {
                        b5 = 8;
                    }
                    break;
                case -938333999:
                    str = "clearGattCache";
                    if (!str6.equals("readCharacteristic")) {
                        b5 = -1;
                    } else {
                        b5 = 15;
                    }
                    break;
                case -867589363:
                    str = "clearGattCache";
                    if (!str6.equals("readRssi")) {
                        b5 = -1;
                    } else {
                        b5 = 21;
                    }
                    break;
                case -862429380:
                    str = "clearGattCache";
                    if (!str6.equals("turnOn")) {
                        b5 = -1;
                    } else {
                        b5 = 7;
                    }
                    break;
                case -309915358:
                    str = "clearGattCache";
                    if (!str6.equals("setLogLevel")) {
                        b5 = -1;
                    } else {
                        b5 = 3;
                    }
                    break;
                case -129472623:
                    str = "clearGattCache";
                    if (!str6.equals("requestConnectionPriority")) {
                        b5 = -1;
                    } else {
                        b5 = 22;
                    }
                    break;
                case -55076540:
                    str = "clearGattCache";
                    if (!str6.equals("getAdapterName")) {
                        b5 = -1;
                    } else {
                        b5 = 5;
                    }
                    break;
                case 37093023:
                    str = "clearGattCache";
                    if (!str6.equals("requestMtu")) {
                        b5 = -1;
                    } else {
                        b5 = 20;
                    }
                    break;
                case 131459558:
                    str = "clearGattCache";
                    if (!str6.equals("setNotifyValue")) {
                        b5 = -1;
                    } else {
                        b5 = 19;
                    }
                    break;
                case 162324162:
                    str = "clearGattCache";
                    if (!str6.equals("setPreferredPhy")) {
                        b5 = -1;
                    } else {
                        b5 = 24;
                    }
                    break;
                case 206669221:
                    str = "clearGattCache";
                    if (!str6.equals("readDescriptor")) {
                        b5 = -1;
                    } else {
                        b5 = 17;
                    }
                    break;
                case 407411460:
                    str = "clearGattCache";
                    if (!str6.equals("getPhySupport")) {
                        b5 = -1;
                    } else {
                        b5 = 23;
                    }
                    break;
                case 530405532:
                    str = "clearGattCache";
                    if (!str6.equals("disconnect")) {
                        b5 = -1;
                    } else {
                        b5 = 13;
                    }
                    break;
                case 916212952:
                    str = "clearGattCache";
                    if (!str6.equals("getBondState")) {
                        b5 = -1;
                    } else {
                        b5 = 26;
                    }
                    break;
                case 951351530:
                    str = "clearGattCache";
                    if (!str6.equals("connect")) {
                        b5 = -1;
                    } else {
                        b5 = 12;
                    }
                    break;
                case 1098040679:
                    str = "clearGattCache";
                    if (!str6.equals("removeBond")) {
                        b5 = -1;
                    } else {
                        b5 = 28;
                    }
                    break;
                case 1158616740:
                    str = "clearGattCache";
                    if (!str6.equals("isSupported")) {
                        b5 = -1;
                    } else {
                        b5 = 4;
                    }
                    break;
                case 1368682975:
                    str = "clearGattCache";
                    if (!str6.equals("createBond")) {
                        b5 = -1;
                    } else {
                        b5 = 27;
                    }
                    break;
                case 1614410599:
                    str = "clearGattCache";
                    if (!str6.equals("discoverServices")) {
                        b5 = -1;
                    } else {
                        b5 = 14;
                    }
                    break;
                case 1661332358:
                    str = "clearGattCache";
                    if (!str6.equals("connectedCount")) {
                        b5 = -1;
                    } else {
                        b5 = 2;
                    }
                    break;
                case 1714778527:
                    str = "clearGattCache";
                    if (!str6.equals("stopScan")) {
                        b5 = -1;
                    } else {
                        b5 = 10;
                    }
                    break;
                case 1724190684:
                    str = "clearGattCache";
                    if (!str6.equals("setOptions")) {
                        b5 = -1;
                    } else {
                        b5 = 1;
                    }
                    break;
                case 1911397115:
                    if (str6.equals("clearGattCache")) {
                        b5 = 29;
                        str = "clearGattCache";
                        break;
                    }
                default:
                    str = "clearGattCache";
                    b5 = -1;
                    break;
            }
            byte b6 = b5;
            String str7 = "";
            ConcurrentHashMap concurrentHashMap = this.f62s;
            try {
                switch (b6) {
                    case 0:
                        BluetoothAdapter bluetoothAdapter = this.n;
                        if (bluetoothAdapter == null) {
                            ((M2.f) oVar).c(0);
                        } else {
                            BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
                            if (bluetoothLeScanner != null && this.f58o) {
                                v(5, "calling stopScan (flutterRestart)");
                                bluetoothLeScanner.stopScan(q());
                                this.f58o = false;
                            }
                            k("flutterRestart");
                            v(5, "connectedPeripherals: " + concurrentHashMap.size());
                            ((M2.f) oVar).c(Integer.valueOf(concurrentHashMap.size()));
                        }
                        semaphore2.release();
                        return;
                    case 1:
                        ((M2.f) oVar).c(Boolean.TRUE);
                        semaphore2.release();
                        return;
                    case 2:
                        v(5, "connectedPeripherals: " + concurrentHashMap.size());
                        if (concurrentHashMap.size() == 0) {
                            v(5, "Hot Restart: complete");
                        }
                        ((M2.f) oVar).c(Integer.valueOf(concurrentHashMap.size()));
                        semaphore2.release();
                        return;
                    case 3:
                        this.f54K = j._values()[((Integer) obj).intValue()];
                        ((M2.f) oVar).c(Boolean.TRUE);
                        semaphore2.release();
                        return;
                    case 4:
                        ((M2.f) oVar).c(Boolean.valueOf(this.n != null));
                        semaphore2.release();
                        return;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ArrayList arrayList = new ArrayList();
                        int i5 = Build.VERSION.SDK_INT;
                        if (i5 >= 31) {
                            arrayList.add("android.permission.BLUETOOTH_CONNECT");
                        }
                        if (i5 <= 30) {
                            arrayList.add("android.permission.BLUETOOTH");
                        }
                        final M2.f fVar = (M2.f) oVar;
                        final int i6 = 0;
                        l(arrayList, new k(this) { // from class: A2.d

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ l f26b;

                            {
                                this.f26b = this;
                            }

                            @Override // A2.k
                            public final void a(String str8, boolean z5) {
                                switch (i6) {
                                    case 0:
                                        BluetoothAdapter bluetoothAdapter2 = this.f26b.n;
                                        String name = bluetoothAdapter2 != null ? bluetoothAdapter2.getName() : "N/A";
                                        if (name == null) {
                                            name = "";
                                        }
                                        fVar.c(name);
                                        break;
                                    case 1:
                                        M2.f fVar2 = fVar;
                                        if (!z5) {
                                            fVar2.b("turnOn", p066q.a.d("Permission ", str8, " required to turn Bluetooth on"), null);
                                        } else {
                                            l lVar = this.f26b;
                                            if (!lVar.n.isEnabled()) {
                                                ((Activity) ((W0) lVar.f60q).f7003k).startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 13106);
                                                fVar2.c(Boolean.TRUE);
                                            } else {
                                                fVar2.c(Boolean.FALSE);
                                            }
                                        }
                                        break;
                                    case 2:
                                        M2.f fVar3 = fVar;
                                        if (!z5) {
                                            fVar3.b("turnOff", p066q.a.d("Permission ", str8, " required to turn Bluetooth off"), null);
                                        } else {
                                            l lVar2 = this.f26b;
                                            if (!lVar2.n.isEnabled()) {
                                                fVar3.c(Boolean.TRUE);
                                            } else {
                                                fVar3.c(Boolean.valueOf(lVar2.n.disable()));
                                            }
                                        }
                                        break;
                                    default:
                                        M2.f fVar4 = fVar;
                                        if (!z5) {
                                            fVar4.b("getSystemDevices", p066q.a.d("Permission ", str8, " required to get system devices"), null);
                                        } else {
                                            List<BluetoothDevice> connectedDevices = this.f26b.f57m.getConnectedDevices(7);
                                            ArrayList arrayList2 = new ArrayList();
                                            Iterator<BluetoothDevice> it = connectedDevices.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(l.h(it.next()));
                                            }
                                            HashMap map = new HashMap();
                                            map.put("devices", arrayList2);
                                            fVar4.c(map);
                                        }
                                        break;
                                }
                            }
                        });
                        semaphore2.release();
                        return;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        try {
                            state = this.n.getState();
                            break;
                        } catch (Exception unused2) {
                            state = -1;
                        }
                        HashMap map = new HashMap();
                        switch (state) {
                            case 10:
                                i4 = 6;
                                break;
                            case 11:
                                i4 = 3;
                                break;
                            case 12:
                                i4 = 4;
                                break;
                            case 13:
                                i4 = 5;
                                break;
                            default:
                                i4 = 0;
                                break;
                        }
                        map.put("adapter_state", Integer.valueOf(i4));
                        ((M2.f) oVar).c(map);
                        semaphore2.release();
                        return;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ArrayList arrayList2 = new ArrayList();
                        int i7 = Build.VERSION.SDK_INT;
                        if (i7 >= 31) {
                            arrayList2.add("android.permission.BLUETOOTH_CONNECT");
                        }
                        if (i7 <= 30) {
                            arrayList2.add("android.permission.BLUETOOTH");
                        }
                        final M2.f fVar2 = (M2.f) oVar;
                        final int i8 = 1;
                        l(arrayList2, new k(this) { // from class: A2.d

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ l f26b;

                            {
                                this.f26b = this;
                            }

                            @Override // A2.k
                            public final void a(String str8, boolean z5) {
                                switch (i8) {
                                    case 0:
                                        BluetoothAdapter bluetoothAdapter2 = this.f26b.n;
                                        String name = bluetoothAdapter2 != null ? bluetoothAdapter2.getName() : "N/A";
                                        if (name == null) {
                                            name = "";
                                        }
                                        fVar2.c(name);
                                        break;
                                    case 1:
                                        M2.f fVar3 = fVar2;
                                        if (!z5) {
                                            fVar3.b("turnOn", p066q.a.d("Permission ", str8, " required to turn Bluetooth on"), null);
                                        } else {
                                            l lVar = this.f26b;
                                            if (!lVar.n.isEnabled()) {
                                                ((Activity) ((W0) lVar.f60q).f7003k).startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 13106);
                                                fVar3.c(Boolean.TRUE);
                                            } else {
                                                fVar3.c(Boolean.FALSE);
                                            }
                                        }
                                        break;
                                    case 2:
                                        M2.f fVar4 = fVar2;
                                        if (!z5) {
                                            fVar4.b("turnOff", p066q.a.d("Permission ", str8, " required to turn Bluetooth off"), null);
                                        } else {
                                            l lVar2 = this.f26b;
                                            if (!lVar2.n.isEnabled()) {
                                                fVar4.c(Boolean.TRUE);
                                            } else {
                                                fVar4.c(Boolean.valueOf(lVar2.n.disable()));
                                            }
                                        }
                                        break;
                                    default:
                                        M2.f fVar5 = fVar2;
                                        if (!z5) {
                                            fVar5.b("getSystemDevices", p066q.a.d("Permission ", str8, " required to get system devices"), null);
                                        } else {
                                            List<BluetoothDevice> connectedDevices = this.f26b.f57m.getConnectedDevices(7);
                                            ArrayList arrayList3 = new ArrayList();
                                            Iterator<BluetoothDevice> it = connectedDevices.iterator();
                                            while (it.hasNext()) {
                                                arrayList3.add(l.h(it.next()));
                                            }
                                            HashMap map2 = new HashMap();
                                            map2.put("devices", arrayList3);
                                            fVar5.c(map2);
                                        }
                                        break;
                                }
                            }
                        });
                        semaphore2.release();
                        return;
                    case 8:
                        ArrayList arrayList3 = new ArrayList();
                        int i9 = Build.VERSION.SDK_INT;
                        if (i9 >= 31) {
                            arrayList3.add("android.permission.BLUETOOTH_CONNECT");
                        }
                        if (i9 <= 30) {
                            arrayList3.add("android.permission.BLUETOOTH");
                        }
                        final M2.f fVar3 = (M2.f) oVar;
                        final int i10 = 2;
                        l(arrayList3, new k(this) { // from class: A2.d

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ l f26b;

                            {
                                this.f26b = this;
                            }

                            @Override // A2.k
                            public final void a(String str8, boolean z5) {
                                switch (i10) {
                                    case 0:
                                        BluetoothAdapter bluetoothAdapter2 = this.f26b.n;
                                        String name = bluetoothAdapter2 != null ? bluetoothAdapter2.getName() : "N/A";
                                        if (name == null) {
                                            name = "";
                                        }
                                        fVar3.c(name);
                                        break;
                                    case 1:
                                        M2.f fVar4 = fVar3;
                                        if (!z5) {
                                            fVar4.b("turnOn", p066q.a.d("Permission ", str8, " required to turn Bluetooth on"), null);
                                        } else {
                                            l lVar = this.f26b;
                                            if (!lVar.n.isEnabled()) {
                                                ((Activity) ((W0) lVar.f60q).f7003k).startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 13106);
                                                fVar4.c(Boolean.TRUE);
                                            } else {
                                                fVar4.c(Boolean.FALSE);
                                            }
                                        }
                                        break;
                                    case 2:
                                        M2.f fVar5 = fVar3;
                                        if (!z5) {
                                            fVar5.b("turnOff", p066q.a.d("Permission ", str8, " required to turn Bluetooth off"), null);
                                        } else {
                                            l lVar2 = this.f26b;
                                            if (!lVar2.n.isEnabled()) {
                                                fVar5.c(Boolean.TRUE);
                                            } else {
                                                fVar5.c(Boolean.valueOf(lVar2.n.disable()));
                                            }
                                        }
                                        break;
                                    default:
                                        M2.f fVar6 = fVar3;
                                        if (!z5) {
                                            fVar6.b("getSystemDevices", p066q.a.d("Permission ", str8, " required to get system devices"), null);
                                        } else {
                                            List<BluetoothDevice> connectedDevices = this.f26b.f57m.getConnectedDevices(7);
                                            ArrayList arrayList4 = new ArrayList();
                                            Iterator<BluetoothDevice> it = connectedDevices.iterator();
                                            while (it.hasNext()) {
                                                arrayList4.add(l.h(it.next()));
                                            }
                                            HashMap map2 = new HashMap();
                                            map2.put("devices", arrayList4);
                                            fVar6.c(map2);
                                        }
                                        break;
                                }
                            }
                        });
                        semaphore2.release();
                        return;
                    case 9:
                        final HashMap map2 = (HashMap) mVar.b();
                        final List list = (List) map2.get("with_services");
                        final List list2 = (List) map2.get("with_remote_ids");
                        final List list3 = (List) map2.get("with_names");
                        final List list4 = (List) map2.get("with_keywords");
                        final List list5 = (List) map2.get("with_msd");
                        final List list6 = (List) map2.get("with_service_data");
                        ((Boolean) map2.get("continuous_updates")).getClass();
                        final boolean zBooleanValue = ((Boolean) map2.get("android_legacy")).booleanValue();
                        final int iIntValue = ((Integer) map2.get("android_scan_mode")).intValue();
                        boolean zBooleanValue2 = ((Boolean) map2.get("android_uses_fine_location")).booleanValue();
                        if (((Boolean) map2.get("android_check_location_services")).booleanValue() && !t()) {
                            ((M2.f) oVar).b("startScan", "Location services are required for Bluetooth scan", null);
                            semaphore2.release();
                            return;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        int i11 = Build.VERSION.SDK_INT;
                        if (i11 >= 31) {
                            arrayList4.add("android.permission.BLUETOOTH_SCAN");
                            if (zBooleanValue2) {
                                arrayList4.add("android.permission.ACCESS_FINE_LOCATION");
                            }
                            arrayList4.add("android.permission.BLUETOOTH_CONNECT");
                        }
                        if (i11 <= 30) {
                            arrayList4.add("android.permission.ACCESS_FINE_LOCATION");
                        }
                        final M2.f fVar4 = (M2.f) oVar;
                        l(arrayList4, new k() { // from class: A2.e
                            @Override // A2.k
                            public final void a(String str8, boolean z5) {
                                l lVar = this.f28a;
                                M2.f fVar5 = fVar4;
                                if (!z5) {
                                    fVar5.b("startScan", p066q.a.d("Permission ", str8, " required to scan devices"), null);
                                    return;
                                }
                                try {
                                    if (lVar.n.getState() == 12) {
                                        BluetoothLeScanner bluetoothLeScanner2 = lVar.n.getBluetoothLeScanner();
                                        if (bluetoothLeScanner2 == null) {
                                            fVar5.b("startScan", "getBluetoothLeScanner() is null. Is the Adapter on?", null);
                                            return;
                                        }
                                        ScanSettings.Builder builder = new ScanSettings.Builder();
                                        builder.setScanMode(iIntValue);
                                        if (Build.VERSION.SDK_INT >= 26) {
                                            builder.setPhy(255);
                                            builder.setLegacy(zBooleanValue);
                                        }
                                        ScanSettings scanSettingsBuild = builder.build();
                                        ArrayList arrayList5 = new ArrayList();
                                        int i12 = 0;
                                        int i13 = 0;
                                        while (true) {
                                            List list7 = list;
                                            if (i13 >= list7.size()) {
                                                break;
                                            }
                                            arrayList5.add(new ScanFilter.Builder().setServiceUuid(ParcelUuid.fromString(l.w(list7.get(i13)))).build());
                                            i13++;
                                        }
                                        int i14 = 0;
                                        while (true) {
                                            List list8 = list2;
                                            if (i14 >= list8.size()) {
                                                break;
                                            }
                                            arrayList5.add(new ScanFilter.Builder().setDeviceAddress((String) list8.get(i14)).build());
                                            i14++;
                                        }
                                        int i15 = 0;
                                        while (true) {
                                            List list9 = list3;
                                            if (i15 >= list9.size()) {
                                                break;
                                            }
                                            arrayList5.add(new ScanFilter.Builder().setDeviceName((String) list9.get(i15)).build());
                                            i15++;
                                        }
                                        if (Build.VERSION.SDK_INT >= 33 && list4.size() > 0) {
                                            ScanFilter scanFilterBuild = new ScanFilter.Builder().setAdvertisingDataType(8).build();
                                            ScanFilter scanFilterBuild2 = new ScanFilter.Builder().setAdvertisingDataType(9).build();
                                            arrayList5.add(scanFilterBuild);
                                            arrayList5.add(scanFilterBuild2);
                                        }
                                        int i16 = 0;
                                        while (true) {
                                            List list10 = list5;
                                            if (i16 >= list10.size()) {
                                                break;
                                            }
                                            HashMap map3 = (HashMap) list10.get(i16);
                                            int iIntValue2 = ((Integer) map3.get("manufacturer_id")).intValue();
                                            byte[] bArr2 = (byte[]) map3.get("data");
                                            byte[] bArr3 = (byte[]) map3.get("mask");
                                            arrayList5.add(bArr3.length == 0 ? new ScanFilter.Builder().setManufacturerData(iIntValue2, bArr2).build() : new ScanFilter.Builder().setManufacturerData(iIntValue2, bArr2, bArr3).build());
                                            i16++;
                                        }
                                        while (true) {
                                            List list11 = list6;
                                            if (i12 >= list11.size()) {
                                                lVar.f46C = map2;
                                                lVar.f44A.clear();
                                                lVar.f45B.clear();
                                                bluetoothLeScanner2.startScan(arrayList5, scanSettingsBuild, lVar.q());
                                                lVar.f58o = true;
                                                fVar5.c(Boolean.TRUE);
                                                return;
                                            }
                                            HashMap map4 = (HashMap) list11.get(i12);
                                            ParcelUuid parcelUuidFromString = ParcelUuid.fromString(l.w((String) map4.get("service")));
                                            byte[] bArr4 = (byte[]) map4.get("data");
                                            byte[] bArr5 = (byte[]) map4.get("mask");
                                            arrayList5.add(bArr5.length == 0 ? new ScanFilter.Builder().setServiceData(parcelUuidFromString, bArr4).build() : new ScanFilter.Builder().setServiceData(parcelUuidFromString, bArr4, bArr5).build());
                                            i12++;
                                        }
                                    }
                                } catch (Exception unused3) {
                                }
                                fVar5.b("startScan", "Bluetooth must be turned on", null);
                            }
                        });
                        semaphore2.release();
                        return;
                    case 10:
                        BluetoothLeScanner bluetoothLeScanner2 = this.n.getBluetoothLeScanner();
                        if (bluetoothLeScanner2 != null) {
                            bluetoothLeScanner2.stopScan(q());
                            this.f58o = false;
                        }
                        ((M2.f) oVar).c(Boolean.TRUE);
                        semaphore2.release();
                        return;
                    case 11:
                        ArrayList arrayList5 = new ArrayList();
                        if (Build.VERSION.SDK_INT >= 31) {
                            arrayList5.add("android.permission.BLUETOOTH_CONNECT");
                        }
                        final M2.f fVar5 = (M2.f) oVar;
                        final int i12 = 3;
                        l(arrayList5, new k(this) { // from class: A2.d

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ l f26b;

                            {
                                this.f26b = this;
                            }

                            @Override // A2.k
                            public final void a(String str8, boolean z5) {
                                switch (i12) {
                                    case 0:
                                        BluetoothAdapter bluetoothAdapter2 = this.f26b.n;
                                        String name = bluetoothAdapter2 != null ? bluetoothAdapter2.getName() : "N/A";
                                        if (name == null) {
                                            name = "";
                                        }
                                        fVar5.c(name);
                                        break;
                                    case 1:
                                        M2.f fVar6 = fVar5;
                                        if (!z5) {
                                            fVar6.b("turnOn", p066q.a.d("Permission ", str8, " required to turn Bluetooth on"), null);
                                        } else {
                                            l lVar = this.f26b;
                                            if (!lVar.n.isEnabled()) {
                                                ((Activity) ((W0) lVar.f60q).f7003k).startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 13106);
                                                fVar6.c(Boolean.TRUE);
                                            } else {
                                                fVar6.c(Boolean.FALSE);
                                            }
                                        }
                                        break;
                                    case 2:
                                        M2.f fVar7 = fVar5;
                                        if (!z5) {
                                            fVar7.b("turnOff", p066q.a.d("Permission ", str8, " required to turn Bluetooth off"), null);
                                        } else {
                                            l lVar2 = this.f26b;
                                            if (!lVar2.n.isEnabled()) {
                                                fVar7.c(Boolean.TRUE);
                                            } else {
                                                fVar7.c(Boolean.valueOf(lVar2.n.disable()));
                                            }
                                        }
                                        break;
                                    default:
                                        M2.f fVar8 = fVar5;
                                        if (!z5) {
                                            fVar8.b("getSystemDevices", p066q.a.d("Permission ", str8, " required to get system devices"), null);
                                        } else {
                                            List<BluetoothDevice> connectedDevices = this.f26b.f57m.getConnectedDevices(7);
                                            ArrayList arrayList6 = new ArrayList();
                                            Iterator<BluetoothDevice> it = connectedDevices.iterator();
                                            while (it.hasNext()) {
                                                arrayList6.add(l.h(it.next()));
                                            }
                                            HashMap map3 = new HashMap();
                                            map3.put("devices", arrayList6);
                                            fVar8.c(map3);
                                        }
                                        break;
                                }
                            }
                        });
                        semaphore2.release();
                        return;
                    case 12:
                        HashMap map3 = (HashMap) mVar.b();
                        final String str8 = (String) map3.get("remote_id");
                        final boolean z5 = ((Integer) map3.get("auto_connect")).intValue() != 0;
                        ArrayList arrayList6 = new ArrayList();
                        if (Build.VERSION.SDK_INT >= 31) {
                            arrayList6.add("android.permission.BLUETOOTH_CONNECT");
                        }
                        final M2.f fVar6 = (M2.f) oVar;
                        l(arrayList6, new k() { // from class: A2.f
                            @Override // A2.k
                            public final void a(String str9, boolean z6) {
                                l lVar = this.f37a;
                                ConcurrentHashMap concurrentHashMap2 = lVar.x;
                                ConcurrentHashMap concurrentHashMap3 = lVar.f63t;
                                M2.f fVar7 = fVar6;
                                if (!z6) {
                                    fVar7.b("connect", p066q.a.d("Permission ", str9, " required for new connection"), null);
                                    return;
                                }
                                try {
                                    if (lVar.n.getState() == 12) {
                                        String str10 = str8;
                                        if (concurrentHashMap3.get(str10) != null) {
                                            lVar.v(5, "already connecting");
                                            fVar7.c(Boolean.TRUE);
                                            return;
                                        }
                                        if (lVar.f62s.get(str10) != null) {
                                            lVar.v(5, "already connected");
                                            fVar7.c(Boolean.FALSE);
                                            return;
                                        }
                                        BluetoothDevice remoteDevice = lVar.n.getRemoteDevice(str10);
                                        Application application = lVar.f55k;
                                        i iVar = lVar.f53J;
                                        boolean z7 = z5;
                                        BluetoothGatt bluetoothGattConnectGatt = remoteDevice.connectGatt(application, z7, iVar, 2);
                                        if (bluetoothGattConnectGatt == null) {
                                            fVar7.b("connect", "device.connectGatt returned null", null);
                                            return;
                                        }
                                        concurrentHashMap3.put(str10, bluetoothGattConnectGatt);
                                        if (z7) {
                                            concurrentHashMap2.put(str10, bluetoothGattConnectGatt);
                                        } else {
                                            concurrentHashMap2.remove(str10);
                                        }
                                        fVar7.c(Boolean.TRUE);
                                        return;
                                    }
                                } catch (Exception unused3) {
                                }
                                fVar7.b("connect", "Bluetooth must be turned on", null);
                            }
                        });
                        semaphore2.release();
                        return;
                    case 13:
                        String str9 = (String) obj;
                        BluetoothGatt bluetoothGatt = (BluetoothGatt) this.f63t.get(str9);
                        if (bluetoothGatt != null) {
                            v(5, "disconnect: cancelling connection in progress");
                        }
                        if (bluetoothGatt == null) {
                            bluetoothGatt = (BluetoothGatt) concurrentHashMap.get(str9);
                        }
                        if (bluetoothGatt == null && (bluetoothGatt = (BluetoothGatt) this.x.get(str9)) != null) {
                            v(5, "already disconnected. disabling autoconnect");
                            this.x.remove(str9);
                            bluetoothGatt.disconnect();
                            bluetoothGatt.close();
                            ((M2.f) oVar).c(Boolean.FALSE);
                            semaphore2.release();
                            return;
                        }
                        if (bluetoothGatt == null) {
                            v(5, "already disconnected");
                            ((M2.f) oVar).c(Boolean.FALSE);
                            semaphore2.release();
                            return;
                        }
                        this.x.remove(str9);
                        bluetoothGatt.disconnect();
                        if (this.f63t.get(str9) != null) {
                            this.f63t.remove(str9);
                            bluetoothGatt.close();
                            HashMap map4 = new HashMap();
                            map4.put("remote_id", str9);
                            map4.put("connection_state", 0);
                            map4.put("disconnect_reason_code", 23789258);
                            map4.put("disconnect_reason_string", "connection canceled");
                            s("OnConnectionStateChanged", map4);
                        }
                        ((M2.f) oVar).c(Boolean.TRUE);
                        semaphore2.release();
                        return;
                    case 14:
                        BluetoothGatt bluetoothGatt2 = (BluetoothGatt) concurrentHashMap.get((String) obj);
                        if (bluetoothGatt2 == null) {
                            ((M2.f) oVar).b("discoverServices", "device is disconnected", null);
                        } else if (bluetoothGatt2.discoverServices()) {
                            ((M2.f) oVar).c(Boolean.TRUE);
                        } else {
                            ((M2.f) oVar).b("discoverServices", "gatt.discoverServices() returned false", null);
                        }
                        semaphore2.release();
                        return;
                    case SentryLockReason.ANY /* 15 */:
                        HashMap map5 = (HashMap) mVar.b();
                        String str10 = (String) map5.get("remote_id");
                        String str11 = (String) map5.get("primary_service_uuid");
                        String str12 = (String) map5.get("service_uuid");
                        String str13 = (String) map5.get("characteristic_uuid");
                        Integer num = (Integer) map5.get("instance_id");
                        BluetoothGatt bluetoothGatt3 = (BluetoothGatt) concurrentHashMap.get(str10);
                        if (bluetoothGatt3 == null) {
                            ((M2.f) oVar).b("readCharacteristic", "device is disconnected", null);
                        } else {
                            T2.d dVarU = u(bluetoothGatt3, str11, str12, str13, num);
                            String str14 = (String) dVarU.f2006m;
                            if (str14 != null) {
                                ((M2.f) oVar).b("readCharacteristic", str14, null);
                            } else {
                                BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) dVarU.f2005l;
                                if ((bluetoothGattCharacteristic.getProperties() & 2) == 0) {
                                    ((M2.f) oVar).b("readCharacteristic", "The READ property is not supported by this BLE characteristic", null);
                                } else if (bluetoothGatt3.readCharacteristic(bluetoothGattCharacteristic)) {
                                    ((M2.f) oVar).c(Boolean.TRUE);
                                } else {
                                    ((M2.f) oVar).b("readCharacteristic", "gatt.readCharacteristic() returned false", null);
                                }
                            }
                        }
                        semaphore2.release();
                        return;
                    case 16:
                        HashMap map6 = (HashMap) mVar.b();
                        String str15 = (String) map6.get("remote_id");
                        String str16 = (String) map6.get("primary_service_uuid");
                        String str17 = (String) map6.get("service_uuid");
                        String str18 = (String) map6.get("characteristic_uuid");
                        Integer num2 = (Integer) map6.get("instance_id");
                        byte[] bArr2 = (byte[]) map6.get("value");
                        int iIntValue2 = ((Integer) map6.get("write_type")).intValue();
                        boolean z6 = ((Integer) map6.get("allow_long_write")).intValue() != 0;
                        int i13 = iIntValue2 == 0 ? 2 : 1;
                        BluetoothGatt bluetoothGatt4 = (BluetoothGatt) concurrentHashMap.get(str15);
                        if (bluetoothGatt4 == null) {
                            ((M2.f) oVar).b("writeCharacteristic", "device is disconnected", null);
                        } else {
                            T2.d dVarU2 = u(bluetoothGatt4, str16, str17, str18, num2);
                            String str19 = (String) dVarU2.f2006m;
                            if (str19 != null) {
                                ((M2.f) oVar).b("writeCharacteristic", str19, null);
                            } else {
                                BluetoothGattCharacteristic bluetoothGattCharacteristic2 = (BluetoothGattCharacteristic) dVarU2.f2005l;
                                if (i13 == 1) {
                                    if ((bluetoothGattCharacteristic2.getProperties() & 4) == 0) {
                                        ((M2.f) oVar).b("writeCharacteristic", "The WRITE_NO_RESPONSE property is not supported by this BLE characteristic", null);
                                    } else {
                                        iO = o(i13, str15, z6);
                                        length = bArr2.length;
                                        if (length > iO) {
                                            if (iIntValue2 == 0) {
                                                str3 = "withResponse";
                                            } else {
                                                str3 = "withoutResponse";
                                            }
                                            if (iIntValue2 == 0) {
                                                if (z6) {
                                                    str7 = ", allowLongWrite";
                                                } else {
                                                    str7 = ", noLongWrite";
                                                }
                                            }
                                            ((M2.f) oVar).b("writeCharacteristic", "data longer than allowed. dataLen: " + length + " > max: " + iO + " (" + str3 + str7 + ")", null);
                                        } else {
                                            if (str16 == null) {
                                                str2 = "";
                                            } else {
                                                str2 = str16;
                                            }
                                            this.y.put(str15 + ":" + str2 + ":" + str17 + ":" + str18 + ":" + num2, bArr2);
                                            if (Build.VERSION.SDK_INT >= 33) {
                                                iWriteCharacteristic = bluetoothGatt4.writeCharacteristic(bluetoothGattCharacteristic2, bArr2, i13);
                                                if (iWriteCharacteristic != 0) {
                                                    ((M2.f) oVar).b("writeCharacteristic", str5 + iWriteCharacteristic + " : " + g(iWriteCharacteristic), null);
                                                    semaphore2.release();
                                                    return;
                                                }
                                            } else if (bluetoothGattCharacteristic2.setValue(bArr2)) {
                                                bluetoothGattCharacteristic2.setWriteType(i13);
                                                if (!bluetoothGatt4.writeCharacteristic(bluetoothGattCharacteristic2)) {
                                                    ((M2.f) oVar).b("writeCharacteristic", "gatt.writeCharacteristic() returned false", null);
                                                }
                                            } else {
                                                ((M2.f) oVar).b("writeCharacteristic", "characteristic.setValue() returned false", null);
                                            }
                                            ((M2.f) oVar).c(Boolean.TRUE);
                                        }
                                    }
                                } else if ((bluetoothGattCharacteristic2.getProperties() & 8) == 0) {
                                    ((M2.f) oVar).b("writeCharacteristic", "The WRITE property is not supported by this BLE characteristic", null);
                                } else {
                                    iO = o(i13, str15, z6);
                                    length = bArr2.length;
                                    if (length > iO) {
                                        if (iIntValue2 == 0) {
                                            str3 = "withResponse";
                                        } else {
                                            str3 = "withoutResponse";
                                        }
                                        if (iIntValue2 == 0) {
                                            if (z6) {
                                                str7 = ", allowLongWrite";
                                            } else {
                                                str7 = ", noLongWrite";
                                            }
                                        }
                                        ((M2.f) oVar).b("writeCharacteristic", "data longer than allowed. dataLen: " + length + " > max: " + iO + " (" + str3 + str7 + ")", null);
                                    } else {
                                        if (str16 == null) {
                                            str2 = "";
                                        } else {
                                            str2 = str16;
                                        }
                                        this.y.put(str15 + ":" + str2 + ":" + str17 + ":" + str18 + ":" + num2, bArr2);
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            iWriteCharacteristic = bluetoothGatt4.writeCharacteristic(bluetoothGattCharacteristic2, bArr2, i13);
                                            if (iWriteCharacteristic != 0) {
                                                ((M2.f) oVar).b("writeCharacteristic", str5 + iWriteCharacteristic + " : " + g(iWriteCharacteristic), null);
                                                semaphore2.release();
                                                return;
                                            }
                                        } else if (bluetoothGattCharacteristic2.setValue(bArr2)) {
                                            ((M2.f) oVar).b("writeCharacteristic", "characteristic.setValue() returned false", null);
                                        } else {
                                            bluetoothGattCharacteristic2.setWriteType(i13);
                                            if (!bluetoothGatt4.writeCharacteristic(bluetoothGattCharacteristic2)) {
                                                ((M2.f) oVar).b("writeCharacteristic", "gatt.writeCharacteristic() returned false", null);
                                            }
                                        }
                                        ((M2.f) oVar).c(Boolean.TRUE);
                                    }
                                }
                            }
                        }
                        semaphore2.release();
                        return;
                    case 17:
                        HashMap map7 = (HashMap) mVar.b();
                        String str20 = (String) map7.get("remote_id");
                        String str21 = (String) map7.get("primary_service_uuid");
                        String str22 = (String) map7.get("service_uuid");
                        String str23 = (String) map7.get("characteristic_uuid");
                        Integer num3 = (Integer) map7.get("instance_id");
                        String str24 = (String) map7.get("descriptor_uuid");
                        BluetoothGatt bluetoothGatt5 = (BluetoothGatt) concurrentHashMap.get(str20);
                        if (bluetoothGatt5 == null) {
                            ((M2.f) oVar).b("readDescriptor", "device is disconnected", null);
                        } else {
                            T2.d dVarU3 = u(bluetoothGatt5, str21, str22, str23, num3);
                            String str25 = (String) dVarU3.f2006m;
                            if (str25 != null) {
                                ((M2.f) oVar).b("readDescriptor", str25, null);
                            } else {
                                BluetoothGattDescriptor bluetoothGattDescriptorM = m(str24, ((BluetoothGattCharacteristic) dVarU3.f2005l).getDescriptors());
                                if (bluetoothGattDescriptorM == null) {
                                    ((M2.f) oVar).b("writeDescriptor", "descriptor not found on characteristic. (desc: " + str24 + " chr: " + str23 + ")", null);
                                } else if (bluetoothGatt5.readDescriptor(bluetoothGattDescriptorM)) {
                                    ((M2.f) oVar).c(Boolean.TRUE);
                                } else {
                                    ((M2.f) oVar).b("readDescriptor", "gatt.readDescriptor() returned false", null);
                                }
                            }
                        }
                        semaphore2.release();
                        return;
                    case 18:
                        HashMap map8 = (HashMap) mVar.b();
                        String str26 = (String) map8.get("remote_id");
                        String str27 = (String) map8.get("primary_service_uuid");
                        String str28 = (String) map8.get("service_uuid");
                        String str29 = (String) map8.get("characteristic_uuid");
                        Integer num4 = (Integer) map8.get("instance_id");
                        String str30 = (String) map8.get("descriptor_uuid");
                        byte[] bArr3 = (byte[]) map8.get("value");
                        BluetoothGatt bluetoothGatt6 = (BluetoothGatt) concurrentHashMap.get(str26);
                        if (bluetoothGatt6 == null) {
                            ((M2.f) oVar).b("writeDescriptor", "device is disconnected", null);
                        } else {
                            T2.d dVarU4 = u(bluetoothGatt6, str27, str28, str29, num4);
                            String str31 = (String) dVarU4.f2006m;
                            if (str31 != null) {
                                ((M2.f) oVar).b("writeDescriptor", str31, null);
                            } else {
                                BluetoothGattDescriptor bluetoothGattDescriptorM2 = m(str30, ((BluetoothGattCharacteristic) dVarU4.f2005l).getDescriptors());
                                if (bluetoothGattDescriptorM2 == null) {
                                    ((M2.f) oVar).b("writeDescriptor", "descriptor not found on characteristic. (desc: " + str30 + " chr: " + str29 + ")", null);
                                } else {
                                    int iIntValue3 = ((Integer) this.f65w.get(str26)).intValue() - 3;
                                    if (iIntValue3 < bArr3.length) {
                                        ((M2.f) oVar).b("writeDescriptor", "data longer than mtu allows. dataLength: " + bArr3.length + "> max: " + iIntValue3, null);
                                    } else {
                                        if (str27 == null) {
                                            str27 = "";
                                        }
                                        this.f66z.put(str26 + ":" + str27 + ":" + str28 + ":" + str29 + ":" + num4 + ":" + str30, bArr3);
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            int iWriteDescriptor = bluetoothGatt6.writeDescriptor(bluetoothGattDescriptorM2, bArr3);
                                            if (iWriteDescriptor != 0) {
                                                ((M2.f) oVar).b("writeDescriptor", "gatt.writeDescriptor() returned " + iWriteDescriptor + " : " + g(iWriteDescriptor), null);
                                                semaphore2.release();
                                                return;
                                            }
                                        } else if (!bluetoothGattDescriptorM2.setValue(bArr3)) {
                                            ((M2.f) oVar).b("writeDescriptor", "descriptor.setValue() returned false", null);
                                        } else if (!bluetoothGatt6.writeDescriptor(bluetoothGattDescriptorM2)) {
                                            ((M2.f) oVar).b("writeDescriptor", "gatt.writeDescriptor() returned false", null);
                                        }
                                        ((M2.f) oVar).c(Boolean.TRUE);
                                    }
                                }
                            }
                        }
                        semaphore2.release();
                        return;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        HashMap map9 = (HashMap) mVar.b();
                        String str32 = (String) map9.get("remote_id");
                        String str33 = (String) map9.get("primary_service_uuid");
                        String str34 = (String) map9.get("service_uuid");
                        String str35 = (String) map9.get("characteristic_uuid");
                        Integer num5 = (Integer) map9.get("instance_id");
                        boolean zBooleanValue3 = ((Boolean) map9.get("force_indications")).booleanValue();
                        boolean zBooleanValue4 = ((Boolean) map9.get("enable")).booleanValue();
                        BluetoothGatt bluetoothGatt7 = (BluetoothGatt) concurrentHashMap.get(str32);
                        if (bluetoothGatt7 == null) {
                            ((M2.f) oVar).b("setNotifyValue", "device is disconnected", null);
                        } else {
                            T2.d dVarU5 = u(bluetoothGatt7, str33, str34, str35, num5);
                            String str36 = (String) dVarU5.f2006m;
                            if (str36 != null) {
                                ((M2.f) oVar).b("setNotifyValue", str36, null);
                            } else {
                                BluetoothGattCharacteristic bluetoothGattCharacteristic3 = (BluetoothGattCharacteristic) dVarU5.f2005l;
                                if (bluetoothGatt7.setCharacteristicNotification(bluetoothGattCharacteristic3, zBooleanValue4)) {
                                    BluetoothGattDescriptor bluetoothGattDescriptorM3 = m("2902", bluetoothGattCharacteristic3.getDescriptors());
                                    if (bluetoothGattDescriptorM3 == null) {
                                        v(3, "CCCD descriptor for characteristic not found: " + x(bluetoothGattCharacteristic3.getUuid()));
                                        ((M2.f) oVar).c(Boolean.FALSE);
                                        semaphore2.release();
                                        return;
                                    }
                                    if (zBooleanValue4) {
                                        boolean z7 = (bluetoothGattCharacteristic3.getProperties() & 16) > 0;
                                        boolean z8 = (bluetoothGattCharacteristic3.getProperties() & 32) > 0;
                                        if (!z8 && !z7) {
                                            ((M2.f) oVar).b("setNotifyValue", "neither NOTIFY nor INDICATE properties are supported by this BLE characteristic", null);
                                        } else if (!zBooleanValue3 || z8) {
                                            bArr = z8 ? BluetoothGattDescriptor.ENABLE_INDICATION_VALUE : null;
                                            if (z7) {
                                                bArr = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
                                            }
                                            if (zBooleanValue3) {
                                                bArr = BluetoothGattDescriptor.ENABLE_INDICATION_VALUE;
                                            }
                                        } else {
                                            ((M2.f) oVar).b("setNotifyValue", "INDICATE not supported by this BLE characteristic", null);
                                        }
                                    } else {
                                        bArr = BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE;
                                    }
                                    if (str33 == null) {
                                        str33 = "";
                                    }
                                    this.f66z.put(str32 + ":" + str33 + ":" + str34 + ":" + str35 + ":" + num5 + ":2902", bArr);
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        int iWriteDescriptor2 = bluetoothGatt7.writeDescriptor(bluetoothGattDescriptorM3, bArr);
                                        if (iWriteDescriptor2 != 0) {
                                            ((M2.f) oVar).b("setNotifyValue", "gatt.writeDescriptor() returned " + iWriteDescriptor2 + " : " + g(iWriteDescriptor2), null);
                                        } else {
                                            ((M2.f) oVar).c(Boolean.TRUE);
                                        }
                                    } else if (!bluetoothGattDescriptorM3.setValue(bArr)) {
                                        ((M2.f) oVar).b("setNotifyValue", "cccd.setValue() returned false", null);
                                    } else if (bluetoothGatt7.writeDescriptor(bluetoothGattDescriptorM3)) {
                                        ((M2.f) oVar).c(Boolean.TRUE);
                                    } else {
                                        ((M2.f) oVar).b("setNotifyValue", "gatt.writeDescriptor() returned false", null);
                                    }
                                } else {
                                    ((M2.f) oVar).b("setNotifyValue", "gatt.setCharacteristicNotification(" + zBooleanValue4 + ") returned false", null);
                                }
                            }
                        }
                        semaphore2.release();
                        return;
                    case 20:
                        HashMap map10 = (HashMap) mVar.b();
                        String str37 = (String) map10.get("remote_id");
                        int iIntValue4 = ((Integer) map10.get("mtu")).intValue();
                        BluetoothGatt bluetoothGatt8 = (BluetoothGatt) concurrentHashMap.get(str37);
                        if (bluetoothGatt8 == null) {
                            ((M2.f) oVar).b("requestMtu", "device is disconnected", null);
                        } else if (bluetoothGatt8.requestMtu(iIntValue4)) {
                            ((M2.f) oVar).c(Boolean.TRUE);
                        } else {
                            ((M2.f) oVar).b("requestMtu", "gatt.requestMtu() returned false", null);
                        }
                        semaphore2.release();
                        return;
                    case 21:
                        BluetoothGatt bluetoothGatt9 = (BluetoothGatt) concurrentHashMap.get((String) obj);
                        if (bluetoothGatt9 == null) {
                            ((M2.f) oVar).b("readRssi", "device is disconnected", null);
                        } else if (bluetoothGatt9.readRemoteRssi()) {
                            ((M2.f) oVar).c(Boolean.TRUE);
                        } else {
                            ((M2.f) oVar).b("readRssi", "gatt.readRemoteRssi() returned false", null);
                        }
                        semaphore2.release();
                        return;
                    case 22:
                        HashMap map11 = (HashMap) mVar.b();
                        String str38 = (String) map11.get("remote_id");
                        int iIntValue5 = ((Integer) map11.get("connection_priority")).intValue();
                        BluetoothGatt bluetoothGatt10 = (BluetoothGatt) concurrentHashMap.get(str38);
                        if (bluetoothGatt10 == null) {
                            ((M2.f) oVar).b("requestConnectionPriority", "device is disconnected", null);
                        } else if (bluetoothGatt10.requestConnectionPriority(j(iIntValue5))) {
                            ((M2.f) oVar).c(Boolean.TRUE);
                        } else {
                            ((M2.f) oVar).b("requestConnectionPriority", "gatt.requestConnectionPriority() returned false", null);
                        }
                        semaphore2.release();
                        return;
                    case 23:
                        int i14 = Build.VERSION.SDK_INT;
                        if (i14 < 26) {
                            ((M2.f) oVar).b("getPhySupport", "Only supported on devices >= API 26. This device == " + i14, null);
                        } else {
                            HashMap map12 = new HashMap();
                            map12.put("le_2M", Boolean.valueOf(this.n.isLe2MPhySupported()));
                            map12.put("le_coded", Boolean.valueOf(this.n.isLeCodedPhySupported()));
                            ((M2.f) oVar).c(map12);
                        }
                        semaphore2.release();
                        return;
                    case 24:
                        int i15 = Build.VERSION.SDK_INT;
                        if (i15 < 26) {
                            ((M2.f) oVar).b("setPreferredPhy", "Only supported on devices >= API 26. This device == " + i15, null);
                        } else {
                            HashMap map13 = (HashMap) mVar.b();
                            String str39 = (String) map13.get("remote_id");
                            int iIntValue6 = ((Integer) map13.get("tx_phy")).intValue();
                            int iIntValue7 = ((Integer) map13.get("rx_phy")).intValue();
                            int iIntValue8 = ((Integer) map13.get("phy_options")).intValue();
                            BluetoothGatt bluetoothGatt11 = (BluetoothGatt) concurrentHashMap.get(str39);
                            if (bluetoothGatt11 == null) {
                                ((M2.f) oVar).b("setPreferredPhy", "device is disconnected", null);
                            } else {
                                bluetoothGatt11.setPreferredPhy(iIntValue6, iIntValue7, iIntValue8);
                                ((M2.f) oVar).c(Boolean.TRUE);
                            }
                        }
                        semaphore2.release();
                        return;
                    case 25:
                        Set<BluetoothDevice> bondedDevices = this.n.getBondedDevices();
                        ArrayList arrayList7 = new ArrayList();
                        Iterator<BluetoothDevice> it = bondedDevices.iterator();
                        while (it.hasNext()) {
                            arrayList7.add(h(it.next()));
                        }
                        HashMap map14 = new HashMap();
                        map14.put("devices", arrayList7);
                        ((M2.f) oVar).c(map14);
                        semaphore2.release();
                        return;
                    case 26:
                        String str40 = (String) obj;
                        BluetoothDevice remoteDevice = this.n.getRemoteDevice(str40);
                        HashMap map15 = new HashMap();
                        map15.put("remote_id", str40);
                        int bondState = remoteDevice.getBondState();
                        map15.put("bond_state", Integer.valueOf(bondState != 11 ? bondState != 12 ? 0 : 2 : 1));
                        map15.put("prev_state", null);
                        ((M2.f) oVar).c(map15);
                        semaphore2.release();
                        return;
                    case 27:
                        HashMap map16 = (HashMap) mVar.b();
                        String str41 = (String) map16.get("remote_id");
                        if (map16.get("pin") != null) {
                            this.f64v.put(str41, (byte[]) map16.get("pin"));
                        }
                        if (((BluetoothGatt) concurrentHashMap.get(str41)) == null) {
                            ((M2.f) oVar).b("createBond", "device is disconnected", null);
                        } else {
                            BluetoothDevice remoteDevice2 = this.n.getRemoteDevice(str41);
                            if (remoteDevice2.getBondState() == 12) {
                                v(3, "already bonded");
                                ((M2.f) oVar).c(Boolean.FALSE);
                            } else if (remoteDevice2.getBondState() == 11) {
                                v(3, "bonding already in progress");
                                ((M2.f) oVar).c(Boolean.TRUE);
                            } else if (remoteDevice2.createBond()) {
                                ((M2.f) oVar).c(Boolean.TRUE);
                            } else {
                                ((M2.f) oVar).b("createBond", "device.createBond() returned false", null);
                            }
                        }
                        semaphore2.release();
                        return;
                    case 28:
                        BluetoothDevice remoteDevice3 = this.n.getRemoteDevice((String) obj);
                        if (remoteDevice3.getBondState() == 10) {
                            v(3, "already not bonded");
                            ((M2.f) oVar).c(Boolean.FALSE);
                        } else if (((Boolean) remoteDevice3.getClass().getMethod("removeBond", null).invoke(remoteDevice3, null)).booleanValue()) {
                            ((M2.f) oVar).c(Boolean.TRUE);
                        } else {
                            ((M2.f) oVar).b("removeBond", "device.removeBond() returned false", null);
                        }
                        semaphore2.release();
                        return;
                    case 29:
                        BluetoothGatt bluetoothGatt12 = (BluetoothGatt) concurrentHashMap.get((String) obj);
                        if (bluetoothGatt12 == null) {
                            ((M2.f) oVar).b(str, "device is disconnected", null);
                        } else {
                            String str42 = str;
                            Method method = bluetoothGatt12.getClass().getMethod("refresh", null);
                            if (method == null) {
                                ((M2.f) oVar).b(str42, "unsupported on this android version", null);
                            } else {
                                method.invoke(bluetoothGatt12, null);
                                ((M2.f) oVar).c(Boolean.TRUE);
                            }
                        }
                        semaphore2.release();
                        return;
                    default:
                        ((M2.f) oVar).a();
                        semaphore2.release();
                        return;
                }
            } catch (Exception e7) {
                e = e7;
                StringWriter stringWriter3 = new StringWriter();
                e.printStackTrace(new PrintWriter(stringWriter3));
                ((M2.f) oVar).b("androidException", e.toString(), stringWriter3.toString());
                semaphore2.release();
            } catch (Throwable th3) {
                th = th3;
                semaphore2.release();
                throw th;
            }
        } catch (Exception e8) {
            e = e8;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        v(5, "onReattachedToActivityForConfigChanges");
        onAttachedToActivity(bVar);
    }

    public final ScanCallback q() {
        if (this.f52I == null) {
            this.f52I = new h(this);
        }
        return this.f52I;
    }

    public final void s(String str, HashMap map) {
        new Handler(Looper.getMainLooper()).post(new c(this, str, map, 0));
    }

    public final boolean t() {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31) {
            return true;
        }
        Context context = this.f59p.f5010a;
        if (i4 >= 28) {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            if (locationManager != null && locationManager.isLocationEnabled()) {
                return true;
            }
        } else if (Settings.Secure.getInt(context.getContentResolver(), "location_mode", 0) != 0) {
            return true;
        }
        return false;
    }

    public final void v(int i4, String str) {
        if (M.i.a(i4) > M.i.a(this.f54K)) {
            return;
        }
        int iA = M.i.a(i4);
        if (iA == 1) {
            Log.e("[FBP-Android]", "[FBP] " + str);
        } else if (iA == 2) {
            Log.w("[FBP-Android]", "[FBP] " + str);
        } else if (iA != 4) {
            Log.d("[FBP-Android]", "[FBP] " + str);
        } else {
            Log.d("[FBP-Android]", "[FBP] " + str);
        }
    }
}
