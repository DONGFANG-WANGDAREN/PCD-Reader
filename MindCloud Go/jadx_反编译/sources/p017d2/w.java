package p017d2;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import p011c0.e;
import p013c2.g;
import p013c2.h;
import p021e2.n;
import p021e2.s;
import p029g2.b;
import p052m2.f;
import p079s2.a;
import p079s2.c;
import p079s2.d;

/* JADX INFO: loaded from: classes.dex */
public final class w extends c implements g, h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f4999j = p074r2.b.f8304a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f5000c;
    public final Handler d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f5001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f5002f;
    public final e g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f5003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o f5004i;

    public w(Context context, f fVar, e eVar) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 0);
        this.f5000c = context;
        this.d = fVar;
        this.g = eVar;
        this.f5002f = (Set) eVar.f4417a;
        this.f5001e = f4999j;
    }

    @Override // p013c2.h
    public final void a(p008b2.a aVar) {
        this.f5004i.c(aVar);
    }

    @Override // p013c2.g
    public final void b(int i4) {
        o oVar = this.f5004i;
        m mVar = (m) ((d) oVar.f4984f).f4959t.get((b) oVar.f4982c);
        if (mVar != null) {
            if (mVar.f4974j) {
                mVar.p(new p008b2.a(17));
            } else {
                mVar.b(i4);
            }
        }
    }

    @Override // p013c2.g
    public final void d() {
        GoogleSignInAccount googleSignInAccountA;
        a aVar = this.f5003h;
        aVar.getClass();
        try {
            aVar.f8482J.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                Context context = aVar.f4596m;
                ReentrantLock reentrantLock = p003a2.a.f3371c;
                s.d(context);
                ReentrantLock reentrantLock2 = p003a2.a.f3371c;
                reentrantLock2.lock();
                try {
                    if (p003a2.a.d == null) {
                        p003a2.a.d = new p003a2.a(context.getApplicationContext());
                    }
                    p003a2.a aVar2 = p003a2.a.d;
                    reentrantLock2.unlock();
                    String strA = aVar2.a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strA)) {
                        String strA2 = aVar2.a("googleSignInAccount:" + strA);
                        if (strA2 != null) {
                            try {
                                googleSignInAccountA = GoogleSignInAccount.a(strA2);
                            } catch (JSONException unused) {
                                googleSignInAccountA = null;
                            }
                        }
                    }
                    googleSignInAccountA = null;
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            } else {
                googleSignInAccountA = null;
            }
            Integer num = aVar.L;
            s.d(num);
            n nVar = new n(2, account, num.intValue(), googleSignInAccountA);
            d dVar = (d) aVar.p();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(dVar.d);
            int i4 = p052m2.c.f7332a;
            parcelObtain.writeInt(1);
            int iD0 = k2.a.d0(parcelObtain, 20293);
            k2.a.g0(parcelObtain, 1, 4);
            parcelObtain.writeInt(1);
            k2.a.Z(parcelObtain, 2, nVar, 0);
            k2.a.f0(parcelObtain, iD0);
            parcelObtain.writeStrongBinder(this);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                dVar.f7330c.transact(12, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (RemoteException e5) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.d.post(new B.a(this, new p079s2.f(1, new p008b2.a(8, null), null), 10, false));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e5);
            }
        }
    }
}
