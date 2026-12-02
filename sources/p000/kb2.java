package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kb2 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kb2) && gb2.m3991c(10.0f, 10.0f) && gb2.m3991c(40.0f, 40.0f) && gb2.m3991c(10.0f, 10.0f) && gb2.m3991c(40.0f, 40.0f);
    }

    public final int hashCode() {
        return 905970895;
    }

    public final String toString() {
        String strM3992d = gb2.m3992d(10.0f);
        String strM3992d2 = gb2.m3992d(40.0f);
        return ml1.m7225m(ml1.m7228p("DpTouchBoundsExpansion(start=", strM3992d, ", top=", strM3992d2, ", end="), gb2.m3992d(10.0f), ", bottom=", gb2.m3992d(40.0f), ", isLayoutDirectionAware=true)");
    }
}
