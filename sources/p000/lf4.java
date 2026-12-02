package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lf4 implements gb7 {

    /* JADX INFO: renamed from: c */
    public static final Object f19679c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Object f19680a = f19679c;

    /* JADX INFO: renamed from: b */
    public volatile gb7 f19681b;

    public lf4(gb7 gb7Var) {
        this.f19681b = gb7Var;
    }

    @Override // p000.gb7
    public final Object get() {
        Object obj;
        Object obj2 = this.f19680a;
        Object obj3 = f19679c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f19680a;
            if (obj == obj3) {
                obj = this.f19681b.get();
                this.f19680a = obj;
                this.f19681b = null;
            }
        }
        return obj;
    }
}
