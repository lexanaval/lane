package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: m1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0448m1 {

    /* JADX INFO: renamed from: c */
    public static final C0448m1 f20655c;

    /* JADX INFO: renamed from: d */
    public static final C0448m1 f20656d;

    /* JADX INFO: renamed from: a */
    public final boolean f20657a;

    /* JADX INFO: renamed from: b */
    public final CancellationException f20658b;

    static {
        if (AbstractC0708t1.f33202l) {
            f20656d = null;
            f20655c = null;
        } else {
            f20656d = new C0448m1(false, null);
            f20655c = new C0448m1(true, null);
        }
    }

    public C0448m1(boolean z, CancellationException cancellationException) {
        this.f20657a = z;
        this.f20658b = cancellationException;
    }
}
