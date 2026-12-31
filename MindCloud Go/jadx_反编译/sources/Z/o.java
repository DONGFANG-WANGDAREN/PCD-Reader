package Z;

import X.AbstractC0126a;
import X.G;
import android.net.TrafficStats;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import p091v2.f0;

/* JADX INFO: loaded from: classes.dex */
public final class o extends c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f3246A;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f3247o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3248p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f3249q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f3250r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final T2.d f3251s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final T2.d f3252t;
    public k u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public HttpURLConnection f3253v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public InputStream f3254w;
    public boolean x;
    public int y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f3255z;

    public o(String str, int i4, int i5, boolean z4, T2.d dVar) {
        super(true);
        this.f3250r = str;
        this.f3248p = i4;
        this.f3249q = i5;
        this.f3247o = z4;
        this.f3251s = dVar;
        this.f3252t = new T2.d(23);
    }

    @Override // Z.h
    public final void close() {
        try {
            InputStream inputStream = this.f3254w;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e5) {
                    String str = G.f2730a;
                    throw new s(e5, 2000, 3);
                }
            }
            this.f3254w = null;
            j();
            if (this.x) {
                this.x = false;
                b();
            }
            this.f3253v = null;
            this.u = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th) {
            this.f3254w = null;
            j();
            if (this.x) {
                this.x = false;
                b();
            }
            this.f3253v = null;
            this.u = null;
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    @Override // Z.h
    public final long g(k kVar) throws s {
        boolean z4;
        long j4;
        HttpURLConnection httpURLConnection;
        this.u = kVar;
        this.f3246A = 0L;
        this.f3255z = 0L;
        e();
        try {
            TrafficStats.setThreadStatsTag((int) Thread.currentThread().getId());
            HttpURLConnection httpURLConnectionN = n(kVar);
            long j5 = kVar.f3232e;
            long j6 = kVar.f3233f;
            this.f3253v = httpURLConnectionN;
            this.y = httpURLConnectionN.getResponseCode();
            httpURLConnectionN.getResponseMessage();
            int i4 = this.y;
            long jMax = -1;
            if (i4 < 200 || i4 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionN.getHeaderFields();
                if (this.y == 416) {
                    String headerField = httpURLConnectionN.getHeaderField("Content-Range");
                    Pattern pattern = v.f3262a;
                    if (TextUtils.isEmpty(headerField)) {
                        j4 = -1;
                        z4 = true;
                    } else {
                        Matcher matcher = v.f3263b.matcher(headerField);
                        z4 = true;
                        if (matcher.matches()) {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            j4 = Long.parseLong(strGroup);
                        } else {
                            j4 = -1;
                        }
                    }
                    if (j5 == j4) {
                        this.x = z4;
                        f(kVar);
                        if (j6 != -1) {
                            return j6;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionN.getErrorStream();
                try {
                    if (errorStream != null) {
                        p096w2.g.b(errorStream);
                    } else {
                        String str = G.f2730a;
                    }
                } catch (IOException unused) {
                    String str2 = G.f2730a;
                }
                j();
                throw new u(this.y, this.y == 416 ? new i(2008) : null, headerFields);
            }
            httpURLConnectionN.getContentType();
            if (this.y != 200 || j5 == 0) {
                j5 = 0;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionN.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase) {
                httpURLConnection = httpURLConnectionN;
                this.f3255z = j6;
            } else if (j6 != -1) {
                this.f3255z = j6;
                httpURLConnection = httpURLConnectionN;
            } else {
                String headerField2 = httpURLConnectionN.getHeaderField("Content-Length");
                String headerField3 = httpURLConnectionN.getHeaderField("Content-Range");
                Pattern pattern2 = v.f3262a;
                if (!TextUtils.isEmpty(headerField2)) {
                    try {
                        jMax = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        AbstractC0126a.e("HttpUtil", "Unexpected Content-Length [" + headerField2 + "]");
                    }
                }
                if (TextUtils.isEmpty(headerField3)) {
                    httpURLConnection = httpURLConnectionN;
                } else {
                    Matcher matcher2 = v.f3262a.matcher(headerField3);
                    if (matcher2.matches()) {
                        try {
                            String strGroup2 = matcher2.group(2);
                            strGroup2.getClass();
                            long j7 = Long.parseLong(strGroup2);
                            String strGroup3 = matcher2.group(1);
                            strGroup3.getClass();
                            httpURLConnection = httpURLConnectionN;
                            long j8 = (j7 - Long.parseLong(strGroup3)) + 1;
                            if (jMax < 0) {
                                jMax = j8;
                            } else if (jMax != j8) {
                                try {
                                    AbstractC0126a.s("HttpUtil", "Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                    jMax = Math.max(jMax, j8);
                                } catch (NumberFormatException unused3) {
                                    AbstractC0126a.e("HttpUtil", "Unexpected Content-Range [" + headerField3 + "]");
                                }
                            }
                        } catch (NumberFormatException unused4) {
                            httpURLConnection = httpURLConnectionN;
                        }
                    } else {
                        httpURLConnection = httpURLConnectionN;
                    }
                }
                this.f3255z = jMax != jMax ? jMax - j5 : -1L;
            }
            try {
                this.f3254w = httpURLConnection.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.f3254w = new GZIPInputStream(this.f3254w);
                }
                this.x = true;
                f(kVar);
                try {
                    s(j5);
                    return this.f3255z;
                } catch (IOException e5) {
                    j();
                    if (e5 instanceof s) {
                        throw ((s) e5);
                    }
                    throw new s(e5, 2000, 1);
                }
            } catch (IOException e6) {
                j();
                throw new s(e6, 2000, 1);
            }
        } catch (IOException e7) {
            j();
            throw s.a(e7, 1);
        }
    }

    public final void j() {
        HttpURLConnection httpURLConnection = this.f3253v;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e5) {
                AbstractC0126a.f("DefaultHttpDataSource", "Unexpected error while disconnecting", e5);
            }
        }
    }

    @Override // Z.h
    public final Map l() {
        HttpURLConnection httpURLConnection = this.f3253v;
        return httpURLConnection == null ? f0.f8960q : new n(httpURLConnection.getHeaderFields());
    }

    public final URL m(URL url, String str) throws s {
        if (str == null) {
            throw new s("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new s(A2.j.k("Unsupported protocol redirect: ", protocol), 2001);
            }
            if (this.f3247o || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new s("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
        } catch (MalformedURLException e5) {
            throw new s(e5, 2001, 1);
        }
    }

    public final HttpURLConnection n(k kVar) throws IOException {
        URL url = new URL(kVar.f3229a.toString());
        int i4 = kVar.f3230b;
        byte[] bArr = kVar.f3231c;
        long j4 = kVar.f3232e;
        long j5 = kVar.f3233f;
        int i5 = 1;
        int i6 = 0;
        boolean z4 = (kVar.f3234h & 1) == 1;
        if (!this.f3247o) {
            return o(url, i4, bArr, j4, j5, z4, true, kVar.d);
        }
        while (true) {
            int i7 = i6 + 1;
            if (i6 > 20) {
                throw new s(new NoRouteToHostException(A2.j.i(i7, "Too many redirects: ")), 2001, 1);
            }
            HttpURLConnection httpURLConnectionO = o(url, i4, bArr, j4, j5, z4, false, kVar.d);
            int responseCode = httpURLConnectionO.getResponseCode();
            String headerField = httpURLConnectionO.getHeaderField("Location");
            if ((i4 == i5 || i4 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionO.disconnect();
                url = m(url, headerField);
            } else {
                if (i4 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionO;
                }
                httpURLConnectionO.disconnect();
                url = m(url, headerField);
                bArr = null;
                i4 = 1;
            }
            i6 = i7;
            i5 = 1;
        }
    }

    public final HttpURLConnection o(URL url, int i4, byte[] bArr, long j4, long j5, boolean z4, boolean z5, Map map) throws IOException {
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f3248p);
        httpURLConnection.setReadTimeout(this.f3249q);
        HashMap map2 = new HashMap();
        T2.d dVar = this.f3251s;
        if (dVar != null) {
            map2.putAll(dVar.l());
        }
        map2.putAll(this.f3252t.l());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = v.f3262a;
        if (j4 == 0 && j5 == -1) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder("bytes=");
            sb.append(j4);
            sb.append("-");
            if (j5 != -1) {
                sb.append((j4 + j5) - 1);
            }
            string = sb.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        String str2 = this.f3250r;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z4 ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z5);
        httpURLConnection.setDoOutput(bArr != null);
        int i5 = k.f3228i;
        if (i4 == 1) {
            str = "GET";
        } else if (i4 == 2) {
            str = "POST";
        } else {
            if (i4 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) throws s {
        int i6;
        if (i5 == 0) {
            return 0;
        }
        try {
            long j4 = this.f3255z;
            if (j4 != -1) {
                long j5 = j4 - this.f3246A;
                if (j5 != 0) {
                    i5 = (int) Math.min(i5, j5);
                    InputStream inputStream = this.f3254w;
                    String str = G.f2730a;
                    i6 = inputStream.read(bArr, i4, i5);
                    if (i6 != -1) {
                        this.f3246A += (long) i6;
                        a(i6);
                        return i6;
                    }
                }
            } else {
                InputStream inputStream2 = this.f3254w;
                String str2 = G.f2730a;
                i6 = inputStream2.read(bArr, i4, i5);
                if (i6 != -1) {
                    this.f3246A += (long) i6;
                    a(i6);
                    return i6;
                }
            }
            return -1;
        } catch (IOException e5) {
            String str3 = G.f2730a;
            throw s.a(e5, 2);
        }
    }

    public final void s(long j4) throws IOException {
        if (j4 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j4 > 0) {
            int iMin = (int) Math.min(j4, 4096);
            InputStream inputStream = this.f3254w;
            String str = G.f2730a;
            int i4 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new s(new InterruptedIOException(), 2000, 1);
            }
            if (i4 == -1) {
                throw new s();
            }
            j4 -= (long) i4;
            a(i4);
        }
    }

    @Override // Z.h
    public final Uri x() {
        HttpURLConnection httpURLConnection = this.f3253v;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        k kVar = this.u;
        if (kVar != null) {
            return kVar.f3229a;
        }
        return null;
    }
}
