package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ho2 {

    /* JADX INFO: renamed from: a */
    public final String f13107a;

    public ho2(String str) {
        if (str != null) {
            this.f13107a = str;
        } else {
            fr2.m3614m("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ho2)) {
            return false;
        }
        return this.f13107a.equals(((ho2) obj).f13107a);
    }

    public final int hashCode() {
        return this.f13107a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return ov6.m8187o(new StringBuilder("Encoding{name=\""), this.f13107a, "\"}");
    }
}
