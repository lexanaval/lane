package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sv0 implements fs8 {

    /* JADX INFO: renamed from: a */
    public final bh1 f32912a;

    /* JADX INFO: renamed from: b */
    public final tf5 f32913b = new tf5();

    /* JADX INFO: renamed from: c */
    public final ky5 f32914c = i15.m4847q(null);

    public sv0(bh1 bh1Var) {
        this.f32912a = bh1Var;
    }

    @Override // p000.fs8
    /* JADX INFO: renamed from: a */
    public final Object mo3140a(vr8 vr8Var, zo8 zo8Var) {
        Object objM5370t = iz1.m5370t(new cd0(nf5.f23753i, this.f32913b, new C0007a6(this, new rv0(vr8Var), null, (byte) 10), null), zo8Var);
        return objM5370t == ap1.f1423i ? objM5370t : dc9.f5870a;
    }

    /* JADX INFO: renamed from: b */
    public final void m9932b(final int i, final w73 w73Var, k93 k93Var) {
        final w73 w73Var2;
        k93 k93Var2;
        k93Var.m6067d0(723898654);
        int i2 = (k93Var.m6070f(this) ? 32 : 16) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            rv0 rv0Var = (rv0) this.f32914c.getValue();
            if (rv0Var == null) {
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83(this, w73Var, i, b) { // from class: qv0

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ byte f29379i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ sv0 f29380j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ w73 f29381k;

                        {
                            this.f29379i = b;
                            this.f29380j = this;
                        }

                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            byte b3 = this.f29379i;
                            dc9 dc9Var = dc9.f5870a;
                            w73 w73Var3 = this.f29381k;
                            sv0 sv0Var = this.f29380j;
                            k93 k93Var3 = (k93) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    sv0Var.m9932b(i15.m4828F(7), w73Var3, k93Var3);
                                    break;
                                default:
                                    sv0Var.m9932b(i15.m4828F(7), w73Var3, k93Var3);
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    return;
                }
                return;
            }
            w73Var2 = w73Var;
            k93Var2 = k93Var;
            this.f32912a.mo359p(rv0Var, rv0Var.f31178a, w73Var2, k93Var2, 384);
        } else {
            w73Var2 = w73Var;
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u2 = k93Var2.m6095u();
        if (hj7VarM6095u2 != null) {
            hj7VarM6095u2.f12920d = new m83(this, w73Var2, i, b2) { // from class: qv0

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ byte f29379i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ sv0 f29380j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ w73 f29381k;

                {
                    this.f29379i = b2;
                    this.f29380j = this;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = this.f29379i;
                    dc9 dc9Var = dc9.f5870a;
                    w73 w73Var3 = this.f29381k;
                    sv0 sv0Var = this.f29380j;
                    k93 k93Var3 = (k93) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            sv0Var.m9932b(i15.m4828F(7), w73Var3, k93Var3);
                            break;
                        default:
                            sv0Var.m9932b(i15.m4828F(7), w73Var3, k93Var3);
                            break;
                    }
                    return dc9Var;
                }
            };
        }
    }
}
