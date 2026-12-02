package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hf0 extends hr1 {

    /* JADX INFO: renamed from: a */
    public final Context f12660a;

    /* JADX INFO: renamed from: b */
    public final ab1 f12661b;

    /* JADX INFO: renamed from: c */
    public final ab1 f12662c;

    /* JADX INFO: renamed from: d */
    public final String f12663d;

    public hf0(Context context, ab1 ab1Var, ab1 ab1Var2, String str) {
        if (context == null) {
            fr2.m3614m("Null applicationContext");
            throw null;
        }
        this.f12660a = context;
        if (ab1Var == null) {
            fr2.m3614m("Null wallClock");
            throw null;
        }
        this.f12661b = ab1Var;
        if (ab1Var2 == null) {
            fr2.m3614m("Null monotonicClock");
            throw null;
        }
        this.f12662c = ab1Var2;
        if (str != null) {
            this.f12663d = str;
        } else {
            fr2.m3614m("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hr1) {
            hf0 hf0Var = (hf0) ((hr1) obj);
            if (this.f12660a.equals(hf0Var.f12660a) && this.f12661b.equals(hf0Var.f12661b) && this.f12662c.equals(hf0Var.f12662c) && this.f12663d.equals(hf0Var.f12663d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f12660a.hashCode() ^ 1000003) * 1000003) ^ this.f12661b.hashCode()) * 1000003) ^ this.f12662c.hashCode()) * 1000003) ^ this.f12663d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f12660a);
        sb.append(", wallClock=");
        sb.append(this.f12661b);
        sb.append(", monotonicClock=");
        sb.append(this.f12662c);
        sb.append(", backendName=");
        return ov6.m8187o(sb, this.f12663d, "}");
    }
}
