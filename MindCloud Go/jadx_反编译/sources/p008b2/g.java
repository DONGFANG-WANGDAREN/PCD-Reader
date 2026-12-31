package p008b2;

import B2.b;
import M2.f;
import O.v;
import U.C0091p;
import W0.j;
import W0.l;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Log;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import com.mindcloudgo.go.R;
import h1.e;
import h3.d;
import h3.m;
import h3.n;
import h3.w;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p035i0.r;
import p035i0.s;
import p038j.o;
import p044k1.a;
import p047l1.c;
import p091v2.I;
import p104z0.y;
import v0.i;
import v0.k;
import v0.p;

/* JADX INFO: loaded from: classes.dex */
public class g implements U0.g, j, d, n, s, o, a, c, i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static g f4343l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static g f4344m;
    public static g n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4345k;

    public /* synthetic */ g(int i4) {
        this.f4345k = i4;
    }

    public static void o(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static byte[] q(long j4, I i4) {
        A0.a aVar = new A0.a(13);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(i4.size());
        Iterator<E> it = i4.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) aVar.apply(it.next()));
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j4);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static T2.d r(Context context, String[] strArr, String str, b bVar) {
        String[] strArrV = v(context);
        int length = strArrV.length;
        int i4 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i4 >= length) {
                return null;
            }
            String str2 = strArrV[i4];
            int i5 = 0;
            while (true) {
                int i6 = i5 + 1;
                if (i5 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i5 = i6;
                }
            }
            if (zipFile != null) {
                int i7 = 0;
                while (true) {
                    int i8 = i7 + 1;
                    if (i7 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c5 = File.separatorChar;
                            sb.append(c5);
                            sb.append(str3);
                            sb.append(c5);
                            sb.append(str);
                            String string = sb.toString();
                            bVar.i("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                T2.d dVar = new T2.d(12, false);
                                dVar.f2005l = zipFile;
                                dVar.f2006m = entry;
                                return dVar;
                            }
                        }
                        i7 = i8;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i4++;
        }
    }

    public static String[] t(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c5 = File.separatorChar;
        sb.append(c5);
        sb.append("([^\\");
        sb.append(c5);
        sb.append("]*)");
        sb.append(c5);
        sb.append(str);
        Pattern patternCompile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : v(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static boolean u(Q.b bVar, Editable editable, int i4, int i5, boolean z4) {
        int iMin;
        if (editable != null && i4 >= 0 && i5 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z4) {
                    int iMax = Math.max(i4, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z5 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z5) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z5) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z5 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i5, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z6 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z6) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z6) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z6 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i4, 0);
                    iMin = Math.min(selectionEnd + i5, editable.length());
                }
                v[] vVarArr = (v[]) editable.getSpans(selectionStart, iMin, v.class);
                if (vVarArr != null && vVarArr.length > 0) {
                    for (v vVar : vVarArr) {
                        int spanStart = editable.getSpanStart(vVar);
                        int spanEnd = editable.getSpanEnd(vVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    bVar.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    bVar.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static String[] v(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    public static final k y(PackageInfo packageInfo, k... kVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            l lVar = new l(packageInfo.signatures[0].toByteArray());
            for (int i4 = 0; i4 < kVarArr.length; i4++) {
                if (kVarArr[i4].equals(lVar)) {
                    return kVarArr[i4];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b A[RETURN] */
    public static final boolean z(PackageInfo packageInfo) {
        PackageInfo packageInfo2;
        boolean z4;
        k kVarY;
        if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z4 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
                packageInfo2 = packageInfo;
            } else {
                packageInfo2 = packageInfo;
            }
            if (packageInfo != null && packageInfo2.signatures != null) {
                if (z4) {
                    kVarY = y(packageInfo2, m.f4351a);
                } else {
                    kVarY = y(packageInfo2, m.f4351a[0]);
                }
                if (kVarY != null) {
                    return true;
                }
            }
            return false;
        }
        packageInfo2 = null;
        z4 = true;
        if (packageInfo != null) {
            if (z4) {
                kVarY = y(packageInfo2, m.f4351a);
            } else {
                kVarY = y(packageInfo2, m.f4351a[0]);
            }
            if (kVarY != null) {
                return true;
            }
        }
        return false;
    }

    @Override // p035i0.s
    public p M() {
        return new r(p035i0.o.f6127l, null);
    }

    @Override // W0.j
    public boolean b(C0091p c0091p) {
        return false;
    }

    @Override // W0.j
    public int c(C0091p c0091p) {
        return 1;
    }

    @Override // v0.i
    public e d(k kVar, long j4, long j5, IOException iOException, int i4) {
        return v0.n.f8877o;
    }

    @Override // U0.g
    public y f() {
        return new B0.b(-9223372036854775807L);
    }

    @Override // v0.i
    public /* bridge */ /* synthetic */ void g(k kVar, long j4, long j5, boolean z4) {
    }

    @Override // p044k1.a
    public CharSequence h(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        if (TextUtils.isEmpty(null)) {
            return editTextPreference.f3851k.getString(R.string.not_set);
        }
        return null;
    }

    @Override // p038j.o
    public boolean i(p038j.i iVar) {
        return false;
    }

    @Override // U0.g
    public long j(p104z0.p pVar) {
        return -1L;
    }

    @Override // W0.j
    public l m(C0091p c0091p) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // h3.n
    public void onMethodCall(m mVar, h3.o oVar) {
        switch (this.f4345k) {
            case 22:
                ((f) oVar).c(null);
                break;
            default:
                ((f) oVar).c(null);
                break;
        }
    }

    @Override // h3.d
    public void p(ByteBuffer byteBuffer, Y2.g gVar) {
        w.f5987b.getClass();
        w.c(byteBuffer);
    }

    public Signature[] s(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // v0.i
    public /* bridge */ /* synthetic */ void w(k kVar, long j4, long j5) {
    }

    @Override // p035i0.s
    public p x(p035i0.o oVar, p035i0.l lVar) {
        return new r(oVar, lVar);
    }

    public /* synthetic */ g(int i4, Object obj) {
        this.f4345k = i4;
    }

    public g() {
        this.f4345k = 14;
        new ArrayList();
        new CopyOnWriteArrayList();
    }

    @Override // p047l1.c
    public void k() {
    }

    @Override // U0.g
    public void n(long j4) {
    }

    @Override // p038j.o
    public void a(p038j.i iVar, boolean z4) {
    }

    @Override // p047l1.c
    public void l(int i4, Object obj) {
    }
}
