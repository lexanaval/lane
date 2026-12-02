package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xz1 {
    public static final wz1 Companion = new wz1();

    /* JADX INFO: renamed from: a */
    public final String f41076a;

    /* JADX INFO: renamed from: b */
    public final String f41077b;

    public /* synthetic */ xz1(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.f41076a = "";
        } else {
            this.f41076a = str;
        }
        if ((i & 2) == 0) {
            this.f41077b = "";
        } else {
            this.f41077b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xz1)) {
            return false;
        }
        xz1 xz1Var = (xz1) obj;
        return z14.m12812k(this.f41076a, xz1Var.f41076a) && z14.m12812k(this.f41077b, xz1Var.f41077b);
    }

    public final int hashCode() {
        return this.f41077b.hashCode() + (this.f41076a.hashCode() * 31);
    }

    public final String toString() {
        return tc5.m10170m("DeezerAdditionalData(trackId=", this.f41076a, ", streamUrl=", this.f41077b, ")");
    }

    public xz1() {
        this.f41076a = "";
        this.f41077b = "";
    }
}
