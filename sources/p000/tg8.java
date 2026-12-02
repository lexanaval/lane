package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tg8 implements sg8 {

    /* JADX INFO: renamed from: i */
    public final h90 f33931i = new h90(0);

    /* JADX INFO: renamed from: e */
    public final boolean m10303e(int i) {
        return (this.f33931i.get() & i) != 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m10304g(int i) {
        h90 h90Var;
        int i2;
        do {
            h90Var = this.f33931i;
            i2 = h90Var.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!h90Var.compareAndSet(i2, i2 | i));
    }
}
