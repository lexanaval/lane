package p000;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mu2 extends lu2 {

    /* JADX INFO: renamed from: b */
    public boolean f22781b;

    /* JADX INFO: renamed from: c */
    public File[] f22782c;

    /* JADX INFO: renamed from: d */
    public int f22783d;

    /* JADX INFO: renamed from: e */
    public boolean f22784e;

    @Override // p000.qu2
    /* JADX INFO: renamed from: a */
    public final File mo7332a() {
        boolean z = this.f22784e;
        File file = this.f29368a;
        if (!z && this.f22782c == null) {
            File[] fileArrListFiles = file.listFiles();
            this.f22782c = fileArrListFiles;
            if (fileArrListFiles == null) {
                this.f22784e = true;
            }
        }
        File[] fileArr = this.f22782c;
        if (fileArr == null || this.f22783d >= fileArr.length) {
            if (this.f22781b) {
                return null;
            }
            this.f22781b = true;
            return file;
        }
        fileArr.getClass();
        int i = this.f22783d;
        this.f22783d = i + 1;
        return fileArr[i];
    }
}
