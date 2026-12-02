package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fu8 {

    /* JADX INFO: renamed from: f */
    public static final de7 f10044f = new de7((byte) 8);

    /* JADX INFO: renamed from: a */
    public final p79 f10045a;

    /* JADX INFO: renamed from: b */
    public final lx8 f10046b;

    /* JADX INFO: renamed from: c */
    public final boolean f10047c;

    /* JADX INFO: renamed from: d */
    public final boolean f10048d;

    /* JADX INFO: renamed from: e */
    public final boolean f10049e;

    public fu8(p79 p79Var, lx8 lx8Var, boolean z, boolean z2, boolean z3) {
        this.f10045a = p79Var;
        this.f10046b = lx8Var;
        this.f10047c = z;
        this.f10048d = z2;
        this.f10049e = z3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NonMeasureInputs(textFieldState=");
        sb.append(this.f10045a);
        sb.append(", textStyle=");
        sb.append(this.f10046b);
        sb.append(", singleLine=");
        tc5.m10157B(sb, this.f10047c, ", softWrap=", this.f10048d, ", isKeyboardTypePhone=");
        return tc5.m10174q(sb, this.f10049e, ")");
    }
}
