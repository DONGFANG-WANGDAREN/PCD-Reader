package A2;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f41b;

    public /* synthetic */ g(l lVar, int i4) {
        this.f40a = i4;
        this.f41b = lVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String strJ;
        BluetoothAdapter bluetoothAdapter;
        BluetoothLeScanner bluetoothLeScanner;
        String strJ2;
        switch (this.f40a) {
            case 0:
                String action = intent.getAction();
                if (action != null && "android.bluetooth.adapter.action.STATE_CHANGED".equals(action)) {
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                    StringBuilder sb = new StringBuilder("OnAdapterStateChanged: ");
                    switch (intExtra) {
                        case 10:
                            strJ = "off";
                            break;
                        case 11:
                            strJ = "turningOn";
                            break;
                        case 12:
                            strJ = "on";
                            break;
                        case 13:
                            strJ = "turningOff";
                            break;
                        default:
                            strJ = j.j("UNKNOWN_ADAPTER_STATE (", intExtra, ")");
                            break;
                    }
                    sb.append(strJ);
                    String string = sb.toString();
                    l lVar = this.f41b;
                    int i4 = 5;
                    lVar.v(5, string);
                    if (intExtra == 12 && (bluetoothAdapter = lVar.n) != null && lVar.f58o && (bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner()) != null) {
                        lVar.v(5, "calling stopScan (Bluetooth Restarted)");
                        bluetoothLeScanner.stopScan(lVar.q());
                        lVar.f58o = false;
                    }
                    HashMap map = new HashMap();
                    switch (intExtra) {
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
                            break;
                        default:
                            i4 = 0;
                            break;
                    }
                    map.put("adapter_state", Integer.valueOf(i4));
                    lVar.s("OnAdapterStateChanged", map);
                    if (intExtra == 13 || intExtra == 10) {
                        lVar.k("adapterTurnOff");
                    }
                    break;
                }
                break;
            case 1:
                l lVar2 = this.f41b;
                ConcurrentHashMap concurrentHashMap = lVar2.f64v;
                String action2 = intent.getAction();
                if (action2 != null && action2.equals("android.bluetooth.device.action.PAIRING_REQUEST")) {
                    BluetoothDevice bluetoothDevice = Build.VERSION.SDK_INT >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    String address = bluetoothDevice.getAddress();
                    if (concurrentHashMap.containsKey(address)) {
                        byte[] bArr = (byte[]) concurrentHashMap.get(address);
                        lVar2.v(5, "Setting PIN code for " + address + ": " + l.c(bArr));
                        if (!bluetoothDevice.setPin(bArr)) {
                            lVar2.v(2, "setPin() failed on " + address);
                        }
                        concurrentHashMap.remove(address);
                    }
                    break;
                }
                break;
            default:
                l lVar3 = this.f41b;
                ConcurrentHashMap concurrentHashMap2 = lVar3.u;
                String action3 = intent.getAction();
                if (action3 != null && action3.equals("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                    BluetoothDevice bluetoothDevice2 = Build.VERSION.SDK_INT >= 33 ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class) : (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", Integer.MIN_VALUE);
                    int intExtra3 = intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", -1);
                    StringBuilder sb2 = new StringBuilder("OnBondStateChanged: ");
                    String strJ3 = "bond-none";
                    switch (intExtra2) {
                        case 10:
                            strJ2 = "bond-none";
                            break;
                        case 11:
                            strJ2 = "bonding";
                            break;
                        case 12:
                            strJ2 = "bonded";
                            break;
                        default:
                            strJ2 = j.j("UNKNOWN_BOND_STATE (", intExtra2, ")");
                            break;
                    }
                    sb2.append(strJ2);
                    sb2.append(" prev: ");
                    switch (intExtra3) {
                        case 10:
                            break;
                        case 11:
                            strJ3 = "bonding";
                            break;
                        case 12:
                            strJ3 = "bonded";
                            break;
                        default:
                            strJ3 = j.j("UNKNOWN_BOND_STATE (", intExtra3, ")");
                            break;
                    }
                    sb2.append(strJ3);
                    lVar3.v(5, sb2.toString());
                    String address2 = bluetoothDevice2.getAddress();
                    if (intExtra2 == 11) {
                        concurrentHashMap2.put(address2, bluetoothDevice2);
                    } else {
                        concurrentHashMap2.remove(address2);
                    }
                    HashMap map2 = new HashMap();
                    map2.put("remote_id", address2);
                    map2.put("bond_state", Integer.valueOf(intExtra2 != 11 ? intExtra2 != 12 ? 0 : 2 : 1));
                    map2.put("prev_state", Integer.valueOf(intExtra3 != 11 ? intExtra3 != 12 ? 0 : 2 : 1));
                    lVar3.s("OnBondStateChanged", map2);
                    break;
                }
                break;
        }
    }
}
