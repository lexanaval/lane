package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ts3 {
    public static final ss3 Companion = new ss3();

    /* JADX INFO: renamed from: a */
    public final String f34597a;

    public /* synthetic */ ts3(int i, String str) {
        if ((i & 1) == 0) {
            this.f34597a = null;
        } else {
            this.f34597a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ts3) && z14.m12812k(this.f34597a, ((ts3) obj).f34597a);
    }

    public final int hashCode() {
        String str = this.f34597a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("ImportApiError(code=", this.f34597a, ")");
    }
}
