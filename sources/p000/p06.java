package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class p06 implements t06 {
    public static final o06 Companion = new o06();

    /* JADX INFO: renamed from: a */
    public final iz7 f26555a;

    public /* synthetic */ p06(int i, iz7 iz7Var) {
        if (1 == (i & 1)) {
            this.f26555a = iz7Var;
        } else {
            s85.m9651F(i, 1, n06.f23088a.mo24e());
            throw null;
        }
    }

    @Override // p000.t06
    /* JADX INFO: renamed from: a */
    public final long mo7031a() {
        Long l = this.f26555a.f15441g;
        if (l != null) {
            return l.longValue();
        }
        fr2.m3618q("Required value was null.");
        return 0L;
    }

    @Override // p000.t06
    /* JADX INFO: renamed from: b */
    public final String mo7032b() {
        String str = this.f26555a.f15439e;
        if (str != null) {
            return str;
        }
        fr2.m3618q("Required value was null.");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p06) && z14.m12812k(this.f26555a, ((p06) obj).f26555a);
    }

    public final int hashCode() {
        return this.f26555a.hashCode();
    }

    public final String toString() {
        return "SearchClick(click=" + this.f26555a + ")";
    }

    public p06(iz7 iz7Var) {
        this.f26555a = iz7Var;
    }
}
