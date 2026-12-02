package p000;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oi8 {

    /* JADX INFO: renamed from: f */
    public static final oi8 f25508f = new oi8(null, null, 31);

    /* JADX INFO: renamed from: a */
    public final Map f25509a;

    /* JADX INFO: renamed from: b */
    public final Map f25510b;

    /* JADX INFO: renamed from: c */
    public final C0765ul f25511c;

    /* JADX INFO: renamed from: d */
    public final C0765ul f25512d;

    /* JADX INFO: renamed from: e */
    public final C0765ul f25513e;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ oi8(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, int i) {
        int i2 = i & 1;
        xn2 xn2Var = xn2.f40641i;
        this(i2 != 0 ? xn2Var : linkedHashMap, (i & 2) != 0 ? xn2Var : linkedHashMap2, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oi8)) {
            return false;
        }
        oi8 oi8Var = (oi8) obj;
        return z14.m12812k(this.f25509a, oi8Var.f25509a) && z14.m12812k(this.f25510b, oi8Var.f25510b) && z14.m12812k(this.f25511c, oi8Var.f25511c) && z14.m12812k(this.f25512d, oi8Var.f25512d) && z14.m12812k(this.f25513e, oi8Var.f25513e);
    }

    public final int hashCode() {
        int iM10162e = tc5.m10162e(this.f25510b, this.f25509a.hashCode() * 31, 31);
        C0765ul c0765ul = this.f25511c;
        int iHashCode = (iM10162e + (c0765ul == null ? 0 : c0765ul.hashCode())) * 31;
        C0765ul c0765ul2 = this.f25512d;
        int iHashCode2 = (iHashCode + (c0765ul2 == null ? 0 : c0765ul2.hashCode())) * 31;
        C0765ul c0765ul3 = this.f25513e;
        return iHashCode2 + (c0765ul3 != null ? c0765ul3.hashCode() : 0);
    }

    public final String toString() {
        return "StoryArtwork(images=" + this.f25509a + ", palettes=" + this.f25510b + ", winterFir=" + this.f25511c + ", summaryGrain=" + this.f25512d + ", homePoster=" + this.f25513e + ")";
    }

    public oi8(Map map, Map map2, C0765ul c0765ul, C0765ul c0765ul2, C0765ul c0765ul3) {
        map.getClass();
        map2.getClass();
        this.f25509a = map;
        this.f25510b = map2;
        this.f25511c = c0765ul;
        this.f25512d = c0765ul2;
        this.f25513e = c0765ul3;
    }
}
