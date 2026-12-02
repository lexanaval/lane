package p000;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class bu2 implements cb1 {

    /* JADX INFO: renamed from: a */
    public final File f3241a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f3242b = new AtomicBoolean(false);

    public bu2(File file) {
        this.f3241a = file;
    }

    @Override // p000.cb1
    public final void close() {
        this.f3242b.set(true);
    }
}
