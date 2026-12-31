package I1;

import E.L;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.MacAddress;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.wifi.ScanResult;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkSpecifier;
import android.net.wifi.WifiNetworkSuggestion;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import h3.m;
import h3.n;
import h3.o;
import h3.p;
import h3.s;
import io.sentry.protocol.SentryThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public class j implements p018d3.b, p022e3.a, n, h3.h, s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C1.i f590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Network f591m;
    public WifiManager n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Context f592o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public T2.d f593p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Activity f594q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f f595r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public WifiManager.LocalOnlyHotspotReservation f596s;
    public d u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f598v;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public T2.b f597t = T2.b.f1997l;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f599w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public boolean y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public M2.f f600z = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ArrayList f588A = new ArrayList();

    public static void d(j jVar, o oVar, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3, Integer num) {
        Boolean boolValueOf;
        Handler handler = new Handler(Looper.getMainLooper());
        boolean z4 = false;
        if (Build.VERSION.SDK_INT < 29) {
            WifiConfiguration wifiConfigurationE = e(str, str2, str3, str4, bool3);
            int iH = jVar.h(wifiConfigurationE);
            if (iH == -1) {
                boolValueOf = Boolean.FALSE;
            } else {
                if (bool != null && bool.booleanValue()) {
                    jVar.f599w.add(wifiConfigurationE.SSID);
                }
                if (jVar.n.disconnect() && jVar.n.enableNetwork(iH, true)) {
                    for (int i4 = 0; i4 < 20; i4++) {
                        WifiInfo connectionInfo = jVar.n.getConnectionInfo();
                        int networkId = connectionInfo.getNetworkId();
                        SupplicantState supplicantState = connectionInfo.getSupplicantState();
                        if (networkId != -1 && supplicantState == SupplicantState.COMPLETED) {
                            z4 = networkId == iH;
                            break;
                        }
                        try {
                            Thread.sleep(500L);
                        } catch (InterruptedException unused) {
                        }
                    }
                    boolValueOf = Boolean.valueOf(z4);
                } else {
                    boolValueOf = Boolean.FALSE;
                }
            }
            handler.post(new g(oVar, boolValueOf.booleanValue(), 1));
            return;
        }
        if (str4 != null && str4.toUpperCase().equals("WEP")) {
            handler.post(new b(oVar, 2));
            return;
        }
        if (bool2 == null || !bool2.booleanValue()) {
            WifiNetworkSpecifier.Builder builderC = L.c();
            builderC.setSsid(str);
            builderC.setIsHiddenSsid(bool3 != null ? bool3.booleanValue() : false);
            if (str2 != null) {
                MacAddress macAddressG = g(str2);
                if (macAddressG == null) {
                    handler.post(new b(oVar, 1));
                    return;
                }
                builderC.setBssid(macAddressG);
            }
            if (str4 != null && str4.toUpperCase().equals("WPA")) {
                builderC.setWpa2Passphrase(str3);
            }
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(1).removeCapability(12).setNetworkSpecifier(builderC.build()).build();
            ConnectivityManager connectivityManager = (ConnectivityManager) jVar.f592o.getSystemService("connectivity");
            d dVar = jVar.u;
            if (dVar != null) {
                connectivityManager.unregisterNetworkCallback(dVar);
            }
            d dVar2 = new d(jVar, oVar, connectivityManager);
            jVar.u = dVar2;
            connectivityManager.requestNetwork(networkRequestBuild, dVar2, handler, num.intValue() * 1000);
            return;
        }
        WifiNetworkSuggestion.Builder builderE = L.e();
        builderE.setSsid(str);
        builderE.setIsHiddenSsid(bool3 != null ? bool3.booleanValue() : false);
        if (str2 != null) {
            MacAddress macAddressG2 = g(str2);
            if (macAddressG2 == null) {
                handler.post(new b(oVar, 0));
                return;
            }
            builderE.setBssid(macAddressG2);
        }
        if (str4 != null && str4.toUpperCase().equals("WPA")) {
            builderE.setWpa2Passphrase(str3);
        }
        ArrayList arrayList = jVar.f598v;
        if (arrayList != null) {
            jVar.n.removeNetworkSuggestions(arrayList);
        }
        WifiNetworkSuggestion wifiNetworkSuggestionBuild = builderE.build();
        ArrayList arrayList2 = new ArrayList();
        jVar.f598v = arrayList2;
        arrayList2.add(wifiNetworkSuggestionBuild);
        if (bool != null && bool.booleanValue()) {
            jVar.x.add(wifiNetworkSuggestionBuild);
        }
        int iAddNetworkSuggestions = jVar.n.addNetworkSuggestions(jVar.f598v);
        Log.e(j.class.getSimpleName(), "status: " + iAddNetworkSuggestions);
        handler.post(new c(iAddNetworkSuggestions, 0, oVar));
    }

    public static WifiConfiguration e(String str, String str2, String str3, String str4, Boolean bool) {
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.SSID = p066q.a.d("\"", str, "\"");
        wifiConfiguration.hiddenSSID = bool != null ? bool.booleanValue() : false;
        if (str2 != null) {
            wifiConfiguration.BSSID = str2;
        }
        String upperCase = str4 != null ? str4.toUpperCase() : "NONE";
        if (!upperCase.toUpperCase().equals("WPA")) {
            if (!upperCase.equals("WEP")) {
                wifiConfiguration.allowedKeyManagement.set(0);
                return wifiConfiguration;
            }
            wifiConfiguration.wepKeys[0] = p066q.a.d("\"", str3, "\"");
            wifiConfiguration.wepTxKeyIndex = 0;
            wifiConfiguration.allowedKeyManagement.set(0);
            wifiConfiguration.allowedGroupCiphers.set(0);
            return wifiConfiguration;
        }
        wifiConfiguration.preSharedKey = p066q.a.d("\"", str3, "\"");
        wifiConfiguration.allowedProtocols.set(1);
        wifiConfiguration.allowedKeyManagement.set(1);
        wifiConfiguration.status = 2;
        wifiConfiguration.allowedGroupCiphers.set(2);
        wifiConfiguration.allowedGroupCiphers.set(3);
        wifiConfiguration.allowedKeyManagement.set(1);
        wifiConfiguration.allowedPairwiseCiphers.set(1);
        wifiConfiguration.allowedPairwiseCiphers.set(2);
        wifiConfiguration.allowedProtocols.set(1);
        wifiConfiguration.allowedProtocols.set(0);
        return wifiConfiguration;
    }

    public static MacAddress g(String str) {
        if (str == null) {
            return null;
        }
        try {
            return MacAddress.fromString(str);
        } catch (IllegalArgumentException e5) {
            Log.e(j.class.getSimpleName(), "Mac address parsing failed for bssid: ".concat(str), e5);
            return null;
        }
    }

    public final void a(M2.f fVar) {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f592o.getSystemService("connectivity");
        boolean z4 = false;
        if (connectivityManager != null) {
            Network[] allNetworks = connectivityManager.getAllNetworks();
            int length = allNetworks.length;
            for (int i4 = 0; i4 < length; i4++) {
                Network network = allNetworks[i4];
                NetworkCapabilities networkCapabilities = network != null ? connectivityManager.getNetworkCapabilities(network) : null;
                if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                    z4 = true;
                    break;
                }
            }
        }
        fVar.c(Boolean.valueOf(z4));
    }

    @Override // h3.s
    public final boolean b(int i4, String[] strArr, int[] iArr) {
        boolean z4 = iArr.length > 0 && iArr[0] == 0;
        ArrayList arrayList = this.f588A;
        switch (i4) {
            case 65655435:
                if (z4) {
                    c(this.f600z);
                } else {
                    this.f600z.b("WifiIotPlugin.Permission", "Fine location permission denied", null);
                }
                this.y = false;
                return true;
            case 65655436:
                if (z4) {
                    f fVar = new f(this, (h3.g) arrayList.get(0));
                    this.f595r = fVar;
                    this.f592o.registerReceiver(fVar, new IntentFilter("android.net.wifi.SCAN_RESULTS"));
                }
                this.y = false;
                return true;
            case 65655437:
                if (z4) {
                    new i(this, (m) arrayList.get(0), this.f600z, 1).start();
                } else {
                    this.f600z.b("WifiIotPlugin.Permission", "Fine location permission denied", null);
                }
                this.y = false;
                return true;
            case 65655438:
                if (z4) {
                    a(this.f600z);
                } else {
                    this.f600z.b("WifiIotPlugin.Permission", "Network state permission denied", null);
                }
                this.y = false;
                return true;
            default:
                this.y = false;
                return false;
        }
    }

    public final void c(M2.f fVar) {
        try {
            this.n.startScan();
            fVar.c(f().toString());
        } catch (Exception e5) {
            fVar.b("Exception", e5.getMessage(), null);
        }
    }

    public final JSONArray f() {
        List<ScanResult> scanResults = this.n.getScanResults();
        JSONArray jSONArray = new JSONArray();
        try {
            try {
                for (ScanResult scanResult : scanResults) {
                    JSONObject jSONObject = new JSONObject();
                    if (!scanResult.SSID.equals("")) {
                        jSONObject.put("SSID", scanResult.SSID);
                        jSONObject.put("BSSID", scanResult.BSSID);
                        jSONObject.put("capabilities", scanResult.capabilities);
                        jSONObject.put("frequency", scanResult.frequency);
                        jSONObject.put("level", scanResult.level);
                        jSONObject.put("timestamp", scanResult.timestamp);
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (JSONException e5) {
                e5.printStackTrace();
            }
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    public final int h(WifiConfiguration wifiConfiguration) {
        int iAddNetwork;
        int i4;
        String str;
        String str2;
        List<WifiConfiguration> configuredNetworks = this.n.getConfiguredNetworks();
        if (configuredNetworks != null) {
            iAddNetwork = -1;
            i4 = -1;
            for (WifiConfiguration wifiConfiguration2 : configuredNetworks) {
                if (wifiConfiguration2.SSID.equals(wifiConfiguration.SSID) && ((str = wifiConfiguration2.BSSID) == null || (str2 = wifiConfiguration.BSSID) == null || str.equals(str2))) {
                    wifiConfiguration.networkId = wifiConfiguration2.networkId;
                    i4 = wifiConfiguration2.networkId;
                    iAddNetwork = this.n.updateNetwork(wifiConfiguration);
                }
            }
        } else {
            iAddNetwork = -1;
            i4 = -1;
        }
        if (iAddNetwork == -1) {
            iAddNetwork = this.n.addNetwork(wifiConfiguration);
            this.n.saveConfiguration();
        }
        return iAddNetwork == -1 ? i4 : iAddNetwork;
    }

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        W0 w4 = (W0) bVar;
        this.f594q = (Activity) w4.f7003k;
        w4.b(this);
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        this.f589k = new p(aVar.f5011b, "wifi_iot");
        this.f590l = new C1.i(aVar.f5011b, "plugins.wififlutter.io/wifi_scan");
        this.f589k.b(this);
        this.f590l.b0(this);
        Context context = aVar.f5010a;
        this.f592o = context;
        this.n = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        this.f593p = new T2.d(this.f592o.getApplicationContext(), 0);
    }

    @Override // h3.h
    public final void onCancel() {
        f fVar = this.f595r;
        if (fVar != null) {
            this.f592o.unregisterReceiver(fVar);
            this.f595r = null;
        }
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        this.f594q = null;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f594q = null;
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        this.f589k.b(null);
        this.f590l.b0(null);
        ArrayList<String> arrayList = this.f599w;
        if (!arrayList.isEmpty()) {
            List<WifiConfiguration> configuredNetworks = this.n.getConfiguredNetworks();
            for (String str : arrayList) {
                for (WifiConfiguration wifiConfiguration : configuredNetworks) {
                    if (wifiConfiguration.SSID.equals(str)) {
                        this.n.removeNetwork(wifiConfiguration.networkId);
                    }
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList2 = this.x;
            if (!arrayList2.isEmpty()) {
                this.n.removeNetworkSuggestions(arrayList2);
            }
        }
        this.f589k = null;
        this.f590l = null;
        this.f594q = null;
        this.f592o = null;
        this.n = null;
        this.f593p = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    @Override // h3.n
    public final void onMethodCall(m mVar, o oVar) {
        boolean z4;
        boolean zBindProcessToNetwork;
        String str;
        boolean zDisconnect;
        String str2;
        boolean zBooleanValue;
        boolean z5;
        boolean z6;
        String str3 = mVar.f5976a;
        str3.getClass();
        switch (str3) {
            case "isRegisteredWifiNetwork":
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 29) {
                    ((M2.f) oVar).b("Error", A2.j.i(i4, "isRegisteredWifiNetwork not supported for Android SDK "), null);
                    break;
                } else {
                    String str4 = (String) mVar.a("ssid");
                    List<WifiConfiguration> configuredNetworks = this.n.getConfiguredNetworks();
                    String str5 = "\"" + str4 + '\"';
                    if (configuredNetworks != null) {
                        Iterator<WifiConfiguration> it = configuredNetworks.iterator();
                        while (it.hasNext()) {
                            if (it.next().SSID.equals(str5)) {
                                ((M2.f) oVar).c(Boolean.TRUE);
                                break;
                            }
                        }
                    }
                    ((M2.f) oVar).c(Boolean.FALSE);
                    break;
                }
                break;
            case "isWiFiAPEnabled":
                if (Build.VERSION.SDK_INT < 29) {
                    try {
                        ((M2.f) oVar).c(Boolean.valueOf(this.f593p.n() == T2.b.n));
                    } catch (SecurityException e5) {
                        Log.e(j.class.getSimpleName(), e5.getMessage(), null);
                        ((M2.f) oVar).b("Exception [isWiFiAPEnabled]", e5.getMessage(), null);
                        return;
                    }
                    break;
                } else {
                    ((M2.f) oVar).c(Boolean.valueOf(this.f596s != null));
                    break;
                }
                break;
            case "forceWifiUsage":
                boolean zBooleanValue2 = ((Boolean) mVar.a("useWifi")).booleanValue();
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f592o.getSystemService("connectivity");
                if (connectivityManager == null) {
                    z4 = true;
                    zBindProcessToNetwork = true;
                } else if (zBooleanValue2) {
                    Network network = this.f591m;
                    if (network != null) {
                        zBindProcessToNetwork = connectivityManager.bindProcessToNetwork(network);
                        z4 = true;
                    } else {
                        NetworkRequest.Builder builder = new NetworkRequest.Builder();
                        builder.addTransportType(1);
                        connectivityManager.requestNetwork(builder.build(), new h(this, connectivityManager, (M2.f) oVar));
                        zBindProcessToNetwork = true;
                        z4 = false;
                    }
                } else {
                    zBindProcessToNetwork = connectivityManager.bindProcessToNetwork(null);
                    z4 = true;
                }
                if (z4) {
                    ((M2.f) oVar).c(Boolean.valueOf(zBindProcessToNetwork));
                    break;
                }
                break;
            case "showWritePermissionSettings":
                this.f593p.w(((Boolean) mVar.a("force")).booleanValue());
                ((M2.f) oVar).c(null);
                break;
            case "registerWifiNetwork":
                String str6 = (String) mVar.a("ssid");
                String str7 = (String) mVar.a("bssid");
                String str8 = (String) mVar.a("password");
                String str9 = (String) mVar.a("security");
                Boolean bool = (Boolean) mVar.a("is_hidden");
                int i5 = Build.VERSION.SDK_INT;
                if (i5 < 30) {
                    if (h(e(str6, str7, str8, str9, bool)) == -1) {
                        ((M2.f) oVar).b("Error", "Error updating network configuration", "");
                    } else {
                        ((M2.f) oVar).c(null);
                    }
                    break;
                } else {
                    WifiNetworkSuggestion.Builder builderE = L.e();
                    builderE.setSsid(str6);
                    builderE.setIsHiddenSsid(bool != null ? bool.booleanValue() : false);
                    if (str7 != null) {
                        MacAddress macAddressG = g(str7);
                        if (macAddressG == null) {
                            ((M2.f) oVar).b("Error", "Invalid BSSID representation", "");
                        } else {
                            builderE.setBssid(macAddressG);
                        }
                        break;
                    }
                    if (str9 == null || !str9.toUpperCase().equals("WPA")) {
                        if (str9 != null && str9.toUpperCase().equals("WEP")) {
                            ((M2.f) oVar).b("Error", A2.j.i(i5, "WEP is not supported for Android SDK "), "");
                        }
                        break;
                    } else {
                        builderE.setWpa2Passphrase(str8);
                    }
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                    arrayList.add(builderE.build());
                    Bundle bundle = new Bundle();
                    bundle.putParcelableArrayList("android.provider.extra.WIFI_NETWORK_LIST", arrayList);
                    Intent intent = new Intent("android.settings.WIFI_ADD_NETWORKS");
                    intent.putExtras(bundle);
                    intent.addFlags(268435456);
                    this.f592o.startActivity(intent);
                    ((M2.f) oVar).c(null);
                    break;
                }
                break;
            case "setWiFiAPPreSharedKey":
                if (Build.VERSION.SDK_INT >= 26) {
                    ((M2.f) oVar).b("Exception [setWiFiAPPreSharedKey]", "Setting WiFi password is not supported on API level >= 26", null);
                    break;
                } else {
                    String str10 = (String) mVar.a("preSharedKey");
                    WifiConfiguration wifiConfigurationM = this.f593p.m();
                    wifiConfigurationM.preSharedKey = str10;
                    this.f593p.v(wifiConfigurationM);
                    ((M2.f) oVar).c(null);
                    break;
                }
                break;
            case "getWiFiAPSSID":
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 26) {
                    WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservation = this.f596s;
                    if (localOnlyHotspotReservation == null) {
                        ((M2.f) oVar).b("Exception [getWiFiAPSSID]", "Hotspot is not enabled.", null);
                    } else if (i6 < 30) {
                        WifiConfiguration wifiConfiguration = localOnlyHotspotReservation.getWifiConfiguration();
                        if (wifiConfiguration != null) {
                            ((M2.f) oVar).c(wifiConfiguration.SSID);
                        } else {
                            ((M2.f) oVar).b("Exception [getWiFiAPSSID]", "Security type is not WifiConfiguration.KeyMgmt.None or WifiConfiguration.KeyMgmt.WPA2_PSK", null);
                        }
                    } else {
                        ((M2.f) oVar).c(localOnlyHotspotReservation.getSoftApConfiguration().getSsid());
                    }
                    break;
                } else {
                    WifiConfiguration wifiConfigurationM2 = this.f593p.m();
                    if (wifiConfigurationM2 == null || (str = wifiConfigurationM2.SSID) == null) {
                        ((M2.f) oVar).b("Exception [getWiFiAPSSID]", "SSID not found", null);
                    } else {
                        ((M2.f) oVar).c(str);
                    }
                    break;
                }
                break;
            case "getFrequency":
                ((M2.f) oVar).c(Integer.valueOf(this.n.getConnectionInfo().getFrequency()));
                break;
            case "getSSID":
                String ssid = this.n.getConnectionInfo().getSSID();
                if (ssid.startsWith("\"") && ssid.endsWith("\"")) {
                    ssid = ssid.substring(1, ssid.length() - 1);
                }
                ((M2.f) oVar).c(ssid);
                break;
            case "loadWifiList":
                if (this.f592o.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                    c((M2.f) oVar);
                    break;
                } else {
                    if (this.y) {
                        ((M2.f) oVar).b("WifiIotPlugin.Permission", "Only one permission can be requested at a time", null);
                    } else {
                        this.y = true;
                        this.f600z = (M2.f) oVar;
                        this.f594q.requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 65655435);
                    }
                    break;
                }
                break;
            case "getIP":
                int ipAddress = this.n.getConnectionInfo().getIpAddress();
                StringBuilder sb = new StringBuilder("");
                String[] strArr = {strValueOf, String.valueOf((65535 & ipAddress) >>> 8), String.valueOf((16777215 & ipAddress) >>> 16), String.valueOf(ipAddress >>> 24)};
                String strValueOf = String.valueOf(ipAddress & 255);
                sb.append(strValueOf);
                sb.append(".");
                sb.append(strArr[1]);
                sb.append(".");
                sb.append(strArr[2]);
                sb.append(".");
                sb.append(strArr[3]);
                ((M2.f) oVar).c(sb.toString());
                break;
            case "setWiFiAPSSID":
                String str11 = (String) mVar.a("ssid");
                if (Build.VERSION.SDK_INT >= 26) {
                    ((M2.f) oVar).b("Exception [setWiFiAPSSID]", "Setting SSID name is not supported on API level >= 26", null);
                    break;
                } else {
                    WifiConfiguration wifiConfigurationM3 = this.f593p.m();
                    wifiConfigurationM3.SSID = str11;
                    this.f593p.v(wifiConfigurationM3);
                    ((M2.f) oVar).c(null);
                    break;
                }
                break;
            case "getCurrentSignalStrength":
                ((M2.f) oVar).c(Integer.valueOf(this.n.getConnectionInfo().getRssi()));
                break;
            case "setSSIDHidden":
                if (Build.VERSION.SDK_INT >= 26) {
                    ((M2.f) oVar).b("Exception [setSSIDHidden]", "Setting SSID visibility is not supported on API level >= 26", null);
                    break;
                } else {
                    boolean zBooleanValue3 = ((Boolean) mVar.a("hidden")).booleanValue();
                    WifiConfiguration wifiConfigurationM4 = this.f593p.m();
                    wifiConfigurationM4.hiddenSSID = zBooleanValue3;
                    this.f593p.v(wifiConfigurationM4);
                    ((M2.f) oVar).c(null);
                    break;
                }
                break;
            case "disconnect":
                if (Build.VERSION.SDK_INT < 29) {
                    zDisconnect = this.n.disconnect();
                } else {
                    if (this.u != null) {
                        ((ConnectivityManager) this.f592o.getSystemService("connectivity")).unregisterNetworkCallback(this.u);
                        this.u = null;
                        this.f591m = null;
                    } else {
                        ArrayList arrayList2 = this.f598v;
                        if (arrayList2 == null) {
                            Log.e(j.class.getSimpleName(), "Can't disconnect from WiFi, networkCallback and networkSuggestions is null.");
                        } else if (this.n.removeNetworkSuggestions(arrayList2) == 0) {
                        }
                        zDisconnect = false;
                    }
                    zDisconnect = true;
                }
                ((M2.f) oVar).c(Boolean.valueOf(zDisconnect));
                break;
            case "getWiFiAPPreSharedKey":
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 26) {
                    WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservation2 = this.f596s;
                    if (localOnlyHotspotReservation2 == null) {
                        ((M2.f) oVar).b("Exception [getWiFiAPPreSharedKey]", "Hotspot is not enabled.", null);
                    } else if (i7 < 30) {
                        WifiConfiguration wifiConfiguration2 = localOnlyHotspotReservation2.getWifiConfiguration();
                        if (wifiConfiguration2 != null) {
                            ((M2.f) oVar).c(wifiConfiguration2.preSharedKey);
                        } else {
                            ((M2.f) oVar).b("Exception [getWiFiAPPreSharedKey]", "Security type is not WifiConfiguration.KeyMgmt.None or WifiConfiguration.KeyMgmt.WPA2_PSK", null);
                        }
                    } else {
                        ((M2.f) oVar).c(localOnlyHotspotReservation2.getSoftApConfiguration().getPassphrase());
                    }
                    break;
                } else {
                    WifiConfiguration wifiConfigurationM5 = this.f593p.m();
                    if (wifiConfigurationM5 == null || (str2 = wifiConfigurationM5.preSharedKey) == null) {
                        ((M2.f) oVar).b("Exception", "Wifi AP not Supported", null);
                    } else {
                        ((M2.f) oVar).c(str2);
                    }
                    break;
                }
                break;
            case "isConnected":
                if (this.f592o.checkSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                    a((M2.f) oVar);
                    break;
                } else {
                    if (this.y) {
                        ((M2.f) oVar).b("WifiIotPlugin.Permission", "Only one permission can be requested at a time", null);
                    } else {
                        this.y = true;
                        this.f600z = (M2.f) oVar;
                        this.f594q.requestPermissions(new String[]{"android.permission.ACCESS_NETWORK_STATE"}, 65655438);
                    }
                    break;
                }
                break;
            case "getClientList":
                Boolean bool2 = Boolean.FALSE;
                if (mVar.a("onlyReachables") != null) {
                    bool2 = (Boolean) mVar.a("onlyReachables");
                }
                Integer num = mVar.a("reachableTimeout") != null ? (Integer) mVar.a("reachableTimeout") : 300;
                T2.d dVar = new T2.d(4, bool2, (M2.f) oVar);
                if (num == null) {
                    T2.d dVar2 = this.f593p;
                    boolean zBooleanValue4 = bool2.booleanValue();
                    dVar2.getClass();
                    new Thread(new T2.c(dVar2, 300, zBooleanValue4, dVar)).start();
                    break;
                } else {
                    T2.d dVar3 = this.f593p;
                    boolean zBooleanValue5 = bool2.booleanValue();
                    int iIntValue = num.intValue();
                    dVar3.getClass();
                    new Thread(new T2.c(dVar3, iIntValue, zBooleanValue5, dVar)).start();
                    break;
                }
                break;
            case "findAndConnect":
                if (this.f592o.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                    new i(this, mVar, (M2.f) oVar, 1).start();
                    break;
                } else {
                    if (this.y) {
                        ((M2.f) oVar).b("WifiIotPlugin.Permission", "Only one permission can be requested at a time", null);
                    } else {
                        this.y = true;
                        this.f600z = (M2.f) oVar;
                        ArrayList arrayList3 = this.f588A;
                        arrayList3.clear();
                        arrayList3.add(mVar);
                        this.f594q.requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 65655437);
                    }
                    break;
                }
                break;
            case "connect":
                new i(this, mVar, (M2.f) oVar, 0).start();
                break;
            case "setEnabled":
                Boolean bool3 = (Boolean) mVar.a(SentryThread.JsonKeys.STATE);
                Boolean bool4 = (Boolean) mVar.a("shouldOpenSettings");
                if (Build.VERSION.SDK_INT < 29) {
                    this.n.setWifiEnabled(bool3.booleanValue());
                } else if (bool4 == null) {
                    Log.e(j.class.getSimpleName(), "Error `setEnabled`: shouldOpenSettings is null.");
                } else if (bool4.booleanValue()) {
                    Intent intent2 = new Intent("android.settings.WIFI_SETTINGS");
                    intent2.setFlags(268435456);
                    this.f592o.startActivity(intent2);
                } else {
                    this.n.setWifiEnabled(bool3.booleanValue());
                }
                ((M2.f) oVar).c(null);
                break;
            case "setWiFiAPEnabled":
                Boolean bool5 = (Boolean) mVar.a(SentryThread.JsonKeys.STATE);
                boolean zBooleanValue6 = bool5.booleanValue();
                if (Build.VERSION.SDK_INT >= 29) {
                    if (zBooleanValue6) {
                        this.f597t = T2.b.f1998m;
                        this.n.startLocalOnlyHotspot(new e(this, (M2.f) oVar), new Handler());
                    } else {
                        this.f597t = T2.b.f1996k;
                        WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservation3 = this.f596s;
                        if (localOnlyHotspotReservation3 != null) {
                            localOnlyHotspotReservation3.close();
                            this.f596s = null;
                            ((M2.f) oVar).c(Boolean.TRUE);
                        } else {
                            Log.e(j.class.getSimpleName(), "Can't disable WiFi AP, apReservation is null.");
                            ((M2.f) oVar).c(Boolean.FALSE);
                        }
                        this.f597t = T2.b.f1997l;
                    }
                    break;
                } else {
                    T2.d dVar4 = this.f593p;
                    WifiManager wifiManager = (WifiManager) dVar4.f2005l;
                    try {
                        dVar4.w(false);
                        if (zBooleanValue6) {
                            wifiManager.setWifiEnabled(false);
                        }
                        zBooleanValue = ((Boolean) wifiManager.getClass().getMethod("setWifiApEnabled", WifiConfiguration.class, Boolean.TYPE).invoke(wifiManager, null, bool5)).booleanValue();
                        break;
                    } catch (Exception e6) {
                        Log.e(T2.d.class.toString(), "", e6);
                        zBooleanValue = false;
                    }
                    ((M2.f) oVar).c(Boolean.valueOf(zBooleanValue));
                    break;
                }
                break;
            case "removeWifiNetwork":
                String str12 = (String) mVar.a("ssid");
                if (str12.equals("")) {
                    ((M2.f) oVar).b("Error", "No prefix SSID was given!", null);
                }
                if (Build.VERSION.SDK_INT < 29) {
                    Iterator<WifiConfiguration> it2 = this.n.getConfiguredNetworks().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            WifiConfiguration next = it2.next();
                            if (next.SSID.startsWith("\"".concat(str12))) {
                                this.n.removeNetwork(next.networkId);
                                this.n.saveConfiguration();
                                z5 = true;
                            }
                        } else {
                            z5 = false;
                        }
                    }
                } else {
                    z5 = false;
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    List networkSuggestions = this.n.getNetworkSuggestions();
                    ArrayList arrayList4 = new ArrayList();
                    int size = networkSuggestions.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        WifiNetworkSuggestion wifiNetworkSuggestionF = L.f(networkSuggestions.get(i8));
                        if (wifiNetworkSuggestionF.getSsid().startsWith(str12)) {
                            arrayList4.add(wifiNetworkSuggestionF);
                        }
                    }
                    z5 = this.n.removeNetworkSuggestions(arrayList4) == 0;
                }
                ((M2.f) oVar).c(Boolean.valueOf(z5));
                break;
            case "getWiFiAPState":
                if (Build.VERSION.SDK_INT >= 29) {
                    ((M2.f) oVar).c(this.f597t);
                    break;
                } else {
                    ((M2.f) oVar).c(Integer.valueOf(this.f593p.n().ordinal()));
                    break;
                }
                break;
            case "getBSSID":
                try {
                    ((M2.f) oVar).c(this.n.getConnectionInfo().getBSSID().toUpperCase());
                    break;
                } catch (Exception e7) {
                    ((M2.f) oVar).b("Exception", e7.getMessage(), null);
                    return;
                }
                break;
            case "isEnabled":
                ((M2.f) oVar).c(Boolean.valueOf(this.n.isWifiEnabled()));
                break;
            case "isSSIDHidden":
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 26) {
                    WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservation4 = this.f596s;
                    if (localOnlyHotspotReservation4 == null) {
                        ((M2.f) oVar).b("Exception [isSSIDHidden]", "Hotspot is not enabled.", null);
                    } else if (i9 >= 30) {
                        ((M2.f) oVar).c(Boolean.valueOf(localOnlyHotspotReservation4.getSoftApConfiguration().isHiddenSsid()));
                    } else {
                        WifiConfiguration wifiConfiguration3 = localOnlyHotspotReservation4.getWifiConfiguration();
                        if (wifiConfiguration3 != null) {
                            ((M2.f) oVar).c(Boolean.valueOf(wifiConfiguration3.hiddenSSID));
                        } else {
                            ((M2.f) oVar).b("Exception [isSSIDHidden]", "Security type is not WifiConfiguration.KeyMgmt.None or WifiConfiguration.KeyMgmt.WPA2_PSK", null);
                        }
                    }
                    break;
                } else {
                    WifiConfiguration wifiConfigurationM6 = this.f593p.m();
                    if (wifiConfigurationM6 == null || !(z6 = wifiConfigurationM6.hiddenSSID)) {
                        ((M2.f) oVar).b("Exception [isSSIDHidden]", "Wifi AP not Supported", null);
                    } else {
                        ((M2.f) oVar).c(Boolean.valueOf(z6));
                    }
                    break;
                }
                break;
            default:
                ((M2.f) oVar).a();
                break;
        }
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        W0 w4 = (W0) bVar;
        this.f594q = (Activity) w4.f7003k;
        w4.b(this);
    }

    @Override // h3.h
    public final void s(Object obj, h3.g gVar) {
        if (this.f592o.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
            f fVar = new f(this, gVar);
            this.f595r = fVar;
            this.f592o.registerReceiver(fVar, new IntentFilter("android.net.wifi.SCAN_RESULTS"));
        } else {
            if (this.y) {
                return;
            }
            this.y = true;
            ArrayList arrayList = this.f588A;
            arrayList.clear();
            arrayList.add(gVar);
            this.f594q.requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 65655436);
        }
    }
}
