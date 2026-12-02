package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class bn8 {
    public static final an8 Companion = new an8();

    /* JADX INFO: renamed from: b */
    public static final kf4[] f2979b = {o99.m7840K(hj4.f12910j, new sk8((byte) 8))};

    /* JADX INFO: renamed from: a */
    public final List f2980a;

    public /* synthetic */ bn8(int i, List list) {
        if (1 == (i & 1)) {
            this.f2980a = list;
        } else {
            s85.m9651F(i, 1, zm8.f43602a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bn8) && z14.m12812k(this.f2980a, ((bn8) obj).f2980a);
    }

    public final int hashCode() {
        return this.f2980a.hashCode();
    }

    public final String toString() {
        return "SubmitOnboardingRequest(artistIds=" + this.f2980a + ")";
    }

    public bn8(List list) {
        list.getClass();
        this.f2980a = list;
    }
}
