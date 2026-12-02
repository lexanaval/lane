package p000;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yc2 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f41669a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public float[] f41670b;

    public yc2() {
        float[] fArr = new float[5];
        for (int i = 0; i < 5; i++) {
            fArr[i] = Float.NaN;
        }
        this.f41670b = fArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m12601a(float f, Object obj) {
        ArrayList arrayList = this.f41669a;
        arrayList.add(obj);
        if (this.f41670b.length < arrayList.size()) {
            this.f41670b = Arrays.copyOf(this.f41670b, arrayList.size() + 2);
        }
        this.f41670b[arrayList.size() - 1] = f;
    }
}
