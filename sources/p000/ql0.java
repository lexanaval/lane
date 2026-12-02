package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ql0 {
    public static final pl0 Companion = new pl0();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f28931c = {o99.m7840K(hj4.f12910j, new u50((byte) 24)), null};

    /* JADX INFO: renamed from: a */
    public final List f28932a;

    /* JADX INFO: renamed from: b */
    public final String f28933b;

    public /* synthetic */ ql0(int i, String str, List list) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, ol0.f25828a.mo24e());
            throw null;
        }
        this.f28932a = list;
        if ((i & 2) == 0) {
            this.f28933b = null;
        } else {
            this.f28933b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ql0)) {
            return false;
        }
        ql0 ql0Var = (ql0) obj;
        return z14.m12812k(this.f28932a, ql0Var.f28932a) && z14.m12812k(this.f28933b, ql0Var.f28933b);
    }

    public final int hashCode() {
        int iHashCode = this.f28932a.hashCode() * 31;
        String str = this.f28933b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "BadgeCatalogCollectionPage(items=" + this.f28932a + ", nextCursor=" + this.f28933b + ")";
    }
}
