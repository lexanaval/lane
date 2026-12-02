package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface mg1 {
    /* JADX INFO: renamed from: a */
    default Object mo2304a(Class cls) {
        return mo2309f(qd7.m8700a(cls));
    }

    /* JADX INFO: renamed from: b */
    default Set mo2305b(qd7 qd7Var) {
        return (Set) mo2307d(qd7Var).get();
    }

    /* JADX INFO: renamed from: c */
    default gb7 mo2306c(Class cls) {
        return mo2308e(qd7.m8700a(cls));
    }

    /* JADX INFO: renamed from: d */
    gb7 mo2307d(qd7 qd7Var);

    /* JADX INFO: renamed from: e */
    gb7 mo2308e(qd7 qd7Var);

    /* JADX INFO: renamed from: f */
    default Object mo2309f(qd7 qd7Var) {
        gb7 gb7VarMo2308e = mo2308e(qd7Var);
        if (gb7VarMo2308e == null) {
            return null;
        }
        return gb7VarMo2308e.get();
    }
}
