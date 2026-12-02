package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w62 implements x62 {

    /* JADX INFO: renamed from: a */
    public final Object f38283a;

    public w62(Object obj) {
        this.f38283a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w62) && z14.m12812k(this.f38283a, ((w62) obj).f38283a);
    }

    public final int hashCode() {
        Object obj = this.f38283a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "Success(value=" + this.f38283a + ")";
    }
}
