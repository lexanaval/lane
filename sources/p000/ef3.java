package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ef3 {

    /* JADX INFO: renamed from: a */
    public ArrayList f7603a;

    /* JADX INFO: renamed from: a */
    public final int m2889a(int i) {
        return ((int[]) this.f7603a.get(i / 768))[i % 768];
    }

    /* JADX INFO: renamed from: b */
    public final void m2890b(int i, int i2) {
        ((int[]) this.f7603a.get(i / 768))[i % 768] = i2;
    }
}
