package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class of1 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ long f25288b = t00.f33165a.objectFieldOffset(of1.class.getDeclaredField("_handled$volatile"));
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a */
    public final Throwable f25289a;

    public of1(Throwable th, boolean z) {
        this.f25289a = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f25289a + ']';
    }
}
