package p094w0;

import A2.j;
import android.os.SystemClock;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f9043a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f9044b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f9045c;
    public static long d;

    public static long a() {
        byte[] bArr;
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            Object obj = f9044b;
            synchronized (obj) {
            }
            datagramSocket.setSoTimeout(1000);
            synchronized (obj) {
            }
            InetAddress[] allByName = InetAddress.getAllByName("time.android.com");
            int length = allByName.length;
            byte b5 = 0;
            SocketTimeoutException socketTimeoutException = null;
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                byte[] bArr2 = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr2, 48, allByName[i4], 123);
                bArr2[b5] = 27;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jCurrentTimeMillis == 0) {
                    Arrays.fill(bArr2, 40, 48, b5);
                    bArr = bArr2;
                } else {
                    long j4 = jCurrentTimeMillis / 1000;
                    long j5 = jCurrentTimeMillis - (j4 * 1000);
                    long j6 = j4 + 2208988800L;
                    bArr = bArr2;
                    bArr[40] = (byte) (j6 >> 24);
                    bArr[41] = (byte) (j6 >> 16);
                    bArr[42] = (byte) (j6 >> 8);
                    bArr[43] = (byte) j6;
                    long j7 = (j5 * 4294967296L) / 1000;
                    bArr[44] = (byte) (j7 >> 24);
                    bArr[45] = (byte) (j7 >> 16);
                    bArr[46] = (byte) (j7 >> 8);
                    bArr[47] = (byte) (Math.random() * 255.0d);
                }
                datagramSocket.send(datagramPacket);
                byte[] bArr3 = bArr;
                try {
                    datagramSocket.receive(new DatagramPacket(bArr3, 48));
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j8 = (jElapsedRealtime2 - jElapsedRealtime) + jCurrentTimeMillis;
                    byte b6 = bArr3[b5];
                    int i6 = bArr3[1] & 255;
                    long jD = d(bArr3, 24);
                    long jD2 = d(bArr3, 32);
                    long jD3 = d(bArr3, 40);
                    b((byte) ((b6 >> 6) & 3), (byte) (b6 & 7), i6, jD3);
                    long j9 = (j8 + (((jD3 - j8) + (jD2 - jD)) / 2)) - jElapsedRealtime2;
                    datagramSocket.close();
                    return j9;
                } catch (SocketTimeoutException e5) {
                    if (socketTimeoutException == 0) {
                        socketTimeoutException = e5;
                    } else {
                        SocketTimeoutException socketTimeoutException2 = socketTimeoutException;
                        socketTimeoutException2.addSuppressed(e5);
                        socketTimeoutException = socketTimeoutException2;
                    }
                    int i7 = i5 + 1;
                    if (i5 >= 10) {
                        socketTimeoutException.getClass();
                        throw socketTimeoutException;
                    }
                    i4++;
                    i5 = i7;
                    b5 = b5;
                }
            }
            socketTimeoutException.getClass();
            throw socketTimeoutException;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static void b(byte b5, byte b6, int i4, long j4) throws IOException {
        if (b5 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b6 != 4 && b6 != 5) {
            throw new IOException(j.i(b6, "SNTP: Untrusted mode: "));
        }
        if (i4 == 0 || i4 > 15) {
            throw new IOException(j.i(i4, "SNTP: Untrusted stratum: "));
        }
        if (j4 == 0) {
            throw new IOException("SNTP: Zero transmitTime");
        }
    }

    public static long c(byte[] bArr, int i4) {
        int i5 = bArr[i4];
        int i6 = bArr[i4 + 1];
        int i7 = bArr[i4 + 2];
        int i8 = bArr[i4 + 3];
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        if ((i6 & 128) == 128) {
            i6 = (i6 & 127) + 128;
        }
        if ((i7 & 128) == 128) {
            i7 = (i7 & 127) + 128;
        }
        if ((i8 & 128) == 128) {
            i8 = (i8 & 127) + 128;
        }
        return (((long) i5) << 24) + (((long) i6) << 16) + (((long) i7) << 8) + ((long) i8);
    }

    public static long d(byte[] bArr, int i4) {
        long jC = c(bArr, i4);
        long jC2 = c(bArr, i4 + 4);
        if (jC == 0 && jC2 == 0) {
            return 0L;
        }
        return ((jC2 * 1000) / 4294967296L) + ((jC - 2208988800L) * 1000);
    }
}
