package p000;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a89 {

    /* JADX INFO: renamed from: a */
    public final zs2 f369a;

    /* JADX INFO: renamed from: b */
    public final sb8 f370b;

    /* JADX INFO: renamed from: c */
    public final r71 f371c;

    /* JADX INFO: renamed from: d */
    public final ex7 f372d;

    /* JADX INFO: renamed from: e */
    public final boolean f373e;

    /* JADX INFO: renamed from: f */
    public final Map f374f;

    public /* synthetic */ a89(zs2 zs2Var, sb8 sb8Var, r71 r71Var, ex7 ex7Var, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : zs2Var, (i & 2) != 0 ? null : sb8Var, (i & 4) != 0 ? null : r71Var, (i & 8) != 0 ? null : ex7Var, (i & 32) == 0, (i & 64) != 0 ? xn2.f40641i : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a89)) {
            return false;
        }
        a89 a89Var = (a89) obj;
        return z14.m12812k(this.f369a, a89Var.f369a) && z14.m12812k(this.f370b, a89Var.f370b) && z14.m12812k(this.f371c, a89Var.f371c) && z14.m12812k(this.f372d, a89Var.f372d) && this.f373e == a89Var.f373e && z14.m12812k(this.f374f, a89Var.f374f);
    }

    public final int hashCode() {
        zs2 zs2Var = this.f369a;
        int iHashCode = (zs2Var == null ? 0 : zs2Var.hashCode()) * 31;
        sb8 sb8Var = this.f370b;
        int iHashCode2 = (iHashCode + (sb8Var == null ? 0 : sb8Var.hashCode())) * 31;
        r71 r71Var = this.f371c;
        int iHashCode3 = (iHashCode2 + (r71Var == null ? 0 : r71Var.hashCode())) * 31;
        ex7 ex7Var = this.f372d;
        return this.f374f.hashCode() + wv8.m11683b((iHashCode3 + (ex7Var != null ? ex7Var.hashCode() : 0)) * 961, 31, this.f373e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f369a + ", slide=" + this.f370b + ", changeSize=" + this.f371c + ", scale=" + this.f372d + ", veil=null, hold=" + this.f373e + ", effectsMap=" + this.f374f + ")";
    }

    public a89(zs2 zs2Var, sb8 sb8Var, r71 r71Var, ex7 ex7Var, boolean z, Map map) {
        this.f369a = zs2Var;
        this.f370b = sb8Var;
        this.f371c = r71Var;
        this.f372d = ex7Var;
        this.f373e = z;
        this.f374f = map;
    }
}
