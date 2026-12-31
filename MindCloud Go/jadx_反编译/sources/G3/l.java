package G3;

import T3.o;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends V.i {
    public static String Q(File file) {
        K3.i.e(file, "<this>");
        String name = file.getName();
        K3.i.d(name, "getName(...)");
        return o.k0(name, "");
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.util.List] */
    public static File R(File file) {
        b bVarJ = V.i.J(file);
        File file2 = bVarJ.f478a;
        ArrayList arrayListS = S(bVarJ.f479b);
        String str = File.separator;
        K3.i.d(str, "separator");
        String strW = p100x3.g.w(arrayListS, str, null, null, null, 62);
        K3.i.e(strW, "relative");
        File file3 = new File(strW);
        String path = file3.getPath();
        K3.i.d(path, "getPath(...)");
        if (V.i.o(path) > 0) {
            return file3;
        }
        String string = file2.toString();
        K3.i.d(string, "toString(...)");
        if (string.length() != 0) {
            char c5 = File.separatorChar;
            if (!o.T(string, c5)) {
                return new File(string + c5 + file3);
            }
        }
        return new File(string + file3);
    }

    public static final ArrayList S(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            String name = file.getName();
            if (!K3.i.a(name, ".")) {
                if (!K3.i.a(name, "..")) {
                    arrayList.add(file);
                } else if (arrayList.isEmpty() || K3.i.a(((File) p100x3.g.x(arrayList)).getName(), "..")) {
                    arrayList.add(file);
                }
            }
        }
        return arrayList;
    }

    public static final void T(FileOutputStream fileOutputStream, String str, Charset charset) throws IOException {
        K3.i.e(charset, "charset");
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            K3.i.d(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        K3.i.b(charsetEncoderOnUnmappableCharacter);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192 * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        K3.i.d(byteBufferAllocate, "allocate(...)");
        int i4 = 0;
        int i5 = 0;
        while (i4 < str.length()) {
            int iMin = Math.min(8192 - i5, str.length() - i4);
            int i6 = i4 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            K3.i.d(cArrArray, "array(...)");
            str.getChars(i4, i6, cArrArray, i5);
            charBufferAllocate.limit(iMin + i5);
            i5 = 1;
            if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, i6 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i5 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i4 = i6;
        }
    }
}
