package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class qy6 {
    public static final py6 Companion = new py6();

    /* JADX INFO: renamed from: b */
    public static final kf4[] f29573b = {o99.m7840K(hj4.f12910j, new ct6((byte) 5))};

    /* JADX INFO: renamed from: a */
    public final List f29574a;

    public /* synthetic */ qy6(int i, List list) {
        if (1 == (i & 1)) {
            this.f29574a = list;
        } else {
            s85.m9651F(i, 1, oy6.f26489a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qy6) && z14.m12812k(this.f29574a, ((qy6) obj).f29574a);
    }

    public final int hashCode() {
        return this.f29574a.hashCode();
    }

    public final String toString() {
        return "PremiumGiftInbox(items=" + this.f29574a + ")";
    }
}
