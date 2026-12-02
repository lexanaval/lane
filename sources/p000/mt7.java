package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mt7 implements k78, q14 {

    /* JADX INFO: renamed from: a */
    public final no1 f22756a;

    /* JADX INFO: renamed from: b */
    public final no1 f22757b;

    /* JADX INFO: renamed from: c */
    public final no1 f22758c;

    /* JADX INFO: renamed from: d */
    public final no1 f22759d;

    public mt7(no1 no1Var, no1 no1Var2, no1 no1Var3, no1 no1Var4) {
        this.f22756a = no1Var;
        this.f22757b = no1Var2;
        this.f22758c = no1Var3;
        this.f22759d = no1Var4;
    }

    /* JADX INFO: renamed from: c */
    public static mt7 m7331c(mt7 mt7Var, no1 no1Var, no1 no1Var2, no1 no1Var3, no1 no1Var4, int i) {
        if ((i & 1) != 0) {
            no1Var = mt7Var.f22756a;
        }
        if ((i & 2) != 0) {
            no1Var2 = mt7Var.f22757b;
        }
        if ((i & 4) != 0) {
            no1Var3 = mt7Var.f22758c;
        }
        if ((i & 8) != 0) {
            no1Var4 = mt7Var.f22759d;
        }
        mt7Var.getClass();
        return new mt7(no1Var, no1Var2, no1Var3, no1Var4);
    }

    @Override // p000.k78
    /* JADX INFO: renamed from: a */
    public final cr4 mo6028a(long j, ce4 ce4Var, e42 e42Var) {
        float fMo4470a = this.f22756a.mo4470a(j, e42Var);
        float fMo4470a2 = this.f22757b.mo4470a(j, e42Var);
        float fMo4470a3 = this.f22758c.mo4470a(j, e42Var);
        float fMo4470a4 = this.f22759d.mo4470a(j, e42Var);
        float fM4954c = ib8.m4954c(j);
        float f = fMo4470a + fMo4470a4;
        if (f > fM4954c) {
            float f2 = fM4954c / f;
            fMo4470a *= f2;
            fMo4470a4 *= f2;
        }
        float f3 = fMo4470a2 + fMo4470a3;
        if (f3 > fM4954c) {
            float f4 = fM4954c / f3;
            fMo4470a2 *= f4;
            fMo4470a3 *= f4;
        }
        if (fMo4470a < 0.0f || fMo4470a2 < 0.0f || fMo4470a3 < 0.0f || fMo4470a4 < 0.0f) {
            StringBuilder sbM7227o = ml1.m7227o("Corner size in Px can't be negative(topStart = ", fMo4470a, ", topEnd = ", fMo4470a2, ", bottomEnd = ");
            sbM7227o.append(fMo4470a3);
            sbM7227o.append(", bottomStart = ");
            sbM7227o.append(fMo4470a4);
            sbM7227o.append(")!");
            vy3.m11157a(sbM7227o.toString());
        }
        if (fMo4470a + fMo4470a2 + fMo4470a3 + fMo4470a4 == 0.0f) {
            return new iv5(s85.m9657d(0L, j));
        }
        uj7 uj7VarM9657d = s85.m9657d(0L, j);
        ce4 ce4Var2 = ce4.f4130i;
        float f5 = ce4Var == ce4Var2 ? fMo4470a : fMo4470a2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
        if (ce4Var == ce4Var2) {
            fMo4470a = fMo4470a2;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fMo4470a)) << 32) | (((long) Float.floatToRawIntBits(fMo4470a)) & 4294967295L);
        float f6 = ce4Var == ce4Var2 ? fMo4470a3 : fMo4470a4;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        if (ce4Var != ce4Var2) {
            fMo4470a4 = fMo4470a3;
        }
        return new jv5(new jt7(uj7VarM9657d.f35799a, uj7VarM9657d.f35800b, uj7VarM9657d.f35801c, uj7VarM9657d.f35802d, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fMo4470a4)) << 32) | (((long) Float.floatToRawIntBits(fMo4470a4)) & 4294967295L)));
    }

    @Override // p000.q14
    /* JADX INFO: renamed from: b */
    public final Object mo4656b(float f, Object obj) {
        if (z14.m12812k(obj, e65.f7205r) || obj == null) {
            mt7 mt7Var = ot7.f26218a;
            nd7 nd7Var = new nd7();
            obj = new mt7(nd7Var, nd7Var, nd7Var, nd7Var);
        }
        if (!(obj instanceof mt7)) {
            return null;
        }
        mt7 mt7Var2 = (mt7) obj;
        mt7 mt7Var3 = ot7.f26218a;
        return new mt7(new nt7(this.f22756a, mt7Var2.f22756a, f), new nt7(this.f22757b, mt7Var2.f22757b, f), new nt7(this.f22758c, mt7Var2.f22758c, f), new nt7(this.f22759d, mt7Var2.f22759d, f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mt7)) {
            return false;
        }
        mt7 mt7Var = (mt7) obj;
        return z14.m12812k(this.f22756a, mt7Var.f22756a) && z14.m12812k(this.f22757b, mt7Var.f22757b) && z14.m12812k(this.f22758c, mt7Var.f22758c) && z14.m12812k(this.f22759d, mt7Var.f22759d);
    }

    public final int hashCode() {
        return this.f22759d.hashCode() + ((this.f22758c.hashCode() + ((this.f22757b.hashCode() + (this.f22756a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f22756a + ", topEnd = " + this.f22757b + ", bottomEnd = " + this.f22758c + ", bottomStart = " + this.f22759d + ")";
    }
}
