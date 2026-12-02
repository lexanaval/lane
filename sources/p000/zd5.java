package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zd5 extends nt1 {
    /* JADX INFO: renamed from: e */
    public final void m12919e(et6 et6Var, int i) {
        float[] fArr = this.f24338a;
        int i2 = i + 1;
        long jMo3165c = et6Var.mo3165c(fArr[i], fArr[i2]);
        fArr[i] = Float.intBitsToFloat((int) (jMo3165c >> 32));
        fArr[i2] = Float.intBitsToFloat((int) (jMo3165c & 4294967295L));
    }
}
