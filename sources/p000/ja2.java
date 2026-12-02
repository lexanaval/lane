package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ja2 {

    /* JADX INFO: renamed from: a */
    public final float[] f15954a;

    /* JADX INFO: renamed from: b */
    public final float f15955b;

    public ja2(float[] fArr, float f) {
        this.f15954a = fArr;
        this.f15955b = f;
        if (fArr.length % 7 != 0 || f <= 0.0f) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
    }
}
