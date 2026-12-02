package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class of0 {

    /* JADX INFO: renamed from: a */
    public final String f25286a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f25287b;

    public of0(String str, ArrayList arrayList) {
        if (str == null) {
            fr2.m3614m("Null userAgent");
            throw null;
        }
        this.f25286a = str;
        this.f25287b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof of0)) {
            return false;
        }
        of0 of0Var = (of0) obj;
        return this.f25286a.equals(of0Var.f25286a) && this.f25287b.equals(of0Var.f25287b);
    }

    public final int hashCode() {
        return ((this.f25286a.hashCode() ^ 1000003) * 1000003) ^ this.f25287b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f25286a + ", usedDates=" + this.f25287b + "}";
    }
}
