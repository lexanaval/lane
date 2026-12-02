package p000;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s03 {

    /* JADX INFO: renamed from: a */
    public String f31380a;

    /* JADX INFO: renamed from: b */
    public String f31381b;

    /* JADX INFO: renamed from: c */
    public List f31382c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s03)) {
            return false;
        }
        s03 s03Var = (s03) obj;
        return Objects.equals(this.f31380a, s03Var.f31380a) && Objects.equals(this.f31381b, s03Var.f31381b) && Objects.equals(this.f31382c, s03Var.f31382c);
    }

    public final int hashCode() {
        return Objects.hash(this.f31380a, this.f31381b, this.f31382c);
    }
}
