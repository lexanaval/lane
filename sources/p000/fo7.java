package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fo7 {

    /* JADX INFO: renamed from: a */
    public final rd4 f9727a;

    /* JADX INFO: renamed from: b */
    public final tx7 f9728b;

    /* JADX INFO: renamed from: c */
    public final zk7 f9729c;

    /* JADX INFO: renamed from: d */
    public final wx8 f9730d;

    /* JADX INFO: renamed from: e */
    public final i42 f9731e;

    public fo7(rd4 rd4Var, tx7 tx7Var, zk7 zk7Var, wx8 wx8Var, i42 i42Var) {
        this.f9727a = rd4Var;
        this.f9728b = tx7Var;
        this.f9729c = zk7Var;
        this.f9730d = wx8Var;
        this.f9731e = i42Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fo7.class != obj.getClass()) {
            return false;
        }
        fo7 fo7Var = (fo7) obj;
        return this.f9727a.equals(fo7Var.f9727a) && this.f9728b.equals(fo7Var.f9728b) && this.f9729c.equals(fo7Var.f9729c) && this.f9730d == fo7Var.f9730d && this.f9731e == fo7Var.f9731e;
    }

    public final int hashCode() {
        return this.f9731e.hashCode() + ((this.f9730d.hashCode() + wv8.m11684c(wv8.m11684c(this.f9727a.f30328i.hashCode() * 31, this.f9728b.f34833i, 31), this.f9729c.f43512i, 31)) * 31);
    }
}
