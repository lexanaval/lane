package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ub5 {

    /* JADX INFO: renamed from: a */
    public final String f35382a = f95.m3330B().toString();

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet f35383b = new LinkedHashSet();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f35384c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f35385d = new LinkedHashSet();

    /* JADX INFO: renamed from: e */
    public final ArrayList f35386e = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m10670a(zz3 zz3Var) {
        ax0 ax0Var = zz3Var.f44132a;
        p91 p91Var = ax0Var.f1794b;
        cl8 cl8Var = ax0Var.f1795c;
        rd7 rd7Var = ax0Var.f1793a;
        StringBuilder sb = new StringBuilder(q64.m8660a(p91Var));
        sb.append(':');
        sb.append(cl8Var != null ? cl8Var.f4631a : "");
        sb.append(':');
        sb.append(rd7Var);
        this.f35384c.put(sb.toString(), zz3Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub5)) {
            return false;
        }
        return this.f35382a.equals(((ub5) obj).f35382a);
    }

    public final int hashCode() {
        return this.f35382a.hashCode();
    }
}
