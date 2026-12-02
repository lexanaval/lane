package p000;

import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: g6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0232g6 implements InterfaceC0379k6 {

    /* JADX INFO: renamed from: a */
    public final Set f10579a;

    /* JADX INFO: renamed from: b */
    public final Map f10580b;

    public C0232g6(Set set) {
        this.f10579a = set;
        this.f10580b = xn2.f40641i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0232g6)) {
            return false;
        }
        C0232g6 c0232g6 = (C0232g6) obj;
        return z14.m12812k(this.f10579a, c0232g6.f10579a) && z14.m12812k(this.f10580b, c0232g6.f10580b);
    }

    public final int hashCode() {
        return this.f10580b.hashCode() + (this.f10579a.hashCode() * 31);
    }

    public final String toString() {
        return "Receipt(accepted=" + this.f10579a + ", rejected=" + this.f10580b + ")";
    }

    public C0232g6(Set set, Map map) {
        this.f10579a = set;
        this.f10580b = map;
    }
}
