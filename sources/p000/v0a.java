package p000;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v0a implements Serializable {

    /* JADX INFO: renamed from: i */
    public final Object f36377i;

    public v0a(Object obj) {
        this.f36377i = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v0a) {
            return qr4.m8897M(this.f36377i, ((v0a) obj).f36377i);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36377i});
    }

    public final String toString() {
        return ml1.m7224l("Suppliers.ofInstance(", this.f36377i.toString(), ")");
    }
}
