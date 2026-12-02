package p000;

import android.view.textclassifier.TextClassification;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qr8 {

    /* JADX INFO: renamed from: a */
    public final CharSequence f29268a;

    /* JADX INFO: renamed from: b */
    public final long f29269b;

    /* JADX INFO: renamed from: c */
    public final TextClassification f29270c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f29271d;

    public qr8(CharSequence charSequence, long j, TextClassification textClassification, ArrayList arrayList) {
        this.f29268a = charSequence;
        this.f29269b = j;
        this.f29270c = textClassification;
        this.f29271d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qr8)) {
            return false;
        }
        qr8 qr8Var = (qr8) obj;
        return z14.m12812k(this.f29268a, qr8Var.f29268a) && dx8.m2610c(this.f29269b, qr8Var.f29269b) && z14.m12812k(this.f29270c, qr8Var.f29270c) && this.f29271d.equals(qr8Var.f29271d);
    }

    public final int hashCode() {
        int iHashCode = this.f29268a.hashCode() * 31;
        int i = dx8.f6869c;
        return this.f29271d.hashCode() + ((this.f29270c.hashCode() + tc5.m10161d(iHashCode, 31, this.f29269b)) * 31);
    }

    public final String toString() {
        return "TextClassificationResult(text=" + ((Object) this.f29268a) + ", selection=" + dx8.m2616i(this.f29269b) + ", textClassification=" + this.f29270c + ", icons=" + this.f29271d + ")";
    }
}
