package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class df7 {

    /* JADX INFO: renamed from: a */
    public final Context f6057a;

    /* JADX INFO: renamed from: b */
    public final zq3 f6058b;

    /* JADX INFO: renamed from: c */
    public final rp8 f6059c;

    /* JADX INFO: renamed from: d */
    public final rp8 f6060d;

    /* JADX INFO: renamed from: e */
    public final rp8 f6061e;

    /* JADX INFO: renamed from: f */
    public final ug1 f6062f;

    public df7(Context context, zq3 zq3Var, rp8 rp8Var, rp8 rp8Var2, rp8 rp8Var3, ug1 ug1Var) {
        this.f6057a = context;
        this.f6058b = zq3Var;
        this.f6059c = rp8Var;
        this.f6060d = rp8Var2;
        this.f6061e = rp8Var3;
        this.f6062f = ug1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof df7) {
            df7 df7Var = (df7) obj;
            if (z14.m12812k(this.f6057a, df7Var.f6057a) && this.f6058b.equals(df7Var.f6058b) && this.f6059c == df7Var.f6059c && this.f6060d == df7Var.f6060d && z14.m12812k(this.f6061e, df7Var.f6061e) && z14.m12812k(this.f6062f, df7Var.f6062f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f6062f.hashCode() + ((fr2.f9842j.hashCode() + ((this.f6061e.hashCode() + ((this.f6060d.hashCode() + ((this.f6059c.hashCode() + ((this.f6058b.hashCode() + (this.f6057a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
    }

    public final String toString() {
        return "Options(application=" + this.f6057a + ", defaults=" + this.f6058b + ", mainCoroutineContextLazy=" + this.f6059c + ", memoryCacheLazy=" + this.f6060d + ", diskCacheLazy=" + this.f6061e + ", eventListenerFactory=" + fr2.f9842j + ", componentRegistry=" + this.f6062f + ", logger=null)";
    }
}
