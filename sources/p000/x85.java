package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x85 {

    /* JADX INFO: renamed from: a */
    public final String f39954a;

    /* JADX INFO: renamed from: b */
    public final Map f39955b;

    public x85(String str, Map map) {
        this.f39954a = str;
        this.f39955b = fy5.m3807Q(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x85)) {
            return false;
        }
        x85 x85Var = (x85) obj;
        return z14.m12812k(this.f39954a, x85Var.f39954a) && z14.m12812k(this.f39955b, x85Var.f39955b);
    }

    public final int hashCode() {
        return this.f39955b.hashCode() + (this.f39954a.hashCode() * 31);
    }

    public final String toString() {
        return "Key(key=" + this.f39954a + ", extras=" + this.f39955b + ")";
    }
}
