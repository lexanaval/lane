package p000;

/* JADX INFO: renamed from: vz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0816vz extends qr4 {

    /* JADX INFO: renamed from: c */
    public static volatile C0816vz f37835c;

    /* JADX INFO: renamed from: d */
    public static final ExecutorC0779uz f37836d = new ExecutorC0779uz((byte) 0);

    /* JADX INFO: renamed from: b */
    public final p22 f37837b = new p22();

    /* JADX INFO: renamed from: N */
    public static C0816vz m11162N() {
        if (f37835c != null) {
            return f37835c;
        }
        synchronized (C0816vz.class) {
            if (f37835c == null) {
                f37835c = new C0816vz();
            }
        }
        return f37835c;
    }
}
