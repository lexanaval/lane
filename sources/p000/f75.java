package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f75 implements n55 {

    /* JADX INFO: renamed from: i */
    public final i75 f8934i;

    public f75(i75 i75Var) {
        this.f8934i = i75Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != f75.class) {
            return false;
        }
        return Objects.equals(this.f8934i, ((f75) obj).f8934i);
    }

    public final int hashCode() {
        return Objects.hash(this.f8934i);
    }
}
