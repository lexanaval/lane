package p000;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ei5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f7753a;

    /* JADX INFO: renamed from: b */
    public final qi5 f7754b;

    /* JADX INFO: renamed from: c */
    public final Bundle f7755c;

    /* JADX INFO: renamed from: d */
    public en4 f7756d;

    /* JADX INFO: renamed from: e */
    public final ji5 f7757e;

    /* JADX INFO: renamed from: f */
    public final String f7758f;

    /* JADX INFO: renamed from: g */
    public final Bundle f7759g;

    /* JADX INFO: renamed from: h */
    public final dz3 f7760h;

    /* JADX INFO: renamed from: i */
    public boolean f7761i;

    /* JADX INFO: renamed from: j */
    public final qn4 f7762j;

    /* JADX INFO: renamed from: k */
    public en4 f7763k;

    /* JADX INFO: renamed from: l */
    public final rp8 f7764l;

    public ei5(bi5 bi5Var) {
        this.f7753a = bi5Var;
        this.f7754b = bi5Var.f2691j;
        this.f7755c = bi5Var.f2692k;
        this.f7756d = bi5Var.f2693l;
        this.f7757e = bi5Var.f2694m;
        this.f7758f = bi5Var.f2695n;
        this.f7759g = bi5Var.f2696o;
        this.f7760h = new dz3(new j45(bi5Var, new mw7(bi5Var, (byte) 0)));
        rp8 rp8Var = new rp8(new xr4((byte) 29));
        this.f7762j = new qn4(bi5Var, true);
        this.f7763k = en4.f8024j;
        this.f7764l = new rp8(new ci5((byte) 0));
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m2931a() {
        Bundle bundle = this.f7755c;
        if (bundle == null) {
            return null;
        }
        Bundle bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
        bundleM2493l.putAll(bundle);
        return bundleM2493l;
    }

    /* JADX INFO: renamed from: b */
    public final void m2932b() {
        if (!this.f7761i) {
            dz3 dz3Var = this.f7760h;
            dz3Var.m2709w();
            this.f7761i = true;
            if (this.f7757e != null) {
                ds7.m2504w(this.f7753a);
            }
            dz3Var.m2710x(this.f7759g);
        }
        int iOrdinal = this.f7756d.ordinal();
        int iOrdinal2 = this.f7763k.ordinal();
        qn4 qn4Var = this.f7762j;
        if (iOrdinal < iOrdinal2) {
            qn4Var.m8806g(this.f7756d);
        } else {
            qn4Var.m8806g(this.f7763k);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(fk7.m3566a(bi5.class).m8338d());
        sb.append("(" + this.f7758f + ')');
        sb.append(" destination=");
        sb.append(this.f7754b);
        return sb.toString();
    }
}
