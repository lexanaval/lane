package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ll5 extends r48 {
    public static final kl5 Companion = new kl5();

    /* JADX INFO: renamed from: b */
    public static final kf4[] f20013b;

    /* JADX INFO: renamed from: a */
    public final AbstractC0704sy f20014a;

    static {
        C0667ry c0667ry = AbstractC0704sy.Companion;
        f20013b = new kf4[]{o99.m7840K(hj4.f12910j, new ci5((byte) 4))};
    }

    public ll5(int i, AbstractC0704sy abstractC0704sy) {
        if (1 == (i & 1)) {
            this.f20014a = abstractC0704sy;
        } else {
            s85.m9651F(i, 1, jl5.f16399a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ll5) && z14.m12812k(this.f20014a, ((ll5) obj).f20014a);
    }

    public final int hashCode() {
        return this.f20014a.hashCode();
    }

    public final String toString() {
        return "NewNotificationEvent(notification=" + this.f20014a + ")";
    }
}
