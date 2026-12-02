package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class be6 {

    /* JADX INFO: renamed from: c */
    public static final be6 f2556c = new be6(false, false);

    /* JADX INFO: renamed from: d */
    public static final String f2557d;

    /* JADX INFO: renamed from: e */
    public static final String f2558e;

    /* JADX INFO: renamed from: a */
    public final boolean f2559a;

    /* JADX INFO: renamed from: b */
    public final boolean f2560b;

    static {
        String str = fh9.f9454a;
        f2557d = "0";
        f2558e = "1";
    }

    public be6(boolean z, boolean z2) {
        this.f2559a = z;
        this.f2560b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be6)) {
            return false;
        }
        be6 be6Var = (be6) obj;
        return this.f2559a == be6Var.f2559a && this.f2560b == be6Var.f2560b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f2559a), Boolean.valueOf(this.f2560b));
    }
}
