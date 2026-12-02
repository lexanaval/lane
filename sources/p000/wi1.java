package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wi1 extends xa1 {

    /* JADX INFO: renamed from: l */
    public final boolean f38781l;

    public wi1(tf1 tf1Var, boolean z) {
        super(tf1Var);
        this.f38781l = z;
    }

    @Override // p000.xa1
    /* JADX INFO: renamed from: f */
    public final void mo11528f(byte b) {
        boolean z = this.f38781l;
        String strValueOf = String.valueOf(b & 255);
        if (z) {
            mo11033l(strValueOf);
        } else {
            strValueOf.getClass();
            ((tf1) this.f40004k).m10295z(strValueOf);
        }
    }

    @Override // p000.xa1
    /* JADX INFO: renamed from: i */
    public final void mo11529i(int i) {
        boolean z = this.f38781l;
        String unsignedString = Integer.toUnsignedString(i);
        if (z) {
            mo11033l(unsignedString);
        } else {
            unsignedString.getClass();
            ((tf1) this.f40004k).m10295z(unsignedString);
        }
    }

    @Override // p000.xa1
    /* JADX INFO: renamed from: j */
    public final void mo11530j(long j) {
        boolean z = this.f38781l;
        String unsignedString = Long.toUnsignedString(j);
        if (z) {
            mo11033l(unsignedString);
        } else {
            unsignedString.getClass();
            ((tf1) this.f40004k).m10295z(unsignedString);
        }
    }

    @Override // p000.xa1
    /* JADX INFO: renamed from: k */
    public final void mo11531k(short s) {
        boolean z = this.f38781l;
        String strValueOf = String.valueOf(s & 65535);
        if (z) {
            mo11033l(strValueOf);
        } else {
            strValueOf.getClass();
            ((tf1) this.f40004k).m10295z(strValueOf);
        }
    }
}
