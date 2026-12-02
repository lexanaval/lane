package p000;

import java.util.List;

/* JADX INFO: renamed from: l5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0415l5 {
    public static final C0378k5 Companion = new C0378k5();

    /* JADX INFO: renamed from: e */
    public static final kf4[] f19138e;

    /* JADX INFO: renamed from: a */
    public final List f19139a;

    /* JADX INFO: renamed from: b */
    public final List f19140b;

    /* JADX INFO: renamed from: c */
    public final List f19141c;

    /* JADX INFO: renamed from: d */
    public final long f19142d;

    static {
        C0450m3 c0450m3 = new C0450m3((byte) 5);
        hj4 hj4Var = hj4.f12910j;
        f19138e = new kf4[]{o99.m7840K(hj4Var, c0450m3), o99.m7840K(hj4Var, new C0450m3((byte) 6)), o99.m7840K(hj4Var, new C0450m3((byte) 7)), null};
    }

    public /* synthetic */ C0415l5(int i, List list, List list2, List list3, long j) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, C0340j5.f15703a.mo24e());
            throw null;
        }
        this.f19139a = list;
        this.f19140b = list2;
        this.f19141c = list3;
        this.f19142d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0415l5)) {
            return false;
        }
        C0415l5 c0415l5 = (C0415l5) obj;
        return z14.m12812k(this.f19139a, c0415l5.f19139a) && z14.m12812k(this.f19140b, c0415l5.f19140b) && z14.m12812k(this.f19141c, c0415l5.f19141c) && this.f19142d == c0415l5.f19142d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f19142d) + wv8.m11682a(wv8.m11682a(this.f19139a.hashCode() * 31, 31, this.f19140b), 31, this.f19141c);
    }

    public final String toString() {
        return "ActivityBatchResponse(acceptedEventIds=" + this.f19139a + ", duplicateEventIds=" + this.f19140b + ", rejectedEvents=" + this.f19141c + ", serverTime=" + this.f19142d + ")";
    }
}
