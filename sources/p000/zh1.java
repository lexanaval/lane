package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@sj5("composable")
public final class zh1 extends tj5 {

    /* JADX INFO: renamed from: c */
    public final ky5 f43382c = i15.m4847q(Boolean.FALSE);

    @Override // p000.tj5
    /* JADX INFO: renamed from: a */
    public final qi5 mo7447a() {
        return new yh1(this, fh1.f9420a);
    }

    @Override // p000.tj5
    /* JADX INFO: renamed from: d */
    public final void mo7448d(List list, ej5 ej5Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bi5 bi5Var = (bi5) it.next();
            gi5 gi5VarM10322b = m10322b();
            mg8 mg8Var = gi5VarM10322b.f11177e.f32186i;
            bi5Var.getClass();
            mg8 mg8Var2 = gi5VarM10322b.f11175c;
            Iterable iterable = (Iterable) mg8Var2.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((bi5) it2.next()) == bi5Var) {
                            Iterable iterable2 = (Iterable) mg8Var.getValue();
                            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                                Iterator it3 = iterable2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        if (((bi5) it3.next()) == bi5Var) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            bi5 bi5Var2 = (bi5) xb1.m12068s0((List) mg8Var.getValue());
            if (bi5Var2 != null) {
                mg8Var2.m7181m(null, i15.m4849s((Set) mg8Var2.getValue(), bi5Var2));
            }
            mg8Var2.m7181m(null, i15.m4849s((Set) mg8Var2.getValue(), bi5Var));
            gi5VarM10322b.m4110f(bi5Var);
        }
        this.f43382c.setValue(Boolean.FALSE);
    }

    @Override // p000.tj5
    /* JADX INFO: renamed from: e */
    public final void mo7449e(bi5 bi5Var, boolean z) {
        m10322b().m4109e(bi5Var, z);
        this.f43382c.setValue(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: g */
    public final void m12969g(bi5 bi5Var) {
        gi5 gi5VarM10322b = m10322b();
        bi5Var.getClass();
        mg8 mg8Var = gi5VarM10322b.f11175c;
        mg8Var.m7181m(null, i15.m4849s((Set) mg8Var.getValue(), bi5Var));
        ii5 ii5Var = gi5VarM10322b.f11180h.f40371b;
        ii5Var.getClass();
        if (ii5Var.f14641f.contains(bi5Var)) {
            bi5Var.m1181a(en4.f8026l);
        } else {
            fr2.m3619r("Cannot transition entry that is not in the back stack");
        }
    }
}
