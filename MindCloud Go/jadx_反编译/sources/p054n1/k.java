package p054n1;

import K3.i;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.webkit.WebSettings;
import d4.a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import java.util.UUID;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p030g3.n;
import p104z0.F;
import p104z0.h;
import p104z0.q;
import p104z0.y;
import u1.g;
import u1.j;
import v0.o;

/* JADX INFO: loaded from: classes.dex */
public final class k implements o, h, q {
    public /* synthetic */ k(Object obj) {
    }

    public static String d(Context context, Uri uri) {
        try {
            String extensionFromMimeType = uri.getScheme().equals("content") ? MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri)) : MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString());
            if (extensionFromMimeType == null || extensionFromMimeType.isEmpty()) {
                return null;
            }
            return "." + h(extensionFromMimeType);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0061 A[Catch: all -> 0x0081, TryCatch #1 {all -> 0x0081, blocks: (B:4:0x000d, B:13:0x004f, B:26:0x0065, B:28:0x006b, B:33:0x0084, B:40:0x00a7, B:47:0x00d3, B:57:0x00e5, B:56:0x00e2, B:35:0x008b, B:39:0x009d, B:38:0x0099, B:24:0x0061, B:22:0x005e, B:21:0x005b, B:52:0x00dc, B:7:0x0039, B:9:0x003f, B:12:0x0047, B:17:0x0055, B:42:0x00bf, B:43:0x00c1, B:45:0x00c8, B:46:0x00cc), top: B:68:0x000d, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[Catch: IOException | IllegalArgumentException | SecurityException -> 0x00f2, IOException | IllegalArgumentException | SecurityException -> 0x00f2, IOException | IllegalArgumentException | SecurityException -> 0x00f2, SYNTHETIC, TRY_LEAVE, TryCatch #6 {IOException | IllegalArgumentException | SecurityException -> 0x00f2, blocks: (B:3:0x0005, B:48:0x00d6, B:48:0x00d6, B:48:0x00d6, B:64:0x00f1, B:64:0x00f1, B:64:0x00f1, B:63:0x00ee, B:63:0x00ee, B:63:0x00ee), top: B:77:0x0005 }] */
    public static String e(Context context, Uri uri) {
        String strH;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                File file = new File(context.getCacheDir(), UUID.randomUUID().toString());
                file.mkdir();
                file.deleteOnExit();
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (!cursorQuery.moveToFirst() || cursorQuery.getColumnCount() < 1) {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            strH = null;
                        } else {
                            strH = h(cursorQuery.getString(0));
                            cursorQuery.close();
                        }
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } else {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    strH = null;
                }
                String strD = d(context, uri);
                if (strH == null) {
                    Log.w("FileUtils", "Cannot get file name for " + uri);
                    if (strD == null) {
                        strD = ".jpg";
                    }
                    strH = "image_picker".concat(strD);
                } else if (strD != null) {
                    StringBuilder sb = new StringBuilder();
                    int iLastIndexOf = strH.lastIndexOf(46);
                    if (iLastIndexOf >= 0) {
                        strH = strH.substring(0, iLastIndexOf);
                    }
                    sb.append(strH);
                    sb.append(strD);
                    strH = sb.toString();
                }
                File fileG = g(new File(file, strH).getPath(), file.getCanonicalPath());
                FileOutputStream fileOutputStream = new FileOutputStream(fileG);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i4 = inputStreamOpenInputStream.read(bArr);
                        if (i4 == -1) {
                            fileOutputStream.flush();
                            String path = fileG.getPath();
                            fileOutputStream.close();
                            inputStreamOpenInputStream.close();
                            return path;
                        }
                        fileOutputStream.write(bArr, 0, i4);
                        if (inputStreamOpenInputStream != null) {
                            throw th;
                        }
                        try {
                            inputStreamOpenInputStream.close();
                            throw th;
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        fileOutputStream.close();
                        throw th4;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                        throw th4;
                    }
                }
            } catch (Throwable th6) {
                if (inputStreamOpenInputStream != null) {
                    throw th6;
                }
                inputStreamOpenInputStream.close();
                throw th6;
            }
        } catch (IOException | IllegalArgumentException | SecurityException unused) {
            return null;
        }
    }

    public static File g(String str, String str2) {
        File file = new File(str);
        if (file.getCanonicalPath().startsWith(str2)) {
            return file;
        }
        throw new IllegalArgumentException("Trying to open path outside of the expected directory. File: " + file.getCanonicalPath() + " was expected to be within directory: " + str2 + ".");
    }

    public static String h(String str) {
        if (str == null) {
            return null;
        }
        String[] strArr = {"..", "/"};
        String[] strArrSplit = str.split("/");
        String strReplace = strArrSplit[strArrSplit.length - 1];
        for (int i4 = 0; i4 < 2; i4++) {
            strReplace = strReplace.replace(strArr[i4], "_");
        }
        return strReplace;
    }

    public static void i(WebSettings webSettings, boolean z4) {
        n gVar;
        if (!j.f8653b.b()) {
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        int i4 = 29;
        try {
            gVar = new n(i4, (WebSettingsBoundaryInterface) a.b(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) u1.k.f8654a.f8656a).convertSettings(webSettings)));
        } catch (ClassCastException e5) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e5;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e5);
            gVar = new g(i4, null);
        }
        gVar.A(z4);
    }

    public String c(List list) throws IOException {
        i.e(list, "list");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(list);
        objectOutputStream.flush();
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        i.d(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    @Override // p104z0.q
    public F u(int i4, int i5) {
        return new p104z0.n();
    }

    @Override // v0.o
    public void a() {
    }

    @Override // p104z0.q
    public void f() {
    }

    @Override // p104z0.h
    public long b(long j4) {
        return j4;
    }

    @Override // p104z0.q
    public void o(y yVar) {
    }
}
