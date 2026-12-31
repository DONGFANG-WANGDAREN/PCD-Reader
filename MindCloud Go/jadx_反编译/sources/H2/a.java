package H2;

import F2.d;
import F2.e;
import F2.f;
import I2.c;
import K3.i;
import android.media.MediaFormat;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f546b;

    public /* synthetic */ a(int i4) {
        this.f546b = i4;
    }

    @Override // d4.a
    public boolean T(c cVar) {
        switch (this.f546b) {
            case 0:
                return cVar.f624r == I2.a.AacLc;
            case 1:
                return true;
            default:
                return super.T(cVar);
        }
    }

    @Override // d4.a
    public final F2.c i(MediaFormat mediaFormat, String str) {
        switch (this.f546b) {
            case 0:
                i.e(mediaFormat, "mediaFormat");
                if (str != null) {
                    return new d(0, str, true);
                }
                int integer = mediaFormat.getInteger("aac-profile");
                if (integer == 2) {
                    return new F2.a(mediaFormat.getInteger("sample-rate"), mediaFormat.getInteger("channel-count"), integer);
                }
                throw new IllegalArgumentException("Stream is not supported.");
            case 1:
                i.e(mediaFormat, "mediaFormat");
                return new e(str);
            default:
                i.e(mediaFormat, "mediaFormat");
                if (str != null) {
                    return new f(str, mediaFormat.getInteger("x-frame-size-in-bytes"));
                }
                throw new IllegalArgumentException("Path not provided. Stream is not supported.");
        }
    }

    @Override // d4.a
    public final MediaFormat x(c cVar) {
        switch (this.f546b) {
            case 0:
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", "audio/mp4a-latm");
                mediaFormat.setInteger("sample-rate", cVar.f612c);
                mediaFormat.setInteger("channel-count", cVar.d);
                mediaFormat.setInteger("bitrate", cVar.f611b);
                I2.a aVar = cVar.f624r;
                if (aVar == I2.a.AacLc) {
                    mediaFormat.setInteger("aac-profile", 2);
                } else if (aVar == I2.a.AacEld) {
                    mediaFormat.setInteger("aac-profile", 39);
                } else if (aVar == I2.a.AacHe) {
                    mediaFormat.setInteger("aac-profile", 5);
                }
                return mediaFormat;
            case 1:
                int i4 = (cVar.d * 16) / 8;
                MediaFormat mediaFormat2 = new MediaFormat();
                mediaFormat2.setString("mime", "audio/raw");
                mediaFormat2.setInteger("sample-rate", cVar.f612c);
                mediaFormat2.setInteger("channel-count", cVar.d);
                mediaFormat2.setInteger("x-frame-size-in-bytes", i4);
                return mediaFormat2;
            default:
                int i5 = (cVar.d * 16) / 8;
                MediaFormat mediaFormat3 = new MediaFormat();
                mediaFormat3.setString("mime", "audio/raw");
                mediaFormat3.setInteger("sample-rate", cVar.f612c);
                mediaFormat3.setInteger("channel-count", cVar.d);
                mediaFormat3.setInteger("x-frame-size-in-bytes", i5);
                return mediaFormat3;
        }
    }

    @Override // d4.a
    public final String y() {
        switch (this.f546b) {
            case 0:
                return "audio/mp4a-latm";
            case 1:
                return "audio/raw";
            default:
                return "audio/raw";
        }
    }
}
