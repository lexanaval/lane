package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hp3 {

    /* JADX INFO: renamed from: a */
    public Long f13156a = 0L;

    /* JADX INFO: renamed from: b */
    public Long f13157b = 0L;

    /* JADX INFO: renamed from: c */
    public Long f13158c = 0L;

    static {
        fk7.m3566a(hp3.class);
        try {
            fk7.m3568c(hp3.class);
        } catch (Throwable unused) {
        }
        if (nl8.m7654p0("TimeoutConfiguration")) {
            fr2.m3618q("Name can't be blank");
        }
    }

    public hp3() {
        m4654c(null);
        m4653b(null);
        m4655d(null);
    }

    /* JADX INFO: renamed from: a */
    public static void m4652a(Long l) {
        if (l == null || l.longValue() > 0) {
            return;
        }
        fr2.m3618q("Only positive timeout values are allowed, for infinite timeout use HttpTimeoutConfig.INFINITE_TIMEOUT_MS");
    }

    /* JADX INFO: renamed from: b */
    public final void m4653b(Long l) {
        m4652a(l);
        this.f13157b = l;
    }

    /* JADX INFO: renamed from: c */
    public final void m4654c(Long l) {
        m4652a(l);
        this.f13156a = l;
    }

    /* JADX INFO: renamed from: d */
    public final void m4655d(Long l) {
        m4652a(l);
        this.f13158c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hp3.class != obj.getClass()) {
            return false;
        }
        hp3 hp3Var = (hp3) obj;
        return z14.m12812k(this.f13156a, hp3Var.f13156a) && z14.m12812k(this.f13157b, hp3Var.f13157b) && z14.m12812k(this.f13158c, hp3Var.f13158c);
    }

    public final int hashCode() {
        Long l = this.f13156a;
        int iHashCode = (l != null ? Long.hashCode(l.longValue()) : 0) * 31;
        Long l2 = this.f13157b;
        int iHashCode2 = (iHashCode + (l2 != null ? Long.hashCode(l2.longValue()) : 0)) * 31;
        Long l3 = this.f13158c;
        return iHashCode2 + (l3 != null ? Long.hashCode(l3.longValue()) : 0);
    }
}
