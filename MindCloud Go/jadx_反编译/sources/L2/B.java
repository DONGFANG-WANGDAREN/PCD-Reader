package L2;

import android.util.Log;
import android.util.Pair;
import com.mindcloudgo.go.MainActivity;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import p042k.W0;
import p072r0.C0332t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f960k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f961l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f962m;
    public final /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f963o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f964p;

    public /* synthetic */ B(p006b0.a0 a0Var, Pair pair, C0332t c0332t, p058o0.g gVar, int i4) {
        this.f960k = 2;
        this.f961l = a0Var;
        this.f964p = pair;
        this.n = c0332t;
        this.f963o = gVar;
        this.f962m = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f960k;
        boolean z4 = true;
        int i5 = this.f962m;
        int i6 = 0;
        Object obj = this.f963o;
        Object obj2 = this.n;
        Object obj3 = this.f964p;
        Object obj4 = this.f961l;
        switch (i4) {
            case 0:
                W0 w4 = (W0) obj4;
                String str = (String) obj3;
                MainActivity mainActivity = (MainActivity) obj2;
                M2.f fVar = (M2.f) obj;
                MainActivity.Companion companion = MainActivity.f4623n0;
                w4.getClass();
                C0055f c0055f = (C0055f) ((ConcurrentHashMap) w4.f7005m).get(Integer.valueOf(i5));
                if (c0055f == null) {
                    z4 = false;
                } else {
                    try {
                        OutputStream outputStream = c0055f.f1080c;
                        byte[] bytes = str.getBytes(T3.a.f2007a);
                        K3.i.d(bytes, "getBytes(...)");
                        outputStream.write(bytes);
                        outputStream.flush();
                    } catch (Exception e5) {
                        Log.e("CellularSocketHelper", "发送数据失败: socketId=" + i5, e5);
                        z4 = false;
                    }
                }
                mainActivity.runOnUiThread(new I(fVar, z4, i6));
                break;
            case 1:
                W0 w5 = (W0) obj4;
                byte[] bArr = (byte[]) obj3;
                MainActivity mainActivity2 = (MainActivity) obj2;
                M2.f fVar2 = (M2.f) obj;
                MainActivity.Companion companion2 = MainActivity.f4623n0;
                w5.getClass();
                C0055f c0055f2 = (C0055f) ((ConcurrentHashMap) w5.f7005m).get(Integer.valueOf(i5));
                if (c0055f2 == null) {
                    z4 = false;
                } else {
                    try {
                        OutputStream outputStream2 = c0055f2.f1080c;
                        outputStream2.write(bArr);
                        outputStream2.flush();
                    } catch (Exception e6) {
                        Log.e("CellularSocketHelper", "发送字节失败: socketId=" + i5, e6);
                        z4 = false;
                    }
                }
                mainActivity2.runOnUiThread(new I(fVar2, z4, 4));
                break;
            default:
                Pair pair = (Pair) obj3;
                ((p006b0.a0) obj4).f4152b.f4181h.y(((Integer) pair.first).intValue(), (p072r0.B) pair.second, (C0332t) obj2, (p058o0.g) obj, this.f962m);
                break;
        }
    }

    public /* synthetic */ B(W0 w4, int i4, Serializable serializable, MainActivity mainActivity, M2.f fVar, int i5) {
        this.f960k = i5;
        this.f961l = w4;
        this.f962m = i4;
        this.f964p = serializable;
        this.n = mainActivity;
        this.f963o = fVar;
    }
}
