package p000;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ws2 {

    /* JADX INFO: renamed from: b */
    public static final ws2 f39192b = new ws2(fy5.m3807Q(new LinkedHashMap()));

    /* JADX INFO: renamed from: a */
    public final Map f39193a;

    public ws2(Map map) {
        this.f39193a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ws2) && z14.m12812k(this.f39193a, ((ws2) obj).f39193a);
    }

    public final int hashCode() {
        return this.f39193a.hashCode();
    }

    public final String toString() {
        return "Extras(data=" + this.f39193a + ")";
    }
}
