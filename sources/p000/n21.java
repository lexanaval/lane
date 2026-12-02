package p000;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n21 extends av5 implements Serializable {

    /* JADX INFO: renamed from: i */
    public final u83 f23138i;

    /* JADX INFO: renamed from: j */
    public final av5 f23139j;

    public n21(u83 u83Var, av5 av5Var) {
        this.f23138i = u83Var;
        this.f23139j = av5Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        u83 u83Var = this.f23138i;
        return this.f23139j.compare(u83Var.apply(obj), u83Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n21)) {
            return false;
        }
        n21 n21Var = (n21) obj;
        return this.f23138i.equals(n21Var.f23138i) && this.f23139j.equals(n21Var.f23139j);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23138i, this.f23139j});
    }

    public final String toString() {
        return this.f23139j + ".onResultOf(" + this.f23138i + ")";
    }
}
