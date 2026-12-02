package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zr0 {

    /* JADX INFO: renamed from: a */
    public final db1 f43792a;

    /* JADX INFO: renamed from: b */
    public final se7 f43793b;

    /* JADX INFO: renamed from: c */
    public final C0961zw f43794c;

    /* JADX INFO: renamed from: d */
    public final mg8 f43795d;

    /* JADX INFO: renamed from: e */
    public final se7 f43796e;

    /* JADX INFO: renamed from: f */
    public xf8 f43797f;

    /* JADX INFO: renamed from: g */
    public String f43798g;

    public zr0(db1 db1Var, se7 se7Var, C0961zw c0961zw) {
        this.f43792a = db1Var;
        this.f43793b = se7Var;
        this.f43794c = c0961zw;
        mg8 mg8VarM51e = a25.m51e(new as0(127, null));
        this.f43795d = mg8VarM51e;
        this.f43796e = ni0.m7572t(mg8VarM51e);
        e65.m2776G(db1Var, null, null, new C0045b4(this, null, (byte) 8), 3);
    }

    /* JADX INFO: renamed from: a */
    public final void m13095a(String str, boolean z) {
        Object value;
        as0 as0Var;
        boolean z2;
        boolean z3;
        Object value2;
        t07 t07Var = (t07) this.f43793b.f32186i.getValue();
        mg8 mg8Var = this.f43795d;
        if (t07Var == null) {
            do {
                value2 = mg8Var.getValue();
            } while (!mg8Var.m7179k(value2, as0.m579a((as0) value2, null, null, false, false, false, jd4.m5641b(mc4.f21802nb, new Object[0]), 55)));
            return;
        }
        String str2 = ((as0) mg8Var.getValue()).f1582a;
        do {
            value = mg8Var.getValue();
            as0Var = (as0) value;
            if (str == null) {
                z3 = false;
                z2 = true;
            } else {
                z2 = false;
                z3 = true;
            }
        } while (!mg8Var.m7179k(value, as0.m579a(as0Var, null, null, z2, z3, false, null, 39)));
        this.f43797f = e65.m2776G(this.f43792a, null, null, new yr0(z, this, str2, str, t07Var, (nn1) null), 3);
    }

    /* JADX INFO: renamed from: b */
    public final void m13096b(String str, boolean z) {
        xf8 xf8Var = this.f43797f;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f43798g = null;
        as0 as0Var = new as0(126, str);
        mg8 mg8Var = this.f43795d;
        mg8Var.getClass();
        mg8Var.m7181m(null, as0Var);
        m13095a(null, z);
    }
}
