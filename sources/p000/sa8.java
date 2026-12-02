package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sa8 extends nb5 implements ke4, f38 {

    /* JADX INFO: renamed from: A */
    public float f32029A;

    /* JADX INFO: renamed from: B */
    public float f32030B;

    /* JADX INFO: renamed from: C */
    public long f32031C;

    /* JADX INFO: renamed from: D */
    public k78 f32032D;

    /* JADX INFO: renamed from: E */
    public boolean f32033E;

    /* JADX INFO: renamed from: F */
    public long f32034F;

    /* JADX INFO: renamed from: G */
    public long f32035G;

    /* JADX INFO: renamed from: H */
    public byte f32036H;

    /* JADX INFO: renamed from: I */
    public td4 f32037I;

    /* JADX INFO: renamed from: J */
    public j17 f32038J;

    /* JADX INFO: renamed from: w */
    public float f32039w;

    /* JADX INFO: renamed from: x */
    public float f32040x;

    /* JADX INFO: renamed from: y */
    public float f32041y;

    /* JADX INFO: renamed from: z */
    public float f32042z;

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        if (this.f32033E) {
            m38.m7099q(o38Var, this.f32032D);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        l36 l36VarMo30s = o15Var.mo30s(j);
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new xw7((Object) l36VarMo30s, (Object) this, (byte) 5));
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: l */
    public final boolean mo1370l() {
        return false;
    }

    public final String toString() {
        float f = this.f32039w;
        float f2 = this.f32040x;
        float f3 = this.f32041y;
        float f4 = this.f32042z;
        float f5 = this.f32029A;
        float f6 = this.f32030B;
        String strM5525b = j79.m5525b(this.f32031C);
        k78 k78Var = this.f32032D;
        boolean z = this.f32033E;
        String strM1011i = bc1.m1011i(this.f32034F);
        String strM1011i2 = bc1.m1011i(this.f32035G);
        String strM6452G = l14.m6452G(this.f32036H);
        td4 td4Var = this.f32037I;
        StringBuilder sbM7227o = ml1.m7227o("SimpleGraphicsLayerModifier(scaleX=", f, ", scaleY=", f2, ", alpha = ");
        ml1.m7234v(sbM7227o, f3, ", translationX=0.0, translationY=0.0, shadowElevation=", f4, ", rotationX=0.0, rotationY=0.0, rotationZ=");
        ml1.m7234v(sbM7227o, f5, ", cameraDistance=", f6, ", transformOrigin=");
        sbM7227o.append(strM5525b);
        sbM7227o.append(", shape=");
        sbM7227o.append(k78Var);
        sbM7227o.append(", clip=");
        tc5.m10156A(sbM7227o, z, ", renderEffect=null, ambientShadowColor=", strM1011i, ", spotShadowColor=");
        ml1.m7235w(sbM7227o, strM1011i2, ", compositingStrategy=CompositingStrategy(value=0), blendMode=", strM6452G, ", colorFilter=nulloutsets=");
        sbM7227o.append(td4Var);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
