package e4;

import K3.i;
import M2.f;
import h3.m;
import h3.n;
import h3.o;
import h3.p;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
import p018d3.b;
import p100x3.g;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b, n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f5226k;

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        i.e(aVar, "flutterPluginBinding");
        p pVar = new p(aVar.f5011b, "charset_converter");
        this.f5226k = pVar;
        pVar.b(this);
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        p pVar = this.f5226k;
        if (pVar != null) {
            pVar.b(null);
        } else {
            i.g("channel");
            throw null;
        }
    }

    @Override // h3.n
    public final void onMethodCall(m mVar, o oVar) {
        i.e(mVar, "call");
        String str = mVar.f5976a;
        if (i.a(str, "encode")) {
            ByteBuffer byteBufferEncode = Charset.forName((String) mVar.a("charset")).encode((String) mVar.a("data"));
            byte[] bArr = new byte[byteBufferEncode.remaining()];
            byteBufferEncode.get(bArr);
            ((f) oVar).c(bArr);
            return;
        }
        if (i.a(str, "decode")) {
            ((f) oVar).c(Charset.forName((String) mVar.a("charset")).decode(ByteBuffer.wrap((byte[]) mVar.a("data"))).toString());
            return;
        }
        if (!i.a(str, "availableCharsets")) {
            if (!i.a(str, "check")) {
                ((f) oVar).a();
                return;
            }
            try {
                ((f) oVar).c(Boolean.valueOf(Charset.forName((String) mVar.a("charset")) != null));
                return;
            } catch (Exception unused) {
                ((f) oVar).c(Boolean.FALSE);
                return;
            }
        }
        Set<String> setKeySet = Charset.availableCharsets().keySet();
        i.d(setKeySet, "<get-keys>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        ((f) oVar).c(g.B(arrayList));
    }
}
