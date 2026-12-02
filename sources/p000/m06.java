package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class m06 implements t06 {
    public static final l06 Companion = new l06();

    /* JADX INFO: renamed from: b */
    public static final kf4[] f20642b = {o99.m7840K(hj4.f12910j, new ci5((byte) 10))};

    /* JADX INFO: renamed from: a */
    public final fe9 f20643a;

    public /* synthetic */ m06(int i, fe9 fe9Var) {
        if (1 == (i & 1)) {
            this.f20643a = fe9Var;
        } else {
            s85.m9651F(i, 1, k06.f17113a.mo24e());
            throw null;
        }
    }

    @Override // p000.t06
    /* JADX INFO: renamed from: a */
    public final long mo7031a() {
        return this.f20643a.mo3485a();
    }

    @Override // p000.t06
    /* JADX INFO: renamed from: b */
    public final String mo7032b() {
        return this.f20643a.mo3486b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m06) && z14.m12812k(this.f20643a, ((m06) obj).f20643a);
    }

    public final int hashCode() {
        return this.f20643a.hashCode();
    }

    public final String toString() {
        return "Event(event=" + this.f20643a + ")";
    }

    public m06(fe9 fe9Var) {
        fe9Var.getClass();
        this.f20643a = fe9Var;
    }
}
