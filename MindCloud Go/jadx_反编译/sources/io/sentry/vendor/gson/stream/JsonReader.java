package io.sentry.vendor.gson.stream;

import M.j;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class JsonReader implements Closeable {
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_EOF = 17;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_LONG = 15;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_NUMBER = 16;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_UNQUOTED_NAME = 14;
    private final Reader in;
    private int[] pathIndices;
    private String[] pathNames;
    private long peekedLong;
    private int peekedNumberLength;
    private String peekedString;
    private int[] stack;
    private boolean lenient = false;
    private final char[] buffer = new char[1024];
    private int pos = 0;
    private int limit = 0;
    private int lineNumber = 0;
    private int lineStart = 0;
    int peeked = 0;
    private int stackSize = 1;

    public JsonReader(Reader reader) {
        int[] iArr = new int[32];
        this.stack = iArr;
        iArr[0] = 6;
        this.pathNames = new String[32];
        this.pathIndices = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.in = reader;
    }

    private void checkLenient() throws IOException {
        if (!this.lenient) {
            throw syntaxError("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void consumeNonExecutePrefix() throws IOException {
        nextNonWhitespace(true);
        int i4 = this.pos;
        int i5 = i4 - 1;
        this.pos = i5;
        if (i4 + 4 <= this.limit || fillBuffer(5)) {
            char[] cArr = this.buffer;
            if (cArr[i5] == ')' && cArr[i4] == ']' && cArr[i4 + 1] == '}' && cArr[i4 + 2] == '\'' && cArr[i4 + 3] == PEEKED_UNQUOTED) {
                this.pos += 5;
            }
        }
    }

    private boolean fillBuffer(int i4) throws IOException {
        int i5;
        int i6;
        char[] cArr = this.buffer;
        int i7 = this.lineStart;
        int i8 = this.pos;
        this.lineStart = i7 - i8;
        int i9 = this.limit;
        if (i9 != i8) {
            int i10 = i9 - i8;
            this.limit = i10;
            System.arraycopy(cArr, i8, cArr, 0, i10);
        } else {
            this.limit = 0;
        }
        this.pos = 0;
        do {
            Reader reader = this.in;
            int i11 = this.limit;
            int i12 = reader.read(cArr, i11, cArr.length - i11);
            if (i12 == -1) {
                return false;
            }
            i5 = this.limit + i12;
            this.limit = i5;
            if (this.lineNumber == 0 && (i6 = this.lineStart) == 0 && i5 > 0 && cArr[0] == 65279) {
                this.pos++;
                this.lineStart = i6 + 1;
                i4++;
            }
        } while (i5 < i4);
        return true;
    }

    private boolean isLiteral(char c5) throws IOException {
        if (c5 == PEEKED_DOUBLE_QUOTED || c5 == PEEKED_UNQUOTED || c5 == PEEKED_SINGLE_QUOTED_NAME || c5 == PEEKED_DOUBLE_QUOTED_NAME || c5 == ' ') {
            return false;
        }
        if (c5 != '#') {
            if (c5 == ',') {
                return false;
            }
            if (c5 != '/' && c5 != '=') {
                if (c5 == '{' || c5 == '}' || c5 == ':') {
                    return false;
                }
                if (c5 != ';') {
                    switch (c5) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        checkLenient();
        return false;
    }

    private int nextNonWhitespace(boolean z4) throws IOException {
        char[] cArr = this.buffer;
        int i4 = this.pos;
        int i5 = this.limit;
        while (true) {
            if (i4 == i5) {
                this.pos = i4;
                if (!fillBuffer(1)) {
                    if (!z4) {
                        return -1;
                    }
                    throw new EOFException("End of input" + locationString());
                }
                i4 = this.pos;
                i5 = this.limit;
            }
            int i6 = i4 + 1;
            char c5 = cArr[i4];
            if (c5 == PEEKED_UNQUOTED) {
                this.lineNumber++;
                this.lineStart = i6;
            } else if (c5 != ' ' && c5 != PEEKED_DOUBLE_QUOTED_NAME && c5 != PEEKED_DOUBLE_QUOTED) {
                if (c5 == '/') {
                    this.pos = i6;
                    if (i6 == i5) {
                        this.pos = i4;
                        boolean zFillBuffer = fillBuffer(2);
                        this.pos++;
                        if (!zFillBuffer) {
                        }
                        return c5;
                    }
                    checkLenient();
                    int i7 = this.pos;
                    char c6 = cArr[i7];
                    if (c6 == '*') {
                        this.pos = i7 + 1;
                        if (!skipTo("*/")) {
                            throw syntaxError("Unterminated comment");
                        }
                        i4 = this.pos + 2;
                        i5 = this.limit;
                    } else {
                        if (c6 != '/') {
                            return c5;
                        }
                        this.pos = i7 + 1;
                        skipToEndOfLine();
                        i4 = this.pos;
                        i5 = this.limit;
                    }
                } else {
                    if (c5 != '#') {
                        this.pos = i6;
                        return c5;
                    }
                    this.pos = i6;
                    checkLenient();
                    skipToEndOfLine();
                    i4 = this.pos;
                    i5 = this.limit;
                }
            }
            i4 = i6;
        }
    }

    private String nextQuotedValue(char c5) throws IOException {
        int i4;
        char[] cArr = this.buffer;
        StringBuilder sb = null;
        do {
            int i5 = this.pos;
            int i6 = this.limit;
            while (true) {
                int i7 = i6;
                i4 = i5;
                while (true) {
                    if (i5 < i7) {
                        int i8 = i5 + 1;
                        char c6 = cArr[i5];
                        if (c6 == c5) {
                            this.pos = i8;
                            int i9 = (i8 - i4) - 1;
                            if (sb == null) {
                                return new String(cArr, i4, i9);
                            }
                            sb.append(cArr, i4, i9);
                            return sb.toString();
                        }
                        if (c6 == '\\') {
                            this.pos = i8;
                            int i10 = i8 - i4;
                            int i11 = i10 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i10 * 2, 16));
                            }
                            sb.append(cArr, i4, i11);
                            sb.append(readEscapeCharacter());
                            i5 = this.pos;
                            i6 = this.limit;
                        } else {
                            if (c6 == PEEKED_UNQUOTED) {
                                this.lineNumber++;
                                this.lineStart = i8;
                            }
                            i5 = i8;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i5 - i4) * 2, 16));
            }
            sb.append(cArr, i4, i5 - i4);
            this.pos = i5;
        } while (fillBuffer(1));
        throw syntaxError("Unterminated string");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    private String nextUnquotedValue() throws IOException {
        String string;
        StringBuilder sb = null;
        int i4 = 0;
        while (true) {
            int i5 = 0;
            while (true) {
                int i6 = this.pos;
                if (i6 + i5 < this.limit) {
                    char c5 = this.buffer[i6 + i5];
                    if (c5 != PEEKED_DOUBLE_QUOTED && c5 != PEEKED_UNQUOTED && c5 != PEEKED_SINGLE_QUOTED_NAME && c5 != PEEKED_DOUBLE_QUOTED_NAME && c5 != ' ') {
                        if (c5 != '#') {
                            if (c5 != ',') {
                                if (c5 != '/' && c5 != '=') {
                                    if (c5 != '{' && c5 != '}' && c5 != ':') {
                                        if (c5 != ';') {
                                            switch (c5) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i5++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        checkLenient();
                    }
                    i4 = i5;
                } else if (i5 >= this.buffer.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i5, 16));
                    }
                    sb.append(this.buffer, this.pos, i5);
                    this.pos += i5;
                    if (!fillBuffer(1)) {
                    }
                } else if (!fillBuffer(i5 + 1)) {
                    i4 = i5;
                }
                if (sb == null) {
                    string = new String(this.buffer, this.pos, i4);
                } else {
                    sb.append(this.buffer, this.pos, i4);
                    string = sb.toString();
                }
                this.pos += i4;
                return string;
            }
        }
    }

    private int peekKeyword() {
        String str;
        String str2;
        int i4;
        char c5 = this.buffer[this.pos];
        if (c5 == 't' || c5 == 'T') {
            str = "true";
            str2 = "TRUE";
            i4 = 5;
        } else if (c5 == 'f' || c5 == 'F') {
            str = "false";
            str2 = "FALSE";
            i4 = 6;
        } else {
            if (c5 != 'n' && c5 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i4 = 7;
        }
        int length = str.length();
        for (int i5 = 1; i5 < length; i5++) {
            if (this.pos + i5 >= this.limit && !fillBuffer(i5 + 1)) {
                return 0;
            }
            char c6 = this.buffer[this.pos + i5];
            if (c6 != str.charAt(i5) && c6 != str2.charAt(i5)) {
                return 0;
            }
        }
        if ((this.pos + length < this.limit || fillBuffer(length + 1)) && isLiteral(this.buffer[this.pos + length])) {
            return 0;
        }
        this.pos += length;
        this.peeked = i4;
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:85:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00da  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e1  */
    private int peekNumber() {
        char c5;
        int i4;
        char[] cArr = this.buffer;
        int i5 = this.pos;
        int i6 = this.limit;
        int i7 = 0;
        int i8 = 0;
        char c6 = 0;
        boolean z4 = false;
        int i9 = 1;
        long j4 = 0;
        while (true) {
            char c7 = 2;
            if (i5 + i8 != i6) {
                c5 = cArr[i5 + i8];
                i4 = i7;
                if (c5 != '+') {
                    if (c5 != 'E' || c5 == 'e') {
                        if (c6 == 2 && c6 != 4) {
                            return i4;
                        }
                        c6 = 5;
                    } else if (c5 == '-') {
                        c7 = 6;
                        if (c6 == 0) {
                            c6 = 1;
                            z4 = true;
                        } else if (c6 != 5) {
                            return i4;
                        }
                    } else if (c5 != '.') {
                        if (c5 < '0' || c5 > '9') {
                            if (!isLiteral(c5)) {
                                break;
                            }
                            return i4;
                        }
                        if (c6 == 1 || c6 == 0) {
                            j4 = -(c5 - '0');
                        } else if (c6 == 2) {
                            if (j4 == 0) {
                                return i4;
                            }
                            long j5 = (10 * j4) - ((long) (c5 - '0'));
                            i9 &= (j4 > MIN_INCOMPLETE_INTEGER || (j4 == MIN_INCOMPLETE_INTEGER && j5 < j4)) ? 1 : i4;
                            j4 = j5;
                        } else if (c6 == 3) {
                            c6 = 4;
                        } else if (c6 == 5 || c6 == 6) {
                            c6 = 7;
                        }
                    } else {
                        if (c6 != 2) {
                            return i4;
                        }
                        c6 = 3;
                    }
                    i8++;
                    i7 = i4;
                } else {
                    c7 = 6;
                    if (c6 != 5) {
                        return i4;
                    }
                }
                c6 = c7;
                i8++;
                i7 = i4;
            } else {
                if (i8 == cArr.length) {
                    return i7;
                }
                if (!fillBuffer(i8 + 1)) {
                    i4 = i7;
                    break;
                }
                i5 = this.pos;
                i6 = this.limit;
                c5 = cArr[i5 + i8];
                i4 = i7;
                if (c5 != '+') {
                    if (c5 != 'E') {
                        if (c6 == 2) {
                        }
                        c6 = 5;
                    } else {
                        if (c6 == 2) {
                        }
                        c6 = 5;
                    }
                    i8++;
                    i7 = i4;
                } else {
                    c7 = 6;
                    if (c6 != 5) {
                        return i4;
                    }
                }
                c6 = c7;
                i8++;
                i7 = i4;
            }
        }
        if (c6 == 2 && i9 != 0 && ((j4 != Long.MIN_VALUE || z4) && (j4 != 0 || !z4))) {
            if (!z4) {
                j4 = -j4;
            }
            this.peekedLong = j4;
            this.pos += i8;
            this.peeked = 15;
            return 15;
        }
        if (c6 != 2 && c6 != 4 && c6 != 7) {
            return i4;
        }
        this.peekedNumberLength = i8;
        this.peeked = 16;
        return 16;
    }

    private void push(int i4) {
        int i5 = this.stackSize;
        int[] iArr = this.stack;
        if (i5 == iArr.length) {
            int i6 = i5 * 2;
            this.stack = Arrays.copyOf(iArr, i6);
            this.pathIndices = Arrays.copyOf(this.pathIndices, i6);
            this.pathNames = (String[]) Arrays.copyOf(this.pathNames, i6);
        }
        int[] iArr2 = this.stack;
        int i7 = this.stackSize;
        this.stackSize = i7 + 1;
        iArr2[i7] = i4;
    }

    private char readEscapeCharacter() throws IOException {
        int i4;
        if (this.pos == this.limit && !fillBuffer(1)) {
            throw syntaxError("Unterminated escape sequence");
        }
        char[] cArr = this.buffer;
        int i5 = this.pos;
        int i6 = i5 + 1;
        this.pos = i6;
        char c5 = cArr[i5];
        if (c5 == PEEKED_UNQUOTED) {
            this.lineNumber++;
            this.lineStart = i6;
            return c5;
        }
        if (c5 == '\"' || c5 == '\'' || c5 == '/' || c5 == '\\') {
            return c5;
        }
        if (c5 == 'b') {
            return '\b';
        }
        if (c5 == 'f') {
            return '\f';
        }
        if (c5 == 'n') {
            return '\n';
        }
        if (c5 == 'r') {
            return '\r';
        }
        if (c5 == 't') {
            return '\t';
        }
        if (c5 != 'u') {
            throw syntaxError("Invalid escape sequence");
        }
        if (i5 + 5 > this.limit && !fillBuffer(4)) {
            throw syntaxError("Unterminated escape sequence");
        }
        int i7 = this.pos;
        int i8 = i7 + 4;
        char c6 = 0;
        while (i7 < i8) {
            char c7 = this.buffer[i7];
            char c8 = (char) (c6 << 4);
            if (c7 >= '0' && c7 <= '9') {
                i4 = c7 - '0';
            } else if (c7 >= 'a' && c7 <= 'f') {
                i4 = c7 - 'W';
            } else {
                if (c7 < 'A' || c7 > 'F') {
                    throw new NumberFormatException("\\u".concat(new String(this.buffer, this.pos, 4)));
                }
                i4 = c7 - '7';
            }
            c6 = (char) (i4 + c8);
            i7++;
        }
        this.pos += 4;
        return c6;
    }

    private void skipQuotedValue(char c5) throws IOException {
        char[] cArr = this.buffer;
        do {
            int i4 = this.pos;
            int i5 = this.limit;
            while (i4 < i5) {
                int i6 = i4 + 1;
                char c6 = cArr[i4];
                if (c6 == c5) {
                    this.pos = i6;
                    return;
                }
                if (c6 == '\\') {
                    this.pos = i6;
                    readEscapeCharacter();
                    i4 = this.pos;
                    i5 = this.limit;
                } else {
                    if (c6 == PEEKED_UNQUOTED) {
                        this.lineNumber++;
                        this.lineStart = i6;
                    }
                    i4 = i6;
                }
            }
            this.pos = i4;
        } while (fillBuffer(1));
        throw syntaxError("Unterminated string");
    }

    private boolean skipTo(String str) {
        int length = str.length();
        while (true) {
            if (this.pos + length > this.limit && !fillBuffer(length)) {
                return false;
            }
            char[] cArr = this.buffer;
            int i4 = this.pos;
            if (cArr[i4] != PEEKED_UNQUOTED) {
                for (int i5 = 0; i5 < length; i5++) {
                    if (this.buffer[this.pos + i5] == str.charAt(i5)) {
                    }
                }
                return true;
            }
            this.lineNumber++;
            this.lineStart = i4 + 1;
            this.pos++;
        }
    }

    private void skipToEndOfLine() {
        char c5;
        do {
            if (this.pos >= this.limit && !fillBuffer(1)) {
                return;
            }
            char[] cArr = this.buffer;
            int i4 = this.pos;
            int i5 = i4 + 1;
            this.pos = i5;
            c5 = cArr[i4];
            if (c5 == PEEKED_UNQUOTED) {
                this.lineNumber++;
                this.lineStart = i5;
                return;
            }
        } while (c5 != PEEKED_DOUBLE_QUOTED_NAME);
    }

    private void skipUnquotedValue() throws IOException {
        do {
            int i4 = 0;
            while (true) {
                int i5 = this.pos;
                if (i5 + i4 < this.limit) {
                    char c5 = this.buffer[i5 + i4];
                    if (c5 != PEEKED_DOUBLE_QUOTED && c5 != PEEKED_UNQUOTED && c5 != PEEKED_SINGLE_QUOTED_NAME && c5 != PEEKED_DOUBLE_QUOTED_NAME && c5 != ' ') {
                        if (c5 != '#') {
                            if (c5 != ',') {
                                if (c5 != '/' && c5 != '=') {
                                    if (c5 != '{' && c5 != '}' && c5 != ':') {
                                        if (c5 != ';') {
                                            switch (c5) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i4++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        checkLenient();
                    }
                    this.pos += i4;
                    return;
                }
                this.pos = i5 + i4;
            }
        } while (fillBuffer(1));
    }

    private IOException syntaxError(String str) throws MalformedJsonException {
        throw new MalformedJsonException(str + locationString());
    }

    public void beginArray() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 3) {
            push(1);
            this.pathIndices[this.stackSize - 1] = 0;
            this.peeked = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + peek() + locationString());
        }
    }

    public void beginObject() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 1) {
            push(3);
            this.peeked = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + peek() + locationString());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.peeked = 0;
        this.stack[0] = 8;
        this.stackSize = 1;
        this.in.close();
    }

    public int doPeek() throws IOException {
        int iNextNonWhitespace;
        int[] iArr = this.stack;
        int i4 = this.stackSize;
        int i5 = iArr[i4 - 1];
        if (i5 == 1) {
            iArr[i4 - 1] = 2;
        } else if (i5 == 2) {
            int iNextNonWhitespace2 = nextNonWhitespace(true);
            if (iNextNonWhitespace2 != 44) {
                if (iNextNonWhitespace2 != 59) {
                    if (iNextNonWhitespace2 != 93) {
                        throw syntaxError("Unterminated array");
                    }
                    this.peeked = 4;
                    return 4;
                }
                checkLenient();
            }
        } else {
            if (i5 == 3 || i5 == 5) {
                iArr[i4 - 1] = 4;
                if (i5 == 5 && (iNextNonWhitespace = nextNonWhitespace(true)) != 44) {
                    if (iNextNonWhitespace != 59) {
                        if (iNextNonWhitespace != 125) {
                            throw syntaxError("Unterminated object");
                        }
                        this.peeked = 2;
                        return 2;
                    }
                    checkLenient();
                }
                int iNextNonWhitespace3 = nextNonWhitespace(true);
                if (iNextNonWhitespace3 == 34) {
                    this.peeked = PEEKED_DOUBLE_QUOTED_NAME;
                    return PEEKED_DOUBLE_QUOTED_NAME;
                }
                if (iNextNonWhitespace3 == 39) {
                    checkLenient();
                    this.peeked = PEEKED_SINGLE_QUOTED_NAME;
                    return PEEKED_SINGLE_QUOTED_NAME;
                }
                if (iNextNonWhitespace3 == 125) {
                    if (i5 == 5) {
                        throw syntaxError("Expected name");
                    }
                    this.peeked = 2;
                    return 2;
                }
                checkLenient();
                this.pos--;
                if (!isLiteral((char) iNextNonWhitespace3)) {
                    throw syntaxError("Expected name");
                }
                this.peeked = PEEKED_UNQUOTED_NAME;
                return PEEKED_UNQUOTED_NAME;
            }
            if (i5 == 4) {
                iArr[i4 - 1] = 5;
                int iNextNonWhitespace4 = nextNonWhitespace(true);
                if (iNextNonWhitespace4 != 58) {
                    if (iNextNonWhitespace4 != 61) {
                        throw syntaxError("Expected ':'");
                    }
                    checkLenient();
                    if (this.pos < this.limit || fillBuffer(1)) {
                        char[] cArr = this.buffer;
                        int i6 = this.pos;
                        if (cArr[i6] == '>') {
                            this.pos = i6 + 1;
                        }
                    }
                }
            } else if (i5 == 6) {
                if (this.lenient) {
                    consumeNonExecutePrefix();
                }
                this.stack[this.stackSize - 1] = 7;
            } else if (i5 == 7) {
                if (nextNonWhitespace(false) == -1) {
                    this.peeked = PEEKED_EOF;
                    return PEEKED_EOF;
                }
                checkLenient();
                this.pos--;
            } else if (i5 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iNextNonWhitespace5 = nextNonWhitespace(true);
        if (iNextNonWhitespace5 == 34) {
            this.peeked = PEEKED_DOUBLE_QUOTED;
            return PEEKED_DOUBLE_QUOTED;
        }
        if (iNextNonWhitespace5 == 39) {
            checkLenient();
            this.peeked = 8;
            return 8;
        }
        if (iNextNonWhitespace5 != 44 && iNextNonWhitespace5 != 59) {
            if (iNextNonWhitespace5 == 91) {
                this.peeked = 3;
                return 3;
            }
            if (iNextNonWhitespace5 != 93) {
                if (iNextNonWhitespace5 == 123) {
                    this.peeked = 1;
                    return 1;
                }
                this.pos--;
                int iPeekKeyword = peekKeyword();
                if (iPeekKeyword != 0) {
                    return iPeekKeyword;
                }
                int iPeekNumber = peekNumber();
                if (iPeekNumber != 0) {
                    return iPeekNumber;
                }
                if (!isLiteral(this.buffer[this.pos])) {
                    throw syntaxError("Expected value");
                }
                checkLenient();
                this.peeked = PEEKED_UNQUOTED;
                return PEEKED_UNQUOTED;
            }
            if (i5 == 1) {
                this.peeked = 4;
                return 4;
            }
        }
        if (i5 != 1 && i5 != 2) {
            throw syntaxError("Unexpected value");
        }
        checkLenient();
        this.pos--;
        this.peeked = 7;
        return 7;
    }

    public void endArray() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + peek() + locationString());
        }
        int i4 = this.stackSize;
        this.stackSize = i4 - 1;
        int[] iArr = this.pathIndices;
        int i5 = i4 - 2;
        iArr[i5] = iArr[i5] + 1;
        this.peeked = 0;
    }

    public void endObject() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + peek() + locationString());
        }
        int i4 = this.stackSize;
        int i5 = i4 - 1;
        this.stackSize = i5;
        this.pathNames[i5] = null;
        int[] iArr = this.pathIndices;
        int i6 = i4 - 2;
        iArr[i6] = iArr[i6] + 1;
        this.peeked = 0;
    }

    public String getPath() {
        StringBuilder sb = new StringBuilder("$");
        int i4 = this.stackSize;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = this.stack[i5];
            if (i6 == 1 || i6 == 2) {
                sb.append('[');
                sb.append(this.pathIndices[i5]);
                sb.append(']');
            } else if (i6 == 3 || i6 == 4 || i6 == 5) {
                sb.append('.');
                String str = this.pathNames[i5];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public boolean hasNext() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        return (iDoPeek == 2 || iDoPeek == 4) ? false : true;
    }

    public final boolean isLenient() {
        return this.lenient;
    }

    public String locationString() {
        return " at line " + (this.lineNumber + 1) + " column " + ((this.pos - this.lineStart) + 1) + " path " + getPath();
    }

    public boolean nextBoolean() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 5) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i4 = this.stackSize - 1;
            iArr[i4] = iArr[i4] + 1;
            return true;
        }
        if (iDoPeek != 6) {
            throw new IllegalStateException("Expected a boolean but was " + peek() + locationString());
        }
        this.peeked = 0;
        int[] iArr2 = this.pathIndices;
        int i5 = this.stackSize - 1;
        iArr2[i5] = iArr2[i5] + 1;
        return false;
    }

    public double nextDouble() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i4 = this.stackSize - 1;
            iArr[i4] = iArr[i4] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else if (iDoPeek == 8 || iDoPeek == PEEKED_DOUBLE_QUOTED) {
            this.peekedString = nextQuotedValue(iDoPeek == 8 ? '\'' : '\"');
        } else if (iDoPeek == PEEKED_UNQUOTED) {
            this.peekedString = nextUnquotedValue();
        } else if (iDoPeek != PEEKED_BUFFERED) {
            throw new IllegalStateException("Expected a double but was " + peek() + locationString());
        }
        this.peeked = PEEKED_BUFFERED;
        double d = Double.parseDouble(this.peekedString);
        if (!this.lenient && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d + locationString());
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr2 = this.pathIndices;
        int i5 = this.stackSize - 1;
        iArr2[i5] = iArr2[i5] + 1;
        return d;
    }

    public int nextInt() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            long j4 = this.peekedLong;
            int i4 = (int) j4;
            if (j4 != i4) {
                throw new NumberFormatException("Expected an int but was " + this.peekedLong + locationString());
            }
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i5 = this.stackSize - 1;
            iArr[i5] = iArr[i5] + 1;
            return i4;
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            if (iDoPeek != 8 && iDoPeek != PEEKED_DOUBLE_QUOTED && iDoPeek != PEEKED_UNQUOTED) {
                throw new IllegalStateException("Expected an int but was " + peek() + locationString());
            }
            if (iDoPeek == PEEKED_UNQUOTED) {
                this.peekedString = nextUnquotedValue();
            } else {
                this.peekedString = nextQuotedValue(iDoPeek == 8 ? '\'' : '\"');
            }
            try {
                int i6 = Integer.parseInt(this.peekedString);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i7 = this.stackSize - 1;
                iArr2[i7] = iArr2[i7] + 1;
                return i6;
            } catch (NumberFormatException unused) {
            }
        }
        this.peeked = PEEKED_BUFFERED;
        double d = Double.parseDouble(this.peekedString);
        int i8 = (int) d;
        if (i8 != d) {
            throw new NumberFormatException("Expected an int but was " + this.peekedString + locationString());
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr3 = this.pathIndices;
        int i9 = this.stackSize - 1;
        iArr3[i9] = iArr3[i9] + 1;
        return i8;
    }

    public long nextLong() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i4 = this.stackSize - 1;
            iArr[i4] = iArr[i4] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            if (iDoPeek != 8 && iDoPeek != PEEKED_DOUBLE_QUOTED && iDoPeek != PEEKED_UNQUOTED) {
                throw new IllegalStateException("Expected a long but was " + peek() + locationString());
            }
            if (iDoPeek == PEEKED_UNQUOTED) {
                this.peekedString = nextUnquotedValue();
            } else {
                this.peekedString = nextQuotedValue(iDoPeek == 8 ? '\'' : '\"');
            }
            try {
                long j4 = Long.parseLong(this.peekedString);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i5 = this.stackSize - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return j4;
            } catch (NumberFormatException unused) {
            }
        }
        this.peeked = PEEKED_BUFFERED;
        double d = Double.parseDouble(this.peekedString);
        long j5 = (long) d;
        if (j5 != d) {
            throw new NumberFormatException("Expected a long but was " + this.peekedString + locationString());
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr3 = this.pathIndices;
        int i6 = this.stackSize - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return j5;
    }

    public String nextName() throws IOException {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == PEEKED_UNQUOTED_NAME) {
            strNextQuotedValue = nextUnquotedValue();
        } else if (iDoPeek == PEEKED_SINGLE_QUOTED_NAME) {
            strNextQuotedValue = nextQuotedValue('\'');
        } else {
            if (iDoPeek != PEEKED_DOUBLE_QUOTED_NAME) {
                throw new IllegalStateException("Expected a name but was " + peek() + locationString());
            }
            strNextQuotedValue = nextQuotedValue('\"');
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = strNextQuotedValue;
        return strNextQuotedValue;
    }

    public void nextNull() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 7) {
            throw new IllegalStateException("Expected null but was " + peek() + locationString());
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i4 = this.stackSize - 1;
        iArr[i4] = iArr[i4] + 1;
    }

    public String nextString() throws IOException {
        String str;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == PEEKED_UNQUOTED) {
            str = nextUnquotedValue();
        } else if (iDoPeek == 8) {
            str = nextQuotedValue('\'');
        } else if (iDoPeek == PEEKED_DOUBLE_QUOTED) {
            str = nextQuotedValue('\"');
        } else if (iDoPeek == PEEKED_BUFFERED) {
            str = this.peekedString;
            this.peekedString = null;
        } else if (iDoPeek == 15) {
            str = Long.toString(this.peekedLong);
        } else {
            if (iDoPeek != 16) {
                throw new IllegalStateException("Expected a string but was " + peek() + locationString());
            }
            str = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i4 = this.stackSize - 1;
        iArr[i4] = iArr[i4] + 1;
        return str;
    }

    public JsonToken peek() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case j.STRING_FIELD_NUMBER /* 5 */:
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                return JsonToken.BOOLEAN;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                return JsonToken.NULL;
            case 8:
            case PEEKED_DOUBLE_QUOTED /* 9 */:
            case PEEKED_UNQUOTED /* 10 */:
            case PEEKED_BUFFERED /* 11 */:
                return JsonToken.STRING;
            case PEEKED_SINGLE_QUOTED_NAME /* 12 */:
            case PEEKED_DOUBLE_QUOTED_NAME /* 13 */:
            case PEEKED_UNQUOTED_NAME /* 14 */:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case PEEKED_EOF /* 17 */:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void setLenient(boolean z4) {
        this.lenient = z4;
    }

    public void skipValue() throws IOException {
        int i4 = 0;
        do {
            int iDoPeek = this.peeked;
            if (iDoPeek == 0) {
                iDoPeek = doPeek();
            }
            if (iDoPeek == 3) {
                push(1);
            } else {
                if (iDoPeek == 1) {
                    push(3);
                } else if (iDoPeek == 4 || iDoPeek == 2) {
                    this.stackSize--;
                    i4--;
                } else if (iDoPeek == PEEKED_UNQUOTED_NAME || iDoPeek == PEEKED_UNQUOTED) {
                    skipUnquotedValue();
                } else if (iDoPeek == 8 || iDoPeek == PEEKED_SINGLE_QUOTED_NAME) {
                    skipQuotedValue('\'');
                } else if (iDoPeek == PEEKED_DOUBLE_QUOTED || iDoPeek == PEEKED_DOUBLE_QUOTED_NAME) {
                    skipQuotedValue('\"');
                } else if (iDoPeek == 16) {
                    this.pos += this.peekedNumberLength;
                }
                this.peeked = 0;
            }
            i4++;
            this.peeked = 0;
        } while (i4 != 0);
        int[] iArr = this.pathIndices;
        int i5 = this.stackSize;
        int i6 = i5 - 1;
        iArr[i6] = iArr[i6] + 1;
        this.pathNames[i5 - 1] = "null";
    }

    public String toString() {
        return getClass().getSimpleName() + locationString();
    }
}
