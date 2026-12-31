package P1;

import K3.i;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import android.util.Log;
import com.example.mindcloudgo.UsbBridge;
import io.sentry.protocol.Device;

/* JADX INFO: loaded from: classes.dex */
public final class a extends BroadcastReceiver {
    /* JADX WARN: Code duplicated, block: B:32:0x0073 A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:7:0x001c, B:14:0x0031, B:17:0x003b, B:19:0x0045, B:21:0x0050, B:25:0x0059, B:27:0x005f, B:29:0x0069, B:30:0x006d, B:32:0x0073, B:33:0x008a, B:35:0x0092, B:38:0x00a8, B:39:0x00c3, B:40:0x00dc, B:43:0x00e5), top: B:48:0x001c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0073, please report this as an issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        UsbDevice usbDevice;
        i.e(context, "context");
        i.e(intent, "intent");
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        synchronized (UsbBridge.LOCK) {
            try {
                int iHashCode = action.hashCode();
                if (iHashCode != -2114103349) {
                    if (iHashCode != -1888330466) {
                        if (iHashCode == -1608292967 && action.equals("android.hardware.usb.action.USB_DEVICE_DETACHED") && (usbDevice = (UsbDevice) intent.getParcelableExtra(Device.TYPE)) != null) {
                            String deviceName = usbDevice.getDeviceName();
                            UsbDevice usbDevice2 = UsbBridge.sOpenDevice;
                            if (i.a(deviceName, usbDevice2 != null ? usbDevice2.getDeviceName() : null)) {
                                Log.i("OdinUsb", "USB device detached: " + usbDevice);
                                UsbBridge.INSTANCE.handleDetachLocked();
                            } else {
                                String deviceName2 = usbDevice.getDeviceName();
                                UsbDevice usbDevice3 = UsbBridge.sPendingDevice;
                                if (i.a(deviceName2, usbDevice3 != null ? usbDevice3.getDeviceName() : null)) {
                                    Log.i("OdinUsb", "USB device detached: " + usbDevice);
                                    UsbBridge.INSTANCE.handleDetachLocked();
                                }
                            }
                        }
                    } else if (action.equals("com.example.mindcloudgo.USB_PERMISSION")) {
                        UsbBridge.sRequestingPermission = false;
                        UsbDevice usbDevice4 = (UsbDevice) intent.getParcelableExtra(Device.TYPE);
                        boolean booleanExtra = intent.getBooleanExtra("permission", false);
                        if (usbDevice4 == null || !booleanExtra) {
                            UsbBridge.sDenied = true;
                            Log.w("OdinUsb", "USB permission denied for " + usbDevice4);
                            UsbBridge.nativeOnUsbPermissionDenied();
                        } else {
                            Log.i("OdinUsb", "USB permission granted for " + usbDevice4.getDeviceName());
                            UsbBridge.INSTANCE.openDeviceLocked(usbDevice4);
                        }
                    }
                } else if (action.equals("android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
                    UsbBridge.INSTANCE.scanAndOpen();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
