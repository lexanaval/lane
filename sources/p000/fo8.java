package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fo8 implements do8 {

    /* JADX INFO: renamed from: l */
    public static final px7 f9732l = new px7((byte) 11);

    /* JADX INFO: renamed from: i */
    public final Object f9733i = new Object();

    /* JADX INFO: renamed from: j */
    public volatile do8 f9734j;

    /* JADX INFO: renamed from: k */
    public Object f9735k;

    public fo8(do8 do8Var) {
        this.f9734j = do8Var;
    }

    @Override // p000.do8
    public final Object get() {
        do8 do8Var = this.f9734j;
        px7 px7Var = f9732l;
        if (do8Var != px7Var) {
            synchronized (this.f9733i) {
                if (this.f9734j != px7Var) {
                    Object obj = this.f9734j.get();
                    this.f9735k = obj;
                    this.f9734j = px7Var;
                    return obj;
                }
            }
        }
        return this.f9735k;
    }

    public final String toString() {
        Object obj = this.f9734j;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == f9732l) {
            obj = "<supplier that returned " + this.f9735k + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
