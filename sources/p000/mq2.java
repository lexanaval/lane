package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mq2 {

    /* JADX INFO: renamed from: a */
    public final s86 f22618a;

    /* JADX INFO: renamed from: b */
    public final r86 f22619b;

    static {
        byte b = r86.f30129c;
        List list = s86.f31793b;
    }

    public mq2(s86 s86Var, r86 r86Var) {
        this.f22618a = s86Var;
        this.f22619b = r86Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mq2)) {
            return false;
        }
        mq2 mq2Var = (mq2) obj;
        return this.f22618a.equals(mq2Var.f22618a) && z14.m12812k(this.f22619b, mq2Var.f22619b);
    }

    public final int hashCode() {
        int iHashCode = this.f22618a.f31794a.hashCode() * 31;
        r86 r86Var = this.f22619b;
        return iHashCode + (r86Var == null ? 0 : r86Var.hashCode());
    }

    public final String toString() {
        return "Selection(settings=" + this.f22618a + ", preset=" + this.f22619b + ")";
    }
}
