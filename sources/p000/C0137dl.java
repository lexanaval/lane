package p000;

import android.content.Context;

/* JADX INFO: renamed from: dl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0137dl {

    /* JADX INFO: renamed from: a */
    public final Context f6305a;

    /* JADX INFO: renamed from: b */
    public final e42 f6306b;

    /* JADX INFO: renamed from: c */
    public final long f6307c;

    /* JADX INFO: renamed from: d */
    public final iw5 f6308d;

    public C0137dl(Context context, e42 e42Var, long j, iw5 iw5Var) {
        this.f6305a = context;
        this.f6306b = e42Var;
        this.f6307c = j;
        this.f6308d = iw5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0137dl.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        C0137dl c0137dl = (C0137dl) obj;
        if (!z14.m12812k(this.f6305a, c0137dl.f6305a) || !z14.m12812k(this.f6306b, c0137dl.f6306b)) {
            return false;
        }
        long j = c0137dl.f6307c;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f6307c, j) && this.f6308d.equals(c0137dl.f6308d);
    }

    public final int hashCode() {
        int iHashCode = (this.f6306b.hashCode() + (this.f6305a.hashCode() * 31)) * 31;
        int i = bc1.f2456j;
        return this.f6308d.hashCode() + tc5.m10161d(iHashCode, 31, this.f6307c);
    }
}
