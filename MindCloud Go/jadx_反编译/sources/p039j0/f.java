package p039j0;

import U.H;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import p000a.a;
import p053n0.A;
import p053n0.z;
import p091v2.I;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6870c;

    public static byte[] b(byte b5, DataInputStream dataInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = {b5, dataInputStream.readByte()};
        byteArrayOutputStream.write(bArr);
        while (true) {
            if (bArr[0] == 13 && bArr[1] == 10) {
                return byteArrayOutputStream.toByteArray();
            }
            bArr[0] = bArr[1];
            byte b6 = dataInputStream.readByte();
            bArr[1] = b6;
            byteArrayOutputStream.write(b6);
        }
    }

    public I a(byte[] bArr) {
        long j4;
        ArrayList arrayList = (ArrayList) this.f6870c;
        a.i(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
        String str = new String(bArr, 0, bArr.length - 2, z.f7500q);
        arrayList.add(str);
        int i4 = this.f6868a;
        if (i4 == 1) {
            if (!A.f7336a.matcher(str).matches() && !A.f7337b.matcher(str).matches()) {
                return null;
            }
            this.f6868a = 2;
            return null;
        }
        if (i4 != 2) {
            throw new IllegalStateException();
        }
        try {
            Matcher matcher = A.f7338c.matcher(str);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                j4 = Long.parseLong(strGroup);
            } else {
                j4 = -1;
            }
            if (j4 != -1) {
                this.f6869b = j4;
            }
            if (!str.isEmpty()) {
                return null;
            }
            if (this.f6869b > 0) {
                this.f6868a = 3;
                return null;
            }
            I iJ = I.j(arrayList);
            arrayList.clear();
            this.f6868a = 1;
            this.f6869b = 0L;
            return iJ;
        } catch (NumberFormatException e5) {
            throw H.b(str, e5);
        }
    }
}
