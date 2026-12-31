package G3;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f485c;
    public int d;

    @Override // G3.i
    public final File a() {
        boolean z4 = this.f484b;
        File file = this.f490a;
        if (!z4) {
            this.f484b = true;
            return file;
        }
        File[] fileArr = this.f485c;
        if (fileArr != null && this.d >= fileArr.length) {
            return null;
        }
        if (fileArr == null) {
            File[] fileArrListFiles = file.listFiles();
            this.f485c = fileArrListFiles;
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return null;
            }
        }
        File[] fileArr2 = this.f485c;
        K3.i.b(fileArr2);
        int i4 = this.d;
        this.d = i4 + 1;
        return fileArr2[i4];
    }
}
