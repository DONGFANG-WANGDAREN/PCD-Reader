package E2;

import K3.i;
import X.G;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p015d0.C0192b;
import p015d0.C0194d;
import p100x3.f;
import p100x3.g;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AudioDeviceCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f345b;

    public /* synthetic */ a(int i4, Object obj) {
        this.f344a = i4;
        this.f345b = obj;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        switch (this.f344a) {
            case 0:
                i.e(audioDeviceInfoArr, "addedDevices");
                HashSet hashSet = ((b) this.f345b).f349e;
                List listQ = f.q(audioDeviceInfoArr);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listQ) {
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    if (audioDeviceInfo.isSource() && audioDeviceInfo.getType() != 18 && audioDeviceInfo.getType() != 25 && audioDeviceInfo.getType() != 28) {
                        arrayList.add(obj);
                    }
                }
                hashSet.addAll(arrayList);
                break;
            default:
                C0194d c0194d = (C0194d) this.f345b;
                c0194d.a(C0192b.b(c0194d.f4820a, c0194d.f4826i, c0194d.f4825h));
                break;
        }
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        switch (this.f344a) {
            case 0:
                i.e(audioDeviceInfoArr, "removedDevices");
                b bVar = (b) this.f345b;
                AudioManager audioManager = bVar.f348c;
                HashSet hashSet = bVar.f349e;
                List listQ = f.q(audioDeviceInfoArr);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listQ) {
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    if (audioDeviceInfo.isSource() && audioDeviceInfo.getType() != 18 && audioDeviceInfo.getType() != 25 && audioDeviceInfo.getType() != 28) {
                        arrayList.add(obj);
                    }
                }
                hashSet.removeAll(g.D(arrayList));
                if (hashSet == null || !hashSet.isEmpty()) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        if (((AudioDeviceInfo) it.next()).getType() == 7) {
                            break;
                        }
                    }
                }
                if (audioManager.isBluetoothScoAvailableOffCall()) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        audioManager.clearCommunicationDevice();
                    } else if (audioManager.isBluetoothScoOn()) {
                        audioManager.stopBluetoothSco();
                    }
                }
                break;
            default:
                C0194d c0194d = (C0194d) this.f345b;
                if (G.m(audioDeviceInfoArr, c0194d.f4825h)) {
                    c0194d.f4825h = null;
                }
                c0194d.a(C0192b.b(c0194d.f4820a, c0194d.f4826i, c0194d.f4825h));
                break;
        }
    }
}
