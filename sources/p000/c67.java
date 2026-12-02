package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class c67 {
    public static final b67 Companion = new b67();

    /* JADX INFO: renamed from: e */
    public static final kf4[] f3769e = {null, o99.m7840K(hj4.f12910j, new ct6((byte) 20)), null, null};

    /* JADX INFO: renamed from: a */
    public final ch0 f3770a;

    /* JADX INFO: renamed from: b */
    public final List f3771b;

    /* JADX INFO: renamed from: c */
    public final long f3772c;

    /* JADX INFO: renamed from: d */
    public final String f3773d;

    public /* synthetic */ c67(int i, ch0 ch0Var, List list, long j, String str) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, a67.f262a.mo24e());
            throw null;
        }
        this.f3770a = ch0Var;
        this.f3771b = list;
        this.f3772c = j;
        this.f3773d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c67)) {
            return false;
        }
        c67 c67Var = (c67) obj;
        return z14.m12812k(this.f3770a, c67Var.f3770a) && z14.m12812k(this.f3771b, c67Var.f3771b) && this.f3772c == c67Var.f3772c && z14.m12812k(this.f3773d, c67Var.f3773d);
    }

    public final int hashCode() {
        return this.f3773d.hashCode() + tc5.m10161d(wv8.m11682a(this.f3770a.hashCode() * 31, 31, this.f3771b), 31, this.f3772c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfileAppearanceUpdateRequest(frame=");
        sb.append(this.f3770a);
        sb.append(", slots=");
        sb.append(this.f3771b);
        sb.append(", expectedRevision=");
        tc5.m10181x(sb, this.f3772c, ", requestId=", this.f3773d);
        sb.append(")");
        return sb.toString();
    }

    public c67(ch0 ch0Var, ArrayList arrayList, long j, String str) {
        ch0Var.getClass();
        this.f3770a = ch0Var;
        this.f3771b = arrayList;
        this.f3772c = j;
        this.f3773d = str;
    }
}
