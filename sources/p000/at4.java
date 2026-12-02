package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class at4 {

    /* JADX INFO: renamed from: a */
    public final Locale f1636a;

    public at4(Locale locale) {
        this.f1636a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof at4)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return z14.m12812k(this.f1636a.toLanguageTag(), ((at4) obj).f1636a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f1636a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f1636a.toLanguageTag();
    }
}
