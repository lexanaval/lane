package p000;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k74 {

    /* JADX INFO: renamed from: a */
    public final KeyEvent f17392a;

    public final boolean equals(Object obj) {
        if (obj instanceof k74) {
            return z14.m12812k(this.f17392a, ((k74) obj).f17392a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17392a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f17392a + ")";
    }
}
