package io.sentry.cache.tape;

import A2.j;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p066q.a;

/* JADX INFO: loaded from: classes.dex */
public final class QueueFile implements Closeable, Iterable<byte[]> {
    private static final int VERSIONED_HEADER = -2147483647;
    boolean closed;
    int elementCount;
    final File file;
    long fileLength;
    Element first;
    private Element last;
    private final int maxElements;
    RandomAccessFile raf;
    private final boolean zero;
    static final int INITIAL_LENGTH = 4096;
    private static final byte[] ZEROES = new byte[INITIAL_LENGTH];
    final int headerLength = 32;
    private final byte[] buffer = new byte[32];
    int modCount = 0;

    public static final class Builder {
        final File file;
        boolean zero = true;
        int size = -1;

        public Builder(File file) {
            if (file == null) {
                throw new NullPointerException("file == null");
            }
            this.file = file;
        }

        public QueueFile build() {
            RandomAccessFile randomAccessFileInitializeFromFile = QueueFile.initializeFromFile(this.file);
            try {
                return new QueueFile(this.file, randomAccessFileInitializeFromFile, this.zero, this.size);
            } catch (Throwable th) {
                randomAccessFileInitializeFromFile.close();
                throw th;
            }
        }

        public Builder size(int i4) {
            this.size = i4;
            return this;
        }

        public Builder zero(boolean z4) {
            this.zero = z4;
            return this;
        }
    }

    public static final class Element {
        static final int HEADER_LENGTH = 4;
        static final Element NULL = new Element(0, 0);
        final int length;
        final long position;

        public Element(long j4, int i4) {
            this.position = j4;
            this.length = i4;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(Element.class.getSimpleName());
            sb.append("[position=");
            sb.append(this.position);
            sb.append(", length=");
            return a.e(sb, this.length, "]");
        }
    }

    public final class ElementIterator implements Iterator<byte[]> {
        int expectedModCount;
        int nextElementIndex = 0;
        private long nextElementPosition;

        public ElementIterator() {
            this.nextElementPosition = QueueFile.this.first.position;
            this.expectedModCount = QueueFile.this.modCount;
        }

        private void checkForComodification() {
            if (QueueFile.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (QueueFile.this.closed) {
                throw new IllegalStateException("closed");
            }
            checkForComodification();
            return this.nextElementIndex != QueueFile.this.elementCount;
        }

        @Override // java.util.Iterator
        public void remove() {
            checkForComodification();
            if (QueueFile.this.isEmpty()) {
                throw new NoSuchElementException();
            }
            if (this.nextElementIndex != 1) {
                throw new UnsupportedOperationException("Removal is only permitted from the head.");
            }
            try {
                QueueFile.this.remove();
                this.expectedModCount = QueueFile.this.modCount;
                this.nextElementIndex--;
            } catch (IOException e5) {
                throw ((Error) QueueFile.getSneakyThrowable(e5));
            }
        }

        @Override // java.util.Iterator
        public byte[] next() {
            if (QueueFile.this.closed) {
                throw new IllegalStateException("closed");
            }
            checkForComodification();
            if (QueueFile.this.isEmpty()) {
                throw new NoSuchElementException();
            }
            int i4 = this.nextElementIndex;
            QueueFile queueFile = QueueFile.this;
            if (i4 >= queueFile.elementCount) {
                throw new NoSuchElementException();
            }
            try {
                try {
                    Element element = queueFile.readElement(this.nextElementPosition);
                    byte[] bArr = new byte[element.length];
                    long jWrapPosition = QueueFile.this.wrapPosition(element.position + 4);
                    this.nextElementPosition = jWrapPosition;
                    if (!QueueFile.this.ringRead(jWrapPosition, bArr, 0, element.length)) {
                        this.nextElementIndex = QueueFile.this.elementCount;
                        return QueueFile.ZEROES;
                    }
                    this.nextElementPosition = QueueFile.this.wrapPosition(element.position + 4 + ((long) element.length));
                    this.nextElementIndex++;
                    return bArr;
                } catch (IOException e5) {
                    throw ((Error) QueueFile.getSneakyThrowable(e5));
                }
            } catch (IOException e6) {
                throw ((Error) QueueFile.getSneakyThrowable(e6));
            } catch (OutOfMemoryError unused) {
                QueueFile.this.resetFile();
                this.nextElementIndex = QueueFile.this.elementCount;
                return QueueFile.ZEROES;
            }
        }
    }

    public QueueFile(File file, RandomAccessFile randomAccessFile, boolean z4, int i4) throws IOException {
        this.file = file;
        this.raf = randomAccessFile;
        this.zero = z4;
        this.maxElements = i4;
        readInitialData();
    }

    private void expandIfNecessary(long j4) throws IOException {
        long j5;
        long j6;
        long j7 = j4 + 4;
        long jRemainingBytes = remainingBytes();
        if (jRemainingBytes >= j7) {
            return;
        }
        long j8 = this.fileLength;
        do {
            jRemainingBytes += j8;
            j8 <<= 1;
        } while (jRemainingBytes < j7);
        setLength(j8);
        Element element = this.last;
        long jWrapPosition = wrapPosition(element.position + 4 + ((long) element.length));
        if (jWrapPosition <= this.first.position) {
            FileChannel channel = this.raf.getChannel();
            channel.position(this.fileLength);
            j5 = jWrapPosition - 32;
            if (channel.transferTo(32L, j5, channel) != j5) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        } else {
            j5 = 0;
        }
        long j9 = this.last.position;
        long j10 = this.first.position;
        if (j9 < j10) {
            long j11 = (this.fileLength + j9) - 32;
            writeHeader(j8, this.elementCount, j10, j11);
            this.last = new Element(j11, this.last.length);
            j6 = j8;
        } else {
            writeHeader(j8, this.elementCount, j10, j9);
            j6 = j8;
        }
        this.fileLength = j6;
        if (this.zero) {
            ringErase(32L, j5);
        }
    }

    public static RandomAccessFile initializeFromFile(File file) throws IOException {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFileOpen = open(file2);
            try {
                randomAccessFileOpen.setLength(4096L);
                randomAccessFileOpen.seek(0L);
                randomAccessFileOpen.writeInt(VERSIONED_HEADER);
                randomAccessFileOpen.writeLong(4096L);
                randomAccessFileOpen.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFileOpen.close();
                throw th;
            }
        }
        return open(file);
    }

    private static RandomAccessFile open(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    private void readInitialData() throws IOException {
        this.raf.seek(0L);
        this.raf.readFully(this.buffer);
        this.fileLength = readLong(this.buffer, 4);
        this.elementCount = readInt(this.buffer, 12);
        long j4 = readLong(this.buffer, 16);
        long j5 = readLong(this.buffer, 24);
        if (this.fileLength > this.raf.length()) {
            throw new IOException("File is truncated. Expected length: " + this.fileLength + ", Actual length: " + this.raf.length());
        }
        if (this.fileLength > 32) {
            this.first = readElement(j4);
            this.last = readElement(j5);
        } else {
            throw new IOException("File is corrupt; length stored in header (" + this.fileLength + ") is invalid.");
        }
    }

    private static int readInt(byte[] bArr, int i4) {
        return ((bArr[i4] & 255) << 24) + ((bArr[i4 + 1] & 255) << 16) + ((bArr[i4 + 2] & 255) << 8) + (bArr[i4 + 3] & 255);
    }

    private static long readLong(byte[] bArr, int i4) {
        return ((((long) bArr[i4]) & 255) << 56) + ((((long) bArr[i4 + 1]) & 255) << 48) + ((((long) bArr[i4 + 2]) & 255) << 40) + ((((long) bArr[i4 + 3]) & 255) << 32) + ((((long) bArr[i4 + 4]) & 255) << 24) + ((((long) bArr[i4 + 5]) & 255) << 16) + ((((long) bArr[i4 + 6]) & 255) << 8) + (((long) bArr[i4 + 7]) & 255);
    }

    private long remainingBytes() {
        return this.fileLength - usedBytes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetFile() throws IOException {
        this.raf.close();
        this.file.delete();
        this.raf = initializeFromFile(this.file);
        readInitialData();
    }

    private void ringErase(long j4, long j5) throws IOException {
        long j6 = j4;
        while (j5 > 0) {
            byte[] bArr = ZEROES;
            int iMin = (int) Math.min(j5, bArr.length);
            ringWrite(j6, bArr, 0, iMin);
            long j7 = iMin;
            j5 -= j7;
            j6 += j7;
        }
    }

    private void ringWrite(long j4, byte[] bArr, int i4, int i5) throws IOException {
        long jWrapPosition = wrapPosition(j4);
        long j5 = ((long) i5) + jWrapPosition;
        long j6 = this.fileLength;
        if (j5 <= j6) {
            this.raf.seek(jWrapPosition);
            this.raf.write(bArr, i4, i5);
            return;
        }
        int i6 = (int) (j6 - jWrapPosition);
        this.raf.seek(jWrapPosition);
        this.raf.write(bArr, i4, i6);
        this.raf.seek(32L);
        this.raf.write(bArr, i4 + i6, i5 - i6);
    }

    private void setLength(long j4) throws IOException {
        this.raf.setLength(j4);
        this.raf.getChannel().force(true);
    }

    private long usedBytes() {
        if (this.elementCount == 0) {
            return 32L;
        }
        Element element = this.last;
        long j4 = element.position;
        long j5 = this.first.position;
        return j4 >= j5 ? (j4 - j5) + 4 + ((long) element.length) + 32 : (((j4 + 4) + ((long) element.length)) + this.fileLength) - j5;
    }

    private void writeHeader(long j4, int i4, long j5, long j6) throws IOException {
        this.raf.seek(0L);
        writeInt(this.buffer, 0, VERSIONED_HEADER);
        writeLong(this.buffer, 4, j4);
        writeInt(this.buffer, 12, i4);
        writeLong(this.buffer, 16, j5);
        writeLong(this.buffer, 24, j6);
        this.raf.write(this.buffer, 0, 32);
    }

    private static void writeInt(byte[] bArr, int i4, int i5) {
        bArr[i4] = (byte) (i5 >> 24);
        bArr[i4 + 1] = (byte) (i5 >> 16);
        bArr[i4 + 2] = (byte) (i5 >> 8);
        bArr[i4 + 3] = (byte) i5;
    }

    private static void writeLong(byte[] bArr, int i4, long j4) {
        bArr[i4] = (byte) (j4 >> 56);
        bArr[i4 + 1] = (byte) (j4 >> 48);
        bArr[i4 + 2] = (byte) (j4 >> 40);
        bArr[i4 + 3] = (byte) (j4 >> 32);
        bArr[i4 + 4] = (byte) (j4 >> 24);
        bArr[i4 + 5] = (byte) (j4 >> 16);
        bArr[i4 + 6] = (byte) (j4 >> 8);
        bArr[i4 + 7] = (byte) j4;
    }

    public void add(byte[] bArr) throws IOException {
        add(bArr, 0, bArr.length);
    }

    public void clear() throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        writeHeader(4096L, 0, 0L, 0L);
        if (this.zero) {
            this.raf.seek(32L);
            this.raf.write(ZEROES, 0, 4064);
        }
        this.elementCount = 0;
        Element element = Element.NULL;
        this.first = element;
        this.last = element;
        if (this.fileLength > 4096) {
            setLength(4096L);
        }
        this.fileLength = 4096L;
        this.modCount++;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.closed = true;
        this.raf.close();
    }

    public File file() {
        return this.file;
    }

    public boolean isAtFullCapacity() {
        return this.maxElements != -1 && size() == this.maxElements;
    }

    public boolean isEmpty() {
        return this.elementCount == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<byte[]> iterator() {
        return new ElementIterator();
    }

    public byte[] peek() {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (isEmpty()) {
            return null;
        }
        Element element = this.first;
        int i4 = element.length;
        byte[] bArr = new byte[i4];
        if (ringRead(element.position + 4, bArr, 0, i4)) {
            return bArr;
        }
        return null;
    }

    public Element readElement(long j4) {
        if (j4 == 0) {
            return Element.NULL;
        }
        return !ringRead(j4, this.buffer, 0, 4) ? Element.NULL : new Element(j4, readInt(this.buffer, 0));
    }

    public void remove() throws IOException {
        remove(1);
    }

    public boolean ringRead(long j4, byte[] bArr, int i4, int i5) throws IOException {
        try {
            long jWrapPosition = wrapPosition(j4);
            long j5 = ((long) i5) + jWrapPosition;
            long j6 = this.fileLength;
            if (j5 <= j6) {
                this.raf.seek(jWrapPosition);
                this.raf.readFully(bArr, i4, i5);
                return true;
            }
            int i6 = (int) (j6 - jWrapPosition);
            this.raf.seek(jWrapPosition);
            this.raf.readFully(bArr, i4, i6);
            this.raf.seek(32L);
            this.raf.readFully(bArr, i4 + i6, i5 - i6);
            return true;
        } catch (EOFException unused) {
            resetFile();
            return false;
        } catch (IOException e5) {
            throw e5;
        } catch (Throwable unused2) {
            resetFile();
            return false;
        }
    }

    public int size() {
        return this.elementCount;
    }

    public String toString() {
        return "QueueFile{file=" + this.file + ", zero=" + this.zero + ", length=" + this.fileLength + ", size=" + this.elementCount + ", first=" + this.first + ", last=" + this.last + '}';
    }

    public long wrapPosition(long j4) {
        long j5 = this.fileLength;
        return j4 < j5 ? j4 : (j4 + 32) - j5;
    }

    public void add(byte[] bArr, int i4, int i5) throws IOException {
        long jWrapPosition;
        if (bArr == null) {
            throw new NullPointerException("data == null");
        }
        if ((i4 | i5) < 0 || i5 > bArr.length - i4) {
            throw new IndexOutOfBoundsException();
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (isAtFullCapacity()) {
            remove();
        }
        expandIfNecessary(i5);
        boolean zIsEmpty = isEmpty();
        if (zIsEmpty) {
            jWrapPosition = 32;
        } else {
            Element element = this.last;
            jWrapPosition = wrapPosition(element.position + 4 + ((long) element.length));
        }
        Element element2 = new Element(jWrapPosition, i5);
        writeInt(this.buffer, 0, i5);
        ringWrite(element2.position, this.buffer, 0, 4);
        ringWrite(element2.position + 4, bArr, i4, i5);
        writeHeader(this.fileLength, this.elementCount + 1, zIsEmpty ? element2.position : this.first.position, element2.position);
        this.last = element2;
        this.elementCount++;
        this.modCount++;
        if (zIsEmpty) {
            this.first = element2;
        }
    }

    public void remove(int i4) throws IOException {
        if (i4 < 0) {
            throw new IllegalArgumentException(j.j("Cannot remove negative (", i4, ") number of elements."));
        }
        if (i4 == 0) {
            return;
        }
        if (i4 == this.elementCount) {
            clear();
            return;
        }
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        if (i4 > this.elementCount) {
            StringBuilder sb = new StringBuilder("Cannot remove more elements (");
            sb.append(i4);
            sb.append(") than present in queue (");
            throw new IllegalArgumentException(a.e(sb, this.elementCount, ")."));
        }
        Element element = this.first;
        long j4 = element.position;
        int i5 = element.length;
        long j5 = 0;
        int i6 = 0;
        long j6 = j4;
        while (i6 < i4) {
            j5 += (long) (i5 + 4);
            long jWrapPosition = wrapPosition(j6 + 4 + ((long) i5));
            if (!ringRead(jWrapPosition, this.buffer, 0, 4)) {
                return;
            }
            i5 = readInt(this.buffer, 0);
            i6++;
            j6 = jWrapPosition;
        }
        writeHeader(this.fileLength, this.elementCount - i4, j6, this.last.position);
        this.elementCount -= i4;
        this.modCount++;
        this.first = new Element(j6, i5);
        if (this.zero) {
            ringErase(j4, j5);
        }
    }

    public static <T extends Throwable> T getSneakyThrowable(Throwable th) throws Throwable {
        throw th;
    }
}
