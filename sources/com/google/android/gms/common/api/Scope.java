package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p000.AbstractC0745u1;
import p000.jt4;
import p000.kz9;
import p000.tt4;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractC0745u1 implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new kz9((byte) 22);

    /* JADX INFO: renamed from: i */
    public final int f4784i;

    /* JADX INFO: renamed from: j */
    public final String f4785j;

    public Scope(int i, String str) {
        tt4.m10386l(str, "scopeUri must not be null or empty");
        this.f4784i = i;
        this.f4785j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f4785j.equals(((Scope) obj).f4785j);
    }

    public final int hashCode() {
        return this.f4785j.hashCode();
    }

    public final String toString() {
        return this.f4785j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f4784i);
        jt4.m5878z(parcel, 2, this.f4785j);
        jt4.m5850F(parcel, iM5849E);
    }
}
