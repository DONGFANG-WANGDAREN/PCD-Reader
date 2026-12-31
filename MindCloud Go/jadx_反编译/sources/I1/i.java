package I1;

import android.net.wifi.ScanResult;
import h3.m;
import h3.o;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Thread {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f585k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ m f586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j f587m;
    public final /* synthetic */ o n;

    public /* synthetic */ i(j jVar, m mVar, o oVar, int i4) {
        this.f585k = i4;
        this.f587m = jVar;
        this.f586l = mVar;
        this.n = oVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        String str;
        switch (this.f585k) {
            case 0:
                m mVar = this.f586l;
                j.d(this.f587m, (M2.f) this.n, (String) mVar.a("ssid"), (String) mVar.a("bssid"), (String) mVar.a("password"), (String) mVar.a("security"), (Boolean) mVar.a("join_once"), (Boolean) mVar.a("with_internet"), (Boolean) mVar.a("is_hidden"), (Integer) mVar.a("timeout_in_seconds"));
                break;
            default:
                m mVar2 = this.f586l;
                String str2 = (String) mVar2.a("ssid");
                String str3 = (String) mVar2.a("bssid");
                String str4 = (String) mVar2.a("password");
                Boolean bool = (Boolean) mVar2.a("join_once");
                Boolean bool2 = (Boolean) mVar2.a("with_internet");
                Integer num = (Integer) mVar2.a("timeout_in_seconds");
                String str5 = str3;
                String str6 = null;
                for (ScanResult scanResult : this.f587m.n.getScanResults()) {
                    if (str2.equals("" + scanResult.SSID) && ((str = scanResult.BSSID) == null || str5 == null || str.equals(str5))) {
                        String str7 = scanResult.capabilities;
                        str6 = "WPA";
                        if (!str7.contains("WPA") && !str7.contains("WPA2") && !str7.contains("WPA/WPA2 PSK")) {
                            str6 = "WEP";
                            if (!str7.contains("WEP")) {
                                str6 = null;
                            }
                        }
                        if (str5 == null) {
                            str5 = scanResult.BSSID;
                        }
                    }
                }
                j.d(this.f587m, this.n, str2, str5, str4, str6, bool, bool2, Boolean.FALSE, num);
                break;
        }
    }
}
