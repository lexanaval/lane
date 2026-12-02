package p000;

import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class l46 implements j46 {

    /* JADX INFO: renamed from: a */
    public final Magnifier f19121a;

    public l46(Magnifier magnifier) {
        this.f19121a = magnifier;
    }

    @Override // p000.j46
    /* JADX INFO: renamed from: a */
    public void mo5506a(long j, long j2, float f) {
        this.f19121a.show(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    /* JADX INFO: renamed from: b */
    public final void m6530b() {
        this.f19121a.dismiss();
    }

    /* JADX INFO: renamed from: c */
    public final long m6531c() {
        return (((long) this.f19121a.getWidth()) << 32) | (((long) this.f19121a.getHeight()) & 4294967295L);
    }

    /* JADX INFO: renamed from: d */
    public final void m6532d() {
        this.f19121a.update();
    }
}
