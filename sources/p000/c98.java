package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c98 {

    /* JADX INFO: renamed from: a */
    public final boolean f3933a;

    /* JADX INFO: renamed from: b */
    public final w73 f3934b;

    /* JADX INFO: renamed from: c */
    public final y73 f3935c;

    /* JADX INFO: renamed from: d */
    public final q42 f3936d;

    /* JADX INFO: renamed from: e */
    public final C0723tg f3937e;

    /* JADX INFO: renamed from: f */
    public ev2 f3938f;

    /* JADX INFO: renamed from: g */
    public ev2 f3939g;

    public c98(boolean z, w73 w73Var, d98 d98Var, y73 y73Var) {
        this.f3933a = z;
        this.f3934b = w73Var;
        this.f3935c = y73Var;
        if (z && d98Var == d98.f5744k) {
            fr2.m3618q("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
            throw null;
        }
        this.f3936d = ae8.m271b(new yu0(this, (byte) 2));
        float f = z88.f43022a;
        C0723tg c0723tg = new C0723tg(d98Var);
        c0723tg.f33903a = y73Var;
        this.f3937e = c0723tg;
        this.f3938f = x11.m11774K();
        this.f3939g = x11.m11774K();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m1633a(v88 v88Var, float f, pn1 pn1Var) {
        a98 a98Var;
        zj7 zj7Var;
        if (pn1Var instanceof a98) {
            a98Var = (a98) pn1Var;
            int i = a98Var.f393o;
            if ((i & Integer.MIN_VALUE) != 0) {
                a98Var.f393o = i - Integer.MIN_VALUE;
            } else {
                a98Var = new a98(this, pn1Var);
            }
        } else {
            a98Var = new a98(this, pn1Var);
        }
        Object obj = a98Var.f391m;
        int i2 = a98Var.f393o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            zj7 zj7Var2 = new zj7();
            b98 b98Var = new b98(zj7Var2, v88Var, this, f, null);
            a98Var.f390l = zj7Var2;
            a98Var.f393o = 1;
            Object objM10297b = C0723tg.m10297b(this.f3937e, b98Var, a98Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM10297b == ap1Var) {
                return ap1Var;
            }
            zj7Var = zj7Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zj7Var = a98Var.f390l;
            yy4.m12769w(obj);
        }
        return new Float(zj7Var.f43474i);
    }

    /* JADX INFO: renamed from: b */
    public final Object m1634b(d98 d98Var, ev2 ev2Var, nn1 nn1Var) {
        C0723tg c0723tg = this.f3937e;
        Object objM10298a = c0723tg.m10298a(d98Var, nf5.f23753i, new C0279hg(c0723tg, ev2Var, null), nn1Var);
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (objM10298a != ap1Var) {
            objM10298a = dc9Var;
        }
        return objM10298a == ap1Var ? objM10298a : dc9Var;
    }

    /* JADX INFO: renamed from: c */
    public final d98 m1635c() {
        return (d98) this.f3937e.f33906d.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final Object m1636d(nn1 nn1Var) {
        Object objM1634b;
        y73 y73Var = this.f3935c;
        d98 d98Var = d98.f5742i;
        return (((Boolean) y73Var.mo37c(d98Var)).booleanValue() && (objM1634b = m1634b(d98Var, this.f3939g, nn1Var)) == ap1.f1423i) ? objM1634b : dc9.f5870a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1637e() {
        return this.f3937e.f33905c.getValue() != d98.f5742i;
    }

    /* JADX INFO: renamed from: f */
    public final Object m1638f(zo8 zo8Var) {
        Object objM1634b;
        if (this.f3933a) {
            fr2.m3619r("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
            return null;
        }
        y73 y73Var = this.f3935c;
        d98 d98Var = d98.f5744k;
        return (((Boolean) y73Var.mo37c(d98Var)).booleanValue() && (objM1634b = m1634b(d98Var, this.f3939g, zo8Var)) == ap1.f1423i) ? objM1634b : dc9.f5870a;
    }

    /* JADX INFO: renamed from: g */
    public final Object m1639g(zo8 zo8Var) {
        Object objM1634b;
        i02 i02VarM10299c = this.f3937e.m10299c();
        d98 d98Var = d98.f5744k;
        if (!i02VarM10299c.m4810c(d98Var)) {
            d98Var = d98.f5743j;
        }
        return (((Boolean) this.f3935c.mo37c(d98Var)).booleanValue() && (objM1634b = m1634b(d98Var, this.f3938f, zo8Var)) == ap1.f1423i) ? objM1634b : dc9.f5870a;
    }
}
