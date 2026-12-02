package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yu7 extends zu7 implements Iterator {

    /* JADX INFO: renamed from: i */
    public xu7 f42377i;

    /* JADX INFO: renamed from: j */
    public boolean f42378j = true;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ av7 f42379k;

    public yu7(av7 av7Var) {
        this.f42379k = av7Var;
    }

    @Override // p000.zu7
    /* JADX INFO: renamed from: a */
    public final void mo11677a(xu7 xu7Var) {
        xu7 xu7Var2 = this.f42377i;
        if (xu7Var == xu7Var2) {
            xu7 xu7Var3 = xu7Var2.f40919l;
            this.f42377i = xu7Var3;
            this.f42378j = xu7Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f42378j) {
            return this.f42379k.f1723i != null;
        }
        xu7 xu7Var = this.f42377i;
        return (xu7Var == null || xu7Var.f40918k == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f42378j) {
            this.f42378j = false;
            xu7 xu7Var = this.f42379k.f1723i;
            this.f42377i = xu7Var;
            return xu7Var;
        }
        xu7 xu7Var2 = this.f42377i;
        xu7 xu7Var3 = xu7Var2 != null ? xu7Var2.f40918k : null;
        this.f42377i = xu7Var3;
        return xu7Var3;
    }
}
