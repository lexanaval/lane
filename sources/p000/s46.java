package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s46 extends CancellationException {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31570i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s46(String str, byte b) {
        super(str);
        this.f31570i = b;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f31570i) {
            case 0:
                setStackTrace(x11.f39564m);
                break;
            case 1:
                setStackTrace(l14.f18930z);
                break;
            default:
                setStackTrace(C0860x5.f39745k);
                break;
        }
        return this;
    }
}
