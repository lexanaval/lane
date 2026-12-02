package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class dr8 {
    public static final cr8 Companion = new cr8();

    /* JADX INFO: renamed from: a */
    public final String f6602a;

    public /* synthetic */ dr8(int i, String str) {
        if ((i & 1) == 0) {
            this.f6602a = "";
        } else {
            this.f6602a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dr8) && z14.m12812k(this.f6602a, ((dr8) obj).f6602a);
    }

    public final int hashCode() {
        return this.f6602a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("TelegramAdditionalData(trackId=", this.f6602a, ")");
    }

    public dr8() {
        this.f6602a = "";
    }
}
