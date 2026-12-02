package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ff0 extends la1 {

    /* JADX INFO: renamed from: a */
    public final cf0 f9298a;

    public ff0(cf0 cf0Var) {
        this.f9298a = cf0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof la1)) {
            return false;
        }
        la1 la1Var = (la1) obj;
        Object obj2 = ka1.f17525i;
        if (obj2.equals(obj2)) {
            return this.f9298a.equals(((ff0) la1Var).f9298a);
        }
        return false;
    }

    public final int hashCode() {
        return ((ka1.f17525i.hashCode() ^ 1000003) * 1000003) ^ this.f9298a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + ka1.f17525i + ", androidClientInfo=" + this.f9298a + "}";
    }
}
