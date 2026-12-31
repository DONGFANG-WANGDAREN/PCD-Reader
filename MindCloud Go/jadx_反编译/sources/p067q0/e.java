package p067q0;

import T0.w;
import T0.y;
import android.util.Base64;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public UUID f8000f;
    public byte[] g;

    @Override // p067q0.d
    public final Object b() {
        UUID uuid = this.f8000f;
        byte[] bArrA = w.a(uuid, null, this.g);
        byte[] bArr = this.g;
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < bArr.length; i4 += 2) {
            sb.append((char) bArr[i4]);
        }
        String string = sb.toString();
        byte[] bArrDecode = Base64.decode(string.substring(string.indexOf("<KID>") + 5, string.indexOf("</KID>")), 0);
        byte b5 = bArrDecode[0];
        bArrDecode[0] = bArrDecode[3];
        bArrDecode[3] = b5;
        byte b6 = bArrDecode[1];
        bArrDecode[1] = bArrDecode[2];
        bArrDecode[2] = b6;
        byte b7 = bArrDecode[4];
        bArrDecode[4] = bArrDecode[5];
        bArrDecode[5] = b7;
        byte b8 = bArrDecode[6];
        bArrDecode[6] = bArrDecode[7];
        bArrDecode[7] = b8;
        return new a(uuid, bArrA, new y[]{new y(true, null, 8, bArrDecode, 0, 0, null)});
    }

    @Override // p067q0.d
    public final boolean d(String str) {
        return "ProtectionHeader".equals(str);
    }

    @Override // p067q0.d
    public final void f(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f7999e = false;
        }
    }

    @Override // p067q0.d
    public final void j(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f7999e = true;
            String attributeValue = xmlPullParser.getAttributeValue(null, "SystemID");
            if (attributeValue.charAt(0) == '{' && attributeValue.charAt(attributeValue.length() - 1) == '}') {
                attributeValue = attributeValue.substring(1, attributeValue.length() - 1);
            }
            this.f8000f = UUID.fromString(attributeValue);
        }
    }

    @Override // p067q0.d
    public final void k(XmlPullParser xmlPullParser) {
        if (this.f7999e) {
            this.g = Base64.decode(xmlPullParser.getText(), 0);
        }
    }
}
