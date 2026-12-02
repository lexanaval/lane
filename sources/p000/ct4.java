package p000;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ct4 {

    /* JADX INFO: renamed from: a */
    public final dt4 f5076a;

    static {
        new LocaleList(new Locale[0]);
    }

    public ct4(dt4 dt4Var) {
        this.f5076a = dt4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ct4) {
            return this.f5076a.equals(((ct4) obj).f5076a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5076a.f6675a.hashCode();
    }

    public final String toString() {
        return this.f5076a.f6675a.toString();
    }
}
