package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lt2 {

    /* JADX INFO: renamed from: a */
    public final List f20364a;

    public lt2(List list) {
        list.getClass();
        this.f20364a = list;
    }

    /* JADX INFO: renamed from: a */
    public lt2 mo5269a(et6 et6Var) {
        bp4 bp4VarM13037p = zl5.m13037p();
        List list = this.f20364a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            bp4VarM13037p.add(((nt1) list.get(i)).m7705c(et6Var));
        }
        bp4 bp4VarM13034m = zl5.m13034m(bp4VarM13037p);
        bp4VarM13034m.getClass();
        return new jt2(bp4VarM13034m);
    }
}
