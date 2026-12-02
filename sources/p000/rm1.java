package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rm1 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final br3 f30722i;

    /* JADX INFO: renamed from: j */
    public final ff7 f30723j;

    /* JADX INFO: renamed from: k */
    public final b80 f30724k;

    /* JADX INFO: renamed from: l */
    public final y73 f30725l;

    /* JADX INFO: renamed from: m */
    public final byte f30726m;

    /* JADX INFO: renamed from: n */
    public final mx0 f30727n;

    /* JADX INFO: renamed from: o */
    public final um1 f30728o;

    /* JADX INFO: renamed from: p */
    public final float f30729p;

    /* JADX INFO: renamed from: q */
    public final fc1 f30730q;

    /* JADX INFO: renamed from: r */
    public final boolean f30731r;

    /* JADX INFO: renamed from: s */
    public final l80 f30732s;

    /* JADX INFO: renamed from: t */
    public final String f30733t;

    /* JADX WARN: Multi-variable type inference failed */
    public rm1(br3 br3Var, ff7 ff7Var, b80 b80Var, y73 y73Var, int i, mx0 mx0Var, um1 um1Var, float f, fc1 fc1Var, boolean z, l80 l80Var, String str) {
        this.f30722i = br3Var;
        this.f30723j = ff7Var;
        this.f30724k = b80Var;
        this.f30725l = y73Var;
        this.f30726m = i;
        this.f30727n = mx0Var;
        this.f30728o = um1Var;
        this.f30729p = f;
        this.f30730q = fc1Var;
        this.f30731r = z;
        this.f30732s = l80Var;
        this.f30733t = str;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        b80 b80Var = this.f30724k;
        ff7 ff7Var = this.f30723j;
        br3 br3Var = this.f30722i;
        c80 c80Var = new c80(ff7Var, br3Var, b80Var);
        i80 i80Var = new i80(c80Var);
        i80Var.f14050u = this.f30725l;
        i80Var.f14051v = this.f30728o;
        i80Var.f14052w = this.f30726m;
        i80Var.f14053x = this.f30732s;
        i80Var.m4912m(c80Var);
        qb8 qb8Var = br3Var.f3170n;
        return new sm1(i80Var, this.f30727n, this.f30728o, this.f30729p, this.f30730q, this.f30731r, this.f30733t, qb8Var instanceof ql1 ? (ql1) qb8Var : null);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        sm1 sm1Var = (sm1) nb5Var;
        long jMo713i = sm1Var.f32543D.mo713i();
        ql1 ql1Var = sm1Var.f32542C;
        b80 b80Var = this.f30724k;
        ff7 ff7Var = this.f30723j;
        br3 br3Var = this.f30722i;
        c80 c80Var = new c80(ff7Var, br3Var, b80Var);
        i80 i80Var = sm1Var.f32543D;
        i80Var.f14050u = this.f30725l;
        um1 um1Var = this.f30728o;
        i80Var.f14051v = um1Var;
        i80Var.f14052w = this.f30726m;
        i80Var.f14053x = this.f30732s;
        i80Var.m4912m(c80Var);
        boolean zM4952a = ib8.m4952a(jMo713i, i80Var.mo713i());
        sm1Var.f32544w = this.f30727n;
        qb8 qb8Var = br3Var.f3170n;
        sm1Var.f32542C = qb8Var instanceof ql1 ? (ql1) qb8Var : null;
        sm1Var.f32545x = um1Var;
        sm1Var.f32546y = this.f30729p;
        sm1Var.f32547z = this.f30730q;
        sm1Var.f32540A = this.f30731r;
        String str = sm1Var.f32541B;
        String str2 = this.f30733t;
        if (!z14.m12812k(str, str2)) {
            sm1Var.f32541B = str2;
            tt4.m10367B(sm1Var);
        }
        boolean zM12812k = z14.m12812k(ql1Var, sm1Var.f32542C);
        if (!zM4952a || !zM12812k) {
            yb4.m12594x(sm1Var);
        }
        x11.m11768C(sm1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rm1)) {
            return false;
        }
        rm1 rm1Var = (rm1) obj;
        return this.f30722i.equals(rm1Var.f30722i) && z14.m12812k(this.f30723j, rm1Var.f30723j) && z14.m12812k(this.f30724k, rm1Var.f30724k) && z14.m12812k(this.f30725l, rm1Var.f30725l) && this.f30726m == rm1Var.f30726m && z14.m12812k(this.f30727n, rm1Var.f30727n) && z14.m12812k(this.f30728o, rm1Var.f30728o) && Float.compare(this.f30729p, rm1Var.f30729p) == 0 && z14.m12812k(this.f30730q, rm1Var.f30730q) && this.f30731r == rm1Var.f30731r && z14.m12812k(this.f30732s, rm1Var.f30732s) && z14.m12812k(this.f30733t, rm1Var.f30733t);
    }

    public final int hashCode() {
        int iHashCode = (i80.f14040C.hashCode() + ((this.f30724k.hashCode() + ((this.f30723j.hashCode() + (this.f30722i.hashCode() * 31)) * 31)) * 31)) * 31;
        y73 y73Var = this.f30725l;
        int iM7213a = ml1.m7213a(this.f30729p, (this.f30728o.hashCode() + ((this.f30727n.hashCode() + tc5.m10160c(this.f30726m, (iHashCode + (y73Var == null ? 0 : y73Var.hashCode())) * 31, 31)) * 31)) * 31, 31);
        fc1 fc1Var = this.f30730q;
        int iM11683b = wv8.m11683b((iM7213a + (fc1Var == null ? 0 : fc1Var.hashCode())) * 31, 31, this.f30731r);
        l80 l80Var = this.f30732s;
        int iHashCode2 = (iM11683b + (l80Var == null ? 0 : l80Var.hashCode())) * 31;
        String str = this.f30733t;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str;
        byte b = this.f30726m;
        if (b == 0) {
            str = "None";
        } else if (b == 1) {
            str = "Low";
        } else if (b == 2) {
            str = "Medium";
        } else {
            str = b == 3 ? "High" : "Unknown";
        }
        StringBuilder sb = new StringBuilder("ContentPainterElement(request=");
        sb.append(this.f30722i);
        sb.append(", imageLoader=");
        sb.append(this.f30723j);
        sb.append(", modelEqualityDelegate=");
        sb.append(this.f30724k);
        sb.append(", transform=");
        sb.append(i80.f14040C);
        sb.append(", onState=");
        sb.append(this.f30725l);
        sb.append(", filterQuality=");
        sb.append(str);
        sb.append(", alignment=");
        sb.append(this.f30727n);
        sb.append(", contentScale=");
        sb.append(this.f30728o);
        sb.append(", alpha=");
        sb.append(this.f30729p);
        sb.append(", colorFilter=");
        sb.append(this.f30730q);
        sb.append(", clipToBounds=");
        sb.append(this.f30731r);
        sb.append(", previewHandler=");
        sb.append(this.f30732s);
        sb.append(", contentDescription=");
        return ov6.m8187o(sb, this.f30733t, ")");
    }
}
