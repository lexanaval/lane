package p000;

/* JADX INFO: renamed from: rv */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0664rv {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0849wv f31172a;

    /* JADX INFO: renamed from: b */
    public final EnumC0701sv f31173b;

    /* JADX INFO: renamed from: c */
    public final Integer f31174c;

    /* JADX INFO: renamed from: d */
    public final Integer f31175d;

    /* JADX INFO: renamed from: e */
    public final Long f31176e;

    /* JADX INFO: renamed from: f */
    public final Long f31177f;

    public C0664rv(InterfaceC0849wv interfaceC0849wv, EnumC0701sv enumC0701sv, Integer num, Integer num2, Long l, Long l2) {
        enumC0701sv.getClass();
        this.f31172a = interfaceC0849wv;
        this.f31173b = enumC0701sv;
        this.f31174c = num;
        this.f31175d = num2;
        this.f31176e = l;
        this.f31177f = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0664rv)) {
            return false;
        }
        C0664rv c0664rv = (C0664rv) obj;
        return this.f31172a.equals(c0664rv.f31172a) && this.f31173b == c0664rv.f31173b && z14.m12812k(this.f31174c, c0664rv.f31174c) && z14.m12812k(this.f31175d, c0664rv.f31175d) && z14.m12812k(this.f31176e, c0664rv.f31176e) && z14.m12812k(this.f31177f, c0664rv.f31177f);
    }

    public final int hashCode() {
        int iHashCode = (this.f31173b.hashCode() + (this.f31172a.hashCode() * 31)) * 31;
        Integer num = this.f31174c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f31175d;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.f31176e;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f31177f;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "ApiEndpointProbeObservation(result=" + this.f31172a + ", phase=" + this.f31173b + ", errorCode=" + this.f31174c + ", status=" + this.f31175d + ", receivedBytes=" + this.f31176e + ", totalBytes=" + this.f31177f + ")";
    }
}
