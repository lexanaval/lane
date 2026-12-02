package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zx8 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f44065a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static gr2 m13153a() {
        ThreadLocal threadLocal = f44065a;
        gr2 gr2Var = (gr2) threadLocal.get();
        if (gr2Var != null) {
            return gr2Var;
        }
        ey0 ey0Var = new ey0(Thread.currentThread());
        threadLocal.set(ey0Var);
        return ey0Var;
    }
}
