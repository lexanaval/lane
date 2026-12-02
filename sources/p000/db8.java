package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class db8 implements za8, v83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ y73 f5819i;

    public db8(y73 y73Var) {
        this.f5819i = y73Var;
    }

    @Override // p000.v83
    /* JADX INFO: renamed from: a */
    public final i83 mo2293a() {
        return this.f5819i;
    }

    @Override // p000.za8
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ff7 mo1000b(Context context) {
        return (ff7) this.f5819i.mo37c(context);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof za8) || !(obj instanceof v83)) {
            return false;
        }
        return z14.m12812k(this.f5819i, ((v83) obj).mo2293a());
    }

    public final int hashCode() {
        return this.f5819i.hashCode();
    }
}
