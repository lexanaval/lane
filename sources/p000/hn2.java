package p000;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hn2 implements fn2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13053i;

    /* JADX INFO: renamed from: j */
    public final String f13054j;

    public /* synthetic */ hn2(String str, byte b) {
        this.f13053i = b;
        this.f13054j = str;
    }

    @Override // p000.fn2
    /* JADX INFO: renamed from: e */
    public final boolean mo2252e(CharSequence charSequence, int i, int i2, y99 y99Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.f13054j)) {
            return true;
        }
        y99Var.f41574c = (y99Var.f41574c & 3) | 4;
        return false;
    }

    public final String toString() {
        switch (this.f13053i) {
            case 1:
                return ov6.m8187o(new StringBuilder("Phase('"), this.f13054j, "')");
            default:
                return super.toString();
        }
    }

    @Override // p000.fn2
    /* JADX INFO: renamed from: c */
    public final Object mo2250c() {
        return this;
    }
}
