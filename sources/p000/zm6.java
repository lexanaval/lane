package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zm6 {

    /* JADX INFO: renamed from: a */
    public final String f43596a;

    /* JADX INFO: renamed from: b */
    public final es6 f43597b;

    public zm6(String str, es6 es6Var) {
        str.getClass();
        es6Var.getClass();
        this.f43596a = str;
        this.f43597b = es6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zm6)) {
            return false;
        }
        zm6 zm6Var = (zm6) obj;
        return z14.m12812k(this.f43596a, zm6Var.f43596a) && this.f43597b == zm6Var.f43597b;
    }

    public final int hashCode() {
        return this.f43597b.hashCode() + (this.f43596a.hashCode() * 31);
    }

    public final String toString() {
        return "CollectionKey(playlistId=" + this.f43596a + ", sort=" + this.f43597b + ")";
    }
}
