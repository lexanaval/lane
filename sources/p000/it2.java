package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class it2 extends lt2 {

    /* JADX INFO: renamed from: b */
    public final boolean f15146b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it2(List list, boolean z) {
        super(list);
        list.getClass();
        this.f15146b = z;
    }

    @Override // p000.lt2
    /* JADX INFO: renamed from: a */
    public final lt2 mo5269a(et6 et6Var) {
        bp4 bp4VarM13037p = zl5.m13037p();
        List list = this.f20364a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            bp4VarM13037p.add(((nt1) list.get(i)).m7705c(et6Var));
        }
        return new it2(zl5.m13034m(bp4VarM13037p), this.f15146b);
    }

    public final String toString() {
        return "Corner: cubics=" + xb1.m12066q0(this.f20364a, ", ", null, null, new iq2((byte) 4), 30) + " convex=" + this.f15146b;
    }
}
