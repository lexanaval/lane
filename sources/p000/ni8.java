package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ni8 {

    /* JADX INFO: renamed from: a */
    public final as6 f23895a;

    /* JADX INFO: renamed from: b */
    public final List f23896b;

    public ni8(as6 as6Var, List list) {
        this.f23895a = as6Var;
        this.f23896b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ni8)) {
            return false;
        }
        ni8 ni8Var = (ni8) obj;
        return this.f23895a.equals(ni8Var.f23895a) && this.f23896b.equals(ni8Var.f23896b);
    }

    public final int hashCode() {
        return this.f23896b.hashCode() + (this.f23895a.hashCode() * 31);
    }

    public final String toString() {
        return "StoredTrackPage(page=" + this.f23895a + ", tracks=" + this.f23896b + ")";
    }
}
