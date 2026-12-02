package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wu7 extends zu7 implements Iterator {

    /* JADX INFO: renamed from: i */
    public xu7 f39319i;

    /* JADX INFO: renamed from: j */
    public xu7 f39320j;

    @Override // p000.zu7
    /* JADX INFO: renamed from: a */
    public final void mo11677a(xu7 xu7Var) {
        xu7 xu7Var2 = this.f39319i;
        xu7 xu7Var3 = null;
        if (xu7Var2 == xu7Var && xu7Var == this.f39320j) {
            this.f39320j = null;
            this.f39319i = null;
            xu7Var2 = null;
        }
        xu7 xu7Var4 = xu7Var2;
        if (xu7Var2 == xu7Var) {
            xu7Var4 = xu7Var2.f40919l;
            this.f39319i = xu7Var4;
        }
        xu7 xu7Var5 = this.f39320j;
        if (xu7Var5 == xu7Var) {
            if (xu7Var5 != xu7Var4 && xu7Var4 != null) {
                xu7Var3 = xu7Var5.f40918k;
            }
            this.f39320j = xu7Var3;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39320j != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        xu7 xu7Var = this.f39320j;
        xu7 xu7Var2 = this.f39319i;
        this.f39320j = (xu7Var == xu7Var2 || xu7Var2 == null) ? null : xu7Var.f40918k;
        return xu7Var;
    }
}
