package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: i5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0305i5 {
    public static final C0268h5 Companion = new C0268h5();

    /* JADX INFO: renamed from: b */
    public static final kf4[] f13772b = {o99.m7840K(hj4.f12910j, new C0450m3((byte) 4))};

    /* JADX INFO: renamed from: a */
    public final List f13773a;

    public /* synthetic */ C0305i5(int i, List list) {
        if (1 == (i & 1)) {
            this.f13773a = list;
        } else {
            s85.m9651F(i, 1, C0231g5.f10502a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0305i5) && z14.m12812k(this.f13773a, ((C0305i5) obj).f13773a);
    }

    public final int hashCode() {
        return this.f13773a.hashCode();
    }

    public final String toString() {
        return "ActivityBatchRequest(events=" + this.f13773a + ")";
    }

    public C0305i5(ArrayList arrayList) {
        this.f13773a = arrayList;
    }
}
