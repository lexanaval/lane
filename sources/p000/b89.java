package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b89 {

    /* JADX INFO: renamed from: a */
    public final iv0 f2274a;

    /* JADX INFO: renamed from: b */
    public final b89 f2275b;

    /* JADX INFO: renamed from: c */
    public final String f2276c;

    /* JADX INFO: renamed from: d */
    public final ky5 f2277d;

    /* JADX INFO: renamed from: f */
    public final ky5 f2279f;

    /* JADX INFO: renamed from: i */
    public final ky5 f2282i;

    /* JADX INFO: renamed from: j */
    public final de8 f2283j;

    /* JADX INFO: renamed from: k */
    public final de8 f2284k;

    /* JADX INFO: renamed from: l */
    public final ky5 f2285l;

    /* JADX INFO: renamed from: m */
    public final q42 f2286m;

    /* JADX INFO: renamed from: e */
    public final ky5 f2278e = i15.m4847q(null);

    /* JADX INFO: renamed from: g */
    public final iy5 f2280g = new iy5(0);

    /* JADX INFO: renamed from: h */
    public final iy5 f2281h = new iy5(Long.MIN_VALUE);

    public b89(iv0 iv0Var, b89 b89Var, String str) {
        this.f2274a = iv0Var;
        this.f2275b = b89Var;
        this.f2276c = str;
        this.f2277d = i15.m4847q(iv0Var.mo5295h1());
        this.f2279f = i15.m4847q(new x79(iv0Var.mo5295h1(), iv0Var.mo5295h1()));
        Boolean bool = Boolean.FALSE;
        this.f2282i = i15.m4847q(bool);
        this.f2283j = new de8();
        this.f2284k = new de8();
        this.f2285l = i15.m4847q(bool);
        this.f2286m = ae8.m271b(new s79(this, (byte) 1));
        iv0Var.mo5280C1(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m956a(Object obj, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(obj) : k93Var.m6074h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(this) ? 32 : 16;
        }
        if (!k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            k93Var.m6056W();
        } else if (m963h()) {
            k93Var.m6065c0(467722849);
            k93Var.m6090p(false);
        } else {
            k93Var.m6065c0(466062241);
            m973r(obj);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z || objM6051Q == c0769up) {
                objM6051Q = ae8.m271b(new s79(this, (byte) 0));
                k93Var.m6083l0(objM6051Q);
            }
            if (((Boolean) ((jg8) objM6051Q).getValue()).booleanValue()) {
                k93Var.m6065c0(466470356);
                Object objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = ni0.m7578z(k93Var);
                    k93Var.m6083l0(objM6051Q2);
                }
                zo1 zo1Var = (zo1) objM6051Q2;
                boolean zM6074h = k93Var.m6074h(zo1Var) | (i3 == 32);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6074h || objM6051Q3 == c0769up) {
                    objM6051Q3 = new xw7(zo1Var, this, (byte) 18);
                    k93Var.m6083l0(objM6051Q3);
                }
                ni0.m7547f(zo1Var, this, (y73) objM6051Q3, k93Var);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(467712929);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(false);
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(this, obj, i, (byte) 22);
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m957b() {
        de8 de8Var = this.f2283j;
        int size = de8Var.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((y79) de8Var.get(i)).f41492t.m5328h());
        }
        de8 de8Var2 = this.f2284k;
        int size2 = de8Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((b89) de8Var2.get(i2)).m957b());
        }
        return jMax;
    }

    /* JADX INFO: renamed from: c */
    public final void m958c() {
        de8 de8Var = this.f2283j;
        int size = de8Var.size();
        for (int i = 0; i < size; i++) {
            y79 y79Var = (y79) de8Var.get(i);
            y79Var.f41486n = null;
            y79Var.f41485m = null;
            y79Var.f41489q = false;
        }
        de8 de8Var2 = this.f2284k;
        int size2 = de8Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((b89) de8Var2.get(i2)).m958c();
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m959d() {
        de8 de8Var = this.f2283j;
        int size = de8Var.size();
        for (int i = 0; i < size; i++) {
            if (((y79) de8Var.get(i)).f41485m != null) {
                return true;
            }
        }
        de8 de8Var2 = this.f2284k;
        int size2 = de8Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((b89) de8Var2.get(i2)).m959d()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final long m960e() {
        b89 b89Var = this.f2275b;
        return b89Var != null ? b89Var.m960e() : this.f2280g.m5328h();
    }

    /* JADX INFO: renamed from: f */
    public final w79 m961f() {
        return (w79) this.f2279f.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m962g() {
        return this.f2281h.m5328h() != Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m963h() {
        return ((Boolean) this.f2285l.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public final void m964i(long j, boolean z) {
        iy5 iy5Var = this.f2281h;
        long jM5328h = iy5Var.m5328h();
        iv0 iv0Var = this.f2274a;
        if (jM5328h == Long.MIN_VALUE) {
            iy5Var.m5329i(j);
            ((ky5) iv0Var.f15247i).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((ky5) iv0Var.f15247i).getValue()).booleanValue()) {
            ((ky5) iv0Var.f15247i).setValue(Boolean.TRUE);
        }
        m971p(false);
        de8 de8Var = this.f2283j;
        int size = de8Var.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            y79 y79Var = (y79) de8Var.get(i);
            ky5 ky5Var = y79Var.f41487o;
            ky5 ky5Var2 = y79Var.f41487o;
            if (!((Boolean) ky5Var.getValue()).booleanValue()) {
                long jMo5902b = z ? y79Var.m12496a().mo5902b() : j;
                y79Var.m12498e(y79Var.m12496a().mo5905f(jMo5902b));
                y79Var.f41491s = y79Var.m12496a().mo5904d(jMo5902b);
                if (y79Var.m12496a().m13099e(jMo5902b)) {
                    ky5Var2.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) ky5Var2.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        de8 de8Var2 = this.f2284k;
        int size2 = de8Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            b89 b89Var = (b89) de8Var2.get(i2);
            ky5 ky5Var3 = b89Var.f2277d;
            iv0 iv0Var2 = b89Var.f2274a;
            if (!z14.m12812k(ky5Var3.getValue(), iv0Var2.mo5295h1())) {
                b89Var.m964i(j, z);
            }
            if (!z14.m12812k(b89Var.f2277d.getValue(), iv0Var2.mo5295h1())) {
                z2 = false;
            }
        }
        if (z2) {
            m965j();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m965j() {
        this.f2281h.m5329i(Long.MIN_VALUE);
        iv0 iv0Var = this.f2274a;
        if (iv0Var instanceof jf5) {
            iv0Var.mo5314z1(this.f2277d.getValue());
        }
        m970o(0L);
        ((ky5) iv0Var.f15247i).setValue(Boolean.FALSE);
        de8 de8Var = this.f2284k;
        int size = de8Var.size();
        for (int i = 0; i < size; i++) {
            ((b89) de8Var.get(i)).m965j();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m966k(float f) {
        de8 de8Var = this.f2283j;
        int size = de8Var.size();
        for (int i = 0; i < size; i++) {
            y79 y79Var = (y79) de8Var.get(i);
            y79Var.getClass();
            if (f == -4.0f || f == -5.0f) {
                rq8 rq8Var = y79Var.f41486n;
                if (rq8Var != null) {
                    y79Var.m12496a().m9411h(rq8Var.f31017c);
                    y79Var.f41485m = null;
                    y79Var.f41486n = null;
                }
                Object obj = f == -4.0f ? y79Var.m12496a().f31018d : y79Var.m12496a().f31017c;
                y79Var.m12496a().m9411h(obj);
                y79Var.m12496a().m9412i(obj);
                y79Var.m12498e(obj);
                y79Var.f41492t.m5329i(y79Var.m12496a().mo5902b());
            } else {
                y79Var.f41488p.m4325i(f);
            }
        }
        de8 de8Var2 = this.f2284k;
        int size2 = de8Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((b89) de8Var2.get(i2)).m966k(f);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m967l(Object obj, Object obj2) {
        this.f2281h.m5329i(Long.MIN_VALUE);
        iv0 iv0Var = this.f2274a;
        ((ky5) iv0Var.f15247i).setValue(Boolean.FALSE);
        boolean zM963h = m963h();
        ky5 ky5Var = this.f2277d;
        if (!zM963h || !z14.m12812k(iv0Var.mo5295h1(), obj) || !z14.m12812k(ky5Var.getValue(), obj2)) {
            if (!z14.m12812k(iv0Var.mo5295h1(), obj) && (iv0Var instanceof jf5)) {
                iv0Var.mo5314z1(obj);
            }
            ky5Var.setValue(obj2);
            this.f2285l.setValue(Boolean.TRUE);
            this.f2279f.setValue(new x79(obj, obj2));
        }
        de8 de8Var = this.f2284k;
        int size = de8Var.size();
        for (int i = 0; i < size; i++) {
            b89 b89Var = (b89) de8Var.get(i);
            b89Var.getClass();
            if (b89Var.m963h()) {
                b89Var.m967l(b89Var.f2274a.mo5295h1(), b89Var.f2277d.getValue());
            }
        }
        de8 de8Var2 = this.f2283j;
        int size2 = de8Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((y79) de8Var2.get(i2)).m12497c(0L);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m968m(long j) {
        iy5 iy5Var = this.f2281h;
        if (iy5Var.m5328h() == Long.MIN_VALUE) {
            iy5Var.m5329i(j);
        }
        m970o(j);
        m971p(false);
        de8 de8Var = this.f2283j;
        int size = de8Var.size();
        for (int i = 0; i < size; i++) {
            ((y79) de8Var.get(i)).m12497c(j);
        }
        de8 de8Var2 = this.f2284k;
        int size2 = de8Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            b89 b89Var = (b89) de8Var2.get(i2);
            if (!z14.m12812k(b89Var.f2277d.getValue(), b89Var.f2274a.mo5295h1())) {
                b89Var.m968m(j);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m969n(o18 o18Var) {
        de8 de8Var = this.f2283j;
        int size = de8Var.size();
        for (int i = 0; i < size; i++) {
            y79 y79Var = (y79) de8Var.get(i);
            ky5 ky5Var = y79Var.f41490r;
            if (!z14.m12812k(y79Var.m12496a().f31017c, y79Var.m12496a().f31018d)) {
                y79Var.f41486n = y79Var.m12496a();
                y79Var.f41485m = o18Var;
            }
            y79Var.f41484l.setValue(new rq8(y79Var.f41494v, y79Var.f41481i, ky5Var.getValue(), ky5Var.getValue(), y79Var.f41491s.mo5843c()));
            y79Var.f41492t.m5329i(y79Var.m12496a().mo5902b());
            y79Var.f41489q = true;
        }
        de8 de8Var2 = this.f2284k;
        int size2 = de8Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((b89) de8Var2.get(i2)).m969n(o18Var);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m970o(long j) {
        if (this.f2275b == null) {
            this.f2280g.m5329i(j);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m971p(boolean z) {
        this.f2282i.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: q */
    public final void m972q() {
        rq8 rq8Var;
        de8 de8Var = this.f2283j;
        int size = de8Var.size();
        for (int i = 0; i < size; i++) {
            y79 y79Var = (y79) de8Var.get(i);
            o18 o18Var = y79Var.f41485m;
            if (o18Var != null && (rq8Var = y79Var.f41486n) != null) {
                long jM5436D = j15.m5436D(o18Var.f24689g * ((double) o18Var.f24686d));
                Object objMo5905f = rq8Var.mo5905f(jM5436D);
                if (y79Var.f41489q) {
                    y79Var.m12496a().m9412i(objMo5905f);
                }
                y79Var.m12496a().m9411h(objMo5905f);
                y79Var.f41492t.m5329i(y79Var.m12496a().mo5902b());
                if (y79Var.f41488p.m4324h() == -2.0f || y79Var.f41489q) {
                    y79Var.m12498e(objMo5905f);
                } else {
                    y79Var.m12497c(y79Var.f41495w.m960e());
                }
                if (jM5436D >= o18Var.f24689g) {
                    y79Var.f41485m = null;
                    y79Var.f41486n = null;
                } else {
                    o18Var.f24685c = false;
                }
            }
        }
        de8 de8Var2 = this.f2284k;
        int size2 = de8Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((b89) de8Var2.get(i2)).m972q();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m973r(Object obj) {
        ky5 ky5Var = this.f2277d;
        if (z14.m12812k(ky5Var.getValue(), obj)) {
            return;
        }
        this.f2279f.setValue(new x79(ky5Var.getValue(), obj));
        iv0 iv0Var = this.f2274a;
        if (!z14.m12812k(iv0Var.mo5295h1(), ky5Var.getValue())) {
            iv0Var.mo5314z1(ky5Var.getValue());
        }
        ky5Var.setValue(obj);
        if (!m962g()) {
            m971p(true);
        }
        de8 de8Var = this.f2283j;
        int size = de8Var.size();
        for (int i = 0; i < size; i++) {
            ((y79) de8Var.get(i)).f41488p.m4325i(-2.0f);
        }
    }

    public final String toString() {
        de8 de8Var = this.f2283j;
        int size = de8Var.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((y79) de8Var.get(i)) + ", ";
        }
        return str;
    }
}
