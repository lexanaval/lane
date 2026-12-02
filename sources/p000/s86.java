package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s86 {

    /* JADX INFO: renamed from: b */
    public static final List f31793b = zl5.m13005E(60, 150, 400, 1000, 2400, 15000);

    /* JADX INFO: renamed from: a */
    public final ArrayList f31794a;

    public s86(List list) {
        list.getClass();
        int size = f31793b.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            Float f = (Float) xb1.m12061l0(i, list);
            float fM7751j = 0.0f;
            float fFloatValue = f != null ? f.floatValue() : 0.0f;
            if (Math.abs(fFloatValue) <= Float.MAX_VALUE) {
                fM7751j = nv4.m7751j(fFloatValue, -12.0f, 12.0f);
            }
            arrayList.add(Float.valueOf(fM7751j));
        }
        this.f31794a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s86) {
            return z14.m12812k(this.f31794a, ((s86) obj).f31794a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f31794a.hashCode();
    }

    public final String toString() {
        return "PlaybackEqualizerSettings(gainsDb=" + this.f31794a + ")";
    }

    public /* synthetic */ s86() {
        this(wn2.f38991i);
    }
}
