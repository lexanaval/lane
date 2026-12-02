package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zf6 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f43300a;

    public zf6(ArrayList arrayList) {
        this.f43300a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof zf6) && this.f43300a.equals(((zf6) obj).f43300a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f43300a.hashCode();
    }

    public final String toString() {
        return "PlayerLyricsWordTiming(words=" + this.f43300a + ")";
    }
}
