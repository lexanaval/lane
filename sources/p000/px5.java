package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class px5 {

    /* JADX INFO: renamed from: a */
    public final Object f28103a;

    /* JADX INFO: renamed from: b */
    public final Object f28104b;

    public px5(Object obj, Object obj2) {
        this.f28103a = obj;
        this.f28104b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof px5)) {
            return false;
        }
        px5 px5Var = (px5) obj;
        return Objects.equals(px5Var.f28103a, this.f28103a) && Objects.equals(px5Var.f28104b, this.f28104b);
    }

    public final int hashCode() {
        Object obj = this.f28103a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f28104b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "Pair{" + this.f28103a + " " + this.f28104b + "}";
    }
}
