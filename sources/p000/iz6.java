package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class iz6 extends r48 {
    public static final hz6 Companion = new hz6();

    /* JADX INFO: renamed from: a */
    public final String f15434a;

    public iz6(int i, String str) {
        if (1 == (i & 1)) {
            this.f15434a = str;
        } else {
            s85.m9651F(i, 1, gz6.f11977a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iz6) && z14.m12812k(this.f15434a, ((iz6) obj).f15434a);
    }

    public final int hashCode() {
        return this.f15434a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("PremiumGiftReceivedEvent(giftId=", this.f15434a, ")");
    }
}
