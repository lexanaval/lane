package p000;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ou2 extends lu2 {

    /* JADX INFO: renamed from: b */
    public boolean f26275b;

    /* JADX INFO: renamed from: c */
    public File[] f26276c;

    /* JADX INFO: renamed from: d */
    public int f26277d;

    @Override // p000.qu2
    /* JADX INFO: renamed from: a */
    public final File mo7332a() {
        boolean z = this.f26275b;
        File file = this.f29368a;
        if (!z) {
            this.f26275b = true;
            return file;
        }
        File[] fileArrListFiles = this.f26276c;
        if (fileArrListFiles != null && this.f26277d >= fileArrListFiles.length) {
            return null;
        }
        if (fileArrListFiles == null) {
            fileArrListFiles = file.listFiles();
            this.f26276c = fileArrListFiles;
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return null;
            }
        }
        fileArrListFiles.getClass();
        int i = this.f26277d;
        this.f26277d = i + 1;
        return fileArrListFiles[i];
    }
}
