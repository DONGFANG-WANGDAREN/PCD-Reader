package Q;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import java.nio.ByteBuffer;
import p042k.AbstractC0253m;

/* JADX INFO: loaded from: classes.dex */
public final class b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0253m f1380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008b2.g f1381b;

    public b(AbstractC0253m abstractC0253m, InputConnection inputConnection, EditorInfo editorInfo) {
        p008b2.g gVar = new p008b2.g(11);
        super(inputConnection, false);
        this.f1380a = abstractC0253m;
        this.f1381b = gVar;
        if (O.j.f1315j != null) {
            O.j jVarA = O.j.a();
            if (jVarA.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            O.f fVar = jVarA.f1319e;
            fVar.getClass();
            Bundle bundle = editorInfo.extras;
            P.b bVar = (P.b) ((B2.b) fVar.f1313c).f162l;
            int iA = bVar.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bVar.d).getInt(iA + bVar.f322a) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i4, int i5) {
        Editable editableText = this.f1380a.getEditableText();
        this.f1381b.getClass();
        return p008b2.g.u(this, editableText, i4, i5, false) || super.deleteSurroundingText(i4, i5);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i4, int i5) {
        Editable editableText = this.f1380a.getEditableText();
        this.f1381b.getClass();
        return p008b2.g.u(this, editableText, i4, i5, true) || super.deleteSurroundingTextInCodePoints(i4, i5);
    }
}
