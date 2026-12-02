package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class ed3 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final float f7534i;

    /* JADX INFO: renamed from: j */
    public final float f7535j;

    /* JADX INFO: renamed from: k */
    public final float f7536k;

    /* JADX INFO: renamed from: l */
    public final float f7537l;

    /* JADX INFO: renamed from: m */
    public final float f7538m;

    /* JADX INFO: renamed from: n */
    public final long f7539n;

    /* JADX INFO: renamed from: o */
    public final k78 f7540o;

    /* JADX INFO: renamed from: p */
    public final boolean f7541p;

    /* JADX INFO: renamed from: q */
    public final long f7542q;

    /* JADX INFO: renamed from: r */
    public final long f7543r;

    /* JADX INFO: renamed from: s */
    public final td4 f7544s;

    public ed3(float f, float f2, float f3, float f4, float f5, long j, k78 k78Var, boolean z, long j2, long j3, td4 td4Var) {
        this.f7534i = f;
        this.f7535j = f2;
        this.f7536k = f3;
        this.f7537l = f4;
        this.f7538m = f5;
        this.f7539n = j;
        this.f7540o = k78Var;
        this.f7541p = z;
        this.f7542q = j2;
        this.f7543r = j3;
        this.f7544s = td4Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        sa8 sa8Var = new sa8();
        sa8Var.f32039w = this.f7534i;
        sa8Var.f32040x = this.f7535j;
        sa8Var.f32041y = this.f7536k;
        sa8Var.f32042z = this.f7537l;
        sa8Var.f32029A = this.f7538m;
        sa8Var.f32030B = 8.0f;
        sa8Var.f32031C = this.f7539n;
        sa8Var.f32032D = this.f7540o;
        sa8Var.f32033E = this.f7541p;
        sa8Var.f32034F = this.f7542q;
        sa8Var.f32035G = this.f7543r;
        sa8Var.f32036H = (byte) 3;
        sa8Var.f32037I = this.f7544s;
        sa8Var.f32038J = new j17(sa8Var, (byte) 23);
        return sa8Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        sa8 sa8Var = (sa8) nb5Var;
        sa8Var.f32039w = this.f7534i;
        sa8Var.f32040x = this.f7535j;
        sa8Var.f32041y = this.f7536k;
        sa8Var.f32042z = this.f7537l;
        sa8Var.f32029A = this.f7538m;
        sa8Var.f32030B = 8.0f;
        sa8Var.f32031C = this.f7539n;
        sa8Var.f32032D = this.f7540o;
        sa8Var.f32033E = this.f7541p;
        sa8Var.f32034F = this.f7542q;
        sa8Var.f32035G = this.f7543r;
        sa8Var.f32036H = (byte) 3;
        sa8Var.f32037I = this.f7544s;
        yb4.m12569C(sa8Var, sa8Var.f32038J);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ed3)) {
            return false;
        }
        ed3 ed3Var = (ed3) obj;
        if (Float.compare(this.f7534i, ed3Var.f7534i) != 0 || Float.compare(this.f7535j, ed3Var.f7535j) != 0 || Float.compare(this.f7536k, ed3Var.f7536k) != 0 || Float.compare(this.f7537l, ed3Var.f7537l) != 0 || Float.compare(this.f7538m, ed3Var.f7538m) != 0 || !j79.m5524a(this.f7539n, ed3Var.f7539n) || !z14.m12812k(this.f7540o, ed3Var.f7540o) || this.f7541p != ed3Var.f7541p) {
            return false;
        }
        long j = ed3Var.f7542q;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f7542q, j) && ua9.m10669a(this.f7543r, ed3Var.f7543r) && z14.m12812k(this.f7544s, ed3Var.f7544s);
    }

    public final int hashCode() {
        int iHashCode = (((Float.hashCode(this.f7538m) + ml1.m7213a(this.f7537l, ml1.m7213a(this.f7536k, ml1.m7213a(this.f7535j, Float.hashCode(this.f7534i) * 31, 31), 29791), 29791)) * 31) + 1090519040) * 31;
        int i = j79.f15876c;
        int iM11683b = wv8.m11683b((this.f7540o.hashCode() + tc5.m10161d(iHashCode, 31, this.f7539n)) * 31, 961, this.f7541p);
        int i2 = bc1.f2456j;
        int iHashCode2 = (((Long.hashCode(this.f7543r) + tc5.m10161d(iM11683b, 31, this.f7542q)) * 961) + 3) * 961;
        this.f7544s.getClass();
        return iHashCode2;
    }

    public final String toString() {
        String strM5525b = j79.m5525b(this.f7539n);
        String strM1011i = bc1.m1011i(this.f7542q);
        String strM1011i2 = bc1.m1011i(this.f7543r);
        String strM6452G = l14.m6452G(3);
        StringBuilder sbM7227o = ml1.m7227o("GraphicsLayerElement(scaleX=", this.f7534i, ", scaleY=", this.f7535j, ", alpha=");
        ml1.m7234v(sbM7227o, this.f7536k, ", translationX=0.0, translationY=0.0, shadowElevation=", this.f7537l, ", rotationX=0.0, rotationY=0.0, rotationZ=");
        sbM7227o.append(this.f7538m);
        sbM7227o.append(", cameraDistance=8.0, transformOrigin=");
        sbM7227o.append(strM5525b);
        sbM7227o.append(", shape=");
        sbM7227o.append(this.f7540o);
        sbM7227o.append(", clip=");
        sbM7227o.append(this.f7541p);
        sbM7227o.append(", renderEffect=null, ambientShadowColor=");
        ml1.m7235w(sbM7227o, strM1011i, ", spotShadowColor=", strM1011i2, ", compositingStrategy=CompositingStrategy(value=0), blendMode=");
        sbM7227o.append(strM6452G);
        sbM7227o.append(", colorFilter=null, outsets=");
        sbM7227o.append(this.f7544s);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
