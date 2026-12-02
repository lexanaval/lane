package p000;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x22 {

    /* JADX INFO: renamed from: a */
    public final String f39605a;

    /* JADX INFO: renamed from: b */
    public final qb3 f39606b;

    public x22(Set set, qb3 qb3Var) {
        this.f39605a = m11812b(set);
        this.f39606b = qb3Var;
    }

    /* JADX INFO: renamed from: b */
    public static String m11812b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            rf0 rf0Var = (rf0) it.next();
            sb.append(rf0Var.f30398a);
            sb.append('/');
            sb.append(rf0Var.f30399b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final String m11813a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        qb3 qb3Var = this.f39606b;
        synchronized (qb3Var.f28576a) {
            setUnmodifiableSet = Collections.unmodifiableSet(qb3Var.f28576a);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.f39605a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(' ');
        synchronized (qb3Var.f28576a) {
            setUnmodifiableSet2 = Collections.unmodifiableSet(qb3Var.f28576a);
        }
        sb.append(m11812b(setUnmodifiableSet2));
        return sb.toString();
    }
}
