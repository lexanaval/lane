package p000;

import java.util.List;

/* JADX INFO: renamed from: s7 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0677s7 {
    public static final C0640r7 Companion = new C0640r7();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f31711d;

    /* JADX INFO: renamed from: a */
    public final q56 f31712a;

    /* JADX INFO: renamed from: b */
    public final List f31713b;

    /* JADX INFO: renamed from: c */
    public final List f31714c;

    static {
        p56 p56Var = q56.Companion;
        C0450m3 c0450m3 = new C0450m3((byte) 13);
        hj4 hj4Var = hj4.f12910j;
        f31711d = new kf4[]{null, o99.m7840K(hj4Var, c0450m3), o99.m7840K(hj4Var, new C0450m3((byte) 14))};
    }

    public /* synthetic */ C0677s7(int i, q56 q56Var, List list, List list2) {
        this.f31712a = (i & 1) == 0 ? null : q56Var;
        int i2 = i & 2;
        wn2 wn2Var = wn2.f38991i;
        if (i2 == 0) {
            this.f31713b = wn2Var;
        } else {
            this.f31713b = list;
        }
        if ((i & 4) == 0) {
            this.f31714c = wn2Var;
        } else {
            this.f31714c = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0677s7)) {
            return false;
        }
        C0677s7 c0677s7 = (C0677s7) obj;
        return z14.m12812k(this.f31712a, c0677s7.f31712a) && z14.m12812k(this.f31713b, c0677s7.f31713b) && z14.m12812k(this.f31714c, c0677s7.f31714c);
    }

    public final int hashCode() {
        q56 q56Var = this.f31712a;
        return this.f31714c.hashCode() + wv8.m11682a((q56Var == null ? 0 : q56Var.hashCode()) * 31, 31, this.f31713b);
    }

    public final String toString() {
        return "ActivityPlaybackJournal(checkpoint=" + this.f31712a + ", terminals=" + this.f31713b + ", additionalCheckpoints=" + this.f31714c + ")";
    }

    public C0677s7(q56 q56Var, List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f31712a = q56Var;
        this.f31713b = list;
        this.f31714c = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0677s7(q56 q56Var, int i) {
        q56Var = (i & 1) != 0 ? null : q56Var;
        wn2 wn2Var = wn2.f38991i;
        this(q56Var, wn2Var, wn2Var);
    }
}
