package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u38 {

    /* JADX INFO: renamed from: b */
    public static final jl9 f35059b;

    /* JADX INFO: renamed from: c */
    public static final jl9 f35060c;

    /* JADX INFO: renamed from: d */
    public static final jl9 f35061d;

    /* JADX INFO: renamed from: e */
    public static final jl9 f35062e;

    /* JADX INFO: renamed from: a */
    public static final int f35058a = lq4.m6963x(100, "kotlinx.coroutines.semaphore.maxSpinCycles", 12);

    /* JADX INFO: renamed from: f */
    public static final int f35063f = lq4.m6963x(16, "kotlinx.coroutines.semaphore.segmentSize", 12);

    static {
        byte b = 23;
        f35059b = new jl9("PERMIT", b);
        f35060c = new jl9("TAKEN", b);
        f35061d = new jl9("BROKEN", b);
        f35062e = new jl9("CANCELLED", b);
    }
}
