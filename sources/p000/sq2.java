package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class sq2 {
    public static final rq2 Companion = new rq2();

    /* JADX INFO: renamed from: c */
    public static final kf4[] f32727c = {null, o99.m7840K(hj4.f12910j, new xj2((byte) 6))};

    /* JADX INFO: renamed from: a */
    public final String f32728a;

    /* JADX INFO: renamed from: b */
    public final List f32729b;

    public /* synthetic */ sq2(int i, String str, List list) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, qq2.f29221a.mo24e());
            throw null;
        }
        this.f32728a = str;
        this.f32729b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sq2)) {
            return false;
        }
        sq2 sq2Var = (sq2) obj;
        return z14.m12812k(this.f32728a, sq2Var.f32728a) && z14.m12812k(this.f32729b, sq2Var.f32729b);
    }

    public final int hashCode() {
        String str = this.f32728a;
        return this.f32729b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "StoredSelection(presetName=" + this.f32728a + ", gainsDb=" + this.f32729b + ")";
    }

    public sq2(String str, ArrayList arrayList) {
        arrayList.getClass();
        this.f32728a = str;
        this.f32729b = arrayList;
    }
}
