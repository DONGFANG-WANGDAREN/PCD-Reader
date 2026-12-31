package G3;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f481c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f482e;

    @Override // G3.i
    public final File a() {
        boolean z4 = this.f482e;
        File file = this.f490a;
        if (!z4 && this.f481c == null) {
            File[] fileArrListFiles = file.listFiles();
            this.f481c = fileArrListFiles;
            if (fileArrListFiles == null) {
                this.f482e = true;
            }
        }
        File[] fileArr = this.f481c;
        if (fileArr == null || this.d >= fileArr.length) {
            if (this.f480b) {
                return null;
            }
            this.f480b = true;
            return file;
        }
        K3.i.b(fileArr);
        int i4 = this.d;
        this.d = i4 + 1;
        return fileArr[i4];
    }
}
