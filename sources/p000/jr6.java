package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jr6 implements nr6 {

    /* JADX INFO: renamed from: i */
    public final String f16706i;

    /* JADX INFO: renamed from: j */
    public final ul6 f16707j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f16708k;

    static {
        tl6 tl6Var = ul6.Companion;
    }

    public jr6(String str, ul6 ul6Var, ArrayList arrayList) {
        str.getClass();
        ul6Var.getClass();
        this.f16706i = str;
        this.f16707j = ul6Var;
        this.f16708k = arrayList;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: a */
    public final List mo4699a() {
        return this.f16708k;
    }

    @Override // p000.nr6
    /* JADX INFO: renamed from: b */
    public final ul6 mo4700b() {
        return this.f16707j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jr6)) {
            return false;
        }
        jr6 jr6Var = (jr6) obj;
        return z14.m12812k(this.f16706i, jr6Var.f16706i) && z14.m12812k(this.f16707j, jr6Var.f16707j) && this.f16708k.equals(jr6Var.f16708k);
    }

    public final int hashCode() {
        return this.f16708k.hashCode() + ((this.f16707j.hashCode() + (this.f16706i.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "MissingTrack(trackId=" + this.f16706i + ", confirmedOrder=" + this.f16707j + ", remainingOperations=" + this.f16708k + ")";
    }
}
