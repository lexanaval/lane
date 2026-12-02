package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mp5 implements op5 {

    /* JADX INFO: renamed from: a */
    public final List f22596a;

    /* JADX INFO: renamed from: b */
    public final int f22597b;

    public mp5(int i, List list) {
        list.getClass();
        this.f22596a = list;
        this.f22597b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mp5)) {
            return false;
        }
        mp5 mp5Var = (mp5) obj;
        return z14.m12812k(this.f22596a, mp5Var.f22596a) && this.f22597b == mp5Var.f22597b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22597b) + (this.f22596a.hashCode() * 31);
    }

    public final String toString() {
        return "Queue(tracks=" + this.f22596a + ", index=" + this.f22597b + ")";
    }
}
