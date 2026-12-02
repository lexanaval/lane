package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ma2 implements hb7 {

    /* JADX INFO: renamed from: k */
    public static final Object f21098k = new Object();

    /* JADX INFO: renamed from: i */
    public volatile hb7 f21099i;

    /* JADX INFO: renamed from: j */
    public volatile Object f21100j;

    /* JADX INFO: renamed from: a */
    public static hb7 m7121a(hb7 hb7Var) {
        if (hb7Var instanceof ma2) {
            return hb7Var;
        }
        ma2 ma2Var = new ma2();
        ma2Var.f21100j = f21098k;
        ma2Var.f21099i = hb7Var;
        return ma2Var;
    }

    @Override // p000.hb7
    public final Object get() {
        Object obj;
        Object obj2 = this.f21100j;
        Object obj3 = f21098k;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f21100j;
            if (obj == obj3) {
                obj = this.f21099i.get();
                Object obj4 = this.f21100j;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.f21100j = obj;
                this.f21099i = null;
            }
        }
        return obj;
    }
}
