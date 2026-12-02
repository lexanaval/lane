package p000;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e69 {

    /* JADX INFO: renamed from: c */
    public static final String f7225c;

    /* JADX INFO: renamed from: d */
    public static final String f7226d;

    /* JADX INFO: renamed from: a */
    public final v39 f7227a;

    /* JADX INFO: renamed from: b */
    public final ms3 f7228b;

    static {
        String str = fh9.f9454a;
        f7225c = "0";
        f7226d = "1";
    }

    public e69(v39 v39Var, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= v39Var.f36510a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f7227a = v39Var;
        this.f7228b = ms3.m7321k(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e69.class != obj.getClass()) {
            return false;
        }
        e69 e69Var = (e69) obj;
        return this.f7227a.equals(e69Var.f7227a) && this.f7228b.equals(e69Var.f7228b);
    }

    public final int hashCode() {
        return (this.f7228b.hashCode() * 31) + this.f7227a.hashCode();
    }
}
