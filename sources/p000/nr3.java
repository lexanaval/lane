package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nr3 {

    /* JADX INFO: renamed from: a */
    public final String f24255a;

    /* JADX INFO: renamed from: b */
    public final float f24256b;

    /* JADX INFO: renamed from: c */
    public final float f24257c;

    /* JADX INFO: renamed from: d */
    public final float f24258d;

    /* JADX INFO: renamed from: e */
    public final float f24259e;

    /* JADX INFO: renamed from: f */
    public final float f24260f;

    /* JADX INFO: renamed from: g */
    public final float f24261g;

    /* JADX INFO: renamed from: h */
    public final float f24262h;

    /* JADX INFO: renamed from: i */
    public final List f24263i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f24264j;

    public nr3(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, int i) {
        str = (i & 1) != 0 ? "" : str;
        f = (i & 2) != 0 ? 0.0f : f;
        f2 = (i & 4) != 0 ? 0.0f : f2;
        f3 = (i & 8) != 0 ? 0.0f : f3;
        f4 = (i & 16) != 0 ? 1.0f : f4;
        f5 = (i & 32) != 0 ? 1.0f : f5;
        f6 = (i & 64) != 0 ? 0.0f : f6;
        f7 = (i & 128) != 0 ? 0.0f : f7;
        if ((i & 256) != 0) {
            int i2 = hi9.f12865a;
            list = wn2.f38991i;
        }
        ArrayList arrayList = new ArrayList();
        this.f24255a = str;
        this.f24256b = f;
        this.f24257c = f2;
        this.f24258d = f3;
        this.f24259e = f4;
        this.f24260f = f5;
        this.f24261g = f6;
        this.f24262h = f7;
        this.f24263i = list;
        this.f24264j = arrayList;
    }
}
