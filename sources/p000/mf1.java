package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mf1 {

    /* JADX INFO: renamed from: a */
    public final Object f22131a;

    /* JADX INFO: renamed from: b */
    public final j61 f22132b;

    /* JADX INFO: renamed from: c */
    public final n83 f22133c;

    /* JADX INFO: renamed from: d */
    public final Object f22134d;

    /* JADX INFO: renamed from: e */
    public final Throwable f22135e;

    public /* synthetic */ mf1(Object obj, j61 j61Var, n83 n83Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : j61Var, (i & 4) != 0 ? null : n83Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX INFO: renamed from: a */
    public static mf1 m7169a(mf1 mf1Var, j61 j61Var, CancellationException cancellationException, int i) {
        Object obj = mf1Var.f22131a;
        if ((i & 2) != 0) {
            j61Var = mf1Var.f22132b;
        }
        j61 j61Var2 = j61Var;
        n83 n83Var = mf1Var.f22133c;
        Object obj2 = mf1Var.f22134d;
        Throwable th = cancellationException;
        if ((i & 16) != 0) {
            th = mf1Var.f22135e;
        }
        return new mf1(obj, j61Var2, n83Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf1)) {
            return false;
        }
        mf1 mf1Var = (mf1) obj;
        return z14.m12812k(this.f22131a, mf1Var.f22131a) && z14.m12812k(this.f22132b, mf1Var.f22132b) && z14.m12812k(this.f22133c, mf1Var.f22133c) && z14.m12812k(this.f22134d, mf1Var.f22134d) && z14.m12812k(this.f22135e, mf1Var.f22135e);
    }

    public final int hashCode() {
        Object obj = this.f22131a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        j61 j61Var = this.f22132b;
        int iHashCode2 = (iHashCode + (j61Var == null ? 0 : j61Var.hashCode())) * 31;
        n83 n83Var = this.f22133c;
        int iHashCode3 = (iHashCode2 + (n83Var == null ? 0 : n83Var.hashCode())) * 31;
        Object obj2 = this.f22134d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f22135e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f22131a + ", cancelHandler=" + this.f22132b + ", onCancellation=" + this.f22133c + ", idempotentResume=" + this.f22134d + ", cancelCause=" + this.f22135e + ')';
    }

    public mf1(Object obj, j61 j61Var, n83 n83Var, Object obj2, Throwable th) {
        this.f22131a = obj;
        this.f22132b = j61Var;
        this.f22133c = n83Var;
        this.f22134d = obj2;
        this.f22135e = th;
    }
}
