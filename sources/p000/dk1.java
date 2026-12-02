package p000;

import java.net.ConnectException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dk1 extends ConnectException {

    /* JADX INFO: renamed from: i */
    public final Throwable f6278i;

    public dk1(String str, Throwable th) {
        super(str);
        this.f6278i = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f6278i;
    }
}
