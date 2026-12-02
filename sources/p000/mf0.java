package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mf0 extends ts2 {

    /* JADX INFO: renamed from: a */
    public final Integer f22130a;

    public mf0(Integer num) {
        this.f22130a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ts2)) {
            return false;
        }
        Integer num = this.f22130a;
        mf0 mf0Var = (mf0) ((ts2) obj);
        if (num == null) {
            return mf0Var.f22130a == null;
        }
        return num.equals(mf0Var.f22130a);
    }

    public final int hashCode() {
        Integer num = this.f22130a;
        return 1000003 ^ (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f22130a + "}";
    }
}
