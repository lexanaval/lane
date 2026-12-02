package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o78 {

    /* JADX INFO: renamed from: a */
    public final mt7 f24950a;

    /* JADX INFO: renamed from: b */
    public final mt7 f24951b;

    /* JADX INFO: renamed from: c */
    public final mt7 f24952c;

    /* JADX INFO: renamed from: d */
    public final mt7 f24953d;

    /* JADX INFO: renamed from: e */
    public final mt7 f24954e;

    /* JADX INFO: renamed from: f */
    public final mt7 f24955f;

    /* JADX INFO: renamed from: g */
    public final mt7 f24956g;

    /* JADX INFO: renamed from: h */
    public final mt7 f24957h;

    public o78() {
        mt7 mt7Var = l78.f19273a;
        mt7 mt7Var2 = l78.f19274b;
        mt7 mt7Var3 = l78.f19275c;
        mt7 mt7Var4 = l78.f19276d;
        mt7 mt7Var5 = l78.f19278f;
        mt7 mt7Var6 = l78.f19277e;
        mt7 mt7Var7 = l78.f19279g;
        mt7 mt7Var8 = l78.f19280h;
        this.f24950a = mt7Var;
        this.f24951b = mt7Var2;
        this.f24952c = mt7Var3;
        this.f24953d = mt7Var4;
        this.f24954e = mt7Var5;
        this.f24955f = mt7Var6;
        this.f24956g = mt7Var7;
        this.f24957h = mt7Var8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o78)) {
            return false;
        }
        o78 o78Var = (o78) obj;
        return z14.m12812k(this.f24950a, o78Var.f24950a) && z14.m12812k(this.f24951b, o78Var.f24951b) && z14.m12812k(this.f24952c, o78Var.f24952c) && z14.m12812k(this.f24953d, o78Var.f24953d) && z14.m12812k(this.f24954e, o78Var.f24954e) && z14.m12812k(this.f24955f, o78Var.f24955f) && z14.m12812k(this.f24956g, o78Var.f24956g) && z14.m12812k(this.f24957h, o78Var.f24957h);
    }

    public final int hashCode() {
        return this.f24957h.hashCode() + ((this.f24956g.hashCode() + ((this.f24955f.hashCode() + ((this.f24954e.hashCode() + ((this.f24953d.hashCode() + ((this.f24952c.hashCode() + ((this.f24951b.hashCode() + (this.f24950a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f24950a + ", small=" + this.f24951b + ", medium=" + this.f24952c + ", large=" + this.f24953d + ", largeIncreased=" + this.f24955f + ", extraLarge=" + this.f24954e + ", extralargeIncreased=" + this.f24956g + ", extraExtraLarge=" + this.f24957h + ')';
    }
}
