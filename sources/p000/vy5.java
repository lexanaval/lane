package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vy5 {

    /* JADX INFO: renamed from: a */
    public final List f37825a;

    /* JADX INFO: renamed from: b */
    public final List f37826b;

    public vy5(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f37825a = list;
        this.f37826b = list2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(xb1.m12066q0(this.f37825a, ", ", null, null, null, 62));
        sb.append('(');
        return tc5.m10172o(sb, xb1.m12066q0(this.f37826b, ";", null, null, null, 62), ')');
    }
}
