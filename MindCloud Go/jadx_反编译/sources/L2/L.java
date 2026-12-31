package L2;

import android.util.Log;
import com.mindcloudgo.go.MainActivity;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f989k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MainActivity f991m;
    public final /* synthetic */ M2.f n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f992o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f993p;

    public /* synthetic */ L(M2.f fVar, MainActivity mainActivity, X x, boolean z4, W0 w4) {
        this.n = fVar;
        this.f991m = mainActivity;
        this.f992o = x;
        this.f990l = z4;
        this.f993p = w4;
    }

    /* JADX WARN: Code duplicated, block: B:175:0x0216 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r7;
        FileOutputStream fileOutputStream;
        String str;
        String str2;
        Throwable th;
        String str3;
        FileInputStream fileInputStream;
        ?? r22;
        String str4;
        String str5;
        String str6;
        long length;
        L l3 = this;
        int i4 = l3.f989k;
        M2.f fVar = l3.n;
        MainActivity mainActivity = l3.f991m;
        final ?? r4 = l3.f990l;
        Object obj = l3.f993p;
        Object obj2 = l3.f992o;
        switch (i4) {
            case 0:
                final W0 w4 = (W0) obj;
                MainActivity.Companion companion = MainActivity.f4623n0;
                fVar.c(mainActivity.l((X) obj2, new J3.a() { // from class: L2.V
                    @Override // J3.a
                    public final Object invoke() {
                        MainActivity.Companion companion2 = MainActivity.f4623n0;
                        return Boolean.valueOf(r4 && w4.c());
                    }
                }));
                return;
            default:
                String str7 = (String) obj2;
                List list = (List) obj;
                MainActivity.Companion companion2 = MainActivity.f4623n0;
                C0072x c0072x = new C0072x(mainActivity, 6);
                String str8 = "ZipBuilder";
                try {
                    Iterator it = list.iterator();
                    L l4 = null;
                    long j4 = 0;
                    while (it.hasNext()) {
                        try {
                            try {
                                String str9 = (String) p100x3.g.t((List) it.next());
                                File file = str9 != null ? new File(str9) : null;
                                if (file == null) {
                                    length = 0;
                                } else {
                                    File file2 = file.isFile() ? file : null;
                                    if (file2 != null) {
                                        length = file2.length();
                                    } else {
                                        length = 0;
                                    }
                                }
                                j4 += length * ((long) 2);
                                c0072x = c0072x;
                                l4 = null;
                            } catch (Exception e5) {
                                e = e5;
                                mainActivity = mainActivity;
                                r4 = "ZipBuilder";
                                l3 = null;
                                Log.e(r4, "ZIP 构建失败", e);
                                r7 = l3;
                                mainActivity.runOnUiThread(new I(fVar, r7, 1));
                                return;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            l3 = l4;
                            r4 = "ZipBuilder";
                            Log.e(r4, "ZIP 构建失败", e);
                            r7 = l3;
                            mainActivity.runOnUiThread(new I(fVar, r7, 1));
                            return;
                        }
                        break;
                    }
                    C0072x c0072x2 = c0072x;
                    K3.q qVar = new K3.q();
                    K3.q qVar2 = new K3.q();
                    K3.q qVar3 = new K3.q();
                    qVar3.f899k = System.nanoTime();
                    try {
                        try {
                            V.i.a(j4, qVar, qVar2, qVar3, c0072x2, true);
                            FileOutputStream fileOutputStream2 = new FileOutputStream(str7);
                            try {
                                ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream2);
                                l3 = null;
                                try {
                                    try {
                                        zipOutputStream.setLevel(0);
                                        try {
                                            byte[] bArr = new byte[65536];
                                            Iterator it2 = list.iterator();
                                            ?? r5 = r4;
                                            str8 = str8;
                                            while (it2.hasNext()) {
                                                it2 = it2;
                                                List list2 = (List) it2.next();
                                                list = list;
                                                try {
                                                    String str10 = (String) list2.get(0);
                                                    long j5 = j4;
                                                    String str11 = (String) list2.get(1);
                                                    File file3 = new File(str10);
                                                    if (file3.exists()) {
                                                        try {
                                                            if (file3.isFile()) {
                                                                FileOutputStream fileOutputStream3 = fileOutputStream2;
                                                                str3 = str8;
                                                                try {
                                                                    long length2 = file3.length();
                                                                    CRC32 crc32 = new CRC32();
                                                                    long j6 = length2;
                                                                    FileInputStream fileInputStream2 = new FileInputStream(file3);
                                                                    try {
                                                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream2);
                                                                        File file4 = file3;
                                                                        ?? r6 = r5;
                                                                        while (true) {
                                                                            try {
                                                                                int i5 = bufferedInputStream.read(bArr);
                                                                                if (i5 > 0) {
                                                                                    FileOutputStream fileOutputStream4 = fileOutputStream3;
                                                                                    try {
                                                                                        crc32.update(bArr, 0, i5);
                                                                                        K3.q qVar4 = qVar2;
                                                                                        K3.q qVar5 = qVar3;
                                                                                        qVar.f899k += (long) i5;
                                                                                        fileOutputStream = fileOutputStream4;
                                                                                        qVar3 = qVar5;
                                                                                        qVar2 = qVar4;
                                                                                        long j7 = j5;
                                                                                        mainActivity = mainActivity;
                                                                                        CRC32 crc33 = crc32;
                                                                                        File file5 = file4;
                                                                                        long j8 = j6;
                                                                                        ?? r23 = r6;
                                                                                        fileInputStream = fileInputStream2;
                                                                                        try {
                                                                                            V.i.a(j7, qVar, qVar2, qVar3, c0072x2, false);
                                                                                            file4 = file5;
                                                                                            crc32 = crc33;
                                                                                            fileInputStream2 = fileInputStream;
                                                                                            mainActivity = mainActivity;
                                                                                            j5 = j7;
                                                                                            r6 = r23 == true ? 1 : 0;
                                                                                            fileOutputStream3 = fileOutputStream;
                                                                                            j6 = j8;
                                                                                        } catch (Throwable th2) {
                                                                                            th = th2;
                                                                                            Throwable th3 = th;
                                                                                            try {
                                                                                                throw th3;
                                                                                            } catch (Throwable th4) {
                                                                                                k2.a.i(bufferedInputStream, th3);
                                                                                                throw th4;
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th5) {
                                                                                        th = th5;
                                                                                        mainActivity = mainActivity;
                                                                                        fileInputStream = fileInputStream2;
                                                                                        fileOutputStream = fileOutputStream4;
                                                                                    }
                                                                                } else {
                                                                                    fileOutputStream = fileOutputStream3;
                                                                                    j4 = j5;
                                                                                    mainActivity = mainActivity;
                                                                                    CRC32 crc34 = crc32;
                                                                                    File file6 = file4;
                                                                                    long j9 = j6;
                                                                                    r22 = r6;
                                                                                    fileInputStream = fileInputStream2;
                                                                                    try {
                                                                                        bufferedInputStream.close();
                                                                                        try {
                                                                                            fileInputStream.close();
                                                                                            ZipEntry zipEntry = new ZipEntry(str11);
                                                                                            zipEntry.setMethod(0);
                                                                                            zipEntry.setSize(j9);
                                                                                            zipEntry.setCompressedSize(j9);
                                                                                            zipEntry.setCrc(crc34.getValue());
                                                                                            zipOutputStream.putNextEntry(zipEntry);
                                                                                            FileInputStream fileInputStream3 = new FileInputStream(file6);
                                                                                            try {
                                                                                                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(fileInputStream3);
                                                                                                while (true) {
                                                                                                    try {
                                                                                                        int i6 = bufferedInputStream2.read(bArr);
                                                                                                        if (i6 > 0) {
                                                                                                            zipOutputStream.write(bArr, 0, i6);
                                                                                                            String str12 = str7;
                                                                                                            qVar.f899k += (long) i6;
                                                                                                            V.i.a(j4, qVar, qVar2, qVar3, c0072x2, false);
                                                                                                            str7 = str12;
                                                                                                        } else {
                                                                                                            String str13 = str7;
                                                                                                            bufferedInputStream2.close();
                                                                                                            fileInputStream3.close();
                                                                                                            zipOutputStream.closeEntry();
                                                                                                            str7 = str13;
                                                                                                            mainActivity = mainActivity;
                                                                                                            str4 = str3;
                                                                                                        }
                                                                                                    } catch (Throwable th6) {
                                                                                                        try {
                                                                                                            throw th6;
                                                                                                        } catch (Throwable th7) {
                                                                                                            k2.a.i(bufferedInputStream2, th6);
                                                                                                            throw th7;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } catch (Throwable th8) {
                                                                                                try {
                                                                                                    throw th8;
                                                                                                } catch (Throwable th9) {
                                                                                                    k2.a.i(fileInputStream3, th8);
                                                                                                    throw th9;
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th10) {
                                                                                            th = th10;
                                                                                            th = th;
                                                                                            r4 = str3;
                                                                                            l3 = null;
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (Throwable th11) {
                                                                                        th = th11;
                                                                                        Throwable th12 = th;
                                                                                        try {
                                                                                            throw th12;
                                                                                        } catch (Throwable th13) {
                                                                                            k2.a.i(fileInputStream, th12);
                                                                                            throw th13;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th14) {
                                                                                th = th14;
                                                                                mainActivity = mainActivity;
                                                                                fileOutputStream = fileOutputStream3;
                                                                                fileInputStream = fileInputStream2;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th15) {
                                                                        th = th15;
                                                                        mainActivity = mainActivity;
                                                                        fileOutputStream = fileOutputStream3;
                                                                        fileInputStream = fileInputStream2;
                                                                    }
                                                                } catch (Throwable th16) {
                                                                    th = th16;
                                                                    mainActivity = mainActivity;
                                                                    fileOutputStream = fileOutputStream3;
                                                                }
                                                            } else {
                                                                r22 = r5 == true ? 1 : 0;
                                                                str5 = str7;
                                                                fileOutputStream = fileOutputStream2;
                                                                str6 = str8;
                                                                j4 = j5;
                                                                l3 = null;
                                                                mainActivity = mainActivity;
                                                                if (r22 == 0) {
                                                                    str2 = str6;
                                                                    throw new IllegalStateException(("Missing export source: " + str10).toString());
                                                                }
                                                                try {
                                                                    str2 = str6;
                                                                    try {
                                                                        Log.w(str2, "跳过不存在的文件: " + str10);
                                                                        str4 = str2;
                                                                        str7 = str5;
                                                                        mainActivity = mainActivity;
                                                                    } catch (Throwable th17) {
                                                                        th = th17;
                                                                    }
                                                                } catch (Throwable th18) {
                                                                    th = th18;
                                                                    str2 = str6;
                                                                }
                                                                th = th17;
                                                                th = th;
                                                                r4 = str2;
                                                            }
                                                            r5 = r22;
                                                            fileOutputStream2 = fileOutputStream;
                                                            str8 = str4;
                                                        } catch (Throwable th19) {
                                                            th = th19;
                                                            mainActivity = mainActivity;
                                                            fileOutputStream = fileOutputStream2;
                                                            str3 = str8;
                                                        }
                                                    } else {
                                                        r22 = r5 == true ? 1 : 0;
                                                        str5 = str7;
                                                        fileOutputStream = fileOutputStream2;
                                                        str6 = str8;
                                                        j4 = j5;
                                                        l3 = null;
                                                        mainActivity = mainActivity;
                                                        if (r22 == 0) {
                                                            str2 = str6;
                                                            throw new IllegalStateException(("Missing export source: " + str10).toString());
                                                        }
                                                        str2 = str6;
                                                        Log.w(str2, "跳过不存在的文件: " + str10);
                                                        str4 = str2;
                                                        str7 = str5;
                                                        mainActivity = mainActivity;
                                                        r5 = r22;
                                                        fileOutputStream2 = fileOutputStream;
                                                        str8 = str4;
                                                        th = th17;
                                                        th = th;
                                                        r4 = str2;
                                                    }
                                                } catch (Throwable th20) {
                                                    th = th20;
                                                    mainActivity = mainActivity;
                                                    l3 = null;
                                                    str = str8;
                                                    fileOutputStream = fileOutputStream2;
                                                    str2 = str;
                                                }
                                                try {
                                                    throw th;
                                                } catch (Throwable th21) {
                                                    k2.a.i(zipOutputStream, th);
                                                    throw th21;
                                                }
                                            }
                                            mainActivity = mainActivity;
                                            List list3 = list;
                                            String str14 = str7;
                                            FileOutputStream fileOutputStream5 = fileOutputStream2;
                                            String str15 = str8;
                                            zipOutputStream.close();
                                            fileOutputStream5.close();
                                            V.i.a(j4, qVar, qVar2, qVar3, c0072x2, true);
                                            Log.i(str15, "ZIP 构建完成: " + str14 + ", " + list3.size() + " 个文件");
                                            r7 = 1;
                                            mainActivity.runOnUiThread(new I(fVar, r7, 1));
                                            return;
                                        } catch (Throwable th22) {
                                            th = th22;
                                            mainActivity = mainActivity;
                                            fileOutputStream = fileOutputStream2;
                                            str2 = str8;
                                            l3 = null;
                                        }
                                    } catch (Throwable th23) {
                                        th = th23;
                                        Throwable th24 = th;
                                        try {
                                            throw th24;
                                        } catch (Throwable th25) {
                                            k2.a.i(fileOutputStream, th24);
                                            throw th25;
                                        }
                                    }
                                } catch (Throwable th26) {
                                    th = th26;
                                    mainActivity = mainActivity;
                                    str = str8;
                                }
                            } catch (Throwable th27) {
                                th = th27;
                                mainActivity = mainActivity;
                                fileOutputStream = fileOutputStream2;
                                r4 = "ZipBuilder";
                                l3 = null;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            Log.e(r4, "ZIP 构建失败", e);
                            r7 = l3;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        mainActivity = mainActivity;
                        r4 = "ZipBuilder";
                        l3 = null;
                        Log.e(r4, "ZIP 构建失败", e);
                        r7 = l3;
                    }
                } catch (Exception e9) {
                    e = e9;
                    l3 = null;
                }
                break;
        }
    }

    public /* synthetic */ L(String str, List list, boolean z4, MainActivity mainActivity, M2.f fVar) {
        this.f992o = str;
        this.f993p = list;
        this.f990l = z4;
        this.f991m = mainActivity;
        this.n = fVar;
    }
}
