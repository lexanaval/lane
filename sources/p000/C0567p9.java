package p000;

import java.io.Serializable;

/* JADX INFO: renamed from: p9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class C0567p9 implements w83, Serializable {

    /* JADX INFO: renamed from: i */
    public final Object f26959i;

    /* JADX INFO: renamed from: j */
    public final Class f26960j;

    /* JADX INFO: renamed from: k */
    public final String f26961k;

    /* JADX INFO: renamed from: l */
    public final String f26962l;

    /* JADX INFO: renamed from: m */
    public final boolean f26963m = false;

    /* JADX INFO: renamed from: n */
    public final byte f26964n;

    /* JADX INFO: renamed from: o */
    public final int f26965o;

    /* JADX WARN: Multi-variable type inference failed */
    public C0567p9(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.f26959i = obj;
        this.f26960j = cls;
        this.f26961k = str;
        this.f26962l = str2;
        this.f26964n = i;
        this.f26965o = i2 >> 1;
    }

    @Override // p000.w83
    /* JADX INFO: renamed from: d */
    public final int mo7280d() {
        return this.f26964n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0567p9)) {
            return false;
        }
        C0567p9 c0567p9 = (C0567p9) obj;
        return this.f26963m == c0567p9.f26963m && this.f26964n == c0567p9.f26964n && this.f26965o == c0567p9.f26965o && z14.m12812k(this.f26959i, c0567p9.f26959i) && this.f26960j.equals(c0567p9.f26960j) && this.f26961k.equals(c0567p9.f26961k) && this.f26962l.equals(c0567p9.f26962l);
    }

    public final int hashCode() {
        Object obj = this.f26959i;
        return ((((wv8.m11684c(wv8.m11684c((this.f26960j.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31, this.f26961k, 31), this.f26962l, 31) + (this.f26963m ? 1231 : 1237)) * 31) + this.f26964n) * 31) + this.f26965o;
    }

    public final String toString() {
        fk7.f9542a.getClass();
        return gk7.m4130a(this);
    }
}
