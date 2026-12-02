package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mi7 {

    /* JADX INFO: renamed from: a */
    public final db1 f22276a;

    /* JADX INFO: renamed from: b */
    public final tz6 f22277b;

    /* JADX INFO: renamed from: c */
    public final zh6 f22278c;

    /* JADX INFO: renamed from: d */
    public final C0887xw f22279d;

    /* JADX INFO: renamed from: e */
    public final k77 f22280e;

    /* JADX INFO: renamed from: f */
    public final k77 f22281f;

    /* JADX INFO: renamed from: g */
    public final mg8 f22282g;

    /* JADX INFO: renamed from: h */
    public final se7 f22283h;

    /* JADX INFO: renamed from: i */
    public ki7 f22284i;

    /* JADX INFO: renamed from: j */
    public xf8 f22285j;

    /* JADX INFO: renamed from: k */
    public xf8 f22286k;

    /* JADX INFO: renamed from: l */
    public xf8 f22287l;

    /* JADX INFO: renamed from: m */
    public long f22288m;

    /* JADX INFO: renamed from: n */
    public long f22289n;

    public mi7(db1 db1Var, tz6 tz6Var, zh6 zh6Var, C0887xw c0887xw, k77 k77Var, k77 k77Var2) {
        this.f22276a = db1Var;
        this.f22277b = tz6Var;
        this.f22278c = zh6Var;
        this.f22279d = c0887xw;
        this.f22280e = k77Var;
        this.f22281f = k77Var2;
        mg8 mg8VarM51e = a25.m51e(new ni7(1023, null));
        this.f22282g = mg8VarM51e;
        this.f22283h = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7192a(ki7 ki7Var) {
        if (z14.m12812k(m7193b(), ki7Var) && z14.m12812k(this.f22284i, ki7Var)) {
            return true;
        }
        if (!z14.m12812k(this.f22284i, ki7Var)) {
            return false;
        }
        m7196e();
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final ki7 m7193b() {
        String strM5004m = this.f22280e.f17399j.m5004m();
        if (strM5004m != null) {
            return new ki7(((Number) this.f22281f.mo240b()).longValue(), strM5004m);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m7194c() {
        this.f22288m++;
        this.f22289n++;
        xf8 xf8Var = this.f22285j;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f22286k;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        xf8 xf8Var3 = this.f22287l;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7195d(y73 y73Var) {
        mg8 mg8Var;
        Object value;
        ni7 ni7VarM7579a;
        ki7 ki7Var = this.f22284i;
        if (ki7Var == null || !m7192a(ki7Var)) {
            return;
        }
        do {
            mg8Var = this.f22282g;
            value = mg8Var.getValue();
            ni7VarM7579a = (ni7) value;
            if (!ni7VarM7579a.f23886b && !ni7VarM7579a.f23885a && ni7VarM7579a.f23887c != null) {
                ni7VarM7579a = ni7.m7579a(ni7VarM7579a, false, null, (ci7) y73Var.mo37c(ni7VarM7579a.f23888d), null, false, null, null, null, false, 247);
            }
        } while (!mg8Var.m7179k(value, ni7VarM7579a));
    }

    /* JADX INFO: renamed from: e */
    public final void m7196e() {
        m7194c();
        this.f22284i = null;
        this.f22282g.m7181m(null, new ni7(894, jd4.m5641b(mc4.f21410Nb, new Object[0])));
    }

    /* JADX INFO: renamed from: f */
    public final void m7197f(ki7 ki7Var) {
        mg8 mg8Var;
        Object value;
        xf8 xf8Var = this.f22286k;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        long j = this.f22289n + 1;
        this.f22289n = j;
        do {
            mg8Var = this.f22282g;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, ni7.m7579a((ni7) value, false, null, null, null, true, null, null, null, false, 927)));
        this.f22286k = e65.m2776G(this.f22276a, null, null, new li7(this, ki7Var, j, null, (byte) 1), 3);
    }
}
