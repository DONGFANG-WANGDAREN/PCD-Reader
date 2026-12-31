package T2;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2001k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f2002l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d f2003m;
    public final /* synthetic */ d n;

    public c(d dVar, int i4, boolean z4, d dVar2) {
        this.n = dVar;
        this.f2001k = i4;
        this.f2002l = z4;
        this.f2003m = dVar2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        BufferedReader bufferedReader;
        Exception e5;
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/net/arp"));
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        String[] strArrSplit = line.split(" +");
                        if (strArrSplit != null && strArrSplit.length >= 4 && strArrSplit[3].matches("..:..:..:..:..:..")) {
                            boolean zIsReachable = InetAddress.getByName(strArrSplit[0]).isReachable(this.f2001k);
                            if (!this.f2002l || zIsReachable) {
                                String str = strArrSplit[0];
                                String str2 = strArrSplit[3];
                                String str3 = strArrSplit[5];
                                a aVar = new a();
                                aVar.f1993a = str;
                                aVar.f1994b = str2;
                                aVar.f1995c = str3;
                                aVar.d = zIsReachable;
                                arrayList.add(aVar);
                            }
                        }
                    } catch (Exception e6) {
                        e5 = e6;
                        Log.e(c.class.toString(), e5.toString());
                        try {
                            bufferedReader.close();
                        } catch (IOException e7) {
                            Log.e(c.class.toString(), e7.getMessage());
                        }
                        new Handler(((Context) this.n.f2006m).getMainLooper()).post(new B.a(this, arrayList, 6, false));
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    try {
                        bufferedReader2.close();
                    } catch (IOException e8) {
                        Log.e(c.class.toString(), e8.getMessage());
                    }
                    throw th;
                }
            }
        } catch (Exception e9) {
            bufferedReader = null;
            e5 = e9;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2.close();
            throw th;
        }
        bufferedReader.close();
        new Handler(((Context) this.n.f2006m).getMainLooper()).post(new B.a(this, arrayList, 6, false));
    }
}
