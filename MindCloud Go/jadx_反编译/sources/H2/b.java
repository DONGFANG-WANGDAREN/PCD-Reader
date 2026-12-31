package H2;

import F2.c;
import F2.d;
import K3.i;
import android.media.MediaFormat;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f548c;

    public b(int i4) {
        this.f547b = i4;
        switch (i4) {
            case 1:
                this.f548c = new int[]{6600, 8850, 12650, 14250, 15850, 18250, 19850, 23050, 23850};
                break;
            case 2:
                this.f548c = new int[]{8000, 11025, 22050, 44100, 48000};
                break;
            case 3:
                this.f548c = new int[]{8000, 12000, 16000, 24000, 48000};
                break;
            default:
                this.f548c = new int[]{4750, 5150, 5900, 6700, 7400, 7950, 10200, 12200};
                break;
        }
    }

    @Override // d4.a
    public final c i(MediaFormat mediaFormat, String str) throws IllegalAccessException {
        switch (this.f547b) {
            case 0:
                i.e(mediaFormat, "mediaFormat");
                if (str == null) {
                    throw new IllegalArgumentException("Path not provided. Stream is not supported.");
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    return new d(2, str, false);
                }
                throw new IllegalAccessException("AmrNb requires min API version: 26");
            case 1:
                i.e(mediaFormat, "mediaFormat");
                if (str == null) {
                    throw new IllegalArgumentException("Path not provided. Stream is not supported.");
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    return new d(2, str, false);
                }
                throw new IllegalAccessException("AmrWb requires min API version: 26");
            case 2:
                i.e(mediaFormat, "mediaFormat");
                if (str != null) {
                    return new F2.b(str);
                }
                throw new IllegalArgumentException("Path not provided. Stream is not supported.");
            default:
                i.e(mediaFormat, "mediaFormat");
                if (str == null) {
                    throw new IllegalArgumentException("Path not provided. Stream is not supported.");
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    return new d(4, str, false);
                }
                throw new IllegalAccessException("Opus requires min API version: 29");
        }
    }

    @Override // d4.a
    public final MediaFormat x(I2.c cVar) {
        switch (this.f547b) {
            case 0:
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", "audio/3gpp");
                mediaFormat.setInteger("sample-rate", 8000);
                mediaFormat.setInteger("channel-count", 1);
                mediaFormat.setInteger("bitrate", V.i.w(this.f548c, cVar.f611b));
                return mediaFormat;
            case 1:
                MediaFormat mediaFormat2 = new MediaFormat();
                mediaFormat2.setString("mime", "audio/amr-wb");
                mediaFormat2.setInteger("sample-rate", 16000);
                mediaFormat2.setInteger("channel-count", 1);
                mediaFormat2.setInteger("bitrate", V.i.w(this.f548c, cVar.f611b));
                return mediaFormat2;
            case 2:
                MediaFormat mediaFormat3 = new MediaFormat();
                mediaFormat3.setString("mime", "audio/flac");
                mediaFormat3.setInteger("sample-rate", V.i.w(this.f548c, cVar.f612c));
                mediaFormat3.setInteger("channel-count", cVar.d);
                mediaFormat3.setInteger("bitrate", 0);
                mediaFormat3.setInteger("flac-compression-level", 8);
                return mediaFormat3;
            default:
                MediaFormat mediaFormat4 = new MediaFormat();
                mediaFormat4.setString("mime", "audio/opus");
                mediaFormat4.setInteger("sample-rate", V.i.w(this.f548c, cVar.f612c));
                mediaFormat4.setInteger("channel-count", cVar.d);
                mediaFormat4.setInteger("bitrate", cVar.f611b);
                return mediaFormat4;
        }
    }

    @Override // d4.a
    public final String y() {
        switch (this.f547b) {
            case 0:
                return "audio/3gpp";
            case 1:
                return "audio/amr-wb";
            case 2:
                return "audio/flac";
            default:
                return "audio/opus";
        }
    }
}
