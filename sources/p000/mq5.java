package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mq5 {

    /* JADX INFO: renamed from: a */
    public final Integer f22627a;

    /* JADX INFO: renamed from: b */
    public final boolean f22628b;

    public mq5(Integer num, boolean z) {
        this.f22627a = num;
        this.f22628b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mq5)) {
            return false;
        }
        mq5 mq5Var = (mq5) obj;
        return z14.m12812k(this.f22627a, mq5Var.f22627a) && this.f22628b == mq5Var.f22628b;
    }

    public final int hashCode() {
        Integer num = this.f22627a;
        return Boolean.hashCode(this.f22628b) + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "OffscreenTrack(index=" + this.f22627a + ", above=" + this.f22628b + ")";
    }
}
