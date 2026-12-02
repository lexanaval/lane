package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class jk7 {
    public static final ik7 Companion = new ik7();

    /* JADX INFO: renamed from: a */
    public final int f16376a;

    public /* synthetic */ jk7(int i, int i2) {
        if (1 == (i & 1)) {
            this.f16376a = i2;
        } else {
            s85.m9651F(i, 1, hk7.f12952a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jk7) && this.f16376a == ((jk7) obj).f16376a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16376a);
    }

    public final String toString() {
        return tc5.m10168k(this.f16376a, "RefreshRecoveryCapability(version=", ")");
    }

    public jk7() {
        this.f16376a = 2;
    }
}
