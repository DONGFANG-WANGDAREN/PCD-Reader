package com.example.mindcloudgo;

import A2.c;
import K3.i;
import K3.r;
import L2.D;
import P1.a;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p100x3.g;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class UsbBridge {
    private static final String ACTION_USB_PERMISSION = "com.example.mindcloudgo.USB_PERMISSION";
    private static final String TAG = "OdinUsb";
    private static Activity sActivity;
    private static UsbDeviceConnection sConnection;
    private static Context sContext;
    private static boolean sDenied;
    private static long sGeneration;
    private static boolean sNativeReady;
    private static UsbDevice sOpenDevice;
    private static UsbDeviceConnection sPendingConnection;
    private static UsbDevice sPendingDevice;
    private static boolean sReceiverRegistered;
    private static boolean sRequestingPermission;
    private static UsbManager sUsbManager;
    public static final UsbBridge INSTANCE = new UsbBridge();
    private static final Object LOCK = new Object();
    private static final a sReceiver = new a();

    private UsbBridge() {
    }

    private final UsbDevice findUsbDeviceLocked() {
        HashMap<String, UsbDevice> deviceList;
        UsbManager usbManager = sUsbManager;
        if (usbManager == null || (deviceList = usbManager.getDeviceList()) == null) {
            return null;
        }
        Collection<UsbDevice> collectionValues = deviceList.values();
        i.d(collectionValues, "<get-values>(...)");
        return (UsbDevice) g.s(collectionValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleDetachLocked() {
        sGeneration++;
        sDenied = false;
        sRequestingPermission = false;
        UsbDeviceConnection usbDeviceConnection = sPendingConnection;
        if (usbDeviceConnection != null) {
            try {
                usbDeviceConnection.close();
            } catch (Exception unused) {
            }
            sPendingConnection = null;
            sPendingDevice = null;
        }
        UsbDeviceConnection usbDeviceConnection2 = sConnection;
        if (usbDeviceConnection2 != null) {
            nativeOnUsbDeviceDetached();
            try {
                usbDeviceConnection2.close();
            } catch (Exception unused2) {
            }
            sConnection = null;
            sOpenDevice = null;
        }
    }

    public static final void init() {
        synchronized (LOCK) {
            sNativeReady = true;
            UsbDeviceConnection usbDeviceConnection = sPendingConnection;
            UsbDevice usbDevice = sPendingDevice;
            if (usbDeviceConnection != null && usbDevice != null) {
                sConnection = usbDeviceConnection;
                sOpenDevice = usbDevice;
                sPendingConnection = null;
                sPendingDevice = null;
                Log.i(TAG, "native ready, delivering pending fd=" + usbDeviceConnection.getFileDescriptor());
                nativeOnUsbDeviceReady(usbDeviceConnection.getFileDescriptor(), usbDevice.getVendorId(), usbDevice.getProductId());
            }
        }
    }

    private static final native void nativeOnUsbDeviceDetached();

    private static final native void nativeOnUsbDeviceReady(int i4, int i5, int i6);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeOnUsbPermissionDenied();

    public static final void onActivityCreated(Activity activity) {
        UsbBridge usbBridge;
        i.e(activity, "activity");
        synchronized (LOCK) {
            sActivity = activity;
            sContext = activity.getApplicationContext();
            Object systemService = activity.getSystemService("usb");
            i.c(systemService, "null cannot be cast to non-null type android.hardware.usb.UsbManager");
            sUsbManager = (UsbManager) systemService;
            usbBridge = INSTANCE;
            usbBridge.registerReceiverLocked(activity);
        }
        usbBridge.scanAndOpen();
    }

    public static final void onActivityDestroyed(Activity activity) {
        i.e(activity, "activity");
        synchronized (LOCK) {
            if (sActivity != activity) {
                return;
            }
            sActivity = null;
        }
    }

    public static final void onNewIntent(Activity activity) {
        i.e(activity, "activity");
        synchronized (LOCK) {
            sActivity = activity;
        }
        INSTANCE.scanAndOpen();
    }

    public static final void onResume(Activity activity) {
        i.e(activity, "activity");
        synchronized (LOCK) {
            sActivity = activity;
        }
        INSTANCE.scanAndOpen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openDeviceLocked(UsbDevice usbDevice) {
        UsbManager usbManager;
        if (sConnection == null && sPendingConnection == null && (usbManager = sUsbManager) != null) {
            UsbDeviceConnection usbDeviceConnectionOpenDevice = usbManager.openDevice(usbDevice);
            if (usbDeviceConnectionOpenDevice == null) {
                Log.e(TAG, "openDevice failed for " + usbDevice.getDeviceName() + "（接口可能被占用）");
                nativeOnUsbPermissionDenied();
                return;
            }
            sRequestingPermission = false;
            sDenied = false;
            sGeneration++;
            if (!sNativeReady) {
                sPendingConnection = usbDeviceConnectionOpenDevice;
                sPendingDevice = usbDevice;
                Log.i(TAG, "device opened before native ready; pending delivery");
                return;
            }
            sConnection = usbDeviceConnectionOpenDevice;
            sOpenDevice = usbDevice;
            Log.i(TAG, "device ready: fd=" + usbDeviceConnectionOpenDevice.getFileDescriptor() + " vid=0x" + Integer.toHexString(usbDevice.getVendorId()) + " pid=0x" + Integer.toHexString(usbDevice.getProductId()));
            nativeOnUsbDeviceReady(usbDeviceConnectionOpenDevice.getFileDescriptor(), usbDevice.getVendorId(), usbDevice.getProductId());
        }
    }

    private final void registerReceiverLocked(Activity activity) {
        if (sReceiverRegistered) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter(ACTION_USB_PERMISSION);
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        if (Build.VERSION.SDK_INT >= 33) {
            activity.getApplicationContext().registerReceiver(sReceiver, intentFilter, 4);
        } else {
            activity.getApplicationContext().registerReceiver(sReceiver, intentFilter);
        }
        sReceiverRegistered = true;
    }

    private final void requestPermission(UsbDevice usbDevice) {
        Activity activity;
        UsbManager usbManager;
        r rVar = new r();
        Object obj = LOCK;
        synchronized (obj) {
            activity = sActivity;
            usbManager = sUsbManager;
            rVar.f900k = usbManager;
        }
        if (usbDevice == null || activity == null || usbManager == null) {
            synchronized (obj) {
                sRequestingPermission = false;
            }
            return;
        }
        Intent intent = new Intent(ACTION_USB_PERMISSION).setPackage(activity.getPackageName());
        i.d(intent, "setPackage(...)");
        PendingIntent broadcast = PendingIntent.getBroadcast(activity, 0, intent, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        Log.i(TAG, "requesting USB permission for " + usbDevice.getDeviceName());
        activity.runOnUiThread(new c(rVar, usbDevice, broadcast, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermission$lambda$2(r rVar, UsbDevice usbDevice, PendingIntent pendingIntent) {
        ((UsbManager) rVar.f900k).requestPermission(usbDevice, pendingIntent);
    }

    public static final void requestPermissionFromNative() {
        Activity activity;
        Object obj = LOCK;
        synchronized (obj) {
            activity = sActivity;
        }
        if (activity == null) {
            return;
        }
        synchronized (obj) {
            sRequestingPermission = false;
        }
        activity.runOnUiThread(new D(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionFromNative$lambda$2() {
        INSTANCE.scanAndOpen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scanAndOpen() {
        synchronized (LOCK) {
            UsbManager usbManager = sUsbManager;
            if (usbManager == null) {
                return;
            }
            if (sConnection == null && sPendingConnection == null) {
                UsbBridge usbBridge = INSTANCE;
                UsbDevice usbDeviceFindUsbDeviceLocked = usbBridge.findUsbDeviceLocked();
                if (usbDeviceFindUsbDeviceLocked == null) {
                    Log.i(TAG, "No USB device found");
                    return;
                }
                if (usbManager.hasPermission(usbDeviceFindUsbDeviceLocked)) {
                    usbBridge.openDeviceLocked(usbDeviceFindUsbDeviceLocked);
                } else {
                    if (sRequestingPermission) {
                        return;
                    }
                    sRequestingPermission = true;
                    requestPermission(usbDeviceFindUsbDeviceLocked);
                }
            }
        }
    }

    public final void release() {
        synchronized (LOCK) {
            INSTANCE.handleDetachLocked();
            sNativeReady = false;
            if (sReceiverRegistered) {
                try {
                    Context context = sContext;
                    if (context != null) {
                        context.unregisterReceiver(sReceiver);
                    }
                } catch (IllegalArgumentException unused) {
                }
                sReceiverRegistered = false;
            }
            sActivity = null;
            sUsbManager = null;
            sContext = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    public final Map<String, Object> snapshot() {
        String str;
        Map<String, Object> mapQ;
        synchronized (LOCK) {
            try {
                UsbDevice usbDevice = sOpenDevice;
                if (usbDevice == null) {
                    usbDevice = sPendingDevice;
                }
                if (usbDevice != null) {
                    str = usbDevice.getDeviceName() + ":" + sGeneration;
                    if (str == null) {
                        str = "";
                    }
                } else {
                    str = "";
                }
                mapQ = p100x3.r.q(new p097w3.c("key", str), new p097w3.c("present", Boolean.valueOf(INSTANCE.findUsbDeviceLocked() != null)), new p097w3.c("permissionDenied", Boolean.valueOf(sDenied)));
            } catch (Throwable th) {
                throw th;
            }
        }
        return mapQ;
    }
}
